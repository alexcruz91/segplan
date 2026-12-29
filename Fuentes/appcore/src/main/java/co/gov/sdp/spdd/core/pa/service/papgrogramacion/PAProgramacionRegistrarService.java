package co.gov.sdp.spdd.core.pa.service.papgrogramacion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.report.JobFichaEbi;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionConsultarService;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionRegistrarService;
import co.gov.sdp.spdd.core.reports.ReportsComponent;
import co.gov.sdp.spdd.data.model.pa.*;
import co.gov.sdp.spdd.data.model.view.VistaDatosUbicacion;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import oracle.jdbc.OracleTypes;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo PA.
 * Permite que el controlador pueda utilizar los servicios de registrar
 *
 * @author Juan David Trujillo Jaramillo
 * @author Daniel Delgado
 * @version 1.0  18/08/2020
 */

@Service
public class PAProgramacionRegistrarService extends TipoReferenciaConversion
        implements IPAProgramacionRegistrarService {

    /**
     * Inyeccion del SessionFacade del modulo PA
     */
    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    InconsistenciasUtil incosistenciasUtil;

    @Autowired
    IPAProgramacionConsultarService paProgramacionConsultarService;

    /**
     * Inyecciones utiles
     */

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    AppCoreUtil appCoreUtil;

    /**
     * Instacia que permite generar los reportes en formato PDF, Excel y XML
     */
    @Autowired
    ReportsComponent reportesComponent;

    @Autowired
    MetodosRest<RespuestaApiDTO<UsuariosSeguridadDTO>> usuario;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    HttpServletRequest request;

    @Autowired
    AsincronoUtil asincronoUtil;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Override
    public PaActividadAsociadaDTO registrarPaActividadAsociada(PaActividadAsociadaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        if (peticion.getIdProyPmr() != null && peticion.getIdProyPmr().equals(-1L)) {
            peticion.setIdProyPmr(null);
        }
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerPaProyInvAsociadoPorId(peticion.getIdProyInvPa());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean guardarFechaValido = validarFechaPlanAccion(proyecto);
        PaActividadAsociadaDTO respuesta = null;
        if (guardarFechaValido) {
            ReglaNegocioLsDTO anuaSuma = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_SUMA);
            if (peticion.getIdProyInvInd() != null) {
                BpProyInvMpIndDTO indicadorMeta = sessionFacadeBP.consultarBpProyInvMpIndPorId(peticion.getIdProyInvInd());
                Long idPaActividadConsultar = peticion.getIdPaActividad();
                if (idPaActividadConsultar == null) {
                    idPaActividadConsultar = -1L;
                }
                GenericoDTO auxActi = sessionFacadePA
                        .obtenerActividadAsociadaPorIdActividadYPorIdProyInd(idPaActividadConsultar, indicadorMeta.getIdMetaProdInd());
                List<PaActividadAsociadaDTO> lista = objectMapper.convertValue(auxActi.getLstObjectsDTO(),
                        typeReferenceListPaActividadAsociadaDTO);
                if (peticion.getIdPaActividad() != null) {
                    PaActividadAsociadaDTO actividad = sessionFacadePA
                            .consultarPaActividadAsociadaPorIdPaActividad(peticion.getIdPaActividad());
                    if (!peticion.getIdLsTipoAnua().equals(actividad.getIdLsTipoAnua()) && !lista.isEmpty()) {
                        if (lista.size() == 1) {
                            if (!(lista.get(0).getIdLsTipoAnua().equals(anuaSuma.getValor())
                                    && peticion.getIdLsTipoAnua().equals(anuaSuma.getValor()))) {
                                respuesta = new PaActividadAsociadaDTO();
                                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                                respuesta.setMsgRespuesta(
                                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE_INDICADOR,
                                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                                return respuesta;
                            }
                        } else {
                            if (!peticion.getIdLsTipoAnua().equals(anuaSuma.getValor())) {
                                respuesta = new PaActividadAsociadaDTO();
                                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                                respuesta.setMsgRespuesta(
                                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE_INDICADOR,
                                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                                return respuesta;
                            }
                        }
                    }
                } else {
                    if (!lista.isEmpty()) {
                        if (lista.size() == 1) {
                            if (!(lista.get(0).getIdLsTipoAnua().equals(anuaSuma.getValor())
                                    && peticion.getIdLsTipoAnua().equals(anuaSuma.getValor()))) {
                                respuesta = new PaActividadAsociadaDTO();
                                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                                respuesta.setMsgRespuesta(
                                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE_INDICADOR,
                                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                                return respuesta;
                            }
                        } else {
                            if (!peticion.getIdLsTipoAnua().equals(anuaSuma.getValor())) {
                                respuesta = new PaActividadAsociadaDTO();
                                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                                respuesta.setMsgRespuesta(
                                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE_INDICADOR,
                                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                                return respuesta;
                            }
                        }
                    }
                }
            }

            if (peticion.getIdPaActividad() != null) {
                PaActividadAsociadaDTO actividad = sessionFacadePA
                        .consultarPaActividadAsociadaPorIdPaActividad(peticion.getIdPaActividad());
                if (!peticion.getPonderacion().equals(actividad.getPonderacion())) {

                    proyecto.setSumPond((proyecto.getSumPond() - actividad.getPonderacion()) + peticion.getPonderacion());
                    sessionFacadePA.guardarPaProyInvAsociado(proyecto);
                    respuesta = sessionFacadePA.registrarPaActividadAsociada(peticion);
                    respuesta.setSumPonderacion(proyecto.getSumPond());

                } else {

                    respuesta = sessionFacadePA.registrarPaActividadAsociada(peticion);
                }
                PaActividadAsociadaDTO modificado = sessionFacadePA
                        .consultarPaActividadAsociadaPorIdPaActividad(peticion.getIdPaActividad());
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_REGISTRAR_PAPROYINVASOCIADO_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                        peticion.getLenguaje()));
                //2 Mayo
                auditoria.crearAuditoria(actividad.toString(), auditoria.obtenerDiferencias(actividad, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA,
                        NHSPDDConstantes.EVENTO_PA_MODIFICAR_ACTIVIDAD_ASOCIADA);
                return respuesta;
            } else {
                PaActividadAsociadaDTO aux = sessionFacadePA
                        .consultarPaActividadAsociadaPorIdActividad(peticion.getIdActividad());
                if (aux.getIdPaActividad() == null) {

                    proyecto.setSumPond(proyecto.getSumPond() + peticion.getPonderacion());
                    sessionFacadePA.guardarPaProyInvAsociado(proyecto);
                    respuesta = sessionFacadePA.registrarPaActividadAsociada(peticion);
                    PaActividadAsociadaDTO original = SerializationUtils.clone(respuesta);
                    respuesta.setSumPonderacion(proyecto.getSumPond());
                    if (respuesta.getIdActividad() != null) {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_REGISTRAR_PAPROYINVASOCIADO_CORRECTAMENTE,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                        //2 Mayo
                        auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                                NHSPDDConstantes.EVENTO_PA_CREAR_ACTIVIDAD_ASOCIADA);

                    } else {
                        respuesta = new PaActividadAsociadaDTO();
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    }
                    return respuesta;

                } else {
                    respuesta = new PaActividadAsociadaDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    return respuesta;
                }

            }
        } else {
            respuesta = new PaActividadAsociadaDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION,
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);

            return respuesta;
        }


    }

    @Override
    public PaActUbiEtarioDTO registrarGrupoEtarioUbicacion(PaActUbiEtarioDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        PaActUbiEtarioDTO respuesta = new PaActUbiEtarioDTO();
        if (fechaValida) {
            List<PaActUbiEtarioDTO> lista = sessionFacadePA.obtenerGrupoEtarioPorIdUbicacion(peticion.getIdPaUbicacion());

            for (PaActUbiEtarioDTO paActUbiEtarioDTO : lista) {
                if (paActUbiEtarioDTO.getIdPoblacion().equals(peticion.getIdPoblacion())
                        && paActUbiEtarioDTO.getIdPaUbicacion().equals(peticion.getIdPaUbicacion())
                        && !paActUbiEtarioDTO.getIdUbiEtario().equals(peticion.getIdUbiEtario())) {
                    respuesta = new PaActUbiEtarioDTO();
                    respuesta.setCodigoRespuesta(209);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    return respuesta;
                }
            }
            if (peticion.getIdUbiEtario() != null) {
                PaActUbiEtarioDTO registroOriginal = sessionFacadePA.obtenerGrupoEtarioPorIdUbiEtario(peticion.getIdUbiEtario());
                List<PaActUbiSegPobDTO> listaSeguimientos = sessionFacadePA.consultarPaActUbiSegPobPorIdUbiEtario(peticion.getIdUbiEtario());
                boolean puedeEditar = registroOriginal.getIdPoblacion().equals(peticion.getIdPoblacion())
                        && !registroOriginal.getMagnitud().equals(peticion.getMagnitud());
                if (!puedeEditar && listaSeguimientos != null && !listaSeguimientos.isEmpty()) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_PA_ACT_UBI_ETARIO_INCORRECTAMENTE_CON_SEGUIMIENTO,
                            PaqueteMensajeEnum.MENSAJES, ""));

                    return respuesta;
                }
            }
            respuesta = sessionFacadePA.registrarGrupoEtarioUbicacion(peticion);
            PaActUbiEtarioDTO original = SerializationUtils.clone(respuesta);
            if (peticion.getIdUbiEtario() != null) {
                PaActUbiEtarioDTO peticionOriginal = sessionFacadePA
                        .consultarPaActUbiEtarioPorId(peticion.getIdUbiEtario());
                //2 Mayo
                auditoria.crearAuditoria(respuesta.toString(), auditoria.obtenerDiferencias(peticionOriginal, respuesta),
                        NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_MODIFICAR_GRUPO_ETARIO_UBICA);
            }

            if (respuesta != null && respuesta.getIdUbiEtario() != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_COMPROMISO_ESPECIFICO_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                if (peticion.getIdUbiEtario() == null) {
                    //2 Mayo
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                            NHSPDDConstantes.EVENTO_PA_CREAR_GRUPO_ETARIO_UBICA);
                }

            } else {
                respuesta = new PaActUbiEtarioDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }

            // Se invoca proceso que carga información que debe ser visualizado en el VC.
            // 20220205 - Richard Costa - Req. Actualización del VC.
            sessionFacadePA.adicionarAvanceRecursoProyVC(peticion.getIdPaUbicacion());


        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION,
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }

        return respuesta;

    }

    @Override
    public PaActUbicacionDTO copiarUbicacionesInversion(PaActUbicacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaActUbicacionDTO ubicaciones = new PaActUbicacionDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            List<String> ubicacionesLista = Arrays.asList(peticion.getUbicacionesConcatenadas().split(";"));
            ReglaNegocioLsDTO reglaCreciente = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("MP_ENT_ANUAL_CRECI");
            ReglaNegocioLsDTO reglaDecreciente = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("MP_ENT_ANUAL_DECRE");
            PaActividadAsociadaDTO actividad = sessionFacadePA.consultarPaActividadAsociadaPorIdPaActividad(peticion.getIdPaActividad());
            if (actividad.getIdLsTipoAnua().equals(reglaDecreciente.getValor()) ||
                    actividad.getIdLsTipoAnua().equals(reglaCreciente.getValor())) {
                if (ubicacionesLista.size() > 1) {
                    ubicaciones.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                    ubicaciones.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_COPIAR_UBICACIONES_MAS_UNA_SELECCIONADA,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    return ubicaciones;
                } else {
                    GenericoDTO respuesta = sessionFacadePA.consultarTodosPaActUbicacionPorIdPaActividad(actividad.getIdPaActividad());
                    TypeReference<List<PaActUbicacionDTO>> typePaActividadAsociadaDTO = new TypeReference<List<PaActUbicacionDTO>>() {
                    };
                    List<PaActUbicacionDTO> listaPaActUbicacionDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                            typePaActividadAsociadaDTO);
                    if (listaPaActUbicacionDTO != null && listaPaActUbicacionDTO.size() > 1) {
                        ubicaciones.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                        ubicaciones.setMsgRespuesta(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_COPIAR_UBICACIONES_MAS_UNA_SELECCIONADA,
                                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                        return ubicaciones;
                    }
                }
            }
            boolean copia = false;
            GenericoDTO genericoUbicaciones = sessionFacadePA
                    .consultarTodosPaActUbicacionPorIdPaActividad(peticion.getIdPaActividad());
            List<PaActUbicacionDTO> listaUbicaciones = objectMapper.convertValue(genericoUbicaciones.getLstObjectsDTO(),
                    typeReferenceListPaActUbicacionDTO);
            List<String> ubicacionesContenidas = new ArrayList<>();
            for (PaActUbicacionDTO paActUbicacionDTO2 : listaUbicaciones) {
                if (paActUbicacionDTO2.getIdUbicacionCopia() != null) {
                    ubicacionesContenidas.add(paActUbicacionDTO2.getIdUbicacionCopia().toString());
                }
            }

            for (String x : ubicacionesLista) {
                PaActUbicacionDTO paActUbicacionDTO = new PaActUbicacionDTO();

                if (!ubicacionesContenidas.contains(x)) {
                    copia = true;

                    PaActUbicacionDTO aux = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(Long.parseLong(x));
                    paActUbicacionDTO.setDenominacion(aux.getDenominacion());
                    asignarMetaPlanNuevo(paActUbicacionDTO, actividad);
                    paActUbicacionDTO.setCodLimit(aux.getCodLimit());
                    paActUbicacionDTO.setCodTematica(aux.getCodTematica());
                    paActUbicacionDTO.setIdPaActividad(peticion.getIdPaActividad());
                    paActUbicacionDTO.setMetaPlan(aux.getMetaPlan());
                    paActUbicacionDTO.setIdUbicacionCopia(aux.getIdPaUbicacion());
                    if (aux.getDireccion() != null) {
                        paActUbicacionDTO.setDireccion(aux.getDireccion());

                    }
                    if (aux.getNombre() != null) {
                        paActUbicacionDTO.setNombre(aux.getNombre());
                    }

                    Long idProyectoDestino = sessionFacadeBP.consultarBpProyectoInversionPorIdActividad(actividad.getIdActividad());
                    List<PaActUbicacionDTO> tieneAsociacionBPLimite = sessionFacadePA.consultarUbicacionAsociadaALimiteProyecto(aux.getCodLimit(), idProyectoDestino);
                    if (tieneAsociacionBPLimite == null || tieneAsociacionBPLimite.isEmpty()) {
                        ubicaciones.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                        ubicaciones.setMsgRespuesta(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_COPIAR_UBICACIONES_LIMITE_INCORRECTO,
                                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                        return ubicaciones;
                    }

                    paActUbicacionDTO = sessionFacadePA.guadarPaActUbicacion(paActUbicacionDTO);

                    List<GeoUbicacionPgActTxDTO> listaPgActTxDTO = sessionFacadePA.obtenerTodosGeoUbicacionPgActTxPorIdPaUbicacion(aux.getIdPaUbicacion());
                    List<GeoUbicacionPtActTxDTO> listaPtActTxDTO = sessionFacadePA.obtenerTodosGeoUbicacionPtActTxPorIdPaUbicacion(aux.getIdPaUbicacion());
                    List<GeoUbicacionPlActTxDTO> listaPlActTxDTO = sessionFacadePA.obtenerTodosGeoUbicacionPlActTxPorIdPaUbicacion(aux.getIdPaUbicacion());

                    if (listaPgActTxDTO != null && !listaPgActTxDTO.isEmpty()) {
                        for (GeoUbicacionPgActTxDTO pgActTemp : listaPgActTxDTO) {
                            long idPt = pgActTemp.getIdUbicPgTx();
                            pgActTemp.setIdUbicPgTx(null);
                            pgActTemp.setIdPaUbicacion(paActUbicacionDTO.getIdPaUbicacion());
                            GeoUbicacionPgActTxDTO nuevoRegistro = sessionFacadePA.registrarGeoUbicacionPgActTx(pgActTemp);
                            pgActTemp.setIdUbicPgTx(idPt);
                            registrarLocalidadesDepartamentosPg(pgActTemp, nuevoRegistro);

                        }
                    }

                    if (listaPtActTxDTO != null && !listaPtActTxDTO.isEmpty()) {
                        for (GeoUbicacionPtActTxDTO ptActTemp : listaPtActTxDTO) {
                            long idPt = ptActTemp.getIdUbicPtTx();
                            ptActTemp.setIdUbicPtTx(null);
                            ptActTemp.setIdPaUbicacion(paActUbicacionDTO.getIdPaUbicacion());
                            GeoUbicacionPtActTxDTO nuevoRegistro = sessionFacadePA.registrarGeoUbicacionPtActTx(ptActTemp);
                            ptActTemp.setIdUbicPtTx(idPt);
                            registrarLocalidadesDepartamentosPt(ptActTemp, nuevoRegistro);
                        }
                    }

                    if (listaPlActTxDTO != null && !listaPlActTxDTO.isEmpty()) {
                        for (GeoUbicacionPlActTxDTO plActTemp : listaPlActTxDTO) {
                            long idPt = plActTemp.getIdUbicPlTx();
                            plActTemp.setIdUbicPlTx(null);
                            plActTemp.setIdPaUbicacion(paActUbicacionDTO.getIdPaUbicacion());
                            GeoUbicacionPlActTxDTO nuevoRegistro = sessionFacadePA.registrarGeoUbicacionPlActTx(plActTemp);
                            plActTemp.setIdUbicPlTx(idPt);
                            registrarLocalidadesDepartamentosPl(plActTemp, nuevoRegistro);
                        }
                    }

                }
            }

            if (copia) {
                ubicaciones.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                ubicaciones
                        .setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_COPIAR_UBICACIONES_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                //2 Mayo
                auditoria.crearAuditoria(peticion.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                        NHSPDDConstantes.EVENTO_PA_CREAR_COPIAR_UBICA_INVE);

            } else {
                ubicaciones.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                ubicaciones.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_COPIAR_UBICACIONES_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            appCoreUtil.mensajeRespuesta(ubicaciones, NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION,
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES,
                    ubicaciones.getLenguaje(), null);
        }


        return ubicaciones;

    }

    /**
     * Método que copia las tablas geograficas para PG
     *
     * @param pgActTemp     registro original a copiar
     * @param nuevoRegistro registro creado para recibir la copia
     * @throws SpddExceptions excepcion general
     */
    private void registrarLocalidadesDepartamentosPg(GeoUbicacionPgActTxDTO pgActTemp, GeoUbicacionPgActTxDTO nuevoRegistro) throws SpddExceptions {
        List<UbiDetalleDepartamenPg> detalleDepartamento = sessionFacadePA.obtenerListaUbiDetalleDepartamentoByIdUbicPgTx(pgActTemp.getIdUbicPgTx());
        for (UbiDetalleDepartamenPg departamento : detalleDepartamento) {
            GeoUbicacionPgActTx objPg = new GeoUbicacionPgActTx();
            objPg.setIdUbicPgTx(nuevoRegistro.getIdUbicPgTx());
            UbiDetalleDepartamenPg nuevoObj = new UbiDetalleDepartamenPg();
            nuevoObj.setCodDepartamento(departamento.getCodDepartamento());
            nuevoObj.setCodMunicipio(departamento.getCodMunicipio());
            nuevoObj.setNomDepartamento(departamento.getNomDepartamento());
            nuevoObj.setNomMunicipio(departamento.getNomMunicipio());
            nuevoObj.setIdUbicPgTx(objPg);
            nuevoObj.setIdUbiDetaDeparPg(null);
            sessionFacadePA.guardarUbiDetalleDepartamentosPg(nuevoObj);
        }
        List<UbiDetalleLocalidadPg> detalleLocalidad = sessionFacadePA.obtenerListaUbiDetalleLocalidadByIdUbicPgTx(pgActTemp.getIdUbicPgTx());
        for (UbiDetalleLocalidadPg localidad : detalleLocalidad) {
            GeoUbicacionPgActTx objPg = new GeoUbicacionPgActTx();
            objPg.setIdUbicPgTx(nuevoRegistro.getIdUbicPgTx());
            UbiDetalleLocalidadPg nuevoObj = new UbiDetalleLocalidadPg();
            nuevoObj.setIdUbicPgTx(objPg);
            nuevoObj.setIdUbiDetaLocaPg(null);
            nuevoObj.setCodLocalidad(localidad.getCodLocalidad());
            nuevoObj.setCodBarrio(localidad.getCodBarrio());
            nuevoObj.setCodUPR(localidad.getCodUPR());
            nuevoObj.setCodUPZ(localidad.getCodUPZ());
            nuevoObj.setCodVereda(localidad.getCodVereda());
            nuevoObj.setNomBarrio(localidad.getNomBarrio());
            nuevoObj.setNomLocalidad(localidad.getNomLocalidad());
            nuevoObj.setNomUPR(localidad.getNomUPR());
            nuevoObj.setNomUPZ(localidad.getNomUPZ());
            nuevoObj.setNomVereda(localidad.getNomVereda());
            sessionFacadePA.guardarUbiDetalleLocalidadPg(nuevoObj);
        }
    }

    /**
     * Método que copia las tablas geograficas para PT
     *
     * @param ptActTemp     registro original a copiar
     * @param nuevoRegistro registro creado para recibir la copia
     * @throws SpddExceptions excepcion general
     */
    private void registrarLocalidadesDepartamentosPt(GeoUbicacionPtActTxDTO ptActTemp, GeoUbicacionPtActTxDTO nuevoRegistro) throws SpddExceptions {
        List<UbiDetalleDepartamenPt> detalleDepartamento = sessionFacadePA.obtenerListaUbiDetalleDepartamentoByIdUbicPtTx(ptActTemp.getIdUbicPtTx());
        for (UbiDetalleDepartamenPt departamento : detalleDepartamento) {
            GeoUbicacionPtActTx objPt = new GeoUbicacionPtActTx();
            objPt.setIdUbicPtTx(nuevoRegistro.getIdUbicPtTx());
            UbiDetalleDepartamenPt nuevoObj = new UbiDetalleDepartamenPt();
            nuevoObj.setCodDepartamento(departamento.getCodDepartamento());
            nuevoObj.setCodMunicipio(departamento.getCodMunicipio());
            nuevoObj.setNomDepartamento(departamento.getNomDepartamento());
            nuevoObj.setNomMunicipio(departamento.getNomMunicipio());
            nuevoObj.setIdUbicPtTx(objPt);
            nuevoObj.setIdUbiDetaDeparPl(null);
            sessionFacadePA.guardarUbiDetalleDepartamentosPt(nuevoObj);
        }
        List<UbiDetalleLocalidadPt> detalleLocalidad = sessionFacadePA.obtenerListaUbiDetalleLocalidadByIdUbicPtTx(ptActTemp.getIdUbicPtTx());
        for (UbiDetalleLocalidadPt localidad : detalleLocalidad) {
            GeoUbicacionPtActTx objPt = new GeoUbicacionPtActTx();
            objPt.setIdUbicPtTx(nuevoRegistro.getIdUbicPtTx());
            UbiDetalleLocalidadPt nuevoObj = new UbiDetalleLocalidadPt();
            nuevoObj.setIdUbicPtTx(objPt);
            nuevoObj.setIdUbiDetaLocaPt(null);
            nuevoObj.setCodLocalidad(localidad.getCodLocalidad());
            nuevoObj.setCodBarrio(localidad.getCodBarrio());
            nuevoObj.setCodUPR(localidad.getCodUPR());
            nuevoObj.setCodUPZ(localidad.getCodUPZ());
            nuevoObj.setCodVereda(localidad.getCodVereda());
            nuevoObj.setNomBarrio(localidad.getNomBarrio());
            nuevoObj.setNomLocalidad(localidad.getNomLocalidad());
            nuevoObj.setNomUPR(localidad.getNomUPR());
            nuevoObj.setNomUPZ(localidad.getNomUPZ());
            nuevoObj.setNomVereda(localidad.getNomVereda());
            sessionFacadePA.guardarUbiDetalleLocalidadPt(nuevoObj);
        }
    }

    /**
     * Método que copia las tablas geograficas para PL
     *
     * @param plActTemp     registro original a copiar
     * @param nuevoRegistro registro creado para recibir la copia
     * @throws SpddExceptions excepcion general
     */
    private void registrarLocalidadesDepartamentosPl(GeoUbicacionPlActTxDTO plActTemp, GeoUbicacionPlActTxDTO nuevoRegistro) throws SpddExceptions {
        List<UbiDetalleDepartamenPl> detalleDepartamento = sessionFacadePA.obtenerListaUbiDetalleDepartamentoByIdUbicPlTx(plActTemp.getIdUbicPlTx());
        for (UbiDetalleDepartamenPl departamento : detalleDepartamento) {
            GeoUbicacionPlActTx objPl = new GeoUbicacionPlActTx();
            objPl.setIdUbicPlTx(nuevoRegistro.getIdUbicPlTx());
            UbiDetalleDepartamenPl nuevoObj = new UbiDetalleDepartamenPl();
            nuevoObj.setCodDepartamento(departamento.getCodDepartamento());
            nuevoObj.setCodMunicipio(departamento.getCodMunicipio());
            nuevoObj.setNomDepartamento(departamento.getNomDepartamento());
            nuevoObj.setNomMunicipio(departamento.getNomMunicipio());
            nuevoObj.setIdUbicPlTx(objPl);
            nuevoObj.setIdUbiDetaDeparPl(null);
            sessionFacadePA.guardarUbiDetalleDepartamentosPl(nuevoObj);
        }
        List<UbiDetalleLocalidadPl> detalleLocalidad = sessionFacadePA.obtenerListaUbiDetalleLocalidadByIdUbicPlTx(plActTemp.getIdUbicPlTx());
        for (UbiDetalleLocalidadPl localidad : detalleLocalidad) {
            GeoUbicacionPlActTx objPl = new GeoUbicacionPlActTx();
            objPl.setIdUbicPlTx(nuevoRegistro.getIdUbicPlTx());
            UbiDetalleLocalidadPl nuevoObj = new UbiDetalleLocalidadPl();
            nuevoObj.setIdUbicPlTx(objPl);
            nuevoObj.setIdUbiDetaLocaPl(null);
            nuevoObj.setCodLocalidad(localidad.getCodLocalidad());
            nuevoObj.setCodBarrio(localidad.getCodBarrio());
            nuevoObj.setCodUPR(localidad.getCodUPR());
            nuevoObj.setCodUPZ(localidad.getCodUPZ());
            nuevoObj.setCodVereda(localidad.getCodVereda());
            nuevoObj.setNomBarrio(localidad.getNomBarrio());
            nuevoObj.setNomLocalidad(localidad.getNomLocalidad());
            nuevoObj.setNomUPR(localidad.getNomUPR());
            nuevoObj.setNomUPZ(localidad.getNomUPZ());
            nuevoObj.setNomVereda(localidad.getNomVereda());
            sessionFacadePA.guardarUbiDetalleLocalidadPl(nuevoObj);
        }
    }

    /**
     * Método que asigna el nuevo meta plan de acuerdo a la actividad recibida
     *
     * @param paActUbicacionDTO ubicación a la cual se setea meta plan
     * @param actividadPA       actividad para obtener su meta plan
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void asignarMetaPlanNuevo(PaActUbicacionDTO paActUbicacionDTO, PaActividadAsociadaDTO actividadPA) throws SpddExceptions {
        BpProyInvActividadDTO actividad = sessionFacadeBP.consultarBpProyInvActividadPorId(actividadPA.getIdActividad());
        BpProyInvProductoDTO producto = sessionFacadeBP.consultarBpProyInvProductoPorId(actividad.getIdProducto());
        BpProyInvMetaPlanDTO metaPlanDTO = sessionFacadeBP.consultarBpProyInvMetaPlanPorId(producto.getIdProyMetaPlan());
        paActUbicacionDTO.setIdMetaPlan(metaPlanDTO.getIdMetaProducto());
    }

    @Override
    public PaActUbiEtarioDTO registrarGrupoEtarioAnualizacion(PaActUbiEtarioDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaActUbiEtarioDTO respuesta = peticion;
        int bandera = 0;

        PaActUbiEtarioAnualDTO auxAnualizarDTO = new PaActUbiEtarioAnualDTO();

        List<BigDecimal> magnitudes = new ArrayList<>();

        List<String> vigencias = new ArrayList<>();
        if (peticion.getVigencia1() != null && peticion.getMagnitud1() != null
                && peticion.getArgumentoLsTipologia() != null && peticion.getMagnitud().compareTo(BigDecimal.ZERO) == 0) {

            bandera++;
            magnitudes.add(peticion.getMagnitud1());
            vigencias.add(peticion.getVigencia1());
            if (peticion.getMagnitud2() != null && peticion.getVigencia2() != null) {
                bandera++;
                magnitudes.add(peticion.getMagnitud2());
                vigencias.add(peticion.getVigencia2());
                if (peticion.getMagnitud3() != null && peticion.getVigencia3() != null) {
                    bandera++;
                    magnitudes.add(peticion.getMagnitud3());
                    vigencias.add(peticion.getVigencia3());
                    if (peticion.getMagnitud4() != null && peticion.getVigencia4() != null) {
                        bandera++;
                        magnitudes.add(peticion.getMagnitud4());
                        vigencias.add(peticion.getVigencia4());
                        if (peticion.getMagnitud5() != null && peticion.getVigencia5() != null) {
                            bandera++;
                            magnitudes.add(peticion.getMagnitud5());
                            vigencias.add(peticion.getVigencia5());
                        }
                    }
                }
            }

            if (Boolean.TRUE.equals(appCoreUtil.anualizacionCumpleRestricciones(magnitudes, vigencias,
                    Long.valueOf(respuesta.getArgumentoLsTipologia().toLowerCase()), respuesta.getMagnitud()))) {
                auxAnualizarDTO.setIdUbiEtario(peticion.getIdUbiEtario());
                auxAnualizarDTO.setIdLsTipologia(peticion.getIdLsTipologia());
                auxAnualizarDTO.setMagnitud(peticion.getMagnitud1());
                auxAnualizarDTO.setVigencia(Long.parseLong(peticion.getVigencia1()));
                PaActUbiEtarioAnualDTO creado = sessionFacadePA.registrarGrupoEtarioAnualizacion(auxAnualizarDTO);
                if (bandera > 1) {
                    auxAnualizarDTO.setIdUbiEtario(peticion.getIdUbiEtario());
                    auxAnualizarDTO.setIdLsTipologia(peticion.getIdLsTipologia());
                    auxAnualizarDTO.setMagnitud(peticion.getMagnitud2());
                    auxAnualizarDTO.setVigencia(Long.parseLong(peticion.getVigencia2()));
                    sessionFacadePA.registrarGrupoEtarioAnualizacion(auxAnualizarDTO);
                    if (bandera > 2) {
                        auxAnualizarDTO.setIdUbiEtario(peticion.getIdUbiEtario());
                        auxAnualizarDTO.setIdLsTipologia(peticion.getIdLsTipologia());
                        auxAnualizarDTO.setMagnitud(peticion.getMagnitud3());
                        auxAnualizarDTO.setVigencia(Long.parseLong(peticion.getVigencia3()));
                        sessionFacadePA.registrarGrupoEtarioAnualizacion(auxAnualizarDTO);
                        if (bandera > 3) {
                            auxAnualizarDTO.setIdUbiEtario(peticion.getIdUbiEtario());
                            auxAnualizarDTO.setIdLsTipologia(peticion.getIdLsTipologia());
                            auxAnualizarDTO.setMagnitud(peticion.getMagnitud4());
                            auxAnualizarDTO.setVigencia(Long.parseLong(peticion.getVigencia4()));
                            sessionFacadePA.registrarGrupoEtarioAnualizacion(auxAnualizarDTO);
                            if (bandera > 4) {
                                auxAnualizarDTO.setIdUbiEtario(peticion.getIdUbiEtario());
                                auxAnualizarDTO.setIdLsTipologia(peticion.getIdLsTipologia());
                                auxAnualizarDTO.setMagnitud(peticion.getMagnitud5());
                                auxAnualizarDTO.setVigencia(Long.parseLong(peticion.getVigencia5()));
                                sessionFacadePA.registrarGrupoEtarioAnualizacion(auxAnualizarDTO);
                            }
                        }
                    }
                }
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_PA_ANUALIZAR_GRUPO_ETARIO_REGISTRO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                //2 Mayo
                auditoria.crearAuditoria(creado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                        NHSPDDConstantes.EVENTO_PA_CREAR_GRUPO_ETARIO_ANUAL);

            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_PA_ANUALIZAR_GRUPO_ETARIO_INCONSISTENCIAS, PaqueteMensajeEnum.MENSAJES,
                        peticion.getLenguaje()));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_PA_ANUALIZAR_GRUPO_ETARIO_MAGNITUD_INCORRECTA, PaqueteMensajeEnum.MENSAJES,
                    peticion.getLenguaje()));
        }
        return respuesta;
    }

    /**
     * Metodo que permite registrar Pa Act Ubi Etario Grupo Y Anualizaciones Magnitud
     *
     * @param peticion DTO con datos a registrar
     * @return un objeto de tipo PaActUbiEtarioGrupoDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    public PaActUbiEtarioGrupoDTO registrarPaActUbiEtarioGrupoYAnualizacionesMagnitud(PaActUbiEtarioGrupoDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        PaActUbiEtarioGrupoDTO respuesta;
        if (fechaValida) {
            PaActUbiEtarioGrupoDTO validadorAux = sessionFacadePA.obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProy(
                    peticion.getIdUbiEtario(), peticion.getIdEtnico());


            if (validadorAux != null && validadorAux.getIdEtGrupo() != null) {
                respuesta = new PaActUbiEtarioGrupoDTO();
                respuesta.setCodigoRespuesta(209);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                return respuesta;
            }

            PaActUbiEtGrAnualDTO aux = null;
            boolean validador = true;

            PaActUbiEtarioGrupoDTO registroPadre = sessionFacadePA.guardarPaActUbiEtarioGrupo(peticion);

            if (registroPadre.getIdEtGrupo() != null) {
                peticion.setIdEtGrupo(registroPadre.getIdEtGrupo());

                if (peticion.getVigencia1() != null && peticion.getMagnitud1() != null) {
                    aux = sessionFacadePA.guardarPaActUbiEtGrAnual(new PaActUbiEtGrAnualDTO(peticion.getVigencia1(),
                            peticion.getMagnitud1(), peticion.getIdEtGrupo()));
                    validador = validador && aux.getIdUbiGrAnual() != null;
                }

                if (peticion.getVigencia2() != null && peticion.getMagnitud2() != null) {
                    aux = sessionFacadePA.guardarPaActUbiEtGrAnual(new PaActUbiEtGrAnualDTO(peticion.getVigencia2(),
                            peticion.getMagnitud2(), peticion.getIdEtGrupo()));
                    validador = validador && aux.getIdUbiGrAnual() != null;
                }

                if (peticion.getVigencia3() != null && peticion.getMagnitud3() != null) {
                    aux = sessionFacadePA.guardarPaActUbiEtGrAnual(new PaActUbiEtGrAnualDTO(peticion.getVigencia3(),
                            peticion.getMagnitud3(), peticion.getIdEtGrupo()));
                    validador = validador && aux.getIdUbiGrAnual() != null;
                }

                if (peticion.getVigencia4() != null && peticion.getMagnitud4() != null) {
                    aux = sessionFacadePA.guardarPaActUbiEtGrAnual(new PaActUbiEtGrAnualDTO(peticion.getVigencia4(),
                            peticion.getMagnitud4(), peticion.getIdEtGrupo()));
                    validador = validador && aux.getIdUbiGrAnual() != null;
                }

                if (peticion.getVigencia5() != null && peticion.getMagnitud5() != null) {
                    aux = sessionFacadePA.guardarPaActUbiEtGrAnual(new PaActUbiEtGrAnualDTO(peticion.getVigencia5(),
                            peticion.getMagnitud5(), peticion.getIdEtGrupo()));
                    validador = validador && aux.getIdUbiGrAnual() != null;
                }

                if (validador) {
                    registroPadre.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    registroPadre.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_REGISTRAR_ANUALIZACION_PA_ACT_UBI_ETARIO_GRUPO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    //2 Mayo
                    auditoria.crearAuditoria(aux.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                            NHSPDDConstantes.EVENTO_PA_CREAR_ACT_UBI_ETAGR_Y_ANUMA);

                } else {
                    registroPadre = new PaActUbiEtarioGrupoDTO();
                    registroPadre.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    registroPadre.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_REGISTRAR_ANUALIZACION_PA_ACT_UBI_ETARIO_GRUPO_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }

            } else {

                registroPadre = new PaActUbiEtarioGrupoDTO();
                registroPadre.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                registroPadre.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_REGISTRAR_GRUPO_PA_ACT_UBI_ETARIO_GRUPO_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }

            // Se invoca proceso que carga información que debe ser visualizado en el VC.
            // 20220205 - Richard Costa - Req. Actualización del VC.
            sessionFacadePA.adicionarAvanceRecursoProyVC(peticion.getIdPaUbicacion());

            return registroPadre;
        } else {
            respuesta = new PaActUbiEtarioGrupoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            return respuesta;
        }


    }

    @Override
    public PaProyInvAsociadoDTO registrarModificarPaProyInvAsociado(PaProyInvAsociadoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaProyInvAsociadoDTO respuesta = new PaProyInvAsociadoDTO();
        boolean guardarValido = validarFechaPlanAccion(peticion);

        if (guardarValido) {
            respuesta = sessionFacadePA.consultarProyectoInversionAsociado(peticion.getCodigoProyInv(),
                    peticion.getCodigoEntidad(), peticion.getIdPlanDesarrollo());
            if (respuesta.getIdPaProyInv() != null) {
                if (Objects.equals(respuesta.getPonderacion(), peticion.getPonderacion())) {
                    respuesta = sessionFacadePA.guardarPaProyInvAsociado(respuesta);
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_REGISTRAR_PAPROYINVASOCIADO_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                } else {

                    Double pondeAnte = respuesta.getPonderacion();

                    respuesta.setPonderacion(peticion.getPonderacion());

                    respuesta = sessionFacadePA.guardarPaProyInvAsociado(respuesta);
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_REGISTRAR_PAPROYINVASOCIADO_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);

                }
            } else {

                if (peticion.getPonderacion() != null && peticion.getPonderacion() != 0.0) {

                    peticion.setSumPond(0.0);
                    respuesta = sessionFacadePA.guardarPaProyInvAsociado(peticion);
                    PaProyInvAsociadoDTO original = SerializationUtils.clone(respuesta);
                    respuesta.setPonderacionEntidadAL((peticion.getPonderacion() + peticion.getPonderacionEntidadAL()));
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_REGISTRAR_PAPROYINVASOCIADO_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);

                    //2 Mayo
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                            NHSPDDConstantes.EVENTO_PA_MODI_PINV_ASOCIADO);

                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_VALIDACION_PAPROYINVASOCIADO_PONDERACION, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                }
            }
            GenericoDTO proyectoAsociado = sessionFacadePA.obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(peticion.getIdPlanDesarrollo(), peticion.getCodigoEntidad());
            List<PaProyInvAsociadoDTO> asociados = objectMapper.convertValue(proyectoAsociado.getLstObjectsDTO(), typeReferenceListPaProyInvAsociadoDTO);
            double ponderacionTotalEntAl = 0d;
            for (PaProyInvAsociadoDTO asociado : asociados) {
                if (asociado.getPonderacion() != null) {
                    ponderacionTotalEntAl += asociado.getPonderacion();
                }
            }
            respuesta.setPonderacionEntidadAL(ponderacionTotalEntAl);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION,
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }


        return respuesta;
    }

    @Override
    public RespuestaDTO guardarTodosPaActUbiEquipamento(List<PaActUbiEquipamentoDTO> lista)
            throws SpddExceptions, JsonProcessingException {
        sessionFacadePA.guardarTodosPaActUbiEquipamento(lista);
        RespuestaDTO respuesta = new RespuestaDTO();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_CREAR_TODOS_PA_ACT_UBI_POLITICA, PaqueteMensajeEnum.MENSAJES, null));

        GenericoDTO guardado = sessionFacadePA.obtenerTodosPaActUbiEquipamento();
        //2 Mayo
        auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                NHSPDDConstantes.EVENTO_PA_CREAR_TODOS_ACT_UBI_EQUIP);

        return respuesta;
    }

    @Override
    public RespuestaDTO guardarTodosPaActUbiPolitica(List<PaActUbiPoliticaDTO> lista)
            throws SpddExceptions, JsonProcessingException {
        sessionFacadePA.guardarTodosPaActUbiPolitica(lista);
        RespuestaDTO respuesta = new RespuestaDTO();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_CREAR_TODOS_PA_ACT_UBI_POLITICA, PaqueteMensajeEnum.MENSAJES, null));

        //2 Mayo
        auditoria.crearAuditoria(lista.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                NHSPDDConstantes.EVENTO_PA_CREAR_TODOS_ACT_UBI_POLI);

        return respuesta;
    }

    @Override
    public RespuestaDTO guardarTodosPaActUbiTransv(List<PaActUbiTransvDTO> lista)
            throws SpddExceptions, JsonProcessingException {

        sessionFacadePA.guardarTodosPaActUbiTransv(lista);

        RespuestaDTO respuesta = new RespuestaDTO();

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_TODOS_PA_ACT_UBI_TRANSV,
                PaqueteMensajeEnum.MENSAJES, null));

        //2 Mayo
        auditoria.crearAuditoria(lista.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                NHSPDDConstantes.EVENTO_PA_CREAR_TODOS_ACT_UBI_TRANSV);

        return respuesta;
    }

    @Override
    public PaActUbiTransvDTO registrarTemaTransversalUbicacion(PaActUbiTransvDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaActUbiTransvDTO respuesta = new PaActUbiTransvDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);

        if (fechaValida) {
            PaActUbiTransvDTO auxConsulta = new PaActUbiTransvDTO();
            auxConsulta.setIdSubtema(peticion.getIdSubtema());
            auxConsulta.setIdPaUbicacion(peticion.getIdPaUbicacion());
            GenericoDTO consultarUnicidad = sessionFacadePA.consultarPaUbiTransPorFiltro(auxConsulta);

            if (consultarUnicidad.getLstObjectsDTO().isEmpty()) {
                respuesta = sessionFacadePA.registrarPaActUbiTransv(peticion);
                PaActUbiTransvDTO original = SerializationUtils.clone(respuesta);
                // Se invoca proceso que carga información que debe ser visualizado en el VC.
                // 20220205 - Richard Costa - Req. Actualización del VC.
                sessionFacadePA.adicionarAvanceRecursoProyVC(peticion.getIdPaUbicacion());

                if (respuesta != null && respuesta.getIdUbiTransv() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_TEMA_TRANSVERSAL_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    //2 Mayo
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                            NHSPDDConstantes.EVENTO_PA_CREAR_TEMA_TRANS_UBICA);

                } else {
                    assert respuesta != null;
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION,
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }

        return respuesta;
    }

    @Override
    public PaActUbiPotObraInstrDTO registrarInstrumentoAsociadoAUnProyectoPOT(PaActUbiPotObraInstrDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean guardarFechaValido = validarFechaPlanAccion(proyecto);

        if (guardarFechaValido) {
            PaActUbiPotObraInstrDTO validacionUnicidad = sessionFacadePA
                    .obtenerPaActUbiPotObraInstrPorIdUbiObraYidProyInstrumento(peticion.getIdUbiObra(),
                            peticion.getIdProyectoInstrumento());
            PaActUbiPotObraInstrDTO respuesta = new PaActUbiPotObraInstrDTO();
            if (validacionUnicidad.getIdPotInstr() == null) {

                respuesta = sessionFacadePA.registrarPaActUbiPotObraInstr(peticion);

                PaActUbiPotObraInstrDTO original = SerializationUtils.clone(respuesta);

                if (respuesta != null && respuesta.getIdPotInstr() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_PROYECTO_POT_INSTRU,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    //2 Mayo
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                            NHSPDDConstantes.EVENTO_PA_CREAR_INSTR_ASO_PROY_POT);

                } else {
                    assert respuesta != null;
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
            return respuesta;
        } else {
            PaActUbiPotObraInstrDTO respuesta = new PaActUbiPotObraInstrDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION,
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);

            return respuesta;
        }

    }

    @Override
    public PaActUbiEquipamentoDTO guardarPaActUbiEquipamento(PaActUbiEquipamentoDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        PaActUbiEquipamentoDTO respuesta;
        if (fechaValida) {
            GenericoDTO listaPaActUbiEquipamentoGenerica = sessionFacadePA.obtenerTodosPaActUbiEquipamento();
            List<PaActUbiEquipamentoDTO> listaPaActUbiEquipamento = objectMapper.convertValue(
                    listaPaActUbiEquipamentoGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiEquipamentoDTO);

            List<PaActUbiSegMag> seguimientos = sessionFacadePA.consultarPaActUbiSegMagPorIdPaUbicacion(peticion.getIdPaUbicacion(), null);
            if (seguimientos != null && !seguimientos.isEmpty()
                    && !peticion.getVersionOrigen().equals(peticion.getVersionOrigenFront())) {
                respuesta = new PaActUbiEquipamentoDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PA_ACT_UBI_EQUIPAMENTO_INCORRECTAMENTE_CON_SEGUIMIENTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                return respuesta;
            } else {
                GenericoDTO seguimientosPob = sessionFacadePA.consultarPaActUbiSegPobPorIdPaUbicacion(peticion.getIdPaUbicacion());
                if (seguimientosPob.getLstObjectsDTO() != null && !seguimientosPob.getLstObjectsDTO().isEmpty()) {
                    respuesta = new PaActUbiEquipamentoDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PA_ACT_UBI_EQUIPAMENTO_INCORRECTAMENTE_CON_SEGUIMIENTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    return respuesta;
                }
            }


            for (PaActUbiEquipamentoDTO paActUbiEquipamentoDTO : listaPaActUbiEquipamento) {

                if (paActUbiEquipamentoDTO.getIdEquipamento().equals(peticion.getIdEquipamento())
                        && paActUbiEquipamentoDTO.getIdPaUbicacion().equals(peticion.getIdPaUbicacion()) && (peticion.getIdUbiEquip() == null
                        || !peticion.getIdUbiEquip().equals(paActUbiEquipamentoDTO.getIdUbiEquip()))) {
                    respuesta = new PaActUbiEquipamentoDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    return respuesta;
                }
            }

            respuesta = sessionFacadePA.guardarPaActUbiEquipamento(peticion);

            PaActUbiEquipamentoDTO original = SerializationUtils.clone(respuesta);
            if (respuesta != null) {

                // Se invoca proceso que carga información que debe ser visualizado en el VC.
                // 20220205 - Richard Costa - Req. Actualización del VC.
                sessionFacadePA.adicionarAvanceRecursoProyVC(peticion.getIdPaUbicacion());

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_ACT_UBI_EQUIPAMENTO_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                //2 Mayo
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                        NHSPDDConstantes.EVENTO_PA_CREAR_ACT_UBI_EQUIPAM);

            } else {
                respuesta = new PaActUbiEquipamentoDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            respuesta = new PaActUbiEquipamentoDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION,
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }


        return respuesta;
    }

    @Override
    public PaActUbiPotObraDTO agregarPaActUbiPotObra(PaActUbiPotObraDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaActUbiPotObraDTO respuesta = sessionFacadePA.registrarPaActUbiPotObra(peticion);
        PaActUbiPotObraDTO original = SerializationUtils.clone(respuesta);
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            if (respuesta.getIdUbiObra() != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_PROYECTO_POT_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                //2 Mayo
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                        NHSPDDConstantes.EVENTO_PA_CREAR_ACT_UBI_POT_OBRA);

            } else {
                respuesta = new PaActUbiPotObraDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }

            // Se invoca proceso que carga información que debe ser visualizado en el VC.
            // 20220205 - Richard Costa - Req. Actualización del VC.
            sessionFacadePA.adicionarAvanceRecursoProyVC(peticion.getIdPaUbicacion());
        } else {
            respuesta = new PaActUbiPotObraDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION,
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }


        return respuesta;
    }

    @Override
    public PaActUbiPoliticaDTO guardarTaActUbiPoliticaDTO(PaActUbiPoliticaDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaActUbiPoliticaDTO aux = sessionFacadePA.consultarPaActUbiPoliticaPorPoliticaYUbicacion(
                peticion.getIdProyPolitica(), peticion.getIdPaUbicacion());

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);

        PaActUbiPoliticaDTO respuesta = new PaActUbiPoliticaDTO();

        if (fechaValida) {
            if (aux.getIdUbiPol() == null) {
                respuesta = sessionFacadePA.guardarPaActUbiPoliticaDTO(peticion);
                PaActUbiPoliticaDTO original = SerializationUtils.clone(respuesta);

                // Se invoca proceso que carga información que debe ser visualizado en el VC.
                // 20220205 - Richard Costa - Req. Actualización del VC.
                sessionFacadePA.adicionarAvanceRecursoProyVC(peticion.getIdPaUbicacion());

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_ACT_UBI_POLITICA_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                //2 Mayo
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                        NHSPDDConstantes.EVENTO_PA_MODI_ACT_UBI_POLITICA);

            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION,
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }


        return respuesta;
    }

    @Override
    public GenericoDTO guardarPaIndicadorAnualiza(PaIndicadorAnualizaDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        proyecto.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        proyecto.setCodigoEntidad(peticion.getCodigoEntidad());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);

        if (fechaValida) {
            List<PaIndicadorAnualizaDTO> listaRespuesta = new ArrayList<>();

            PaIndicadorAnualizaDTO aux = new PaIndicadorAnualizaDTO();


            List<BigDecimal> magnitudes = new ArrayList<>();
            boolean magnitud1 = false;
            boolean magnitud2 = false;
            boolean magnitud3 = false;
            boolean magnitud4 = false;
            boolean magnitud5 = false;
            if (peticion.getMagnitud1() != null && peticion.getVigencia1() != null) {
                magnitudes.add(peticion.getMagnitud1());
                peticion.setIdAnualizaInd(peticion.getIdAnualizaInd1());
                peticion.setMagnitud(peticion.getMagnitud1());
                peticion.setVigencia(peticion.getVigencia1());
                aux = sessionFacadePA.guardarPaIndicadorAnualiza(peticion);
                magnitud1 = true;
            }
            if (peticion.getMagnitud2() != null && peticion.getVigencia2() != null) {
                magnitudes.add(peticion.getMagnitud2());
                peticion.setIdAnualizaInd(peticion.getIdAnualizaInd2());
                peticion.setMagnitud(peticion.getMagnitud2());
                peticion.setVigencia(peticion.getVigencia2());
                aux = sessionFacadePA.guardarPaIndicadorAnualiza(peticion);
                magnitud2 = true;
            }
            if (peticion.getMagnitud3() != null && peticion.getVigencia3() != null) {
                magnitudes.add(peticion.getMagnitud3());
                peticion.setIdAnualizaInd(peticion.getIdAnualizaInd3());
                peticion.setMagnitud(peticion.getMagnitud3());
                peticion.setVigencia(peticion.getVigencia3());
                aux = sessionFacadePA.guardarPaIndicadorAnualiza(peticion);
                magnitud3 = true;
            }
            if (peticion.getMagnitud4() != null && peticion.getVigencia4() != null) {
                magnitudes.add(peticion.getMagnitud4());
                peticion.setIdAnualizaInd(peticion.getIdAnualizaInd4());
                peticion.setMagnitud(peticion.getMagnitud4());
                peticion.setVigencia(peticion.getVigencia4());
                aux = sessionFacadePA.guardarPaIndicadorAnualiza(peticion);
                magnitud4 = true;
            }
            if (peticion.getMagnitud5() != null && peticion.getVigencia5() != null) {
                magnitudes.add(peticion.getMagnitud5());
                peticion.setIdAnualizaInd(peticion.getIdAnualizaInd5());
                peticion.setMagnitud(peticion.getMagnitud5());
                peticion.setVigencia(peticion.getVigencia5());
                aux = sessionFacadePA.guardarPaIndicadorAnualiza(peticion);
                magnitud5 = true;
            }
            boolean esConsecutivo = ((magnitud1 && magnitud2) || (magnitud2 && magnitud3)
                    || (magnitud3 && magnitud4) || (magnitud4 && magnitud5));

            GenericoDTO respuesta = new GenericoDTO();
            boolean auxValidador = true;
            PaIndicadorDTO paIndicador = sessionFacadePA.obtenerPaIndicadorPorId(peticion.getIdPaIndicador());
            ArgumentoListaSimpleDTO argumento = sessionFacadeAFS
                    .consultarArgumentoListaSimplePorId(paIndicador.getIdLsTipoAnualiza());
            ArgumentoListaSimpleDTO decreciente = sessionFacadeAFS
                    .obtenerArgumentoListaSimplePorConstanteReglaNegocio("MP_ENT_ANUAL_DECRE");
            ArgumentoListaSimpleDTO creciente = sessionFacadeAFS
                    .obtenerArgumentoListaSimplePorConstanteReglaNegocio("MP_ENT_ANUAL_CRECI");
            if (paIndicador.getIdLsTipoAnualiza() != null) {
                ArgumentoListaSimpleDTO constante = sessionFacadeAFS
                        .obtenerArgumentoListaSimplePorConstanteReglaNegocio("MP_ENT_ANUAL_CONST");
                ArgumentoListaSimpleDTO suma = sessionFacadeAFS
                        .obtenerArgumentoListaSimplePorConstanteReglaNegocio("MP_ENT_ANUAL_SUMA");

                BigDecimal auxSuma = new BigDecimal("0");

                if (argumento.getIdArgumento().equals(decreciente.getIdArgumento())) {
                    // el tipo de anualización es decreciente
                    if (magnitudes.size() < 2) {
                        auxValidador = false;
                    } else {
                        for (int i = 1; i < magnitudes.size(); i++) {
                            if (magnitudes.get(i).compareTo(new BigDecimal("0")) == 0
                                    && magnitudes.get(i - 1).compareTo(new BigDecimal("0")) == 0) {
                                auxValidador = false;
                            } else if (magnitudes.get(i).compareTo(new BigDecimal("0")) == 0) {
                                auxSuma = magnitudes.get(i - 1);
                            } else if (magnitudes.get(i).compareTo(magnitudes.get(i - 1)) <= 0) {
                                auxSuma = magnitudes.get(i);
                            } else if (magnitudes.get(i - 1).compareTo(new BigDecimal("0")) == 0 && magnitudes.get(i).compareTo(auxSuma) > 0) {
                                auxValidador = false;
                            }
                        }
                        if (magnitudes.get(magnitudes.size() - 1).compareTo(paIndicador.getMagnitud()) != 0) {
                            auxValidador = false;
                        }
                    }
                } else if (argumento.getIdArgumento().equals(creciente.getIdArgumento())) {
                    // el tipo de anualización es creciente
                    if (magnitudes.size() < 2) {
                        auxValidador = false;
                    } else {
                        for (int i = 1; i < magnitudes.size(); i++) {
                            if (magnitudes.get(i).compareTo(new BigDecimal("0")) == 0
                                    || magnitudes.get(i - 1).compareTo(new BigDecimal("0")) == 0) {
                                auxValidador = false;
                            } else if (magnitudes.get(i).compareTo(magnitudes.get(i - 1)) < 0)
                                auxValidador = false;
                        }
                        if (magnitudes.get(magnitudes.size() - 1).compareTo(magnitudes.get(0)) < 0)
                            auxValidador = false;
                        if (magnitudes.get(magnitudes.size() - 1).compareTo(paIndicador.getMagnitud()) != 0)
                            auxValidador = false;
                    }
                } else if (argumento.getIdArgumento().equals(constante.getIdArgumento())) {
                    // el tipo de anualización es constante"
                    auxSuma = magnitudes.get(0);
                    for (int i = 1; i < magnitudes.size(); i++) {
                        if (i == 1) {
                            if (magnitudes.get(i).compareTo(magnitudes.get(i - 1)) >= 0)
                                auxSuma = magnitudes.get(i);
                            else
                                auxValidador = false;
                        } else {
                            if (magnitudes.get(i).compareTo(magnitudes.get(i - 1)) == 0)
                                auxSuma = magnitudes.get(i);
                            else
                                auxValidador = false;
                        }
                    }
                    if (!auxSuma.equals(paIndicador.getMagnitud()))
                        auxValidador = false;
                } else if (argumento.getIdArgumento().equals(suma.getIdArgumento())) {
                    // el tipo de anualización es suma
                    for (BigDecimal bigDecimal : magnitudes)
                        auxSuma = auxSuma.add(bigDecimal);
                    if (!auxSuma.equals(paIndicador.getMagnitud()))
                        auxValidador = false;
                }
            }
            if (aux.getIdAnualizaInd() != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                if (!esConsecutivo &&
                        (argumento.getIdArgumento().equals(decreciente.getIdArgumento())
                                || argumento.getIdArgumento().equals(creciente.getIdArgumento())))
                    respuesta.setCodigoRespuesta(201);
                else if (auxValidador) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                } else
                    respuesta.setCodigoRespuesta(201);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_INDICADOR_ANUALIZA_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                //2 Mayo
                auditoria.crearAuditoria(aux.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                        NHSPDDConstantes.EVENTO_PA_CREAR_INDICADOR_ANUALIZA);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
            respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
            return respuesta;
        } else {
            GenericoDTO respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }


    }

    @Override
    public PaIndicadorDTO guardarPaIndicador(PaIndicadorDTO peticion) throws SpddExceptions, JsonProcessingException {
        PaIndicadorDTO respuesta = sessionFacadePA.guardarPaIndicador(peticion);
        PaIndicadorDTO original = SerializationUtils.clone(respuesta);
        if (respuesta.getIdPaIndicador() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta
                    .setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_INDICADOR_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            //2 Mayo
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                    NHSPDDConstantes.EVENTO_PA_CREAR_INDICADOR);
        } else {
            respuesta = new PaIndicadorDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public PaActUbiEtarioAnualDTO registrarPaActUbiEtarioAnual(PaActUbiEtarioAnualDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        PaActUbiEtarioAnualDTO respuesta = new PaActUbiEtarioAnualDTO();
        if (fechaValida) {
            GenericoDTO listaGenerica = sessionFacadePA.obtenerPaActUbiEtarioAnualPorIdUbiEtario(peticion.getIdUbiEtario());
            List<PaActUbiEtarioAnualDTO> lista = objectMapper.convertValue(listaGenerica.getLstObjectsDTO(),
                    typeReferenceListPaActUbiEtarioAnualDTO);

            PaActUbiEtarioAnualDTO aux = new PaActUbiEtarioAnualDTO();
            for (int i = 0; i < lista.size(); i++) {
                if (peticion.getIdUbiEtario().equals(lista.get(i).getIdUbiEtario())
                        && peticion.getIdLsTipologia().equals(lista.get(i).getIdLsTipologia())) {
                    respuesta = new PaActUbiEtarioAnualDTO();
                    respuesta.setCodigoRespuesta(209);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    return respuesta;
                }
            }
            ArrayList<BigDecimal> magnitudes = new ArrayList<>();
            if (peticion.getVigencia1() != null && peticion.getMagnitud1() != null) {
                peticion.setIdEtAnual(peticion.getIdEtAnual1());
                peticion.setVigencia(peticion.getVigencia1());
                peticion.setMagnitud(peticion.getMagnitud1());
                aux = sessionFacadePA.registrarGrupoEtarioAnualizacion(peticion);
                respuesta.setIdEtAnual1(aux.getIdEtAnual());
                respuesta.setVigencia1(aux.getVigencia());
                respuesta.setMagnitud1(aux.getMagnitud());
                magnitudes.add(aux.getMagnitud());
            }

            if (peticion.getVigencia2() != null && peticion.getMagnitud2() != null) {
                peticion.setIdEtAnual(peticion.getIdEtAnual2());
                peticion.setVigencia(peticion.getVigencia2());
                peticion.setMagnitud(peticion.getMagnitud2());
                aux = sessionFacadePA.registrarGrupoEtarioAnualizacion(peticion);
                respuesta.setIdEtAnual2(aux.getIdEtAnual());
                respuesta.setVigencia2(aux.getVigencia());
                respuesta.setMagnitud2(aux.getMagnitud());
                magnitudes.add(aux.getMagnitud());
            }

            if (peticion.getVigencia3() != null && peticion.getMagnitud3() != null) {
                peticion.setIdEtAnual(peticion.getIdEtAnual3());
                peticion.setVigencia(peticion.getVigencia3());
                peticion.setMagnitud(peticion.getMagnitud3());
                aux = sessionFacadePA.registrarGrupoEtarioAnualizacion(peticion);
                respuesta.setIdEtAnual3(aux.getIdEtAnual());
                respuesta.setVigencia3(aux.getVigencia());
                respuesta.setMagnitud3(aux.getMagnitud());
                magnitudes.add(aux.getMagnitud());
            }

            if (peticion.getVigencia4() != null && peticion.getMagnitud4() != null) {
                peticion.setIdEtAnual(peticion.getIdEtAnual4());
                peticion.setVigencia(peticion.getVigencia4());
                peticion.setMagnitud(peticion.getMagnitud4());
                aux = sessionFacadePA.registrarGrupoEtarioAnualizacion(peticion);
                respuesta.setIdEtAnual4(aux.getIdEtAnual());
                respuesta.setVigencia4(aux.getVigencia());
                respuesta.setMagnitud4(aux.getMagnitud());
                magnitudes.add(aux.getMagnitud());
            }

            if (peticion.getVigencia5() != null && peticion.getMagnitud5() != null) {
                peticion.setIdEtAnual(peticion.getIdEtAnual5());
                peticion.setVigencia(peticion.getVigencia5());
                peticion.setMagnitud(peticion.getMagnitud5());
                aux = sessionFacadePA.registrarGrupoEtarioAnualizacion(peticion);
                respuesta.setIdEtAnual5(aux.getIdEtAnual());
                respuesta.setVigencia5(aux.getVigencia());
                respuesta.setMagnitud5(aux.getMagnitud());
                magnitudes.add(aux.getMagnitud());
            }

            if (respuesta != null && (respuesta.getIdEtAnual1() != null || respuesta.getIdEtAnual2() != null
                    || respuesta.getIdEtAnual3() != null || respuesta.getIdEtAnual4() != null
                    || respuesta.getIdEtAnual5() != null)) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_COMPROMISO_ESPECIFICO_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                //2 Mayo
                auditoria.crearAuditoria(aux.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                        NHSPDDConstantes.EVENTO_PA_CREAR_ACT_UBI_ETARIO_ANUAL);

            } else {
                respuesta = new PaActUbiEtarioAnualDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }


        return respuesta;
    }

    @Override
    public PaActUbiDesagregacionDTO modificarDesagregacionMagnitudYRecurso(PaActUbiDesagregacionDTO peticion) {

        return new PaActUbiDesagregacionDTO();
    }

    /**
     * Metodo que permite copiar Asociaciones Por Ubicacion
     *
     * @param peticion un objeto de tipo PaActUbicacionDTO con los datos necesarios
     *                 para la copia
     * @return objeto de tipo PaActUbicacionDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    public PaActUbicacionDTO copiarAsociacionesPorUbicacion(PaActUbicacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaActUbicacionDTO respuesta = new PaActUbicacionDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            if (peticion.getCopiarEquipamientos().equals(1L)) {
                GenericoDTO respuestaVista = sessionFacadePA.consultarVistaUbicacion(peticion.getIdPaUbicacion());
                TypeReference<List<VistaDatosUbicacion>> typeVistaUbicacion = new TypeReference<List<VistaDatosUbicacion>>() {
                };
                List<VistaDatosUbicacion> vistaDatosUbicacion = objectMapper.convertValue(respuestaVista.getLstObjectsDTO(),
                        typeVistaUbicacion);
                if (vistaDatosUbicacion == null || vistaDatosUbicacion.isEmpty()
                        || !vistaDatosUbicacion.get(0).getNivelGeografico().equals("Localidad")
                        || StringUtils.isEmpty(vistaDatosUbicacion.get(0).getDireccion())
                        || vistaDatosUbicacion.get(0).getDireccion().equals("N/A")) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_COPIAR_ASOCIACIONES_EQUIPAMIENTO_UBICACION_INCORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    return respuesta;
                }
            }
            GenericoDTO listaPP = sessionFacadePA.obtenerTodosPaActUbiPoliticaPorIdUbicacion(peticion.getIdPaUbicacion());
            PaActUbiTransvDTO aux2 = new PaActUbiTransvDTO();
            aux2.setIdPaUbicacion(peticion.getIdPaUbicacion());
            GenericoDTO listaTransversalesGenerico = sessionFacadePA.consultarPaUbiTransPorFiltro(aux2);
            GenericoDTO listaEquipamentosGenericoOrigen = sessionFacadePA
                    .obtenerTodosPaActUbiEquipamentoPorIdUbicacion(peticion.getIdPaUbicacion());
            if (peticion.getCopiarPoliticas().equals(1L)) {
                if (!listaPP.getLstObjectsDTO().isEmpty()) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_COPIAR_ASOCIACIONES_UBICACION_INCORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    return respuesta;
                } else {
                    GenericoDTO politicasGenerico = sessionFacadePA
                            .obtenerTodosPaActUbiPoliticaPorIdUbicacion(peticion.getIdPaUbicacionOrigen());
                    List<PaActUbiPoliticaDTO> listaPoliticas = objectMapper
                            .convertValue(politicasGenerico.getLstObjectsDTO(), typeReferenceListPaActUbiPoliticaDTO);
                    listaPoliticas.forEach(x -> {
                        PaActUbiPoliticaDTO aux = new PaActUbiPoliticaDTO();
                        aux.setIdPaUbicacion(peticion.getIdPaUbicacion());
                        aux.setIdProyPolitica(x.getIdProyPolitica());
                        try {
                            sessionFacadePA.guardarPaActUbiPoliticaDTO(aux);
                        } catch (SpddExceptions e) {
                            e.printStackTrace();
                        }
                    });

                }
            }
            if (peticion.getCopiarTransversales().equals(1L)) {
                if (!listaTransversalesGenerico.getLstObjectsDTO().isEmpty()) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_COPIAR_ASOCIACIONES_UBICACION_INCORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    return respuesta;
                } else {
                    PaActUbiTransvDTO aux = new PaActUbiTransvDTO();
                    aux.setIdPaUbicacion(peticion.getIdPaUbicacionOrigen());
                    GenericoDTO transversalesGenerico = sessionFacadePA.consultarPaUbiTransPorFiltro(aux);
                    List<PaActUbiTransvDTO> listaActUbiTransvDTOs = objectMapper
                            .convertValue(transversalesGenerico.getLstObjectsDTO(), typeReferenceListPaActUbiTransvDTO);
                    listaActUbiTransvDTOs.stream().forEach(x -> {
                        PaActUbiTransvDTO actUbiTransvDTO = new PaActUbiTransvDTO();
                        actUbiTransvDTO.setIdPaUbicacion(peticion.getIdPaUbicacion());
                        actUbiTransvDTO.setIdSubtema(x.getIdSubtema());
                        try {
                            sessionFacadePA.registrarPaActUbiTransv(actUbiTransvDTO);
                        } catch (SpddExceptions e) {
                            e.printStackTrace();
                        }
                    });

                }
            }
            if (peticion.getCopiarEquipamientos().equals(1L)) {
                if (!listaEquipamentosGenericoOrigen.getLstObjectsDTO().isEmpty()) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_COPIAR_ASOCIACIONES_UBICACION_INCORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    return respuesta;
                } else {
                    GenericoDTO listaEquipamentosGenerico = sessionFacadePA
                            .obtenerTodosPaActUbiEquipamentoPorIdUbicacion(peticion.getIdPaUbicacionOrigen());
                    List<PaActUbiEquipamentoDTO> listaEquipamentos = objectMapper.convertValue(
                            listaEquipamentosGenerico.getLstObjectsDTO(), typeReferenceListPaActUbiEquipamentoDTO);
                    listaEquipamentos.stream().forEach(x -> {
                        PaActUbiEquipamentoDTO aux = new PaActUbiEquipamentoDTO();
                        aux.setIdEquipamento(x.getIdEquipamento());
                        aux.setIdPaUbicacion(peticion.getIdPaUbicacion());
                        if (x.getDescripcion() != null) {
                            aux.setDescripcion(x.getDescripcion());
                        }
                        try {
                            sessionFacadePA.guardarPaActUbiEquipamento(aux);
                        } catch (SpddExceptions e) {
                            e.printStackTrace();
                        }
                    });
                }

            }
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_COPIAR_ASOCIACIONES_UBICACION_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            //2 Mayo
            auditoria.crearAuditoria(peticion.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                    NHSPDDConstantes.EVENTO_PA_CREAR_COPIAR_ASOCIA_X_UBICA);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION,
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }


        return respuesta;
    }

    @Override
    public PaActUbiEtarioGrupoDTO registrarPaActUbiEtarioGrupo(PaActUbiEtarioGrupoDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaActUbiEtarioGrupoDTO validador = sessionFacadePA.obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProy(
                peticion.getIdUbiEtario(), peticion.getIdEtnico());

        PaActUbiEtarioGrupoDTO respuesta;

        if (validador != null) {
            respuesta = new PaActUbiEtarioGrupoDTO();
            respuesta.setCodigoRespuesta(209);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }

        respuesta = sessionFacadePA.guardarPaActUbiEtarioGrupo(peticion);

        if (respuesta.getIdEtGrupo() == null) {
            respuesta = new PaActUbiEtarioGrupoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }

        PaActUbiEtGrAnualDTO aux;
        PaActUbiEtGrAnualDTO aux2 = new PaActUbiEtGrAnualDTO();

        if (peticion.getVigencia1() != null) {
            aux = new PaActUbiEtGrAnualDTO();
            aux.setVigencia(peticion.getVigencia1());
            aux.setMagnitud(peticion.getMagnitud1());
            aux.setIdEtGrupo(respuesta.getIdEtGrupo());
            aux2 = sessionFacadePA.guardarPaActUbiEtGrAnual(aux);
            respuesta.setIdUbiGrAnual1(aux2.getIdUbiGrAnual());
            respuesta.setVigencia1(aux2.getVigencia());
            respuesta.setMagnitud1(aux2.getMagnitud());
        }

        if (peticion.getVigencia2() != null) {
            aux = new PaActUbiEtGrAnualDTO();
            aux.setVigencia(peticion.getVigencia2());
            aux.setMagnitud(peticion.getMagnitud2());
            aux.setIdEtGrupo(respuesta.getIdEtGrupo());
            aux2 = sessionFacadePA.guardarPaActUbiEtGrAnual(aux);
            respuesta.setIdUbiGrAnual2(aux2.getIdUbiGrAnual());
            respuesta.setVigencia2(aux2.getVigencia());
            respuesta.setMagnitud2(aux2.getMagnitud());
        }

        if (peticion.getVigencia3() != null) {
            aux = new PaActUbiEtGrAnualDTO();
            aux.setVigencia(peticion.getVigencia3());
            aux.setMagnitud(peticion.getMagnitud3());
            aux.setIdEtGrupo(respuesta.getIdEtGrupo());
            aux2 = sessionFacadePA.guardarPaActUbiEtGrAnual(aux);
            respuesta.setIdUbiGrAnual3(aux2.getIdUbiGrAnual());
            respuesta.setVigencia3(aux2.getVigencia());
            respuesta.setMagnitud3(aux2.getMagnitud());
        }

        if (peticion.getVigencia4() != null) {
            aux = new PaActUbiEtGrAnualDTO();
            aux.setVigencia(peticion.getVigencia4());
            aux.setMagnitud(peticion.getMagnitud4());
            aux.setIdEtGrupo(respuesta.getIdEtGrupo());
            aux2 = sessionFacadePA.guardarPaActUbiEtGrAnual(aux);
            respuesta.setIdUbiGrAnual4(aux2.getIdUbiGrAnual());
            respuesta.setVigencia4(aux2.getVigencia());
            respuesta.setMagnitud4(aux2.getMagnitud());
        }

        if (peticion.getVigencia5() != null) {
            aux = new PaActUbiEtGrAnualDTO();
            aux.setVigencia(peticion.getVigencia5());
            aux.setMagnitud(peticion.getMagnitud5());
            aux.setIdEtGrupo(respuesta.getIdEtGrupo());
            aux2 = sessionFacadePA.guardarPaActUbiEtGrAnual(aux);
            respuesta.setIdUbiGrAnual5(aux2.getIdUbiGrAnual());
            respuesta.setVigencia5(aux2.getVigencia());
            respuesta.setMagnitud5(aux2.getMagnitud());
        }

        if (respuesta.getIdUbiGrAnual1() != null || respuesta.getIdUbiGrAnual2() != null || respuesta.getIdUbiGrAnual3() != null || respuesta.getIdUbiGrAnual4() != null || respuesta.getIdUbiGrAnual5() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_COMPROMISO_ESPECIFICO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            //2 Mayo
            auditoria.crearAuditoria(aux2.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                    NHSPDDConstantes.EVENTO_PA_CREAR_ACT_UBI_ETARIO_GRUPO);

        } else {
            respuesta = new PaActUbiEtarioGrupoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    // ------------------ Programacion - Cronograma ----------------------------//

    @Override
    public PaCronogramaTareaDTO registrarCronogramaTarea(PaCronogramaTareaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaCronogramaTareaDTO respuesta = new PaCronogramaTareaDTO();
        PaCronogramaTareaDTO original = new PaCronogramaTareaDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyectoInversion());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);

        if (fechaValida) {
            PaCronogramaDTO paCronogramaDto = sessionFacadePA
                    .ConsultarCronogramaPorProyectoInversion(peticion.getIdProyectoInversion(), peticion.getVigencia());

            if (paCronogramaDto != null) {
                peticion.setIdPaCronograma(paCronogramaDto.getIdPaCronograma());
                respuesta = sessionFacadePA.registrarCronogramaTarea(peticion);
                original = SerializationUtils.clone(respuesta);
            } else {
                PaCronogramaDTO paCronogramaRegistroDto = registroPaCronograma(peticion.getIdProyectoInversion(),
                        peticion.getVigencia(), peticion.getSumPonderacion());
                peticion.setIdPaCronograma(paCronogramaRegistroDto.getIdPaCronograma());
                respuesta = sessionFacadePA.registrarCronogramaTarea(peticion);
                original = SerializationUtils.clone(respuesta);

            }

            if (respuesta != null && respuesta.getIdPaCronograma() != null) {
                respuesta.setIdActividadesTarea(peticion.getIdActividadesTarea());
                registrarCronogramaTareaAct(respuesta);

                respuesta.setVigencia(peticion.getVigencia());
                respuesta.setIdProyectoInversion(peticion.getIdProyectoInversion());
                respuesta.setVersionFichaEBI(sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyectoInversion()).getVersion());

                if (respuesta.getIdLsTipoTarea() != null && !respuesta.getIdLsTipoTarea().isEmpty()) {
                    String tipoTarea = sessionFacadeAFS.consultarArgumentoListaSimplePorId(Long.parseLong(respuesta.getIdLsTipoTarea()))
                            .getResultado();
                    respuesta.setNombreTipoTarea(tipoTarea);
                }
                String estadoTarea = sessionFacadeAFS.consultarArgumentoListaSimplePorId(Long.parseLong(respuesta.getIdLsEstadoTarea()))
                        .getResultado();
                respuesta.setNombreEstadoTarea(estadoTarea);

                respuesta.setIdActividadesTarea(peticion.getIdActividadesTarea());

                List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto = sessionFacadePA
                        .consultarCronogramaTareaActividadPorTarea(respuesta.getIdTarea());
                respuesta.setIdActividad(obtenerIdActividad(listaPaCronogramaTareaActDto));

                String concatenador = "";
                StringBuilder builder = new StringBuilder("");
                PaCronogramaTareaDTO aux = respuesta;
                while (aux.getIdTareaPadre() != null) {
                    builder.append(String.format("%s%s", concatenador, aux.getCodigoTarea().toString()));
                    aux = sessionFacadePA.consultarCronogramaTareaPorId(aux.getIdTareaPadre());
                    concatenador = NHSPDDConstantes.CARACTER_PUNTO;
                }

                if (builder.toString().equals("")) {
                    respuesta.setStringCodigo(aux.getCodigoTarea().toString());
                } else {
                    String codigoNuevo = "";
                    builder.append(String.format("%s%s", concatenador, aux.getCodigoTarea().toString()));

                    String[] arreglo = builder.toString().split("\\.");
                    if (arreglo.length > 2) {
                        codigoNuevo = arreglo[2] + NHSPDDConstantes.CARACTER_PUNTO + arreglo[1]
                                + NHSPDDConstantes.CARACTER_PUNTO + arreglo[0];
                    } else {
                        codigoNuevo = arreglo[1] + NHSPDDConstantes.CARACTER_PUNTO + arreglo[0];
                    }
                    respuesta.setStringCodigo(codigoNuevo);
                }

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_GUARDAR_CRONOGRAMA_TAREA,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                //2 Mayo
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                        NHSPDDConstantes.EVENTO_PA_CREAR_CRONOGRAMA_TAREA);

            } else {
                assert respuesta != null;
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_GUARDAR_CRONOGRAMA_TAREA,
                                PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    /**
     * Metodo para registrar un cronograma de tarea act
     *
     * @param paCronogramaTareaDTO objeto de tipo PaCronogramaTareaDTO que
     *                             contiene el cronograma de tareas para realizar el registro
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void registrarCronogramaTareaAct(PaCronogramaTareaDTO paCronogramaTareaDTO) throws SpddExceptions {
        if (paCronogramaTareaDTO.getIdActividadesTarea() != null) {
            String[] idActividad = paCronogramaTareaDTO.getIdActividadesTarea().split(",");
            for (int i = 0; i < idActividad.length; i++) {
                PaCronogramaTareaActividadDTO paCronogramaTareaActividadDTO = new PaCronogramaTareaActividadDTO();
                paCronogramaTareaActividadDTO.setIdActividad(Long.valueOf(idActividad[i]));
                paCronogramaTareaActividadDTO.setIdTarea(paCronogramaTareaDTO.getIdTarea());
                sessionFacadePA.registrarCronogramaTareaAct(paCronogramaTareaActividadDTO);
            }
        }
    }

    /**
     * Metodo para registrar un cronograma de tarea
     *
     * @param idProyectoIversion Long que contiene el id del Proyecto Iversion para filtrar la consulta
     * @param vigencia           Long que contiene la vigencia para filtrar la consulta
     * @param sumPond            Long que contiene la suma del Ponderado para filtrar la consulta
     * @return objeto de tipo PaCronogramaDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    private PaCronogramaDTO registroPaCronograma(Long idProyectoIversion, Long vigencia, Long sumPond)
            throws SpddExceptions {
        PaCronogramaDTO peticion = new PaCronogramaDTO();
        peticion.setIdProyInversion(idProyectoIversion);
        peticion.setVigencia(vigencia);
        if (sumPond == null)
            peticion.setSumPond(0L);
        else
            peticion.setSumPond(sumPond);

        return sessionFacadePA.registrarCronograma(peticion);
    }

    @Override
    public PaCronogramaProgramaDTO registrarPaCronogramaPrograma(PaCronogramaProgramaDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaCronogramaProgramaDTO respuesta = new PaCronogramaProgramaDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            PaCronogramaTareaDTO paCronogramaTareaDTO = sessionFacadePA
                    .consultarCronogramaTareaPorId(peticion.getIdTarea());

            if (paCronogramaTareaDTO != null && paCronogramaTareaDTO.getIdTarea() != null) {
                BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                        .consultarProyInvPorId(paCronogramaTareaDTO.getIdProyectoInversion());
                Long yearInicio;
                Long yearFinal;
                if (bpProyectoInversionDTO.getIdPlanLocal() != null) {
                    PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(bpProyectoInversionDTO.getIdPlanLocal());
                    yearInicio = Long.parseLong(pdlDTO.getYearInicio());
                    yearFinal = Long.parseLong(pdlDTO.getYearFinal());
                } else {
                    PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
                    yearInicio = new Long(pddDTO.getYearInicio());
                    yearFinal = new Long(pddDTO.getYearFinal());
                }

                for (Long i = yearInicio, iteracion = 1L; i <= yearFinal; i++, iteracion++) {

                    String[] valoresPorMes = new String[1];

                    if (iteracion.equals(1L)) {
                        valoresPorMes = peticion.getValoresVigencia1().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                    }

                    if (iteracion.equals(2L)) {
                        valoresPorMes = peticion.getValoresVigencia2().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                    }

                    if (iteracion.equals(3L)) {
                        valoresPorMes = peticion.getValoresVigencia3().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                    }

                    if (iteracion.equals(4L)) {
                        valoresPorMes = peticion.getValoresVigencia4().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                    }

                    if (iteracion.equals(5L)) {
                        valoresPorMes = peticion.getValoresVigencia5().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                    }

                    for (int j = 0; j < 12; j++) {
                        Long mesTemp = (long) (j + 1);
                        Float valorPorMesTemp = null;
                        if (j < valoresPorMes.length && !"".equals(valoresPorMes[j])) {
                            valorPorMesTemp = new Float(valoresPorMes[j]);
                        }

                        PaCronogramaProgramaDTO peticionAux = new PaCronogramaProgramaDTO(null, mesTemp, i, valorPorMesTemp,
                                peticion.getIdTarea());

                        try {
                            respuesta = sessionFacadePA.guardarPaCronogramaPrograma(peticionAux);
                        } catch (Exception e) {
                            throw new SpddExceptions(e);
                        }
                    }

                }

                //2 Mayo
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                        NHSPDDConstantes.EVENTO_PA_CREAR_CRONOGRAMA_PROGRAMA);

                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_REGISTRAR_CRONOGRAMA_PROGRAMA_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);

            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION,
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }


        return respuesta;

    }

    // ------------------ Programacion - Cronograma ----------------------------//

    @Override
    public PaActUbiDesagregaAnuaDTO registrarPaActUbiDesagregacion(PaActUbiDesagregaAnuaDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            PaActUbiDesagregaAnuaDTO paActUbiDesagregaAnua;
            PaActUbiDesagregaAnuaDTO respuesta = new PaActUbiDesagregaAnuaDTO();
            if (peticion.getMagnitud1() != null || peticion.getRecursos1() != null || peticion.getMagnitud2() != null || peticion.getRecursos2() != null) {
                paActUbiDesagregaAnua = sessionFacadePA.registrarPaActUbiDesagregaAnua(peticion);
                respuesta = peticion;
                PaActUbiDesagregacionDTO auditoriaAux;
                if (paActUbiDesagregaAnua.getIdDesagrega() != null) {
                    PaActUbiDesagregacionDTO aux;
                    respuesta.setIdDesagrega(paActUbiDesagregaAnua.getIdDesagrega());
                    if (peticion.getVigencia1() != null) {
                        aux = new PaActUbiDesagregacionDTO();
                        aux.setVigencia(peticion.getVigencia1());
                        aux.setMagnitud(peticion.getMagnitud1());
                        aux.setRecursos(peticion.getRecursos1());
                        aux.setIdDesagrega(paActUbiDesagregaAnua.getIdDesagrega());
                        auditoriaAux = sessionFacadePA.registrarPaActUbiDesagregacion(aux);
                        //2 Mayo
                        auditoria.crearAuditoria(auditoriaAux.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                                NHSPDDConstantes.EVENTO_PA_CREAR_DESAGREGACION);
                    }
                    if (peticion.getVigencia2() != null) {
                        aux = new PaActUbiDesagregacionDTO();
                        aux.setVigencia(peticion.getVigencia2());
                        aux.setMagnitud(peticion.getMagnitud2());
                        aux.setRecursos(peticion.getRecursos2());
                        aux.setIdDesagrega(paActUbiDesagregaAnua.getIdDesagrega());
                        auditoriaAux = sessionFacadePA.registrarPaActUbiDesagregacion(aux);
                        //2 Mayo
                        auditoria.crearAuditoria(auditoriaAux.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                                NHSPDDConstantes.EVENTO_PA_CREAR_DESAGREGACION);
                    }
                }
            }

            BpProyectoInversionDTO proyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInv());

            EntidadDTO entidadDTO = sessionFacadeAFS.consultarEntidad(proyectoInversionDTO.getCodigoEntidad());

            ReglaNegocioLsDTO reglaNegocioAlcaldia = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
            if (reglaNegocioAlcaldia.getValor().equals(entidadDTO.getIdLsClasificacion())) {
                ParametroGeneralDTO reglaAnioVigente = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
                PaActUbiDesagregaAnuaDTO desagregaAnuaDTO = sessionFacadePA.consultarPaActUbiDesagregaAnuaPorId(peticion.getIdDesagrega());
                PaActUbicacionDTO ubicacionDTO = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(desagregaAnuaDTO.getIdPaUbicacion());
                PaActividadAsociadaDTO actividadAsociadaDTO = sessionFacadePA.consultarPaActividadAsociadaPorIdPaActividad(ubicacionDTO.getIdPaActividad());
                BpProyInvMpIndDTO bpProyInvMpIndDTO = sessionFacadeBP.consultarBpProyInvMpIndPorId(actividadAsociadaDTO.getIdProyInvInd());
                PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanLocal());
                PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTO = sessionFacadeIP.consultarMpIndicadorEntidadPorMetaProdIndYEntidad(
                        bpProyInvMpIndDTO.getIdMetaProdInd(), proyectoInversionDTO.getCodigoEntidad());
                //******************************************************
                //Realiza la copia del indicador en IP a PA para asociar las anualizaciones de ubicaciones
                PaIndicadorDTO peticionindicadores = new PaIndicadorDTO();
                peticionindicadores.setIdPlanDesarrollo(pdlDTO.getIdPlanLocal());
                peticionindicadores.setVigencia(Long.valueOf(reglaAnioVigente.getArgumento()));
                peticionindicadores.setCodigoEntidad(proyectoInversionDTO.getCodigoEntidad());
                peticionindicadores.setCodigoUsuario(request.getHeader(NHSPDDConstantes.USUARIO_SESSION));
                copiarPddMpIndicadorEntidadToPaIndicadorReprogramacion(peticionindicadores);
                //******************************************************
                for (long anio = Long.parseLong(pdlDTO.getYearInicio()); anio <= Long.parseLong(pdlDTO.getYearFinal()); anio++) {

                    BigDecimal sumatoriaMaginitud = sessionFacadePA
                            .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionPorVigenciaOrigenYVigenciaYIdMetaProdInd(
                                    Long.parseLong(reglaAnioVigente.getArgumento()), anio, bpProyInvMpIndDTO.getIdMetaProdInd());

                    if (sumatoriaMaginitud == null) {
                        sumatoriaMaginitud = new BigDecimal(0);
                    }

                    PaIndicadorDTO paIndicadorDTO = sessionFacadePA.consultarPaIndicadorPorIdMpIndEntidadYVigencia(
                            pddMpIndicadorEntidadDTO.getIdMpIndEntidad(), Long.parseLong(reglaAnioVigente.getArgumento()));

                    PaIndicadorAnualizaDTO anualizacionExistente = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(
                            paIndicadorDTO.getIdPaIndicador(), anio);

                    //Inserta o actualiza la anualizacion
                    PaIndicadorAnualizaDTO anualizacionInsertar = new PaIndicadorAnualizaDTO();
                    if (anualizacionExistente != null) {
                        anualizacionInsertar.setIdAnualizaInd(anualizacionExistente.getIdAnualizaInd());
                    }
                    anualizacionInsertar.setMagnitud(sumatoriaMaginitud);
                    anualizacionInsertar.setIdPaIndicador(paIndicadorDTO.getIdPaIndicador());
                    anualizacionInsertar.setVigencia(anio);
                    sessionFacadePA.guardarPaIndicadorAnualiza(anualizacionInsertar);
                }
            }

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                    PaqueteMensajeEnum.MENSAJES, null));

            return respuesta;
        } else {
            PaActUbiDesagregaAnuaDTO respuesta = peticion;
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }

    }

    /**
     * Método que realiza la copia de la relacion entre indicador y Plan de accion
     *
     * @param peticion DTO con datos necesarios
     * @return respuesta de la copia
     * @throws SpddExceptions excepcion general de Segplan
     */
    private GenericoDTO copiarPddMpIndicadorEntidadToPaIndicadorReprogramacion(PaIndicadorDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        if (peticion.getIdPlanDesarrollo() != null && peticion.getCodigoEntidad() != null
                && peticion.getVigencia() != null && peticion.getCodigoUsuario() != null
                && !"".equals(peticion.getCodigoUsuario())) {
            ParametroGeneralDTO parametroAnioVigenteSistema = sessionFacadeAFS
                    .consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);

            if (parametroAnioVigenteSistema.getArgumento().equalsIgnoreCase(peticion.getVigencia().toString())) {
                String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                usuario.agregarToken(token.substring(6));

                RespuestaApiDTO<UsuariosSeguridadDTO> usuarios = usuario.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + "/api/usuarios/consultarUsuarioPorNombreUsuario/"
                                + peticion.getCodigoUsuario(),
                        new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                        });

                String codigoEntidadDelUsuario = usuarios.getObjetos().get(0).getSegEntidad().getCodigoDistrital();

                EntidadDTO entidadDelUsuario = sessionFacadeAFS.consultarEntidad(codigoEntidadDelUsuario);

                if (entidadDelUsuario != null && entidadDelUsuario.getCodigoEntidad() != null) {
                    if (entidadDelUsuario.getIdLsClasificacion() != null) {
                        ReglaNegocioLsDTO reglaNegocioEntidadClasificacionAL = sessionFacadeAFS
                                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

                        PddMpIndicadorEntidadDTO peticionMpIndicadorEntidadDTO = new PddMpIndicadorEntidadDTO();
                        peticionMpIndicadorEntidadDTO.setCodigoEntidad(peticion.getCodigoEntidad());

                        /*
                         * Valido si la clasificacion de la entidad del usuario es AL o Entidad para
                         * saber si filtro por el plan de desarrollo distrital o plan local Tener en
                         * cuenta que en la peticion envian el identificador del plan de desarrollo o
                         * plan local por el mismo campo, el cual es peticion.idPlanDesarrollo
                         */
                        if (entidadDelUsuario.getIdLsClasificacion()
                                .equals(reglaNegocioEntidadClasificacionAL.getValor())) {
                            peticionMpIndicadorEntidadDTO.setIdPlanLocal(peticion.getIdPlanDesarrollo());
                        } else {
                            peticionMpIndicadorEntidadDTO.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
                        }

                        GenericoDTO genericoMpIndicadorEntidad = sessionFacadeIP
                                .consultarTodosPddMpIndicadorEntidadFiltrados(peticionMpIndicadorEntidadDTO);
                        List<PddMpIndicadorEntidadDTO> listaPddMpIndicadorEntidadDTO = objectMapper.convertValue(
                                genericoMpIndicadorEntidad.getLstObjectsDTO(),
                                typeReferenceListaPddMpIndicadorEntidadDTO);

                        ReglaNegocioLsDTO reglaNegocioIndicadorEstadoVigente = sessionFacadeAFS
                                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_INDICADOR_ESTADO_PA_VIGENTE);

                        for (PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOTemp : listaPddMpIndicadorEntidadDTO) {

                            PaIndicadorDTO paIndicadorAnterior = sessionFacadePA
                                    .consultarPaIndicadorPorIdMpIndEntidadYVigencia(
                                            pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad(), peticion.getVigencia() - 1L);

                            PaIndicadorDTO validacionPaIndicadorDTO = sessionFacadePA
                                    .consultarPaIndicadorPorIdMpIndEntidadYVigencia(
                                            pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad(), peticion.getVigencia());

                            if (validacionPaIndicadorDTO.getIdPaIndicador() == null) {

                                PddMpIndicadorDTO pddMpIndicadorDTOAux = sessionFacadeIP
                                        .obtenerIndicadorMp(pddMpIndicadorEntidadDTOTemp.getIdMetaProdInd());
                                PddIndicadorDTO pddIndicadorDTO = sessionFacadeIP
                                        .consultarPddIndicadorPorId(pddMpIndicadorDTOAux.getIdIndicador());

                                PaIndicadorDTO peticionPaIndicadorDTO;
                                if (pddIndicadorDTO.getLineaBase().equals(0L)) {
                                    peticionPaIndicadorDTO = new PaIndicadorDTO(null,
                                            pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad(), peticion.getVigencia(),
                                            pddMpIndicadorEntidadDTOTemp.getMagnitud(),
                                            reglaNegocioIndicadorEstadoVigente.getValor(),
                                            pddMpIndicadorEntidadDTOTemp.getIdLsTipoAnualizacion(),
                                            pddMpIndicadorDTOAux.getFechaCreacionPddMpIndicador(), null);
                                } else {
                                    peticionPaIndicadorDTO = new PaIndicadorDTO(null,
                                            pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad(), peticion.getVigencia(),
                                            pddMpIndicadorEntidadDTOTemp.getMagnitud(),
                                            reglaNegocioIndicadorEstadoVigente.getValor(),
                                            pddMpIndicadorEntidadDTOTemp.getIdLsTipoAnualizacion(),
                                            paIndicadorAnterior == null ? null : paIndicadorAnterior.getFechaLB(),
                                            pddIndicadorDTO.getYearLineaBase() != null
                                                    ? Long.parseLong(pddIndicadorDTO.getYearLineaBase())
                                                    : null);
                                }

                                validacionPaIndicadorDTO = sessionFacadePA.guardarPaIndicador(peticionPaIndicadorDTO);
                            }
                            if (paIndicadorAnterior != null && validacionPaIndicadorDTO != null) {

                                PaIndicadorSegDTO seguimientoAnterior = sessionFacadePA.consultarPaIndicadorSegPorId(paIndicadorAnterior.getIdPaIndicador());
                                PaIndicadorSegDTO indicadorseguimientoExistente = sessionFacadePA.consultarPaIndicadorSegPorId(validacionPaIndicadorDTO.getIdPaIndicador());
                                if (seguimientoAnterior != null && seguimientoAnterior.getIdPaIndicador() != null
                                        && (indicadorseguimientoExistente == null || indicadorseguimientoExistente.getIdIndicador() == null)) {
                                    seguimientoAnterior.setVigencia(peticion.getVigencia());
                                    seguimientoAnterior.setIdPaIndicador(validacionPaIndicadorDTO.getIdPaIndicador());
                                    seguimientoAnterior = sessionFacadePA.guardarPaIndicadorSeg(seguimientoAnterior);
                                } else if (indicadorseguimientoExistente != null && indicadorseguimientoExistente.getIdIndicador() != null) {
                                    seguimientoAnterior = indicadorseguimientoExistente;
                                }

                                GenericoDTO genericoAnualizaciones = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(paIndicadorAnterior.getIdPaIndicador());
                                List<PaIndicadorAnualizaDTO> indicadorAnualizaDTOS = objectMapper.convertValue(genericoAnualizaciones.getLstObjectsDTO(), typeReferenceListPaIndicadorAnualizaDTO);
                                for (PaIndicadorAnualizaDTO anualizaDTO : indicadorAnualizaDTOS) {
                                    PaIndicadorAnualizaDTO anualizacionExistente = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(
                                            validacionPaIndicadorDTO.getIdPaIndicador(), anualizaDTO.getVigencia());
                                    if (anualizacionExistente == null || anualizacionExistente.getIdAnualizaInd() == null) {
                                        PaIndicadorAnualizaSegDTO anualizaSegDTO = sessionFacadePA.obtenerIndicadorAnualizaSegPorIdAnualiza(anualizaDTO.getIdAnualizaInd());
                                        anualizaDTO.setIdAnualizaInd(null);
                                        anualizaDTO.setIdPaIndicador(validacionPaIndicadorDTO.getIdPaIndicador());
                                        anualizaDTO = sessionFacadePA.guardarPaIndicadorAnualiza(anualizaDTO);
                                        if (seguimientoAnterior != null && anualizaSegDTO != null) {
                                            anualizaSegDTO.setIdAnualizaInd(anualizaDTO.getIdAnualizaInd());
                                            anualizaSegDTO.setIdPaIndicador(seguimientoAnterior.getIdPaIndicador());
                                            sessionFacadePA.guardarPaIndicadorAnualizaSeg(anualizaSegDTO);
                                        }
                                    }
                                }
                                List<PaIndSeguimientoDTO> seguimientos = sessionFacadePA.obtenerPaIndSeguimientoPorIdIndicador(paIndicadorAnterior.getIdPaIndicador());
                                for (PaIndSeguimientoDTO seguimiento : seguimientos) {
                                    GenericoDTO seguimientoExistente = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(
                                            validacionPaIndicadorDTO.getIdPaIndicador(), seguimiento.getVigencia());
                                    if (seguimientoExistente == null || seguimientoExistente.getLstObjectsDTO() == null
                                            || seguimientoExistente.getLstObjectsDTO().isEmpty()) {
                                        seguimiento.setIdSegInd(null);
                                        seguimiento.setIdPaIndicador(validacionPaIndicadorDTO.getIdPaIndicador());
                                        sessionFacadePA.guardarPaIndSeguimiento(seguimiento);
                                    }
                                }
                            }
                        }

                        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                NHSPDDConstantes.MENSAJE_COPIAR_INDICADORES_PA_CORRECTAMENTE,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                    } else {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(String.format(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_EXISTENTE_BD_SEGPLAN,
                                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()),
                                entidadDelUsuario.getCodigoEntidad()));
                    }

                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                }
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.AFS_CREAR_INFORMACION_PRESUPUESTAL_ANIO_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    @Override
    public GenericoDTO copiarTodosPddMpIndicadorEntidadToPaIndicador(PaIndicadorDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        if (peticion.getIdPlanDesarrollo() != null && peticion.getCodigoEntidad() != null
                && peticion.getVigencia() != null && peticion.getCodigoUsuario() != null
                && !"".equals(peticion.getCodigoUsuario())) {
            ParametroGeneralDTO parametroAnioVigenteSistema = sessionFacadeAFS
                    .consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);

            if (parametroAnioVigenteSistema.getArgumento().equalsIgnoreCase(peticion.getVigencia().toString())) {
                String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                usuario.agregarToken(token.substring(6));

                RespuestaApiDTO<UsuariosSeguridadDTO> usuarios = usuario.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + "/api/usuarios/consultarUsuarioPorNombreUsuario/"
                                + peticion.getCodigoUsuario(),
                        new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                        });

                String codigoEntidadDelUsuario = usuarios.getObjetos().get(0).getSegEntidad().getCodigoDistrital();

                EntidadDTO entidadDelUsuario = sessionFacadeAFS.consultarEntidad(codigoEntidadDelUsuario);

                if (entidadDelUsuario != null && entidadDelUsuario.getCodigoEntidad() != null) {
                    if (entidadDelUsuario.getIdLsClasificacion() != null) {
                        ReglaNegocioLsDTO reglaNegocioEntidadClasificacionAL = sessionFacadeAFS
                                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

                        PddMpIndicadorEntidadDTO peticionMpIndicadorEntidadDTO = new PddMpIndicadorEntidadDTO();
                        peticionMpIndicadorEntidadDTO.setCodigoEntidad(peticion.getCodigoEntidad());

                        /*
                         * Valido si la clasificacion de la entidad del usuario es AL o Entidad para
                         * saber si filtro por el plan de desarrollo distrital o plan local Tener en
                         * cuenta que en la peticion envian el identificador del plan de desarrollo o
                         * plan local por el mismo campo, el cual es peticion.idPlanDesarrollo
                         */
                        if (entidadDelUsuario.getIdLsClasificacion()
                                .equals(reglaNegocioEntidadClasificacionAL.getValor())) {
                            peticionMpIndicadorEntidadDTO.setIdPlanLocal(peticion.getIdPlanDesarrollo());
                        } else {
                            peticionMpIndicadorEntidadDTO.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
                        }

                        GenericoDTO genericoMpIndicadorEntidad = sessionFacadeIP
                                .consultarTodosPddMpIndicadorEntidadFiltrados(peticionMpIndicadorEntidadDTO);
                        List<PddMpIndicadorEntidadDTO> listaPddMpIndicadorEntidadDTO = objectMapper.convertValue(
                                genericoMpIndicadorEntidad.getLstObjectsDTO(),
                                typeReferenceListaPddMpIndicadorEntidadDTO);

                        ReglaNegocioLsDTO reglaNegocioIndicadorEstadoVigente = sessionFacadeAFS
                                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_INDICADOR_ESTADO_PA_VIGENTE);

                        for (PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOTemp : listaPddMpIndicadorEntidadDTO) {

                            PaIndicadorDTO validacionPaIndicadorDTO = sessionFacadePA
                                    .consultarPaIndicadorPorIdMpIndEntidadYVigencia(
                                            pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad(), peticion.getVigencia());

                            if (validacionPaIndicadorDTO.getIdPaIndicador() == null) {

                                PddMpIndicadorDTO pddMpIndicadorDTOAux = sessionFacadeIP
                                        .obtenerIndicadorMp(pddMpIndicadorEntidadDTOTemp.getIdMetaProdInd());
                                PddIndicadorDTO pddIndicadorDTO = sessionFacadeIP
                                        .consultarPddIndicadorPorId(pddMpIndicadorDTOAux.getIdIndicador());

                                PaIndicadorDTO peticionPaIndicadorDTO;

                                /*
                                 * Si se esta realizando la copia para una entidad de Alcaldia local se tiene en
                                 * cuenta el year linea base o la fecha de creacion, pero si se esta realizando
                                 * la copia para entidades entonces siempre se copia la fecha de creacion,
                                 * exista o no exista.
                                 */
                                if (entidadDelUsuario.getIdLsClasificacion()
                                        .equals(reglaNegocioEntidadClasificacionAL.getValor())) {
                                    if (pddIndicadorDTO.getLineaBase().equals(0L)) {
                                        peticionPaIndicadorDTO = new PaIndicadorDTO(null,
                                                pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad(),
                                                peticion.getVigencia(), pddMpIndicadorEntidadDTOTemp.getMagnitud(),
                                                reglaNegocioIndicadorEstadoVigente.getValor(),
                                                pddMpIndicadorEntidadDTOTemp.getIdLsTipoAnualizacion(),
                                                pddMpIndicadorDTOAux.getFechaCreacionPddMpIndicador(), null);
                                    } else {
                                        peticionPaIndicadorDTO = new PaIndicadorDTO(null,
                                                pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad(),
                                                peticion.getVigencia(), pddMpIndicadorEntidadDTOTemp.getMagnitud(),
                                                reglaNegocioIndicadorEstadoVigente.getValor(),
                                                pddMpIndicadorEntidadDTOTemp.getIdLsTipoAnualizacion(), null,
                                                pddIndicadorDTO.getYearLineaBase() != null
                                                        ? Long.parseLong(pddIndicadorDTO.getYearLineaBase())
                                                        : null);
                                    }
                                } else {
                                    peticionPaIndicadorDTO = new PaIndicadorDTO(null,
                                            pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad(), peticion.getVigencia(),
                                            pddMpIndicadorEntidadDTOTemp.getMagnitud(),
                                            reglaNegocioIndicadorEstadoVigente.getValor(),
                                            pddMpIndicadorEntidadDTOTemp.getIdLsTipoAnualizacion(),
                                            pddMpIndicadorDTOAux.getFechaCreacionPddMpIndicador(), null);
                                }

                                sessionFacadePA.guardarPaIndicador(peticionPaIndicadorDTO);
                            }
                        }

                        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                NHSPDDConstantes.MENSAJE_COPIAR_INDICADORES_PA_CORRECTAMENTE,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                    } else {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(String.format(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_EXISTENTE_BD_SEGPLAN,
                                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()),
                                entidadDelUsuario.getCodigoEntidad()));
                    }

                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                }
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.AFS_CREAR_INFORMACION_PRESUPUESTAL_ANIO_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    @Override
    public PaActUbicacionDTO modificarPaUbicacion(PaActUbicacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaActUbicacionDTO respuesta;
        PaActUbicacionDTO aux = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(peticion.getIdPaUbicacion());
        aux.setAplicaTema(peticion.getAplicaTema());
        respuesta = sessionFacadePA.guadarPaActUbicacion(aux);

        //2 Mayo
        auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                NHSPDDConstantes.EVENTO_PA_MODIFICAR_DESAGREGACION);

        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_COPIAR_INDICADORES_PA_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public RespuestaDTO validarInconsistenciasAlertar(String idsInconsistenciasConcatenadas, Long idProyInv, String tipoPlanAccion, String rolusuario)
            throws SpddExceptions, JsonProcessingException {
        RespuestaDTO respuesta = new RespuestaDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        proyecto.setTipoPlanAccion(tipoPlanAccion);
        proyecto.setRolusuario(rolusuario);
        boolean fechaValida = validarFechaPlanAccion(proyecto);

        if (fechaValida) {
            if (idsInconsistenciasConcatenadas != null && !"".equals(idsInconsistenciasConcatenadas)) {
                String idsInconsistenciasConcatenadasAux = appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(
                        idsInconsistenciasConcatenadas, NHSPDDConstantes.CARACTER_COMA);

                if (!"".equals(idsInconsistenciasConcatenadasAux)) {
                    String[] arregloIdsInconsistenciasConcatenadas = idsInconsistenciasConcatenadasAux
                            .split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                    boolean validador = true;
                    List<PaInconsistenciaDTO> listaPaInconsistencias = new ArrayList<>();

                    for (String idInconsistenciaTemp : arregloIdsInconsistenciasConcatenadas) {

                        PaInconsistenciaDTO paInconsistenciaDTOAux = sessionFacadePA
                                .consultarInconsistenciaPorId(Long.parseLong(idInconsistenciaTemp));

                        if (paInconsistenciaDTOAux != null && paInconsistenciaDTOAux.getIdInconsistencia() != null) {
                            if (paInconsistenciaDTOAux.getJustificacion() != null
                                    && paInconsistenciaDTOAux.getBloqueante() != null
                                    && !"".equals(paInconsistenciaDTOAux.getJustificacion())
                                    && paInconsistenciaDTOAux.getBloqueante().equals(0L)) {
                                listaPaInconsistencias.add(paInconsistenciaDTOAux);
                            } else {
                                validador = false;
                            }
                        } else {
                            validador = false;
                            break;
                        }
                    }

                    if (validador) {
                        ReglaNegocioLsDTO reglaNegocioInconsistenciaEstadoCerrada = sessionFacadeAFS
                                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_INCONSISTENCIA_CERRADA);
                        for (PaInconsistenciaDTO paInconsistenciaDTOTemp : listaPaInconsistencias) {
                            PaInconsistenciaDTO paInconsistenciaDTOPeticionAux = paInconsistenciaDTOTemp;
                            paInconsistenciaDTOPeticionAux
                                    .setIdLsEstadoInc(reglaNegocioInconsistenciaEstadoCerrada.getValor());

                            PaInconsistenciaDTO paInconsistenciaDTOModificada = sessionFacadePA
                                    .modificarPaInconsistencia(paInconsistenciaDTOPeticionAux);

                            if (paInconsistenciaDTOModificada != null
                                    && paInconsistenciaDTOModificada.getIdInconsistencia() != null) {
                                //2 Mayo
                                auditoria.crearAuditoria(paInconsistenciaDTOTemp.toString(),
                                        auditoria.obtenerDiferencias(paInconsistenciaDTOPeticionAux, paInconsistenciaDTOModificada),
                                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA,
                                        NHSPDDConstantes.EVENTO_PA_ACTUA_INCONSISTENCIA);
                            } else {
                                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                        NHSPDDConstantes.MENSAJE_VALIDACION_INCONSISTENCIAS_NO_VALIDAS,
                                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                                break;
                            }
                        }

                        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                NHSPDDConstantes.MENSAJE_VALIDACION_INCONSISTENCIAS_VALIDAS, PaqueteMensajeEnum.MENSAJES,
                                respuesta.getLenguaje(), null);
                    } else {
                        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                NHSPDDConstantes.MENSAJE_VALIDACION_INCONSISTENCIAS_NO_VALIDAS, PaqueteMensajeEnum.MENSAJES,
                                respuesta.getLenguaje(), null);
                    }
                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.MENSAJES, null, null);
                }
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.MENSAJES, null, null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION,
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES, null, null);
        }

        return respuesta;
    }

    @Override
    public PaActUbiDesagregacionDTO registrarPaActUbiDesagregacionReprogramacion(PaActUbiDesagregacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaActUbiDesagregacionDTO respuesta = new PaActUbiDesagregacionDTO();

        if (respuesta.getIdDesagrega() != null) {
            //2 Mayo
            //revisar auditoria
            auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                    NHSPDDConstantes.EVENTO_PA_CREAR_PA_REPROGRAMACION_DESAGREGACION);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PaInconsistenciaDTO registrarInconsistencias(PaInconsistenciaDTO peticion) throws SpddExceptions {
        PaInconsistenciaDTO respuesta = new PaInconsistenciaDTO();
        incosistenciasUtil.registrarInconsistenciaActividadesSinRegistrarEnPa(peticion.getMomento(),
                peticion.getVigencia());
        incosistenciasUtil.registrarInconsistenciasGruposEtarios(peticion.getMomento(), peticion.getVigencia());
        incosistenciasUtil.registrarInconsistenciasActividadesSinUbicacion(peticion.getMomento(),
                peticion.getVigencia());
        incosistenciasUtil.registrarInconsistenciasPoliticasPublicas(peticion.getMomento(), peticion.getVigencia());
        incosistenciasUtil.registrarInconsistenciasGruposEtnicos(peticion.getMomento(), peticion.getVigencia());
        incosistenciasUtil.generarInconsistencia02Cus46(peticion.getVigencia(), peticion.getMomento());
        incosistenciasUtil.generarInconsistencia04Cus046(peticion.getMomento(), peticion.getVigencia());
        incosistenciasUtil.registrarInconsistenciasProyectoConPonderacion(peticion.getIdPlanDesarrollo(),
                peticion.getMomento(), peticion.getVigencia());
        incosistenciasUtil.registrarInconsistenciasProyectoConPonderacionMenorA100(peticion.getIdPlanDesarrollo(),
                peticion.getMomento(), peticion.getVigencia());
        incosistenciasUtil.registrarInconsistencias01Cus046(peticion.getMomento(), peticion.getMomento());
        incosistenciasUtil.registrarInconsistencias03Cus046(peticion.getMomento(), peticion.getMomento());
        incosistenciasUtil.registrarInconsistencias06Cus046(peticion.getMomento(), peticion.getMomento());
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }


    @Override
    public void registrarInconsistenciasSP() throws SQLException {
        String execRPC = "{call SP_SPDD_INCONSISTENCIAS(?)}";

        try (Connection conn = reportesComponent.conexionBD().getConnection(); CallableStatement pStmt = conn.prepareCall(execRPC)) {
            pStmt.registerOutParameter(1, OracleTypes.VARCHAR);
            pStmt.execute();
        } catch (SQLException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);
            throw ex;
        }
    }

    @Override
    public PaInconsistenciaDTO actualizaInconsistenciasSP(Long idPlanDesarrollo,
                                                          Long vigencia,
                                                          String codigoEntidad,
                                                          Long idProyInversion,
                                                          String modulo,
                                                          String subModulo,
                                                          String consecutivo,
                                                          String justificacion,
                                                          Integer estado,
                                                          String descripcion) throws SQLException {

        if (StringUtils.isNotEmpty(justificacion)) {
            justificacion = justificacion.replace("\r\n", "\n");
        }
        String execRPC = "{call SP_ACTUALIZA_INCONSISTENCIA(?,?,?,?,?,?,?,?,?)}";
        spddLogger.mensajeLogger("--SP_ACTUALIZA_INCONSISTENCIA --", NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);

        PaInconsistenciaDTO respuesta = new PaInconsistenciaDTO();
        if(idProyInversion == null){
            idProyInversion = 0L;
        }
        try (Connection conn = reportesComponent.conexionBD().getConnection(); CallableStatement pStmt = conn.prepareCall(execRPC)) {
            ReglaNegocioLsDTO reglaProfesional = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave("FUNCION_PROFESIONAL_SDP");
            FuncionarioClaveEntidadDTO funcionarioClaveEntidadDTO = sessionFacadeAFS
                    .validarFuncionarioPorEntidadYFuncion(codigoEntidad, reglaProfesional.getValor());

            if (funcionarioClaveEntidadDTO != null) {
                spddLogger.mensajeLogger("--SP_NOTIFICA_CIERRE_SOLICITUD --", NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);
                if (estado == 0) {
                    ConfiguracionNotificacionDTO configNotificacion = sessionFacadeAFS.consultarConfiguracionNotificacionPorOperacionOrigenYModulo(NHSPDDConstantes.OPERACION_JUSTIFICACION_INCONSISTENCIA, NHSPDDConstantes.MODULO_PA);
                    String mensaje = "";
                    String asunto = "";
                    String operacionOrigen = "";
                    String moduloOrigen = "";
                    mensaje = configNotificacion.getMensaje();
                    asunto = configNotificacion.getAsunto();
                    operacionOrigen = configNotificacion.getOperacionOrigen();
                    moduloOrigen = configNotificacion.getModuloOrigen();

                    String usuarioSesion = request.getHeader(NHSPDDConstantes.USUARIO_SESSION);

                    String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                    entidad.agregarToken(token.substring(6));
                    usuario.agregarToken(token.substring(6));
                    RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                            NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + codigoEntidad,
                            new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                            });
                    RespuestaApiDTO<UsuariosSeguridadDTO> lista = usuario.get(
                            NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                                    + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS + "/consultarTodosLosUsuarios?aplicacion=SPDD",
                            new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                            });
                    UsuariosSeguridadDTO usuariosSeguridadDTO = lista.getObjetos().stream().filter(p -> p.getCorreoElectronico() != null && p.getCorreoElectronico().equals(funcionarioClaveEntidadDTO.getCorreo())).collect(Collectors.toList()).get(0);
                    EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);

                    mensaje = String.format(mensaje,
                            usuarioSesion, codigoEntidad, entidadDTO.getCodigoEntidad(),
                            modulo, subModulo, consecutivo, justificacion);

                    ConfiguracionNotificacionDTO configuracionNotificacionDTO = sessionFacadeAFS
                            .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(operacionOrigen, moduloOrigen);
                    LocalDateTime fechaActual = LocalDateTime.now();

                    BuzonNotificacionesDTO buzon = new BuzonNotificacionesDTO();

                    buzon.setTipoMensaje(0L);
                    buzon.setAsunto(asunto);
                    buzon.setMensaje(mensaje);
                    SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                    buzon.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                    if (configuracionNotificacionDTO.getDiasLimite() != null) {
                        LocalDateTime fechaAlerta = fechaActual.plusDays(configuracionNotificacionDTO.getDiasLimite());
                        buzon.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                    }
                    buzon.setCodigoUsuarioDestino(usuariosSeguridadDTO.getUsuario());
                    buzon.setCodigoUsuarioOrigina(NHSPDDConstantes.CODIGO_USUARIO_SISTEMA);
                    buzon.setIdConfigNotificacion(configuracionNotificacionDTO.getIdConfigNotificacion());
                    buzon.setEstado(0);

                    BuzonNotificacionesDTO buzonNotificacionesDTO = sessionFacadeAFS.guardarBuzonNotificaciones(buzon);

                    if (buzonNotificacionesDTO != null && buzonNotificacionesDTO.getIdNotificacion() != null
                            && !configuracionNotificacionDTO.getIdConfigNotificacion().equals(-1L)
                            && configuracionNotificacionDTO.getEnviarCorreo().equals(1L)) {
                        asincronoUtil.sendEmail(usuariosSeguridadDTO.getUsuario(), buzon.getAsunto(),
                                mensaje);
                    }

                    ReglaNegocioLsDTO reglaInconsistenciaActiva = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_INCONSISTENCIA_ACTIVA);
                    List<Long> idsInconsistencias = sessionFacadePA.consultarInconsistenciasAActualizar(idPlanDesarrollo,
                            vigencia, codigoEntidad, idProyInversion, modulo, consecutivo, reglaInconsistenciaActiva.getValor());
                    for (Long idInconsistencia : idsInconsistencias) {
                        BuzonNotificaInconsistDTO buzonNotificaInconsistDTO = new BuzonNotificaInconsistDTO();
                        buzonNotificaInconsistDTO.setIdInconsistencia(idInconsistencia);
                        buzonNotificaInconsistDTO.setIdInconsistSeg(null);
                        buzonNotificaInconsistDTO.setIdBuzonNotifica(buzonNotificacionesDTO.getIdNotificacion());
                        sessionFacadePA.guardarBuzonNotificaInconsist(buzonNotificaInconsistDTO);
                    }

                    conn.prepareCall(execRPC);
                    pStmt.setLong(1, idPlanDesarrollo);
                    pStmt.setLong(2, vigencia);
                    pStmt.setString(3, codigoEntidad);
                    pStmt.setLong(4, idProyInversion);
                    pStmt.setString(5, modulo);
                    pStmt.setString(6, consecutivo);
                    pStmt.setString(7, justificacion);
                    pStmt.setInt(8, estado);
                    pStmt.registerOutParameter(9, OracleTypes.VARCHAR);
                    pStmt.execute();

                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_JUSTIFICACION_INCONSISTENCIA_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                } else {
                    conn.prepareCall(execRPC);
                    pStmt.setLong(1, idPlanDesarrollo);
                    pStmt.setLong(2, vigencia);
                    pStmt.setString(3, codigoEntidad);
                    pStmt.setLong(4, idProyInversion);
                    pStmt.setString(5, modulo);
                    pStmt.setString(6, consecutivo);
                    pStmt.setString(7, justificacion);
                    pStmt.setInt(8, estado);
                    pStmt.registerOutParameter(9, OracleTypes.VARCHAR);
                    pStmt.execute();
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_JUSTIFICACION_INCONSISTENCIA_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                }
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ENTIDAD_SIN_PROFESIONAL, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }
        } catch (SQLException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);
            throw ex;
        } catch (SpddExceptions spddExceptions) {
            spddExceptions.printStackTrace();
        }
        return respuesta;
    }

    @Override
    public void notificaDescargaSP(String rol) throws SQLException {
        String consultaNotificaCierreSolicitud = "{call SP_NOTIFICA_DESCARGA_ARCHIVO(?,?)}";
        try (Connection conn = reportesComponent.conexionBD().getConnection(); CallableStatement pStmt = conn.prepareCall(consultaNotificaCierreSolicitud)) {
            spddLogger.mensajeLogger("--SP_NOTIFICA_DESCARGA_ARCHIVO --", NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);
            ResultSet rset = null;
            conn.prepareCall(consultaNotificaCierreSolicitud);
            pStmt.setInt(1, 24);
            pStmt.registerOutParameter(2, OracleTypes.CURSOR);
            pStmt.execute();

            rset = (ResultSet) pStmt.getObject(2);
            String mensaje = "";
            String asunto = "";
            String operacionOrigen = "";
            String moduloOrigen = "";
            while (rset.next()) {
                mensaje = rset.getString("MENSAJE");
                asunto = rset.getString("ASUNTO");
                operacionOrigen = rset.getString("OPERACION_ORIGEN");
                moduloOrigen = rset.getString("MODULO_ORIGEN");
            }

            appCoreUtil.generarAlertasAutomaticasAsincrono(rol, operacionOrigen, moduloOrigen, mensaje, asunto);
        } catch (SQLException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);
            throw ex;
        } catch (SpddExceptions | JsonProcessingException spddExceptions) {
            spddExceptions.printStackTrace();
        }
    }

    @Override
    public GenericoDTO notificarEstadoDevuelto(BuzonNotificacionesDTO peticion) throws JsonProcessingException, SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        ConfiguracionNotificacionDTO configuracionNotificacionDTO =
                sessionFacadeAFS.consultarConfiguracionNotificacionPorOperacionOrigenYModulo(
                        NHSPDDConstantes.OPERACION_SELECCIONAR_ESTADO_SEGUIMIENTO, NHSPDDConstantes.MODULO_IP);
        PddMpIndicadorDTO indicador = sessionFacadeIP.consultarPddMpIndicadorPorId(peticion.getIdIndMetaProducto());
        String mensaje = String.format(configuracionNotificacionDTO.getMensaje(),
                indicador.getIdMetaProdInd(), indicador.getNombreIndicador(), peticion.getMensaje());
        appCoreUtil.generarAlertasAutomaticasEntidadEspecifica(
                NHSPDDConstantes.ROL_SPDD_JEFE_PLAN, NHSPDDConstantes.OPERACION_SELECCIONAR_ESTADO_SEGUIMIENTO,
                NHSPDDConstantes.MODULO_IP, mensaje, null, peticion.getCodigoEntidad(),
                indicador.getIdMetaProdInd(), peticion.getIdPlanificacion());
        respuesta.setLstObjectsDTO(new ArrayList<>());
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                NHSPDDConstantes.MENSAJE_ESTADO_DEVUELTO_SEGUIMIENTO_PROGRAMAS, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(),
                null);
        return respuesta;
    }

    @Override
    public RespuestaDTO spConsultaFechaReporte(Long vigencia, Long idPlanDesarrollo, String codigoEntidad, Integer momento) throws SQLException {
        String execRPC = "{call SP_CONSULTA_FECHA_REPORTE(?,?,?,?,?)}";
        RespuestaDTO respuesta = new RespuestaDTO();
        try (Connection conn = reportesComponent.conexionBD().getConnection(); CallableStatement pStmt = conn.prepareCall(execRPC)) {
            conn.prepareCall(execRPC);
            pStmt.setLong(1, vigencia);
            pStmt.setLong(2, idPlanDesarrollo);
            pStmt.setString(3, codigoEntidad);
            pStmt.setLong(4, momento);
            pStmt.registerOutParameter(5, OracleTypes.DATE);
            pStmt.execute();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(pStmt.getDate(5).toString());
            return respuesta;
        } catch (SQLException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);
            throw ex;
        }
    }


    @Override
    public RespuestaDTO spInsertaMaestro(JobFichaEbi insert) throws SQLException {
        String execRPC = "{call SP_SPDD_INSERTA_CON_MAESTRO(?,?,?,?,?,?,?,?,?,?,?)}";
        RespuestaDTO respuesta = new RespuestaDTO();
        if (insert.getNombreEntidad().length() > 5000) {
            insert.setNombreEntidad(insert.getNombreEntidad().substring(0, 5000));
        }
        spddLogger.mensajeLogger("--SP_SPDD_INSERTA_CON_MAESTRO--", NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);
        try (Connection conn = reportesComponent.conexionBD().getConnection(); CallableStatement pStmt = conn.prepareCall(execRPC)) {
            conn.prepareCall(execRPC);
            pStmt.setString(1, insert.getUsuario());
            pStmt.setString(2, insert.getIdArchivoUCMArbol());
            pStmt.setString(3, insert.getIdArchivoUCMFormulacion());
            pStmt.setString(4, insert.getIdProyInversion());
            pStmt.setString(5, rolProfesional);
            pStmt.setString(6, insert.getNombreEntidad());
            pStmt.setString(7, insert.getAplicaMeta());
            pStmt.setString(8, insert.getAdjunto());
            pStmt.setString(9, insert.getVersion());
            pStmt.registerOutParameter(10, OracleTypes.VARCHAR);
            pStmt.registerOutParameter(11, OracleTypes.INTEGER);
            pStmt.execute();
            respuesta.setCodigoRespuesta(205);
            respuesta.setMsgRespuesta(pStmt.getString(10));
            respuesta.setCodigo(pStmt.getInt(11));
            return respuesta;
        } catch (SQLException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);
            throw ex;
        }
    }

    @Override
    public RespuestaDTO spConsultaPeso() throws SQLException {
        String execRPC = "{call SP_CONSULTA_CON_PESO(?,?,?)}";
        RespuestaDTO respuesta = new RespuestaDTO();
        try (Connection conn = reportesComponent.conexionBD().getConnection(); CallableStatement pStmt = conn.prepareCall(execRPC)) {
            conn.prepareCall(execRPC);

            pStmt.registerOutParameter(1, OracleTypes.NUMERIC);
            pStmt.registerOutParameter(2, OracleTypes.NUMERIC);
            pStmt.registerOutParameter(3, OracleTypes.VARCHAR);
            pStmt.execute();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(pStmt.getString(1));
            respuesta.setToken(pStmt.getString(2));
            respuesta.setTipoOrden(pStmt.getString(3));
            return respuesta;
        } catch (SQLException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);
            throw ex;
        }
    }

    @Override
    public ArrayList<JobFichaEbi> consultaConFichaEbiSP() throws SQLException, SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        ResultSet rset = null;
        ArrayList<JobFichaEbi> list = new ArrayList<>();

        String execRPC = "{call SP_CONSULTA_CON_FICHAEBI(?)}";
        spddLogger.mensajeLogger("--SP_CONSULTA_CON_FICHAEBI--", NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);


        try (Connection conn = reportesComponent.conexionBD().getConnection(); CallableStatement pStmt = conn.prepareCall(execRPC)) {
            conn.prepareCall(execRPC);
            pStmt.registerOutParameter(1, OracleTypes.CURSOR);
            pStmt.execute();

            rset = (ResultSet) pStmt.getObject(1);

            while (rset.next()) {
                JobFichaEbi dto = new JobFichaEbi();
                dto.setIdSolicitud(rset.getLong("ID_SOLICITUD"));
                dto.setIdArchivoUCMArbol(rset.getString("ID_ARCH_UCM_ARBOL"));
                dto.setIdArchivoUCMFormulacion(rset.getString("ID_ARCH_UCM_FORMULACION"));
                dto.setIdProyInversion(rset.getString("ID_PROY_INVERSION"));
                dto.setUrlDescargaPublica(rset.getString("URL_DESCARGA_PUBLICA"));
                dto.setUrlDescargaPrivada(rset.getString("URL_DESCARGA_PRIVADA"));
                dto.setRol(rset.getString("ROL"));
                dto.setNombreEntidad(rset.getString("NOMBRE_ENTIDAD"));
                dto.setAplicaMeta(rset.getString("APLICA_META"));
                dto.setAdjunto(rset.getString("ADJUNTO"));
                dto.setVersion(rset.getString("VERSION"));
                list.add(dto);
            }
        } catch (SQLException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);
            throw ex;
        }
        return list;
    }

    @Override
    public RespuestaDTO spActualizaMaestro(JobFichaEbi update) throws SQLException {
        String execRPC = "{call SP_ACTUALIZA_CON_MAESTRO(?,?,?,?,?)}";
        RespuestaDTO respuesta = new RespuestaDTO();
        spddLogger.mensajeLogger("--SP_ACTUALIZA_CON_MAESTRO--", NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);
        try (Connection conn = reportesComponent.conexionBD().getConnection(); CallableStatement pStmt = conn.prepareCall(execRPC)) {
            conn.prepareCall(execRPC);
            pStmt.setLong(1, update.getIdSolicitud());
            pStmt.setString(2, update.getUrlDescargaPublica());
            pStmt.setString(3, update.getUrlDescargaPrivada());
            pStmt.registerOutParameter(4, OracleTypes.VARCHAR);
            pStmt.registerOutParameter(5, OracleTypes.INTEGER);
            pStmt.execute();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(pStmt.getString(4));
            respuesta.setCodigo(pStmt.getInt(5));
            return respuesta;
        } catch (SQLException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);
            throw ex;
        }
    }

    @Override
    public RespuestaDTO spActualizaConError(JobFichaEbi update) throws SQLException {
        String execRPC = "{call SP_ACTUALIZA_CON_ERROR(?,?,?)}";
        RespuestaDTO respuesta = new RespuestaDTO();
        spddLogger.mensajeLogger("--SP_ACTUALIZA_CON_ERROR--", NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);
        try (Connection conn = reportesComponent.conexionBD().getConnection(); CallableStatement pStmt = conn.prepareCall(execRPC)) {
            conn.prepareCall(execRPC);
            pStmt.setLong(1, update.getIdSolicitud());
            pStmt.registerOutParameter(2, OracleTypes.VARCHAR);
            pStmt.registerOutParameter(3, OracleTypes.INTEGER);
            pStmt.execute();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(pStmt.getString(2));
            respuesta.setCodigo(pStmt.getInt(3));
            return respuesta;
        } catch (SQLException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);
            throw ex;
        }
    }

    @Override
    public ArrayList<JobFichaEbi> spConsultaConMaestro(String usuario) throws SQLException {
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        ResultSet rset = null;


        String execRPC = "{call SP_CONSULTA_CON_MAESTRO(?,?)}";
        spddLogger.mensajeLogger("--SP_CONSULTA_CON_MAESTRO--", NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);
        ArrayList<JobFichaEbi> list = new ArrayList<>();

        try (Connection conn = reportesComponent.conexionBD().getConnection(); CallableStatement pStmt = conn.prepareCall(execRPC)) {
            conn.prepareCall(execRPC);
            pStmt.setString(1, usuario);
            pStmt.registerOutParameter(2, OracleTypes.CURSOR);
            pStmt.execute();

            rset = (ResultSet) pStmt.getObject(2);

            while (rset.next()) {
                JobFichaEbi dto = new JobFichaEbi();
                dto.setAdjunto(rset.getString("NOMBRE_ARCHIVO"));
                dto.setUrlDescargaPublica(rset.getString("URL_DESCARGA_PUBLICA"));
                dto.setUrlDescargaPrivada(rset.getString("URL_DESCARGA_PRIVADA"));
                list.add(dto);
            }
        } catch (SQLException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionRegistrarService.class);
            throw ex;
        }
        return list;
    }

    @Override
    public PaAfsPlanAperturaDTO abrirCerrarPaAfsPlanApertura(PaAfsPlanAperturaDTO peticion) throws SpddExceptions, SQLException {

        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        proyecto.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        proyecto.setCodigoEntidad(peticion.getCodigoEntidad());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        proyecto.setRolusuario(peticion.getRolusuario());

        String tipoUsuario = request.getHeader(NHSPDDConstantes.USUARIO_SESSION);

        int idPlanDesarrollo = 0;

        if (tipoUsuario.equals("local")) {
            PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
            proyecto.setIdPlanDesarrollo(pdlDTO.getIdPlanDesarrollo());
            idPlanDesarrollo = pdlDTO.getIdPlanDesarrollo().intValue();
        } else {
            idPlanDesarrollo = peticion.getIdPlanDesarrollo().intValue();
        }

        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            PaAfsPlanAperturaDTO respuesta = sessionFacadePA.obtenerPaAfsPlanAperturaPorId(peticion.getIdApertura());

            if (respuesta.getIdApertura() != null) {
                respuesta.setEstado(peticion.getEstado());
                if (peticion.getEstado() == 0) {
                    ArgumentoListaSimpleDTO idLsEstadoRegistrado = sessionFacadeAFS
                            .obtenerArgumentoListaSimplePorConstanteReglaNegocio(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);
                    ArgumentoListaSimpleDTO idLsEstadoIncCerrada = sessionFacadeAFS
                            .obtenerArgumentoListaSimplePorConstanteReglaNegocio(NHSPDDConstantes.REGLA_LS_PA_INCONSISTENCIA_CERRADA);

                    GenericoDTO listaBpProyectoInversionGenerica;

                    if (tipoUsuario.equals("local")) {
                        PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());


                        listaBpProyectoInversionGenerica = sessionFacadePA
                                .obtenerTodosBpProyectoInversionPorIdPlanDesarrolloCodigoEntidadYIdLsEstado(
                                        pdlDTO.getIdPlanDesarrollo(), peticion.getCodigoEntidad(),
                                        idLsEstadoRegistrado.getIdArgumento());

                    } else {
                        listaBpProyectoInversionGenerica = sessionFacadePA
                                .obtenerTodosBpProyectoInversionPorIdPlanDesarrolloCodigoEntidadYIdLsEstado(
                                        peticion.getIdPlanDesarrollo(), peticion.getCodigoEntidad(),
                                        idLsEstadoRegistrado.getIdArgumento());
                    }

                    List<BpProyectoInversionDTO> listaBpProyectoInversion = objectMapper.convertValue(
                            listaBpProyectoInversionGenerica.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO);

                    List<IPaInconsistenciaSeg> listaPaInconsistenciaGenerica;
                    List<GenericoDTO> listaPaInconsistencia = Collections.emptyList();
                    List<Long> momentosABuscarInconsistencias = new ArrayList<>();
                    if (!peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION)) {
                        BigDecimal reservasPresupuestadas = setReservasDeInformacionPresupuestalParaEntidadAL(
                                peticion.getCodigoEntidad(), peticion.getIdPlanDesarrollo(), Long.parseLong(peticion.getFecha()));
                        List<BpProyectoInversionDTO> listaProyectos = objectMapper.convertValue(peticion.getGenericoProyectosInversion().getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO);
                        List<Long> idProyectosInversion = listaProyectos.stream().map(BpProyectoInversionDTO::getIdProyInversion).collect(Collectors.toList());
                        BigDecimal reservasProgramadas = new BigDecimal(0);
                        for (Long idProyInversion : idProyectosInversion) {
                            BigDecimal resevasAux = new BigDecimal(0);
                            BigDecimal resevasAux2 = new BigDecimal(0);
                            GenericoDTO listaPaActUbiDesagregaAnuaGenerica = sessionFacadePA
                                    .obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversionYVigencia(idProyInversion, Long.parseLong(peticion.getFecha()));
                            List<PaActUbiDesagregaAnuaDTO> listaPaActUbiDesagregaAnua = objectMapper.convertValue(
                                    listaPaActUbiDesagregaAnuaGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregaAnuaDTO);
                            GenericoDTO listaPaActUbiDesagregacionGenerica;
                            List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion;
                            for (PaActUbiDesagregaAnuaDTO paActUbiDesagregaAnuaDTO : listaPaActUbiDesagregaAnua) {
                                listaPaActUbiDesagregacionGenerica = sessionFacadePA
                                        .obtenerTodosPaActUbiDesagregacionPorIdDesagrega(paActUbiDesagregaAnuaDTO.getIdDesagrega());
                                listaPaActUbiDesagregacion = objectMapper.convertValue(
                                        listaPaActUbiDesagregacionGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregacionDTO);
                                for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
                                    if (paActUbiDesagregacionDTO.getRecursos() != null && paActUbiDesagregaAnuaDTO.getVigencia()
                                            .compareTo(paActUbiDesagregacionDTO.getVigencia()) != 0)
                                        resevasAux = resevasAux.add(paActUbiDesagregacionDTO.getRecursos());
                                }
                                resevasAux2 = resevasAux;
                            }
                            reservasProgramadas = reservasProgramadas.add(resevasAux2);
                        }
                        if (reservasPresupuestadas != null && reservasPresupuestadas.compareTo(reservasProgramadas) != 0) {
                            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                            respuesta.setMsgRespuesta(
                                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_DESAGREGACION_NO_CORRESPONDE_RESERVAS,
                                            PaqueteMensajeEnum.MENSAJES, null));

                            return respuesta;
                        }
                    }

                    int momentoSP = 0;
                    switch (peticion.getTipoPlanAccion()) {
                        case NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION:
                            momentoSP = 1;
                            momentosABuscarInconsistencias.add(NHSPDDConstantes.MOMENTO_PROGRAMACION);
                            break;
                        case NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION:
                            momentoSP = 2;
                            momentosABuscarInconsistencias.add(NHSPDDConstantes.MOMENTO_RE_PROGRAMACION);
                            break;
                        case NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION:
                            momentoSP = 3;
                            momentosABuscarInconsistencias.add(NHSPDDConstantes.MOMENTO_ACTUALIZACION);
                            break;
                        default:
                            momentosABuscarInconsistencias.add(0L);
                    }

                    for (BpProyectoInversionDTO bpProyectoInversionDTO : listaBpProyectoInversion) {
                        listaPaInconsistenciaGenerica =
                        sessionFacadePA.consultarInconsistenciasSeguimientoPAGeneradas(idPlanDesarrollo,
                                Long.parseLong(peticion.getFecha()), peticion.getCodigoEntidad(),
                                bpProyectoInversionDTO.getIdProyInversion(), "1", "1", "1", 1, 1);
                        /*sessionFacadePA
                        .obtenerTodosPaInconsistenciaPorIdProyInversionYDiferenteIdLsEstadoIncYAnioYModulo(
                                bpProyectoInversionDTO.getIdProyInversion(),
                                idLsEstadoIncCerrada.getIdArgumento(),
                                Long.parseLong(peticion.getFecha()),
                                momentosABuscarInconsistencias
                        );*/
                        if (!listaPaInconsistenciaGenerica.isEmpty()) {
                            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                            respuesta.setMsgRespuesta(
                                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PLAN_ACCION_CON_INCONSISTENCIAS,
                                            PaqueteMensajeEnum.MENSAJES, null));

                            return respuesta;
                        }
                    }

                    SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                    Date fechaSistema = new Date();
                    respuesta.setFecha(date.format(fechaSistema));
                    respuesta = sessionFacadePA.registrarPaAfsPlanApertura(respuesta);

                    if (peticion.getGenericoProyectosInversion() != null) {
                        PaAfsPlanificacionDTO planificacionDTO = sessionFacadePA.consultarTodosPlanificacionPorIdPlanificacion(respuesta.getIdPlanificacion());
                        ReglaNegocioLsDTO reglaEtapa = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(peticion.getTipoPlanAccion());
                        List<BpProyectoInversionDTO> listaProyectos = objectMapper.convertValue(peticion.getGenericoProyectosInversion().getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO);
                        List<Long> idProyectosInversion = listaProyectos.stream().map(BpProyectoInversionDTO::getIdProyInversion).collect(Collectors.toList());
                        for (Long idProyectoInversion : idProyectosInversion) {
                            //Realiza la copia de las tablas de PA cuando se cierra la planificación de la entidad
                            sessionFacadePA.copiarHistoricoTablasPA(
                                    respuesta.getIdApertura(), reglaEtapa.getValor(), idProyectoInversion,
                                    planificacionDTO.getIdPlanDesarrollo(), peticion.getCodigoEntidad(), planificacionDTO.getVigencia());
                        }
                    }

                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_PLAN_ACCION_CERRADO_CON_EXITO, PaqueteMensajeEnum.MENSAJES, null));

                    return respuesta;
                } else if (peticion.getEstado() == 1) {
                    sessionFacadePA.restaurarInconsistenciasPorPDDYEntidad(respuesta.getIdPlanDesarrollo(), respuesta.getCodigoEntidad(), respuesta.getVigenciaPlanificacion());
                    respuesta = sessionFacadePA.registrarPaAfsPlanApertura(respuesta);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_PLAN_ACCION_ABIERTO_CON_EXITO, PaqueteMensajeEnum.MENSAJES, null));

                    return respuesta;
                }
            }
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_CREAR_PA_CRP_ACTIVIDAD_SEG_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));

            return respuesta;
        } else {
            PaAfsPlanAperturaDTO respuesta = new PaAfsPlanAperturaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES, null));

            return respuesta;
        }

    }

    /**
     * Metodo que permite setiar al proyecto de inversion la sumatoria de la
     * apropiacion y la reservas segun los registros existente en informacion
     * presupuestal filtrados por codigo entidad, identificador de plan de
     * desarrollo y el año. Si encuentra informacion los campos correspondientes
     * tendran el valor de la sumatoria pero si no encuentra resultados los campos
     * tendran null
     *
     * @param codigoEntidad codigo entidad a filtrar
     * @param idPdd         Id plan desarrollo distrital a filtrar
     * @param vigencia      vigencia a filtrar
     * @return un bigdecimal con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    private BigDecimal setReservasDeInformacionPresupuestalParaEntidadAL(String codigoEntidad, Long idPdd, Long vigencia) throws SpddExceptions {
        InformacionPresupuestalDTO infoPresupuestalDTO = new InformacionPresupuestalDTO();
        infoPresupuestalDTO.setCodigoDistrital(codigoEntidad);
        infoPresupuestalDTO.setIdPlanDesarrollo(idPdd);
        infoPresupuestalDTO.setYear(vigencia);
        infoPresupuestalDTO.setColumnaOrdenar("mes");
        infoPresupuestalDTO.setTipoOrden("desc");

        GenericoDTO genericoInformacionPresupuestal = sessionFacadeAFS.consultarInformacionPresupuestalPorFiltro(infoPresupuestalDTO);

        if (!genericoInformacionPresupuestal.getLstObjectsDTO().isEmpty()) {
            BigDecimal totalEntidadALReservas = new BigDecimal(0);
            List<Long> codigosProyecto = new ArrayList<>();

            TypeReference<List<InformacionPresupuestalDTO>> typeInformacionPresupuestalDTO = new TypeReference<List<InformacionPresupuestalDTO>>() {
            };
            List<InformacionPresupuestalDTO> listaInformacionPresupuestalDTO = objectMapper.convertValue(genericoInformacionPresupuestal.getLstObjectsDTO(), typeInformacionPresupuestalDTO);

            for (InformacionPresupuestalDTO informacionPresupuestalDTOAux : listaInformacionPresupuestalDTO) {
                if (informacionPresupuestalDTOAux.getApropiacionReserva() != null
                        && !codigosProyecto.contains(informacionPresupuestalDTOAux.getCodigoProyecto())) {
                    totalEntidadALReservas = totalEntidadALReservas.add(informacionPresupuestalDTOAux.getApropiacionReserva());
                    codigosProyecto.add(informacionPresupuestalDTOAux.getCodigoProyecto());
                }

            }
            return totalEntidadALReservas;
        }
        return null;
    }

    /**
     * Método que realiza la validación de la planificación vigente para saber si está en los tiempos de ingreso al módulo
     *
     * @param peticion petición a analizar
     * @return true si es válido, false si no es válido
     * @throws SpddExceptions excepcion de BD
     */
    private boolean validarFechaPlanAccion(PaProyInvAsociadoDTO peticion) throws SpddExceptions {
        boolean esValido = false;
        ReglaNegocioLsDTO tipoPlanAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(peticion.getTipoPlanAccion());
        GenericoDTO genericoDTO = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(peticion.getIdPlanDesarrollo(), tipoPlanAccion.getValor());
        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
            for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(peticion.getCodigoEntidad(), planificacionDTO.getIdPlanificacion());
                if (paAfsPlanAperturaDTO.getIdPlanificacion() != null) {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);
                    ZonedDateTime fechaFin2;
                    ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                    if (peticion.getRolusuario() != null && peticion.getRolusuario().equals(NHSPDDConstantes.ROL_PROFESIONAL_SPDD)) {
                        fechaFin2 = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                    } else {
                        fechaFin2 = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
                    }
                    ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);
                    if (fechaFin2.isAfter(zonedDateTime)) {
                        esValido = true;
                    }
                }
            }
        }

        return esValido;
    }

    /**
     * Metodo que permite obtener el id de la actividad
     *
     * @param listaPaCronogramaTareaActDto lista de cronograma de tareas a obtener actividad
     * @return ID obtenido
     */
    private Long obtenerIdActividad(List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto) {
        Long id = null;
        for (PaCronogramaTareaActividadDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            id = paCronogramaTareaActDto.getIdActividad();
        }
        return id;
    }

    @Override
    public GenericoDTO consultarAsociacionesUbicacionPorId(Long idPaUbicacion) throws SpddExceptions {
        PaActUbicacionDTO ubicacionDTO = new PaActUbicacionDTO();
        ubicacionDTO.setTieneTemasTransversales(!sessionFacadePA.consultarTodosPaActUbiTransvPorIdUbicacion(idPaUbicacion).getLstObjectsDTO().isEmpty());
        ubicacionDTO.setTieneEquipamento(!sessionFacadePA.obtenerTodosPaActUbiEquipamentoPorIdUbicacion(idPaUbicacion).getLstObjectsDTO().isEmpty());
        ubicacionDTO.setTienePoliticaPublica(!sessionFacadePA.obtenerTodosPaActUbiPoliticaPorIdUbicacion(idPaUbicacion).getLstObjectsDTO().isEmpty());
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbicacionDTO> lista = new ArrayList<>();
        lista.add(ubicacionDTO);
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }
}
