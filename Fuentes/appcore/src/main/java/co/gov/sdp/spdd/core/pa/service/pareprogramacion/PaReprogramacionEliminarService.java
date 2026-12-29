package co.gov.sdp.spdd.core.pa.service.pareprogramacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.pa.iservice.pareprogramacion.IPAReprogramacionEliminarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo PA
 * capitulo de reprogramacion. Permite que el controlador pueda utilizar los
 * servicios de eliminar
 *
 * @author eleal@sumset.com
 * @version 1.0 13/01/2021
 */
@Service
public class PaReprogramacionEliminarService extends TipoReferenciaConversion
        implements IPAReprogramacionEliminarService {

    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Override
    public PaActUbiEtarioDTO eliminarPaActUbiEtarioReprogramacion(Long idUbiEtario, Long idProyInv, String tipoPlanAccion)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        proyecto.setTipoPlanAccion(tipoPlanAccion);
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            PaActUbiEtarioDTO respuesta = sessionFacadePA.obtenerGrupoEtarioUbicacion(idUbiEtario);

            if (respuesta.getIdUbiEtario() != null) {
                PaActUbiSegPobDTO paActUbiSegPobDTOPeticion = new PaActUbiSegPobDTO();
                paActUbiSegPobDTOPeticion.setIdUbiEtario(idUbiEtario);
                GenericoDTO genericoPaActUbiSegPob = sessionFacadePA
                        .consultarTodosPaActUbiSegPobPorFiltro(paActUbiSegPobDTOPeticion);
                GenericoDTO genericoAnuaPoblacion = sessionFacadePA.obtenerPaActUbiEtarioAnualPorIdUbiEtario(idUbiEtario);
                GenericoDTO genericoAnuaGrupo = sessionFacadePA.obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtario(idUbiEtario);
                if (genericoPaActUbiSegPob.getLstObjectsDTO().isEmpty()) {
                    if (genericoAnuaGrupo.getLstObjectsDTO().isEmpty()
                            && genericoAnuaPoblacion.getLstObjectsDTO().isEmpty()) {
                        sessionFacadePA.eliminarPaActUbiEtario(idUbiEtario);
                        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_ETARIO_CORRECTAMENTE,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);


                        //3 Mayo
                        auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                                NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_ETARIO);
                    } else {
                        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                NHSPDDConstantes.MENSAJE_RELACIONES_EN_BD, PaqueteMensajeEnum.MENSAJES,
                                respuesta.getLenguaje(), null);
                    }

                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_ETARIO_INCORRECTAMENTE_CON_SEGUIMIENTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

                }
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }
            return respuesta;
        } else {
            PaActUbiEtarioDTO respuesta = new PaActUbiEtarioDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION,
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

            return respuesta;
        }

    }

    @Override
    public RespuestaDTO eliminarPaIndicadorAnualizarReprogramacion(Long idPaIndicador, Long idPlanDesarrollo, String codEntidad, String tipoPlanAccion)
            throws SpddExceptions, JsonProcessingException {
        RespuestaDTO respuesta = new RespuestaDTO();
        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        proyecto.setIdPlanDesarrollo(idPlanDesarrollo);
        proyecto.setCodigoEntidad(codEntidad);
        proyecto.setTipoPlanAccion(tipoPlanAccion);
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            GenericoDTO listaPaIndicadorSeg = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIdPaIndicador(idPaIndicador);
            List<PaIndSeguimientoDTO> listaPaIndSeguimiento = objectMapper
                    .convertValue(listaPaIndicadorSeg.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);
            if (!listaPaIndSeguimiento.isEmpty()) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_ETARIO_INCORRECTAMENTE_CON_SEGUIMIENTO,
                        PaqueteMensajeEnum.MENSAJES, ""));
                return respuesta;
            }
            GenericoDTO listaAux = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(idPaIndicador);
            List<PaIndicadorAnualizaDTO> listaTransformada = objectMapper.convertValue(listaAux.getLstObjectsDTO(),
                    typeReferenceListPaIndicadorAnualizaDTO);
            if (!listaTransformada.isEmpty()) {
                for (PaIndicadorAnualizaDTO elemento : listaTransformada) {
                    sessionFacadePA.eliminarPaIndicadorAnualiza(elemento.getIdAnualizaInd());
                    //3 mayo
                    auditoria.crearAuditoria(elemento.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                            NHSPDDConstantes.EVENTO_PA_ELIM_IND_ANUA_X_IDPAIND);
                }
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PA_INDICADOR_ANUALIZA_CORRECTAMENTE,
                                PaqueteMensajeEnum.MENSAJES, null));
            } else {
                respuesta = new RespuestaDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta = new RespuestaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PaActividadAsociadaDTO eliminarPaActividadAsociadaReprogramacion(Long idPaActividad) throws SpddExceptions {

        return null;
    }

    @Override
    public PaActUbiDesagregacionDTO eliminarPaActUbiDesagregacionReprogramacion(Long idDesagrega, Long idPaUbicacion)
            throws SpddExceptions, JsonProcessingException {
        PaActUbiDesagregacionDTO respuesta = sessionFacadePA.consultarPaActUbiDesagregacion(idDesagrega);
        PaActUbiDesagregacionDTO original = SerializationUtils.clone(respuesta);
        if (!appCoreUtil.consultarRegistrosDeSeguimientoUbicacion(idPaUbicacion)) {

            if (respuesta != null) {

                sessionFacadePA.eliminarPaActUbiDesagregacion(idDesagrega);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_INFORMACION_PRESUPUESTAL_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));

                //3 Mayo
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                        NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_DESAGREGADA);

            } else {
                respuesta = new PaActUbiDesagregacionDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta = new PaActUbiDesagregacionDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_ETARIO_INCORRECTAMENTE_CON_SEGUIMIENTO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PaActUbiEtarioAnualDTO eliminarAnualizacionGrupoEtarioReprogramacion(PaActUbiEtarioAnualDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaActUbiEtarioAnualDTO respuesta = new PaActUbiEtarioAnualDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            PaActUbiEtarioAnualDTO paActUbiEtarioAnual = new PaActUbiEtarioAnualDTO();
            if (peticion.getIdEtAnual1() != null) {
                paActUbiEtarioAnual = sessionFacadePA.obtenerPaActUbiEtarioAnualPorId(peticion.getIdEtAnual1());
            } else if (peticion.getIdEtAnual2() != null) {
                paActUbiEtarioAnual = sessionFacadePA.obtenerPaActUbiEtarioAnualPorId(peticion.getIdEtAnual2());
            } else if (peticion.getIdEtAnual3() != null) {
                paActUbiEtarioAnual = sessionFacadePA.obtenerPaActUbiEtarioAnualPorId(peticion.getIdEtAnual3());
            } else if (peticion.getIdEtAnual4() != null) {
                paActUbiEtarioAnual = sessionFacadePA.obtenerPaActUbiEtarioAnualPorId(peticion.getIdEtAnual4());
            } else if (peticion.getIdEtAnual5() != null) {
                paActUbiEtarioAnual = sessionFacadePA.obtenerPaActUbiEtarioAnualPorId(peticion.getIdEtAnual5());
            }

            if (!appCoreUtil.tieneRegistrosDeSeguimientoUbicacionPoblacion(paActUbiEtarioAnual.getIdUbiEtario())) {
                if (peticion.getIdEtAnual1() != null) {
                    paActUbiEtarioAnual = sessionFacadePA.obtenerPaActUbiEtarioAnualPorId(peticion.getIdEtAnual1());
                    if (paActUbiEtarioAnual != null)
                        sessionFacadePA.eliminarPaActUbiEtarioAnualPorId(peticion.getIdEtAnual1());
                    //3 Mayo
                    auditoria.crearAuditoria(paActUbiEtarioAnual.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                            NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_ETARIO_ANUAL);
                }

                if (peticion.getIdEtAnual2() != null) {
                    paActUbiEtarioAnual = sessionFacadePA.obtenerPaActUbiEtarioAnualPorId(peticion.getIdEtAnual2());
                    if (paActUbiEtarioAnual != null)
                        sessionFacadePA.eliminarPaActUbiEtarioAnualPorId(peticion.getIdEtAnual2());
                    //3 Mayo
                    auditoria.crearAuditoria(paActUbiEtarioAnual.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                            NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_ETARIO_ANUAL);
                }

                if (peticion.getIdEtAnual3() != null) {
                    paActUbiEtarioAnual = sessionFacadePA.obtenerPaActUbiEtarioAnualPorId(peticion.getIdEtAnual3());
                    if (paActUbiEtarioAnual != null)
                        sessionFacadePA.eliminarPaActUbiEtarioAnualPorId(peticion.getIdEtAnual3());
                    //3 Mayo
                    auditoria.crearAuditoria(paActUbiEtarioAnual.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                            NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_ETARIO_ANUAL);
                }

                if (peticion.getIdEtAnual4() != null) {
                    paActUbiEtarioAnual = sessionFacadePA.obtenerPaActUbiEtarioAnualPorId(peticion.getIdEtAnual4());
                    if (paActUbiEtarioAnual != null)
                        sessionFacadePA.eliminarPaActUbiEtarioAnualPorId(peticion.getIdEtAnual4());
                    //3 Mayo
                    auditoria.crearAuditoria(paActUbiEtarioAnual.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                            NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_ETARIO_ANUAL);
                }

                if (peticion.getIdEtAnual5() != null) {
                    paActUbiEtarioAnual = sessionFacadePA.obtenerPaActUbiEtarioAnualPorId(peticion.getIdEtAnual5());
                    if (paActUbiEtarioAnual != null)
                        sessionFacadePA.eliminarPaActUbiEtarioAnualPorId(peticion.getIdEtAnual5());
                    //3 Mayo
                    auditoria.crearAuditoria(paActUbiEtarioAnual.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                            NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_ETARIO_ANUAL);
                }

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_POL_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));


            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_ETARIO_INCORRECTAMENTE_CON_SEGUIMIENTO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;

    }

    @Override
    public PaActUbiEtarioGrupoDTO eliminarGSCSPoblacionReprogramacion(PaActUbiEtarioGrupoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaActUbiEtarioGrupoDTO respuesta = new PaActUbiEtarioGrupoDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            List<PaActUbiSegCondDTO> listaSeguimientoGSCS = sessionFacadePA.consultarTodosPaActUbiSegCondPorIdEtGrupo(peticion.getIdEtGrupo());
            if (listaSeguimientoGSCS == null || listaSeguimientoGSCS.isEmpty()) {
                GenericoDTO listaPaActUbiEtGrAnualGenerica = sessionFacadePA
                        .obtenerTodosPaActUbiEtGrAnualPorIdEtGrupo(peticion.getIdEtGrupo());

                if (listaPaActUbiEtGrAnualGenerica == null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_RELACIONES_EN_BD,
                            PaqueteMensajeEnum.MENSAJES, null));
                    return respuesta;
                }

                List<PaActUbiEtGrAnualDTO> listaPaActUbiEtGrAnualDTO = objectMapper.convertValue(
                        listaPaActUbiEtGrAnualGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiEtGrAnualDTO);

                for (int i = 0; i < listaPaActUbiEtGrAnualDTO.size(); i++) {
                    sessionFacadePA.eliminarPaActUbiEtGrAnual(listaPaActUbiEtGrAnualDTO.get(i).getIdUbiGrAnual());
                }

                sessionFacadePA.eliminarPaActUbiEtarioGrupo(peticion.getIdEtGrupo());

                // Se invoca proceso que carga información que debe ser visualizado en el VC.
                // 20220205 - Richard Costa - Req. Actualización del VC.
                sessionFacadePA.adicionarAvanceRecursoProyVC(peticion.getIdPaUbicacion());

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_POL_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

                //3 Mayo
                auditoria.crearAuditoria(peticion.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                        NHSPDDConstantes.EVENTO_PA_ELIM_GSCSPOBLACION);
            } else {

                if(!peticion.getEsAdmin()){
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_ETARIO_INCORRECTAMENTE_CON_SEGUIMIENTO,
                            PaqueteMensajeEnum.MENSAJES, null));
                } else {

                    GenericoDTO listaPaActUbiEtGrAnualGenerica = sessionFacadePA
                            .obtenerTodosPaActUbiEtGrAnualPorIdEtGrupo(peticion.getIdEtGrupo());

                    List<PaActUbiEtGrAnualDTO> listaPaActUbiEtGrAnualDTO = Collections.emptyList();

                    if (listaPaActUbiEtGrAnualGenerica != null && listaPaActUbiEtGrAnualGenerica.getLstObjectsDTO() != null) {
                            listaPaActUbiEtGrAnualDTO = objectMapper.convertValue(
                                listaPaActUbiEtGrAnualGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiEtGrAnualDTO);
                    }

                   // Eliminar seguimiento
                   for (int i = 0; i < listaSeguimientoGSCS.size(); i++) {
                        sessionFacadePA.eliminarPaActUbiSegCond(listaSeguimientoGSCS.get(i).getIdSegCond());
                   }

                    // Eliminar registros anuales
                    for (int i = 0; i < listaPaActUbiEtGrAnualDTO.size(); i++) {
                        sessionFacadePA.eliminarPaActUbiEtGrAnual(listaPaActUbiEtGrAnualDTO.get(i).getIdUbiGrAnual());
                    }

                    // Eliminar grupo etario
                    sessionFacadePA.eliminarPaActUbiEtarioGrupo(peticion.getIdEtGrupo());

                    auditoria.crearAuditoria(peticion.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                            NHSPDDConstantes.EVENTO_PA_ELIM_GSCSPOBLACION);

                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_POL_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
                }
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PaActUbiTransvDTO eliminarPaActUbiTransv(Long idUbiTransv, Long idPaUbicacion, Long idProyInv, String idPlanAccion, Long planificacionActual)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        proyecto.setTipoPlanAccion(idPlanAccion);
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            PaActUbiTransvDTO respuesta = sessionFacadePA.consultarPaActUbiTransvPorIdUbicacion(idUbiTransv);
            PaActUbiTransvDTO original = SerializationUtils.clone(respuesta);
            if (!appCoreUtil.consultarRegistrosDeSeguimientoUbicacion(idPaUbicacion)
                    || (respuesta.getVersionOrigen() != null && respuesta.getVersionOrigen().equals(planificacionActual))) {
                if (respuesta.getIdUbiTransv() != null) {
                    sessionFacadePA.eliminarPaActUbiTransv(idUbiTransv);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_TEMA_TRANSVERSAL_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, null));

                    //3 Mayo
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                            NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_TRANSV);

                } else {
                    respuesta = new PaActUbiTransvDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                            PaqueteMensajeEnum.MENSAJES, null));
                }
            } else {
                respuesta = new PaActUbiTransvDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_ETARIO_INCORRECTAMENTE_CON_SEGUIMIENTO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
            return respuesta;
        } else {
            PaActUbiTransvDTO respuesta = new PaActUbiTransvDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));

            return respuesta;
        }


    }

    @Override
    public PaActUbiPotObraDTO eliminarPaActUbiPotObraRepo(Long idUbiObra, Long idPaUbicacion, Long idProyInv, String idPlanAccion, Long planificacionActual)
            throws SpddExceptions, JsonProcessingException {
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        proyecto.setTipoPlanAccion(idPlanAccion);
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            PaActUbiPotObraDTO respuesta = sessionFacadePA.obtenerPaActUbiPotObraPorId(idUbiObra);
            PaActUbiPotObraDTO original = SerializationUtils.clone(respuesta);
            if (!appCoreUtil.consultarSeguimientoAnualizacionUbicacion(idPaUbicacion)
                    || (respuesta.getVersionOrigen() != null && respuesta.getVersionOrigen().equals(planificacionActual))) {
                if (respuesta.getIdUbiObra() != null) {
                    PaActUbiPotObraInstrDTO auxConsulta = new PaActUbiPotObraInstrDTO();
                    auxConsulta.setIdUbiObra(idUbiObra);
                    GenericoDTO consultaRelaciones = sessionFacadePA.obtenerTodosPaActUbiPotObraInstrFiltrado(auxConsulta);
                    if (consultaRelaciones.getLstObjectsDTO() == null
                            || consultaRelaciones.getLstObjectsDTO().isEmpty()) {
                        sessionFacadePA.eliminarPaActUbiPotObraRepo(idUbiObra);
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_POL_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                                null));

                        //3 Mayo
                        auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                                NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_POT_OBRA_REPO);

                    } else {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_RELACIONES_EN_BD,
                                PaqueteMensajeEnum.MENSAJES, null));
                    }
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                            PaqueteMensajeEnum.MENSAJES, null));
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_ETARIO_INCORRECTAMENTE_CON_SEGUIMIENTO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }

            return respuesta;
        } else {
            PaActUbiPotObraDTO respuesta = new PaActUbiPotObraDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));

            return respuesta;
        }


    }

    @Override
    public PaActUbiPotObraInstrDTO eliminarPaActUbiPotObraInstr(Long idPotInstr, Long idPaUbicacion, Long idProyInv, String idPlanAccion, Long planificacionActual)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        proyecto.setTipoPlanAccion(idPlanAccion);
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            PaActUbiPotObraInstrDTO respuesta = sessionFacadePA.obtenerPaActUbiPotObraInstrPorId(idPotInstr);
            PaActUbiPotObraInstrDTO original = SerializationUtils.clone(respuesta);
            if (!appCoreUtil.consultarRegistrosDeSeguimientoUbicacion(idPaUbicacion)
                    || (respuesta.getVersionOrigen() != null && respuesta.getVersionOrigen().equals(planificacionActual))) {

                if (respuesta.getIdPotInstr() != null) {
                    sessionFacadePA.eliminarPaActUbiPotObraInstr(idPotInstr);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ELIMINAR_POT_INSTRUMENTO_EXITOSO, PaqueteMensajeEnum.MENSAJES, null));

                    //3 Mayo
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                            NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_POT_OBRA_INST);

                } else {
                    respuesta = new PaActUbiPotObraInstrDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                            PaqueteMensajeEnum.MENSAJES, null));
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_ETARIO_INCORRECTAMENTE_CON_SEGUIMIENTO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }

            return respuesta;
        } else {
            PaActUbiPotObraInstrDTO respuesta = new PaActUbiPotObraInstrDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));

            return respuesta;
        }

    }

    @Override
    public PaActUbiPoliticaDTO eliminarPaActUbiPolitica(Long idPaActUbiPolitica, Long idPaUbicacion, Long idProyInv, String idTipoPlanAccion, Long planificacionActual)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        proyecto.setTipoPlanAccion(idTipoPlanAccion);
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            PaActUbiPoliticaDTO respuesta = sessionFacadePA.obtenerPaActUbiPolitica(idPaActUbiPolitica);
            PaActUbiPoliticaDTO original = SerializationUtils.clone(respuesta);
            if (!appCoreUtil.consultarRegistrosDeSeguimientoUbicacion(idPaUbicacion)
                    || (respuesta.getVersionOrigen() != null && respuesta.getVersionOrigen().equals(planificacionActual))) {

                if (respuesta.getIdUbiPol() != null) {
                    sessionFacadePA.eliminarPaActUbiPolitica(idPaActUbiPolitica);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_POL_CORRECTAMENTE,
                                    PaqueteMensajeEnum.MENSAJES, null));

                    //3 Mayo
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                            NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_POLITICA);

                } else {
                    respuesta = new PaActUbiPoliticaDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                            PaqueteMensajeEnum.MENSAJES, null));
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_ETARIO_INCORRECTAMENTE_CON_SEGUIMIENTO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
            return respuesta;
        } else {
            PaActUbiPoliticaDTO respuesta = new PaActUbiPoliticaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));

            return respuesta;
        }


    }

    @Override
    public PaActUbiEquipamentoDTO eliminarPaActUbiEquipamento(Long idUbiEquip, Long idPaUbicacion, Long idProyInv, String idPlanAccion, Long planificacionActual)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        proyecto.setTipoPlanAccion(idPlanAccion);
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            PaActUbiEquipamentoDTO respuesta = sessionFacadePA.obtenerPaActUbiEquipamentoPorId(idUbiEquip);
            PaActUbiEquipamentoDTO original = SerializationUtils.clone(respuesta);

            if (!appCoreUtil.consultarRegistrosDeSeguimientoUbicacion(idPaUbicacion)
                    || (respuesta.getVersionOrigen() != null && respuesta.getVersionOrigen().equals(planificacionActual))) {
                if (respuesta.getIdUbiEquip() != null) {
                    sessionFacadePA.eliminarPaActUbiEquipamento(idUbiEquip);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_TEMA_TRANSVERSAL_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, null));

                    //3 Mayo
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                            NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_EQUIPAMENTO);

                } else {

                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                            PaqueteMensajeEnum.MENSAJES, null));
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_ETARIO_INCORRECTAMENTE_CON_SEGUIMIENTO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
            return respuesta;
        } else {
            PaActUbiEquipamentoDTO respuesta = new PaActUbiEquipamentoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));

            return respuesta;
        }

    }

    @Override
    public PaCronogramaTareaDTO eliminarCronogramaTarea(Long id, Long idProyInv, String idPlanaccion) throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        proyecto.setTipoPlanAccion(idPlanaccion);
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            PaCronogramaTareaDTO respuesta = sessionFacadePA.consultarCronogramaTareaPorId(id);
            PaCronogramaTareaDTO original = SerializationUtils.clone(respuesta);
            if (respuesta != null && respuesta.getIdTarea() != null) {
                List<PaCronogramaTareaActividadDTO> listaCronogramaTareaAct = sessionFacadePA
                        .consultarCronogramaTareaActividadPorTarea(id);
                GenericoDTO listaTareaSeg = sessionFacadePA.obtenerTodosPaTareaSegPorIdTareaParaEliminar(id);

                if (listaTareaSeg != null && !listaTareaSeg.getLstObjectsDTO().isEmpty()) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_ELIMINAR_CRONOGRAMA_TAREA_POR_SEGUIMIENTO, PaqueteMensajeEnum.ERRORES, null));

                    //3 Mayo
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                            NHSPDDConstantes.EVENTO_PA_ELIM_CRONO_TAREA);
                } else {
                    for (PaCronogramaTareaActividadDTO paCronogramaTareaActividadDTO : listaCronogramaTareaAct) {
                        sessionFacadePA.eliminarCronogramaTareaAct(paCronogramaTareaActividadDTO.getIdPaTareaActividad());
                    }
                    GenericoDTO listaProgramaGenerico = sessionFacadePA.consultarTodosPaCronogramaProgramaPorIdTarea(id);
                    List<PaCronogramaProgramaDTO> listaPrograma = objectMapper.convertValue(listaProgramaGenerico.getLstObjectsDTO(),
                            typeReferenceListPaCronogramaProgramaDTO);
                    for (PaCronogramaProgramaDTO paCronogramaProgramaDTO : listaPrograma) {
                        sessionFacadePA.eliminarPaCronogramaProgramaPorId(paCronogramaProgramaDTO.getIdProgramacion());
                    }
                    sessionFacadePA.eliminarCronogramaTarea(id);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ELIMINAR_CRONOGRAMA_TAREA, PaqueteMensajeEnum.MENSAJES, null));

                    //3 Mayo
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                            NHSPDDConstantes.EVENTO_PA_ELIM_CRONO_TAREA);
                }
            } else {
                respuesta = new PaCronogramaTareaDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ERROR_ELIMINAR_CRONOGRAMA_TAREA, PaqueteMensajeEnum.ERRORES, null));
                //3 Mayo
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                        NHSPDDConstantes.EVENTO_PA_ELIM_CRONO_TAREA);
            }
            return respuesta;
        } else {
            PaCronogramaTareaDTO respuesta = new PaCronogramaTareaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES, null));

            return respuesta;
        }

    }

    @Override
    public PaActUbiTransvDTO eliminarTodosTemasTransversalesPorUbicacion(Long idUbicacion, Long idProyInv, String idPlanAccion) throws SpddExceptions {
        PaActUbiTransvDTO respuesta = new PaActUbiTransvDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        proyecto.setTipoPlanAccion(idPlanAccion);
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            if (!appCoreUtil.consultarRegistrosDeSeguimientoUbicacion(idUbicacion)) {
                sessionFacadePA.eliminarTodosTemasTransversalesPorUbicacion(idUbicacion);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_INICIATIVA_CIUDADANA_TODOS,
                        PaqueteMensajeEnum.MENSAJES, null));
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_ETARIO_INCORRECTAMENTE_CON_SEGUIMIENTO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));
        }


        return respuesta;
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
                    ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);
                    ZonedDateTime fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
                    ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);
                    if (fechaFin.isAfter(zonedDateTime)) {
                        esValido = true;
                    }
                }
            }
        }

        return esValido;
    }

}
