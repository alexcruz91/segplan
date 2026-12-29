package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.controller.afsplanificaalerta.AFSPlanificaAlertaController;
import co.gov.sdp.spdd.core.pa.iservice.afsplanificaalerta.IAFSPlanificaAlertaConsultarService;
import co.gov.sdp.spdd.core.pa.iservice.afsplanificaalerta.IAFSPlanificaAlertaRegistrarService;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionConsultarService;
import co.gov.sdp.spdd.core.pa.service.papgrogramacion.PAProgramacionConsultarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * Quartz que pasa la información de Seguimiento a reprogramación para ubicacion, indicadores y cronograma
 *
 * @author Freddy Sabogal
 * @version 1.0 05/08/2022
 */
public class TraspasoReproQuartzJob implements Job {

    @Autowired
    private SPDDLogger spddLogger;

    @Autowired
    IAFSPlanificaAlertaConsultarService iAFSPlanificaAlertaConsultarService;

    @Autowired
    IAFSPlanificaAlertaRegistrarService iafsPlanificaAlertaRegistrarService;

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

    private final TypeReference<List<PaAfsPlanificacionDTO>> typeBpProyInvPoblacionDTO = new TypeReference<List<PaAfsPlanificacionDTO>>() {
    };
    private final TypeReference<List<BpProyectoInversionDTO>> typeReferenceListBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
    };

    @Override
    public void execute(JobExecutionContext jobExecutionContext) throws JobExecutionException {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            mensajeLoggerSinConstantes("Inicia TraspasoReproQuartzJob: ", NHSPDDConstantes.SEVERIDAD_INFO, TraspasoReproQuartzJob.class);
            ReglaNegocioLsDTO reglaNegocioPlanificacionSeguimiento = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
            ReglaNegocioLsDTO reglaNegocioPlanificacionReprogramacion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION);
            procesarPlanificaciones(reglaNegocioPlanificacionSeguimiento, reglaNegocioPlanificacionReprogramacion, true);
            procesarPlanificaciones(reglaNegocioPlanificacionSeguimiento, reglaNegocioPlanificacionReprogramacion, false);
            mensajeLoggerSinConstantes("Termina TraspasoReproQuartzJob: ", NHSPDDConstantes.SEVERIDAD_INFO, TraspasoReproQuartzJob.class);
        } catch (Exception e) {
            mensajeLoggerSinConstantes("Error TraspasoReproQuartzJob: " + e, NHSPDDConstantes.SEVERIDAD_ERROR, TraspasoReproQuartzJob.class);
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        }
    }

    /**
     * Método que procesa la transferencia de información para planificaciones distritales
     *
     * @param reglaNegocioPlanificacionSeguimiento    regla negocio planificación seguimiento
     * @param reglaNegocioPlanificacionReprogramacion regla negocio planificacion reprogramacion
     * @param esEntidad                               true si es entidad, false si es localidad
     * @throws SpddExceptions SpddExceptions excepcion general de Segplan
     */
    private void procesarPlanificaciones(
            ReglaNegocioLsDTO reglaNegocioPlanificacionSeguimiento, ReglaNegocioLsDTO reglaNegocioPlanificacionReprogramacion,
            boolean esEntidad) throws SpddExceptions {
        PaAfsPlanificacionDTO filtro = new PaAfsPlanificacionDTO();
        filtro.setIdLsProceso(reglaNegocioPlanificacionSeguimiento.getValor());
        if (esEntidad) {
            ReglaNegocioLsDTO reglaNegocioPlanificacionDistrital = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_DISTRITAL);
            filtro.setIdLsTipoPlan(reglaNegocioPlanificacionDistrital.getValor());
        } else {
            ReglaNegocioLsDTO reglaNegocioPlanificacionLocal = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL);
            filtro.setIdLsTipoPlan(reglaNegocioPlanificacionLocal.getValor());
        }
        filtro.setTraspasoSumaRepro(false);
        filtro.setColumnaOrdenar("idPlanificacion");
        filtro.setTipoOrden("desc");
        GenericoDTO respuesta = iAFSPlanificaAlertaConsultarService
                .consultarTodosPaAfsPlanificacionfiltrardo(filtro);
        filtro.setTraspasoSumaRepro(null);
        filtro.setIdLsProceso(reglaNegocioPlanificacionReprogramacion.getValor());
        GenericoDTO respuestaRepro = iAFSPlanificaAlertaConsultarService
                .consultarTodosPaAfsPlanificacionfiltrardo(filtro);
        if (respuesta != null && respuesta.getLstObjectsDTO() != null && !respuesta.getLstObjectsDTO().isEmpty()
                && respuestaRepro != null && respuestaRepro.getLstObjectsDTO() != null && !respuestaRepro.getLstObjectsDTO().isEmpty()) {
            List<PaAfsPlanificacionDTO> listaPlanificaciones = objectMapper
                    .convertValue(respuesta.getLstObjectsDTO(), typeBpProyInvPoblacionDTO);
            PaAfsPlanificacionDTO planificacionSeguimiento = listaPlanificaciones.get(0);

            List<PaAfsPlanificacionDTO> listaPlanificacionesRepro = objectMapper
                    .convertValue(respuestaRepro.getLstObjectsDTO(), typeBpProyInvPoblacionDTO);
            PaAfsPlanificacionDTO planificacionReproDTO = listaPlanificacionesRepro.get(0);

            ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
            LocalDateTime fechaHoraActual = LocalDateTime.now(zonaHoraria);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);
            TypeReference<List<PaAfsPlanValidacionDTO>> typeListaPlanValidacion = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
            };
            ZonedDateTime fechaInicial = ZonedDateTime.parse(planificacionReproDTO.getFechaInicioEal() + " " + planificacionReproDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
            ZonedDateTime fechaFin = ZonedDateTime.parse(planificacionReproDTO.getFechaFinalEal() + " " + planificacionReproDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
            //Si la fecha y hora actual está en el rango de fechas de EAL
            if (fechaHoraActual.isBefore(fechaFin.toLocalDateTime()) && fechaHoraActual.isAfter(fechaInicial.toLocalDateTime())
                    || fechaHoraActual.isEqual(fechaFin.toLocalDateTime()) || fechaHoraActual.isEqual(fechaInicial.toLocalDateTime())) {
                GenericoDTO respuestaPlanValidacion = iAFSPlanificaAlertaConsultarService.consultarTodosPlanValidacionPorPlanificacionPublic(planificacionSeguimiento.getIdPlanificacion());
                List<PaAfsPlanValidacionDTO> listaPaAfsPlanValidacion = objectMapper.convertValue(respuestaPlanValidacion.getLstObjectsDTO(), typeListaPlanValidacion);
                for (PaAfsPlanValidacionDTO paAfsPlanValidacionDTO : listaPaAfsPlanValidacion) {
                    if (!paAfsPlanValidacionDTO.getValidado().equals(NHSPDDConstantes.PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO)) { // Si está en estado diferente a "Validado"
                        diferenteANoValidado(paAfsPlanValidacionDTO, planificacionSeguimiento, esEntidad);
                    }
                }
                sessionFacadePA.actualizarPaAfsPaAfsPlanificacionTraspasoSumaRepro(planificacionSeguimiento.getIdPlanificacion(), true);
            }
        }
    }

    /**
     * Método que realiza el procesamiento cuando la planificación es diferente a no validado
     *
     * @param paAfsPlanValidacionDTO   DTO del plan_validacion encontrado
     * @param planificacionSeguimiento DTO de la planificación encontrada
     * @param esEntidad                indica si es entidad o alcaldia
     * @throws SpddExceptions excepcion general
     */
    private void diferenteANoValidado(PaAfsPlanValidacionDTO paAfsPlanValidacionDTO, PaAfsPlanificacionDTO planificacionSeguimiento, boolean esEntidad) throws SpddExceptions {
        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        proyecto.setCodigoEntidad(paAfsPlanValidacionDTO.getCodigoEntidad());
        proyecto.setIdPlanDesarrollo(planificacionSeguimiento.getIdPlanDesarrollo());
        proyecto.setVigencia(planificacionSeguimiento.getVigencia());

        EntidadDTO entidad = sessionFacadeAFS.consultarEntidad(paAfsPlanValidacionDTO.getCodigoEntidad());
        proyecto.setEntidadDelegar(entidad);
        GenericoDTO genericoDTO = consultarProyectosAsociarPA(proyecto);

        List<BpProyectoInversionDTO> listaProyectos = objectMapper.convertValue(genericoDTO.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO);
        List<Long> idProyectosInversion = listaProyectos.stream().map(BpProyectoInversionDTO::getIdProyInversion).collect(Collectors.toList());
        for (Long idProyectoInversion : idProyectosInversion) {
            if (esEntidad) {
                sessionFacadePA.copiarSumaReprogramacionEntidad(idProyectoInversion, planificacionSeguimiento.getVigencia(), paAfsPlanValidacionDTO.getIdValidacion());
            } else {
                sessionFacadePA.copiarSumaReprogramacionAlcaldia(idProyectoInversion, planificacionSeguimiento.getVigencia(), paAfsPlanValidacionDTO.getIdValidacion());
            }
            sessionFacadePA.copiarSeguimientoCronograma(idProyectoInversion, planificacionSeguimiento.getVigencia(), paAfsPlanValidacionDTO.getIdValidacion());
        }
        sessionFacadePA.copiarSeguimientoIndicadores(planificacionSeguimiento.getVigencia());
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

        ReglaNegocioLsDTO reglaNegocioBpProyInvEstadoRegistrado = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);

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
        validacionEntidadDelegar(peticion, respuesta, peticionAux);
        HashMap<Long, BpProyectoInversionDTO> proyectosAgregados = new HashMap<>();

        TypeReference<List<BpProyectoInversionDTO>> typeBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> listaBpProyectoInversionDTO = objectMapper
                .convertValue(respuesta.getLstObjectsDTO(), typeBpProyectoInversionDTO);

        setApropiacionYReservasDeInformacionPresupuestalParaEntidadAL(respuesta, peticion);
        setPonderacionParaEntidadAL(respuesta, peticion);

        procesarProyectosEncontradosPA(listaBpProyectoInversionDTO, proyectosAgregados, peticion, respuesta);
        List<BpProyectoInversionDTO> listaBpProyectosAgregados = new ArrayList<>(
                proyectosAgregados.values());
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
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);
        return respuesta;
    }

    /**
     * Método que realiza las validaciones asociadas a si la entidad delega proyectos
     *
     * @param peticion    DTO con datos de peticion previos
     * @param respuesta   Generico con datos necesarios para procesamientos posteriores
     * @param peticionAux DTO con datos adicionales para validación respecto a delegación de proyectos
     * @throws SpddExceptions excepcion general
     */
    private void validacionEntidadDelegar(PaProyInvAsociadoDTO peticion, GenericoDTO respuesta, BpProyectoInversionDTO peticionAux) throws SpddExceptions {
        if (peticion.getEntidadDelegar() != null && peticion.getEntidadDelegar().getGestionProyectos() != null
                && peticion.getEntidadDelegar().getGestionProyectos() == 1) {
            List<ProyectosInversionUsuarioDTO> proyectosUsuario = sessionFacadeAFS.consultarProyectosInversionUsuarioPorId(peticion.getUsuarioFiltroProyectos());
            AtomicReference<List<BpProyectoInversionDTO>> atomicProyectos = new AtomicReference<>(new ArrayList<>());
            if (proyectosUsuario != null) {
                recorrerProyectosEncontrados(proyectosUsuario, peticionAux, atomicProyectos);
                respuesta.setTotal(Long.parseLong("" + atomicProyectos.get().size()));
                respuesta.setLstObjectsDTO(new ArrayList<>(atomicProyectos.get()));
            }
        } else {
            respuesta.setLstObjectsDTO(sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticionAux).getLstObjectsDTO());
            respuesta.setTotal(Long.parseLong("" + respuesta.getLstObjectsDTO().size()));
        }
    }

    /**
     * Método que consulta cada proyecto de inversion encontrado por usuario
     *
     * @param proyectosUsuario proyectos del usuario
     * @param peticionAux      DTO con datos adicionales a consultar
     * @param atomicProyectos  Lista atomica de proyectos de inversion validados
     */
    private void recorrerProyectosEncontrados(
            List<ProyectosInversionUsuarioDTO> proyectosUsuario, BpProyectoInversionDTO peticionAux,
            AtomicReference<List<BpProyectoInversionDTO>> atomicProyectos) {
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
    }

    /**
     * Método que procesa los proyectos encontrados para conocer si se asocian a PA
     *
     * @param listaBpProyectoInversionDTO Lista de proyectos de inversion encontrados
     * @param proyectosAgregados          Lista de proyectos a asignar
     * @param peticion                    DTO con datos de peticion
     * @param respuesta                   Generico con la respuesta generada del procesamiento
     * @throws SpddExceptions excepcion general
     */
    private void procesarProyectosEncontradosPA(
            List<BpProyectoInversionDTO> listaBpProyectoInversionDTO, HashMap<Long, BpProyectoInversionDTO> proyectosAgregados,
            PaProyInvAsociadoDTO peticion, GenericoDTO respuesta) throws SpddExceptions {
        for (BpProyectoInversionDTO bpProyectoInversionDTOAux : listaBpProyectoInversionDTO) {
            if (!proyectosAgregados.containsKey(bpProyectoInversionDTOAux.getCodigoProyecto())) {

                setApropiacionYReservasDeInformacionPresupuestalParaProyectoInversion(bpProyectoInversionDTOAux,
                        peticion);


                procesamientoProyectosEncontradosPA(bpProyectoInversionDTOAux, respuesta, proyectosAgregados);
            }
        }
    }

    /**
     * Método que realiza las validaciones necesarias para descartar proyectos que no pertenecen a PA
     *
     * @param bpProyectoInversionDTOAux proyecto de inversion a analizar
     * @param respuesta                 DTO con datos procesados previamente como total apropiacion y reservas
     * @param proyectosAgregados        lista de proyectos a agregar
     * @throws SpddExceptions excepcion general
     */
    private void procesamientoProyectosEncontradosPA(
            BpProyectoInversionDTO bpProyectoInversionDTOAux, GenericoDTO respuesta, HashMap<Long, BpProyectoInversionDTO> proyectosAgregados) throws SpddExceptions {
        if (bpProyectoInversionDTOAux.getProyectoInversionApropiacion() != null
                && bpProyectoInversionDTOAux.getProyectoInversionReservas() != null
                && respuesta.getTotalEntidadALApropiacion() != null
                && respuesta.getTotalEntidadALReservas() != null) {
            PaProyInvAsociadoDTO paProyInvAsociadoDTOAux = sessionFacadePA.consultarProyectoInversionAsociado(
                    bpProyectoInversionDTOAux.getCodigoProyecto(), bpProyectoInversionDTOAux.getCodigoEntidad(),
                    bpProyectoInversionDTOAux.getIdPlanDesarrolloDistrital());

            if (paProyInvAsociadoDTOAux.getIdPaProyInv() != null) {

                if (!paProyInvAsociadoDTOAux.getVersion().equals(bpProyectoInversionDTOAux.getVersion())) {
                    Long versionNuevaTemp = bpProyectoInversionDTOAux.getVersion();
                    BigDecimal totalReservas = bpProyectoInversionDTOAux.getProyectoInversionReservas();
                    BigDecimal totalApropiacion = bpProyectoInversionDTOAux.getProyectoInversionApropiacion();
                    String stringSector = bpProyectoInversionDTOAux.getStringSector();
                    String sectoresConcatenados = bpProyectoInversionDTOAux.getSectoresConcatenados();
                    bpProyectoInversionDTOAux = sessionFacadeBP
                            .consultarProyInvPorId(paProyInvAsociadoDTOAux.getIdProyInversion());
                    bpProyectoInversionDTOAux.setVersionNueva(versionNuevaTemp);
                    bpProyectoInversionDTOAux.setProyectoInversionApropiacion(totalApropiacion);
                    bpProyectoInversionDTOAux.setProyectoInversionReservas(totalReservas);
                    bpProyectoInversionDTOAux.setSectoresConcatenados(sectoresConcatenados);
                    bpProyectoInversionDTOAux.setStringSector(stringSector);
                }
                bpProyectoInversionDTOAux.setIdProyInvPa(paProyInvAsociadoDTOAux.getIdPaProyInv());
                bpProyectoInversionDTOAux
                        .setProyectoInversionPonderacion(paProyInvAsociadoDTOAux.getPonderacion());
            }

            proyectosAgregados.put(bpProyectoInversionDTOAux.getCodigoProyecto(), bpProyectoInversionDTOAux);
        }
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
     * @throws SpddExceptions SpddExceptions excepcion general de Segplan
     */
    private void setApropiacionYReservasDeInformacionPresupuestalParaProyectoInversion(
            BpProyectoInversionDTO bpProyectoInversionDTO, PaProyInvAsociadoDTO paProyInvAsociadoDTO)
            throws SpddExceptions {

        InformacionPresupuestalDTO infoPresupuestalDTO = new InformacionPresupuestalDTO();
        infoPresupuestalDTO.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto());
        infoPresupuestalDTO.setCodigoDistrital(paProyInvAsociadoDTO.getCodigoEntidad());
        infoPresupuestalDTO.setIdPlanDesarrollo(paProyInvAsociadoDTO.getIdPlanDesarrollo());
        infoPresupuestalDTO.setYear(paProyInvAsociadoDTO.getVigencia());
        infoPresupuestalDTO.setColumnaOrdenar("year");
        infoPresupuestalDTO.setTipoOrden("desc");

        GenericoDTO genericoInformacionPresupuestal = sessionFacadeAFS
                .consultarInformacionPresupuestalPorFiltro(infoPresupuestalDTO);

        if (!genericoInformacionPresupuestal.getLstObjectsDTO().isEmpty()) {
            BigDecimal proyectoInversionApropiacion = new BigDecimal(0);
            BigDecimal proyectoInversionReservas = new BigDecimal(0);

            TypeReference<List<InformacionPresupuestalDTO>> typeInformacionPresupuestalDTO = new TypeReference<List<InformacionPresupuestalDTO>>() {
            };
            List<InformacionPresupuestalDTO> listaInformacionPresupuestalDTO = objectMapper
                    .convertValue(genericoInformacionPresupuestal.getLstObjectsDTO(), typeInformacionPresupuestalDTO);

            if (listaInformacionPresupuestalDTO.get(0).getApropiacionDefinitiva() != null) {
                proyectoInversionApropiacion = proyectoInversionApropiacion
                        .add(listaInformacionPresupuestalDTO.get(0).getApropiacionDefinitiva());
            }
            if (listaInformacionPresupuestalDTO.get(0).getApropiacionReserva() != null) {
                proyectoInversionReservas = proyectoInversionReservas
                        .add(listaInformacionPresupuestalDTO.get(0).getApropiacionReserva());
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
     * @throws SpddExceptions SpddExceptions excepcion general de Segplan
     */
    private void setApropiacionYReservasDeInformacionPresupuestalParaEntidadAL(GenericoDTO respuesta,
                                                                               PaProyInvAsociadoDTO paProyInvAsociadoDTO) throws SpddExceptions {
        InformacionPresupuestalDTO infoPresupuestalDTO = new InformacionPresupuestalDTO();
        infoPresupuestalDTO.setCodigoDistrital(paProyInvAsociadoDTO.getCodigoEntidad());
        infoPresupuestalDTO.setIdPlanDesarrollo(paProyInvAsociadoDTO.getIdPlanDesarrollo());
        infoPresupuestalDTO.setYear(paProyInvAsociadoDTO.getVigencia());
        infoPresupuestalDTO.setColumnaOrdenar("year");
        infoPresupuestalDTO.setTipoOrden("desc");

        GenericoDTO genericoInformacionPresupuestal = sessionFacadeAFS
                .consultarInformacionPresupuestalPorFiltro(infoPresupuestalDTO);

        if (!genericoInformacionPresupuestal.getLstObjectsDTO().isEmpty()) {
            BigDecimal totalEntidadALApropiacion = new BigDecimal(0);
            BigDecimal totalEntidadALReservas = new BigDecimal(0);

            TypeReference<List<InformacionPresupuestalDTO>> typeInformacionPresupuestalDTO = new TypeReference<List<InformacionPresupuestalDTO>>() {
            };
            List<InformacionPresupuestalDTO> listaInformacionPresupuestalDTO = objectMapper
                    .convertValue(genericoInformacionPresupuestal.getLstObjectsDTO(), typeInformacionPresupuestalDTO);

            for (InformacionPresupuestalDTO informacionPresupuestalDTOAux : listaInformacionPresupuestalDTO) {
                if (informacionPresupuestalDTOAux.getApropiacionDefinitiva() != null) {
                    totalEntidadALApropiacion = totalEntidadALApropiacion
                            .add(informacionPresupuestalDTOAux.getApropiacionDefinitiva());
                }
                if (informacionPresupuestalDTOAux.getApropiacionReserva() != null) {
                    totalEntidadALReservas = totalEntidadALReservas
                            .add(informacionPresupuestalDTOAux.getApropiacionReserva());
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
     * @throws SpddExceptions SpddExceptions excepcion general de Segplan
     */
    private void setPonderacionParaEntidadAL(GenericoDTO respuesta, PaProyInvAsociadoDTO paProyInvAsociadoDTO)
            throws SpddExceptions {
        PaProyInvAsociadoDTO peticionAux = new PaProyInvAsociadoDTO();
        peticionAux.setCodigoEntidad(paProyInvAsociadoDTO.getCodigoEntidad());
        peticionAux.setIdPlanDesarrollo(paProyInvAsociadoDTO.getIdPlanDesarrollo());
        peticionAux.setVigencia(paProyInvAsociadoDTO.getVigencia());
        double ponderacionTotal = 0.0;

        GenericoDTO genericoProyectosAsociados = sessionFacadePA.consultarTodosPaProyInvAsociadofiltrardo(peticionAux);

        if (!genericoProyectosAsociados.getLstObjectsDTO().isEmpty()) {
            PaProyInvAsociadoDTO paProyInvAsociadoDTOAux = sessionFacadePA.consultarProyectoInversionAsociado(
                    paProyInvAsociadoDTO.getCodigoProyInv(), paProyInvAsociadoDTO.getCodigoEntidad(),
                    paProyInvAsociadoDTO.getIdPlanDesarrollo());

            TypeReference<List<PaProyInvAsociadoDTO>> typePaProyInvAsociadoDTO = new TypeReference<List<PaProyInvAsociadoDTO>>() {
            };
            List<PaProyInvAsociadoDTO> listaPaProyInvAsociadoDTO = objectMapper
                    .convertValue(genericoProyectosAsociados.getLstObjectsDTO(), typePaProyInvAsociadoDTO);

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
     * @param lenguaje              String que contiene el lenguaje del mensaje
     * @param getMsgCampoValidacion lista de mensaje de las validaciones
     */
    private void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta,
                                  PaqueteMensajeEnum paqueteMensaje, String lenguaje, List<CampoValidacionDTO> getMsgCampoValidacion) {
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, paqueteMensaje, lenguaje));
        respuesta.setLstCampoValidacion(getMsgCampoValidacion);
    }

    /**
     * Metodo privado que permite setiar los valores necesarios para el log.
     *
     * @param msgLogger      string que represente el mensaje que tendra el log
     * @param severidadLoger String que representa la severidad del log
     * @param nombreClase    String que representa el nombre de la clase donde se
     *                       presenta el log
     * @param lenguaje       String que contiene el lenguaje del mensaje
     */
    private void mensajeLogger(String msgLogger, String severidadLoger, Class<?> nombreClase, String lenguaje) {
        spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(msgLogger, lenguaje), severidadLoger, nombreClase);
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
