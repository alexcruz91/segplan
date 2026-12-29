package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.iservice.afsplanificaalerta.IAFSPlanificaAlertaConsultarService;
import co.gov.sdp.spdd.core.pa.iservice.afsplanificaalerta.IAFSPlanificaAlertaRegistrarService;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionConsultarService;
import co.gov.sdp.spdd.core.pa.service.papgrogramacion.PAProgramacionConsultarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang.StringUtils;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * Clase que contiene los metodos paa el cierre de planificacion en los QuartzJob
 *
 * @author Pedro Pabon
 * @version 1.0 08/08/2022
 */
public class CierrePlanificacionesQuartzJob implements Job {

    /**
     * Logueo
     */
    @Autowired
    private SPDDLogger spddLogger;
    /**
     * Insercion del servicio para consultar la planificacion de las alertas
     */
    @Autowired
    IAFSPlanificaAlertaConsultarService iAFSPlanificaAlertaConsultarService;

    /**
     * Insercion del servicio para registrar la planificacion de las alertas
     */
    @Autowired
    IAFSPlanificaAlertaRegistrarService iafsPlanificaAlertaRegistrarService;

    /**
     * Insercion del servicio para consultar la reprogramacion
     */
    @Autowired
    IPAProgramacionConsultarService ipaProgramacionConsultarService;
    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ISessionFacadePA sessionFacadePA;

    @Autowired
    private AppCoreUtil appCoreUtil;

    @Override
    public void execute(JobExecutionContext jobExecutionContext) throws JobExecutionException {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = iAFSPlanificaAlertaConsultarService.consultarTodosPaAfsPlanificacionfiltrardo(new PaAfsPlanificacionDTO());
            if (respuesta != null && respuesta.getLstObjectsDTO() != null && !respuesta.getLstObjectsDTO().isEmpty()) {
                TypeReference<List<PaAfsPlanificacionDTO>> typeBpProyInvPoblacionDTO = new TypeReference<List<PaAfsPlanificacionDTO>>() {
                };
                List<PaAfsPlanificacionDTO> listaPlanificaciones = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeBpProyInvPoblacionDTO);
                ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                LocalDateTime fechaHoraActual = LocalDateTime.now(zonaHoraria);
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.FORMAT_DATETIME_SHORT_MINUTES);
                DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                DateTimeFormatter formatoFechaValidacion = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                ReglaNegocioLsDTO reglaNegocioPlanificacionSeguimiento = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
                ReglaNegocioLsDTO reglaNegocioPlanificacionPOAI = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI);
                ReglaNegocioLsDTO reglaNegocioPlanLocal = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL);
                GenericoDTO finalRespuesta = respuesta;
                TypeReference<List<PaAfsPlanAperturaDTO>> typeListaPlanApertura = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                };
                TypeReference<List<PaAfsPlanValidacionDTO>> typeListaPlanValidacion = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
                };
                SimpleDateFormat formatoFinalFechaPlanificacion = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_DASH_YMD);
                SimpleDateFormat formatoInicialFechaPlanificacion = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                listaPlanificaciones.forEach(planificacionDTO -> {
                    try {
                        planificacionDTO.setFechaReporte(
                                formatoFinalFechaPlanificacion.format(
                                        formatoInicialFechaPlanificacion.parse(planificacionDTO.getFechaReporte())));
                        planificacionDTO.setFechaInicioEal(
                                formatoFinalFechaPlanificacion.format(
                                        formatoInicialFechaPlanificacion.parse(planificacionDTO.getFechaInicioEal())));
                        planificacionDTO.setFechaFinalEal(
                                formatoFinalFechaPlanificacion.format(
                                        formatoInicialFechaPlanificacion.parse(planificacionDTO.getFechaFinalEal())));
                        planificacionDTO.setFechaInicioSdp(
                                formatoFinalFechaPlanificacion.format(
                                        formatoInicialFechaPlanificacion.parse(planificacionDTO.getFechaInicioSdp())));
                        planificacionDTO.setFechaFinalSdp(
                                formatoFinalFechaPlanificacion.format(
                                        formatoInicialFechaPlanificacion.parse(planificacionDTO.getFechaFinalSdp())));
                        if (StringUtils.isNotEmpty(planificacionDTO.getFechaInicioN2())) {
                            planificacionDTO.setFechaInicioN2(
                                    formatoFinalFechaPlanificacion.format(
                                            formatoInicialFechaPlanificacion.parse(planificacionDTO.getFechaInicioN2())));
                        }
                        if (StringUtils.isNotEmpty(planificacionDTO.getFechaFinN2())) {
                            planificacionDTO.setFechaFinN2(
                                    formatoFinalFechaPlanificacion.format(
                                            formatoInicialFechaPlanificacion.parse(planificacionDTO.getFechaFinN2())));
                        }
                        //Traspaso de información al visor si no se ha hecho traspaso previo
                        if (!planificacionDTO.isTraspasoVC()) {
                            //Si es planificación de seguimiento y es planificación distrital
                            if (planificacionDTO.getIdLsProceso().equals(reglaNegocioPlanificacionSeguimiento.getValor()) && !planificacionDTO.getIdLsTipoPlan().equals(reglaNegocioPlanLocal.getValor())) {
                                ZonedDateTime fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinN2() + " " + planificacionDTO.getHoraFinN2(), formatter.withZone(zonaHoraria));
                                if (fechaHoraActual.isAfter(fechaFin.toLocalDateTime())) {
                                	planificacionDTO.setTraspasoVC(true);
                                	// Se realiza el cambio con el fin de ejecutar primero el seguimiento y luego el visor 
                                    sessionFacadePA.actualizarPaAfsPaAfsPlanificacion(planificacionDTO);
                                    sessionFacadePA.actualizarVPlanDesarrolloNivel();
                                    sessionFacadePA.calcularIndicadoresVCVisor();
                                    GenericoDTO respuestaPlanValidacion = iAFSPlanificaAlertaConsultarService.consultarTodosPlanValidacionPorPlanificacionPublic(planificacionDTO.getIdPlanificacion());
                                    List<PaAfsPlanValidacionDTO> listaPaAfsPlanValidacion = objectMapper.convertValue(respuestaPlanValidacion.getLstObjectsDTO(), typeListaPlanValidacion);
                                    listaPaAfsPlanValidacion.forEach(paAfsPlanValidacion -> {
                                        try {
                                            List<PaActUbicacionDTO> ubicaciones = sessionFacadePA.consultarTodosPaActUbicacionPorCodigoEntidad(paAfsPlanValidacion.getCodigoEntidad(), planificacionDTO.getIdPlanDesarrollo());
                                            for (PaActUbicacionDTO ubicacionDTO : ubicaciones) {
                                                mensajeLoggerSinConstantes("Ubicación para avance: " + ubicacionDTO.getIdPaUbicacion(), NHSPDDConstantes.SEVERIDAD_INFO, CierrePlanificacionesQuartzJob.class);
                                                sessionFacadePA.adicionarAvanceRecursoProyVisorVC(ubicacionDTO.getIdPaUbicacion());
                                            }
                                        } catch (Exception e) {
                                            mensajeRespuesta(finalRespuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
                                            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, CierrePlanificacionesQuartzJob.class, finalRespuesta.getLenguaje(), true);
                                        }
                                    });
                                    sessionFacadePA.actualizarFechaCierre(Date.from(fechaFin.toLocalDateTime().atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant()));

                                }
                                
                            } else {
                                ZonedDateTime fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                                if (fechaHoraActual.isAfter(fechaFin.toLocalDateTime())) {
                                    //sessionFacadePA.actualizarVPlanDesarrolloNivel();
                                	sessionFacadePA.actualizarFechaCierre(Date.from(fechaFin.toLocalDateTime().atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant()));
                                    planificacionDTO.setTraspasoVC(true);
                                    sessionFacadePA.actualizarPaAfsPaAfsPlanificacion(planificacionDTO);
                                    sessionFacadePA.calcularIndicadoresVCVisor();
                                    GenericoDTO respuestaPlanApertura = iAFSPlanificaAlertaConsultarService.obtenerPlanAperturaPorPlanificacionTrigger(planificacionDTO.getIdPlanificacion());
                                    List<PaAfsPlanAperturaDTO> listaPaAfsPlanAperturaDto = objectMapper.convertValue(respuestaPlanApertura.getLstObjectsDTO(), typeListaPlanApertura);
                                    listaPaAfsPlanAperturaDto.forEach(paAfsPlanAperturaDTO -> {
                                        try {
                                            List<PaActUbicacionDTO> ubicaciones = sessionFacadePA.consultarTodosPaActUbicacionPorCodigoEntidad(paAfsPlanAperturaDTO.getCodigoEntidad(), planificacionDTO.getIdPlanDesarrollo());
                                            for (PaActUbicacionDTO ubicacionDTO : ubicaciones) {
                                                mensajeLoggerSinConstantes("Ubicación para avance: " + ubicacionDTO.getIdPaUbicacion(), NHSPDDConstantes.SEVERIDAD_INFO, CierrePlanificacionesQuartzJob.class);
                                                sessionFacadePA.adicionarAvanceRecursoProyVisorVC(ubicacionDTO.getIdPaUbicacion());
                                            }
                                        } catch (Exception e) {
                                            mensajeRespuesta(finalRespuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
                                            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, CierrePlanificacionesQuartzJob.class, finalRespuesta.getLenguaje(), true);
                                        }
                                    });
                                    
                                }
                            }
                        }
                        ZonedDateTime fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));

                        TypeReference<List<BpProyectoInversionDTO>> typeReferenceListBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
                        };
                        if (fechaHoraActual.isAfter(fechaFin.toLocalDateTime())) {
                            //Si es planificación de seguimiento
                            if (planificacionDTO.getIdLsProceso().equals(reglaNegocioPlanificacionSeguimiento.getValor())) {
                                GenericoDTO respuestaPlanValidacion = iAFSPlanificaAlertaConsultarService.consultarTodosPlanValidacionPorPlanificacionPublic(planificacionDTO.getIdPlanificacion());
                                List<PaAfsPlanValidacionDTO> listaPaAfsPlanValidacion = objectMapper.convertValue(respuestaPlanValidacion.getLstObjectsDTO(), typeListaPlanValidacion);
                                listaPaAfsPlanValidacion.forEach(paAfsPlanValidacion -> {
                                    try {
                                        if (paAfsPlanValidacion.getValidado().equals(NHSPDDConstantes.PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO)) {
                                            paAfsPlanValidacion.setValidado(NHSPDDConstantes.PLAN_APERTURA_CERRADO_SIN_VALIDAR); //Estado SIN VALIDAR
                                            PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
                                            proyecto.setCodigoEntidad(paAfsPlanValidacion.getCodigoEntidad());
                                            proyecto.setIdPlanDesarrollo(planificacionDTO.getIdPlanDesarrollo());
                                            proyecto.setVigencia(planificacionDTO.getVigencia());

                                            EntidadDTO entidad = sessionFacadeAFS.consultarEntidad(paAfsPlanValidacion.getCodigoEntidad());
                                            proyecto.setEntidadDelegar(entidad);

                                            paAfsPlanValidacion.setFecha(LocalDate.now().format(formatoFechaValidacion));
                                            sessionFacadePA.guardarPaAfsPlanValidacion(paAfsPlanValidacion);

                                            GenericoDTO genericoDTO = consultarProyectosAsociarPA(proyecto);

                                            List<BpProyectoInversionDTO> listaProyectos = objectMapper.convertValue(genericoDTO.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO);

                                            List<Long> idProyectosInversion = listaProyectos.stream().map(BpProyectoInversionDTO::getIdProyInversion).collect(Collectors.toList());
                                            for (Long idProyInversion : idProyectosInversion) {
                                                sessionFacadePA.copiarHistoricoTablasSeguimiento(paAfsPlanValidacion.getIdValidacion(), idProyInversion,
                                                        planificacionDTO.getIdPlanDesarrollo(), paAfsPlanValidacion.getCodigoEntidad(),
                                                        planificacionDTO.getVigencia());
                                            }
                                        }
                                    } catch (SpddExceptions e) {
                                        mensajeRespuesta(finalRespuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
                                        mensajeLogger(e.toString(), NHSPDDConstantes.SEVERIDAD_FATAL, CierrePlanificacionesQuartzJob.class, finalRespuesta.getLenguaje(), false);
                                    }
                                });
                            } else {
                                GenericoDTO respuestaPlanApertura = iAFSPlanificaAlertaConsultarService.obtenerPlanAperturaPorPlanificacionTrigger(planificacionDTO.getIdPlanificacion());
                                List<PaAfsPlanAperturaDTO> listaPaAfsPlanAperturaDto = objectMapper.convertValue(respuestaPlanApertura.getLstObjectsDTO(), typeListaPlanApertura);
                                listaPaAfsPlanAperturaDto.forEach(paAfsPlanAperturaDTO -> {
                                    try {
                                        if (paAfsPlanAperturaDTO.getEstado() == 1) { // Si está en estado "Abierto"
                                            paAfsPlanAperturaDTO.setEstado(2L);

                                            PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
                                            proyecto.setCodigoEntidad(paAfsPlanAperturaDTO.getCodigoEntidad());
                                            proyecto.setIdPlanDesarrollo(planificacionDTO.getIdPlanDesarrollo());
                                            proyecto.setVigencia(planificacionDTO.getVigencia());

                                            EntidadDTO entidad = sessionFacadeAFS.consultarEntidad(paAfsPlanAperturaDTO.getCodigoEntidad());
                                            proyecto.setEntidadDelegar(entidad);
                                            GenericoDTO genericoDTO = consultarProyectosAsociarPA(proyecto);

                                            paAfsPlanAperturaDTO.setFecha(LocalDate.now().format(formatoFecha));
                                            iafsPlanificaAlertaRegistrarService.modificarPlanApertura(paAfsPlanAperturaDTO);

                                            List<BpProyectoInversionDTO> listaProyectos = objectMapper.convertValue(genericoDTO.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO);
                                            List<Long> idProyectosInversion = listaProyectos.stream().map(BpProyectoInversionDTO::getIdProyInversion).collect(Collectors.toList());
                                            for (Long idProyectoInversion : idProyectosInversion) {
                                                sessionFacadePA.copiarHistoricoTablasPA(paAfsPlanAperturaDTO.getIdApertura(), planificacionDTO.getIdLsProceso(), idProyectoInversion, planificacionDTO.getIdPlanDesarrollo(), paAfsPlanAperturaDTO.getCodigoEntidad(), planificacionDTO.getVigencia());
                                                if (planificacionDTO.getIdLsProceso().equals(reglaNegocioPlanificacionPOAI.getValor())) {
                                                    sessionFacadePA.realizarCopiaHistoricoPOAI(paAfsPlanAperturaDTO.getIdApertura(), idProyectoInversion);
                                                }
                                            }
                                        }
                                    } catch (SpddExceptions | JsonProcessingException e) {
                                        mensajeRespuesta(finalRespuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
                                        mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, CierrePlanificacionesQuartzJob.class, finalRespuesta.getLenguaje(), true);
                                    }
                                });
                            }
                        } else {
                            //Si es planificación por seguimiento
                            if (planificacionDTO.getIdLsProceso().equals(reglaNegocioPlanificacionSeguimiento.getValor())) {
                                GenericoDTO respuestaPlanApertura = iAFSPlanificaAlertaConsultarService.consultarTodosPlanValidacionPorPlanificacionPublic(planificacionDTO.getIdPlanificacion());
                                List<PaAfsPlanValidacionDTO> listaPlanValidacion = objectMapper.convertValue(respuestaPlanApertura.getLstObjectsDTO(), typeListaPlanValidacion);
                                listaPlanValidacion.forEach(paAfsPlanValidacionDTO -> {
                                    if (paAfsPlanValidacionDTO.getValidado().equals(NHSPDDConstantes.PLAN_APERTURA_CERRADO_SIN_VALIDAR)) { // Si está en estado sin_validar
                                        paAfsPlanValidacionDTO.setValidado(NHSPDDConstantes.PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO);
                                        paAfsPlanValidacionDTO.setFecha(null);
                                        sessionFacadePA.guardarPaAfsPlanValidacion(paAfsPlanValidacionDTO);
                                    }
                                });
                            } else {
                                GenericoDTO respuestaPlanApertura = iAFSPlanificaAlertaConsultarService.obtenerPlanAperturaPorPlanificacionTrigger(planificacionDTO.getIdPlanificacion());
                                List<PaAfsPlanAperturaDTO> listaPaAfsPlanAperturaDto = objectMapper.convertValue(respuestaPlanApertura.getLstObjectsDTO(), typeListaPlanApertura);
                                listaPaAfsPlanAperturaDto.forEach(paAfsPlanAperturaDTO -> {
                                    try {
                                        if (paAfsPlanAperturaDTO.getEstado() == 2) { // Si está en estado "Cerrado sin validación"
                                            paAfsPlanAperturaDTO.setEstado(1L);
                                            paAfsPlanAperturaDTO.setFecha(null);
                                            iafsPlanificaAlertaRegistrarService.modificarPlanApertura(paAfsPlanAperturaDTO);
                                        }
                                    } catch (SpddExceptions | JsonProcessingException e) {
                                        mensajeRespuesta(finalRespuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
                                        mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, CierrePlanificacionesQuartzJob.class, finalRespuesta.getLenguaje(), true);
                                    }
                                });
                            }
                        }
                    } catch (Exception e) {
                        mensajeRespuesta(finalRespuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
                        mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, CierrePlanificacionesQuartzJob.class, finalRespuesta.getLenguaje(), true);
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, CierrePlanificacionesQuartzJob.class, respuesta.getLenguaje(), true);
        }
    }

    /**
     * Método copia de "consultarTodosBpProyectoInversionRegistradosParaAsociarAPA" que no requiere token
     *
     * @param peticion peticion
     * @return generico con lista de proyectos a asociar a PA
     * @throws SpddExceptions SpddExceptions excepcion general de Segplan
     */
    private GenericoDTO consultarProyectosAsociarPA(PaProyInvAsociadoDTO peticion) throws SpddExceptions {
        BpProyectoInversionDTO peticionAux = new BpProyectoInversionDTO();

        ReglaNegocioLsDTO reglaNegocioBpProyInvEstadoRegistrado = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);

        peticionAux.setCodigoEntidad(peticion.getCodigoEntidad());
        if (peticion.getIdPlanLocal() != null) {
            PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanLocal());
            peticionAux.setIdPlanDesarrolloDistrital(pdl.getIdPlanDesarrollo());
            peticion.setIdPlanDesarrollo(pdl.getIdPlanDesarrollo());
            peticion.setIdPlanLocal(null);
        } else {
            peticionAux.setIdPlanDesarrolloDistrital(peticion.getIdPlanDesarrollo());
        }
        peticionAux.setIdLsEstado(reglaNegocioBpProyInvEstadoRegistrado.getValor());
        peticionAux.setActualizado(0L);
        peticionAux.setTipoOrden("DESC");
        peticionAux.setColumnaOrdenar("version");
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getEntidadDelegar() != null && peticion.getEntidadDelegar().getGestionProyectos() != null && peticion.getEntidadDelegar().getGestionProyectos() == 1) {
            List<ProyectosInversionUsuarioDTO> proyectosUsuario = sessionFacadeAFS.consultarProyectosInversionUsuarioPorId(peticion.getUsuarioFiltroProyectos());
            AtomicReference<List<BpProyectoInversionDTO>> atomicProyectos = new AtomicReference<>(new ArrayList<>());
            if (proyectosUsuario != null) {
                proyectosUsuario.forEach(proyectoUsuario -> {
                    try {
                        peticionAux.setIdProyInversion(proyectoUsuario.getIdProyectoInversion());
                        GenericoDTO proyectoAsociado = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticionAux);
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
            respuesta = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticionAux);
        }
        HashMap<Long, BpProyectoInversionDTO> proyectosAgregados = new HashMap<>();
        TypeReference<List<BpProyectoInversionDTO>> typeBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> listaBpProyectoInversionDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeBpProyectoInversionDTO);

        setApropiacionYReservasDeInformacionPresupuestalParaEntidadAL(respuesta, peticion);
        setPonderacionParaEntidadAL(respuesta, peticion);

        for (BpProyectoInversionDTO bpProyectoInversionDTOAux : listaBpProyectoInversionDTO) {
            if (!proyectosAgregados.containsKey(bpProyectoInversionDTOAux.getCodigoProyecto())) {
                setApropiacionYReservasDeInformacionPresupuestalParaProyectoInversion(bpProyectoInversionDTOAux, peticion);
                if (bpProyectoInversionDTOAux.getProyectoInversionApropiacion() != null && bpProyectoInversionDTOAux.getProyectoInversionReservas() != null && respuesta.getTotalEntidadALApropiacion() != null && respuesta.getTotalEntidadALReservas() != null) {
                    PaProyInvAsociadoDTO paProyInvAsoDTO = sessionFacadePA.consultarProyectoInversionAsociado(bpProyectoInversionDTOAux.getCodigoProyecto(), bpProyectoInversionDTOAux.getCodigoEntidad(), bpProyectoInversionDTOAux.getIdPlanDesarrolloDistrital());

                    if (paProyInvAsoDTO.getIdPaProyInv() != null) {

                        if (!paProyInvAsoDTO.getVersion().equals(bpProyectoInversionDTOAux.getVersion())) {
                            Long versionNuevaTemp = bpProyectoInversionDTOAux.getVersion();
                            BigDecimal totalReservas = bpProyectoInversionDTOAux.getProyectoInversionReservas();
                            BigDecimal totalApropiacion = bpProyectoInversionDTOAux.getProyectoInversionApropiacion();
                            String stringSector = bpProyectoInversionDTOAux.getStringSector();
                            String sectoresConcatenados = bpProyectoInversionDTOAux.getSectoresConcatenados();
                            bpProyectoInversionDTOAux = sessionFacadeBP.consultarProyInvPorId(paProyInvAsoDTO.getIdProyInversion());
                            bpProyectoInversionDTOAux.setVersionNueva(versionNuevaTemp);
                            bpProyectoInversionDTOAux.setProyectoInversionApropiacion(totalApropiacion);
                            bpProyectoInversionDTOAux.setProyectoInversionReservas(totalReservas);
                            bpProyectoInversionDTOAux.setSectoresConcatenados(sectoresConcatenados);
                            bpProyectoInversionDTOAux.setStringSector(stringSector);
                        }
                        bpProyectoInversionDTOAux.setIdProyInvPa(paProyInvAsoDTO.getIdPaProyInv());
                        bpProyectoInversionDTOAux.setProyectoInversionPonderacion(paProyInvAsoDTO.getPonderacion());
                    }

                    proyectosAgregados.put(bpProyectoInversionDTOAux.getCodigoProyecto(), bpProyectoInversionDTOAux);
                }
            }
        }
        List<BpProyectoInversionDTO> listaBpProyectosAgregados = new ArrayList<>(proyectosAgregados.values());
        AtomicReference<Double> ponderacionTotal = new AtomicReference<>(0.0);
        listaBpProyectosAgregados.forEach(bpProyectosAgregados -> {
            try {
                PaProyInvAsociadoDTO paProyInvAsociadoDTOAux = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(bpProyectosAgregados.getIdProyInversion());
                if (paProyInvAsociadoDTOAux.getPonderacion() != null) {
                    ponderacionTotal.updateAndGet(v -> v + paProyInvAsociadoDTOAux.getPonderacion());
                }
            } catch (SpddExceptions e) {
                spddLogger.mensajeLogger("Error ponderacion total: " + e, NHSPDDConstantes.SEVERIDAD_ERROR, PAProgramacionConsultarService.class);
            }

        });
        respuesta.setTotalEntidadALPonderacion(ponderacionTotal.get());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyectosAgregados));
        respuesta.setTotal((long) listaBpProyectosAgregados.size());
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        return respuesta;
    }

    /**
     * Metodo que permite setiar al proyecto de inversion la sumatoria de la
     * apropiacion y la reservas segun los registros existente en informacion
     * presupuestal filtrados por codigo de proyecto, codigo entidad, identificador
     * de plan de desarrollo y el año. Si encuentra informacion los campos
     * correspondientes tendran el valor de la sumatoria pero si no encuentra
     * resultados los campos tendran null
     *
     * @param bpProyectoInversionDTO Objeto de tipo bpProyectoInversionDTO al cual
     *                               se le va a setiar la informacion
     * @param paProyInvAsociadoDTO   Objeto de tipo PaProyInvAsociadoDTO que
     *                               contiene la informacion para ser filtrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void setApropiacionYReservasDeInformacionPresupuestalParaProyectoInversion(BpProyectoInversionDTO bpProyectoInversionDTO, PaProyInvAsociadoDTO paProyInvAsociadoDTO) throws SpddExceptions {

        InformacionPresupuestalDTO infoPresupuestalDTO = new InformacionPresupuestalDTO();
        infoPresupuestalDTO.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto());
        infoPresupuestalDTO.setCodigoDistrital(paProyInvAsociadoDTO.getCodigoEntidad());
        infoPresupuestalDTO.setIdPlanDesarrollo(paProyInvAsociadoDTO.getIdPlanDesarrollo());
        infoPresupuestalDTO.setYear(paProyInvAsociadoDTO.getVigencia());
        infoPresupuestalDTO.setColumnaOrdenar("year");
        infoPresupuestalDTO.setTipoOrden("desc");

        GenericoDTO genericoInformacionPresupuestal = sessionFacadeAFS.consultarInformacionPresupuestalPorFiltro(infoPresupuestalDTO);

        if (!genericoInformacionPresupuestal.getLstObjectsDTO().isEmpty()) {
            BigDecimal proyectoInversionApropiacion = new BigDecimal(0);
            BigDecimal proyectoInversionReservas = new BigDecimal(0);

            TypeReference<List<InformacionPresupuestalDTO>> typeInformacionPresupuestalDTO = new TypeReference<List<InformacionPresupuestalDTO>>() {
            };
            List<InformacionPresupuestalDTO> listaInformacionPresupuestalDTO = objectMapper.convertValue(genericoInformacionPresupuestal.getLstObjectsDTO(), typeInformacionPresupuestalDTO);

            for (InformacionPresupuestalDTO informacionPresupuestalDTOAux : listaInformacionPresupuestalDTO) {
                if (informacionPresupuestalDTOAux.getApropiacionDefinitiva() != null) {
                    proyectoInversionApropiacion = proyectoInversionApropiacion.add(informacionPresupuestalDTOAux.getApropiacionDefinitiva());
                }
                if (informacionPresupuestalDTOAux.getApropiacionReserva() != null) {
                    proyectoInversionReservas = proyectoInversionReservas.add(informacionPresupuestalDTOAux.getApropiacionReserva());
                }
            }

            bpProyectoInversionDTO.setProyectoInversionApropiacion(proyectoInversionApropiacion);
            bpProyectoInversionDTO.setProyectoInversionReservas(proyectoInversionReservas);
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
     * @param respuesta            Objeto de tipo bpProyectoInversionDTO al cual
     *                             se le va a setiar la informacion
     * @param paProyInvAsociadoDTO Objeto de tipo PaProyInvAsociadoDTO que
     *                             contiene la informacion para ser filtrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void setApropiacionYReservasDeInformacionPresupuestalParaEntidadAL(GenericoDTO respuesta, PaProyInvAsociadoDTO paProyInvAsociadoDTO) throws SpddExceptions {
        InformacionPresupuestalDTO infoPresupuestalDTO = new InformacionPresupuestalDTO();
        infoPresupuestalDTO.setCodigoDistrital(paProyInvAsociadoDTO.getCodigoEntidad());
        infoPresupuestalDTO.setIdPlanDesarrollo(paProyInvAsociadoDTO.getIdPlanDesarrollo());
        infoPresupuestalDTO.setYear(paProyInvAsociadoDTO.getVigencia());
        infoPresupuestalDTO.setColumnaOrdenar("year");
        infoPresupuestalDTO.setTipoOrden("desc");

        GenericoDTO genericoInformacionPresupuestal = sessionFacadeAFS.consultarInformacionPresupuestalPorFiltro(infoPresupuestalDTO);

        if (!genericoInformacionPresupuestal.getLstObjectsDTO().isEmpty()) {
            BigDecimal totalEntidadALApropiacion = new BigDecimal(0);
            BigDecimal totalEntidadALReservas = new BigDecimal(0);

            TypeReference<List<InformacionPresupuestalDTO>> typeInformacionPresupuestalDTO = new TypeReference<List<InformacionPresupuestalDTO>>() {
            };
            List<InformacionPresupuestalDTO> listaInformacionPresupuestalDTO = objectMapper.convertValue(genericoInformacionPresupuestal.getLstObjectsDTO(), typeInformacionPresupuestalDTO);

            for (InformacionPresupuestalDTO informacionPresupuestalDTOAux : listaInformacionPresupuestalDTO) {
                if (informacionPresupuestalDTOAux.getApropiacionDefinitiva() != null) {
                    totalEntidadALApropiacion = totalEntidadALApropiacion.add(informacionPresupuestalDTOAux.getApropiacionDefinitiva());
                }
                if (informacionPresupuestalDTOAux.getApropiacionReserva() != null) {
                    totalEntidadALReservas = totalEntidadALReservas.add(informacionPresupuestalDTOAux.getApropiacionReserva());
                }
            }

            respuesta.setTotalEntidadALApropiacion(totalEntidadALApropiacion);
            respuesta.setTotalEntidadALReservas(totalEntidadALReservas);
        }
    }

    /**
     * Metodo que permite setiar la ponderacion total acumulada de los proyecto de
     * inversion asociados a PA para el codigo entidad plan de desarrollo y vigencia
     * seleccionada
     *
     * @param respuesta            objeto de tipo GenericoDTO que contendra la
     *                             ponderacion acumulada
     * @param paProyInvAsociadoDTO objeto de tipo PaProyInvAsociadoDTO con la
     *                             informacion para hacer el filtro
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void setPonderacionParaEntidadAL(GenericoDTO respuesta, PaProyInvAsociadoDTO paProyInvAsociadoDTO) throws SpddExceptions {
        PaProyInvAsociadoDTO peticionAux = new PaProyInvAsociadoDTO();
        peticionAux.setCodigoEntidad(paProyInvAsociadoDTO.getCodigoEntidad());
        peticionAux.setIdPlanDesarrollo(paProyInvAsociadoDTO.getIdPlanDesarrollo());
        peticionAux.setVigencia(paProyInvAsociadoDTO.getVigencia());
        double ponderacionTotal = 0.0;

        GenericoDTO genericoProyectosAsociados = sessionFacadePA.consultarTodosPaProyInvAsociadofiltrardo(peticionAux);

        if (!genericoProyectosAsociados.getLstObjectsDTO().isEmpty()) {
            PaProyInvAsociadoDTO paProyInvAsociadoDTOAux = sessionFacadePA.consultarProyectoInversionAsociado(paProyInvAsociadoDTO.getCodigoProyInv(), paProyInvAsociadoDTO.getCodigoEntidad(), paProyInvAsociadoDTO.getIdPlanDesarrollo());

            TypeReference<List<PaProyInvAsociadoDTO>> typePaProyInvAsociadoDTO = new TypeReference<List<PaProyInvAsociadoDTO>>() {
            };
            List<PaProyInvAsociadoDTO> listaPaProyInvAsociadoDTO = objectMapper.convertValue(genericoProyectosAsociados.getLstObjectsDTO(), typePaProyInvAsociadoDTO);

            for (PaProyInvAsociadoDTO paProyInvAsociadoDTOAuxIterador : listaPaProyInvAsociadoDTO) {
                if (paProyInvAsociadoDTOAuxIterador.getPonderacion() != null) {
                    ponderacionTotal = ponderacionTotal + paProyInvAsociadoDTOAuxIterador.getPonderacion();
                }

            }

            if (paProyInvAsociadoDTOAux.getIdPaProyInv() != null) {
                ponderacionTotal = ponderacionTotal - paProyInvAsociadoDTOAux.getPonderacion();
            }
        }

        respuesta.setTotalEntidadALPonderacion(ponderacionTotal);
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
     * @param lenguaje              String que contiene el lenguaje en que se requiere el mensaje
     * @param getMsgCampoValidacion lista de mensaje de las validaciones
     */
    private void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta, PaqueteMensajeEnum paqueteMensaje, String lenguaje, List<CampoValidacionDTO> getMsgCampoValidacion) {
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, paqueteMensaje, lenguaje));
        respuesta.setLstCampoValidacion(getMsgCampoValidacion);
    }

    /**
     * Metodo privado que permite setiar los valores necesarios para el log.
     *
     * @param msgLogger       string que represente el mensaje que tendra el log
     * @param severidadLoger  String que representa la severidad del log
     * @param nombreClase     String que representa el nombre de la clase donde se
     *                        presenta el log
     * @param lenguaje        String que contiene el lenguaje en que se requiere el mensaje
     * @param esNHSPDDMensaje Boolean con la respuesta del mensaje
     */
    private void mensajeLogger(String msgLogger, String severidadLoger, Class<?> nombreClase, String lenguaje, boolean esNHSPDDMensaje) {
        if (esNHSPDDMensaje) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(msgLogger, lenguaje), severidadLoger, nombreClase);
        } else {
            spddLogger.mensajeLogger(msgLogger, severidadLoger, nombreClase);
        }
    }

    /**
     * Metodo privado que permite setiar los valores necesarios para el log.
     *
     * @param msgLogger      string que represente el mensaje que tendra el log
     * @param severidadLoger String que representa la severidad del log
     * @param nombreClase    String que representa el nombre de la clase donde se
     *                       presenta el log
     */
    private void mensajeLoggerSinConstantes(String msgLogger, String severidadLoger, Class<?> nombreClase) {
        spddLogger.mensajeLogger(msgLogger, severidadLoger, nombreClase);
    }
}
