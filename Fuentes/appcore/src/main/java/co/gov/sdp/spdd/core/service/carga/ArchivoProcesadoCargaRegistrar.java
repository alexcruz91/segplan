package co.gov.sdp.spdd.core.service.carga;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.*;
import co.gov.sdp.spdd.core.controller.carga.ArchivoProcesadoCargaController;
import co.gov.sdp.spdd.core.iservice.carga.IArchivoProcesadoCargaRegistrar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IArchivoProcesadoServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IInformacionPresupuestalServiceRepo;
import co.gov.sdp.spdd.data.mapper.ArchivoProcesadoMapper;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadePA;
import co.gov.sdp.spdd.data.utils.CampoSP;
import co.gov.sdp.spdd.data.utils.CampoSP.ClaseParametro;
import co.gov.sdp.spdd.data.utils.CampoSP.TipoDato;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.ibm.icu.text.SimpleDateFormat;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Esta clase tiene todos los metodos de registrar de la entidad
 * archivoProcesado
 *
 * @author Raul Londono Murillo
 * @version 1.0 14/01/2020
 */
@Service
public class ArchivoProcesadoCargaRegistrar implements IArchivoProcesadoCargaRegistrar {

    /**
     * Objeto para realizar las operaciones CRUD de archivos procesados
     */
    @Autowired
    IArchivoProcesadoServiceRepo archivoProcesadoServiceRepo;

    /**
     * Objeto para realizar las operaciones CRUD de informacion presupuestal
     */
    @Autowired
    IInformacionPresupuestalServiceRepo informacionPresupuestalRepo;

    @Autowired
    SessionFacadeAFS sessionFacadeAFS;

    @Autowired
    SessionFacadeBP sessionFacadeBP;

    @Autowired
    SessionFacadePA sessionFacadePA;

    @Autowired
    SessionFacadeIP sessionFacadeIP;

    /**
     * Objeto que permite el mapeo de componente de gestion
     */
    @Autowired
    ArchivoProcesadoMapper archivoProcesadoMapper;

    @Autowired
    GestionarArchivos gestionarArchivos;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    AuditoriaUtil auditoria;

    private String mensajeError;

    @Override
    public CarguePlanoDTO cargarArchivoProcesado(InputStream archivo, CargaAchivoDTO peticion)
            throws IOException, SpddExceptions, DataAccessException, ParseException {
        ArchivoProcesadoDTO archivoProcesadoDTO = new ArchivoProcesadoDTO();
        CarguePlanoDTO respuesta = new CarguePlanoDTO();
        List<RegistroArchivoDTO> listaRegistroArchivoDTO = new ArrayList<>();
        HashMap<String, String> camposAdicionales = new HashMap<>();
        StringBuilder detalleArchivo = new StringBuilder();
        ConfiguracionCargueArchivoDTO configCargueArchivoDTO = new ConfiguracionCargueArchivoDTO();
        configCargueArchivoDTO.setIdLsTema(peticion.getTema());
        configCargueArchivoDTO.setIdLsModulo(peticion.getModulo());
        boolean archivoConErrores = false;
        boolean archivoConErrorEnEstructura = false;
        String error;

        ConfiguracionCargueArchivoDTO resArchivoDTO = sessionFacadeAFS.buscarIdLsModuloYIdLsTema(configCargueArchivoDTO);

        int totalRegistros = 0;
        int totalRegistrosConError = 0;
        int totalRegistrosActualizados = 0;
        int totalRegistrosInsertados = 0;
        int totalRegistrosConErrorDeEstructructura = 0;

        if (resArchivoDTO != null && resArchivoDTO.getIdConfigCargue() != null) {
            List<FilesDTO> archivoLeido = gestionarArchivos.leerArchivo(archivo, NHSPDDConstantes.CARACTER_PUNTOYCOMA);

            totalRegistros = archivoLeido.size();
            TablasDTO tablaDTO = gestionarArchivos.xmlStringToDTO(resArchivoDTO.getConfiguracion());

            // Modificado por RCOSTA - Se compara Si es NULL para que haga el proceso que venia haciendo. Req. Cargue Masivo
            List<FilesDTO> result;
            if (tablaDTO.getTipoProceso().equalsIgnoreCase("SP")) {
                // El tipoProceso = 'SP'
                result = gestionarArchivos.comparaArchivosXMLSP(archivoLeido, tablaDTO.getParametros());
            } else {
                result = gestionarArchivos.comparaArchivosXML(archivoLeido, tablaDTO.getColumnas());
                validarLlavesForaneas(result, tablaDTO.getColumnas());
            }

            int resultQuery = 0;
            int resultInsert = 0;

            archivoProcesadoDTO.setDetalle(NHSPDDConstantes.DESCRIPCION_NA);
            archivoProcesadoDTO.setCodigoUsuario(peticion.getUsuario());
            archivoProcesadoDTO.setNombreArchivo(peticion.getNombreArchivo());
            archivoProcesadoDTO = guardarArchivoProcesado(archivoProcesadoDTO, resArchivoDTO.getIdConfigCargue().longValue());

            ArchivoProcesadoDTO archivoCargadoAuditoria = SerializationUtils.clone(archivoProcesadoDTO);
            if (archivoProcesadoDTO != null && archivoProcesadoDTO.getIdArchivo() > 0) {
                for (FilesDTO filesDTO : result) {
                    RegistroArchivoDTO registroArchivoDTO = new RegistroArchivoDTO();
                    error = NHSPDDConstantes.DESCRIPCION_NA;
                    if (!filesDTO.isTieneError()) {

                        // AUTOR: RCOSTA
                        // Se adiciona Condicionamiento
                        if (tablaDTO.getTipoProceso().equalsIgnoreCase("SP")) {

                            PddDTO planVigente = sessionFacadeIP.consultarPddVigente();
                            camposAdicionales = filesDTO.getMapCampos();
                            String codigoEntidad = camposAdicionales.get("P_CODENTIDAD");

                            boolean entidadCerrada;

                            if (!peticion.getPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO)) {
                                PaAfsPlanAperturaDTO planAperturaValido = validarFechaPlanAccionApertura(
                                        planVigente.getIdPlanDesarrollo(), peticion.getPlanAccion(), codigoEntidad);
                                entidadCerrada = planAperturaValido.getIdApertura() == null || !planAperturaValido.getEstado().equals(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO);
                            } else {
                                PaAfsPlanValidacionDTO planValidacionValido = validarFechaPlanAccionValidacion(
                                        planVigente.getIdPlanDesarrollo(), peticion.getPlanAccion(), codigoEntidad);
                                entidadCerrada = planValidacionValido.getIdValidacion() == null || !planValidacionValido.getValidado().equals(NHSPDDConstantes.PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO);
                            }

                            if (!entidadCerrada) {
                                List<CampoSP> parametrosSalida =
                                        this.ejecutarProcedimiento(filesDTO.getErroresPorCampoDTO(), tablaDTO.getNombreProcedimiento(), tablaDTO.getParametros(), archivoProcesadoDTO.getIdArchivo());

                                //Leyendo los parametros de Salida
                                for (CampoSP campoSP : parametrosSalida) {
                                    if (campoSP.getNombreCampo().equalsIgnoreCase("P_RESULTPROCESO")) {
                                        resultQuery = Integer.parseInt(campoSP.getValor().toString());
                                        resultInsert = resultQuery;
                                    }
                                    if (campoSP.getNombreCampo().equalsIgnoreCase("P_MSG") && !campoSP.getValor().toString().equals("OK")) {
                                        error = campoSP.getValor().toString();
                                    }
                                }

                                if (resultQuery != -1) {
                                    if (resultQuery > 0) {
                                        totalRegistrosActualizados += 1;
                                    } else {
                                        totalRegistrosInsertados += 1;
                                    }
                                    camposAdicionales = filesDTO.getMapCampos();
                                    spddLogger.mensajeLogger(
                                            NHSPDDMensajes.obtenerMensaje(
                                                    NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_EXITO_LINEA_ARCHIVO_PLANO,
                                                    PaqueteMensajeEnum.MENSAJES, null),
                                            NHSPDDConstantes.SEVERIDAD_INFO, ArchivoProcesadoCargaRegistrar.class);
                                } else {
                                    totalRegistrosConError += 1;
                                    archivoConErrores = true;
                                    camposAdicionales = filesDTO.getMapCampos();
                                    filesDTO.setTieneError(true);

                                    spddLogger.mensajeLogger("Proceso SP => " +
                                                    NHSPDDMensajes.obtenerMensaje(
                                                            NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_GUARDAR_LINEA_ARCHIVO,
                                                            PaqueteMensajeEnum.ERRORES, null),
                                            NHSPDDConstantes.SEVERIDAD_FATAL, ArchivoProcesadoCargaRegistrar.class);
                                }
                            } else {
                                totalRegistrosConError += 1;
                                archivoConErrores = true;
                                camposAdicionales = filesDTO.getMapCampos();
                                filesDTO.setTieneError(true);
                                error = String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_CERRADA_CARGUE_MASIVO,
                                        PaqueteMensajeEnum.ERRORES, null), codigoEntidad);
                            }

                        } else {

                            ReglaNegocioLsDTO reglaTemaInfoPresupuestal = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_CARGUE_TEMA_INFORMACION_PRESUPUESTAL);
                            ReglaNegocioLsDTO reglaTemaIndicador = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_CARGUE_TEMA_INDICADOR);
                            ReglaNegocioLsDTO reglaTemaSGR = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_CARGUE_TEMA_ARCHIVO_SGR);

                            boolean esTemaIndicador = false;

                            if (reglaTemaInfoPresupuestal != null &&
                                    reglaTemaInfoPresupuestal.getValor().equals(peticion.getTema())) {
                                ParametroGeneralDTO parametroGeneralAnioVigente = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
                                camposAdicionales = filesDTO.getMapCampos();

                                String codigoEntidad = camposAdicionales.get("CODIGO_DISTRITAL");
                                String codigoProyecto = camposAdicionales.get("CODIGO_PROYECTO");

                                //Se valida que no tenga números negativos
                                String apropiacionDefinitiva = camposAdicionales.get("APROPIACION_DEFINITIVA");
                                String recursosSuspendidos = camposAdicionales.get("RECURSOS_SUSPENDIDOS");
                                String ejecucionVigencia = camposAdicionales.get("EJECUCION_VIGENCIA");
                                String constitucionReserva = camposAdicionales.get("CONSTITUCION_RESERVA");
                                String apropiacionReserva = camposAdicionales.get("APROPIACION_RESERVA");
                                String ejecucionGiroReservas = camposAdicionales.get("EJECUCION_GIRO_RESERVAS");
                                String girosVigencia = camposAdicionales.get("GIROS_VIGENCIA");

                                Long idPlanDesarrollo = Long.parseLong(camposAdicionales.get(NHSPDDConstantes.INF_PRESPUESTAL_CASE_ID_PLAN_DESARROLLO));
                                Long idNivel = Long.parseLong(camposAdicionales.get("CODIGO_N3"));

                                PddNivelAtributoDTO nivelEncontrado = sessionFacadeIP.consultarPddNivelAtributoPorIdYPDD(idPlanDesarrollo, idNivel);
                                if (nivelEncontrado == null || nivelEncontrado.getIdAtributo() == null) {
                                    error = String.format(NHSPDDMensajes.obtenerMensaje(
                                            NHSPDDConstantes.MENSAJE_VALIDACION_NO_EXISTE_LLAVE_FORANEA,
                                            PaqueteMensajeEnum.MENSAJES), "CODIGO_N3");
                                } else {
                                    BigDecimal apropiacionDefinitivaBig = new BigDecimal(0);
                                    BigDecimal recursosSuspendidosBig = new BigDecimal(0);
                                    BigDecimal ejecucionVigenciaBig = new BigDecimal(0);
                                    BigDecimal constitucionReservaBig = new BigDecimal(0);
                                    BigDecimal apropiacionReservaBig = new BigDecimal(0);
                                    BigDecimal ejecucionGiroReservasBig = new BigDecimal(0);
                                    BigDecimal girosVigenciaBig = new BigDecimal(0);
                                    if (StringUtils.isNotEmpty(apropiacionDefinitiva)) {
                                        apropiacionDefinitivaBig = new BigDecimal(apropiacionDefinitiva);
                                    }
                                    if (StringUtils.isNotEmpty(recursosSuspendidos)) {
                                        recursosSuspendidosBig = new BigDecimal(recursosSuspendidos);
                                    }
                                    if (StringUtils.isNotEmpty(ejecucionVigencia)) {
                                        ejecucionVigenciaBig = new BigDecimal(ejecucionVigencia);
                                    }
                                    if (StringUtils.isNotEmpty(constitucionReserva)) {
                                        constitucionReservaBig = new BigDecimal(constitucionReserva);
                                    }
                                    if (StringUtils.isNotEmpty(apropiacionReserva)) {
                                        apropiacionReservaBig = new BigDecimal(apropiacionReserva);
                                    }
                                    if (StringUtils.isNotEmpty(ejecucionGiroReservas)) {
                                        ejecucionGiroReservasBig = new BigDecimal(ejecucionGiroReservas);
                                    }
                                    if (StringUtils.isNotEmpty(girosVigencia)) {
                                        girosVigenciaBig = new BigDecimal(girosVigencia);
                                    }

                                    BigDecimal cero = new BigDecimal(0);
                                    //Si se ingresó algun dato negativo
                                    if (apropiacionDefinitivaBig.compareTo(cero) < 0
                                            || recursosSuspendidosBig.compareTo(cero) < 0 || ejecucionVigenciaBig.compareTo(cero) < 0
                                            || constitucionReservaBig.compareTo(cero) < 0 || apropiacionReservaBig.compareTo(cero) < 0
                                            || ejecucionGiroReservasBig.compareTo(cero) < 0 || girosVigenciaBig.compareTo(cero) < 0) {
                                        error = "No se puede cargar valores negativos";
                                    } else {
                                        String anio = camposAdicionales.get("YEAR");
                                        Long anioNumber = Long.parseLong(anio);
                                        if (!anioNumber.equals(Long.valueOf(parametroGeneralAnioVigente.getArgumento().trim()))) {
                                            error = "El año ingresado no corresponde al año vigente del sistema";
                                        } else {
                                            List<BpProyectoInversionDTO> proyecto = sessionFacadeBP.obtenerTodosBpProyectoInversionPorCodigoEntidadYCodigo(codigoEntidad, Long.parseLong(codigoProyecto));
                                            if (proyecto == null || proyecto.isEmpty()) {
                                                error = "No existe el proyecto de inversión " + codigoProyecto + " para la entidad " + codigoEntidad;
                                            }
                                        }
                                    }
                                }
                            } else if (reglaTemaIndicador != null &&
                                    reglaTemaIndicador.getValor().equals(peticion.getTema())) {
                                esTemaIndicador = true;
                            } else if (reglaTemaSGR != null && reglaTemaSGR.getValor().equals(peticion.getTema())) {
                                camposAdicionales = filesDTO.getMapCampos();
                                String idPlanDesarrollo = camposAdicionales.get(NHSPDDConstantes.INF_PRESPUESTAL_CASE_ID_PLAN_DESARROLLO);
                                ReglaNegocioLsDTO reglaAvanceSGR = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_HABILITADO_AVANCE_SGR);
                                PddDTO pddObjeto = sessionFacadeAFS.consultarPddPorId(Long.valueOf(idPlanDesarrollo));
                                if (pddObjeto.getIdLsAvanceSgr().equals(reglaAvanceSGR.getValor())) {
                                    error = "El plan de desarrollo no tiene habilitado Solicitar Avance SGR";
                                }
                            }

                            if (error.equals(NHSPDDConstantes.DESCRIPCION_NA)) {
                                resultQuery = sessionFacadeAFS.buscarSql(armarSqlBuscarValidacion(filesDTO.getErroresPorCampoDTO(), tablaDTO.getNombreTabla(), esTemaIndicador));

                                String strSql = resultQuery > 0
                                        ? armarUpdateSql(filesDTO.getErroresPorCampoDTO(), tablaDTO.getNombreTabla(),
                                        archivoProcesadoDTO.getIdArchivo(), esTemaIndicador)
                                        : armarInsertSQL(filesDTO.getErroresPorCampoDTO(), tablaDTO.getNombreTabla(),
                                        archivoProcesadoDTO.getIdArchivo());

                                resultInsert = ejecutarJDBCTemplateSQL(strSql);

                                if (!this.mensajeError.isEmpty()) {
                                    error = this.mensajeError;
                                }
                            }else{
                                resultInsert = 0;
                            }

                            if (resultInsert > 0) {
                                if (resultQuery > 0) {
                                    totalRegistrosActualizados += 1;
                                } else {
                                    totalRegistrosInsertados += 1;
                                }
                                camposAdicionales = filesDTO.getMapCampos();
                                spddLogger.mensajeLogger(
                                        NHSPDDMensajes.obtenerMensaje(
                                                NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_EXITO_LINEA_ARCHIVO_PLANO,
                                                PaqueteMensajeEnum.MENSAJES, null),
                                        NHSPDDConstantes.SEVERIDAD_INFO, ArchivoProcesadoCargaRegistrar.class);
                            } else if (!error.equals(NHSPDDConstantes.DESCRIPCION_NA)) {
                                totalRegistrosConError += 1;
                                resultInsert = -1;
                                archivoConErrores = true;
                                camposAdicionales = filesDTO.getMapCampos();
                            } else {
                                totalRegistrosConError += 1;
                                archivoConErrores = true;
                                camposAdicionales = filesDTO.getMapCampos();
                                error = NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_SQL,
                                        PaqueteMensajeEnum.ERRORES, null);

                                spddLogger.mensajeLogger(
                                        NHSPDDMensajes.obtenerMensaje(
                                                NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_GUARDAR_LINEA_ARCHIVO,
                                                PaqueteMensajeEnum.ERRORES, null),
                                        NHSPDDConstantes.SEVERIDAD_FATAL, ArchivoProcesadoCargaRegistrar.class);
                            }
                        }
                    } else {
                        if (filesDTO.getDescripcionErrorFila().contains(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_REGISTRO_ESTRUCTURA_INCORRECTA_ARCHIVO_PLANO,
                                PaqueteMensajeEnum.ERRORES))) {
                            totalRegistrosConErrorDeEstructructura += 1;
                        }
                        totalRegistrosConError += 1;
                        archivoConErrores = true;

                        if (filesDTO.getMapCampos() != null) {
                            camposAdicionales = filesDTO.getMapCampos();
                        }
                        spddLogger.mensajeLogger(
                                NHSPDDMensajes.obtenerMensaje(
                                        NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_LINEA_ARCHIVO_PLANO,
                                        PaqueteMensajeEnum.ERRORES, null),
                                NHSPDDConstantes.SEVERIDAD_ERROR, ArchivoProcesadoCargaRegistrar.class);
                    }
                    camposAdicionales.put(NHSPDDConstantes.CARGUE_ARCHIVO_NUMLINEA,
                            String.valueOf(filesDTO.getNumLinea()));

                    error = error.equals(NHSPDDConstantes.DESCRIPCION_NA) ? filesDTO.getDescripcionErrorFila() : error;

                    camposAdicionales.put(NHSPDDConstantes.CARGUE_ARCHIVO_ERROR, error);

                    String msgError = "";

                    if (filesDTO.isTieneError() || resultInsert < 0) {
                        msgError = NHSPDDConstantes.CARGUE_ARCHIVO_CON_ERROR;
                    } else if (resultQuery > 0) {
                        msgError = NHSPDDConstantes.CARGUE_ARCHIVO_ACTUALIZADO;
                    } else {
                        msgError = NHSPDDConstantes.CARGUE_ARCHIVO_INSERTADO;
                    }

                    camposAdicionales.put(NHSPDDConstantes.CARGUE_ARCHIVO_RESULTADO_CARGUE, msgError.toUpperCase());

                    registroArchivoDTO.setMapCampos(filesDTO.getMapCampos());
                    listaRegistroArchivoDTO.add(registroArchivoDTO);

                    if (!filesDTO.getDescripcionErrorFila().equals("")) {
                        detalleArchivo.append(filesDTO.getDescripcionErrorFila()).append("\n");
                    }
                }

                String detalleArchivoAux = String.format(
                        "Total registros del archivo: %d \n" + "Total registros con error: %d \n"
                                + "Total registros encontrados o actualizados: %d \n"
                                + "Total registros insetados: %d \n",
                        totalRegistros, totalRegistrosConError, totalRegistrosActualizados, totalRegistrosInsertados);

                if (detalleArchivo.toString().equals("")) {
                    if (totalRegistros == 0) {
                        archivoConErrores = true;
                        if (totalRegistros == totalRegistrosConErrorDeEstructructura) {
                            archivoConErrorEnEstructura = true;
                        }

                    } else {
                        detalleArchivo = new StringBuilder(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_EXITO,
                                PaqueteMensajeEnum.MENSAJES, null));
                        detalleArchivo = new StringBuilder(String.format("%s%n%s", detalleArchivo.toString(), detalleArchivoAux));
                    }

                } else {
                    if (totalRegistros == totalRegistrosConErrorDeEstructructura) {
                        detalleArchivo = new StringBuilder(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_ESTRUCTURA_ARCHIVO_PLANO,
                                PaqueteMensajeEnum.ERRORES, null));

                        archivoConErrorEnEstructura = true;
                    }

                    detalleArchivo = new StringBuilder(String.format("%s%s", detalleArchivoAux, detalleArchivo.toString()));
                }

                if (!archivoConErrorEnEstructura) {
                    archivoProcesadoDTO.setDetalle(detalleArchivo.toString());
                    guardarArchivoProcesado(archivoProcesadoDTO, resArchivoDTO.getIdConfigCargue().longValue());
                    auditoria.crearAuditoria(archivoCargadoAuditoria.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_AFS,
                            "CARGAR_ARCHIVOS_PLANOS");
                } else {
                    eliminarArchivoProcesado(archivoProcesadoDTO.getIdArchivo());
                }

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);

                if (archivoConErrores) {
                    if (totalRegistros == totalRegistrosConErrorDeEstructructura) {
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_ESTRUCTURA_ARCHIVO_PLANO,
                                PaqueteMensajeEnum.ERRORES, null));

                        spddLogger.mensajeLogger(
                                NHSPDDMensajes.obtenerMensaje(
                                        NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_ESTRUCTURA_ARCHIVO_PLANO,
                                        PaqueteMensajeEnum.ERRORES, null),
                                NHSPDDConstantes.SEVERIDAD_INFO, ArchivoProcesadoCargaRegistrar.class);

                    } else {
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_EXITO_CON_ERROR_EN_LINEAS,
                                PaqueteMensajeEnum.MENSAJES, null));

                        spddLogger.mensajeLogger(
                                NHSPDDMensajes.obtenerMensaje(
                                        NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_EXITO_CON_ERROR_EN_LINEAS,
                                        PaqueteMensajeEnum.MENSAJES, null),
                                NHSPDDConstantes.SEVERIDAD_INFO, ArchivoProcesadoCargaRegistrar.class);
                    }

                } else {
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_EXITO_LEER_ARCHIVO_PLANO,
                            PaqueteMensajeEnum.MENSAJES, null));

                    spddLogger.mensajeLogger(
                            NHSPDDMensajes.obtenerMensaje(
                                    NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_EXITO_LEER_ARCHIVO_PLANO,
                                    PaqueteMensajeEnum.MENSAJES, null),
                            NHSPDDConstantes.SEVERIDAD_INFO, ArchivoProcesadoCargaRegistrar.class);
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_GUARDAR_ARCHIVO_DB,
                                PaqueteMensajeEnum.ERRORES, null));

                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_GUARDAR_ARCHIVO_DB,
                                PaqueteMensajeEnum.ERRORES, null),
                        NHSPDDConstantes.SEVERIDAD_ERROR, ArchivoProcesadoCargaRegistrar.class);
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_NO_EXISTE_XML, PaqueteMensajeEnum.ERRORES, null));

            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_NO_EXISTE_XML,
                            PaqueteMensajeEnum.ERRORES, null),
                    NHSPDDConstantes.SEVERIDAD_ERROR, ArchivoProcesadoCargaRegistrar.class);
        }

        respuesta.setTotalRegistros(totalRegistros);
        respuesta.setTotalRegistrosActualizados(totalRegistrosActualizados);
        respuesta.setTotalRegistrosConError(totalRegistrosConError);
        respuesta.setTotalRegistrosInsertados(totalRegistrosInsertados);

        if (totalRegistros == totalRegistrosConErrorDeEstructructura) {
            List<RegistroArchivoDTO> listaRegistroArchivoDTOAux = new ArrayList<>();
            listaRegistroArchivoDTOAux.add(new RegistroArchivoDTO());
            respuesta.setListaRegistroArchivoDTO(listaRegistroArchivoDTOAux);
        } else {
            respuesta.setListaRegistroArchivoDTO(listaRegistroArchivoDTO);
        }

        return respuesta;
    }

    /**
     * Método que obtiene la planificación de apertura válida por PDD, PA y codigo entidad
     *
     * @param idPlanDesarrollo    ID PDD a buscar
     * @param reglaTipoPlanAccion Regla de PA a consultar
     * @param codigoEntidad       Codigo de entidad a consultar
     * @return Plan apertura válido encontrado
     * @throws SpddExceptions excepcion general
     */
    private PaAfsPlanAperturaDTO validarFechaPlanAccionApertura(Long idPlanDesarrollo, String reglaTipoPlanAccion, String codigoEntidad) throws SpddExceptions {
        PaAfsPlanAperturaDTO planAperturaValido = new PaAfsPlanAperturaDTO();
        ReglaNegocioLsDTO tipoPlanAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(reglaTipoPlanAccion);
        GenericoDTO genericoDTO = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(idPlanDesarrollo, tipoPlanAccion.getValor());
        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
            for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidad, planificacionDTO.getIdPlanificacion());
                if (paAfsPlanAperturaDTO.getIdPlanificacion() != null) {
                    ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);
                    ZonedDateTime fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
                    ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);
                    if (fechaFin.isAfter(zonedDateTime)) {
                        planAperturaValido = paAfsPlanAperturaDTO;
                    }
                }
            }
        }

        return planAperturaValido;
    }

    /**
     * Método que obtiene la planificación de validacion válida por PDD, PA y codigo entidad
     *
     * @param idPlanDesarrollo    ID PDD a buscar
     * @param reglaTipoPlanAccion Regla de PA a consultar
     * @param codigoEntidad       Codigo de entidad a consultar
     * @return Plan apertura válido encontrado
     * @throws SpddExceptions excepcion general
     */
    private PaAfsPlanValidacionDTO validarFechaPlanAccionValidacion(Long idPlanDesarrollo, String reglaTipoPlanAccion, String codigoEntidad) throws SpddExceptions {
        PaAfsPlanValidacionDTO planValidacionValido = new PaAfsPlanValidacionDTO();
        ReglaNegocioLsDTO tipoPlanAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(reglaTipoPlanAccion);
        GenericoDTO genericoDTO = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(idPlanDesarrollo, tipoPlanAccion.getValor());
        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
            for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                PaAfsPlanValidacionDTO paAfsPlanValidacionDTO = sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(planificacionDTO.getIdPlanificacion(), codigoEntidad);
                if (paAfsPlanValidacionDTO.getIdPlanificacion() != null) {
                    ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);
                    ZonedDateTime fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
                    ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);
                    if (fechaFin.isAfter(zonedDateTime)) {
                        planValidacionValido = paAfsPlanValidacionDTO;
                    }
                }
            }
        }

        return planValidacionValido;
    }

    /**
     * Metodo que crea la consulta SQL para realizar validacion
     *
     * @param lstCampos       Campos a validar
     * @param nombreTabla     nombre de la tabla a consultar
     * @param esTemaIndicador indica si la validación es para el tema de indicadores
     * @return SQL generado a ejecutar
     */
    public String armarSqlBuscarValidacion(List<ErroresPorCampoDTO> lstCampos, String nombreTabla, boolean esTemaIndicador) {
        String result = NHSPDDConstantes.SQL_SELECT_FROM + nombreTabla + NHSPDDConstantes.SQL_WHERE;
        StringBuilder camposValidarSQL = new StringBuilder();
        String valorCampo = "";

        List<ErroresPorCampoDTO> camposValidar;
        if (!esTemaIndicador) {
            camposValidar = lstCampos.stream().filter(ErroresPorCampoDTO::isEsValidacion)
                    .collect(Collectors.toList());
        } else {
            camposValidar = lstCampos.stream().filter(item -> item.getNombreCampo().equals("COD_INDICADOR") || item.getNombreCampo().equals(NHSPDDConstantes.INF_PRESPUESTAL_CASE_ID_PLAN_DESARROLLO))
                    .collect(Collectors.toList());
        }

        if (!camposValidar.isEmpty()) {

            for (int i = 0; i < camposValidar.size(); i++) {
                if (camposValidar.get(i).getTipoDato().equals("CHAR") || camposValidar.get(i).getTipoDato().equals("URL")) {
                    valorCampo = "'" + camposValidar.get(i).getValorCampo() + "'";
                } else if (camposValidar.get(i).getTipoDato().equals("DATE")) {
                    valorCampo = NHSPDDConstantes.SQL_TO_DATE + camposValidar.get(i).getValorCampo() + "','" + NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY + "')";
                } else {
                    valorCampo = camposValidar.get(i).getValorCampo();
                }
                camposValidarSQL.append(i == camposValidar.size() - 1
                        ? camposValidar.get(i).getNombreCampo() + " = " + valorCampo
                        : camposValidar.get(i).getNombreCampo() + " = " + valorCampo + " AND ");
            }
        } else {
            camposValidarSQL = new StringBuilder("1=0");
        }
        return result + camposValidarSQL;
    }

    /**
     * Metodo que ejecuta el procedimiento almacenado indicado
     *
     * @param lstCampos           Campos a evaular
     * @param strNomProcedimiento nombre del SP a ejecutar
     * @param lstParametros       lista de parametros a evaular
     * @param intIdArchivo        Archivo asociado
     * @return campos obtenidos
     * @throws ParseException excepcion de conversion de datos
     */
    public List<CampoSP> ejecutarProcedimiento(List<ErroresPorCampoDTO> lstCampos, String strNomProcedimiento, List<ParametroDTO> lstParametros, Long intIdArchivo) throws ParseException {
        List<CampoSP> lstCamposSP = new ArrayList<>();
        CampoSP campoSP = new CampoSP();

        campoSP.setValor(intIdArchivo.toString());
        campoSP.setNombreCampo("P_IDARCHIVO");
        campoSP.setClaseParametro(ClaseParametro.ENTRADA);
        campoSP.setTipoDato(TipoDato.LONG);
        // Se adiciona a la lista
        lstCamposSP.add(campoSP);

        for (ErroresPorCampoDTO campo : lstCampos) {
            campoSP = new CampoSP();

            if (campo.getTipoDato().equalsIgnoreCase("DATE")) {
                SimpleDateFormat objSDF = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                Date fecha = objSDF.parse(campo.getValorCampo());

                campoSP.setValor(fecha);
                //Se adiciona el Tipo de Dato
                campoSP.setTipoDato(TipoDato.FECHA);
            } else {
                campoSP.setValor(campo.getValorCampo());
                // Se adiciona el Tipo de Dato
                if (campo.getTipoDato().equals("CHAR")) {
                    campoSP.setTipoDato(TipoDato.STRING);
                } else if (campo.getTipoDato().equals("INTEGER")) {
                    campoSP.setTipoDato(TipoDato.LONG);
                }
            }

            campoSP.setNombreCampo(campo.getNombreCampo());
            campoSP.setClaseParametro(ClaseParametro.ENTRADA);

            // Se adiciona a la lista
            lstCamposSP.add(campoSP);
        }

        // Se recorre los parametros de Salida
        for (ParametroDTO param : lstParametros.stream().filter(item -> item.getTipoParametro().equalsIgnoreCase("OUT"))
                .collect(Collectors.toList())) {
            campoSP = new CampoSP();
            campoSP.setNombreCampo(param.getNombreParametro());
            campoSP.setClaseParametro(ClaseParametro.SALIDA);
            // Se adiciona a la lista
            lstCamposSP.add(campoSP);
        }

        return sessionFacadeAFS.ejecutarProcedimientoAlmacenado(strNomProcedimiento, lstCamposSP);
    }

    /**
     * Metodo que crea el SQL de insercion en la tabla indicada
     *
     * @param lstCampos   Campos a insertar
     * @param nombreTabla nombre de la tabla a insertar
     * @param idArchivo   archivo asociado
     * @return SQL generado para ejecutar
     */
    public String armarInsertSQL(List<ErroresPorCampoDTO> lstCampos, String nombreTabla, Long idArchivo) {
        String result = "INSERT INTO " + nombreTabla;
        StringBuilder fields = new StringBuilder("(");
        StringBuilder values = new StringBuilder("VALUES(");

        for (int i = 0; i < lstCampos.size(); i++) {
            if (lstCampos.get(i).getTipoDato().equals("CHAR") || lstCampos.get(i).getTipoDato().equals("URL")) {
                values.append("'").append(lstCampos.get(i).getValorCampo()).append("'");
            } else if (lstCampos.get(i).getTipoDato().equals("DATE")) {
                values.append(NHSPDDConstantes.SQL_TO_DATE).append(lstCampos.get(i).getValorCampo()).append("','").append(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY).append("')");
            } else {
                values.append(lstCampos.get(i).getValorCampo());
            }

            if (i == lstCampos.size() - 1) {
                fields.append(lstCampos.get(i).getNombreCampo()).append(", ID_ARCHIVO)");
                values.append(", ").append(String.valueOf(idArchivo)).append(")");
            } else {
                fields.append(lstCampos.get(i).getNombreCampo()).append(", ");
                values.append(", ");
            }
        }
        result = result + " " + fields + " " + values;
        return result;
    }

    /**
     * Metodo que crea el SQL de actualizacion en la tabla indicada
     *
     * @param lstCampos       Campos a insertar
     * @param nombreTabla     nombre de la tabla a insertar
     * @param idArchivo       archivo asociado
     * @param esTemaIndicador tema indicador
     * @return SQL generado para ejecutar
     */
    public String armarUpdateSql(List<ErroresPorCampoDTO> lstCampos, String nombreTabla, Long idArchivo, boolean esTemaIndicador) {
        String result = "UPDATE " + nombreTabla + " SET ";
        StringBuilder valorCampo = new StringBuilder();
        StringBuilder camposValidarSQL = new StringBuilder(NHSPDDConstantes.SQL_WHERE);
        StringBuilder valuesAux;

        List<ErroresPorCampoDTO> camposValidar;

        if (!esTemaIndicador) {
            camposValidar = lstCampos.stream().filter(ErroresPorCampoDTO::isEsValidacion)
                    .collect(Collectors.toList());
        } else {
            camposValidar = lstCampos.stream().filter(item -> item.getNombreCampo().equals(NHSPDDConstantes.INF_PRESPUESTAL_CASE_ID_PLAN_DESARROLLO) || item.getNombreCampo().equals("COD_INDICADOR"))
                    .collect(Collectors.toList());
        }

        if (!camposValidar.isEmpty()) {
            for (int i = 0; i < camposValidar.size(); i++) {
                if (camposValidar.get(i).getTipoDato().equals("CHAR")
                        || camposValidar.get(i).getTipoDato().equals("URL")) {
                    valorCampo = new StringBuilder("'" + camposValidar.get(i).getValorCampo() + "'");
                } else if (camposValidar.get(i).getTipoDato().equals("DATE")) {
                    valorCampo = new StringBuilder(NHSPDDConstantes.SQL_TO_DATE + camposValidar.get(i).getValorCampo() + "','" + NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY + "')");
                } else {
                    valorCampo = new StringBuilder(camposValidar.get(i).getValorCampo());
                }
                camposValidarSQL.append(i == camposValidar.size() - 1
                        ? camposValidar.get(i).getNombreCampo() + " = " + valorCampo
                        : camposValidar.get(i).getNombreCampo() + " = " + valorCampo + " AND ");
            }

            valorCampo = new StringBuilder();
            for (int i = 0; i < lstCampos.size(); i++) {
                valuesAux = new StringBuilder();

                if (lstCampos.get(i).getTipoDato().equals("CHAR")
                        || lstCampos.get(i).getTipoDato().equals("URL")) {
                    valuesAux.append("'").append(lstCampos.get(i).getValorCampo()).append("'");
                } else if (lstCampos.get(i).getTipoDato().equals("DATE")) {
                    valuesAux.append(NHSPDDConstantes.SQL_TO_DATE).append(lstCampos.get(i).getValorCampo()).append("','").append(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY).append("')");
                } else {
                    valuesAux.append(lstCampos.get(i).getValorCampo());
                }
                valorCampo.append((i == lstCampos.size() - 1) ? lstCampos.get(i).getNombreCampo() + " = " + valuesAux
                        + ", ID_ARCHIVO = " + (idArchivo)
                        : lstCampos.get(i).getNombreCampo() + " = " + valuesAux + ", ");
            }
        } else {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_ARMAR_UPDATE_VALIDACION_ARCHIVO_PLANO,
                            PaqueteMensajeEnum.ERRORES, null),
                    NHSPDDConstantes.SEVERIDAD_ERROR, ArchivoProcesadoCargaRegistrar.class);
        }
        return result + valorCampo + camposValidarSQL;
    }

    /**
     * Metodo que guarda el archivo cargado
     *
     * @param archivoProcesadoDTO DTO con datos a cargar
     * @param idConfigCargue      ID configuracion asociada
     * @return respuesta obtenida
     */
    public ArchivoProcesadoDTO guardarArchivoProcesado(ArchivoProcesadoDTO archivoProcesadoDTO, Long idConfigCargue) {
        try {

            archivoProcesadoDTO.setEstado("1");
            archivoProcesadoDTO.setIdConfigCargue(idConfigCargue);

            archivoProcesadoDTO = sessionFacadeAFS.guardarArchivoProcesado(archivoProcesadoDTO);

        } catch (SpddExceptions e) {
            archivoProcesadoDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            archivoProcesadoDTO.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, ""));

        }
        return archivoProcesadoDTO;
    }

    /**
     * Metodo que elimina un archivo procesado
     *
     * @param idArchivo ID archivo a eliminar
     */
    private void eliminarArchivoProcesado(Long idArchivo) {
        ArchivoProcesadoDTO archivoProcesado;
        try {
            archivoProcesado = sessionFacadeAFS.consultarArchivoProcesadoPorId(idArchivo);

            if (archivoProcesado != null && archivoProcesado.getIdArchivo() != null) {
                sessionFacadeAFS.eliminarArchivoProcesado(archivoProcesado.getIdArchivo());
            }
        } catch (SpddExceptions e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, ""),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ArchivoProcesadoCargaController.class);
        }
    }

    /**
     * Metodo que ejecuta el SQL generado
     *
     * @param strSql SQL a ejecutar
     * @return cantidad de registros alterados
     * @throws DataAccessException excepcion de acceso a datos
     */
    public int ejecutarJDBCTemplateSQL(String strSql) throws DataAccessException {
        try {
            this.mensajeError = "";
            return sessionFacadeAFS.guardarSql(strSql);
        } catch (DataAccessException e) {
            spddLogger.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_ERROR, ArchivoProcesadoCargaRegistrar.class);
            if (e.toString().contains(NHSPDDConstantes.HTML_MESSAGE)) {
                this.mensajeError =
                        e.toString().substring(e.toString().indexOf(NHSPDDConstantes.HTML_MESSAGE) + 9, e.toString().indexOf("</mensaje>"));
            }
            return -1;
        } catch (SpddExceptions e) {
            spddLogger.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_ERROR, ArchivoProcesadoCargaRegistrar.class);
            if (e.getMessage().contains(NHSPDDConstantes.HTML_MESSAGE)) {
                this.mensajeError =
                        e.getMessage().substring(e.getMessage().indexOf(NHSPDDConstantes.HTML_MESSAGE) + 9, e.getMessage().indexOf("</mensaje>"));
            }
            return -1;
        }
    }

    /**
     * Metodo que valida si los datos a cargar están asociados a alguna tabla de base de datos
     *
     * @param result      archivo a evalular
     * @param lstColumnas campos a evaluar con su tabla relacionada
     */
    private void validarLlavesForaneas(List<FilesDTO> result, List<ColumnasDTO> lstColumnas) {
        result.stream().filter(fileDTOAux -> !fileDTOAux.isTieneError()).collect(Collectors.toList())
                .forEach(fileDTOAux -> {
                    int i = 0;
                    for (String lineaAux : fileDTOAux.getLinea()) {

                        final int numero = i + 1;
                        ColumnasDTO columnasDTOAux = lstColumnas.stream()
                                .filter(item -> item.getPosicion() == numero).collect(Collectors.toList())
                                .get(0);

                        if (Boolean.TRUE.equals(columnasDTOAux.getEsLlaveForanea())) {

                            String sqlBuscar = armarSQLBuscarForanea(columnasDTOAux.getNombreTablaDeLlaveForanea(),
                                    columnasDTOAux.getNombreCampoLlavePrincipalDeTablaForanea(), lineaAux);
                            int resultados;
                            try {
                                resultados = sessionFacadeAFS.buscarSql(sqlBuscar);

                                if (resultados == 0) {
                                    fileDTOAux.setTieneError(true);
                                    if (fileDTOAux.getDescripcionErrorFila().equals("")) {
                                        fileDTOAux.setDescripcionErrorFila(String.format(NHSPDDMensajes.obtenerMensaje(
                                                NHSPDDConstantes.MENSAJE_VALIDACION_NO_EXISTE_LLAVE_FORANEA,
                                                PaqueteMensajeEnum.MENSAJES), columnasDTOAux.getNombreCampo()));
                                    } else {
                                        fileDTOAux.setDescripcionErrorFila(fileDTOAux.getDescripcionErrorFila()
                                                + NHSPDDConstantes.CARACTER_PUNTOYCOMA
                                                + String.format(NHSPDDMensajes.obtenerMensaje(
                                                NHSPDDConstantes.MENSAJE_VALIDACION_NO_EXISTE_LLAVE_FORANEA,
                                                PaqueteMensajeEnum.MENSAJES), columnasDTOAux.getNombreCampo()));
                                    }
                                }
                            } catch (DataAccessException | SpddExceptions e) {
                                if (fileDTOAux.getDescripcionErrorFila().equals("")) {
                                    fileDTOAux.setDescripcionErrorFila(String.format(NHSPDDMensajes.obtenerMensaje(
                                                    NHSPDDConstantes.MENSAJE_VALIDACION_NOMBRETABLAFORANEA_Y_NOMBRELLAVEPRINCIPALDETABLAFORANEA,
                                                    PaqueteMensajeEnum.MENSAJES), columnasDTOAux.getNombreTablaDeLlaveForanea(),
                                            columnasDTOAux.getNombreCampoLlavePrincipalDeTablaForanea()));
                                } else {
                                    fileDTOAux.setDescripcionErrorFila(fileDTOAux.getDescripcionErrorFila()
                                            + NHSPDDConstantes.CARACTER_PUNTOYCOMA
                                            + String.format(NHSPDDMensajes.obtenerMensaje(
                                                    NHSPDDConstantes.MENSAJE_VALIDACION_NOMBRETABLAFORANEA_Y_NOMBRELLAVEPRINCIPALDETABLAFORANEA,
                                                    PaqueteMensajeEnum.MENSAJES),
                                            columnasDTOAux.getNombreTablaDeLlaveForanea(),
                                            columnasDTOAux.getNombreCampoLlavePrincipalDeTablaForanea()));
                                }
                            }
                        }

                        i++;
                    }
                });
    }

    /**
     * Metodo que permite armar o construir una SQL de consulta para validar si el
     * valor de llave foranea existe en BD.
     *
     * @param nombreTabla String que representa el nombre de la tabla al cual
     *                    pertenece la foranea
     * @param nombreLlave String que representa el nombre del campo de la llave
     *                    principal en la tabla de la llave foranea
     * @param valor       string que representa el valor de la llave principal
     * @return un String que representa la construccion de consulta o query
     */
    private String armarSQLBuscarForanea(String nombreTabla, String nombreLlave, String valor) {

        return NHSPDDConstantes.SQL_SELECT_FROM + nombreTabla + NHSPDDConstantes.SQL_WHERE + nombreLlave + " = " + valor;
    }

}
