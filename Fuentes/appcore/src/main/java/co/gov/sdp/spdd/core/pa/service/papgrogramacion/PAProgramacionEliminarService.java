package co.gov.sdp.spdd.core.pa.service.papgrogramacion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvMpIndDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionEliminarService;
import co.gov.sdp.spdd.data.model.pa.PaActUbiDesagregaAnua;
import co.gov.sdp.spdd.data.model.pa.PaActUbiSegMag;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase contiene los metodos y servicio para la eliminacion de Programacion PA
 *
 * @author Nicolas Zuluaga
 * @version 1.0 14/08/2020
 */
@Service
public class PAProgramacionEliminarService extends TipoReferenciaConversion implements IPAProgramacionEliminarService {

    /**
     * Inyeccion del SessionFacade del modulo IP
     */
    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    MetodosRest<Boolean> eliminacionArgis;

    @Override
    public PaActividadAsociadaDTO eliminarPaActividadaAsociada(PaActividadAsociadaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaActividadAsociadaDTO respuesta = sessionFacadePA
                .consultarPaActividadAsociadaPorIdPaActividad(peticion.getIdPaActividad());
        PaActividadAsociadaDTO original = SerializationUtils.clone(respuesta);
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInvPa());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            if (respuesta != null) {
                GenericoDTO respuestaUbicacionDTO = sessionFacadePA
                        .consultarTodosPaActUbicacionPorIdPaActividad(peticion.getIdPaActividad());

                if (!respuestaUbicacionDTO.getLstObjectsDTO().isEmpty()) {
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_REGISTRO_QUE_DESEA_ELIMINAR_CONTIENE_INFORMACION_PUNTOS_UBICACION,
                            PaqueteMensajeEnum.MENSAJES, null));
                } else {
                    List<PaPOAIVActividadDTO> actividadesPOAIValidadas = sessionFacadePA.obtenerTodosPaPOAIVActividadValidadoPorIdPaActividad(peticion.getIdPaActividad());
                    if (actividadesPOAIValidadas != null && !actividadesPOAIValidadas.isEmpty()) {
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_REGISTRO_QUE_DESEA_ELIMINAR_CONTIENE_POAI_VALIDADO,
                                PaqueteMensajeEnum.MENSAJES, null));
                    } else {
                        sessionFacadePA.eliminarPaPOAIVActividadPorIdPaActividad(peticion.getIdPaActividad());
                        sessionFacadePA.eliminarPaPOAIVActividadPorIdPaActividadHis(peticion.getIdPaActividad());
                        proyecto.setSumPond(proyecto.getSumPond() - respuesta.getPonderacion());
                        sessionFacadePA.guardarPaProyInvAsociado(proyecto);
                        respuesta.setSumPonderacion(proyecto.getSumPond());
                        sessionFacadePA.eliminarPaActividadAsociada(peticion.getIdPaActividad());
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_ELIMINAR_REGISTRO_PA_ACTIVIDAD_ASOCIADA_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, null));

                        //25 Abril
                        auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                                NHSPDDConstantes.EVENTO_PA_ELIM_ACTIVIDAD_ASOCIADA);
                    }
                }

            } else {
                respuesta = new PaActividadAsociadaDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, null));

            }
        } else {
            respuesta = new PaActividadAsociadaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PaActUbiDesagregaAnuaDTO eliminarPaActUbiDesagregacion(Long idDesagrega, Long idProyInv, String tipoPlanAccion, Long idPlanLocal, Long planificacionActual)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        proyecto.setTipoPlanAccion(tipoPlanAccion);
        boolean guardarFechaValido = validarFechaPlanAccion(proyecto);
        if (guardarFechaValido) {
            PaActUbiDesagregaAnuaDTO respuesta = sessionFacadePA.consultarPaActUbiDesagregaAnuaPorId(idDesagrega);
            PaActUbiDesagregaAnuaDTO original = SerializationUtils.clone(respuesta);
            if (respuesta != null && respuesta.getIdDesagrega() != null) {
                GenericoDTO listaPaActUbiDesagregacionGenerica = sessionFacadePA
                        .obtenerTodosPaActUbiDesagregacionPorIdDesagrega(respuesta.getIdDesagrega());
                List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion = objectMapper.convertValue(
                        listaPaActUbiDesagregacionGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregacionDTO);
                List<PaActUbiSegMagDTO> listaSegMagDTO = sessionFacadePA.obtenerSeguimientoPorIdPaUbicacionyVigencia(respuesta.getIdPaUbicacion(), respuesta.getVigencia());
                if (listaSegMagDTO != null && !listaSegMagDTO.isEmpty()) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_INFORMACION_DESAGREGACION_CON_SEGUIMIENTO,
                                    PaqueteMensajeEnum.MENSAJES, null));
                    return respuesta;
                }
                List<PaPOAIVUbicacionDTO> listaUbicacionesPOAI = sessionFacadePA.obtenerPoaiVUbicacionValidadoPorIdPaUbicacionYVigencia(respuesta.getIdPaUbicacion(),respuesta.getVigencia(), planificacionActual);
                if(listaUbicacionesPOAI != null && !listaUbicacionesPOAI.isEmpty()){
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_POAI_VALIDADO_NO_EDITAR_RECURSOS,
                            PaqueteMensajeEnum.MENSAJES, null));
                    return respuesta;
                }
                for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
                    sessionFacadePA.eliminarPaActUbiDesagregacionPorId(paActUbiDesagregacionDTO.getIdDesagregaAnua());
                }
                sessionFacadePA.eliminarPaActUbiDesagregaAnuaPorId(respuesta.getIdDesagrega());
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_INFORMACION_PRESUPUESTAL_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, null));
                //25 Abril
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                        NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_DESAGREGADA);
            } else {
                respuesta = new PaActUbiDesagregaAnuaDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, null));
                return respuesta;
            }
            BpProyectoInversionDTO proyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(idProyInv);

            EntidadDTO entidadDTO = sessionFacadeAFS.consultarEntidad(proyectoInversionDTO.getCodigoEntidad());

            ReglaNegocioLsDTO reglaNegocioAlcaldia = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
            if (reglaNegocioAlcaldia.getValor().equals(entidadDTO.getIdLsClasificacion())) {
                ParametroGeneralDTO reglaAnioVigente = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
                PaActUbicacionDTO ubicacionDTO = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(respuesta.getIdPaUbicacion());
                PaActividadAsociadaDTO actividadAsociadaDTO = sessionFacadePA.consultarPaActividadAsociadaPorIdPaActividad(ubicacionDTO.getIdPaActividad());
                BpProyInvMpIndDTO bpProyInvMpIndDTO = sessionFacadeBP.consultarBpProyInvMpIndPorId(actividadAsociadaDTO.getIdProyInvInd());
                PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(idPlanLocal);
                PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTO = sessionFacadeIP.consultarMpIndicadorEntidadPorMetaProdIndYEntidad(
                        bpProyInvMpIndDTO.getIdMetaProdInd(), proyectoInversionDTO.getCodigoEntidad());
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
            return respuesta;
        } else {
            PaActUbiDesagregaAnuaDTO respuesta = new PaActUbiDesagregaAnuaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }

    }

    @Override
    public PaActUbiEtarioDTO eliminarGrupoEtarioUbicacion(Long idUbiEtario)
            throws SpddExceptions, JsonProcessingException {
        PaActUbiEtarioDTO respuesta = sessionFacadePA.obtenerGrupoEtarioUbicacion(idUbiEtario);
        PaActUbiEtarioDTO origiaanl = SerializationUtils.clone(respuesta);
        if (respuesta != null) {
            sessionFacadePA.eliminarPaActUbiDesagregacion(idUbiEtario);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_INFORMACION_PRESUPUESTAL_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));

            //25 Abril
            auditoria.crearAuditoria(origiaanl.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                    NHSPDDConstantes.EVENTO_PA_ELIM_GRUPO_ETARIO_UBI);

        } else {
            respuesta = new PaActUbiEtarioDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PaActUbiEtarioDTO eliminarAnualizacionGrupoEtario(Long id) throws SpddExceptions, JsonProcessingException {
        PaActUbiEtarioDTO respuesta = new PaActUbiEtarioDTO();
        PaActUbiEtarioAnualDTO paActUbiEtarioAnualDTO = sessionFacadePA.consultarGrupoEtarioAnualizacionPorId(id);
        if (paActUbiEtarioAnualDTO != null) {
            sessionFacadePA.eliminarAnualizacionGrupoEtario(paActUbiEtarioAnualDTO.getIdEtAnual());
            //25 Abril
            auditoria.crearAuditoria(paActUbiEtarioAnualDTO.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                    NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_ETARIO_ANUAL);
        }
        return respuesta;
    }

    @Override
    public PaActUbiTransvDTO eliminarPaActUbiTransv(Long idUbiTransv, Long idProyInv) throws SpddExceptions, JsonProcessingException {

        PaActUbiTransvDTO respuesta = sessionFacadePA.consultarPaActUbiTransvPorIdUbicacion(idUbiTransv);
        PaActUbiTransvDTO original = SerializationUtils.clone(respuesta);
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        proyecto.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            if (respuesta.getIdUbiTransv() != null) {
                sessionFacadePA.eliminarPaActUbiTransv(idUbiTransv);

                // Se invoca proceso que carga información que debe ser visualizado en el VC.
                // 20220205 - Richard Costa - Req. Actualización del VC.
                sessionFacadePA.adicionarAvanceRecursoProyVC(idUbiTransv);

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_TEMA_TRANSVERSAL_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

                //25 Abril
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
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PaActUbiPotObraDTO eliminarPaActUbiPotObra(Long idUbicacion) {
        return null;
    }

    @Override
    public RespuestaDTO eliminarPaActUbiEquipamento(Long idUbiEquip, Long idProyInv) throws SpddExceptions, JsonProcessingException {
        RespuestaDTO respuesta = new RespuestaDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        proyecto.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
        boolean fechaValida = validarFechaPlanAccion(proyecto);

        if (fechaValida) {
            PaActUbiEquipamentoDTO auxiliar = sessionFacadePA.obtenerPaActUbiEquipamentoPorId(idUbiEquip);


            if (auxiliar.getIdUbiEquip() != null) {
                sessionFacadePA.eliminarPaActUbiEquipamento(idUbiEquip);

                // Se invoca proceso que carga información que debe ser visualizado en el VC.
                // 20220205 - Richard Costa - Req. Actualización del VC.
                sessionFacadePA.adicionarAvanceRecursoProyVC(idUbiEquip);

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_TEMA_TRANSVERSAL_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

                //28 Abril
                auditoria.crearAuditoria(auxiliar.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                        NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_EQUIPAMENTO);

            } else {
                respuesta = new RespuestaDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PaActUbiPoliticaDTO eliminarPaActUbiPolitica(Long idPaActUbiPolitica, Long idProyInv)
            throws SpddExceptions, JsonProcessingException {
        PaActUbiPoliticaDTO respuesta = sessionFacadePA.obtenerPaActUbiPolitica(idPaActUbiPolitica);
        PaActUbiPoliticaDTO original = SerializationUtils.clone(respuesta);
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        proyecto.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
        boolean fechaValida = validarFechaPlanAccion(proyecto);

        if (fechaValida) {
            if (respuesta.getIdUbiPol() != null) {
                sessionFacadePA.eliminarPaActUbiPolitica(idPaActUbiPolitica);

                // Se invoca proceso que carga información que debe ser visualizado en el VC.
                // 20220205 - Richard Costa - Req. Actualización del VC.
                sessionFacadePA.adicionarAvanceRecursoProyVC(idPaActUbiPolitica);

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_POL_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

                //28 Abril
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                        NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_POLITICA);

            } else {
                respuesta = new PaActUbiPoliticaDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta = new PaActUbiPoliticaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public RespuestaDTO eliminarPaIndicadorAnualizaPorIdPaIndicador(Long idPaIndicador, Long idPlanDesarrollo, String codigoEntidad)
            throws SpddExceptions, JsonProcessingException {
        RespuestaDTO respuesta = new RespuestaDTO();
        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        proyecto.setIdPlanDesarrollo(idPlanDesarrollo);
        proyecto.setCodigoEntidad(codigoEntidad);
        proyecto.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            GenericoDTO listaPaIndSeguimientoGenerica = sessionFacadePA
                    .obtenerTodosPaIndSeguimientoPorIdPaIndicador(idPaIndicador);
            List<PaIndSeguimientoDTO> listaPaIndSeguimiento = objectMapper
                    .convertValue(listaPaIndSeguimientoGenerica.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);
            if (!listaPaIndSeguimiento.isEmpty()) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_ETARIO_INCORRECTAMENTE_CON_SEGUIMIENTO,
                        PaqueteMensajeEnum.MENSAJES, ""));

                return respuesta;
            }
            GenericoDTO listaAuxiliar = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(idPaIndicador);
            List<PaIndicadorAnualizaDTO> lista = objectMapper.convertValue(listaAuxiliar.getLstObjectsDTO(),
                    typeReferenceListPaIndicadorAnualizaDTO);
            if (!lista.isEmpty()) {
                for (PaIndicadorAnualizaDTO paIndicadorAnualizaDTO : lista) {
                    sessionFacadePA.eliminarPaIndicadorAnualiza(paIndicadorAnualizaDTO.getIdAnualizaInd());
                    //28 Abril
                    auditoria.crearAuditoria(paIndicadorAnualizaDTO.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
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
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));
        }


        return respuesta;
    }

    @Override
    public PaActUbiEtarioDTO eliminarPaActUbiEtario(Long idUbiEtario, Long idProyectoInv) throws SpddExceptions, JsonProcessingException {
        PaActUbiEtarioDTO respuesta = sessionFacadePA.obtenerGrupoEtarioUbicacion(idUbiEtario);
        PaActUbiEtarioDTO original = SerializationUtils.clone(respuesta);
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyectoInv);
        proyecto.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            try {
                if (respuesta.getIdUbiEtario() != null) {
                    sessionFacadePA.eliminarPaActUbiEtario(idUbiEtario);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_ETARIO_CORRECTAMENTE,
                                    PaqueteMensajeEnum.MENSAJES, null));

                    // Se invoca proceso que carga información que debe ser visualizado en el VC.
                    // 20220205 - Richard Costa - Req. Actualización del VC.
                    sessionFacadePA.adicionarAvanceRecursoProyVC(respuesta.getIdPaUbicacion());

                    //28 Abril
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                            NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_ETARIO);

                } else {
                    respuesta = new PaActUbiEtarioDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                            PaqueteMensajeEnum.MENSAJES, null));
                }
            } catch (Exception e) {
                respuesta = new PaActUbiEtarioDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS,
                        PaqueteMensajeEnum.MENSAJES, null));
                return respuesta;
            }
        } else {
            respuesta = new PaActUbiEtarioDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PaActUbiPotObraInstrDTO eliminarPaActUbiPotObraInstr(Long idPotInstr, Long idProyInv)
            throws SpddExceptions, JsonProcessingException {
        PaActUbiPotObraInstrDTO respuesta = sessionFacadePA.obtenerPaActUbiPotObraInstrPorId(idPotInstr);
        PaActUbiPotObraInstrDTO original = SerializationUtils.clone(respuesta);
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        proyecto.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
        boolean fechaValida = validarFechaPlanAccion(proyecto);

        if (fechaValida) {
            if (respuesta.getIdPotInstr() != null) {
                sessionFacadePA.eliminarPaActUbiPotObraInstr(idPotInstr);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_POT_INSTRUMENTO_EXITOSO, PaqueteMensajeEnum.MENSAJES, null));

                //28 Abril
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                        NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_POT_OBRA_INST);

            } else {
                respuesta = new PaActUbiPotObraInstrDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta = new PaActUbiPotObraInstrDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PaActUbiPotObraDTO eliminarPaActUbiPotObraRepo(Long idUbiObra, Long idProyInv, String tipoPLanAccion)
            throws SpddExceptions, JsonProcessingException {
        PaActUbiPotObraDTO respuesta = sessionFacadePA.obtenerPaActUbiPotObraPorId(idUbiObra);
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        proyecto.setTipoPlanAccion(tipoPLanAccion);
        boolean guardarFechaValido = validarFechaPlanAccion(proyecto);

        if (guardarFechaValido) {
            if (respuesta.getIdUbiObra() != null) {
                PaActUbiPotObraInstrDTO auxConsulta = new PaActUbiPotObraInstrDTO();
                auxConsulta.setIdUbiObra(idUbiObra);
                GenericoDTO consultaRelaciones = sessionFacadePA.obtenerTodosPaActUbiPotObraInstrFiltrado(auxConsulta);
                if (consultaRelaciones.getLstObjectsDTO() == null || consultaRelaciones.getLstObjectsDTO().isEmpty()) {
                    PaActUbiPotObraDTO original = sessionFacadePA.obtenerPaActUbiPotObraPorId(idUbiObra);
                    sessionFacadePA.eliminarPaActUbiPotObraRepo(idUbiObra);

                    // Se invoca proceso que carga información que debe ser visualizado en el VC.
                    // 20220205 - Richard Costa - Req. Actualización del VC.
                    sessionFacadePA.adicionarAvanceRecursoProyVC(respuesta.getIdPaUbicacion());

                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_POL_CORRECTAMENTE,
                                    PaqueteMensajeEnum.MENSAJES, null));

                    //28 Abril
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
            respuesta = new PaActUbiPotObraDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }


        return respuesta;
    }

    @Override
    public PaActUbiEtarioAnualDTO eliminarPaActUbiEtarioAnual(PaActUbiEtarioAnualDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaActUbiEtarioAnualDTO respuesta = new PaActUbiEtarioAnualDTO();

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            PaActUbiEtarioAnualDTO paActUbiEtarioAnual = null;

            if (peticion.getIdEtAnual1() != null) {
                paActUbiEtarioAnual = sessionFacadePA.obtenerPaActUbiEtarioAnualPorId(peticion.getIdEtAnual1());
                if (paActUbiEtarioAnual != null)
                    sessionFacadePA.eliminarPaActUbiEtarioAnualPorId(peticion.getIdEtAnual1());
            }

            if (peticion.getIdEtAnual2() != null) {
                paActUbiEtarioAnual = sessionFacadePA.obtenerPaActUbiEtarioAnualPorId(peticion.getIdEtAnual2());
                if (paActUbiEtarioAnual != null)
                    sessionFacadePA.eliminarPaActUbiEtarioAnualPorId(peticion.getIdEtAnual2());
            }

            if (peticion.getIdEtAnual3() != null) {
                paActUbiEtarioAnual = sessionFacadePA.obtenerPaActUbiEtarioAnualPorId(peticion.getIdEtAnual3());
                if (paActUbiEtarioAnual != null)
                    sessionFacadePA.eliminarPaActUbiEtarioAnualPorId(peticion.getIdEtAnual3());
            }

            if (peticion.getIdEtAnual4() != null) {
                paActUbiEtarioAnual = sessionFacadePA.obtenerPaActUbiEtarioAnualPorId(peticion.getIdEtAnual4());
                if (paActUbiEtarioAnual != null)
                    sessionFacadePA.eliminarPaActUbiEtarioAnualPorId(peticion.getIdEtAnual4());
            }

            if (peticion.getIdEtAnual5() != null) {
                paActUbiEtarioAnual = sessionFacadePA.obtenerPaActUbiEtarioAnualPorId(peticion.getIdEtAnual5());
                if (paActUbiEtarioAnual != null)
                    sessionFacadePA.eliminarPaActUbiEtarioAnualPorId(peticion.getIdEtAnual5());
            }

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_POL_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

            //28 Abril
            auditoria.crearAuditoria(paActUbiEtarioAnual.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                    NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_ETARIO_ANUAL);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES, null));
        }


        return respuesta;
    }

    @Override
    public PaActUbiEtarioGrupoDTO eliminarGSCSPoblacion(PaActUbiEtarioGrupoDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaActUbiEtarioGrupoDTO respuesta = new PaActUbiEtarioGrupoDTO();

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            GenericoDTO listaPaActUbiEtGrAnualGenerica = sessionFacadePA
                    .obtenerTodosPaActUbiEtGrAnualPorIdEtGrupo(peticion.getIdEtGrupo());


            if (listaPaActUbiEtGrAnualGenerica == null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_RELACIONES_EN_BD,
                        PaqueteMensajeEnum.MENSAJES, null));
                return respuesta;
            }

            List<PaActUbiEtGrAnualDTO> listaPaActUbiEtGrAnualDTO = objectMapper
                    .convertValue(listaPaActUbiEtGrAnualGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiEtGrAnualDTO);

            for (int i = 0; i < listaPaActUbiEtGrAnualDTO.size(); i++) {
                sessionFacadePA.eliminarPaActUbiEtGrAnual(listaPaActUbiEtGrAnualDTO.get(i).getIdUbiGrAnual());
            }

            PaActUbiEtarioGrupoDTO original = sessionFacadePA.obtenerPaActUbiEtarioGrupoPorId(peticion.getIdEtGrupo());
            sessionFacadePA.eliminarPaActUbiEtarioGrupo(peticion.getIdEtGrupo());


            // Se invoca proceso que carga información que debe ser visualizado en el VC.
            // 20220205 - Richard Costa - Req. Actualización del VC.
            sessionFacadePA.adicionarAvanceRecursoProyVC(peticion.getIdPaUbicacion());

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_POL_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

            //28 Abril
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                    NHSPDDConstantes.EVENTO_PA_ELIM_GSCSPOBLACION);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES, null));
        }


        return respuesta;
    }

    // ------------------ Programacion - Cronograma ----------------------------//

    @Override
    public PaCronogramaTareaDTO eliminarCronogramaTarea(Long id, Long idProyInv) throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        proyecto.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
        boolean fechaValida = validarFechaPlanAccion(proyecto);

        if (fechaValida) {
            PaCronogramaTareaDTO respuesta = sessionFacadePA.consultarCronogramaTareaPorId(id);

            if (respuesta != null && respuesta.getIdTarea() != null) {
                if (!respuesta.getHito().equals(1L)) {
                    GenericoDTO listaProgramaGenerico = sessionFacadePA.consultarTodosPaCronogramaProgramaPorIdTarea(id);
                    List<PaCronogramaProgramaDTO> listaPrograma = objectMapper.convertValue(listaProgramaGenerico.getLstObjectsDTO(),
                            typeReferenceListPaCronogramaProgramaDTO);
                    for (PaCronogramaProgramaDTO paCronogramaProgramaDTO : listaPrograma) {
                        sessionFacadePA.eliminarPaCronogramaProgramaPorId(paCronogramaProgramaDTO.getIdProgramacion());

                        //28 Abril
                        auditoria.crearAuditoria(paCronogramaProgramaDTO.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                                NHSPDDConstantes.EVENTO_PA_ELIM_CRONO_TAREA);
                    }
                    List<PaCronogramaTareaActividadDTO> listaCronogramaTareaAct = sessionFacadePA
                            .consultarCronogramaTareaActividadPorTarea(id);
                    for (PaCronogramaTareaActividadDTO paCronogramaTareaActividadDTO : listaCronogramaTareaAct) {
                        sessionFacadePA
                                .eliminarCronogramaTareaAct(paCronogramaTareaActividadDTO.getIdPaTareaActividad());
                        //28 Abril
                        auditoria.crearAuditoria(paCronogramaTareaActividadDTO.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                                NHSPDDConstantes.EVENTO_PA_ELIM_CRONO_TAREA);
                    }
                    sessionFacadePA.eliminarCronogramaTarea(id);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ELIMINAR_CRONOGRAMA_TAREA, PaqueteMensajeEnum.MENSAJES, null));

                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_ELIMINAR_CRONOGRAMA_TAREA_POR_HITO,
                            PaqueteMensajeEnum.ERRORES, null));
                }
            } else {
                respuesta = new PaCronogramaTareaDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_ELIMINAR_CRONOGRAMA_TAREA,
                                PaqueteMensajeEnum.ERRORES, null));

                //28 Abril
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                        NHSPDDConstantes.EVENTO_PA_ELIM_CRONO_TAREA);
            }

            return respuesta;
        } else {
            PaCronogramaTareaDTO respuesta = new PaCronogramaTareaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));

            return respuesta;
        }


    }

    @Override
    public PaActUbiTransvDTO eliminarTodosTemasTransversalesPorUbicacion(Long idUbicacion, Long idproyInv)
            throws SpddExceptions, JsonProcessingException {
        PaActUbiTransvDTO respuesta = new PaActUbiTransvDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idproyInv);
        proyecto.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            PaActUbiTransvDTO paActUbiTransvAux = sessionFacadePA.consultarPaActUbiTransvPorIdUbicacion(idUbicacion);
            sessionFacadePA.eliminarTodosTemasTransversalesPorUbicacion(idUbicacion);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_INICIATIVA_CIUDADANA_TODOS,
                    PaqueteMensajeEnum.MENSAJES, null));
            //28 Abril
            auditoria.crearAuditoria(paActUbiTransvAux.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                    NHSPDDConstantes.EVENTO_PA_ELIM_TEMAS_TRANSVERSALES);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));
        }


        return respuesta;
    }

    @Override
    public PaActUbicacionDTO eliminarPaUbicacionAsociada(PaActUbicacionDTO peticion) throws SpddExceptions, JsonProcessingException {
        PaActUbicacionDTO respuesta = sessionFacadePA
                .consultarPaActUbicacionPorIdPaUbicacion(peticion.getIdPaUbicacion());
        PaActUbicacionDTO original = SerializationUtils.clone(respuesta);
        if (respuesta != null) {
            try {
                if (tieneRegistrosAsociados(respuesta)) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_REGISTRO_ELIMINAR_UBICACION_CONTIENE_REGISTROS_ASOCIADOS,
                            PaqueteMensajeEnum.MENSAJES, null));
                    return respuesta;
                }
                eliminarAsociacionesGEO(respuesta);
                eliminarCopiaSeguimiento(respuesta);
                eliminarPOAI(respuesta);
                sessionFacadePA.eliminarPaUbicacionAsociada(peticion.getIdPaUbicacion());
                //28 Abril
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                        NHSPDDConstantes.EVENTO_PA_ELIM_UBI_DE_ACTIVIDAD);
            } catch (Exception e) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_REGISTRO_QUE_DESEA_ELIMINAR_CONTIENE_REGISTROS_ASOCIADOS,
                        PaqueteMensajeEnum.MENSAJES, null));
                return respuesta;
            }
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_REGISTRO_PA_ACTIVIDAD_ASOCIADA_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, null));

        } else {
            respuesta = new PaActUbicacionDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));

        }
        return respuesta;
    }

    /**
     * Método que elimina POAI si no tiene recursos o si POAI no está validado
     *
     * @param ubicacion Ubicación para eliminar POAI
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void eliminarPOAI(PaActUbicacionDTO ubicacion) throws SpddExceptions{
        sessionFacadePA.eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacion(ubicacion.getIdPaUbicacion());
        sessionFacadePA.eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacionHis(ubicacion.getIdPaUbicacion());
    }

    /**
     * Método que verifica si la ubicación tiene registros asociados en
     * Ubicación de la Inversión
     *
     * @param ubicacion ubicación a revisar
     * @return true si tiene registros asociados, false si no tiene registros asociados
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean tieneRegistrosAsociados(PaActUbicacionDTO ubicacion) throws SpddExceptions {
        List<PaActUbiDesagregaAnua> paActUbiDesagregaAnuas = sessionFacadePA.obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(ubicacion.getIdPaUbicacion());
        List<PaActUbiEtarioDTO> paActUbiEtarioDTO = sessionFacadePA.obtenerGrupoEtarioPorIdUbicacion(ubicacion.getIdPaUbicacion());
        GenericoDTO genericoTransversales = sessionFacadePA.consultarTodosPaActUbiTransvPorIdUbicacion(ubicacion.getIdPaUbicacion());
        List<PaActUbiTransvDTO> ubiTransvDTO = objectMapper.convertValue(genericoTransversales.getLstObjectsDTO(), typeReferenceListPaActUbiTransvDTO);
        GenericoDTO genericoPOT = sessionFacadePA.obtenerTodosPaActUbiPotObraDTOPorIdPaUbicacion(ubicacion.getIdPaUbicacion());
        List<PaActUbiPotObraDTO> paActUbiPotObraDTO = objectMapper.convertValue(genericoPOT.getLstObjectsDTO(), typeReferenceListPaActUbiPotObraDTO);
        GenericoDTO genericoPolitica = sessionFacadePA.obtenerTodosPaActUbiPoliticaPorIdUbicacion(ubicacion.getIdPaUbicacion());
        List<PaActUbiPoliticaDTO> paActUbiPoliticaDTO = objectMapper.convertValue(genericoPolitica.getLstObjectsDTO(), typeReferenceListPaActUbiPoliticaDTO);
        GenericoDTO genericoEquipamiento = sessionFacadePA.obtenerTodosPaActUbiEquipamentoPorIdUbicacion(ubicacion.getIdPaUbicacion());
        List<PaActUbiEquipamentoDTO> paActUbiEquipamentoDTO = objectMapper.convertValue(genericoEquipamiento.getLstObjectsDTO(), typeReferenceListPaActUbiEquipamentoDTO);
        List<PaActUbiSegMag> paActUbiSegMag = sessionFacadePA.consultarPaActUbiSegMagPorIdPaUbicacion(ubicacion.getIdPaUbicacion(), null);
        GenericoDTO genericoPaActUbiSegPobDTO = sessionFacadePA.consultarPaActUbiSegPobPorIdPaUbicacion(ubicacion.getIdPaUbicacion());
        List<PaActUbiSegPobDTO> paActUbiSegPobDTO = objectMapper.convertValue(genericoPaActUbiSegPobDTO.getLstObjectsDTO(), typeReferenceListPaActUbiSegPobDTO);
        return (paActUbiDesagregaAnuas != null && !paActUbiDesagregaAnuas.isEmpty()
                || paActUbiEtarioDTO != null && !paActUbiEtarioDTO.isEmpty()
                || ubiTransvDTO != null && !ubiTransvDTO.isEmpty()
                || paActUbiPotObraDTO != null && !paActUbiPotObraDTO.isEmpty()
                || paActUbiPoliticaDTO != null && !paActUbiPoliticaDTO.isEmpty()
                || paActUbiEquipamentoDTO != null && !paActUbiEquipamentoDTO.isEmpty()
                || paActUbiSegPobDTO != null && !paActUbiSegPobDTO.isEmpty()
                || paActUbiSegMag != null && !paActUbiSegMag.isEmpty());
    }

    /**
     * Metodo que permite eliminar Asociaciones GEO
     *
     * @param paActUbicacionDTO objeto de tipo PaActUbicacionDTO que contiene la informacion a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void eliminarAsociacionesGEO(PaActUbicacionDTO paActUbicacionDTO) throws SpddExceptions {
        List<GeoUbicacionPgActTxDTO> listaPgActTxDTO = sessionFacadePA.obtenerTodosGeoUbicacionPgActTxPorIdPaUbicacion(paActUbicacionDTO.getIdPaUbicacion());
        List<GeoUbicacionPtActTxDTO> listaPtActTxDTO = sessionFacadePA.obtenerTodosGeoUbicacionPtActTxPorIdPaUbicacion(paActUbicacionDTO.getIdPaUbicacion());
        List<GeoUbicacionPlActTxDTO> listaPlActTxDTO = sessionFacadePA.obtenerTodosGeoUbicacionPlActTxPorIdPaUbicacion(paActUbicacionDTO.getIdPaUbicacion());
        if (listaPgActTxDTO != null && !listaPgActTxDTO.isEmpty()) {
            List<Long> listObjectId = listaPgActTxDTO.stream().mapToLong(GeoUbicacionPgActTxDTO::getIdGeoUbicPg).boxed().collect(Collectors.toList());
            for (GeoUbicacionPgActTxDTO pgActTemp : listaPgActTxDTO) {
                eliminarLocalidadesDepartamentosPg(pgActTemp);
                sessionFacadePA.eliminarGeoUbicacionPgActTx(pgActTemp.getIdUbicPgTx());
            }
            for (Long objectId : listObjectId) {
                Long cantidadCoincidenciasObjectId =
                        sessionFacadePA.obtenerTodosGeoUbicacionPgActTxPorObjectIdYNotInIdPaUbicacion(objectId, paActUbicacionDTO.getIdPaUbicacion());
                //Si no existen coincidencias
                if (cantidadCoincidenciasObjectId == null || cantidadCoincidenciasObjectId.equals(0L)) {
                    consumirServicioArgisEliminacion(3, objectId);
                }
            }
        }

        if (listaPtActTxDTO != null && !listaPtActTxDTO.isEmpty()) {
            List<Long> listObjectId = listaPtActTxDTO.stream().mapToLong(GeoUbicacionPtActTxDTO::getIdGeoUbicPt).boxed().collect(Collectors.toList());
            for (GeoUbicacionPtActTxDTO ptActTemp : listaPtActTxDTO) {
                eliminarLocalidadesDepartamentosPt(ptActTemp);
                sessionFacadePA.eliminarGeoUbicacionPtActTx(ptActTemp.getIdUbicPtTx());
            }
            for (Long objectId : listObjectId) {
                Long cantidadCoincidenciasObjectId =
                        sessionFacadePA.obtenerTodosGeoUbicacionPtActTxPorObjectIdYNotInIdPaUbicacion(objectId, paActUbicacionDTO.getIdPaUbicacion());
                //Si no existen coincidencias
                if (cantidadCoincidenciasObjectId == null || cantidadCoincidenciasObjectId.equals(0L)) {
                    consumirServicioArgisEliminacion(1, objectId);
                }
            }
        }

        if (listaPlActTxDTO != null && !listaPlActTxDTO.isEmpty()) {
            List<Long> listObjectId = listaPlActTxDTO.stream().mapToLong(GeoUbicacionPlActTxDTO::getIdGeoUbicPl).boxed().collect(Collectors.toList());
            for (GeoUbicacionPlActTxDTO plActTemp : listaPlActTxDTO) {
                eliminarLocalidadesDepartamentosPl(plActTemp);
                sessionFacadePA.eliminarGeoUbicacionPlActTx(plActTemp.getIdUbicPlTx());
            }
            for (Long objectId : listObjectId) {
                Long cantidadCoincidenciasObjectId =
                        sessionFacadePA.obtenerTodosGeoUbicacionPlActTxPorObjectIdYNotInIdPaUbicacion(objectId, paActUbicacionDTO.getIdPaUbicacion());
                //Si no existen coincidencias
                if (cantidadCoincidenciasObjectId == null || cantidadCoincidenciasObjectId.equals(0L)) {
                    consumirServicioArgisEliminacion(2, objectId);
                }
            }
        }

        //Eliminar demás asociaciones GEO - 25529
//        sessionFacadePA.eliminarVcAvanceRecursosProyectoPgPorIdUbicacion(paActUbicacionDTO.getIdPaUbicacion());
//        sessionFacadePA.eliminarVcAvanceRecursosProyectoPlPorIdUbicacion(paActUbicacionDTO.getIdPaUbicacion());
//        sessionFacadePA.eliminarVcAvanceRecursosProyectoPtPorIdUbicacion(paActUbicacionDTO.getIdPaUbicacion());
    }

    /**
     * Método que elimina la copia realizada a seguimiento en caso de que no tenga seguimiento asociado
     *
     * @param paActUbicacionDTO DTO a filtrar
     * @throws SpddExceptions excepcion general
     */
    private void eliminarCopiaSeguimiento(PaActUbicacionDTO paActUbicacionDTO) throws SpddExceptions {
        List<PaActUbiDesagAnuaSegDTO> paActUbiDesagAnuaSegDTO = sessionFacadePA.obtenerDesagAnuaSegPorUbicacion(paActUbicacionDTO.getIdPaUbicacion());
        for (PaActUbiDesagAnuaSegDTO obj : paActUbiDesagAnuaSegDTO) {
            sessionFacadePA.eliminarPaActUbiDesagregacionSegPorDesagAnuaSeg(obj.getIdDesagrega());
            sessionFacadePA.eliminarPaActUbiDesagAnuaSegDTO(obj);
        }
        List<PaActUbiEtarioSegDTO> paActUbiEtarioSegDTO = sessionFacadePA.obtenerGrupoEtarioSegPorIdUbicacion(paActUbicacionDTO.getIdPaUbicacion());
        for (PaActUbiEtarioSegDTO obj : paActUbiEtarioSegDTO) {
            sessionFacadePA.eliminarEtarAnualSegPorUbiEtarioSeg(obj.getIdUbiEtario());
            sessionFacadePA.eliminarPaActUbiEtGrAnualSegPorUbiEtarioSeg(obj.getIdUbiEtario());
            sessionFacadePA.eliminarPaActUbiEtaGrupoSegPorUbiEtarioSeg(obj.getIdUbiEtario());
            sessionFacadePA.eliminarPaActUbiEtarioSegPorId(obj.getIdUbiEtario());
        }
    }

    /**
     * Método que consume los servicios de eliminación de Argis de acuerdo a la capa - 25529
     *
     * @param capa     Capa para diferenciar el servicio a consumir 1:Punto, 2:Linea, 3:Poligono
     * @param objectId OBJECTID a eliminar
     */
    private void consumirServicioArgisEliminacion(int capa, Long objectId) {
        eliminacionArgis.eliminarCapaArgis(capa, objectId);
    }

    /**
     * Elimina localidades y departmaentos pgActTemp
     *
     * @param pgActTemp objeto de tipo GeoUbicacionPgActTxDTO que contiene la informacion a eliminar
     */
    private void eliminarLocalidadesDepartamentosPg(GeoUbicacionPgActTxDTO pgActTemp) {
        sessionFacadePA.eliminarUbiDetalleDepartamentosPg(pgActTemp.getIdUbicPgTx());
        sessionFacadePA.eliminarUbiDetalleLocalidadesPg(pgActTemp.getIdUbicPgTx());
    }

    /**
     * Elimina localidades y departmaentos ptActTemp
     *
     * @param ptActTemp objeto de tipo GeoUbicacionPtActTxDTO que contiene la informacion a eliminar
     */
    private void eliminarLocalidadesDepartamentosPt(GeoUbicacionPtActTxDTO ptActTemp) {
        sessionFacadePA.eliminarUbiDetalleDepartamentosPt(ptActTemp.getIdUbicPtTx());
        sessionFacadePA.eliminarUbiDetalleLocalidadesPt(ptActTemp.getIdUbicPtTx());
    }

    /**
     * Elimina localidades y departmaentos plActTemp
     *
     * @param plActTemp objeto de tipo GeoUbicacionPlActTxDTO que contiene la informacion a eliminar
     */
    private void eliminarLocalidadesDepartamentosPl(GeoUbicacionPlActTxDTO plActTemp) {
        sessionFacadePA.eliminarUbiDetalleDepartamentosPl(plActTemp.getIdUbicPlTx());
        sessionFacadePA.eliminarUbiDetalleLocalidadesPl(plActTemp.getIdUbicPlTx());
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

    // ------------------ Programacion - Cronograma ----------------------------//

}
