package co.gov.sdp.spdd.core.bp.service.bpproyinv;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.SectorSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPProyInvRegistrarService;
import co.gov.sdp.spdd.core.bp.iservice.bpreporte.IBPReporteConsultarService;
import co.gov.sdp.spdd.core.service.buzon.notificacion.BuzonNotificacionRegistrar;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.FileOutputStream;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Clase que contiene los servicios y metodos para registrar BPProyInv
 *
 * @author Bryan Muños
 * @version 1.0 01/04/2020
 */
@Service
public class BPProyInvRegistrarService extends TipoReferenciaConversion implements IBPProyInvRegistrarService {

    /**
     * Inyeccion del SessionFacade del modulo BP
     */
    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    MetodosRest<RespuestaApiDTO<UsuariosSeguridadDTO>> usuario;

    @Autowired
    MetodosRest<RespuestaApiDTO<SectorSeguridadDTO>> sector;

    @Autowired
    HttpServletRequest request;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    IBPReporteConsultarService iBPReporteConsultarService;

    @Autowired
    AsincronoUtil asincronoUtil;

    @Value("${ROL_JEFE}")
    String rolJefe;

    @Value("${ROL_AFS}")
    private String rolAdmin;

    @Value("${ucmUrlAuth}")
    String ucmUrlAuth;
    @Value("${ucmUsername}")
    String ucmUsername;
    @Value("${ucmPassword}")
    String ucmPassword;
    @Value("${ucmUrlService}")
    String ucmUrlService;
    @Value("${ucmSecurityGroup}")
    String ucmSecurityGroup;
    @Value("${ucmAnexos}")
    String ucmAnexos;
    @Value("${ucmFichaEbi}")
    String ucmFichaEbi;

    @Value("${rutaDocumentoUCM}")
    String rutaDocumentoUCM;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    AppCoreUtil appCoreUtil;

    private static final String VERSION_CONST = "version";

    /**
     * Metodo privado que permite setiar los valores necesarios para el log.
     *
     * @param mensaje   string que represente el mensaje que tendra el log
     * @param severidad String que representa la severidad del log
     */
    private void mensajeLogger(Object mensaje, String severidad) {
        spddLogger.mensajeLogger(mensaje, severidad, BPProyInvRegistrarService.class);
    }

    @Override
    public BpProyectoInversionDTO registrarProyectoInversionIndentificacionProyecto(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();

        BpProyectoInversionDTO bpProyectoInversionDTOAux = new BpProyectoInversionDTO();

        List<BpProyectoInversionDTO> listaProyectosMismoNombre = sessionFacadeBP
                .consultarBpProyectoInversionPorNombre(peticion.getNombreProyecto().trim());

        if (listaProyectosMismoNombre != null && !listaProyectosMismoNombre.isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_NOMBRE_PROYECTO_EXISTE,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            return respuesta;
        }

        if (bpProyectoInversionDTOAux.getIdProyInversion() == null) {
            PddDTO pddVigenteDTO = sessionFacadeIP.consultarPddVigente();

            if (pddVigenteDTO.getIdPlanDesarrollo() != null) {
                ReglaNegocioLsDTO reglaNegocioEntidadClasificacionAL = sessionFacadeAFS
                        .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

                EntidadDTO entidadDTO = sessionFacadeAFS.consultarEntidad(peticion.getCodigoEntidad());

                if (entidadDTO.getIdLsClasificacion().equals(reglaNegocioEntidadClasificacionAL.getValor())) {
                    PdlDTO pdlVigenteDTO = sessionFacadeIP.consultarPdlVigente(peticion.getCodigoEntidad());

                    if (pdlVigenteDTO.getIdPlanLocal() != null) {
                        peticion.setIdPlanLocal(pdlVigenteDTO.getIdPlanLocal());
                    } else {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PDL_VIGENTE_INEXISTENTE,
                                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                        return respuesta;
                    }
                }

                // Se consulta el consecutivo para el proyecto de inversion
                ReglaNegocioLsDTO reglaNegocioProyInvSinInscripcion = sessionFacadeAFS
                        .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_SIN_INSCRIPCION);

                SimpleDateFormat formatter = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_DASH_DMY);
                String fechaActual = formatter.format(new Date());
                peticion.setIdLsEstado(reglaNegocioProyInvSinInscripcion.getValor());
                peticion.setVersion(0L);
                peticion.setFechaVersion(fechaActual);
                peticion.setFechaEstado(fechaActual);
                peticion.setActualizado(0L);
                peticion.setPestana("2;3;4;5;6;7;8;9;10;11;12;13;14;15");

                peticion.setIdPlanDesarrolloDistrital(pddVigenteDTO.getIdPlanDesarrollo());

                respuesta = sessionFacadeBP.guardarProyectoInversionIndentificacionProyecto(peticion);
                BpProyectoInversionDTO proyectoInversionNuevo = SerializationUtils.clone(respuesta);

                if (respuesta != null && respuesta.getIdProyInversion() != null) {

                    sessionFacadeBP.eliminarBpProyInvTiposDeIdProyectoInversion(respuesta.getIdProyInversion());

                    String[] listaIdsTipos = peticion.getIdsTipoProy().split(";");
                    StringBuilder nombresTipos = null;
                    for (String idTipoAux : listaIdsTipos) {
                        sessionFacadeBP.guardarProyInvTipo(new BpProyInvTipoDTO(
                                null, Long.parseLong(idTipoAux.trim()), respuesta.getIdProyInversion()));
                        ArgumentoListaSimpleDTO tipoProyecto = sessionFacadeAFS.consultarArgumentoListaSimplePorId(Long.parseLong(idTipoAux.trim()));
                        if (nombresTipos == null) {
                            nombresTipos = new StringBuilder(tipoProyecto.getResultado());
                        } else {
                            nombresTipos.append(",").append(tipoProyecto.getResultado());
                        }

                    }

                    // se modifica el consecutivo del proyecto de inversion

                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    respuesta.setIdsTipoProy(peticion.getIdsTipoProy());
                    if (nombresTipos != null) {
                        respuesta.setStringstipoProy(nombresTipos.toString());
                    }

                    RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                            NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                    + respuesta.getCodigoEntidad(),
                            new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                            });

                    String nombreEntidad = entidades.getObjetos().get(0).getNombre();
                    respuesta.setNombreEntidad(nombreEntidad);

                    ArgumentoListaSimpleDTO etapa = sessionFacadeAFS.consultarArgumentoListaSimplePorId(respuesta.getIdLsEtapa());
                    respuesta.setStringLsEtapa(etapa.getResultado());

                    //YA LC
                    auditoria.crearAuditoria(proyectoInversionNuevo.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                            NHSPDDConstantes.EVENTO_CREAR_PINV_IDENTIFICA_PROY);

                } else {
                    respuesta = new BpProyectoInversionDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta
                        .setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PDD_VIGENTE_INEXISTENTE,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_INCORRECTO_NOMBRE_REPETIDO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public BpProyInvAporteDTO registrarBpProyInvAporte(BpProyInvAporteDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvAporteDTO respuesta = new BpProyInvAporteDTO();

        BpProyInvAporteDTO respuestaAux;
        List<BpProyInvAporteDTO> aportesAgregados = new ArrayList<>();

        if (peticion.getIdsAportes() != null && !"".equals(peticion.getIdsAportes())) {
            String[] listaIdsAportes = peticion.getIdsAportes().split(";");

            // eliminar todas los aportes ciudados cargados de un archivo por
            // idPoryInversion
            sessionFacadeBP.eliminarTodosBpProyInvAporteCargadosArchivoPorIdProyecto(peticion.getIdProyInversion());

            List<CampoValidacionDTO> listaCampoValidacion = new ArrayList<>();

            boolean validar = true;

            boolean validarAux = false;

            for (String idAporteAux : listaIdsAportes) {
                respuestaAux = sessionFacadeBP.guardarBpProyInvAporte(new BpProyInvAporteDTO(null,
                        Long.parseLong(idAporteAux.trim()), peticion.getIdProyInversion()));
                aportesAgregados.add(respuestaAux);

                if (respuestaAux.getIdProyAporte() != null && !validarAux) {
                    validarAux = true;
                }

                if (respuestaAux.getIdProyAporte() == null) {
                    listaCampoValidacion.add(new CampoValidacionDTO(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            String.format(NHSPDDMensajes.obtenerMensaje(
                                    NHSPDDConstantes.MENSAJE_ERROR_BP_APORTE_CIUDADANO_RELACIONADO_BP_PROYECTO_INVERSION,
                                    PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()), idAporteAux.trim())));
                }
                validar = validar && (respuestaAux.getIdProyAporte() != null);
            }

            respuesta.setLstCampoValidacion(listaCampoValidacion);

            if (validar) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_RELACIONAR_BP_APORTE_CIUDADANO_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                //14Abril revisar
                auditoria.crearAuditoria(aportesAgregados.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                        NHSPDDConstantes.EVENTO_CREAR_PINV_APORTE);

            } else if (validarAux) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_RELACIONAR_BP_APORTE_CIUDADANO_CORRECTO_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                //14Abril revisar
                auditoria.crearAuditoria(aportesAgregados.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                        NHSPDDConstantes.EVENTO_CREAR_PINV_APORTE);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_RELACIONAR_BP_APORTE_CIUDADANO_INCORRECTO, PaqueteMensajeEnum.MENSAJES,
                        peticion.getLenguaje()));

            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_BP_PROY_INV_APORTE_IDS_APORTES_VACIO,
                    PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public BpAporteCiudadanoDTO registrarBPAporteCiudadano(BpAporteCiudadanoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpAporteCiudadanoDTO respuesta = sessionFacadeBP.guardarBPAporteCiudadano(peticion);
        BpAporteCiudadanoDTO guardado = SerializationUtils.clone(respuesta);
        if (respuesta != null && respuesta.getIdAporte() != null) {
            if (peticion.getIdProyInversion() != null) {
                sessionFacadeBP.guardarBpProyInvAporte(
                        new BpProyInvAporteDTO(null, respuesta.getIdAporte(), peticion.getIdProyInversion()));
            }

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_BP_APORTE_CIUDADANO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            //12Abril
            auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                    NHSPDDConstantes.EVENTO_CREAR_APORTE_CIUDADANO);

        } else {
            respuesta = new BpAporteCiudadanoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    /**
     * Metodo privado que permite setiar los valores necesarios para mostrar el
     * mensaje correspondiente en cada uno de los casos para la respuesta de las
     * peticiones
     *
     * @param respuesta             objeto al cual se le va a setiar el mensaje
     * @param codigoRespuesta       objeto de tipo Integer que representa el codigo
     *                              de la respuesta
     * @param msgRespuesta          String que representa el mensaje de respuesta
     *                              que se va a retornar
     * @param paqueteMensaje        objeto de tipo PaqueteMensajeEnum que representa
     *                              el paquete donde se encuentra el mensaje
     * @param lenguaje              String que contiene el lenguaje del mensaje
     * @param getMsgCampoValidacion lista de mensaje de las validaciones
     */
    private void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta,
                                  PaqueteMensajeEnum paqueteMensaje, String lenguaje, List<CampoValidacionDTO> getMsgCampoValidacion) {
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, paqueteMensaje, lenguaje));
        respuesta.setLstCampoValidacion(getMsgCampoValidacion);
    }

    @Override
    public BpProyInvIniciativaDTO registrarBpProyInvIniciativa(BpProyInvIniciativaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvIniciativaDTO respuesta = new BpProyInvIniciativaDTO();

        BpProyInvIniciativaDTO respuestaAux;

        if (peticion.getIdsIniciativasConcatenadas() != null && !"".equals(peticion.getIdsIniciativasConcatenadas())) {
            String[] listaIdsInciativas = peticion.getIdsIniciativasConcatenadas().split(";");

            // eliminar todas los aportes ciudados cargados de un archivo por
            // idPoryInversion
            sessionFacadeBP.eliminarTodosBpProyInvIniciativaPorIdProyInversion(peticion.getIdProyInversion());

            List<CampoValidacionDTO> listaCampoValidacion = new ArrayList<>();

            boolean validar = true;

            boolean validarAux = false;

            SimpleDateFormat formateador = new SimpleDateFormat("dd-MM-yyyy");

            for (String idIniciativaAux : listaIdsInciativas) {
                respuestaAux = sessionFacadeBP.guardarBpProyInvIniciativa(
                        new BpProyInvIniciativaDTO(null, Long.parseLong(idIniciativaAux.trim()),
                                peticion.getIdProyInversion(), formateador.format(new Date())));

                BpProyInvIniciativaDTO guardado = SerializationUtils.clone(respuestaAux);

                if (respuestaAux.getIdIniciativaInv() != null && !validarAux) {
                    validarAux = true;

                    BpProyectoInversionDTO filtroProy = new BpProyectoInversionDTO();
                    filtroProy.setIdProyInversion(respuestaAux.getIdProyInversion());
                    BpProyectoInversionDTO proyecto = sessionFacadeBP.consultarBpProyectoInversion(filtroProy);
                    respuestaAux.setStringProyInversion(proyecto.getNombreProyecto());
                    respuestaAux.setCodigoProyInversion("" + proyecto.getCodigo());
                    respuestaAux.setIdLsEstadoProyInversion("" + proyecto.getIdLsEstado());
                    respuestaAux.setStringLsEstadoProyInversion(proyecto.getStringLsEstado());
                    respuestaAux.setIdsIniciativasConcatenadas(peticion.getIdsIniciativasConcatenadas());

                    BpIniciativaCiudadanaDTO iniciativa = sessionFacadeBP.consultarBpIniciativaCiudadanaPorId(respuestaAux.getIdIniciativa());
                    respuestaAux.setStringIniciativa(iniciativa.getNombre());

                    //12Abril
                    auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                            NHSPDDConstantes.EVENTO_CREAR_PINV_INICIATIVA);
                }

                if (respuestaAux.getIdIniciativaInv() == null) {
                    listaCampoValidacion.add(new CampoValidacionDTO(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            String.format(NHSPDDMensajes.obtenerMensaje(
                                    NHSPDDConstantes.MENSAJE_ERROR_BP_INICIATIVA_CIUDADANA_RELACIONADA_BP_PROYECTO_INVERSION,
                                    PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()), idIniciativaAux.trim())));
                }

                validar = validar && (respuestaAux.getIdIniciativaInv() != null);
            }

            respuesta.setLstCampoValidacion(listaCampoValidacion);

            if (validar) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_RELACIONAR_BP_INICIATIVA_CIUDADANA_CORRECTA,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                appCoreUtil.modificarPestanasIncompletasDeProyectoInversion(peticion.getIdProyInversion(),
                        NHSPDDConstantes.TAP_PARTICIPACION_CIUDADANA);

            } else if (validarAux) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_RELACIONAR_BP_INICIATIVA_CIUDADANA_CORRECTA_INCORRECTA,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                appCoreUtil.modificarPestanasIncompletasDeProyectoInversion(peticion.getIdProyInversion(),
                        NHSPDDConstantes.TAP_PARTICIPACION_CIUDADANA);

                //12Abril revisar auditoria porque se guarda algo que no está en DB
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                        NHSPDDConstantes.EVENTO_CREAR_PINV_INICIATIVA);

            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_RELACIONAR_BP_INICIATIVA_CIUDADANA_INCORRECTA,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_BP_PROY_INV_INICIATIVA_IDS_INICIATIVAS_CONCATENADAS_VACIO,
                    PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public BpProyectoInversionDTO registrarBPProyectoInvLocaliza(
            BpProyInvLocalizaYTerritorizacionDTO bpProyInvLocalizaYTerritorizacionDTO)
            throws SpddExceptions, JsonProcessingException {

        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();

        BpProyectoInversionDTO auxBpProyectoInversionDTO = sessionFacadeBP
                .consultarProyInvPorId(bpProyInvLocalizaYTerritorizacionDTO.getIdProyInversion());

        BpProyectoInversionDTO peticionOriginal = sessionFacadeBP
                .consultarProyInvPorId(bpProyInvLocalizaYTerritorizacionDTO.getIdProyInversion());

        if (auxBpProyectoInversionDTO != null && auxBpProyectoInversionDTO.getIdProyInversion() > 0) {

            auxBpProyectoInversionDTO.setAntecedente(bpProyInvLocalizaYTerritorizacionDTO.getAntecedente());
            auxBpProyectoInversionDTO.setSituacion(bpProyInvLocalizaYTerritorizacionDTO.getSituacion());
            auxBpProyectoInversionDTO
                    .setDescripcionUniverso(bpProyInvLocalizaYTerritorizacionDTO.getDescripcionUniverso());
            auxBpProyectoInversionDTO.setCuantificacion(bpProyInvLocalizaYTerritorizacionDTO.getCuantificacion());
            auxBpProyectoInversionDTO.setIdLsUnidad(bpProyInvLocalizaYTerritorizacionDTO.getIdLsUnidad());


            respuesta = sessionFacadeBP.modificarProyectoInversionProyecto(auxBpProyectoInversionDTO);

            BpProyectoInversionDTO peticionModificada = sessionFacadeBP
                    .consultarProyInvPorId(bpProyInvLocalizaYTerritorizacionDTO.getIdProyInversion());

            //12Abril
            auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, peticionModificada), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP,
                    NHSPDDConstantes.EVENTO_MODIFICAR_REG_REL_CON_PINV);

            //ya
            ArgumentoListaSimpleDTO unidad = sessionFacadeAFS.consultarArgumentoListaSimplePorId(bpProyInvLocalizaYTerritorizacionDTO.getIdLsUnidad());
            bpProyInvLocalizaYTerritorizacionDTO.setStringLsUnidad(unidad.getResultado());
            if (respuesta.getIdProyInversion() != null) {
                //UPL
                guardarBpProyInvUpl(bpProyInvLocalizaYTerritorizacionDTO.getUplConcatenadas(), respuesta.getIdProyInversion());

                //Localizacion
                guardarBpProyInvLocalizacion(bpProyInvLocalizaYTerritorizacionDTO, respuesta);
            } else {
                respuesta = new BpProyectoInversionDTO();
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_LOCALIZA_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            }
        } else {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }
        return respuesta;
    }

    /**
     * Guarda los UPL asignadas a un proyecto de inversion
     *
     * @param bpProyInvLocalizaYTerritorizacionDTO DTO con la informacion de las
     *                                             territorizaciones
     * @param respuesta                            DTO en que se guardara la respuesta
     * @throws SpddExceptions          error general
     * @throws JsonProcessingException error al convertir a json
     */
    private void guardarBpProyInvLocalizacion(BpProyInvLocalizaYTerritorizacionDTO bpProyInvLocalizaYTerritorizacionDTO, BpProyectoInversionDTO respuesta) throws SpddExceptions, JsonProcessingException {
        GenericoDTO genericoLocaliza = sessionFacadeBP.consultarBpProyInvLocalizacionPorIdProyInv(bpProyInvLocalizaYTerritorizacionDTO.getIdProyInversion());
        TypeReference<List<BpProyInvLocalizaDTO>> typeRef = new TypeReference<List<BpProyInvLocalizaDTO>>() {
        };
        List<BpProyInvLocalizaDTO> localizaOriginal = objectMapper.convertValue(genericoLocaliza.getLstObjectsDTO(), typeRef);
        localizaOriginal.sort(Comparator.comparing(BpProyInvLocalizaDTO::getIdTerritorializacion));

        sessionFacadeBP.eliminarTodosBpProyInvLocalizaPorIdProyecto(
                bpProyInvLocalizaYTerritorizacionDTO.getIdProyInversion());
        String[] split = bpProyInvLocalizaYTerritorizacionDTO.getTerritoriosConcatenados().split(";");
        for (String g : split) {
            if (!g.equals("")) {
                BpProyInvLocalizaDTO peticion = new BpProyInvLocalizaDTO();
                peticion.setIdTerritorializacion(Long.parseLong(g));
                peticion.setIdProyInversion(bpProyInvLocalizaYTerritorizacionDTO.getIdProyInversion());

                BpProyInvLocalizaDTO bpProyInvLocalizaDTO = sessionFacadeBP
                        .guardarBPProyectoInvLocaliza(peticion);

                TerritorializacionDTO aux = sessionFacadeAFS.consultarTerritorializacionPorId(Long.valueOf(g));

                if (aux.getIdLsUpz() > 0) {
                    ArgumentoListaSimpleDTO upz = sessionFacadeAFS.consultarArgumentoListaSimplePorId(
                            aux.getIdLsUpz());
                    if (bpProyInvLocalizaYTerritorizacionDTO.getNombreUpz() == null) {
                        bpProyInvLocalizaYTerritorizacionDTO.setNombreUpz(upz.getResultado());
                    } else {
                        bpProyInvLocalizaYTerritorizacionDTO.setNombreUpz(
                                bpProyInvLocalizaYTerritorizacionDTO.getNombreUpz() + "," + upz.getResultado());
                    }
                }

                if (aux.getIdLsUpr() > 0) {
                    ArgumentoListaSimpleDTO upr = sessionFacadeAFS.consultarArgumentoListaSimplePorId(
                            aux.getIdLsUpr());
                    if (bpProyInvLocalizaYTerritorizacionDTO.getNombreUpr() == null) {
                        bpProyInvLocalizaYTerritorizacionDTO.setNombreUpr(upr.getResultado());
                    } else {
                        bpProyInvLocalizaYTerritorizacionDTO.setNombreUpr(
                                bpProyInvLocalizaYTerritorizacionDTO.getNombreUpr() + "," + upr.getResultado());
                    }
                }

                if (aux.getIdLsBarrio() > 0) {
                    ArgumentoListaSimpleDTO barrio = sessionFacadeAFS.consultarArgumentoListaSimplePorId(
                            aux.getIdLsBarrio());
                    if (bpProyInvLocalizaYTerritorizacionDTO.getNombreBarrio() == null) {
                        bpProyInvLocalizaYTerritorizacionDTO.setNombreBarrio(barrio.getResultado());
                    } else {
                        bpProyInvLocalizaYTerritorizacionDTO.setNombreBarrio(
                                bpProyInvLocalizaYTerritorizacionDTO.getNombreBarrio() + "," + barrio.getResultado());
                    }
                }

                if (aux.getIdLsVereda() > 0) {
                    ArgumentoListaSimpleDTO vereda = sessionFacadeAFS.consultarArgumentoListaSimplePorId(
                            aux.getIdLsVereda());
                    if (bpProyInvLocalizaYTerritorizacionDTO.getNombreVereda() == null) {
                        bpProyInvLocalizaYTerritorizacionDTO.setNombreVereda(vereda.getResultado());
                    } else {
                        bpProyInvLocalizaYTerritorizacionDTO.setNombreVereda(
                                bpProyInvLocalizaYTerritorizacionDTO.getNombreVereda() + "," + vereda.getResultado());
                    }
                }

                if (bpProyInvLocalizaDTO != null && bpProyInvLocalizaDTO.getIdProyLocaliza() != null) {
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_TAB_IDENTIFICACION_PROBLEMA,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

                    TerritorializacionDTO territorializacionDTO = sessionFacadeAFS.consultarTerritorializacionPorId(Long.parseLong(g));
                    respuesta.setIdLsLocalidad(territorializacionDTO.getIdLsLocalidad());
                    respuesta.setIdTerritorializacion(Long.parseLong(g));

                } else {
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_LOCALIZA_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                }
            }
        }

        genericoLocaliza = sessionFacadeBP.consultarBpProyInvLocalizacionPorIdProyInv(bpProyInvLocalizaYTerritorizacionDTO.getIdProyInversion());
        List<BpProyInvLocalizaDTO> localizaModificado = objectMapper.convertValue(genericoLocaliza.getLstObjectsDTO(), typeRef);
        localizaModificado.sort(Comparator.comparing(BpProyInvLocalizaDTO::getIdTerritorializacion));

        //12Abril
        auditoria.crearAuditoria(localizaOriginal.toString(), auditoria.obtenerDiferencias(localizaOriginal, localizaModificado), NHSPDDConstantes.TRANSACCION_CREAR_BP,
                NHSPDDConstantes.EVENTO_CREAR_PINV_LOCALIZA);
    }

    /**
     * Guarda los UPL asignadas a un proyecto de inversion
     *
     * @param uplConcatenadas identificadores de las UPL concatenados
     * @param idProyInversion identificador del proyecto de inversion
     * @throws SpddExceptions error general
     */
    private void guardarBpProyInvUpl(String uplConcatenadas, Long idProyInversion) throws SpddExceptions {
        sessionFacadeBP.eliminarBpProyInvUplsPorIdProyectoInversion(idProyInversion);
        String[] upl = uplConcatenadas.split(";");
        for (String u : upl) {
            BpProyInvUplDto bpProyInvUplDTO = new BpProyInvUplDto();
            bpProyInvUplDTO.setIdProyInversion(idProyInversion);
            bpProyInvUplDTO.setIdLsUpl(Long.parseLong(u));
            sessionFacadeBP.guardarProyInvUpl(bpProyInvUplDTO);
        }
    }

    @Override
    public BpProyInvEspecifDTO registrarBpProyInvEspecif(BpProyInvEspecifDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        peticion.setEstadoBalanceo(NHSPDDConstantes.BP_PROY_INV_ESPECIF_CREADO);
        BpProyInvEspecifDTO respuesta = sessionFacadeBP.guardarBpProyInvEspecif(peticion);
        BpProyInvEspecifDTO guardado = SerializationUtils.clone(respuesta);
        if (respuesta.getIdProyObjEspecif() != null) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_ESPECIF_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);

            //12Abril
            auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                    NHSPDDConstantes.EVENTO_CREAR_PINV_ESPECIF);
        } else {
            respuesta = new BpProyInvEspecifDTO();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(),
                    null);
        }
        return respuesta;
    }

    @Override
    public BpProyInvMetaPlanDTO registrarBpProyInvMetaPlan(BpProyInvMetaPlanDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvMetaPlanDTO respuesta = sessionFacadeBP.guardarBpProyInvMetaPlan(peticion);
        BpProyInvMetaPlanDTO guardado = SerializationUtils.clone(respuesta);
        if (respuesta.getIdProyMetaPlan() != null) {
            respuesta.setComplementoMetaProducto(peticion.getComplementoMetaProducto());

            if (peticion.getIdsMetaProductoIndicadorConcatenados() != null
                    && !"".equals(peticion.getIdsMetaProductoIndicadorConcatenados())) {
                sessionFacadeBP.eliminarTodosBpProyInvMpIndPorIdProyMetaPlan(peticion.getIdProyMetaPlan());
                String[] idsIndicadoresMetaProducto = peticion.getIdsMetaProductoIndicadorConcatenados()
                        .split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

                for (String idIndicadorMetaProductoAux : idsIndicadoresMetaProducto) {
                    sessionFacadeBP.guardarBpProyInvMpIndDTO(new BpProyInvMpIndDTO(null, respuesta.getIdProyMetaPlan(),
                            Long.parseLong(idIndicadorMetaProductoAux.trim())));

                }
            }

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_META_PLAN_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            //12Abril
            auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                    NHSPDDConstantes.EVENTO_CREAR_PINV_META_PLAN);
        } else {
            respuesta = new BpProyInvMetaPlanDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_ASOCIACION_EXISTENTE_META_PLAN,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public BpProyInvProductoDTO registrarBpProyInvProducto(BpProyInvProductoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvProductoDTO respuesta = new BpProyInvProductoDTO();

        if (validarBpProyInvProducto(peticion)) {
            respuesta = sessionFacadeBP.guardarBpProyInvProducto(peticion);
            if (respuesta.getIdProducto() != null) {
                respuesta.setStringLsDenominacion(peticion.getStringLsDenominacion());

                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_PRODUCTO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

                //12Abril
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                        NHSPDDConstantes.EVENTO_CREAR_PINV_PRODUCTO);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_VALIDACION_ASOCIACION_EXISTENTE_PRODUCTO, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }
        } else {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_PRODUCTO_INCORRECTO,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        }

        return respuesta;
    }

    /**
     * Metodo que permite validar el registro de un BpProyInvProducto segun la
     * siguiente regla de negocio: un producto puede estar asociado a varias metas
     * plan, siempre y cuando las metas plan sean del mismo objetivo especifico.
     *
     * @param peticion objeto de tipo BpProyInvProductoDTO que contien la
     *                 informacion necesaria para hacer validacion
     * @return un boolean que determina si es valido o no registrar el
     * BpProyInvProducto
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean validarBpProyInvProducto(BpProyInvProductoDTO peticion) throws SpddExceptions {
        boolean retorno;

        BpProyInvMetaPlanDTO bpProyInvMetaPlanDTOAux = sessionFacadeBP
                .consultarBpProyInvMetaPlanPorId(peticion.getIdProyMetaPlan());
        GenericoDTO respuestaBpProyInvProductoDTO = sessionFacadeBP
                .consultarTodosBpProyInvProductoPorIdLsDenominacionYProyecto(peticion.getIdLsDenominacion(), bpProyInvMetaPlanDTOAux.getIdProyInversion());

        TypeReference<List<BpProyInvProductoDTO>> typeBpProyInvProductoDTO = new TypeReference<List<BpProyInvProductoDTO>>() {
        };
        List<BpProyInvProductoDTO> listaBpProyInvProductoDTO = objectMapper
                .convertValue(respuestaBpProyInvProductoDTO.getLstObjectsDTO(), typeBpProyInvProductoDTO);

        if (listaBpProyInvProductoDTO.isEmpty()) {
            retorno = true;
        } else {
            retorno = true;
            for (BpProyInvProductoDTO bpProyInvProductoDTOAux : listaBpProyInvProductoDTO) {
                retorno = retorno && bpProyInvProductoDTOAux.getIdProyObjEspecif()
                        .equals(bpProyInvMetaPlanDTOAux.getIdProyObjEspecif());
            }
        }

        return retorno;
    }

    @Override
    public BpProyInvActividadDTO registrarBpProyInvActividad(BpProyInvActividadDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        BpProyInvActividadDTO respuesta = new BpProyInvActividadDTO();

        /*
         * Validar la unicidad de la actividad por el proceso y la descripcion
         */
        BpProyInvProductoDTO bpProyInvProductoDTO = sessionFacadeBP
                .consultarBpProyInvProductoPorId(peticion.getIdProducto());
        BpProyInvActividadDTO bpProyInvActividadDTOAux = sessionFacadeBP
                .consultarBpProyInvActividadPorProcesoYDescripcionDeProyectoInversion(peticion.getProceso(),
                        peticion.getDescripcion(), bpProyInvProductoDTO.getIdProyInversion());

        if (bpProyInvActividadDTOAux.getIdActividad() == null) {
            respuesta = sessionFacadeBP.guardarBpProyInvActividad(peticion);
            if (respuesta.getIdActividad() != null) {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_ACTIVIDAD_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

                //12Abril
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                        NHSPDDConstantes.EVENTO_CREAR_PINV_ACTIVIDAD);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_VALIDACION_ASOCIACION_EXISTENTE_ACTIVIDAD, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }
        } else {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_VALIDACION_ASOCIACION_EXISTENTE_ACTIVIDAD, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
            // La actividad ya está asociada a un producto
        }

        return respuesta;
    }

    @Override
    public BpProyInvFinanciaDTO registrarBpProyInvFinancia(BpProyInvFinanciaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvFinanciaDTO respuesta = new BpProyInvFinanciaDTO();
        BpProyectoInversionDTO auxBpProyectoInversionDTO = sessionFacadeBP
                .consultarProyInvPorId(peticion.getIdProyInversion());

        if (auxBpProyectoInversionDTO != null) {
            if (auxBpProyectoInversionDTO.getIdProyInversion() != null) {
                String[] idsLsFuentes = peticion.getIdsLsfuentes().split(";");
                List<String> listaidsLsFuentes = Arrays.asList(idsLsFuentes);
                boolean bandera = true;

                for (String idLsFuente : listaidsLsFuentes) {
                    BpProyInvFinanciaDTO auxBpProyInvFinanciaDTO = sessionFacadeBP
                            .consultarProyInvFinanciaPorIdLSFuYIdProy(Long.parseLong(idLsFuente),
                                    peticion.getIdProyInversion());
                    if (auxBpProyInvFinanciaDTO.getIdFuente() != null) {
                        bandera = false;
                        break;
                    }
                }

                if (Boolean.TRUE.equals(bandera)) {
                    listaidsLsFuentes.forEach(idFuente -> {
                        peticion.setIdLsFuente(Long.parseLong(idFuente));
                        try {
                            BpProyInvFinanciaDTO respuesta2 = sessionFacadeBP.registrarBpProyInvFinancia(peticion);
                            BpProyInvFinanciaDTO guardado = SerializationUtils.clone(respuesta2);
                            if (respuesta2.getIdFuente() != null) {
                                BpProyInvAnualizaDTO auxBpProyInvAnualizaDTO = new BpProyInvAnualizaDTO();
                                auxBpProyInvAnualizaDTO.setIdFuente(respuesta2.getIdFuente());
                                // registrar los Proy_Inv_Anualiza
                                if (peticion.getMontoAnio1() != null && peticion.getVigencia1() != null) {
                                    auxBpProyInvAnualizaDTO.setMonto(peticion.getMontoAnio1());
                                    auxBpProyInvAnualizaDTO.setVigencia(peticion.getVigencia1());
                                    sessionFacadeBP.registrarBpProyInvAnualiza(auxBpProyInvAnualizaDTO);
                                }
                                if (peticion.getMontoAnio2() != null && peticion.getVigencia2() != null) {
                                    auxBpProyInvAnualizaDTO.setMonto(peticion.getMontoAnio2());
                                    auxBpProyInvAnualizaDTO.setVigencia(peticion.getVigencia2());
                                    sessionFacadeBP.registrarBpProyInvAnualiza(auxBpProyInvAnualizaDTO);
                                }
                                if (peticion.getMontoAnio3() != null && peticion.getVigencia3() != null) {
                                    auxBpProyInvAnualizaDTO.setMonto(peticion.getMontoAnio3());
                                    auxBpProyInvAnualizaDTO.setVigencia(peticion.getVigencia3());
                                    sessionFacadeBP.registrarBpProyInvAnualiza(auxBpProyInvAnualizaDTO);
                                }
                                if (peticion.getMontoAnio4() != null && peticion.getVigencia4() != null) {
                                    auxBpProyInvAnualizaDTO.setMonto(peticion.getMontoAnio4());
                                    auxBpProyInvAnualizaDTO.setVigencia(peticion.getVigencia4());
                                    sessionFacadeBP.registrarBpProyInvAnualiza(auxBpProyInvAnualizaDTO);
                                }
                                if (peticion.getMontoAnio5() != null && peticion.getVigencia5() != null) {
                                    auxBpProyInvAnualizaDTO.setMonto(peticion.getMontoAnio5());
                                    auxBpProyInvAnualizaDTO.setVigencia(peticion.getVigencia5());
                                    sessionFacadeBP.registrarBpProyInvAnualiza(auxBpProyInvAnualizaDTO);
                                }
                                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                        NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_FINANCIA_CORRECTO,
                                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                                //12Abril
                                auditoria.crearAuditoria(guardado.toString(), "",
                                        NHSPDDConstantes.TRANSACCION_CREAR_BP,
                                        NHSPDDConstantes.EVENTO_CREAR_PINV_FINANCIA);
                            } else {
                                // si no se registra el el pro de financiacion por claves
                                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                        NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_FINANCIA_INCORRECTO,
                                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                            }

                        } catch (JsonProcessingException | SpddExceptions e) {
                            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                    NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_FINANCIA_INCORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                        }

                    });

                } else {

                    // si el proyecto no existe o el argumento no existe
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_FINANCIA_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

                }

            } else {
                // si el proyecto no existe o el argumento no existe
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_FINANCIA_PROYECTO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            }
        } else {

            // si no se envian los idsLsFuentes
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_FINANCIA_IDS_FUENTES,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        }
        return respuesta;
    }

    @Override
    public BpProyInvPoblacionDTO registrarBpProyInvPoblacionAsociadoaProyInv(BpProyInvPoblacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        BpProyInvPoblacionDTO respuesta = new BpProyInvPoblacionDTO();

        BpProyInvPoblacionDTO respuestaAuxUnicidad;
        ReglaNegocioLsDTO llave = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_NO_IDENTIFICA_GRUPO_ETARIO);
        BpProyInvPoblacionDTO aux = new BpProyInvPoblacionDTO();
        aux.setIdLsEtario(llave.getValor());
        aux.setIdProyInversion(peticion.getIdProyInversion());
        BpProyInvPoblacionDTO validarNoIdentifica = sessionFacadeBP.consultarBpProyInvPoblacionUnicidad(aux);
        if (validarNoIdentifica.getIdPoblacion() != null) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_PROY_NO_IDENTIFICA, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(),
                    null);
            return respuesta;
        }
        // Validacion existencia proyecto de inversion
        BpProyectoInversionDTO dtoAuxExistenciaProyInv = new BpProyectoInversionDTO();
        dtoAuxExistenciaProyInv.setIdProyInversion(peticion.getIdProyInversion());
        BpProyectoInversionDTO respuestaExistenciaProyInv = sessionFacadeBP
                .consultarBpProyectoInversion(dtoAuxExistenciaProyInv);

        if (respuestaExistenciaProyInv.getIdProyInversion() == null) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_PROY_INV_NO_EXISTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(),
                    null);
            return respuesta;
        }

        // Validacion de unicidad antes de agregar
        respuestaAuxUnicidad = new BpProyInvPoblacionDTO();
        respuestaAuxUnicidad.setIdLsEtario(peticion.getIdLsEtario());
        respuestaAuxUnicidad.setIdProyInversion(peticion.getIdProyInversion());

        respuestaAuxUnicidad = sessionFacadeBP.consultarBpProyInvPoblacionUnicidad(respuestaAuxUnicidad);

        if (!Boolean.TRUE.equals(respuestaAuxUnicidad.getValidacionUnicidad())) {
            mensajeRespuesta(respuestaAuxUnicidad, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                    respuestaAuxUnicidad.getLenguaje(), null);
            return respuestaAuxUnicidad;
        }

        respuesta = sessionFacadeBP.guardarBpProyInvPoblacion(peticion);

        if (respuesta.getIdPoblacion() != null) {

            if (respuesta.getIdLsEtario().equals(llave.getValor())) {
                TypeReference<List<BpProyInvPoblacionDTO>> typeBpProyInvPoblacionDTO = new TypeReference<List<BpProyInvPoblacionDTO>>() {
                };
                TypeReference<List<BpProyInvEtnicoDTO>> typeBpProyInvEtnicoDTO = new TypeReference<List<BpProyInvEtnicoDTO>>() {
                };
                GenericoDTO listaPoblacionesGenerico = sessionFacadeBP.consultarGruposEtarios(peticion);
                List<BpProyInvPoblacionDTO> listaPoblaciones = objectMapper
                        .convertValue(listaPoblacionesGenerico.getLstObjectsDTO(), typeBpProyInvPoblacionDTO);
                if (!listaPoblaciones.isEmpty()) {
                    for (BpProyInvPoblacionDTO bpProyInvPoblacionDTO : listaPoblaciones) {
                        if (!bpProyInvPoblacionDTO.getIdLsEtario().equals(llave.getValor())) {
                            BpProyInvEtnicoDTO grupos = new BpProyInvEtnicoDTO();
                            grupos.setIdPoblacion(bpProyInvPoblacionDTO.getIdPoblacion());
                            GenericoDTO listaGruposGenerico = sessionFacadeBP
                                    .consultarTodosProyInvEtnicoAsociadosAProyectoInversion(grupos);
                            List<BpProyInvEtnicoDTO> listaGrupos = objectMapper
                                    .convertValue(listaGruposGenerico.getLstObjectsDTO(), typeBpProyInvEtnicoDTO);
                            if (!listaGrupos.isEmpty()) {
                                for (BpProyInvEtnicoDTO bpProyInvEtnicoDTO : listaGrupos) {
                                    BpProyInvEtnicoDTO eliminar = new BpProyInvEtnicoDTO();
                                    eliminar.setIdEtnico(bpProyInvEtnicoDTO.getIdEtnico());
                                    sessionFacadeBP.eliminarBpProyInvEtnico(eliminar);
                                }
                                sessionFacadeBP.eliminarBpProyInvPoblacion(bpProyInvPoblacionDTO);
                            } else {
                                sessionFacadeBP.eliminarBpProyInvPoblacion(bpProyInvPoblacionDTO);
                            }
                        }
                    }
                }
            }
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_CREACION_GRUPO_ETARIO_EXITOSO, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);

            //12Abril
            auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                    NHSPDDConstantes.EVENTO_CREAR_POB_ASOCIADA_PINV);

        } else {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    @Override
    public BpProyInvEtnicoDTO registrarBpProyInvEtnico(BpProyInvEtnicoDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        BpProyInvEtnicoDTO respuesta = new BpProyInvEtnicoDTO();

        BpProyInvEtnicoDTO respuestaAuxUnicidad = new BpProyInvEtnicoDTO();
        respuestaAuxUnicidad.setIdLsEtnico(peticion.getIdLsEtnico());
        respuestaAuxUnicidad.setIdPoblacion(peticion.getIdPoblacion());

        // validacion de unicidad
        respuestaAuxUnicidad = sessionFacadeBP.consultarBpProyInvEtnicoUnicidad(respuestaAuxUnicidad);

        if (!Boolean.TRUE.equals(respuestaAuxUnicidad.getValidacionUnicidad())) {

            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(),
                    null);
            return respuesta;
        } else {
            BpProyInvPoblacionDTO auxConsultaProyInvPoblacion = new BpProyInvPoblacionDTO();
            auxConsultaProyInvPoblacion.setIdPoblacion(peticion.getIdPoblacion());

            auxConsultaProyInvPoblacion = sessionFacadeBP.consultarBpProyInvPoblacion(auxConsultaProyInvPoblacion);

            if (auxConsultaProyInvPoblacion.getIdPoblacion() == null) {
                // El registro asociado padre (BpProyInvPoblacion) no existe

                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_CREACION_GRUPO_ETNICO_PROY_INV_POBLACION_NO_EXISTE,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                return respuesta;
            }

            BigInteger numeroPeticion = new BigInteger(peticion.getNumero().toString());

            if (numeroPeticion.compareTo(auxConsultaProyInvPoblacion.getNumero()) < 0
                    || numeroPeticion.compareTo(auxConsultaProyInvPoblacion.getNumero()) == 0) {
                // No incumple la regla de negocio
                respuesta = sessionFacadeBP.guardarBpProyInvEtnico(peticion);

                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_CREACION_GRUPO_ETNICO_EXITOSO, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);

                //12Abril
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                        NHSPDDConstantes.EVENTO_CREAR_PINV_ETNICO);

                return respuesta;

            } else {
                // Se viola la regla de negocio
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_CREACION_GRUPO_ETNICO_PROY_INV_POBLACION_NUMERO_NO_VALIDO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

            }

        }

        return respuesta;
    }

    @Override
    public BpProyInvPoliticaDTO registrarBpProyInvPolitica(BpProyInvPoliticaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvPoliticaDTO respuesta = sessionFacadeBP.guardarBpProyInvPolitica(peticion);
        BpProyInvPoliticaDTO creado = SerializationUtils.clone(respuesta);
        if (respuesta.getIdProyPolitica() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_CREAR_RELACION_PROYECTOINVERSION_CON_POLITICAPUBLICA_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            //ya
            BpProyInvPoliticaDTO bpProyInvPoliticaDTO = sessionFacadeBP
                    .consultarBpProyInvPoliticaPorId(respuesta.getIdProyPolitica());

            BpProyInvPoliticaDTO peticionOriginal = SerializationUtils.clone(bpProyInvPoliticaDTO);
            PddPoliticaPublicaDTO filtroPolitica = new PddPoliticaPublicaDTO();
            filtroPolitica.setIdPolPub(respuesta.getIdPolPub());
            GenericoDTO politicaPublica = sessionFacadeIP.consultarTodosPddPoliticaPublicaFiltrado(filtroPolitica);
            TypeReference<List<PddPoliticaPublicaDTO>> typePddPoliticaPublicaDTO = new TypeReference<List<PddPoliticaPublicaDTO>>() {
            };
            List<PddPoliticaPublicaDTO> listaPoliticaPublica = objectMapper.convertValue(politicaPublica.getLstObjectsDTO(), typePddPoliticaPublicaDTO);
            respuesta.setStringProyInversion(peticionOriginal.getStringProyInversion());
            respuesta.setStringPolPub(listaPoliticaPublica.get(0).getPolitica());
            BpProyectoInversionDTO filtroProy = new BpProyectoInversionDTO();
            filtroProy.setIdProyInversion(respuesta.getIdProyInversion());
            BpProyectoInversionDTO proyecto = sessionFacadeBP.consultarBpProyectoInversion(filtroProy);
            respuesta.setStringProyInversion(proyecto.getNombreProyecto());
            //12Abril
            auditoria.crearAuditoria(creado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                    NHSPDDConstantes.EVENTO_CREAR_PINV_POLITICA);
        } else {
            respuesta = new BpProyInvPoliticaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public BpProyInvLineaDTO registrarBpProyInvLinea(BpProyInvLineaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvLineaDTO respuesta = sessionFacadeBP.guardarBpProyInvLinea(peticion);
        BpProyInvLineaDTO creado = SerializationUtils.clone(respuesta);
        if (respuesta.getIdProyLinea() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_CREAR_RELACION_PROYECTOINVERSION_CON_LINEAINVERSION_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            BpProyectoInversionDTO filtroProy = new BpProyectoInversionDTO();
            filtroProy.setIdProyInversion(respuesta.getIdProyInversion());
            BpProyectoInversionDTO proyecto = sessionFacadeBP.consultarBpProyectoInversion(filtroProy);
            respuesta.setStringProyInversion(proyecto.getNombreProyecto());

            LineaDeInversionDTO linea = sessionFacadeAFS.consultarLineaDeInversionPorId(respuesta.getIdLineaInversion());
            respuesta.setStringLineaInversion(linea.getDescripcion());
            respuesta.setIdLsSectorLineaInversion(linea.getIdLsSector());
            respuesta.setConceptoLineaInversion(linea.getConcepto());

            ArgumentoListaSimpleDTO sectorArgumento = sessionFacadeAFS.consultarArgumentoListaSimplePorId(linea.getIdLsSector());
            respuesta.setStringLsSectorLineaInversion(sectorArgumento.getResultado());

            //12Abril
            auditoria.crearAuditoria(creado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                    NHSPDDConstantes.EVENTO_CREAR_PINV_LINEA);
        } else {
            respuesta = new BpProyInvLineaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public BpProyInvFileArbolDTO guardarBpProyInvFileArbol(BpProyInvFileArbolDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        peticion.setFecha(format.format(new Date()));
        peticion.setIdArchUcm("1");
        GenericoDTO listaArchivos = sessionFacadeBP.obtenerBpProyInvFileArbolPorIdProy(peticion.getIdProyInversion());
        if (listaArchivos.getLstObjectsDTO().isEmpty()) {
            peticion.setConsecutivo(1L);
        } else {
            BpProyInvFileArbolDTO aux = (BpProyInvFileArbolDTO) listaArchivos.getLstObjectsDTO()
                    .get(listaArchivos.getLstObjectsDTO().size() - 1);
            peticion.setConsecutivo(aux.getConsecutivo() + 1);
        }

        BpProyInvFileArbolDTO respuesta;

        // Valido que el peso sea menor a 1MB
        if (peticion.getPeso() <= 1024) {
            respuesta = sessionFacadeBP.guardarBpProyInvFileArbol(peticion);
            BpProyInvFileArbolDTO guardado = SerializationUtils.clone(respuesta);
            if (respuesta.getIdArchivoArbol() != null) {

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_CREAR_RELACION_PROYECTOINVERSION_CON_FILE_ARBOL_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                //12Abril
                auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                        NHSPDDConstantes.EVENTO_CREAR_PINV_FILE_ARBOL);

            } else {
                respuesta = new BpProyInvFileArbolDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            respuesta = new BpProyInvFileArbolDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ARCHIVO_SUPERA_TAMANIO_PERMITIDO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public BpProyInvPmrDTO registrarBpProyInvPmr(BpProyInvPmrDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvPmrDTO respuesta = sessionFacadeBP.guardarBpProyInvPmr(peticion);
        BpProyInvPmrDTO guardado = SerializationUtils.clone(respuesta);
        if (respuesta.getIdProyPmr() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_CREAR_RELACION_PROYECTOINVERSION_CON_PDDMRINDICADOR_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            PddMRIndicadorDTO mr = sessionFacadeIP.obtenerPddMRIndicadorPorId(respuesta.getIdIndMr());
            respuesta.setIdIndMrIdIndicador(mr.getIdIndicador());

            PddIndicadorDTO indicador = sessionFacadeIP.consultarPddIndicadorPorId(mr.getIdIndicador());
            respuesta.setIdIndMrStringIndicador(indicador.getNombre());

            BpProyectoInversionDTO filtroProy = new BpProyectoInversionDTO();
            filtroProy.setIdProyInversion(respuesta.getIdProyInversion());
            BpProyectoInversionDTO proyecto = sessionFacadeBP.consultarBpProyectoInversion(filtroProy);
            respuesta.setStringProyInversion(proyecto.getNombreProyecto());

            respuesta.setIdIndMrIdMetaResultadol(mr.getIdMetaResultado());
            //12Abril
            auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                    NHSPDDConstantes.EVENTO_CREAR_PINV_PMR);
        } else {
            respuesta = new BpProyInvPmrDTO();

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public BpProyInvObraPotDTO registrarBpProyInvObraPot(BpProyInvObraPotDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvObraPotDTO respuesta = sessionFacadeBP.guardarBpProyInvObraPot(peticion);
        BpProyInvObraPotDTO guardado = SerializationUtils.clone(respuesta);
        if (respuesta.getIdPiObraPot() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_CREAR_RELACION_PROYECTOINVERSION_CON_POTOBRA_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            BpProyectoInversionDTO proyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion());
            String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
            entidad.agregarToken(token.substring(6));
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + proyectoInversionDTO.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);

            ConfiguracionNotificacionDTO configuracionNotificacionDTO =
                    sessionFacadeAFS.consultarConfiguracionNotificacionPorOperacionOrigenYModulo(NHSPDDConstantes.OPERACION_ASOCIAR_PROYECTO_POT, NHSPDDConstantes.MODULO_BP);

            String codigoProyecto = proyectoInversionDTO.getCodigoProyecto() != null
                    ? "" + proyectoInversionDTO.getCodigoProyecto()
                    : NHSPDDConstantes.VALUE_SIN_DATOS;
            String mensaje = String.format(configuracionNotificacionDTO.getMensaje(),
                    codigoProyecto, proyectoInversionDTO.getNombreProyecto(),
                    proyectoInversionDTO.getCodigoEntidad(), entidadDTO.getCodigoEntidad());

            appCoreUtil.generarAlertasAutomaticasEntidadEspecificaExternosInternos(NHSPDDConstantes.ROL_SPDD_CERTIFICA_POT,
                    NHSPDDConstantes.OPERACION_ASOCIAR_PROYECTO_POT, NHSPDDConstantes.MODULO_BP, mensaje, null, proyectoInversionDTO.getCodigoEntidad(), null, null);

            //12Abril
            auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                    NHSPDDConstantes.EVENTO_CREAR_PINV_OBRA_POT);
        } else {
            respuesta = new BpProyInvObraPotDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public BpProyInvComponenteDTO registrarBpProyInvComponente(BpProyInvComponenteDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        peticion.setGuardado(0L);
        BpProyInvComponenteDTO respuesta = peticion;

        // en el caso de que no sea de tipo APP
        // validar alguna unicidad de actividad con producto
        BpProyInvComponenteDTO validarUnicidad = sessionFacadeBP.obtenerPorIdProyectoPorIdProductoPorIdActividad(
                peticion.getIdProyInversion(), peticion.getIdProducto(), peticion.getIdActividad(),
                peticion.getIdLsInsumo());

        if (validarUnicidad != null && validarUnicidad.getIdComponenteInv() != null) {
            // Ya existe una relacion
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

        } else {
            // validaar campos y guardar
            if (peticion.getValor1() != null && peticion.getVigencia1() != null) {
                // Guadramos el padre
                BpProyInvComponenteDTO padre = sessionFacadeBP.guardarBpProyInvComponente(peticion);
                BpProyInvComponenteDTO guardado = SerializationUtils.clone(padre);
                if (padre != null) {

                    // Guardamos hijos asociados al padre
                    BpProyInvFlujoDTO hijo = new BpProyInvFlujoDTO();
                    hijo.setIdComponenteInv(padre.getIdComponenteInv());
                    hijo.setVigencia(peticion.getVigencia1());
                    hijo.setValor(peticion.getValor1());
                    sessionFacadeBP.guardarBpProyInvFlujo(hijo);

                    if (peticion.getValor2() != null && peticion.getVigencia2() != null) {
                        hijo.setVigencia(peticion.getVigencia2());
                        hijo.setValor(peticion.getValor2());
                        sessionFacadeBP.guardarBpProyInvFlujo(hijo);
                    }

                    if (peticion.getValor3() != null && peticion.getVigencia3() != null) {
                        hijo.setVigencia(peticion.getVigencia3());
                        hijo.setValor(peticion.getValor3());
                        sessionFacadeBP.guardarBpProyInvFlujo(hijo);
                    }

                    if (peticion.getValor4() != null && peticion.getVigencia4() != null) {
                        hijo.setVigencia(peticion.getVigencia4());
                        hijo.setValor(peticion.getValor4());
                        sessionFacadeBP.guardarBpProyInvFlujo(hijo);
                    }

                    if (peticion.getValor5() != null && peticion.getVigencia5() != null) {
                        hijo.setVigencia(peticion.getVigencia5());
                        hijo.setValor(peticion.getValor5());
                        sessionFacadeBP.guardarBpProyInvFlujo(hijo);
                    }

                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_CREAR_BP_PROY_INV_COMPONENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);

                    //12Abril
                    auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                            NHSPDDConstantes.EVENTO_CREAR_PINV_COMPONENTE);

                } else {

                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);

                }

            } else {
                // no tiene minimo una vigencia
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            }

        }

        return respuesta;

    }

    @Override
    public BpProyInvPosteriorDTO guardarBpProyInvPosterior(BpProyInvPosteriorDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        // validar si el proyecto de inversion existe
        BpProyectoInversionDTO proyectoInv = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion());
        peticion.setGuardado(0L);
        BpProyInvPosteriorDTO respuesta = peticion;

        if (proyectoInv.getIdProyInversion() != null) {

            if (validarBpProyInvPosterior(peticion)) {
                respuesta = sessionFacadeBP.guardarBpProyInvPosterior(peticion);
                BpProyInvPosteriorDTO guardado = SerializationUtils.clone(respuesta);

                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_CORRECTO_CREAR_BP_PROY_INV_POSTERIOR, PaqueteMensajeEnum.MENSAJES,
                        peticion.getLenguaje(), null);

                //12Abril
                auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                        NHSPDDConstantes.EVENTO_CREAR_PINV_POSTERIOR);

            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_INCORRECTO_CREAR_BP_PROY_INV_POSTERIOR, PaqueteMensajeEnum.MENSAJES,
                        peticion.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_OBTENER_PROYECTO_INVERSION_NO_DISPONIBLE, PaqueteMensajeEnum.MENSAJES,
                    peticion.getLenguaje(), null);
        }

        return respuesta;

    }

    /**
     * Metodo que permite validar si el año que se quiere registrar si es un año
     * posterior de acuerdo a los años del pdd o pdl asociado al proyecto de
     * inversion que se esta trabajando.
     *
     * @param peticion objeto de tipo BpProyInvPosteriorDTO con la informacion a
     *                 registrar
     * @return un true si es un año posterior al del pdd o pdl segun el caso, o
     * false de lo contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean validarBpProyInvPosterior(BpProyInvPosteriorDTO peticion) throws SpddExceptions {
        GenericoDTO aniosRegistrados = sessionFacadeBP.consultarTodosBpProyInvPosteriorAsociadosAProyectoInversion(peticion);
        List<BpProyInvPosteriorDTO> listaPosteriores = objectMapper.convertValue(aniosRegistrados.getLstObjectsDTO(),
                typeReferenceListBpProyInvPosteriorDTO);
        AtomicBoolean estarepetido = new AtomicBoolean(false);
        listaPosteriores.forEach(anio -> {
            if (anio.getYear().equals(peticion.getYear())) {
                estarepetido.set(true);
            }
        });
        if (estarepetido.get()) {
            return false;
        } else {
            BpProyectoInversionDTO proyectoInv = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion());
            boolean validador = false;
            if (proyectoInv.getIdProyInversion() != null) {
                ReglaNegocioLsDTO reglaLsClasificacionAlcaldiaLocal = sessionFacadeAFS
                        .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
                Long yearFinalPlan;
                if (proyectoInv.getIdLsClasificacionEntidad().equals(reglaLsClasificacionAlcaldiaLocal.getValor())) {
                    PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(proyectoInv.getIdPlanLocal());
                    yearFinalPlan = new Long(pdlDTO.getYearFinal());
                } else {
                    PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(proyectoInv.getIdPlanDesarrolloDistrital());
                    yearFinalPlan = new Long(pddDTO.getYearFinal());
                }

                if (peticion.getYear() > yearFinalPlan) {
                    validador = true;
                }
            }

            return validador;
        }
    }

    @Override
    public BpProyInvFuturaDTO guardarBpProyInvFutura(BpProyInvFuturaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        // validar si el proyecto de inversion existe
        BpProyectoInversionDTO proyectoInv = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion());
        BpProyInvFuturaDTO respuesta = peticion;

        if (proyectoInv.getIdProyInversion() != null) {

            // Se elimina validacion si existe inversion futura por numero (redmine # 38773)
//        BpProyInvFuturaDTO auxValidar = sessionFacadeBP
//                .consultarBpProyInvFUturaPorNumeroYIDproyInv(peticion.getIdProyInversion(), peticion.getNumero());

            respuesta = sessionFacadeBP.guardarBpProyInvFutura(peticion);
            BpProyInvFuturaDTO guardado = SerializationUtils.clone(respuesta);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CORRECTO_CREAR_BP_PROY_INV_FUTURA,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            //12Abril
            auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                    NHSPDDConstantes.EVENTO_CREAR_PINV_FUTURA);

        } else {

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PROYECTO_INVERSION_NO_DISPONIBLE,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public BpProyInvFileFormulaDTO registrarBPProyInvFileFormula(BpProyInvFileFormulaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd");
        peticion.setFecha(date.format(new Date()));

        BpProyInvFileFormulaDTO respuesta = peticion;

        BpProyInvFileFormulaDTO fileFormulaAux = sessionFacadeBP
                .consultarProyInvFileFormulaPorIdroyInv(peticion.getIdProyInversion());

        BpProyectoInversionDTO bpProyectioInversionDTO;

        if (peticion.getIdProyInversion() != null) {
            bpProyectioInversionDTO = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion());

            if (bpProyectioInversionDTO.getIdProyInversion() != null) {

                // Consulta si el proyecto tiene asociado un archivo
                if (fileFormulaAux.getIdArchFormul() == null) {

                    respuesta = sessionFacadeBP.guardarBpPrroyInvFileFormula(peticion);

                    //12Abril
                    auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                            NHSPDDConstantes.EVENTO_CREAR_PINV_FILE_FORMULA);


                } else {
                    peticion.setIdArchFormul(fileFormulaAux.getIdArchFormul());

                    respuesta = sessionFacadeBP.modificarBpProyInvFileFormula(peticion);

                    //12Abril
                    auditoria.crearAuditoria(respuesta.toString(), auditoria.obtenerDiferencias(fileFormulaAux, respuesta), NHSPDDConstantes.TRANSACCION_CREAR_BP,
                            NHSPDDConstantes.EVENTO_CREAR_PINV_FILE_FORMULA);

                }

                if (respuesta.getIdArchFormul() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_CORRECTO_CREAR_BP_PROY_INV_FILE_FORMULA,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));


                } else {
                    respuesta = new BpProyInvFileFormulaDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }

            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PROYECTO_INVERSION_NO_DISPONIBLE,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PROYECTO_INVERSION_NO_DISPONIBLE,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public BpProyInvFileEstudioDTO registrarBpProyInvFileEstudio(BpProyInvFileEstudioDTO bpProyInvFileEstudioDTO)
            throws SpddExceptions, JsonProcessingException {
        // Esperar si es la feche enviada por front o la del sistema
        BpProyInvFileEstudioDTO respuesta = new BpProyInvFileEstudioDTO();
        BpProyectoInversionDTO bpProyectoInversionDTO;

        if (bpProyInvFileEstudioDTO.getIdProyInversion() != null) {
            bpProyectoInversionDTO = sessionFacadeBP
                    .consultarProyInvPorId(bpProyInvFileEstudioDTO.getIdProyInversion());

            if (bpProyectoInversionDTO.getIdProyInversion() != null) {
                bpProyInvFileEstudioDTO.setVersion(bpProyectoInversionDTO.getVersion());
                if (bpProyInvFileEstudioDTO.getIdEstudio() != null) {
                    // editar

                    BpProyInvFileEstudioDTO auxEdit = sessionFacadeBP
                            .consultarBpProyInvFileEstudioPorId(bpProyInvFileEstudioDTO.getIdEstudio());

                    BpProyInvFileEstudioDTO original = SerializationUtils.clone(auxEdit);


                    if (auxEdit != null && auxEdit.getIdEstudio() != null) {

                        if (bpProyInvFileEstudioDTO.getPeso() != null) {
                            auxEdit.setNombreArchivo(bpProyInvFileEstudioDTO.getNombreArchivo());
                            auxEdit.setPeso(bpProyInvFileEstudioDTO.getPeso());
                        }
                        auxEdit.setRealizado(bpProyInvFileEstudioDTO.getRealizado());
                        auxEdit.setFecha(bpProyInvFileEstudioDTO.getFecha());
                        auxEdit.setIdArchUcm(bpProyInvFileEstudioDTO.getIdArchUcm());
                        auxEdit.setRutaTemporal(bpProyInvFileEstudioDTO.getRutaTemporal());
                        auxEdit.setVersion(bpProyInvFileEstudioDTO.getVersion());

                        respuesta = sessionFacadeBP.guardarBpProyInvFileEstudio(auxEdit);

                        //12Abril
                        auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original, respuesta), NHSPDDConstantes.TRANSACCION_CREAR_BP,
                                NHSPDDConstantes.EVENTO_MODIFICAR_PINV_FILE_ESTUDIO);
                    } else {
                        respuesta = new BpProyInvFileEstudioDTO();
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINV_FILE_ESTUDIO_NO_EXISTE_COMPONENTE,
                                PaqueteMensajeEnum.MENSAJES, bpProyInvFileEstudioDTO.getLenguaje()));

                    }

                } else {
                    respuesta = sessionFacadeBP.guardarBpProyInvFileEstudio(bpProyInvFileEstudioDTO);

                    //12Abril
                    auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                            NHSPDDConstantes.EVENTO_CREAR_PINV_FILE_ESTUDIO);
                }
                if (respuesta.getIdEstudio() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_CORRECTO_CREAR_BP_PROY_INV_FILE_ESTUDIO,
                            PaqueteMensajeEnum.MENSAJES, bpProyInvFileEstudioDTO.getLenguaje()));

                } else {
                    respuesta = new BpProyInvFileEstudioDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERORR_CREAR_BP_PROY_INV_FILE_ESTUDIO,
                                    PaqueteMensajeEnum.MENSAJES, bpProyInvFileEstudioDTO.getLenguaje()));

                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PROYECTO_INVERSION_NO_DISPONIBLE,
                                PaqueteMensajeEnum.MENSAJES, bpProyInvFileEstudioDTO.getLenguaje()));
            }

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PROYECTO_INVERSION_NO_DISPONIBLE,
                            PaqueteMensajeEnum.MENSAJES, bpProyInvFileEstudioDTO.getLenguaje()));

        }

        return respuesta;
    }

    @Override
    public BpProyInvViabilidadDTO registrarBpProyInvViabilidad(BpProyInvViabilidadDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvViabilidadDTO respuesta = sessionFacadeBP.guardarBpProyInvViabilidad(peticion);
        ReglaNegocioLsDTO adscrita = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_ENTIDAD_ADSCRITA);
        ReglaNegocioLsDTO cabezaSector = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_ENTIDAD_CABEZA_SECTOR);
        if (respuesta.getIdViabilidad() != null) {
            LocalDateTime fechaActual = LocalDateTime.now();
            if (peticion.getEsCabeza() == null) {
                String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                entidad.agregarToken(token.substring(6));
                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                + peticion.getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });
                EntidadSeguridadDTO cabezaDeSector = new EntidadSeguridadDTO();
                EntidadSeguridadDTO entidadAdscritaSeguridad;
                EntidadDTO entidadAdscrita = sessionFacadeAFS
                        .consultarEntidad(entidades.getObjetos().get(0).getCodigoDistrital());
                if (entidadAdscrita.getIdLsAsociacion().equals(adscrita.getValor())) {
                    entidadAdscritaSeguridad = entidades.getObjetos().get(0);
                    RespuestaApiDTO<EntidadSeguridadDTO> entidadesSector = entidad.get(
                            NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_POR_SECTOR
                                    + entidades.getObjetos().get(0).getCodigoSector(),
                            new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                            });
                    for (EntidadSeguridadDTO entidadSeguridadDTO : entidadesSector.getObjetos()) {
                        EntidadDTO cabeza = sessionFacadeAFS.consultarEntidad(entidadSeguridadDTO.getCodigoDistrital());
                        if (cabeza.getIdLsAsociacion().equals(cabezaSector.getValor())) {
                            entidades = entidad.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API
                                            + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + cabeza.getCodigoEntidad(),
                                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                                    });
                            cabezaDeSector = entidades.getObjetos().get(0);
                        }
                    }

                    UsuariosDTO usuariosDTO = new UsuariosDTO();
                    usuariosDTO.setAplicacion("SPDD");
                    usuariosDTO.setEntidad(cabezaDeSector.getCodigoEntidad());

                    usuariosDTO.setNombreRoles(rolJefe);
                    String parametro = objectMapper.writeValueAsString(usuariosDTO);
                    RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRoles = usuario.post(parametro,
                            new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                            },
                            NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                                    + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                                    + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS_CONSULTARPORROL);
                    if (!usuariosRoles.getObjetos().isEmpty()) {
                        UsuariosSeguridadDTO usuarioJefePlanCS = usuariosRoles.getObjetos().get(0);
                        BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                                .consultarProyInvPorId(peticion.getIdProyInversion());
                        ConfiguracionNotificacionDTO config = sessionFacadeAFS
                                .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(
                                        NHSPDDConstantes.OPERACION_VIABILIDAD_ADSCRITA, NHSPDDConstantes.MODULO_BP);
                        BuzonNotificacionesDTO buzon = new BuzonNotificacionesDTO();
                        buzon.setAsunto(config.getAsunto());
                        String mensajeEnviar = String.format(config.getMensaje(),
                                bpProyectoInversionDTO.getCodigoProyecto(), bpProyectoInversionDTO.getNombreProyecto(),
                                entidadAdscritaSeguridad.getCodigoDistrital(), entidadAdscritaSeguridad.getNombre());
                        buzon.setMensaje(mensajeEnviar);
                        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                        buzon.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                        if (config.getDiasLimite() != null) {
                            LocalDateTime fechaAlerta = fechaActual.plusDays(config.getDiasLimite());
                            buzon.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                        }
                        buzon.setCodigoUsuarioDestino(usuarioJefePlanCS.getUsuario());
                        buzon.setCodigoUsuarioOrigina(NHSPDDConstantes.CODIGO_USUARIO_SISTEMA);
                        buzon.setIdConfigNotificacion(config.getIdConfigNotificacion());
                        sessionFacadeAFS.guardarBuzonNotificaciones(buzon);
                        asincronoUtil.sendEmail(usuarioJefePlanCS.getUsuario(), config.getAsunto(),
                                mensajeEnviar);
                    }
                }

            } else if (peticion.getEsCabeza() == 1L && peticion.getIncompletoCabeza() != null
                    && peticion.getIncompletoCabeza() == 0L) {
                String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                usuario.agregarToken(token.substring(6));
                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                + peticion.getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });
                UsuariosDTO usuariosDTO = new UsuariosDTO();
                usuariosDTO.setAplicacion("SPDD");
                usuariosDTO.setEntidad(entidades.getObjetos().get(0).getCodigoEntidad());

                usuariosDTO.setNombreRoles(rolJefe);
                String parametro = objectMapper.writeValueAsString(usuariosDTO);
                RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRoles = usuario.post(parametro,
                        new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                        },
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                                + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                                + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS_CONSULTARPORROL);
                BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                        .consultarProyInvPorId(peticion.getIdProyInversion());
                ConfiguracionNotificacionDTO config = sessionFacadeAFS
                        .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(
                                NHSPDDConstantes.OPERACION_VIABILIDAD_APROBADA, NHSPDDConstantes.MODULO_BP);
                BuzonNotificacionesDTO buzon = new BuzonNotificacionesDTO();
                buzon.setAsunto(
                        String.format(config.getAsunto(), bpProyectoInversionDTO.getCodigoProyecto().toString()));
                RespuestaApiDTO<EntidadSeguridadDTO> entidades2 = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + peticion.getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });
                EntidadSeguridadDTO entidadDTO = entidades2.getObjetos().get(0);
                String mensaje = String.format(config.getMensaje(),
                        bpProyectoInversionDTO.getCodigoProyecto().toString(),
                        bpProyectoInversionDTO.getNombreProyecto(),
                        entidadDTO.getCodigoEntidad(), entidadDTO.getNombre());
                buzon.setMensaje(mensaje);
                SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                buzon.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                if (config.getDiasLimite() != null) {
                    LocalDateTime fechaAlerta = fechaActual.plusDays(config.getDiasLimite());
                    buzon.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                }
                String usuarioDestino = usuariosRoles.getObjetos().get(0).getUsuario();
                buzon.setCodigoUsuarioDestino(usuarioDestino);
                buzon.setCodigoUsuarioOrigina(NHSPDDConstantes.CODIGO_USUARIO_SISTEMA);
                buzon.setIdConfigNotificacion(config.getIdConfigNotificacion());
                BuzonNotificacionesDTO buzonNotificacionesDTOAux = sessionFacadeAFS.guardarBuzonNotificaciones(buzon);
                if (buzonNotificacionesDTOAux != null && buzonNotificacionesDTOAux.getIdNotificacion() != null
                        && !config.getIdConfigNotificacion().equals(-1L)
                        && config.getEnviarCorreo().equals(1L)) {
                    asincronoUtil.sendEmail(usuarioDestino, buzon.getAsunto(),
                            mensaje);
                }
            }
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_CREAR_RELACION_PROYECTOINVERSION_CON_VIABILIDAD_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        } else {
            respuesta = new BpProyInvViabilidadDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public BpProyInvFileRespDTO registrarBpProyInvFileResp(BpProyInvFileRespDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvFileRespDTO respuesta = new BpProyInvFileRespDTO();
        BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                .consultarProyInvPorId(peticion.getIdProyInversion());
        if (bpProyectoInversionDTO != null && bpProyectoInversionDTO.getIdProyInversion() != null) {
            peticion.setVersion(bpProyectoInversionDTO.getVersion());
            respuesta = sessionFacadeBP.guardarBpProyInvFileResp(peticion);
            BpProyInvFileRespDTO guardado = SerializationUtils.clone(respuesta);
            if (respuesta.getIdViabResp() != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_CREAR_RELACION_PROYECTOINVERSION_CON_ARCHIVORESPALDO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                //12Abril
                auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                        NHSPDDConstantes.EVENTO_CREAR_PINV_FILE_RESP);
            } else {
                respuesta = new BpProyInvFileRespDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public BpProyectoInversionDTO agregarObservacionesProyectoInversion(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyectoInversionDTO respuesta = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion());
        BpProyectoInversionDTO aux = respuesta;

        if (respuesta.getIdProyInversion() != null) {
            aux.setObseracionReg(peticion.getObseracionReg());
            respuesta = sessionFacadeBP.modificarProyectoInversionProyecto(aux);
            BpProyectoInversionDTO guardado = SerializationUtils.clone(respuesta);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_AGREGAR_OBSERVACIONES_PROYECTO_INVERSION_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            //12Abril
            auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                    NHSPDDConstantes.EVENTO_CREAR_AGREGAR_OBS_PINV);

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBSERVACION_O_PROYETO_INVERSION_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES,
                    peticion.getLenguaje()));

        }
        return respuesta;
    }

    @Override
    public BpProyInvCompAppDTO registrarBpProyInvCompApp(BpProyInvCompAppDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        BpProyInvCompAppDTO respuesta = peticion;
        if (peticion.getIdCompApp() != null) {
            // modificar
            BpProyInvCompAppDTO aux = sessionFacadeBP.obtenerBpProyInvCompAppPorId(peticion.getIdCompApp());
            if (aux.getIdCompApp() != null) {
                aux.setCapex(peticion.getCapex());
                aux.setOpex(peticion.getOpex());
                aux.setPlazoInicial(peticion.getPlazoInicial());
                respuesta = sessionFacadeBP.guardarBpProyInvCompApp(aux);
                BpProyInvCompAppDTO guardado = SerializationUtils.clone(respuesta);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROY_INV_COMP_APP_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));


            } else {
                // no existe en BD
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROY_INV_COMP_APP_NO_EXISTE,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            }
        } else {
            // agregar
            respuesta = sessionFacadeBP.guardarBpProyInvCompApp(peticion);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_BP_PROY_INV_COMP_APP_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

        }

        return respuesta;
    }

    @Override
    public BpProyInvPreguntaViaDTO registrarBpProyInvPreguntaVia(BpProyInvPreguntaViaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvPreguntaViaDTO respuesta = new BpProyInvPreguntaViaDTO();

        BpProyInvPreguntaViaDTO respuestaAux;
        ReglaNegocioLsDTO reglaDirigidoCabeza = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_DIRIGIDO_CABEZA_SECTOR);
        ReglaNegocioLsDTO reglaDirigidoAdscrita = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_DIRIGIDO_ENTIDAD);

        if (peticion.getIdsPregDirigConcatenadas() != null && !"".equals(peticion.getIdsPregDirigConcatenadas())) {

            String[] listaIdsPregDirig = peticion.getIdsPregDirigConcatenadas()
                    .split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

            GenericoDTO respuestaTodasPreguntas = sessionFacadeAFS
                    .consultarTodosBpPreguntasViabilidadPorIdLsDirigido(peticion.getIdLsDirigido());

            if (respuestaTodasPreguntas.getLstObjectsDTO().size() == listaIdsPregDirig.length
                    || peticion.getEsAdscrita().equals(1L)) {
                sessionFacadeBP.eliminarTodosBpProyInvPreguntasViaPorIdProyInversionYIdLsDirigido(
                        peticion.getIdProyInversion(), peticion.getIdLsDirigido());

                boolean validar = true;

                boolean validarAux = false;

                for (String idPregDirigTemp : listaIdsPregDirig) {

                    respuestaAux = sessionFacadeBP.guardarBpProyInvPreguntaVia(new BpProyInvPreguntaViaDTO(null, 1L,
                            Long.parseLong(idPregDirigTemp), peticion.getIdProyInversion(), ""));

                    if (respuestaAux.getIdPreguntaEstado() != null && !validarAux) {
                        validarAux = true;
                    }

                    validar = validar && (respuestaAux.getIdPreguntaEstado() != null);
                }

                if (peticion.getIdLsDirigido().equals(reglaDirigidoCabeza.getValor())
                        || peticion.getEsAdscrita().equals(1L)) {
                    GenericoDTO preguntasAsociadas = sessionFacadeBP
                            .consultarTodosBpProyInvPreguntaViaPorIdProyInversion(peticion.getIdProyInversion());

                    GenericoDTO respuestaTodasPreguntas2 = sessionFacadeAFS
                            .consultarTodosBpPreguntasViabilidadPorIdLsDirigido(reglaDirigidoCabeza.getValor());

                    int total = respuestaTodasPreguntas2.getLstObjectsDTO().size();
//					

                    respuestaTodasPreguntas2 = sessionFacadeAFS
                            .consultarTodosBpPreguntasViabilidadPorIdLsDirigido(reglaDirigidoAdscrita.getValor());

                    total = total + respuestaTodasPreguntas2.getLstObjectsDTO().size();
                    if (total == preguntasAsociadas.getLstObjectsDTO().size()) {
                        respuesta.setModificarPestania(1L);
                    }

                }
                if (validar) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    if (!peticion.getIdLsDirigido().equals(reglaDirigidoCabeza.getValor())) {
                        if (respuestaTodasPreguntas.getLstObjectsDTO().size() == listaIdsPregDirig.length) {
                            if (peticion.getEsAdscrita().equals(1L)) {
                                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                        NHSPDDConstantes.MENSAJE_RELACIONAR_BPPREGUNTAVIABILIDAD_CON_BPPROYECTOINVERSION_CORRECTO,
                                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                            } else {
                                respuesta.setModificarPestania(1L);
                                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                        NHSPDDConstantes.MENSAJE_RELACIONAR_BPPREGUNTAVIABILIDAD_CON_BPPROYECTOINVERSION_CORRECTO,
                                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                            }

                        } else {
                            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                    NHSPDDConstantes.MENSAJE_RELACIONAR_BPPREGUNTAVIABILIDAD_CON_BPPROYECTOINVERSION_CORRECTO_INCORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                        }

                    } else {

                        if (respuestaTodasPreguntas.getLstObjectsDTO().size() == listaIdsPregDirig.length) {
                            respuesta.setEsSeleccionCompleta(1L);
                            // es completa, es un mensaje diferente?
                            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                    NHSPDDConstantes.MENSAJE_RELACIONAR_BPPREGUNTAVIABILIDAD_CON_BPPROYECTOINVERSION_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                        } else {
                            respuesta.setEsSeleccionCompleta(0L);
                            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                    NHSPDDConstantes.MENSAJE_RELACIONAR_BPPREGUNTAVIABILIDAD_CON_BPPROYECTOINVERSION_CORRECTO_INCORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                        }

                    }

                    //ya

                    ArgumentoListaSimpleDTO dirigido = sessionFacadeAFS.consultarArgumentoListaSimplePorId(peticion.getIdLsDirigido());
                    peticion.setArgumentoLsDirigido(dirigido.getArgumento());
                    peticion.setStringLsDirigido(dirigido.getResultado());

                    //12Abril revisar auditoria. peticion no se almacena en DB
                    auditoria.crearAuditoria(peticion.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                            NHSPDDConstantes.EVENTO_CREAR_PINV_PREGUNTA_VIA);

                } else if (validarAux) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_RELACIONAR_BPPREGUNTAVIABILIDAD_CON_BPPROYECTOINVERSION_CORRECTO_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_RELACIONAR_BPPREGUNTAVIABILIDAD_CON_BPPROYECTOINVERSION_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_NO_RELACIONARON_TODAS_BP_BPPREGUNTAVIABILIDAD_CON_BPPROYECTOINVERSION,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_BPPROYINVPREGUNTAVIA_IDSPREGUNTAS_CONCATENADAS_VACIO,
                    PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public BpProyectoInversionDTO guardarYEnviarBpProyectoInversionCapitulo10(Long idProyInversion)
            throws SpddExceptions {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {

            BpProyectoInversionDTO proyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(idProyInversion);
            BpProyectoInversionDTO bpProyectoInversionDTOPeticionAux = new BpProyectoInversionDTO();
            bpProyectoInversionDTOPeticionAux.setCodigoProyecto(proyectoInversionDTO.getCodigoProyecto());
            bpProyectoInversionDTOPeticionAux.setCodigoEntidad(proyectoInversionDTO.getCodigoEntidad());
            bpProyectoInversionDTOPeticionAux.setActualizado(0L);
            bpProyectoInversionDTOPeticionAux.setTipoOrden("DESC");
            bpProyectoInversionDTOPeticionAux.setColumnaOrdenar(VERSION_CONST);
            GenericoDTO proyectosInversionAprobados = consultarProyectoInversionTodos(
                    bpProyectoInversionDTOPeticionAux);

            TypeReference<BpProyectoInversionDTO> typeBpProyInvDTO = new TypeReference<BpProyectoInversionDTO>() {
            };
            BpProyectoInversionDTO bpProyInvDTOUltimaVersionAprogada = objectMapper
                    .convertValue(proyectosInversionAprobados.getLstObjectsDTO().get(0), typeBpProyInvDTO);

            ConfiguracionNotificacionDTO configuracionNotificacionDTO =
                    sessionFacadeAFS.consultarConfiguracionNotificacionPorOperacionOrigenYModulo(NHSPDDConstantes.OPERACION_GUARDAR_Y_ENVIAR_VERSION_PROYINVER, NHSPDDConstantes.MODULO_BP);

            String mensaje = String.format(configuracionNotificacionDTO.getMensaje(),
                    proyectoInversionDTO.getCodigoProyecto().toString(), proyectoInversionDTO.getNombreProyecto(),
                    "" + bpProyInvDTOUltimaVersionAprogada.getVersion(), "" + proyectoInversionDTO.getVersion());

            BuzonNotificacionesDTO buzonNotificacionesDTOAux = appCoreUtil.generarAlertasAutomaticasEntidadEspecificaExternosInternos(
                    NHSPDDConstantes.ROL_SPDD_JEFE_PLAN, NHSPDDConstantes.OPERACION_GUARDAR_Y_ENVIAR_VERSION_PROYINVER,
                    NHSPDDConstantes.MODULO_BP, mensaje, null, proyectoInversionDTO.getCodigoEntidad(), null, null);
            if (buzonNotificacionesDTOAux.getCodigo() == 200) {
                respuesta = sessionFacadeBP.consultarProyInvPorId(idProyInversion);
                respuesta.setActualizado(2L);
                respuesta = sessionFacadeBP.modificarProyectoInversionProyecto(respuesta);
                if (respuesta.getIdProyInversion() != null) {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_ENVIAR_NOTIFICACON_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);

                    //12Abril revisar
                    auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                            NHSPDDConstantes.EVENTO_CREAR_PINV_CAPITULO10);

                }
            }
        } catch (Exception e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ENVIAR_NOTIFICACON_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }

        return respuesta;
    }

    /**
     * Metodo que permite consultar Proyecto Inversion Todos
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    private GenericoDTO consultarProyectoInversionTodos(BpProyectoInversionDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        PddDTO planVigente = sessionFacadeIP.consultarPddVigente();
//        peticion.setIdPlanDesarrolloDistrital(planVigente.getIdPlanDesarrollo());
        if (peticion.getEntidadDelegar() != null && peticion.getEntidadDelegar().getGestionProyectos() != null &&
                peticion.getEntidadDelegar().getGestionProyectos() == 1) {
            List<ProyectosInversionUsuarioDTO> proyectosUsuario = sessionFacadeAFS.consultarProyectosInversionUsuarioPorId(peticion.getUsuarioRegistro());
            AtomicReference<List<BpProyectoInversionDTO>> atomicProyectos = new AtomicReference<>(new ArrayList<>());
            if (proyectosUsuario != null) {
                proyectosUsuario.forEach(proyectoUsuario -> {
                    try {
                        peticion.setIdProyInversion(proyectoUsuario.getIdProyectoInversion());
                        GenericoDTO proyectoAsociado = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion);
                        TypeReference<BpProyectoInversionDTO> typeProyecto = new TypeReference<BpProyectoInversionDTO>() {
                        };
                        if (!proyectoAsociado.getLstObjectsDTO().isEmpty()) {
                            BpProyectoInversionDTO proyecto = objectMapper.convertValue(proyectoAsociado.getLstObjectsDTO().get(0), typeProyecto);
                            if (!atomicProyectos.get().contains(proyecto)) {
                                atomicProyectos.get().add(proyecto);
                            }
                        }
                    } catch (SpddExceptions spddExceptions) {
                        spddExceptions.printStackTrace();
                    }
                });
                respuesta.setTotal(Long.parseLong("" + atomicProyectos.get().size()));
                respuesta.setLstObjectsDTO(new ArrayList<>(atomicProyectos.get()));
            }
        } else {
            if (peticion.getEntidadesConcatenadas() != null) {

                String[] arreglo = peticion.getEntidadesConcatenadas().split(";");
                for (int i = 0; i < arreglo.length; i++) {
                    peticion.setCodigoEntidad(arreglo[i]);

                    respuesta.getLstObjectsDTO()
                            .addAll(sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion).getLstObjectsDTO());
                }
            } else {
                respuesta = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion);
            }
        }

        respuesta = filtrarProyectosInversionUltimaVersionAprobada(respuesta);
        setSectorABpProyectoInversion(respuesta);

        TypeReference<List<BpProyectoInversionDTO>> typeListBpProyInvDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> bpProyectosInv = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                typeListBpProyInvDTO);
        List<BpProyectoInversionDTO> resListAux = new ArrayList<>();
        for (BpProyectoInversionDTO bpProyectoInversionDTO : bpProyectosInv) {

            if (bpProyectoInversionDTO.getActualizado() == 1 || bpProyectoInversionDTO.getActualizado() == 2) {
                BpProyectoInversionDTO bpProyectoInversionDTOPeticionAux = new BpProyectoInversionDTO();
                bpProyectoInversionDTOPeticionAux.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto());
                bpProyectoInversionDTOPeticionAux.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
                bpProyectoInversionDTOPeticionAux.setActualizado(0L);
                bpProyectoInversionDTOPeticionAux.setTipoOrden("DESC");
                bpProyectoInversionDTOPeticionAux.setColumnaOrdenar(VERSION_CONST);
                GenericoDTO proyectosInversionAprobados = consultarProyectoInversionTodos(
                        bpProyectoInversionDTOPeticionAux);

                TypeReference<BpProyectoInversionDTO> typeBpProyInvDTO = new TypeReference<BpProyectoInversionDTO>() {
                };

                if (!proyectosInversionAprobados.getLstObjectsDTO().isEmpty()) {
                    BpProyectoInversionDTO bpProyInvDTOUltimaVersionAprogada = objectMapper
                            .convertValue(proyectosInversionAprobados.getLstObjectsDTO().get(0), typeBpProyInvDTO);

                    bpProyectoInversionDTO.setVersion(bpProyInvDTOUltimaVersionAprogada.getVersion());
                    bpProyectoInversionDTO.setFechaVersion(bpProyInvDTOUltimaVersionAprogada.getFechaVersion());
                }
            }
            resListAux.add(bpProyectoInversionDTO);
        }
        resListAux.sort(Comparator.comparing(BpProyectoInversionDTO::getCodigo));
        respuesta.setLstObjectsDTO(new ArrayList<>(resListAux));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    /**
     * Metodo que permite setiar los sectores que estan en la entidad en la base de
     * datos de seguridad a los proyectos de inversion.
     *
     * @param respuesta objeto de tipo genericoDTO que contiene la lista de
     *                  proyectos de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void setSectorABpProyectoInversion(GenericoDTO respuesta) throws SpddExceptions {
        ReglaNegocioLsDTO reglaEntidadClasificacionAlcaldia = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        for (int i = 0; i < respuesta.getLstObjectsDTO().size(); i++) {

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            String nombreEntidad = entidades.getObjetos().get(0).getNombre();
            String sectorEntidad = "";
            String idSector = "";

            if (entidades.getObjetos().get(0).getCodigoSector() != null) {
                sector.agregarToken(token.substring(6));

                RespuestaApiDTO<SectorSeguridadDTO> sectores = sector.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR
                                + entidades.getObjetos().get(0).getCodigoSector(),
                        new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                        });

                sectorEntidad = sectores.getObjetos().get(0).getDescripcion();
                idSector = sectores.getObjetos().get(0).getCodigoSector();
            } else {
                sectorEntidad = "Sin Sector";
            }

            String[] idsPddOPdlNivelAtributosDeNivel1YNivel2Concatenados;

            if (((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).getIdLsClasificacionEntidad()
                    .equals(reglaEntidadClasificacionAlcaldia.getValor())) {
                String[] sectoresLineasInversionDeProyecto = getSectoresDeLineasDeInversionRelacionadasProyectoInversion(
                        ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).getIdProyInversion());
                ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                        .setStringSector(sectoresLineasInversionDeProyecto[0]);
                ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                        .setSectoresConcatenados(sectoresLineasInversionDeProyecto[1]);

                idsPddOPdlNivelAtributosDeNivel1YNivel2Concatenados = getIdsPddOPdlNivelesAtributosNivel1YNivel2(
                        NHSPDDConstantes.OPCION_PDL,
                        ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).getIdProyInversion());
            } else {
                ReglaNegocioLsDTO sectorRegla = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(
                        String.format("%s%s", NHSPDDConstantes.PREFIJO_REGLA_LS_SECTORES, idSector));
                ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).setStringSector(sectorEntidad);
                ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                        .setSectoresConcatenados(sectorRegla.getValor().toString());
                idsPddOPdlNivelAtributosDeNivel1YNivel2Concatenados = getIdsPddOPdlNivelesAtributosNivel1YNivel2(
                        NHSPDDConstantes.OPCION_PDD,
                        ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).getIdProyInversion());
            }
            // seteo los niveles atributos concatenados dentro del condicional anterior
            // dependiendo si es un PDD o PDL
            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                    .setIdsNivelAtributoDeNivel1Concatenados(idsPddOPdlNivelAtributosDeNivel1YNivel2Concatenados[0]);
            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                    .setIdsNivelAtributoDeNivel2Concatenados(idsPddOPdlNivelAtributosDeNivel1YNivel2Concatenados[1]);

            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).setStringSectorEntidad(sectorEntidad);
            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).setNombreEntidad(nombreEntidad);

            // Concateno los tipos de cada uno de los proyectos
            String[] idsYStringYArgumentosTiposProyectos = getStringTiposProyectoInversion(
                    ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).getIdProyInversion());
            String idstiposProyectos = idsYStringYArgumentosTiposProyectos[0];
            String stringstiposProyectos = idsYStringYArgumentosTiposProyectos[1];
            String argumentosTiposProyectos = idsYStringYArgumentosTiposProyectos[2];
            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).setIdsTipoProy(idstiposProyectos);
            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).setStringstipoProy(stringstiposProyectos);
            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                    .setArgumentosTipoProy(argumentosTiposProyectos);
        }

    }

    /**
     * Metodo que se encarga de obtener la cadena que representa la concatenacion de
     * todos los tipos que tiene un proyecto de inversion
     *
     * @param idProyecto Long que representa el identificador del proyecto al cual
     *                   se le van a buscar los tipos para ser concatenados
     * @return un arreglo de String que representa la concatenacion de los tipos de
     * un proyecto de inversion, en la posicion 0 estan los ids concatenados
     * y en la posicion 2 estan los strings de los ids concatenados
     * @throws SpddExceptions excepcion general de Segplan
     */
    private String[] getStringTiposProyectoInversion(Long idProyecto) throws SpddExceptions {
        GenericoDTO tiposProyecto = sessionFacadeBP.consultarBpProyInvTipoPorIdProyectoInversion(idProyecto);
        BpProyInvTipoDTO tipoDTOTemp = null;
        StringBuilder retornoStringsTipos = new StringBuilder("");
        StringBuilder retornoIdsTipos = new StringBuilder("");
        StringBuilder retornoArgumentosTipos = new StringBuilder("");

        String concatenador = "";
        String tipo = "";
        Long id;
        String argumento = "";
        if (tiposProyecto != null) {
            for (Object objectoTemp : tiposProyecto.getLstObjectsDTO()) {
                tipoDTOTemp = (BpProyInvTipoDTO) objectoTemp;
                tipo = tipoDTOTemp.getStringLsTipo();
                id = tipoDTOTemp.getIdLsTipo();
                argumento = tipoDTOTemp.getArgumentoLsTipo();
                if (!retornoStringsTipos.toString().contains(tipo)) {
                    retornoStringsTipos.append(String.format("%s%s", concatenador, tipo));

                    retornoIdsTipos.append(String.format("%s%d", concatenador, id));

                    retornoArgumentosTipos.append(String.format("%s%s", concatenador, argumento));

                    concatenador = ";";
                }
            }
        }
        return new String[]{retornoIdsTipos.toString(), retornoStringsTipos.toString(),
                retornoArgumentosTipos.toString()};
    }

    /**
     * Metodo que permite obtener los ids del plan de desarrollo o Pdl Niveles Atributos Nivel 1 Y Nivel 2
     *
     * @param opcion          String que contiene la opcion para filtrar la consulta
     * @param idProyInversion Long que contiene el id del proyecto inverion para filtrar la consulta
     * @return un string que contiene los ids requeridos, filtrados por los parametros
     * @throws SpddExceptions excepcion general de Segplan
     */
    private String[] getIdsPddOPdlNivelesAtributosNivel1YNivel2(String opcion, Long idProyInversion)
            throws SpddExceptions {
        StringBuilder idsAtributosDeNivel1Concatenados = new StringBuilder("");
        StringBuilder idsAtributosDeNivel2Concatenados = new StringBuilder("");
        GenericoDTO genericoIdsAtributosDTO;

        if (opcion.equalsIgnoreCase(NHSPDDConstantes.OPCION_PDD)) {
            genericoIdsAtributosDTO = sessionFacadeBP
                    .consultarTodosBpProyInvAtribPddPorIdProyInversion(idProyInversion);

            TypeReference<List<BpProyInvAtribPddDTO>> typeBpProyInvAtribPddDTO = new TypeReference<List<BpProyInvAtribPddDTO>>() {
            };
            List<BpProyInvAtribPddDTO> listatypeBpProyInvAtribPddDTO = objectMapper
                    .convertValue(genericoIdsAtributosDTO.getLstObjectsDTO(), typeBpProyInvAtribPddDTO);

            String concatenador = "";
            String concatenadorAux = "";
            for (BpProyInvAtribPddDTO bpProyInvAtribPddDTOAux : listatypeBpProyInvAtribPddDTO) {
                idsAtributosDeNivel2Concatenados
                        .append(String.format("%s%d", concatenador, bpProyInvAtribPddDTOAux.getIdAtributo()));
                concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;

                PddNivelAtributoDTO pddNivelAtributoDeNivel2 = sessionFacadeIP
                        .consultarPddNivelAtributoPorId(bpProyInvAtribPddDTOAux.getIdAtributo());
                PddNivelAtributoDTO pddNivelAtributoDeNivel1 = sessionFacadeIP
                        .consultarPddNivelAtributoPorId(pddNivelAtributoDeNivel2.getIdAtributoPadre());

                if (!idsAtributosDeNivel1Concatenados.toString()
                        .contains(pddNivelAtributoDeNivel1.getIdAtributo().toString())) {
                    idsAtributosDeNivel1Concatenados
                            .append(String.format("%s%d", concatenadorAux, pddNivelAtributoDeNivel1.getIdAtributo()));
                    concatenadorAux = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                }
            }

        } else if (opcion.equalsIgnoreCase(NHSPDDConstantes.OPCION_PDL)) {
            genericoIdsAtributosDTO = sessionFacadeBP
                    .consultarTodosBpProyInvAtribPdlPorIdProyInversion(idProyInversion);

            TypeReference<List<BpProyInvAtribPdlDTO>> typeBpProyInvAtribPdlDTO = new TypeReference<List<BpProyInvAtribPdlDTO>>() {
            };
            List<BpProyInvAtribPdlDTO> listatypeBpProyInvAtribPddDTO = objectMapper
                    .convertValue(genericoIdsAtributosDTO.getLstObjectsDTO(), typeBpProyInvAtribPdlDTO);

            String concatenador = "";
            String concatenadorAux = "";
            for (BpProyInvAtribPdlDTO bpProyInvAtribPdlDTOAux : listatypeBpProyInvAtribPddDTO) {
                idsAtributosDeNivel2Concatenados
                        .append(String.format("%s%d", concatenador, bpProyInvAtribPdlDTOAux.getIdAtributo()));
                concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;

                PdlNivelAtributoDTO pdlNivelAtributoDeNivel2 = sessionFacadeIP
                        .consultarPdlNivelAtributoPorId(bpProyInvAtribPdlDTOAux.getIdAtributo());
                PdlNivelAtributoDTO pdlNivelAtributoDeNivel1 = sessionFacadeIP
                        .consultarPdlNivelAtributoPorId(pdlNivelAtributoDeNivel2.getIdAtributoPadre());

                if (!idsAtributosDeNivel1Concatenados.toString()
                        .contains(pdlNivelAtributoDeNivel1.getIdAtributo().toString())) {
                    idsAtributosDeNivel1Concatenados
                            .append(String.format("%s%d", concatenadorAux, pdlNivelAtributoDeNivel1.getIdAtributo()));
                    concatenadorAux = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                }
            }
        }

        return new String[]{idsAtributosDeNivel1Concatenados.toString(),
                idsAtributosDeNivel2Concatenados.toString()};
    }

    /**
     * Metodo que permite obtener los sectores concatenados que tienen las lineas de
     * inversion relacionadas a un proyecto de inversion estos sectores componente
     * el sector del proyecto de inversion cuando el proyecto de inversion pertenece
     * a una entidad que es alcaldia local.
     *
     * @param idProyInversion Long que representa el proyecto de inversion del cual
     *                        se desea conocer las lineas de inversion
     * @return un String que contiene los sectores concatenados de las lienas de
     * inversion.
     * @throws SpddExceptions excepcion general de Segplan
     */
    private String[] getSectoresDeLineasDeInversionRelacionadasProyectoInversion(Long idProyInversion)
            throws SpddExceptions {
        GenericoDTO respuestaBpProyInvLineaDTO = sessionFacadeBP
                .consultarTodosBpProyInvLineaPorIdProyectoInversion(idProyInversion);
        List<BpProyInvLineaDTO> listaBpProyInvLineaDTO = objectMapper
                .convertValue(respuestaBpProyInvLineaDTO.getLstObjectsDTO(), typeReferenceListBpProyInvLineaDTO);
        String[] arreglo = new String[2];
        StringBuilder sectoresConcatenados = new StringBuilder("");
        StringBuilder idSectoresConcatenados = new StringBuilder("");
        String concatenador = "";

        for (BpProyInvLineaDTO bpProyInvLineaDTO : listaBpProyInvLineaDTO) {
            sectoresConcatenados
                    .append(String.format("%s%s", concatenador, bpProyInvLineaDTO.getStringLsSectorLineaInversion()));
            idSectoresConcatenados
                    .append(String.format("%s%s", concatenador, bpProyInvLineaDTO.getIdLsSectorLineaInversion()));
            concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
        }
        arreglo[0] = sectoresConcatenados.toString();
        arreglo[1] = idSectoresConcatenados.toString();
        return arreglo;
    }

    /**
     * Metodo que se encarga de filtrar todos los proyecto de inversion para
     * retornar solo uno por cada uno de los proyectos de inversion que corresponde
     * a la ultima version existente para ese proyecto
     *
     * @param respuestaBpProyectoInversionDTO objeto de tipo GenericoDTO que contiene la informacion de
     * @return un GenericoDTO con los proyecto de inversion correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    private GenericoDTO filtrarProyectosInversionUltimaVersionAprobada(GenericoDTO respuestaBpProyectoInversionDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        HashMap<String, BpProyectoInversionDTO> proyectosAgregados = new HashMap<>();

        /*
         * Mapa que me permite saber si el proyecto de inversion ya tiene una version
         * registrada sabiendo que tiene versiones anteriores en estado inscrito. Cuando
         * esto para se tienen que tener en cuenta solo el proyecto de inversion
         * Registrado.
         */
        HashMap<String, BpProyectoInversionDTO> proyectosRestringidos = new HashMap<>();

        TypeReference<List<BpProyectoInversionDTO>> typeBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> listaBpProyectoInversionDTO = objectMapper
                .convertValue(respuestaBpProyectoInversionDTO.getLstObjectsDTO(), typeBpProyectoInversionDTO);
        List<BpProyectoInversionDTO> listaBpProyectoInversionSinInscripcion = new ArrayList<>();
        String llaveConcatenada = "";

        ReglaNegocioLsDTO reglaNegocioProyInvEstadoInscrito = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO);
        ReglaNegocioLsDTO reglaNegocioProyInvEstadoRegistrado = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);

        for (BpProyectoInversionDTO bpProyectoInversionDTOAux : listaBpProyectoInversionDTO) {
            if (bpProyectoInversionDTOAux.getCodigoProyecto() != null) {
                llaveConcatenada = String.format(NHSPDDConstantes.CORE_CONTROLER_PETICION_FORMAT_CONST, bpProyectoInversionDTOAux.getCodigoProyecto(),
                        bpProyectoInversionDTOAux.getCodigoEntidad());

                if (bpProyectoInversionDTOAux.getIdLsEstado().equals(reglaNegocioProyInvEstadoInscrito.getValor())) {
                    BpProyectoInversionDTO bpProyectoInversionPeticionAux = new BpProyectoInversionDTO();
                    bpProyectoInversionPeticionAux.setCodigoProyecto(bpProyectoInversionDTOAux.getCodigoProyecto());
                    bpProyectoInversionPeticionAux.setCodigoEntidad(bpProyectoInversionDTOAux.getCodigoEntidad());
                    bpProyectoInversionPeticionAux
                            .setIdPlanDesarrolloDistrital(bpProyectoInversionDTOAux.getIdPlanDesarrolloDistrital());
                    bpProyectoInversionPeticionAux.setIdLsEstado(reglaNegocioProyInvEstadoRegistrado.getValor());

                    GenericoDTO respuestaPeticionAux = sessionFacadeBP
                            .consultarBpProyectoInversionPorFiltro(bpProyectoInversionPeticionAux);

                    if (!respuestaPeticionAux.getLstObjectsDTO().isEmpty()) {
                        proyectosRestringidos.put(llaveConcatenada, bpProyectoInversionDTOAux);
                    }
                }

                if (!proyectosAgregados.containsKey(llaveConcatenada)
                        && !proyectosRestringidos.containsKey(llaveConcatenada)) {
                    proyectosAgregados.put(llaveConcatenada, bpProyectoInversionDTOAux);
                }

            } else {
                listaBpProyectoInversionSinInscripcion.add(bpProyectoInversionDTOAux);
            }
        }

        List<BpProyectoInversionDTO> listaBpProyectosAgregados = new ArrayList<>(
                proyectosAgregados.values());
        listaBpProyectosAgregados.addAll(listaBpProyectoInversionSinInscripcion);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyectosAgregados));
        respuesta.setTotal((long) listaBpProyectosAgregados.size());
        return respuesta;
    }

    @Override
    public BpProyectoInversionDTO solicitarAjusteBpProyectoInversionCapitulo11(BpProyectoInversionDTO peticion) {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {
            BpProyectoInversionDTO proyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion());
            ConfiguracionNotificacionDTO configuracionNotificacionDTO =
                    sessionFacadeAFS.consultarConfiguracionNotificacionPorOperacionOrigenYModulo(NHSPDDConstantes.OPERACION_SOLICITUD_AJUSTE_PI_CAP_11, NHSPDDConstantes.MODULO_BP);
            String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
            entidad.agregarToken(token.substring(6));
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + proyectoInversionDTO.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);

            String mensaje = String.format(configuracionNotificacionDTO.getMensaje(),
                    proyectoInversionDTO.getCodigoProyecto().toString(), proyectoInversionDTO.getNombreProyecto(),
                    "" + proyectoInversionDTO.getVersion(),
                    entidadDTO.getCodigoDistrital(), entidadDTO.getCodigoEntidad(), peticion.getMensaje());

            BuzonNotificacionesDTO buzonNotificacionesDTOAux = appCoreUtil.generarAlertasAutomaticasEntidadEspecificaExternosInternos(
                    NHSPDDConstantes.ROL_SPDD_OPERADOR, NHSPDDConstantes.OPERACION_SOLICITUD_AJUSTE_PI_CAP_11,
                    NHSPDDConstantes.MODULO_BP, mensaje, null, proyectoInversionDTO.getCodigoEntidad(), null, null);

            if (buzonNotificacionesDTOAux.getCodigo() == 200) {
                respuesta = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion());
                respuesta.setActualizado(1L);
                respuesta = sessionFacadeBP.modificarProyectoInversionProyecto(respuesta);
                if (respuesta.getIdProyInversion() != null) {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_SOLICITAR_AJUSTE_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);

                    //12Abril revisar
                    auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                            NHSPDDConstantes.EVENTO_SOL_AJUSTE_PINV_CAPITULO11);

                }
            }
        } catch (Exception e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_SOLICITAR_AJUSTE_INCORRECTO, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }

        return respuesta;
    }

    @Override
    public BpProyectoInversionDTO solicitarAjusteBpProyectoInversionCapitulo9(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        BpProyectoInversionDTO proyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion());
        ConfiguracionNotificacionDTO config = sessionFacadeAFS
                .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(
                        NHSPDDConstantes.OPERACION_SOLICITUD_AJUSTE_PI_CAP_9, NHSPDDConstantes.MODULO_BP);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + proyectoInversionDTO.getCodigoEntidad(),
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });
        EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);
        String mensaje = String.format(config.getMensaje(),
                proyectoInversionDTO.getCodigoProyecto().toString(), proyectoInversionDTO.getNombreProyecto(),
                "" + proyectoInversionDTO.getVersion(), entidadDTO.getCodigoDistrital(), entidadDTO.getCodigoEntidad(),
                peticion.getMensaje());
        LocalDateTime fechaActual = LocalDateTime.now();
        BuzonNotificacionesDTO ajuste = new BuzonNotificacionesDTO();
        ajuste.setTipoMensaje(0L);
        ajuste.setAsunto(config.getAsunto());
        ajuste.setCodigoUsuarioDestino(peticion.getUsuarioInscripcion());
        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        ajuste.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
        if (config.getDiasLimite() != null) {
            LocalDateTime fechaAlerta = fechaActual.plusDays(config.getDiasLimite());
            ajuste.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
        }
        ajuste.setCodigoUsuarioOrigina(NHSPDDConstantes.CODIGO_USUARIO_SISTEMA);
        ajuste.setIdConfigNotificacion(config.getIdConfigNotificacion());
        ajuste.setEstado(0);
        ajuste.setMensaje(mensaje);

        BuzonNotificacionesDTO buzonNotificacionesDTOAux = sessionFacadeAFS.guardarBuzonNotificaciones(ajuste);
        if (buzonNotificacionesDTOAux != null && buzonNotificacionesDTOAux.getIdNotificacion() != null
                && !config.getIdConfigNotificacion().equals(-1L)
                && config.getEnviarCorreo().equals(1L)) {
            asincronoUtil.sendEmail(peticion.getUsuarioInscripcion(), ajuste.getAsunto(),
                    mensaje);
        }
        if (buzonNotificacionesDTOAux.getIdNotificacion() != null) {
            respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_SOLICITUD_AJUSTE_EXITOSO,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(NHSPDDConstantes.MENSAJE_SOLICITUD_AJUSTE_EXITOSO, NHSPDDConstantes.SEVERIDAD_INFO,
                    BuzonNotificacionRegistrar.class);

            //12Abril revisar
            auditoria.crearAuditoria(buzonNotificacionesDTOAux.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                    NHSPDDConstantes.EVENTO_SOL_AJUSTE_PINV_CAPITULO9);
        }
        return respuesta;
    }

    @Override
    public RespuestaDTO gestionarArchivosUcm(BpProyectoInversionDTO bpProyectoInversionDTO) {

        mensajeLogger("entra al método gestionarArchivosUcm", NHSPDDConstantes.SEVERIDAD_INFO);

        GestionArchivoUcmDTO gestionArchivoUcmDTO;
        RespuestaReporteDTO respuestaReporte = new RespuestaReporteDTO();
        RespuestaDTO respuesta = new RespuestaDTO();

        //Se carga la información correspondiente al Reporte de la Ficha EBI
        try {
            respuestaReporte = iBPReporteConsultarService.obtenerReporteProyectoEspecificoFichaEBI(null,
                    bpProyectoInversionDTO.getIdProyInversion(), bpProyectoInversionDTO.getVersion().toString(), 0);

            gestionArchivoUcmDTO = obtenerConfUcm();
            gestionArchivoUcmDTO.setTipoDocumento(ucmFichaEbi);
            gestionArchivoUcmDTO.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
            gestionArchivoUcmDTO.setNombreEntidadAL(bpProyectoInversionDTO.getNombreEntidad());
            gestionArchivoUcmDTO.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto().toString());
            gestionArchivoUcmDTO.setNombreProyecto(bpProyectoInversionDTO.getNombreProyecto());
            gestionArchivoUcmDTO.setVerFichaEvi(String.valueOf(bpProyectoInversionDTO.getVersion()));
            gestionArchivoUcmDTO.setCategoria("FichaEbi");
            gestionArchivoUcmDTO.setReporteBytes(respuestaReporte.getReporteEnBytes());
            gestionArchivoUcmDTO.setNombreDocumento(respuestaReporte.getNombrePlantilla() + "_" + bpProyectoInversionDTO.getCodigoProyecto().toString() + "_" + bpProyectoInversionDTO.getCodigoEntidad());
            gestionArchivoUcmDTO.setIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
            gestionArchivoUcmDTO.setRutaDocumento(rutaDocumentoUCM + gestionArchivoUcmDTO.getNombreDocumento());
            gestionArchivoUcmDTO.setIdDocumento(bpProyectoInversionDTO.getMomentoUcm());

            //AQUI CONTROL DE CAMBIOS ALEX
            if (gestionArchivoUcmDTO.getReporteBytes() != null) {
                byteArrayToFile(gestionArchivoUcmDTO.getReporteBytes(), gestionArchivoUcmDTO.getRutaDocumento());
            }

            mensajeLogger("Antes de guardar FICHA_EBI", NHSPDDConstantes.SEVERIDAD_INFO);
            sessionFacadeBP.registrarArchivoUcmFichaEbi(gestionArchivoUcmDTO);
            mensajeLogger("Despues de guardar FICHA_EBI", NHSPDDConstantes.SEVERIDAD_INFO);
        } catch (Exception e) {
            spddLogger.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, BPProyInvRegistrarService.class);
        }

        // Rutina para cargar el resto de archivos.
        try {
            // 1-Inscribir, 2-registrar y 3-actulizar
            switch (bpProyectoInversionDTO.getMomentoUcm()) {
                case 1:
                    GenericoDTO fileArbol = sessionFacadeBP.obtenerBpProyInvFileArbolPorIdProy(bpProyectoInversionDTO.getIdProyInversion());
                    BpProyInvFileArbolDTO file = objectMapper.convertValue(fileArbol.getLstObjectsDTO().get(0),
                            new TypeReference<BpProyInvFileArbolDTO>() {
                            });

                    gestionArchivoUcmDTO = obtenerConfUcm();
                    gestionArchivoUcmDTO.setRutaDocumento(file.getRutaTemporal() + file.getNombre());
                    gestionArchivoUcmDTO.setNombreDocumento(file.getNombre());
                    gestionArchivoUcmDTO.setTipoDocumento(ucmAnexos);
                    gestionArchivoUcmDTO.setCategoria("Arbol_Problemas");
                    gestionArchivoUcmDTO.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
                    gestionArchivoUcmDTO.setConsecutivoArchivo(String.valueOf(file.getConsecutivo()));
                    gestionArchivoUcmDTO.setVerFichaEvi(String.valueOf(bpProyectoInversionDTO.getVersion()));
                    gestionArchivoUcmDTO.setNombreEntidadAL(bpProyectoInversionDTO.getNombreEntidad());
                    gestionArchivoUcmDTO.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto().toString());
                    gestionArchivoUcmDTO.setNombreProyecto(bpProyectoInversionDTO.getNombreProyecto());
                    gestionArchivoUcmDTO.setIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
                    gestionArchivoUcmDTO.setIdDocumento(1);
                    gestionArchivoUcmDTO.setIdArchivoArbol(file.getIdArchivoArbol()); //RCOSTA; 20210610

                    //AQUI CONTROL DE CAMBIOS ALEX
                    mensajeLogger("Antes de guardar archivo Arbol_Problemas", NHSPDDConstantes.SEVERIDAD_INFO);
                    sessionFacadeBP.registrarArchivoUcmFichaEbi(gestionArchivoUcmDTO);
                    mensajeLogger("Despues de guardar archivo Arbol_Problemas", NHSPDDConstantes.SEVERIDAD_INFO);
                    break;
                case 2:
                    BpProyInvFileEstudioDTO peticion = new BpProyInvFileEstudioDTO();
                    peticion.setIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
                    GenericoDTO listaEstudio = sessionFacadeBP.consultarTodosProyInvFileEstudioPorIdProyInv(peticion);
                    List<BpProyInvFileEstudioDTO> listaFileEstudio = objectMapper.convertValue(listaEstudio.getLstObjectsDTO(),
                            new TypeReference<List<BpProyInvFileEstudioDTO>>() {
                            });
                    for (BpProyInvFileEstudioDTO bpProyInvFileEstudioDTO : listaFileEstudio) {
                        gestionArchivoUcmDTO = obtenerConfUcm();
                        gestionArchivoUcmDTO.setRutaDocumento(bpProyInvFileEstudioDTO.getRutaTemporal() + bpProyInvFileEstudioDTO.getNombreArchivo());
                        gestionArchivoUcmDTO.setNombreDocumento(bpProyInvFileEstudioDTO.getNombreArchivo());
                        gestionArchivoUcmDTO.setTipoDocumento(ucmAnexos);
                        gestionArchivoUcmDTO.setCategoria("Estudios_Respaldo");
                        gestionArchivoUcmDTO.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
                        gestionArchivoUcmDTO.setConsecutivoArchivo(String.valueOf(bpProyInvFileEstudioDTO.getConsecutivo()));
                        gestionArchivoUcmDTO.setVerFichaEvi(String.valueOf(bpProyectoInversionDTO.getVersion()));
                        gestionArchivoUcmDTO.setNombreEntidadAL(bpProyectoInversionDTO.getNombreEntidad());
                        gestionArchivoUcmDTO.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto().toString());
                        gestionArchivoUcmDTO.setNombreProyecto(bpProyectoInversionDTO.getNombreProyecto());
                        gestionArchivoUcmDTO.setIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
                        gestionArchivoUcmDTO.setIdEstudio(bpProyInvFileEstudioDTO.getIdEstudio());
                        gestionArchivoUcmDTO.setIdDocumento(2);

                        mensajeLogger("Antes de guardar archivo Estudios_Respaldo", NHSPDDConstantes.SEVERIDAD_INFO);
                        sessionFacadeBP.registrarArchivoUcmFichaEbi(gestionArchivoUcmDTO);
                        mensajeLogger("Despues de guardar archivo Estudios_Respaldo", NHSPDDConstantes.SEVERIDAD_INFO);
                    }

                    BpProyInvFileFormulaDTO fileFormula = sessionFacadeBP.obtenerBpProyectoInversionPorIdProyInv(bpProyectoInversionDTO.getIdProyInversion());

                    gestionArchivoUcmDTO = obtenerConfUcm();
                    gestionArchivoUcmDTO.setRutaDocumento(fileFormula.getRutaTemporal() + fileFormula.getNombreArchivo());
                    gestionArchivoUcmDTO.setNombreDocumento(fileFormula.getNombreArchivo());
                    gestionArchivoUcmDTO.setTipoDocumento(ucmAnexos);
                    gestionArchivoUcmDTO.setCategoria("Formulacion");
                    gestionArchivoUcmDTO.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
                    gestionArchivoUcmDTO.setVerFichaEvi(String.valueOf(bpProyectoInversionDTO.getVersion()));
                    gestionArchivoUcmDTO.setNombreEntidadAL(bpProyectoInversionDTO.getNombreEntidad());
                    gestionArchivoUcmDTO.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto().toString());
                    gestionArchivoUcmDTO.setNombreProyecto(bpProyectoInversionDTO.getNombreProyecto());
                    gestionArchivoUcmDTO.setIdArchivoFormula(fileFormula.getIdArchFormul());
                    gestionArchivoUcmDTO.setIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
                    gestionArchivoUcmDTO.setIdDocumento(2);

                    mensajeLogger("Antes de guardar archivo Formulacion", NHSPDDConstantes.SEVERIDAD_INFO);
                    sessionFacadeBP.registrarArchivoUcmFichaEbi(gestionArchivoUcmDTO);
                    mensajeLogger("Despues de guardar archivo Formulacion", NHSPDDConstantes.SEVERIDAD_INFO);

                    BpProyInvFileRespDTO bpProyInvFileRespDTO = new BpProyInvFileRespDTO();
                    bpProyInvFileRespDTO.setIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
                    GenericoDTO genericoDTO = sessionFacadeBP.consultarTodosBpProyInvFileResFiltrado(bpProyInvFileRespDTO);
                    List<BpProyInvFileRespDTO> listaFileresp = objectMapper.convertValue(genericoDTO.getLstObjectsDTO(),
                            new TypeReference<List<BpProyInvFileRespDTO>>() {
                            });
                    for (BpProyInvFileRespDTO bpProyInvFileRespDTO2 : listaFileresp) {
                        gestionArchivoUcmDTO = obtenerConfUcm();
                        gestionArchivoUcmDTO.setRutaDocumento(bpProyInvFileRespDTO2.getRutaTemporal() + bpProyInvFileRespDTO2.getNombreArchivo());
                        gestionArchivoUcmDTO.setNombreDocumento(bpProyInvFileRespDTO2.getNombreArchivo());
                        gestionArchivoUcmDTO.setTipoDocumento(ucmAnexos);
                        gestionArchivoUcmDTO.setCategoria("Estudios_Viabilidad");
                        gestionArchivoUcmDTO.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
                        gestionArchivoUcmDTO.setConsecutivoArchivo(String.valueOf(bpProyInvFileRespDTO2.getConsecutivo()));
                        gestionArchivoUcmDTO.setVerFichaEvi(String.valueOf(bpProyectoInversionDTO.getVersion()));
                        gestionArchivoUcmDTO.setNombreEntidadAL(bpProyectoInversionDTO.getNombreEntidad());
                        gestionArchivoUcmDTO.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto().toString());
                        gestionArchivoUcmDTO.setNombreProyecto(bpProyectoInversionDTO.getNombreProyecto());
                        gestionArchivoUcmDTO.setIdViabilidaResponsable(bpProyInvFileRespDTO2.getIdViabResp());
                        gestionArchivoUcmDTO.setIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
                        gestionArchivoUcmDTO.setIdDocumento(2);
                        mensajeLogger("Antes de guardar archivo Estudios_Viabilidad", NHSPDDConstantes.SEVERIDAD_INFO);
                        sessionFacadeBP.registrarArchivoUcmFichaEbi(gestionArchivoUcmDTO);
                        mensajeLogger("Despues de guardar archivo Estudios_Viabilidad", NHSPDDConstantes.SEVERIDAD_INFO);

                    }
                    break;
                case 3:
                    BpProyectoInversionDTO peticionAux = new BpProyectoInversionDTO();
                    peticionAux.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto());
                    peticionAux.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
                    peticionAux.setIdPlanDesarrolloDistrital(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
                    peticionAux.setActualizado(0L);
                    peticionAux.setTipoOrden("DESC");
                    peticionAux.setColumnaOrdenar(VERSION_CONST);

                    TypeReference<BpProyectoInversionDTO> typeBpProyectoInversionDTO = new TypeReference<BpProyectoInversionDTO>() {
                    };
                    GenericoDTO genericoDto = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticionAux);
                    BpProyectoInversionDTO bpProyectoInversionDTOAuxVersionOficial = objectMapper
                            .convertValue(genericoDto.getLstObjectsDTO().get(0), typeBpProyectoInversionDTO);
                    BpProyectoInversionDTO bpProyectoInversionDTOAuxUltimaVersion = objectMapper
                            .convertValue(genericoDto.getLstObjectsDTO().get(1), typeBpProyectoInversionDTO);

                    BpProyInvFileEstudioDTO peticionActualizar = new BpProyInvFileEstudioDTO();
                    peticionActualizar.setIdProyInversion(bpProyectoInversionDTOAuxVersionOficial.getIdProyInversion());
                    GenericoDTO listaEstudioVersionOficial = sessionFacadeBP
                            .consultarTodosProyInvFileEstudioPorIdProyInv(peticionActualizar);
                    List<BpProyInvFileEstudioDTO> listaFileEstudioVersionOficial = objectMapper.convertValue(
                            listaEstudioVersionOficial.getLstObjectsDTO(), new TypeReference<List<BpProyInvFileEstudioDTO>>() {
                            });

                    peticionActualizar.setIdProyInversion(bpProyectoInversionDTOAuxUltimaVersion.getIdProyInversion());
                    GenericoDTO listaEstudioUltimaVersion = sessionFacadeBP
                            .consultarTodosProyInvFileEstudioPorIdProyInv(peticionActualizar);
                    List<BpProyInvFileEstudioDTO> listaFileEstudioUltimaVersion = objectMapper.convertValue(
                            listaEstudioUltimaVersion.getLstObjectsDTO(), new TypeReference<List<BpProyInvFileEstudioDTO>>() {
                            });


                    for (BpProyInvFileEstudioDTO versionOficialDto : listaFileEstudioVersionOficial) {
                        Long existe = listaFileEstudioUltimaVersion.stream()
                                .filter(fileEstudio -> fileEstudio.getNombreArchivo().equals(versionOficialDto.getNombreArchivo()))
                                .count();
                        if (existe == 0L) {
                            gestionArchivoUcmDTO = obtenerConfUcm();
                            gestionArchivoUcmDTO.setRutaDocumento(versionOficialDto.getRutaTemporal() + versionOficialDto.getNombreArchivo());
                            gestionArchivoUcmDTO.setNombreDocumento(versionOficialDto.getNombreArchivo());
                            gestionArchivoUcmDTO.setTipoDocumento(ucmAnexos);
                            gestionArchivoUcmDTO.setCategoria("Estudios_Respaldo");
                            gestionArchivoUcmDTO.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
                            gestionArchivoUcmDTO.setConsecutivoArchivo(String.valueOf(versionOficialDto.getConsecutivo()));
                            gestionArchivoUcmDTO.setVerFichaEvi(String.valueOf(bpProyectoInversionDTO.getVersion()));
                            gestionArchivoUcmDTO.setNombreEntidadAL(bpProyectoInversionDTO.getNombreEntidad());
                            gestionArchivoUcmDTO.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto().toString());
                            gestionArchivoUcmDTO.setNombreProyecto(bpProyectoInversionDTO.getNombreProyecto());
                            gestionArchivoUcmDTO.setIdEstudio(versionOficialDto.getIdEstudio());
                            gestionArchivoUcmDTO.setIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
                            gestionArchivoUcmDTO.setIdDocumento(3);

                            mensajeLogger("Antes de guardar archivo Estudios_Respaldo", NHSPDDConstantes.SEVERIDAD_INFO);
                            sessionFacadeBP.registrarArchivoUcmFichaEbi(gestionArchivoUcmDTO);
                            mensajeLogger("Despues de guardar archivo Estudios_Respaldo", NHSPDDConstantes.SEVERIDAD_INFO);
                        }
                    }

                    BpProyInvFileRespDTO bpProyInvFileRespDTOActualizar = new BpProyInvFileRespDTO();
                    bpProyInvFileRespDTOActualizar.setIdProyInversion(bpProyectoInversionDTOAuxVersionOficial.getIdProyInversion());
                    GenericoDTO genericoDTOViabilidadVersionOficial = sessionFacadeBP
                            .consultarTodosBpProyInvFileResFiltrado(bpProyInvFileRespDTOActualizar);
                    List<BpProyInvFileRespDTO> listaFilerespViabilidad = objectMapper.convertValue(
                            genericoDTOViabilidadVersionOficial.getLstObjectsDTO(),
                            new TypeReference<List<BpProyInvFileRespDTO>>() {
                            });

                    bpProyInvFileRespDTOActualizar.setIdProyInversion(bpProyectoInversionDTOAuxUltimaVersion.getIdProyInversion());
                    GenericoDTO genericoDTOViabilidadUltimaVersion = sessionFacadeBP
                            .consultarTodosBpProyInvFileResFiltrado(bpProyInvFileRespDTOActualizar);
                    List<BpProyInvFileRespDTO> listaFilerespViabilidadUltimaVersion = objectMapper.convertValue(
                            genericoDTOViabilidadUltimaVersion.getLstObjectsDTO(),
                            new TypeReference<List<BpProyInvFileRespDTO>>() {
                            });

                    for (BpProyInvFileRespDTO viabilidadVersionOficial : listaFilerespViabilidad) {
                        Long existe = listaFilerespViabilidadUltimaVersion.stream()
                                .filter(viabilidadUltimaVersion -> viabilidadUltimaVersion.getNombreArchivo().equals(viabilidadVersionOficial.getNombreArchivo()))
                                .count();

                        if (existe == 0L) {
                            gestionArchivoUcmDTO = obtenerConfUcm();
                            gestionArchivoUcmDTO.setRutaDocumento(viabilidadVersionOficial.getRutaTemporal() + viabilidadVersionOficial.getNombreArchivo());
                            gestionArchivoUcmDTO.setNombreDocumento(viabilidadVersionOficial.getNombreArchivo());
                            gestionArchivoUcmDTO.setTipoDocumento(ucmAnexos);
                            gestionArchivoUcmDTO.setCategoria("Estudios_Viabilidad");
                            gestionArchivoUcmDTO.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
                            gestionArchivoUcmDTO.setConsecutivoArchivo(String.valueOf(viabilidadVersionOficial.getConsecutivo()));
                            gestionArchivoUcmDTO.setVerFichaEvi(String.valueOf(bpProyectoInversionDTO.getVersion()));
                            gestionArchivoUcmDTO.setNombreEntidadAL(bpProyectoInversionDTO.getNombreEntidad());
                            gestionArchivoUcmDTO.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto().toString());
                            gestionArchivoUcmDTO.setNombreProyecto(bpProyectoInversionDTO.getNombreProyecto());
                            gestionArchivoUcmDTO.setIdViabilidaResponsable(viabilidadVersionOficial.getIdViabResp());
                            gestionArchivoUcmDTO.setIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
                            gestionArchivoUcmDTO.setIdDocumento(3);

                            mensajeLogger("Antes de guardar archivo Estudios_Viabilidad", NHSPDDConstantes.SEVERIDAD_INFO);
                            sessionFacadeBP.registrarArchivoUcmFichaEbi(gestionArchivoUcmDTO);
                            mensajeLogger("Despues de guardar archivo Estudios_Viabilidad", NHSPDDConstantes.SEVERIDAD_INFO);
                        }
                    }

                    //Ajustes RCOSTA; 20210708
                    BpProyInvFileArbolDTO fileArbolUltimaVersion = new BpProyInvFileArbolDTO();
                    BpProyInvFileArbolDTO fileArbolVersionOficial = new BpProyInvFileArbolDTO();

                    //Se obtiene la versión oficial del Archivo Arbol
                    GenericoDTO fileVersionOficial = sessionFacadeBP
                            .obtenerBpProyInvFileArbolPorIdProy(bpProyectoInversionDTOAuxVersionOficial.getIdProyInversion());

                    if (!fileVersionOficial.getLstObjectsDTO().isEmpty()) {
                        fileArbolVersionOficial = objectMapper.convertValue(fileVersionOficial.getLstObjectsDTO().get(0),
                                new TypeReference<BpProyInvFileArbolDTO>() {
                                });
                    }

                    //Se obtiene la última versión del Archivo Arbol
                    GenericoDTO fileVersionUltimaVersion = sessionFacadeBP
                            .obtenerBpProyInvFileArbolPorIdProy(bpProyectoInversionDTOAuxUltimaVersion.getIdProyInversion());

                    if (!fileVersionUltimaVersion.getLstObjectsDTO().isEmpty()) {
                        fileArbolUltimaVersion = objectMapper.convertValue(fileVersionUltimaVersion.getLstObjectsDTO().get(0),
                                new TypeReference<BpProyInvFileArbolDTO>() {
                                });
                    }

                    if (!fileArbolVersionOficial.getNombre().equals(fileArbolUltimaVersion.getNombre())) {
                        gestionArchivoUcmDTO = obtenerConfUcm();
                        gestionArchivoUcmDTO.setRutaDocumento(fileArbolVersionOficial.getRutaTemporal() + fileArbolVersionOficial.getNombre());
                        gestionArchivoUcmDTO.setNombreDocumento(fileArbolVersionOficial.getNombre());
                        gestionArchivoUcmDTO.setTipoDocumento(ucmAnexos);
                        gestionArchivoUcmDTO.setCategoria("Arbol_Problemas");
                        gestionArchivoUcmDTO.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
                        gestionArchivoUcmDTO.setConsecutivoArchivo(String.valueOf(fileArbolVersionOficial.getConsecutivo()));
                        gestionArchivoUcmDTO.setVerFichaEvi(bpProyectoInversionDTO.getVersion().toString());
                        gestionArchivoUcmDTO.setNombreEntidadAL(bpProyectoInversionDTO.getNombreEntidad());
                        gestionArchivoUcmDTO.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto().toString());
                        gestionArchivoUcmDTO.setNombreProyecto(bpProyectoInversionDTO.getNombreProyecto());
                        gestionArchivoUcmDTO.setIdArchivoArbol(fileArbolVersionOficial.getIdArchivoArbol());
                        gestionArchivoUcmDTO.setIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
                        gestionArchivoUcmDTO.setIdDocumento(3);

                        mensajeLogger("Antes de guardar archivo Arbol_Problemas", NHSPDDConstantes.SEVERIDAD_INFO);
                        sessionFacadeBP.registrarArchivoUcmFichaEbi(gestionArchivoUcmDTO);
                        mensajeLogger("Despues de guardar archivo Arbol_Problemas", NHSPDDConstantes.SEVERIDAD_INFO);
                    }

                    BpProyInvFileFormulaDTO fileFormulaVersionOficial = sessionFacadeBP
                            .obtenerBpProyectoInversionPorIdProyInv(bpProyectoInversionDTOAuxVersionOficial.getIdProyInversion());

                    BpProyInvFileFormulaDTO fileFormulaUltimaVersion = sessionFacadeBP
                            .obtenerBpProyectoInversionPorIdProyInv(bpProyectoInversionDTOAuxUltimaVersion.getIdProyInversion());
                    if (!fileFormulaVersionOficial.getNombreArchivo().equals(fileFormulaUltimaVersion.getNombreArchivo())) {
                        gestionArchivoUcmDTO = obtenerConfUcm();
                        gestionArchivoUcmDTO.setRutaDocumento(fileFormulaVersionOficial.getRutaTemporal() + fileFormulaVersionOficial.getNombreArchivo());
                        gestionArchivoUcmDTO.setNombreDocumento(fileFormulaVersionOficial.getNombreArchivo());
                        gestionArchivoUcmDTO.setTipoDocumento(ucmAnexos);
                        gestionArchivoUcmDTO.setCategoria("Formulacion");
                        gestionArchivoUcmDTO.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
                        gestionArchivoUcmDTO.setVerFichaEvi(String.valueOf(bpProyectoInversionDTO.getVersion()));
                        gestionArchivoUcmDTO.setNombreEntidadAL(bpProyectoInversionDTO.getNombreEntidad());
                        gestionArchivoUcmDTO.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto().toString());
                        gestionArchivoUcmDTO.setNombreProyecto(bpProyectoInversionDTO.getNombreProyecto());
                        gestionArchivoUcmDTO.setIdArchivoFormula(fileFormulaVersionOficial.getIdArchFormul());
                        gestionArchivoUcmDTO.setIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
                        gestionArchivoUcmDTO.setIdDocumento(3);

                        mensajeLogger("Antes de guardar archivo Formulacion", NHSPDDConstantes.SEVERIDAD_INFO);
                        sessionFacadeBP.registrarArchivoUcmFichaEbi(gestionArchivoUcmDTO);
                        mensajeLogger("Despues de guardar archivo Formulacion", NHSPDDConstantes.SEVERIDAD_INFO);
                    }

                    break;

                default:
                    break;
            }
        } catch (Exception e) {
            mensajeLogger("ERROR -> " + e.getMessage(), NHSPDDConstantes.SEVERIDAD_ERROR);
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENVIO_ARCHIVO_UCM_ERROR,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
        }

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENVIO_ARCHIVO_UCM_EXITOSO,
                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));

        return respuesta;
    }

    @Override
    public RespuestaDTO notificarEstadoGeoproceso(ConfiguracionNotificacionDTO peticion) throws SpddExceptions, JsonProcessingException {

        RespuestaDTO respuestaDTO = new RespuestaDTO();
        String mensaje;
        if (peticion.getEstado().equals(1L)) {
            ConfiguracionNotificacionDTO configuracionNotificacionDTO =
                    sessionFacadeAFS.consultarConfiguracionNotificacionPorOperacionOrigenYModulo(
                            NHSPDDConstantes.OPERACION_NOTIFICAR_ESTADO_GEOPROCESO_EXITOSO, NHSPDDConstantes.MODULO_PA);
            mensaje = configuracionNotificacionDTO.getMensaje();
            appCoreUtil.generarAlertasAutomaticasAsincrono(rolAdmin, NHSPDDConstantes.OPERACION_NOTIFICAR_ESTADO_GEOPROCESO_EXITOSO,
                    NHSPDDConstantes.MODULO_PA, mensaje, configuracionNotificacionDTO.getAsunto());

        } else {
            ConfiguracionNotificacionDTO configuracionNotificacionDTO =
                    sessionFacadeAFS.consultarConfiguracionNotificacionPorOperacionOrigenYModulo(
                            NHSPDDConstantes.OPERACION_NOTIFICAR_ESTADO_GEOPROCESO_FALLIDO, NHSPDDConstantes.MODULO_PA);
            mensaje = configuracionNotificacionDTO.getMensaje() + "\nDetalle: " + peticion.getMensaje();
            appCoreUtil.generarAlertasAutomaticasAsincrono(rolAdmin, NHSPDDConstantes.OPERACION_NOTIFICAR_ESTADO_GEOPROCESO_FALLIDO,
                    NHSPDDConstantes.MODULO_PA, mensaje, configuracionNotificacionDTO.getAsunto());
        }
        respuestaDTO.setMsgRespuesta(mensaje);
        respuestaDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        return respuestaDTO;
    }

    /**
     * Convierte una cadena base 64 en archivo
     *
     * @param base64      String que contiene el formato base64
     * @param rutaArchivo String que contiene la ruta donde se aloja el archivo
     */
    private void byteArrayToFile(String base64, String rutaArchivo) {
        File file = new File(rutaArchivo);
        try (FileOutputStream fos = new FileOutputStream(file)) {
            // To be short I use a corrupted PDF string, so make sure to use a valid one if you want to preview the PDF file
            byte[] decoder = Base64.getDecoder().decode(base64);
            fos.write(decoder);
            mensajeLogger("Se escribe el archivo en la ruta " + rutaArchivo, NHSPDDConstantes.SEVERIDAD_INFO);
        } catch (Exception e) {
            mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_FATAL);
        }
    }

    /**
     * Metodo que permite obtener Ucm
     *
     * @return un objeto de tipo Dto que contiene la gestion de archivo UCM
     */
    private GestionArchivoUcmDTO obtenerConfUcm() {
        GestionArchivoUcmDTO gestionArchivoUcmDTO = new GestionArchivoUcmDTO();
        gestionArchivoUcmDTO.setUrlAuth(ucmUrlAuth);
        gestionArchivoUcmDTO.setUrlService(ucmUrlService);
        gestionArchivoUcmDTO.setUserNameUcm(ucmUsername);
        gestionArchivoUcmDTO.setPasswordUcm(ucmPassword);
        gestionArchivoUcmDTO.setSecurityGroupUcm(ucmSecurityGroup);

        return gestionArchivoUcmDTO;
    }
}
