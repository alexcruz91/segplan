package co.gov.sdp.spdd.core.pa.service.seguimiento;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvActividadDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvMpIndDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.iservice.seguimiento.IPASeguimientoConsultarService;
import co.gov.sdp.spdd.core.reports.ReportsComponent;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaAfsPlanificacionRepo;
import co.gov.sdp.spdd.data.model.pa.*;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegMagHis;
import co.gov.sdp.spdd.data.model.view.VistaDatosUbicacion;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo PA
 * capitulo de Seguimiento. Permite que el controlador pueda utilizar los
 * servicios de Consultar
 *
 * @author Nicolas Zuluaga
 * @version 1.0 02/02/2021
 */
@Service
public class PASeguimientoConsultarService extends TipoReferenciaConversion implements IPASeguimientoConsultarService {

    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    IPaAfsPlanificacionRepo iPaAfsPlanificacionRepository;

    @Autowired
    ReportsComponent reportesComponent;

    @Autowired
    AuditoriaUtil auditoria;

    private static final String CONST_VALUE_OF = "The value of";
    private static final String CONST_ROUNDING = "after rounding is";

    @Override
    public GenericoDTO obtenerTodosPaCrpPorIdProyInversionFiltrado(String codigoEntidad, Long codigoProyeto, Long idActividad, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta;
        PaCrpDTO paCrpDTO = new PaCrpDTO();
        paCrpDTO.setCodigoEntidad(codigoEntidad);
        paCrpDTO.setCodigoProyecto(codigoProyeto);
        paCrpDTO.setVigencia(vigencia);
        respuesta = sessionFacadePA.obtenerTodosPaCrpPorIdProyInversionFiltrado(paCrpDTO);

        if (respuesta.getLstObjectsDTO() != null && !respuesta.getLstObjectsDTO().isEmpty()) {
            for (Object object : respuesta.getLstObjectsDTO()) {
                PaCrpDTO paCrpDTOresp = (PaCrpDTO) object;
                PaCrpActividadSegDTO respuestaActividad;
                if (idPlanValidacionAnterior.equals(0L)) {
                    respuestaActividad = sessionFacadePA.obtenerPaCrpActividadSegPorIdCrpSegIdActividad(paCrpDTOresp.getIdCrp(), idActividad);
                    respuestaActividad.setCompromisosString(String.valueOf(respuestaActividad.getCompromisos()));
                    respuestaActividad.setGirosString(String.valueOf(respuestaActividad.getGiros()));
                } else {
                    respuestaActividad = new PaCrpActividadSegDTO();
                    PaCrpActividadSegHisDTO respuestaHis = sessionFacadePA.obtenerPaCrpActividadSegPorIdCrpSegHis(paCrpDTOresp.getIdCrp(), idActividad, idPlanValidacionAnterior);
                    if (respuestaHis != null) {
                        respuestaActividad.setCompromisos(respuestaHis.getCompromisos());
                        respuestaActividad.setGiros(respuestaHis.getGiros());
                        respuestaActividad.setCompromisosString(String.valueOf(respuestaHis.getCompromisos()));
                        respuestaActividad.setGirosString(String.valueOf(respuestaHis.getGiros()));
                    }
                }
                paCrpDTOresp.setPaCrpActividadSeg(respuestaActividad);
            }
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_CRP_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarPaActUbiSegPobPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {
        GenericoDTO respuesta = obtenerGrupoEtarioPoridPoblacion(
                sessionFacadePA.consultarPaActUbiSegPorIdPaUbicacion(idPaUbicacion));
        if (respuesta.getLstObjectsDTO() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_CONSULTAR_SEGUIMIENTO_POBLACION_POR_ID_UBICACION,
                    PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_CONSULTAR_SEGUIMIENTO_POBLACION_POR_ID_UBICACION,
                    PaqueteMensajeEnum.ERRORES, null));
        }

        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Tarea Seg Por Id Tarea Filtrado
     *
     * @param peticion objeto PaTareaSegDTO
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPaTareaSegPorIdTareaFiltrado(PaTareaSegDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta;
        peticion.setColumnaOrdenar("mes");
        peticion.setTipoOrden("asc");
        if (peticion.getIdPlanValidacionAnterior().equals(0L)) {
            respuesta = sessionFacadePA.obtenerTodosPaTareaSegPorIdTareaFiltradoPorMesYEjecutado(peticion);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_CRT_SEG_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, null));
            PaCronogramaTareaSegDTO tarea = sessionFacadePA.consultarCronogramaTareaSegPorId(peticion.getIdTarea());
            ParametroGeneralDTO parametroGeneralDTO = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
            if (tarea.getHito() != null && tarea.getHito().equals(1L)) { //Si la tarea está marcada como hito
                respuesta.setTareaHito(true);
                List<PaCronogramaProgramSegDTO> listaProgramas = sessionFacadePA.consultarTodosPaCronogramaProgramaSegPorIdTareaYVigenciaPosterior(peticion.getIdTarea(), Long.parseLong(parametroGeneralDTO.getArgumento()));
                if (listaProgramas != null && !listaProgramas.isEmpty()) {
                    StringBuilder mesesConcatenados = new StringBuilder();
                    for (PaCronogramaProgramSegDTO programSegDTO : listaProgramas) {
                        if (programSegDTO.getValor() != null) {
                            mesesConcatenados.append(programSegDTO.getMes()).append(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                        }
                    }
                    if (mesesConcatenados.length() > 0) {
                        respuesta.setMesesProgramadosHito(appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(mesesConcatenados.toString(), NHSPDDConstantes.CARACTER_PUNTOYCOMA));
                    } else {
                        respuesta.setMesesProgramadosHito("");
                    }

                }
            } else {
                respuesta.setTareaHito(false);
                respuesta.setMesesProgramadosHito(null);
            }
        } else {
            respuesta = sessionFacadePA.obtenerTodosPaTareaSegPorIdTareaFiltradoPorMesYEjecutadoHis(peticion);
            if(!CollectionUtils.isEmpty(respuesta.getLstObjectsDTO())){
                List<PaTareaSegHisDTO> listaTareas = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaTareaSegHisDTO);
                listaTareas.sort(Comparator.comparing(PaTareaSegHisDTO::getIdSegTarea).reversed());
                List<PaTareaSegHisDTO> listaTareasRecientes = new ArrayList<>();
                List<Long> llaveSinRepetidos = new ArrayList<>();
                for(PaTareaSegHisDTO tarea: listaTareas){
                    Long llave = tarea.getMes();
                    if(!llaveSinRepetidos.contains(llave)){
                        listaTareasRecientes.add(tarea);
                        llaveSinRepetidos.add(llave);
                    }
                }
                respuesta.setLstObjectsDTO(new ArrayList<>(listaTareasRecientes));
            }
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_CRT_SEG_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, null));
            PaCronogramaTareaHisDTO tarea = sessionFacadePA.consultarCronogramaTareaPorIdHisValidacion(peticion.getIdTarea(), peticion.getIdPlanValidacionAnterior());
            ParametroGeneralDTO parametroGeneralDTO = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
            if (tarea.getHito() != null && tarea.getHito().equals(1L)) { //Si la tarea está marcada como hito
                respuesta.setTareaHito(true);
                List<PaCronogramaProgramaHisDTO> listaProgramas = sessionFacadePA.consultarTodosPaCronogramaProgramaSegPorIdTareaYVigenciaPosteriorHis(peticion.getIdTarea(), Long.parseLong(parametroGeneralDTO.getArgumento()), peticion.getIdPlanValidacionAnterior());
                if (listaProgramas != null && !listaProgramas.isEmpty()) {
                    StringBuilder mesesConcatenados = new StringBuilder();
                    for (PaCronogramaProgramaHisDTO programSegDTO : listaProgramas) {
                        if (programSegDTO.getValor() != null) {
                            mesesConcatenados.append(programSegDTO.getMes()).append(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                        }
                    }
                    if (mesesConcatenados.length() > 0) {
                        respuesta.setMesesProgramadosHito(appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(mesesConcatenados.toString(), NHSPDDConstantes.CARACTER_PUNTOYCOMA));
                    } else {
                        respuesta.setMesesProgramadosHito("");
                    }

                }
            } else {
                respuesta.setTareaHito(false);
                respuesta.setMesesProgramadosHito(null);
            }
        }
        return respuesta;
    }

    /**
     * Metodo que permite obtener Grupo Etario Por id Poblacion
     *
     * @param genericoDTO objeto de tipo GenericoDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    private GenericoDTO obtenerGrupoEtarioPoridPoblacion(GenericoDTO genericoDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        TypeReference<List<PaActUbiSegPobDTO>> typePaActUbiSegPob = new TypeReference<List<PaActUbiSegPobDTO>>() {
        };
        List<PaActUbiSegPobDTO> listaPoblacion = objectMapper.convertValue(genericoDTO.getLstObjectsDTO(),
                typePaActUbiSegPob);
        for (PaActUbiSegPobDTO paActUbiSegPobDTO : listaPoblacion) {
            PaActUbiEtarioDTO grupoEtario = sessionFacadePA
                    .obtenerGrupoEtarioPorIdUbiEtario(paActUbiSegPobDTO.getIdUbiEtario());
            paActUbiSegPobDTO.setNombreGrupoEtario(grupoEtario.getResultadoGrupoEtario());
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPoblacion));
        return respuesta;
    }

    @Override
    public PaCronogramaTareaDTO obtenerCronogramaSeguimientoTareas(Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanValidacionAnterior) throws SpddExceptions {

        PaCronogramaTareaDTO respuesta = new PaCronogramaTareaDTO();

        if (idPlanValidacionAnterior.equals(0L)) {
            GenericoDTO listaPaCronogramaTareaGenerica = obtenerActividadesPorTarea(sessionFacadePA
                    .obtenerPonderacionDeTareasDesagregarSeguimiento(idProyInversion, vigencia, idTipoTarea, idLsEstadoTarea));
            List<PaCronogramaTareaSegDTO> listaPaCronogramaTarea = objectMapper
                    .convertValue(listaPaCronogramaTareaGenerica.getLstObjectsDTO(), typeReferenceListPaCronogramaTareaSegDTO);

            GenericoDTO listaTareaSegGenerica;
            List<PaTareaSegDTO> listaTareaSeg;

            float sumatoriaTotal = 0F;

            for (PaCronogramaTareaSegDTO paCronogramaTareaDTO : listaPaCronogramaTarea) {
                listaTareaSegGenerica = sessionFacadePA.obtenerTodosPaTareaSegPorIdTarea(paCronogramaTareaDTO.getIdTarea());
                listaTareaSeg = objectMapper.convertValue(listaTareaSegGenerica.getLstObjectsDTO(),
                        typeReferenceListPaTareaSegDTO);
                Float sumatoriaEjecutado = 0F;
                for (PaTareaSegDTO paTareaSegDTO : listaTareaSeg) {
                    if (paTareaSegDTO.getEjecutado() != null) {
                        sumatoriaEjecutado += paTareaSegDTO.getEjecutado();
                    }
                }
                if (paCronogramaTareaDTO.getPonderacion() != null)
                    sumatoriaTotal += sumatoriaEjecutado * (paCronogramaTareaDTO.getPonderacion().floatValue() / 100f);

            }
            respuesta.setTotalEjecucionTareasProyecto(BigDecimal.valueOf(Double.parseDouble(String.valueOf(sumatoriaTotal))).setScale(2, RoundingMode.HALF_EVEN).floatValue());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_CRT_SEG_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, null));
        } else {
            GenericoDTO listaPaCronogramaTareaGenerica = obtenerActividadesPorTareaHis(sessionFacadePA
                    .obtenerPonderacionDeTareasDesagregarSeguimientoHis(idProyInversion, vigencia, idTipoTarea, idLsEstadoTarea, idPlanValidacionAnterior), idPlanValidacionAnterior);
            List<PaCronogramaTareaHisDTO> listaPaCronogramaTarea = objectMapper
                    .convertValue(listaPaCronogramaTareaGenerica.getLstObjectsDTO(), typeReferenceListPaCronogramaTareaHisDTO);

            GenericoDTO listaTareaSegGenerica;
            List<PaTareaSegHisDTO> listaTareaSeg;

            float sumatoriaTotal = 0F;

            for (PaCronogramaTareaHisDTO paCronogramaTareaDTO : listaPaCronogramaTarea) {
                listaTareaSegGenerica = sessionFacadePA.obtenerTodosPaTareaSegPorIdTareaHis(paCronogramaTareaDTO.getIdTarea(), idPlanValidacionAnterior);
                listaTareaSeg = objectMapper.convertValue(listaTareaSegGenerica.getLstObjectsDTO(),
                        typeReferenceListPaTareaSegHisDTO);
                Float sumatoriaEjecutado = 0F;
                for (PaTareaSegHisDTO paTareaSegDTO : listaTareaSeg) {
                    if (paTareaSegDTO.getEjecutado() != null) {
                        sumatoriaEjecutado += paTareaSegDTO.getEjecutado();
                    }
                }
                if (paCronogramaTareaDTO.getPonderacion() != null)
                    sumatoriaTotal += sumatoriaEjecutado * (paCronogramaTareaDTO.getPonderacion().floatValue() / 100f);

            }
            respuesta.setTotalEjecucionTareasProyecto(BigDecimal.valueOf(Double.parseDouble(String.valueOf(sumatoriaTotal))).setScale(2, RoundingMode.HALF_EVEN).floatValue());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_CRT_SEG_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYAnioFinanciacionParaEntidades(
            PaActUbiSegMagDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        if (peticion.getIdPaUbicacion() != null && peticion.getYearFinanciacion() != null) {
            if (peticion.getIdPlanValidacionAnterior().equals(0L)) {

                BigDecimal magnitudProgramadaAnterior = sessionFacadePA
                        .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacion(
                                peticion.getYearFinanciacion(), peticion.getYearFinanciacion() - 1L,
                                peticion.getIdPaUbicacion());

                BigDecimal recursosProgramadosAnterior = sessionFacadePA
                        .consultarRecursosDePaActUbiDesagregacionSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigencia(
                                peticion.getYearFinanciacion(), peticion.getYearFinanciacion() - 1L,
                                peticion.getIdPaUbicacion());

                BigDecimal magnitudProgramada = sessionFacadePA
                        .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacion(
                                peticion.getYearFinanciacion(), peticion.getYearFinanciacion(),
                                peticion.getIdPaUbicacion());

                BigDecimal recursosProgramados = sessionFacadePA
                        .consultarRecursosDePaActUbiDesagregacionSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigencia(
                                peticion.getYearFinanciacion(), peticion.getYearFinanciacion(),
                                peticion.getIdPaUbicacion());

                if (magnitudProgramadaAnterior == null) {
                    respuesta.setMagnitudStringVigAnterior("");
                } else {
                    respuesta.setMagnitudStringVigAnterior(magnitudProgramadaAnterior.toString());
                }
                if (magnitudProgramada == null) {
                    respuesta.setMagnitudStringVigActual("");
                } else {
                    respuesta.setMagnitudStringVigActual(magnitudProgramada.toString());
                }
                if (recursosProgramados == null) {
                    respuesta.setRecursosStringVigActual("");
                } else {
                    respuesta.setRecursosStringVigActual(recursosProgramados.toString());
                }
                if (recursosProgramadosAnterior == null) {
                    respuesta.setRecursosStringVigAnterior("");
                } else {
                    respuesta.setRecursosStringVigAnterior(recursosProgramadosAnterior.toString());
                }
                GenericoDTO genericoRespuesta = sessionFacadePA
                        .consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYAnioFinanciacion(peticion.getIdPaUbicacion(),
                                peticion.getYearFinanciacion());

                List<PaActUbiSegMagVigDTO> listaRespuesta = objectMapper.convertValue(genericoRespuesta.getLstObjectsDTO(),
                        typeReferenceListPaActUbiSegMagVigDTO);

                for (PaActUbiSegMagVigDTO paActUbiSegMagVigDTOTemp : listaRespuesta) {
                    // Agregar magnitud y recursos programados
                    magnitudProgramada = sessionFacadePA
                            .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacion(
                                    peticion.getYearFinanciacion(), paActUbiSegMagVigDTOTemp.getVigencia(),
                                    peticion.getIdPaUbicacion());
                    recursosProgramados = sessionFacadePA
                            .consultarRecursosDePaActUbiDesagregacionSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigencia(
                                    peticion.getYearFinanciacion(), paActUbiSegMagVigDTOTemp.getVigencia(),
                                    peticion.getIdPaUbicacion());

                    paActUbiSegMagVigDTOTemp.setMagnitudProgramada(
                            magnitudProgramada != null ? appCoreUtil.formateadorDecimalesToBigDecimal(magnitudProgramada)
                                    : null);
                    paActUbiSegMagVigDTOTemp.setMagnitudProgramadaString(
                            magnitudProgramada != null ? appCoreUtil.formateadorDecimales(magnitudProgramada) : "");
                    paActUbiSegMagVigDTOTemp.setRecursosProgramado(
                            recursosProgramados != null ? appCoreUtil.formateadorDecimalesToBigDecimal(recursosProgramados)
                                    : null);
                    paActUbiSegMagVigDTOTemp.setRecursosProgramadoString(
                            recursosProgramados != null ? appCoreUtil.formateadorDecimales(recursosProgramados) : "");

                    // calcular porcentajes
                    BigDecimal porcentajeMagnitudCont = paActUbiSegMagVigDTOTemp.getMagnitudCont() != null
                            && paActUbiSegMagVigDTOTemp.getMagnitudProgramada() != null
                            && paActUbiSegMagVigDTOTemp.getMagnitudProgramada().compareTo(BigDecimal.ZERO) != 0
                            ? paActUbiSegMagVigDTOTemp.getMagnitudCont()
                            .divide(paActUbiSegMagVigDTOTemp.getMagnitudProgramada(), 4, RoundingMode.HALF_EVEN)
                            .multiply(new BigDecimal(100))
                            : null;
                    BigDecimal porcentajeMagnitudEnt = paActUbiSegMagVigDTOTemp.getMagnitudEnt() != null
                            && paActUbiSegMagVigDTOTemp.getMagnitudProgramada() != null
                            && paActUbiSegMagVigDTOTemp.getMagnitudProgramada().compareTo(BigDecimal.ZERO) != 0
                            ? paActUbiSegMagVigDTOTemp.getMagnitudEnt()
                            .divide(paActUbiSegMagVigDTOTemp.getMagnitudProgramada(), 4, RoundingMode.HALF_EVEN)
                            .multiply(new BigDecimal(100))
                            : null;
                    BigDecimal porcentajeRecursos = paActUbiSegMagVigDTOTemp.getRecursos() != null
                            && paActUbiSegMagVigDTOTemp.getRecursosProgramado() != null
                            && paActUbiSegMagVigDTOTemp.getRecursosProgramado().compareTo(BigDecimal.ZERO) != 0
                            ? paActUbiSegMagVigDTOTemp.getRecursos().multiply(new BigDecimal(100))
                            .divide(paActUbiSegMagVigDTOTemp.getRecursosProgramado(), 4, RoundingMode.HALF_EVEN)
                            : null;
                    BigDecimal porcentajeGiros = paActUbiSegMagVigDTOTemp.getGiros() != null
                            && paActUbiSegMagVigDTOTemp.getRecursosProgramado() != null
                            && paActUbiSegMagVigDTOTemp.getRecursosProgramado().compareTo(BigDecimal.ZERO) != 0
                            ? paActUbiSegMagVigDTOTemp.getGiros().multiply(new BigDecimal(100))
                            .divide(paActUbiSegMagVigDTOTemp.getRecursosProgramado(), 4, RoundingMode.HALF_EVEN)
                            : null;

                    paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudCont(porcentajeMagnitudCont != null
                            ? appCoreUtil.formateadorDecimalesToBigDecimal(porcentajeMagnitudCont)
                            : null);
                    paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudContString(
                            porcentajeMagnitudCont != null ? appCoreUtil.formateadorDecimales(porcentajeMagnitudCont) : "");

                    paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudEnt(porcentajeMagnitudEnt != null
                            ? appCoreUtil.formateadorDecimalesToBigDecimal(porcentajeMagnitudEnt)
                            : null);
                    paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudEntString(
                            porcentajeMagnitudEnt != null ? appCoreUtil.formateadorDecimales(porcentajeMagnitudEnt) : "");

                    paActUbiSegMagVigDTOTemp.setPorcentajeRecursos(
                            porcentajeRecursos != null ? appCoreUtil.formateadorDecimalesToBigDecimal(porcentajeRecursos)
                                    : null);
                    paActUbiSegMagVigDTOTemp.setPorcentajeRecursosString(
                            porcentajeRecursos != null ? appCoreUtil.formateadorDecimales(porcentajeRecursos) : "");

                    paActUbiSegMagVigDTOTemp.setPorcentajeGiros(
                            porcentajeGiros != null ? appCoreUtil.formateadorDecimalesToBigDecimal(porcentajeGiros) : null);
                    paActUbiSegMagVigDTOTemp.setPorcentajeGirosString(
                            porcentajeGiros != null ? appCoreUtil.formateadorDecimales(porcentajeGiros) : "");

                }
                BigDecimal porcentajeAcumulado = calcularPorcentajeAcumulado(peticion.getIdPaUbicacion(), peticion.getYearFinanciacion());
                respuesta.setTotal1(porcentajeAcumulado);
                respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            } else {
                GenericoDTO genericoRespuesta = sessionFacadePA
                        .consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYAnioFinanciacionHis(peticion.getIdPaUbicacion(),
                                peticion.getYearFinanciacion(), peticion.getIdPlanValidacionAnterior());

                List<PaActUbiSegMagViHisDTO> listaRespuesta = objectMapper.convertValue(genericoRespuesta.getLstObjectsDTO(),
                        typeReferenceListPaActUbiSegMagViHisDTO);

                BigDecimal porcentajeAcumulado = new BigDecimal(BigInteger.ZERO);

                respuesta.setMagnitudStringVigAnterior("");
                respuesta.setMagnitudStringVigActual("");
                respuesta.setRecursosStringVigActual("");
                respuesta.setRecursosStringVigAnterior("");

                for (PaActUbiSegMagViHisDTO paActUbiSegMagVigDTOTemp : listaRespuesta) {
                    // Agregar magnitud y recursos programados
                    BigDecimal magnitudProgramada = sessionFacadePA
                            .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionHis(
                                    peticion.getYearFinanciacion(), paActUbiSegMagVigDTOTemp.getVigencia(),
                                    peticion.getIdPaUbicacion(), peticion.getIdPlanValidacionAnterior());
                    BigDecimal recursosProgramados = sessionFacadePA
                            .consultarRecursosDePaActUbiDesagregacionSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigenciaHis(
                                    peticion.getYearFinanciacion(), paActUbiSegMagVigDTOTemp.getVigencia(),
                                    peticion.getIdPaUbicacion(), peticion.getIdPlanValidacionAnterior());

                    paActUbiSegMagVigDTOTemp.setMagnitudProgramada(
                            magnitudProgramada != null ? appCoreUtil.formateadorDecimalesToBigDecimal(magnitudProgramada)
                                    : null);
                    paActUbiSegMagVigDTOTemp.setMagnitudProgramadaString(
                            magnitudProgramada != null ? appCoreUtil.formateadorDecimales(magnitudProgramada) : "");
                    paActUbiSegMagVigDTOTemp.setRecursosProgramado(
                            recursosProgramados != null ? appCoreUtil.formateadorDecimalesToBigDecimal(recursosProgramados)
                                    : null);
                    paActUbiSegMagVigDTOTemp.setRecursosProgramadoString(
                            recursosProgramados != null ? appCoreUtil.formateadorDecimales(recursosProgramados) : "");

                    // calcular porcentajes
                    BigDecimal porcentajeMagnitudCont = paActUbiSegMagVigDTOTemp.getMagnitudCont() != null
                            && paActUbiSegMagVigDTOTemp.getMagnitudProgramada() != null
                            && paActUbiSegMagVigDTOTemp.getMagnitudProgramada().compareTo(BigDecimal.ZERO) != 0
                            ? paActUbiSegMagVigDTOTemp.getMagnitudCont()
                            .divide(paActUbiSegMagVigDTOTemp.getMagnitudProgramada(), 4, RoundingMode.HALF_EVEN)
                            .multiply(new BigDecimal(100))
                            : null;
                    BigDecimal porcentajeMagnitudEnt = paActUbiSegMagVigDTOTemp.getMagnitudEnt() != null
                            && paActUbiSegMagVigDTOTemp.getMagnitudProgramada() != null
                            && paActUbiSegMagVigDTOTemp.getMagnitudProgramada().compareTo(BigDecimal.ZERO) != 0
                            ? paActUbiSegMagVigDTOTemp.getMagnitudEnt()
                            .divide(paActUbiSegMagVigDTOTemp.getMagnitudProgramada(), 4, RoundingMode.HALF_EVEN)
                            .multiply(new BigDecimal(100))
                            : null;
                    BigDecimal porcentajeRecursos = paActUbiSegMagVigDTOTemp.getRecursos() != null
                            && paActUbiSegMagVigDTOTemp.getRecursosProgramado() != null
                            && paActUbiSegMagVigDTOTemp.getRecursosProgramado().compareTo(BigDecimal.ZERO) != 0
                            ? paActUbiSegMagVigDTOTemp.getRecursos().multiply(new BigDecimal(100))
                            .divide(paActUbiSegMagVigDTOTemp.getRecursosProgramado(), 4, RoundingMode.HALF_EVEN)
                            : null;
                    BigDecimal porcentajeGiros = paActUbiSegMagVigDTOTemp.getGiros() != null
                            && paActUbiSegMagVigDTOTemp.getRecursosProgramado() != null
                            && paActUbiSegMagVigDTOTemp.getRecursosProgramado().compareTo(BigDecimal.ZERO) != 0
                            ? paActUbiSegMagVigDTOTemp.getGiros().multiply(new BigDecimal(100))
                            .divide(paActUbiSegMagVigDTOTemp.getRecursosProgramado(), 4, RoundingMode.HALF_EVEN)
                            : null;

                    paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudCont(porcentajeMagnitudCont != null
                            ? appCoreUtil.formateadorDecimalesToBigDecimal(porcentajeMagnitudCont)
                            : null);
                    paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudContString(
                            porcentajeMagnitudCont != null ? appCoreUtil.formateadorDecimales(porcentajeMagnitudCont) : "");

                    paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudEnt(porcentajeMagnitudEnt != null
                            ? appCoreUtil.formateadorDecimalesToBigDecimal(porcentajeMagnitudEnt)
                            : null);
                    paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudEntString(
                            porcentajeMagnitudEnt != null ? appCoreUtil.formateadorDecimales(porcentajeMagnitudEnt) : "");

                    paActUbiSegMagVigDTOTemp.setPorcentajeRecursos(
                            porcentajeRecursos != null ? appCoreUtil.formateadorDecimalesToBigDecimal(porcentajeRecursos)
                                    : null);
                    paActUbiSegMagVigDTOTemp.setPorcentajeRecursosString(
                            porcentajeRecursos != null ? appCoreUtil.formateadorDecimales(porcentajeRecursos) : "");

                    paActUbiSegMagVigDTOTemp.setPorcentajeGiros(
                            porcentajeGiros != null ? appCoreUtil.formateadorDecimalesToBigDecimal(porcentajeGiros) : null);
                    paActUbiSegMagVigDTOTemp.setPorcentajeGirosString(
                            porcentajeGiros != null ? appCoreUtil.formateadorDecimales(porcentajeGiros) : "");

                    //calcular suma porcentajes ejecutado acumulado
                    porcentajeAcumulado = porcentajeAcumulado.add(paActUbiSegMagVigDTOTemp.getPorcentajeRecursos()
                            != null ? paActUbiSegMagVigDTOTemp.getPorcentajeRecursos() : BigDecimal.ZERO);
                }

                respuesta.setTotal1(porcentajeAcumulado);
                respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    /**
     * Método que realiza el calculo de porcentaje de ejecución de la actividad.
     * Se realiza con base en la magnitud programada y la magnitud entregada.
     * Este calculo se realiza conforme al archivo de formulas de indicadores adaptandolo a actividades
     *
     * @param idPaUbicacion Ubicación que sirve para obtener la actividad a calcular
     * @param vigencia      vigencia para realizar los cálculos de avance acumulado por tipo de anualizacion
     * @return porcentaje obtenido
     * @throws SpddExceptions excepcion general asociada a consultas de sessionFacade
     */
    private BigDecimal calcularPorcentajeAcumulado(Long idPaUbicacion, Long vigencia) throws SpddExceptions {
        Long tipoAnualizacionActividadSuma = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_SUMA).getValor();
        Long tipoAnualizacionActividadCreciente = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_CRECI).getValor();
        Long tipoAnualizacionActividadDecreciente = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_DECRE).getValor();
        Long tipoAnualizacionActividadConstante = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_CONST).getValor();
        PaActUbicacionDTO ubicacionDTO = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(idPaUbicacion);
        PaActividadAsociadaDTO paActividadAsociadaDTO = sessionFacadePA.consultarPaActividadAsociadaPorIdPaActividad(ubicacionDTO.getIdPaActividad());
        BpProyInvActividadDTO actividadDTO = sessionFacadeBP.consultarBpProyInvActividadPorId(paActividadAsociadaDTO.getIdActividad());
        BigDecimal porcentajeEjecucion = null;
        if (paActividadAsociadaDTO.getIdLsTipoAnua().equals(tipoAnualizacionActividadSuma)) {
            porcentajeEjecucion = calcularPorcentajeTipologiaSuma(paActividadAsociadaDTO, vigencia);
        } else if (paActividadAsociadaDTO.getIdLsTipoAnua().equals(tipoAnualizacionActividadConstante)) {
            porcentajeEjecucion = calcularPorcentajeTipologiaConstante(paActividadAsociadaDTO, vigencia);
        } else if (paActividadAsociadaDTO.getIdLsTipoAnua().equals(tipoAnualizacionActividadCreciente)) {
            porcentajeEjecucion = calcularPorcentajeTipologiaCreciente(actividadDTO, paActividadAsociadaDTO, vigencia);
        } else if (paActividadAsociadaDTO.getIdLsTipoAnua().equals(tipoAnualizacionActividadDecreciente)) {
            porcentajeEjecucion = calcularPorcentajeTipologiaDecreciente(actividadDTO, paActividadAsociadaDTO, vigencia);
        }
        return porcentajeEjecucion;
    }

    /**
     * Método que realiza el calculo transcurrido para tipologia suma
     *
     * @param actividadAsociadaDTO actividad a la cual se le realizarán los calculos respectivos
     * @param vigencia             vigencia para calcular el transcurrido
     * @return porcentaje de ejecucion obtenido
     * @throws SpddExceptions excepcion general para consultas a base de datos
     */
    private BigDecimal calcularPorcentajeTipologiaSuma(PaActividadAsociadaDTO actividadAsociadaDTO, Long vigencia) throws SpddExceptions {
        BigDecimal magnitudEntregada =
                sessionFacadePA.consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorIgualYearFinanciacion(
                        actividadAsociadaDTO.getIdPaActividad(), vigencia);
        BigDecimal magnitudProgramadaPlan =
                sessionFacadePA.consultarSumatoriaDeMagnitudDesagregacionPorPaActividad(actividadAsociadaDTO.getIdPaActividad());
        if (magnitudEntregada == null || magnitudProgramadaPlan == null || magnitudProgramadaPlan.compareTo(new BigDecimal(0)) == 0) {
            return new BigDecimal(0);
        }
        return magnitudEntregada.divide(magnitudProgramadaPlan, 2, RoundingMode.HALF_EVEN).multiply(new BigDecimal(100));
    }

    /**
     * Método que realiza el calculo transcurrido para tipologia constante
     *
     * @param actividadAsociadaDTO actividad a la cual se le realizarán los calculos respectivos
     * @param vigencia             vigencia para calcular el transcurrido
     * @return porcentaje de ejecucion obtenido
     * @throws SpddExceptions excepcion general para consultas a base de datos
     */
    private BigDecimal calcularPorcentajeTipologiaConstante(PaActividadAsociadaDTO actividadAsociadaDTO, Long vigencia) throws SpddExceptions {
        List<BigDecimal> resultados =
                sessionFacadePA.consultarPromedioProgramadoPorPaActividad(actividadAsociadaDTO.getIdPaActividad());
        BigDecimal promedioMagnitudProgramada = resultados.get(0);
        BigDecimal promedioMagnitudEntregada =
                sessionFacadePA.consultarPromedioMagEntregadaPorPaActividad(
                        actividadAsociadaDTO.getIdPaActividad(), resultados.get(1).intValue());
        if (promedioMagnitudEntregada == null || promedioMagnitudProgramada == null || promedioMagnitudProgramada.compareTo(new BigDecimal(0)) == 0) {
            return new BigDecimal(0);
        }
        return promedioMagnitudEntregada.divide(promedioMagnitudProgramada, 2, RoundingMode.HALF_EVEN).multiply(new BigDecimal(100));
    }

    /**
     * Método que realiza el calculo transcurrido para tipologia creciente
     *
     * @param actividadDTO           actividad en BP para conocer si tiene linea base
     * @param paActividadAsociadaDTO actividad a la cual se le realizarán los calculos respectivos
     * @param vigencia               vigencia para calcular el transcurrido
     * @return porcentaje de ejecucion obtenido
     * @throws SpddExceptions excepcion general para consultas a base de datos
     */
    private BigDecimal calcularPorcentajeTipologiaCreciente(BpProyInvActividadDTO actividadDTO, PaActividadAsociadaDTO paActividadAsociadaDTO, Long vigencia) throws SpddExceptions {
        BigDecimal magnitudProgramadaPlan =
                sessionFacadePA.consultarUltimaMagnitudProgramadaPorPaActividad(paActividadAsociadaDTO.getIdPaActividad());
        BigDecimal ultimaMagnitudEntregada =
                sessionFacadePA.consultarUltimaMagnitudEntregadaPorPaActividad(paActividadAsociadaDTO.getIdPaActividad());
        if (StringUtils.isEmpty(actividadDTO.getLineaBase())) { //Si no tiene linea base
            if (ultimaMagnitudEntregada == null || magnitudProgramadaPlan == null || magnitudProgramadaPlan.compareTo(new BigDecimal(0)) == 0) {
                return new BigDecimal(0);
            }
        } else { //Si tiene linea base
            BigDecimal lineaBase = new BigDecimal(actividadDTO.getLineaBase());
            if (magnitudProgramadaPlan == null) {
                magnitudProgramadaPlan = new BigDecimal(0);
            } else {
                magnitudProgramadaPlan = magnitudProgramadaPlan.subtract(lineaBase);
            }
            if (ultimaMagnitudEntregada == null) {
                ultimaMagnitudEntregada = new BigDecimal(0);
            } else {
                ultimaMagnitudEntregada = ultimaMagnitudEntregada.subtract(lineaBase);
            }
            if (magnitudProgramadaPlan.compareTo(new BigDecimal(0)) == 0) {
                return new BigDecimal(0);
            }
        }
        return ultimaMagnitudEntregada.divide(magnitudProgramadaPlan, 2, RoundingMode.HALF_EVEN).multiply(new BigDecimal(100));
    }

    /**
     * Método que realiza el calculo transcurrido para tipologia creciente
     *
     * @param actividadDTO           actividad en BP para conocer si tiene linea base
     * @param paActividadAsociadaDTO actividad a la cual se le realizarán los calculos respectivos
     * @param vigencia               vigencia para calcular el transcurrido
     * @return porcentaje de ejecucion obtenido
     * @throws SpddExceptions excepcion general para consultas a base de datos
     */
    private BigDecimal calcularPorcentajeTipologiaDecreciente(BpProyInvActividadDTO actividadDTO, PaActividadAsociadaDTO paActividadAsociadaDTO, Long vigencia) throws SpddExceptions {
        BigDecimal magnitudProgramadaPlan =
                sessionFacadePA.consultarUltimaMagnitudProgramadaPorPaActividad(paActividadAsociadaDTO.getIdPaActividad());
        BigDecimal ultimaMagnitudEntregada =
                sessionFacadePA.consultarUltimaMagnitudEntregadaPorPaActividad(paActividadAsociadaDTO.getIdPaActividad());
        if (StringUtils.isEmpty(actividadDTO.getLineaBase())) { //Si no tiene linea base
            if (ultimaMagnitudEntregada == null || magnitudProgramadaPlan == null || ultimaMagnitudEntregada.compareTo(new BigDecimal(0)) == 0) {
                return new BigDecimal(0);
            }
            return magnitudProgramadaPlan.divide(ultimaMagnitudEntregada, 2, RoundingMode.HALF_EVEN).multiply(new BigDecimal(100));
        } else { //Si tiene linea base
            BigDecimal lineaBase = new BigDecimal(actividadDTO.getLineaBase());
            if (magnitudProgramadaPlan == null) {
                magnitudProgramadaPlan = new BigDecimal(0);
            } else {
                magnitudProgramadaPlan = lineaBase.subtract(magnitudProgramadaPlan);
            }
            if (ultimaMagnitudEntregada == null) {
                ultimaMagnitudEntregada = new BigDecimal(0);
            } else {
                ultimaMagnitudEntregada = lineaBase.subtract(ultimaMagnitudEntregada);
            }
            if (magnitudProgramadaPlan.compareTo(new BigDecimal(0)) == 0) {
                return new BigDecimal(0);
            }
        }
        if (ultimaMagnitudEntregada.compareTo(new BigDecimal(0)) < 0 || magnitudProgramadaPlan.compareTo(new BigDecimal(0)) < 0) {
            return new BigDecimal(0);
        }
        return ultimaMagnitudEntregada.divide(magnitudProgramadaPlan, 2, RoundingMode.HALF_EVEN).multiply(new BigDecimal(100));
    }

    @Override
    public PaActUbiSegMagDTO consultarPaActUbiSegMagPorId(Long idUbiSeg) throws SpddExceptions {
        PaActUbiSegMagDTO respuesta = new PaActUbiSegMagDTO();

        if (idUbiSeg != null) {
            respuesta = sessionFacadePA.consultarPaActUbiSegMagPorId(idUbiSeg);

            if (respuesta != null && respuesta.getIdUbiSeg() != null) {
                GenericoDTO genericoPaActUbiSegMagVigDTO = sessionFacadePA
                        .consultarTodosPaActUbiSegMagVigPorIdUbiSeg(respuesta.getIdUbiSeg());
                List<PaActUbiSegMagVigDTO> listaPaActUbiSegMagVigDTO = objectMapper.convertValue(
                        genericoPaActUbiSegMagVigDTO.getLstObjectsDTO(), typeReferenceListPaActUbiSegMagVigDTO);

                StringBuilder vigenciaConcatenadas = new StringBuilder();
                StringBuilder magnitudEntConcatenadas = new StringBuilder();
                StringBuilder magnitudContConcatenadas = new StringBuilder();
                StringBuilder recursosConcatenados = new StringBuilder();
                StringBuilder girosConcatados = new StringBuilder();
                StringBuilder idLsCondicionConcatados = new StringBuilder();
                String concatenador = "";

                for (PaActUbiSegMagVigDTO paActUbiSegMagVigDTOTemp : listaPaActUbiSegMagVigDTO) {
                    vigenciaConcatenadas.append(
                            String.format("%s%s", concatenador, paActUbiSegMagVigDTOTemp.getVigencia().toString()));
                    magnitudEntConcatenadas.append(
                            String.format("%s%s", concatenador, paActUbiSegMagVigDTOTemp.getMagnitudEntString()));

                    magnitudContConcatenadas.append(paActUbiSegMagVigDTOTemp.getMagnitudCont() != null
                            ? String.format("%s%s", concatenador, paActUbiSegMagVigDTOTemp.getMagnitudContString())
                            : "");
                    recursosConcatenados.append(paActUbiSegMagVigDTOTemp.getRecursos() != null
                            ? String.format("%s%s", concatenador, paActUbiSegMagVigDTOTemp.getRecursosString())
                            : "");
                    girosConcatados.append(paActUbiSegMagVigDTOTemp.getGiros() != null
                            ? String.format("%s%s", concatenador, paActUbiSegMagVigDTOTemp.getGirosString())
                            : "");
                    idLsCondicionConcatados.append(paActUbiSegMagVigDTOTemp.getIdLsCondicion() != null
                            ? String.format("%s%s", concatenador, paActUbiSegMagVigDTOTemp.getIdLsCondicion())
                            : "");
                    concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                }

                respuesta.setVigenciaConcatenadas(vigenciaConcatenadas.toString());
                respuesta.setMagnitudEntConcatenadas(magnitudEntConcatenadas.toString());
                respuesta.setMagnitudContConcatenadas(magnitudContConcatenadas.toString());
                respuesta.setRecursosConcatenados(recursosConcatenados.toString());
                respuesta.setGirosConcatados(girosConcatados.toString());
                respuesta.setIdLsCondicionConcatados(idLsCondicionConcatados.toString());

                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);

            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }

        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    @Override
    public PaActUbiSegMagDTO obtenerObservacionPorIdPaUbicacion(Long idPaUbicacion, Long idPlanValidacionAnterior, Long idPlanificacion) throws SpddExceptions {
        if (idPlanValidacionAnterior.equals(0L)) {
            List<PaActUbiSegMagDTO> paActUbiSegMagDTO = sessionFacadePA.obtenerObservacionPorIdPaUbicacionYIdPlanificacion(idPaUbicacion, idPlanificacion);
            if (paActUbiSegMagDTO != null && !paActUbiSegMagDTO.isEmpty()) {
                return paActUbiSegMagDTO.get(0);
            } else {
                return new PaActUbiSegMagDTO();
            }
        } else {
            List<PaActUbiSegMagHisDTO> paActUbiSegMagDTO = sessionFacadePA.obtenerObservacionPorIdPaUbicacionHis(idPaUbicacion, idPlanValidacionAnterior);
            if (paActUbiSegMagDTO != null && !paActUbiSegMagDTO.isEmpty()) {
                PaActUbiSegMagDTO respuesta = new PaActUbiSegMagDTO();
                respuesta.setObservacion(paActUbiSegMagDTO.get(0).getObservacion());
                return respuesta;
            } else {
                return new PaActUbiSegMagDTO();
            }
        }
    }

    @Override
    public PaActUbiSegMagDTO consultarConsolidadoDeMaginitudPorActividad(PaActUbiSegMagDTO peticion)
            throws SpddExceptions {
        PaActUbiSegMagDTO respuesta = new PaActUbiSegMagDTO();

        if (peticion.getIdPaActividad() != null && peticion.getYearFinanciacion() != null) {
            if (peticion.getIdPlanValidacionAnterior().equals(0L)) {
                PaActividadAsociadaDTO paActividadAsociadaDTO = sessionFacadePA
                        .consultarPaActividadAsociadaPorIdPaActividad(peticion.getIdPaActividad());
                BpProyInvActividadDTO bpProyInvActividadDTO = sessionFacadeBP
                        .consultarBpProyInvActividadPorId(paActividadAsociadaDTO.getIdActividad());
                BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                        .consultarProyInvPorId(bpProyInvActividadDTO.getIdProyInversion());
                PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
                Long yearInicio = new Long(pddDTO.getYearInicio());

                String yearsString = "";
                if (yearInicio.equals(peticion.getYearFinanciacion())) {
                    yearsString = String.format(NHSPDDConstantes.STRING_FORMAT_DSD, peticion.getYearFinanciacion(),
                            NHSPDDConstantes.CARACTER_PUNTOYCOMA, -1);
                } else {
                    yearsString = String.format(NHSPDDConstantes.STRING_FORMAT_DSD, (peticion.getYearFinanciacion() - 1L),
                            NHSPDDConstantes.CARACTER_PUNTOYCOMA, peticion.getYearFinanciacion());
                }

                String[] yearsArreglo = yearsString.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                StringBuilder consolidadosMagnitudContConcatenada = new StringBuilder();
                StringBuilder consolidadosMagnitudEntConcatenada = new StringBuilder();
                String concatenadorMagnitudCont = "";
                String concatenadorMagnitudEnt = "";
                for (String yearTemp : yearsArreglo) {
                    if (!yearTemp.equals("-1")) {
                        List<String> maginitudeContratadaYMagnitudEntregadaString = sessionFacadePA
                                .obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigencia(
                                        peticion.getYearFinanciacion(), peticion.getIdPaActividad(), new Long(yearTemp));

                        List<BigDecimal> maginitudeContratadaYMagnitudEntregada = new ArrayList<>();
                        String[] magnitudes = maginitudeContratadaYMagnitudEntregadaString.get(0).split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                        if (magnitudes.length > 0) {
                            BigDecimal magnitudCont = new BigDecimal(StringUtils.isNotEmpty(magnitudes[0]) ? magnitudes[0].replace(",", ".") : "0");
                            maginitudeContratadaYMagnitudEntregada.add(magnitudCont);
                            if (magnitudes.length > 1) {
                                BigDecimal magnitudEnt = new BigDecimal(StringUtils.isNotEmpty(magnitudes[1]) ? magnitudes[1].replace(",", ".") : "0");
                                maginitudeContratadaYMagnitudEntregada.add(magnitudEnt);
                            }
                        } else {
                            maginitudeContratadaYMagnitudEntregada.add(null);
                            maginitudeContratadaYMagnitudEntregada.add(null);
                        }

                        if (maginitudeContratadaYMagnitudEntregada.get(0) != null) {
                            consolidadosMagnitudContConcatenada.append(String.format("%s%s", concatenadorMagnitudCont,
                                    appCoreUtil.formateadorDecimales(maginitudeContratadaYMagnitudEntregada.get(0))));
                        }
                        concatenadorMagnitudCont = NHSPDDConstantes.CARACTER_PUNTOYCOMA;

                        if (maginitudeContratadaYMagnitudEntregada.size() > 1 && maginitudeContratadaYMagnitudEntregada.get(1) != null) {
                            consolidadosMagnitudEntConcatenada.append(String.format("%s%s", concatenadorMagnitudEnt,
                                    appCoreUtil.formateadorDecimales(maginitudeContratadaYMagnitudEntregada.get(1))));
                        }
                        concatenadorMagnitudEnt = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                    } else {
                        concatenadorMagnitudCont = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                        concatenadorMagnitudEnt = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                    }
                }

                respuesta.setVigenciaConcatenadas(yearsString);
                respuesta.setMagnitudContConcatenadas(consolidadosMagnitudContConcatenada.toString());
                respuesta.setMagnitudEntConcatenadas(consolidadosMagnitudEntConcatenada.toString());
            } else {
                PaActividadAsociadaHisDTO paActividadAsociadaDTO = sessionFacadePA
                        .consultarPaActividadAsociadaPorIdPaActividadHisValidacion(peticion.getIdPaActividad(), peticion.getIdPlanValidacionAnterior());
                BpProyInvActividadDTO bpProyInvActividadDTO = sessionFacadeBP
                        .consultarBpProyInvActividadPorId(paActividadAsociadaDTO.getIdActividad());
                BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                        .consultarProyInvPorId(bpProyInvActividadDTO.getIdProyInversion());
                PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
                Long yearInicio = new Long(pddDTO.getYearInicio());

                String yearsString = "";
                if (yearInicio.equals(peticion.getYearFinanciacion())) {
                    yearsString = String.format(NHSPDDConstantes.STRING_FORMAT_DSD, -1L,
                            NHSPDDConstantes.CARACTER_PUNTOYCOMA, yearInicio);
                } else {
                    yearsString = String.format(NHSPDDConstantes.STRING_FORMAT_DSD, (peticion.getYearFinanciacion() - 1L),
                            NHSPDDConstantes.CARACTER_PUNTOYCOMA, peticion.getYearFinanciacion());
                }

                String[] yearsArreglo = yearsString.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                StringBuilder consolidadosMagnitudContConcatenada = new StringBuilder();
                StringBuilder consolidadosMagnitudEntConcatenada = new StringBuilder();
                String concatenadorMagnitudCont = "";
                String concatenadorMagnitudEnt = "";
                for (String yearTemp : yearsArreglo) {
                    if (!yearTemp.equals("-1")) {
                        List<String> maginitudeContratadaYMagnitudEntregadaString = sessionFacadePA
                                .obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigenciaHis(
                                        peticion.getYearFinanciacion(), peticion.getIdPaActividad(), new Long(yearTemp), peticion.getIdPlanValidacionAnterior());

                        List<BigDecimal> maginitudeContratadaYMagnitudEntregada = new ArrayList<>();
                        String[] magnitudes = maginitudeContratadaYMagnitudEntregadaString.get(0).split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                        if (magnitudes.length > 0) {
                            BigDecimal magnitudCont = new BigDecimal(StringUtils.isNotEmpty(magnitudes[0]) ? magnitudes[0].replace(",", ".") : "0");
                            maginitudeContratadaYMagnitudEntregada.add(magnitudCont);
                            if (magnitudes.length > 1) {
                                BigDecimal magnitudEnt = new BigDecimal(StringUtils.isNotEmpty(magnitudes[1]) ? magnitudes[1].replace(",", ".") : "0");
                                maginitudeContratadaYMagnitudEntregada.add(magnitudEnt);
                            }
                        } else {
                            maginitudeContratadaYMagnitudEntregada.add(null);
                            maginitudeContratadaYMagnitudEntregada.add(null);
                        }

                        if (maginitudeContratadaYMagnitudEntregada.get(0) != null) {
                            consolidadosMagnitudContConcatenada.append(String.format("%s%s", concatenadorMagnitudCont,
                                    appCoreUtil.formateadorDecimales(maginitudeContratadaYMagnitudEntregada.get(0))));
                        }
                        concatenadorMagnitudCont = NHSPDDConstantes.CARACTER_PUNTOYCOMA;

                        if (maginitudeContratadaYMagnitudEntregada.size() > 1 && maginitudeContratadaYMagnitudEntregada.get(1) != null) {
                            consolidadosMagnitudEntConcatenada.append(String.format("%s%s", concatenadorMagnitudEnt,
                                    appCoreUtil.formateadorDecimales(maginitudeContratadaYMagnitudEntregada.get(1))));
                        }
                        concatenadorMagnitudEnt = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                    } else {
                        concatenadorMagnitudCont = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                        concatenadorMagnitudEnt = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                    }

                }

                respuesta.setVigenciaConcatenadas(yearsString);
                respuesta.setMagnitudContConcatenadas(consolidadosMagnitudContConcatenada.toString());
                respuesta.setMagnitudEntConcatenadas(consolidadosMagnitudEntConcatenada.toString());
            }

            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);

        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    @Override
    public PaActUbiSegMagVigDTO cosultarConsolidadoDeRecursosPorActividad(PaActUbiSegMagDTO peticion)
            throws SpddExceptions {
        PaActUbiSegMagVigDTO respuesta = new PaActUbiSegMagVigDTO();

        if (peticion.getIdPaActividad() != null && peticion.getYearFinanciacion() != null) {
            if (peticion.getIdPlanValidacionAnterior().equals(0L)) {
                PaActividadAsociadaDTO paActividadAsociadaDTO = sessionFacadePA
                        .consultarPaActividadAsociadaPorIdPaActividad(peticion.getIdPaActividad());
                BpProyInvActividadDTO bpProyInvActividadDTO = sessionFacadeBP
                        .consultarBpProyInvActividadPorId(paActividadAsociadaDTO.getIdActividad());
                BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                        .consultarProyInvPorId(bpProyInvActividadDTO.getIdProyInversion());
                PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
                Long yearInicio = new Long(pddDTO.getYearInicio());

                Long yearVigenciaActual = peticion.getYearFinanciacion();
                Long yearReserva = null;
                if (!yearInicio.equals(peticion.getYearFinanciacion())) {
                    yearReserva = peticion.getYearFinanciacion() - 1L;
                }

                BigDecimal consolidadoRecursosEjecutadosRerserva = yearReserva != null ? sessionFacadePA
                        .obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigencia(
                                peticion.getYearFinanciacion(), peticion.getIdPaActividad(), yearReserva)
                        : null;
                BigDecimal consolidadoRecursosEjecutadosVigenciaActual = yearVigenciaActual != null ? sessionFacadePA
                        .obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigencia(
                                peticion.getYearFinanciacion(), peticion.getIdPaActividad(), yearVigenciaActual)
                        : null;
                BigDecimal consolidadoGirosVigenciaActual = yearVigenciaActual != null
                        ? sessionFacadePA
                        .obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigencia(
                                peticion.getYearFinanciacion(), peticion.getIdPaActividad(), yearVigenciaActual)
                        : null;

                respuesta.setRecursosReservas(consolidadoRecursosEjecutadosRerserva != null
                        ? appCoreUtil.formateadorDecimalesToBigDecimal(consolidadoRecursosEjecutadosRerserva)
                        : null);
                respuesta.setRecursosReservasString(consolidadoRecursosEjecutadosRerserva != null
                        ? appCoreUtil.formateadorDecimales(consolidadoRecursosEjecutadosRerserva)
                        : "");
                respuesta.setRecursos(consolidadoRecursosEjecutadosVigenciaActual != null
                        ? appCoreUtil.formateadorDecimalesToBigDecimal(consolidadoRecursosEjecutadosVigenciaActual)
                        : null);
                respuesta.setRecursosString(consolidadoRecursosEjecutadosVigenciaActual != null
                        ? appCoreUtil.formateadorDecimales(consolidadoRecursosEjecutadosVigenciaActual)
                        : "");
                respuesta.setGiros(consolidadoGirosVigenciaActual != null
                        ? appCoreUtil.formateadorDecimalesToBigDecimal(consolidadoGirosVigenciaActual)
                        : null);
                respuesta.setGirosString(consolidadoGirosVigenciaActual != null
                        ? appCoreUtil.formateadorDecimales(consolidadoGirosVigenciaActual)
                        : "");
            } else {
                PaActividadAsociadaHisDTO paActividadAsociadaDTO = sessionFacadePA
                        .consultarPaActividadAsociadaPorIdPaActividadHisValidacion(peticion.getIdPaActividad(), peticion.getIdPlanValidacionAnterior());
                BpProyInvActividadDTO bpProyInvActividadDTO = sessionFacadeBP
                        .consultarBpProyInvActividadPorId(paActividadAsociadaDTO.getIdActividad());
                BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                        .consultarProyInvPorId(bpProyInvActividadDTO.getIdProyInversion());
                PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
                Long yearInicio = new Long(pddDTO.getYearInicio());

                Long yearVigenciaActual = peticion.getYearFinanciacion();
                Long yearReserva = null;
                if (!yearInicio.equals(peticion.getYearFinanciacion())) {
                    yearReserva = peticion.getYearFinanciacion() - 1L;
                }

                BigDecimal consolidadoRecursosEjecutadosRerserva = yearReserva != null ? sessionFacadePA
                        .obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigenciaHis(
                                peticion.getYearFinanciacion(), peticion.getIdPaActividad(), yearReserva, peticion.getIdPlanValidacionAnterior())
                        : null;
                BigDecimal consolidadoRecursosEjecutadosVigenciaActual = yearVigenciaActual != null ? sessionFacadePA
                        .obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigenciaHis(
                                peticion.getYearFinanciacion(), peticion.getIdPaActividad(), yearVigenciaActual, peticion.getIdPlanValidacionAnterior())
                        : null;
                BigDecimal consolidadoGirosVigenciaActual = yearVigenciaActual != null
                        ? sessionFacadePA
                        .obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigenciaHis(
                                peticion.getYearFinanciacion(), peticion.getIdPaActividad(), yearVigenciaActual, peticion.getIdPlanValidacionAnterior())
                        : null;

                respuesta.setRecursosReservas(consolidadoRecursosEjecutadosRerserva != null
                        ? appCoreUtil.formateadorDecimalesToBigDecimal(consolidadoRecursosEjecutadosRerserva)
                        : null);
                respuesta.setRecursosReservasString(consolidadoRecursosEjecutadosRerserva != null
                        ? appCoreUtil.formateadorDecimales(consolidadoRecursosEjecutadosRerserva)
                        : "");
                respuesta.setRecursos(consolidadoRecursosEjecutadosVigenciaActual != null
                        ? appCoreUtil.formateadorDecimalesToBigDecimal(consolidadoRecursosEjecutadosVigenciaActual)
                        : null);
                respuesta.setRecursosString(consolidadoRecursosEjecutadosVigenciaActual != null
                        ? appCoreUtil.formateadorDecimales(consolidadoRecursosEjecutadosVigenciaActual)
                        : "");
                respuesta.setGiros(consolidadoGirosVigenciaActual != null
                        ? appCoreUtil.formateadorDecimalesToBigDecimal(consolidadoGirosVigenciaActual)
                        : null);
                respuesta.setGirosString(consolidadoGirosVigenciaActual != null
                        ? appCoreUtil.formateadorDecimales(consolidadoGirosVigenciaActual)
                        : "");
            }

            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);

        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    @Override
    public PaActUbiSegMagVigDTO cosultarConsolidadoDeRecursosPorProyecto(PaActUbiSegMagDTO peticion)
            throws SpddExceptions {
        PaActUbiSegMagVigDTO respuesta = new PaActUbiSegMagVigDTO();

        if (peticion.getIdProyInversion() != null && peticion.getYearFinanciacion() != null) {
            if (peticion.getIdPlanValidacionAnterior().equals(0L)) {
                BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                        .consultarProyInvPorId(peticion.getIdProyInversion());
                PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
                Long yearInicio = new Long(pddDTO.getYearInicio());

                Long yearVigenciaActual = peticion.getYearFinanciacion();
                Long yearReserva = null;
                if (!yearInicio.equals(peticion.getYearFinanciacion())) {
                    yearReserva = peticion.getYearFinanciacion() - 1L;
                }

                BigDecimal consolidadoRecursosEjecutadosRerserva = yearReserva != null ? sessionFacadePA
                        .obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigencia(
                                peticion.getYearFinanciacion(), peticion.getIdProyInversion(), yearReserva)
                        : null;
                BigDecimal consolidadoRecursosEjecutadosVigenciaActual = yearVigenciaActual != null ? sessionFacadePA
                        .obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigencia(
                                peticion.getYearFinanciacion(), peticion.getIdProyInversion(), yearVigenciaActual)
                        : null;
                BigDecimal consolidadoGirosVigenciaActual = yearVigenciaActual != null
                        ? sessionFacadePA
                        .obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigencia(
                                peticion.getYearFinanciacion(), peticion.getIdProyInversion(), yearVigenciaActual)
                        : null;

                respuesta.setRecursosReservas(consolidadoRecursosEjecutadosRerserva != null
                        ? appCoreUtil.formateadorDecimalesToBigDecimal(consolidadoRecursosEjecutadosRerserva)
                        : null);
                respuesta.setRecursosReservasString(consolidadoRecursosEjecutadosRerserva != null
                        ? appCoreUtil.formateadorDecimales(consolidadoRecursosEjecutadosRerserva)
                        : "");
                respuesta.setRecursos(consolidadoRecursosEjecutadosVigenciaActual != null
                        ? appCoreUtil.formateadorDecimalesToBigDecimal(consolidadoRecursosEjecutadosVigenciaActual)
                        : null);
                respuesta.setRecursosString(consolidadoRecursosEjecutadosVigenciaActual != null
                        ? appCoreUtil.formateadorDecimales(consolidadoRecursosEjecutadosVigenciaActual)
                        : "");
                respuesta.setGiros(consolidadoGirosVigenciaActual != null
                        ? appCoreUtil.formateadorDecimalesToBigDecimal(consolidadoGirosVigenciaActual)
                        : null);
                respuesta.setGirosString(consolidadoGirosVigenciaActual != null
                        ? appCoreUtil.formateadorDecimales(consolidadoGirosVigenciaActual)
                        : "");
            } else {
                BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                        .consultarProyInvPorId(peticion.getIdProyInversion());
                PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
                Long yearInicio = new Long(pddDTO.getYearInicio());

                Long yearVigenciaActual = peticion.getYearFinanciacion();
                Long yearReserva = null;
                if (!yearInicio.equals(peticion.getYearFinanciacion())) {
                    yearReserva = peticion.getYearFinanciacion() - 1L;
                }

                BigDecimal consolidadoRecursosEjecutadosRerserva = yearReserva != null ? sessionFacadePA
                        .obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigenciaHis(
                                peticion.getYearFinanciacion(), peticion.getIdProyInversion(), yearReserva, peticion.getIdPlanValidacionAnterior())
                        : null;
                BigDecimal consolidadoRecursosEjecutadosVigenciaActual = yearVigenciaActual != null ? sessionFacadePA
                        .obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigenciaHis(
                                peticion.getYearFinanciacion(), peticion.getIdProyInversion(), yearVigenciaActual, peticion.getIdPlanValidacionAnterior())
                        : null;
                BigDecimal consolidadoGirosVigenciaActual = yearVigenciaActual != null
                        ? sessionFacadePA
                        .obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigenciaHis(
                                peticion.getYearFinanciacion(), peticion.getIdProyInversion(), yearVigenciaActual, peticion.getIdPlanValidacionAnterior())
                        : null;

                respuesta.setRecursosReservas(consolidadoRecursosEjecutadosRerserva != null
                        ? appCoreUtil.formateadorDecimalesToBigDecimal(consolidadoRecursosEjecutadosRerserva)
                        : null);
                respuesta.setRecursosReservasString(consolidadoRecursosEjecutadosRerserva != null
                        ? appCoreUtil.formateadorDecimales(consolidadoRecursosEjecutadosRerserva)
                        : "");
                respuesta.setRecursos(consolidadoRecursosEjecutadosVigenciaActual != null
                        ? appCoreUtil.formateadorDecimalesToBigDecimal(consolidadoRecursosEjecutadosVigenciaActual)
                        : null);
                respuesta.setRecursosString(consolidadoRecursosEjecutadosVigenciaActual != null
                        ? appCoreUtil.formateadorDecimales(consolidadoRecursosEjecutadosVigenciaActual)
                        : "");
                respuesta.setGiros(consolidadoGirosVigenciaActual != null
                        ? appCoreUtil.formateadorDecimalesToBigDecimal(consolidadoGirosVigenciaActual)
                        : null);
                respuesta.setGirosString(consolidadoGirosVigenciaActual != null
                        ? appCoreUtil.formateadorDecimales(consolidadoGirosVigenciaActual)
                        : "");
            }

            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);

        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiSegMagPorIdPaUbicacionYAnioFinanciacionParaAlcaldias(
            PaActUbiSegMagDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        if (peticion.getIdPaUbicacion() != null && peticion.getYearFinanciacion() != null) {
            if (peticion.getIdPlanValidacionAnterior().equals(0L)) {
                GenericoDTO genericoRespuesta = sessionFacadePA.obtenerTodosPaActUbiSegMagPorIdPaUbicacionYYearFinanciacion(
                        peticion.getIdPaUbicacion(), peticion.getYearFinanciacion());

                List<PaActUbiSegMagDTO> listaRespuesta = objectMapper.convertValue(genericoRespuesta.getLstObjectsDTO(),
                        typeReferenceListPaActUbiSegMagDTO);

                for (PaActUbiSegMagDTO paActUbiSegMagDTOTemp : listaRespuesta) {
                    // Agregar magnitud y recursos programados
                    BigDecimal magnitudProgramada = sessionFacadePA
                            .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacion(
                                    peticion.getYearFinanciacion(), paActUbiSegMagDTOTemp.getYearFinanciacion(),
                                    peticion.getIdPaUbicacion());
                    BigDecimal recursosProgramados = sessionFacadePA
                            .consultarRecursosDePaActUbiDesagregacionSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigencia(
                                    peticion.getYearFinanciacion(), paActUbiSegMagDTOTemp.getYearFinanciacion(),
                                    peticion.getIdPaUbicacion());

                    paActUbiSegMagDTOTemp.setMagnitudProgramada(
                            magnitudProgramada != null ? appCoreUtil.formateadorDecimalesToBigDecimal(magnitudProgramada)
                                    : null);
                    paActUbiSegMagDTOTemp.setMagnitudProgramadaString(
                            magnitudProgramada != null ? appCoreUtil.formateadorDecimales(magnitudProgramada) : "");
                    paActUbiSegMagDTOTemp.setRecursosProgramado(
                            recursosProgramados != null ? appCoreUtil.formateadorDecimalesToBigDecimal(recursosProgramados)
                                    : null);
                    paActUbiSegMagDTOTemp.setRecursosProgramadoString(
                            recursosProgramados != null ? appCoreUtil.formateadorDecimales(recursosProgramados) : "");

                    // calcular porcentajes
                    BigDecimal porcentajeMagnitudCont = paActUbiSegMagDTOTemp.getMagnitudCont() != null
                            && paActUbiSegMagDTOTemp.getMagnitudProgramada() != null
                            && paActUbiSegMagDTOTemp.getMagnitudProgramada().compareTo(new BigDecimal(0)) != 0
                            ? paActUbiSegMagDTOTemp.getMagnitudCont()
                            .divide(paActUbiSegMagDTOTemp.getMagnitudProgramada(), 4, RoundingMode.HALF_EVEN)
                            .multiply(new BigDecimal(100))
                            : null;
                    BigDecimal porcentajeCompromisos = paActUbiSegMagDTOTemp.getCompromiso() != null
                            && paActUbiSegMagDTOTemp.getRecursosProgramado() != null
                            && paActUbiSegMagDTOTemp.getRecursosProgramado().compareTo(new BigDecimal(0)) != 0
                            ? paActUbiSegMagDTOTemp.getCompromiso()
                            .divide(paActUbiSegMagDTOTemp.getRecursosProgramado(), 4, RoundingMode.HALF_EVEN)
                            .multiply(new BigDecimal(100))
                            : null;
                    BigDecimal porcentajeGiros = paActUbiSegMagDTOTemp.getGiros() != null
                            && paActUbiSegMagDTOTemp.getCompromiso() != null
                            && paActUbiSegMagDTOTemp.getCompromiso().compareTo(new BigDecimal(0)) != 0
                            ? paActUbiSegMagDTOTemp.getGiros().divide(paActUbiSegMagDTOTemp.getCompromiso(), 4, RoundingMode.HALF_EVEN)
                            .multiply(new BigDecimal(100))
                            : null;

                    paActUbiSegMagDTOTemp.setPorcentajeContratado(porcentajeMagnitudCont != null
                            ? appCoreUtil.formateadorDecimalesToBigDecimal(porcentajeMagnitudCont)
                            : null);
                    paActUbiSegMagDTOTemp.setPorcentajeContratadoString(
                            porcentajeMagnitudCont != null ? appCoreUtil.formateadorDecimales(porcentajeMagnitudCont) : "");

                    paActUbiSegMagDTOTemp.setPorcentajeCompromiso(porcentajeCompromisos != null
                            ? appCoreUtil.formateadorDecimalesToBigDecimal(porcentajeCompromisos)
                            : null);
                    paActUbiSegMagDTOTemp.setPorcentajeCompromisoString(
                            porcentajeCompromisos != null ? appCoreUtil.formateadorDecimales(porcentajeCompromisos) : "");

                    paActUbiSegMagDTOTemp.setPorcentajeGiros(
                            porcentajeGiros != null ? appCoreUtil.formateadorDecimalesToBigDecimal(porcentajeGiros) : null);
                    paActUbiSegMagDTOTemp.setPorcentajeGirosString(
                            porcentajeGiros != null ? appCoreUtil.formateadorDecimales(porcentajeGiros) : "");
                }
                BigDecimal porcentajeAcumulado = calcularPorcentajeAcumulado(peticion.getIdPaUbicacion(), peticion.getYearFinanciacion());
                respuesta.setTotal1(porcentajeAcumulado);
                respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            } else {
                GenericoDTO genericoRespuesta = sessionFacadePA.obtenerTodosPaActUbiSegMagPorIdPaUbicacionYYearFinanciacionHis(
                        peticion.getIdPaUbicacion(), peticion.getYearFinanciacion(), peticion.getIdPlanValidacionAnterior());

                List<PaActUbiSegMagHisDTO> listaRespuesta = objectMapper.convertValue(genericoRespuesta.getLstObjectsDTO(),
                        typeReferenceListPaActUbiSegMagHisDTO);

                for (PaActUbiSegMagHisDTO paActUbiSegMagDTOTemp : listaRespuesta) {
                    // Agregar magnitud y recursos programados
                    BigDecimal magnitudProgramada = sessionFacadePA
                            .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionHis(
                                    peticion.getYearFinanciacion(), paActUbiSegMagDTOTemp.getYearFinanciacion(),
                                    peticion.getIdPaUbicacion(), peticion.getIdPlanValidacionAnterior());
                    BigDecimal recursosProgramados = sessionFacadePA
                            .consultarRecursosDePaActUbiDesagregacionSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigenciaHis(
                                    peticion.getYearFinanciacion(), paActUbiSegMagDTOTemp.getYearFinanciacion(),
                                    peticion.getIdPaUbicacion(), peticion.getIdPlanValidacionAnterior());

                    paActUbiSegMagDTOTemp.setMagnitudProgramada(
                            magnitudProgramada != null ? appCoreUtil.formateadorDecimalesToBigDecimal(magnitudProgramada)
                                    : null);
                    paActUbiSegMagDTOTemp.setMagnitudProgramadaString(
                            magnitudProgramada != null ? appCoreUtil.formateadorDecimales(magnitudProgramada) : "");
                    paActUbiSegMagDTOTemp.setRecursosProgramado(
                            recursosProgramados != null ? appCoreUtil.formateadorDecimalesToBigDecimal(recursosProgramados)
                                    : null);
                    paActUbiSegMagDTOTemp.setRecursosProgramadoString(
                            recursosProgramados != null ? appCoreUtil.formateadorDecimales(recursosProgramados) : "");

                    // calcular porcentajes
                    BigDecimal porcentajeMagnitudCont = paActUbiSegMagDTOTemp.getMagnitudCont() != null
                            && paActUbiSegMagDTOTemp.getMagnitudProgramada() != null
                            && paActUbiSegMagDTOTemp.getMagnitudProgramada().compareTo(new BigDecimal(0)) != 0
                            ? paActUbiSegMagDTOTemp.getMagnitudCont()
                            .divide(paActUbiSegMagDTOTemp.getMagnitudProgramada(), 4, RoundingMode.HALF_EVEN)
                            .multiply(new BigDecimal(100))
                            : null;
                    BigDecimal porcentajeCompromisos = paActUbiSegMagDTOTemp.getCompromiso() != null
                            && paActUbiSegMagDTOTemp.getRecursosProgramado() != null
                            && paActUbiSegMagDTOTemp.getRecursosProgramado().compareTo(new BigDecimal(0)) != 0
                            ? paActUbiSegMagDTOTemp.getCompromiso()
                            .divide(paActUbiSegMagDTOTemp.getRecursosProgramado(), 4, RoundingMode.HALF_EVEN)
                            .multiply(new BigDecimal(100))
                            : null;
                    BigDecimal porcentajeGiros = paActUbiSegMagDTOTemp.getGiros() != null
                            && paActUbiSegMagDTOTemp.getCompromiso() != null
                            && paActUbiSegMagDTOTemp.getCompromiso().compareTo(new BigDecimal(0)) != 0
                            ? paActUbiSegMagDTOTemp.getGiros().divide(paActUbiSegMagDTOTemp.getCompromiso(), 4, RoundingMode.HALF_EVEN)
                            .multiply(new BigDecimal(100))
                            : null;

                    paActUbiSegMagDTOTemp.setPorcentajeContratado(porcentajeMagnitudCont != null
                            ? appCoreUtil.formateadorDecimalesToBigDecimal(porcentajeMagnitudCont)
                            : null);
                    paActUbiSegMagDTOTemp.setPorcentajeContratadoString(
                            porcentajeMagnitudCont != null ? appCoreUtil.formateadorDecimales(porcentajeMagnitudCont) : "");

                    paActUbiSegMagDTOTemp.setPorcentajeCompromiso(porcentajeCompromisos != null
                            ? appCoreUtil.formateadorDecimalesToBigDecimal(porcentajeCompromisos)
                            : null);
                    paActUbiSegMagDTOTemp.setPorcentajeCompromisoString(
                            porcentajeCompromisos != null ? appCoreUtil.formateadorDecimales(porcentajeCompromisos) : "");

                    paActUbiSegMagDTOTemp.setPorcentajeGiros(
                            porcentajeGiros != null ? appCoreUtil.formateadorDecimalesToBigDecimal(porcentajeGiros) : null);
                    paActUbiSegMagDTOTemp.setPorcentajeGirosString(
                            porcentajeGiros != null ? appCoreUtil.formateadorDecimales(porcentajeGiros) : "");
                }

                respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiSegMagVigPorIdUbiSegParaAlcaldias(Long idPaActividad, Long vigencia, Long idUbiSeg, Long idPlanificacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        if (idUbiSeg != null && idPaActividad != null) {
            if (idPlanValidacionAnterior.equals(0L)) {
                GenericoDTO genericoUbicacionesSeguimiento = consultarTodosPaActUbicacionProgramadaPorIdPaActividad(idPaActividad, vigencia, 0L);
                PaActUbiSegMagDTO paActUbiSegMagDTOAux = sessionFacadePA.consultarPaActUbiSegMagPorId(idUbiSeg);

                TypeReference<List<PaActUbicacionDTO>> typePaUbicacionDTO = new TypeReference<List<PaActUbicacionDTO>>() {
                };
                List<PaActUbicacionDTO> listaPaActUbicacionDTO = objectMapper.convertValue(genericoUbicacionesSeguimiento.getLstObjectsDTO(),
                        typePaUbicacionDTO);

                List<Long> idsUbicacionesSeguimiento = listaPaActUbicacionDTO.stream().mapToLong(PaActUbicacionDTO::getIdPaUbicacion)
                        .boxed().collect(Collectors.toList());

                if (paActUbiSegMagDTOAux != null && paActUbiSegMagDTOAux.getIdUbiSeg() != null) {
                    GenericoDTO genericoRepuesta = sessionFacadePA.consultarTodosPaActUbiSegMagVigPorIdUbiSeg(idUbiSeg);
                    List<PaActUbiSegMagVigDTO> listaRespuesta = objectMapper
                            .convertValue(genericoRepuesta.getLstObjectsDTO(), typeReferenceListPaActUbiSegMagVigDTO);

                    PaActUbicacionDTO paActUbicacionDTOAux = sessionFacadePA
                            .consultarPaActUbicacionPorIdPaUbicacion(paActUbiSegMagDTOAux.getIdPaUbicacion());

                    for (PaActUbiSegMagVigDTO paActUbiSegMagVigDTOTemp : listaRespuesta) {
                        // Magnitud Programada
                        BigDecimal magnitudProgramada = sessionFacadePA
                                .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidado(
                                        paActUbiSegMagDTOAux.getYearFinanciacion(), paActUbiSegMagDTOAux.getYearFinanciacion(),
                                        idsUbicacionesSeguimiento);
                        paActUbiSegMagVigDTOTemp.setMagnitudProgramada(magnitudProgramada != null
                                ? appCoreUtil.formateadorDecimalesToBigDecimal(magnitudProgramada)
                                : null);
                        paActUbiSegMagVigDTOTemp.setMagnitudProgramadaString(
                                magnitudProgramada != null ? appCoreUtil.formateadorDecimales(magnitudProgramada) : "");

                        // Magnitud Contratada
                        BigDecimal magnitudContratada = sessionFacadePA
                                .consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCorteDePaActUbiSegMagPorIdActividadYYearFinanciacionYUbicaciones(
                                        paActUbicacionDTOAux.getIdPaActividad(), paActUbiSegMagDTOAux.getYearFinanciacion(), idPlanificacion, idsUbicacionesSeguimiento);
                        paActUbiSegMagVigDTOTemp.setMagnitudCont(magnitudContratada != null
                                ? appCoreUtil.formateadorDecimalesToBigDecimal(magnitudContratada)
                                : null);
                        paActUbiSegMagVigDTOTemp.setMagnitudContString(
                                magnitudContratada != null ? appCoreUtil.formateadorDecimales(magnitudContratada) : "");

                        // Magnitud Contratada
                        BigDecimal magnitudEntregada = sessionFacadePA
                                .consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldia(
                                        paActUbicacionDTOAux.getIdPaActividad(), paActUbiSegMagVigDTOTemp.getVigencia(), idPlanificacion, idsUbicacionesSeguimiento);
                        paActUbiSegMagVigDTOTemp.setMagnitudCont(magnitudEntregada != null
                                ? appCoreUtil.formateadorDecimalesToBigDecimal(magnitudEntregada)
                                : null);
                        paActUbiSegMagVigDTOTemp.setMagnitudEntString(
                                magnitudEntregada != null ? appCoreUtil.formateadorDecimales(magnitudEntregada) : "");

                        // Porcentaje de magnitud entregada (magnitudEnt/MagnitudProgramada*100)
                        BigDecimal porcentajeMagnitudEntregada = magnitudEntregada != null
                                && magnitudProgramada != null && magnitudProgramada.compareTo(new BigDecimal(0)) != 0
                                ? magnitudEntregada
                                .divide(magnitudProgramada, 4, RoundingMode.HALF_EVEN)
                                .multiply(new BigDecimal(100))
                                : null;
                        paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudEnt(porcentajeMagnitudEntregada != null
                                ? appCoreUtil.formateadorDecimalesToBigDecimal(porcentajeMagnitudEntregada)
                                : null);
                        paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudEntString(porcentajeMagnitudEntregada != null
                                ? appCoreUtil.formateadorDecimales(porcentajeMagnitudEntregada)
                                : "");
                    }

                    respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);

                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                }
            } else {
                PaAfsPlanValidacionDTO planValidacionDTO = sessionFacadePA.obtenerPaAfsPlanValidacionPorId(idPlanValidacionAnterior);
                idPlanificacion = planValidacionDTO.getIdPlanificacion();
                GenericoDTO genericoUbicacionesSeguimiento = consultarTodosPaActUbicacionProgramadaPorIdPaActividad(idPaActividad, vigencia, idPlanValidacionAnterior);
                PaActUbiSegMagHisDTO paActUbiSegMagDTOAux = sessionFacadePA.consultarPaActUbiSegMagPorIdHis(idUbiSeg, idPlanValidacionAnterior);

                TypeReference<List<PaActUbicacionHisDTO>> typePaUbicacionDTO = new TypeReference<List<PaActUbicacionHisDTO>>() {
                };
                List<PaActUbicacionHisDTO> listaPaActUbicacionDTO = objectMapper.convertValue(genericoUbicacionesSeguimiento.getLstObjectsDTO(),
                        typePaUbicacionDTO);

                List<Long> idsUbicacionesSeguimiento = listaPaActUbicacionDTO.stream().mapToLong(PaActUbicacionHisDTO::getIdPaUbicacion)
                        .boxed().collect(Collectors.toList());

                if (paActUbiSegMagDTOAux != null && paActUbiSegMagDTOAux.getIdUbiSeg() != null) {
                    GenericoDTO genericoRepuesta = sessionFacadePA.obtenerTodosPaActUbiSegMagVigPorIdUbiSegHis(idUbiSeg, idPlanValidacionAnterior);
                    List<PaActUbiSegMagViHisDTO> listaRespuesta = objectMapper
                            .convertValue(genericoRepuesta.getLstObjectsDTO(), typeReferenceListPaActUbiSegMagViHisDTO);

                    PaActUbicacionHisDTO paActUbicacionDTOAux = sessionFacadePA
                            .consultarPaActUbicacionPorIdPaUbicacionHisValidacion(paActUbiSegMagDTOAux.getIdPaUbicacion(), idPlanValidacionAnterior);

                    for (PaActUbiSegMagViHisDTO paActUbiSegMagVigDTOTemp : listaRespuesta) {
                        // Magnitud Programada
                        BigDecimal magnitudProgramada = sessionFacadePA
                                .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidadoHis(
                                        paActUbiSegMagDTOAux.getYearFinanciacion(), paActUbiSegMagDTOAux.getYearFinanciacion(),
                                        idsUbicacionesSeguimiento, idPlanValidacionAnterior);
                        paActUbiSegMagVigDTOTemp.setMagnitudProgramada(magnitudProgramada != null
                                ? appCoreUtil.formateadorDecimalesToBigDecimal(magnitudProgramada)
                                : null);
                        paActUbiSegMagVigDTOTemp.setMagnitudProgramadaString(
                                magnitudProgramada != null ? appCoreUtil.formateadorDecimales(magnitudProgramada) : "");

                        // Magnitud Contratada
                        BigDecimal magnitudContratada = sessionFacadePA
                                .consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCorteDePaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesHis(
                                        paActUbicacionDTOAux.getIdPaActividad(), paActUbiSegMagDTOAux.getYearFinanciacion(), idPlanificacion,
                                        idsUbicacionesSeguimiento, idPlanValidacionAnterior);
                        paActUbiSegMagVigDTOTemp.setMagnitudCont(magnitudContratada != null
                                ? appCoreUtil.formateadorDecimalesToBigDecimal(magnitudContratada)
                                : null);
                        paActUbiSegMagVigDTOTemp.setMagnitudContString(
                                magnitudContratada != null ? appCoreUtil.formateadorDecimales(magnitudContratada) : "");

                        // Magnitud Contratada
                        BigDecimal magnitudEntregada = sessionFacadePA
                                .consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldiaHis(
                                        paActUbicacionDTOAux.getIdPaActividad(), paActUbiSegMagVigDTOTemp.getVigencia(), idPlanificacion,
                                        idsUbicacionesSeguimiento, idPlanValidacionAnterior);
                        paActUbiSegMagVigDTOTemp.setMagnitudCont(magnitudEntregada != null
                                ? appCoreUtil.formateadorDecimalesToBigDecimal(magnitudEntregada)
                                : null);
                        paActUbiSegMagVigDTOTemp.setMagnitudEntString(
                                magnitudEntregada != null ? appCoreUtil.formateadorDecimales(magnitudEntregada) : "");

                        // Porcentaje de magnitud entregada (magnitudEnt/MagnitudProgramada*100)
                        BigDecimal porcentajeMagnitudEntregada = magnitudEntregada != null
                                && magnitudProgramada != null && magnitudProgramada.compareTo(new BigDecimal(0)) != 0
                                ? magnitudEntregada
                                .divide(magnitudProgramada, 4, RoundingMode.HALF_EVEN)
                                .multiply(new BigDecimal(100))
                                : null;
                        paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudEnt(porcentajeMagnitudEntregada != null
                                ? appCoreUtil.formateadorDecimalesToBigDecimal(porcentajeMagnitudEntregada)
                                : null);
                        paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudEntString(porcentajeMagnitudEntregada != null
                                ? appCoreUtil.formateadorDecimales(porcentajeMagnitudEntregada)
                                : "");
                    }

                    respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);

                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                }
            }

        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    @Override
    public PaActUbiSegMagDTO consultarConsolidadoDeRecursosPorProyectoYActividadParaAlcaldias(
            PaActUbiSegMagDTO peticion) throws SpddExceptions {
        PaActUbiSegMagDTO respuesta = new PaActUbiSegMagDTO();

        if (peticion.getIdPaActividad() != null) {
            PaActividadAsociadaDTO paActividadAsociadaDTOAux = sessionFacadePA
                    .consultarPaActividadAsociadaPorIdPaActividad(peticion.getIdPaActividad());

            if (paActividadAsociadaDTOAux != null && paActividadAsociadaDTOAux.getIdPaActividad() != null) {
                BpProyInvActividadDTO bpProyInvActividadDTOAux = sessionFacadeBP
                        .consultarBpProyInvActividadPorId(paActividadAsociadaDTOAux.getIdActividad());

                List<BigDecimal> consolidadosCompromisosYGirosPorActividad = sessionFacadePA
                        .consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdPaActividad(
                                paActividadAsociadaDTOAux.getIdPaActividad());
                StringBuilder consolidadosCompromisosYGirosPorActividadConcatenados = new StringBuilder();
                String concatendorPorActividad = "";

                for (BigDecimal bigDecimalPorActividadTemp : consolidadosCompromisosYGirosPorActividad) {
                    String bigDecimalPorActividadTempAux = bigDecimalPorActividadTemp != null
                            ? appCoreUtil.formateadorDecimales(bigDecimalPorActividadTemp)
                            : "";
                    consolidadosCompromisosYGirosPorActividadConcatenados
                            .append(String.format("%s%s", concatendorPorActividad, bigDecimalPorActividadTempAux));
                    concatendorPorActividad = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                }

                List<BigDecimal> consolidadosCompromisosYGirosPorProyecto = sessionFacadePA
                        .consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdProyInversion(
                                bpProyInvActividadDTOAux.getIdProyInversion());
                StringBuilder consolidadosCompromisosYGirosPorProyectoConcatenados = new StringBuilder();
                String concatenadorPorProyecto = "";
                for (BigDecimal bigDecimalPorProyectoTemp : consolidadosCompromisosYGirosPorProyecto) {
                    String bigDecimalPorProyectoTempAux = bigDecimalPorProyectoTemp != null
                            ? appCoreUtil.formateadorDecimales(bigDecimalPorProyectoTemp)
                            : "";
                    consolidadosCompromisosYGirosPorProyectoConcatenados
                            .append(String.format("%s%s", concatenadorPorProyecto, bigDecimalPorProyectoTempAux));
                    concatenadorPorProyecto = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                }

                respuesta.setConsolidadoDeCompromisosYGirosPorActividad(
                        consolidadosCompromisosYGirosPorActividadConcatenados.toString());
                respuesta.setConsolidadoDeCompromisosYGirosPorProyecto(
                        consolidadosCompromisosYGirosPorProyectoConcatenados.toString());

                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);

            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyectosInversionAsociadosAPA(PaProyInvAsociadoDTO peticion)
            throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        GenericoDTO genericoPaProyInvAsociadoDTO = new GenericoDTO();

        if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
            PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
            peticion.setIdPlanDesarrollo(pdlDTO.getIdPlanDesarrollo());
        }

        if (peticion.getEntidadDelegar() != null && peticion.getEntidadDelegar().getGestionProyectos() != null
                && peticion.getEntidadDelegar().getGestionProyectos() == 1) {
            List<ProyectosInversionUsuarioDTO> proyectosUsuario = sessionFacadeAFS.consultarProyectosInversionUsuarioPorId(peticion.getUsuarioFiltroProyectos());
            AtomicReference<List<PaProyInvAsociadoDTO>> atomicProyectos = new AtomicReference<>(new ArrayList<>());
            if (proyectosUsuario != null) {
                proyectosUsuario.forEach(proyectoUsuario -> {
                    try {
                        peticion.setIdProyInversion(proyectoUsuario.getIdProyectoInversion());
                        GenericoDTO proyectoAsociado = sessionFacadePA.obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(
                                peticion.getIdPlanDesarrollo(), peticion.getCodigoEntidad(), peticion.getIdProyInversion());
                        if (!proyectoAsociado.getLstObjectsDTO().isEmpty()) {
                            PaProyInvAsociadoDTO proyecto = objectMapper.convertValue(proyectoAsociado.getLstObjectsDTO().get(0), typeReferencePaProyInvAsociadoDTO);
                            if (!atomicProyectos.get().contains(proyecto)) {
                                atomicProyectos.get().add(proyecto);
                            }
                        }
                    } catch (SpddExceptions spddExceptions) {
                        spddExceptions.printStackTrace();
                    }
                });
                genericoPaProyInvAsociadoDTO.setTotal(Long.parseLong("" + atomicProyectos.get().size()));
                genericoPaProyInvAsociadoDTO.setLstObjectsDTO(new ArrayList<>(atomicProyectos.get()));
            }
        } else {
            genericoPaProyInvAsociadoDTO = sessionFacadePA.obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(
                    peticion.getIdPlanDesarrollo(), peticion.getCodigoEntidad());
        }
        List<PaProyInvAsociadoDTO> listaPaProyInvAsociadoDTO = objectMapper
                .convertValue(genericoPaProyInvAsociadoDTO.getLstObjectsDTO(), typeReferenceListPaProyInvAsociadoDTO);
        List<BpProyectoInversionDTO> listaBpProyectoInversionDTO = new ArrayList<>();

        for (PaProyInvAsociadoDTO paProyInvAsociadoDTO : listaPaProyInvAsociadoDTO) {
            BpProyectoInversionDTO bpProyectoInversionDTOAux = sessionFacadeBP
                    .consultarProyInvPorId(paProyInvAsociadoDTO.getIdProyInversion());
            bpProyectoInversionDTOAux.setIdProyInvPa(paProyInvAsociadoDTO.getIdPaProyInv());
            bpProyectoInversionDTOAux.setProyectoInversionPonderacion(paProyInvAsociadoDTO.getPonderacion());
            setCompromisosYEjecucionReservasYGirosDeInformacionPresupuestalParaProyectoInversion(
                    bpProyectoInversionDTOAux, peticion);

            if (bpProyectoInversionDTOAux.getProyectoInversionCompromisos() != null
                    && bpProyectoInversionDTOAux.getProyectoInversionEjecucionReservas() != null
                    && bpProyectoInversionDTOAux.getProyectoInversionGiros() != null) {
                if (peticion.isEsSeguimiento()) {
                    bpProyectoInversionDTOAux.setVersion(paProyInvAsociadoDTO.getVersionSeguimiento());
                }
                listaBpProyectoInversionDTO.add(bpProyectoInversionDTOAux);
            }

        }

        listaBpProyectoInversionDTO.sort(Comparator.comparing(BpProyectoInversionDTO::getCodigoProyecto));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyectoInversionDTO));
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);

        return respuesta;

    }

    /**
     * Metodo que permite setiar al proyecto de inversion la sumatoria de los
     * compromisos, la ejecion de reservas y los giros segun los registros existente
     * en informacion presupuestal filtrados por codigo de proyecto, codigo entidad,
     * identificador de plan de desarrollo y el año. Si encuentra informacion los
     * campos correspondientes tendran el valor de la sumatoria pero si no encuentra
     * resultados los campos tendran null
     *
     * @param bpProyectoInversionDTO Objeto de tipo bpProyectoInversionDTO al cual
     *                               se le va a setiar la informacion
     * @param paProyInvAsociadoDTO   Objeto de tipo PaProyInvAsociadoDTO que
     *                               contiene la informacion para ser filtrado
     * @throws SpddExceptions excepcion general
     */
    private void setCompromisosYEjecucionReservasYGirosDeInformacionPresupuestalParaProyectoInversion(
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
            BigDecimal proyectoInversionCompromisos = new BigDecimal(0); // es la sumatoria de ejecucion vigencia
            BigDecimal proyectoInversionEjecucionReservas = new BigDecimal(0); // es la sumatoria de ejecucion giro
            // reservas
            BigDecimal proyectoInversionGiros = new BigDecimal(0); // es la sumatoria de ejecucion giros vigencia

            boolean proyectoInversionCompromisosAgregado = false;
            boolean proyectoInversionEjecucionReservasAgregado = false;
            boolean proyectoInversionGirosAgregado = false;

            TypeReference<List<InformacionPresupuestalDTO>> typeInformacionPresupuestalDTO = new TypeReference<List<InformacionPresupuestalDTO>>() {
            };
            List<InformacionPresupuestalDTO> listaInformacionPresupuestalDTO = objectMapper
                    .convertValue(genericoInformacionPresupuestal.getLstObjectsDTO(), typeInformacionPresupuestalDTO);

            for (InformacionPresupuestalDTO informacionPresupuestalDTOAux : listaInformacionPresupuestalDTO) {
                if (informacionPresupuestalDTOAux.getEjecucionVigencia() != null && proyectoInversionCompromisos.compareTo(new BigDecimal(0)) == 0) {
                    proyectoInversionCompromisos = informacionPresupuestalDTOAux.getEjecucionVigencia();
                    proyectoInversionCompromisosAgregado = true;
                }
                if (informacionPresupuestalDTOAux.getEjecucionGiroReservas() != null && proyectoInversionEjecucionReservas.compareTo(new BigDecimal(0)) == 0) {
                    proyectoInversionEjecucionReservas = informacionPresupuestalDTOAux.getEjecucionGiroReservas();
                    proyectoInversionEjecucionReservasAgregado = true;
                }
                if (informacionPresupuestalDTOAux.getGirosVigencia() != null && proyectoInversionGiros.compareTo(new BigDecimal(0)) == 0) {
                    proyectoInversionGiros = informacionPresupuestalDTOAux.getGirosVigencia();
                    proyectoInversionGirosAgregado = true;
                }
            }

            bpProyectoInversionDTO.setProyectoInversionCompromisos(
                    proyectoInversionCompromisosAgregado ? proyectoInversionCompromisos : null);
            bpProyectoInversionDTO.setProyectoInversionEjecucionReservas(
                    proyectoInversionEjecucionReservasAgregado ? proyectoInversionEjecucionReservas : null);
            bpProyectoInversionDTO
                    .setProyectoInversionGiros(proyectoInversionGirosAgregado ? proyectoInversionGiros : null);
        }
    }

    @Override
    public GenericoDTO consultarPaIndSeguimientoPorEntidad(PaIndicadorDTO peticion) throws SpddExceptions {
        ReglaNegocioLsDTO tipoSuma = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("MP_ENT_ANUAL_SUMA");
        ReglaNegocioLsDTO tipoConst = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("MP_ENT_ANUAL_CONST");
        ReglaNegocioLsDTO tipoCrec = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("MP_ENT_ANUAL_CRECI");
        ReglaNegocioLsDTO tipoDesc = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("MP_ENT_ANUAL_DECRE");
        GenericoDTO respuesta = new GenericoDTO();
        PddDTO plan = sessionFacadeIP.consultarPddPorID(peticion.getIdPlanDesarrollo());
        List<PaIndSeguimientoDTO> listaSeguimiento = new ArrayList<>();

        GenericoDTO listaSeguimientoVigActual = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(
                peticion.getIdPaIndicador(), peticion.getVigencia());
        List<PaIndSeguimientoDTO> listaSegIndVigActual = objectMapper
                .convertValue(listaSeguimientoVigActual.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);

        if (peticion.getIdLsTipoAnualiza().equals(tipoSuma.getValor())) {

            BigDecimal totalProgramado = new BigDecimal(0);
            BigDecimal totalSeguimiento = new BigDecimal(0);
            for (int i = Integer.parseInt(plan.getYearInicio()); i < peticion.getVigencia(); i++) {
                GenericoDTO listaSeguimientos = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(
                        peticion.getIdPaIndicador(), (long) i);
                if (!listaSeguimientos.getLstObjectsDTO().isEmpty()) {
                    listaSeguimiento.add((PaIndSeguimientoDTO) listaSeguimientos.getLstObjectsDTO().get(0));
                }
            }
            GenericoDTO listaProgramado = sessionFacadePA
                    .obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(peticion.getIdPaIndicador());
            List<PaIndicadorAnualizaDTO> listAnua = objectMapper.convertValue(listaProgramado.getLstObjectsDTO(),
                    typeReferenceListPaIndicadorAnualizaDTO);
            for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaSeguimiento) {
                totalSeguimiento = totalSeguimiento.add(paIndSeguimientoDTO.getMagnitud());
                if (paIndSeguimientoDTO.getVigencia() < peticion.getVigencia()) {
                    totalProgramado = totalProgramado.add(paIndSeguimientoDTO.getMagnitud());
                }
                for (PaIndicadorAnualizaDTO paIndicadorAnualizaDTO : listAnua) {

                    if (paIndSeguimientoDTO.getVigencia().equals(paIndicadorAnualizaDTO.getVigencia())) {
                        BigDecimal ejecutadoAnioAnterior = (paIndSeguimientoDTO.getMagnitud()
                                .divide(paIndicadorAnualizaDTO.getMagnitud()));

                        ejecutadoAnioAnterior = ejecutadoAnioAnterior.multiply(new BigDecimal(100));
                        BigDecimal yearAnterior = ejecutadoAnioAnterior.round(new MathContext(2));
                        spddLogger.mensajeLogger(CONST_VALUE_OF + ejecutadoAnioAnterior + CONST_ROUNDING + yearAnterior, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);
                        paIndSeguimientoDTO.setEjecutadoVigAnteriores(ejecutadoAnioAnterior + "%");
                        paIndSeguimientoDTO.setProgramado(paIndicadorAnualizaDTO.getMagnitud());
                    }
                    if (paIndicadorAnualizaDTO.getVigencia().equals(peticion.getVigencia())) {
                        totalProgramado = totalProgramado.add(paIndicadorAnualizaDTO.getMagnitud());
                    }
                }
            }

            for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaSegIndVigActual) {
                BigDecimal ejecucionAcumulada = paIndSeguimientoDTO.getMagnitud();
                ejecucionAcumulada = ejecucionAcumulada.add(totalSeguimiento);
                ejecucionAcumulada = ejecucionAcumulada.divide(totalProgramado, 4, RoundingMode.HALF_DOWN);

                ejecucionAcumulada = ejecucionAcumulada.multiply(BigDecimal.valueOf(100.000));
                paIndSeguimientoDTO.setEjecucionAcumulada(ejecucionAcumulada.toString().concat("%"));
            }

        } else if (peticion.getIdLsTipoAnualiza().equals(tipoConst.getValor())) {
            BigDecimal totalProgramado = new BigDecimal(0);
            BigDecimal totalSeguimiento = new BigDecimal(0);

            int total = 0;
            for (int i = Integer.parseInt(plan.getYearInicio()); i < peticion.getVigencia(); i++) {
                GenericoDTO listaSeguimientos = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(
                        peticion.getIdPaIndicador(), (long) i);
                if (!listaSeguimientos.getLstObjectsDTO().isEmpty()) {
                    listaSeguimiento.add((PaIndSeguimientoDTO) listaSeguimientos.getLstObjectsDTO().get(0));
                }
            }
            GenericoDTO listaProgramado = sessionFacadePA
                    .obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(peticion.getIdPaIndicador());
            List<PaIndicadorAnualizaDTO> listAnua = objectMapper.convertValue(listaProgramado.getLstObjectsDTO(),
                    typeReferenceListPaIndicadorAnualizaDTO);
            for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaSeguimiento) {
                totalSeguimiento = totalSeguimiento.add(paIndSeguimientoDTO.getMagnitud());
                for (PaIndicadorAnualizaDTO paIndicadorAnualizaDTO : listAnua) {

                    if (paIndSeguimientoDTO.getVigencia().equals(paIndicadorAnualizaDTO.getVigencia())) {
                        BigDecimal ejecutadoAnioAnterior = (paIndSeguimientoDTO.getMagnitud()
                                .divide(paIndicadorAnualizaDTO.getMagnitud(), 4, RoundingMode.HALF_DOWN));

                        ejecutadoAnioAnterior = ejecutadoAnioAnterior.multiply(new BigDecimal(100));
                        BigDecimal yearAnterior = ejecutadoAnioAnterior.round(new MathContext(2));
                        spddLogger.mensajeLogger(CONST_VALUE_OF + ejecutadoAnioAnterior + CONST_ROUNDING + yearAnterior, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);
                        paIndSeguimientoDTO.setEjecutadoVigAnteriores(ejecutadoAnioAnterior + "%");
                        paIndSeguimientoDTO.setProgramado(paIndicadorAnualizaDTO.getMagnitud());
                    }

                }
            }
            for (PaIndicadorAnualizaDTO paIndicadorAnualizaDTO : listAnua) {
                if (paIndicadorAnualizaDTO.getMagnitud().compareTo(new BigDecimal(0)) != 0) {
                    totalProgramado = totalProgramado.add(paIndicadorAnualizaDTO.getMagnitud());
                    total++;
                }
            }
            totalProgramado = totalProgramado.divide(new BigDecimal(total));
            for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaSegIndVigActual) {
                totalSeguimiento = totalSeguimiento.add(paIndSeguimientoDTO.getMagnitud());
                totalSeguimiento = totalSeguimiento.divide(new BigDecimal(total));
                totalSeguimiento = totalSeguimiento.divide(totalProgramado, new MathContext(4));
                totalSeguimiento = totalSeguimiento.multiply(new BigDecimal(100));
                paIndSeguimientoDTO.setEjecucionAcumulada(totalSeguimiento.toString().concat("%"));

            }
        } else if (peticion.getIdLsTipoAnualiza().equals(tipoCrec.getValor())) {
            BigDecimal totalProgramado = new BigDecimal(0);
            BigDecimal totalSeguimiento;

            if (peticion.getMagnitudLbIndicador() != null) {

                Map<Long, BigDecimal> valoreEjecutados = new HashMap<>();
                for (int i = Integer.parseInt(plan.getYearInicio()); i < peticion.getVigencia(); i++) {
                    GenericoDTO listaSeguimientos = sessionFacadePA
                            .obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(peticion.getIdPaIndicador(),
                                    (long) i);
                    if (!listaSeguimientos.getLstObjectsDTO().isEmpty()) {
                        listaSeguimiento.add((PaIndSeguimientoDTO) listaSeguimientos.getLstObjectsDTO().get(0));
                    }
                }
                GenericoDTO listaProgramado = sessionFacadePA
                        .obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(peticion.getIdPaIndicador());
                List<PaIndicadorAnualizaDTO> listAnua = objectMapper.convertValue(listaProgramado.getLstObjectsDTO(),
                        typeReferenceListPaIndicadorAnualizaDTO);
                for (PaIndicadorAnualizaDTO paIndicadorAnualizaDTO : listAnua) {
                    if (paIndicadorAnualizaDTO.getMagnitud().compareTo(new BigDecimal(0)) != 0) {
                        totalProgramado = paIndicadorAnualizaDTO.getMagnitud();

                    }
                }
                for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaSeguimiento) {
                    valoreEjecutados.put(paIndSeguimientoDTO.getVigencia(), paIndSeguimientoDTO.getMagnitud());
                    for (PaIndicadorAnualizaDTO paIndicadorAnualizaDTO : listAnua) {

                        if (paIndSeguimientoDTO.getVigencia().equals(paIndicadorAnualizaDTO.getVigencia())) {
                            BigDecimal ejecutadoAnioAnterior;
                            if (paIndicadorAnualizaDTO.getMagnitud().compareTo(peticion.getMagnitudLbIndicador()) == 0
                                    && paIndSeguimientoDTO.getMagnitud()
                                    .compareTo(paIndicadorAnualizaDTO.getMagnitud()) > 0) {
                                BigDecimal numerador = paIndSeguimientoDTO.getMagnitud()
                                        .subtract(peticion.getMagnitudLbIndicador());
                                BigDecimal denominador = totalProgramado.subtract(peticion.getMagnitudLbIndicador());
                                ejecutadoAnioAnterior = numerador.divide(denominador, 4, RoundingMode.HALF_EVEN);
                                ejecutadoAnioAnterior = ejecutadoAnioAnterior.multiply(new BigDecimal(100));
                                BigDecimal yearAnterior = ejecutadoAnioAnterior.round(new MathContext(2));
                                spddLogger.mensajeLogger(CONST_VALUE_OF + ejecutadoAnioAnterior + CONST_ROUNDING + yearAnterior, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);
                                paIndSeguimientoDTO.setEjecutadoVigAnteriores(ejecutadoAnioAnterior + "%");
                                paIndSeguimientoDTO.setProgramado(paIndicadorAnualizaDTO.getMagnitud());
                            } else if (paIndicadorAnualizaDTO.getVigencia().equals(new Long(plan.getYearInicio()))) {
                                BigDecimal numerador = paIndSeguimientoDTO.getMagnitud()
                                        .subtract(peticion.getMagnitudLbIndicador());
                                BigDecimal denominador = paIndicadorAnualizaDTO.getMagnitud()
                                        .subtract(peticion.getMagnitudLbIndicador());
                                ejecutadoAnioAnterior = numerador.divide(denominador, 4, RoundingMode.HALF_EVEN);
                                ejecutadoAnioAnterior = ejecutadoAnioAnterior.multiply(new BigDecimal(100));
                                BigDecimal yearAnterior = ejecutadoAnioAnterior.round(new MathContext(2));
                                spddLogger.mensajeLogger(CONST_VALUE_OF + ejecutadoAnioAnterior + CONST_ROUNDING + yearAnterior, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);
                                paIndSeguimientoDTO.setEjecutadoVigAnteriores(ejecutadoAnioAnterior + "%");
                                paIndSeguimientoDTO.setProgramado(paIndicadorAnualizaDTO.getMagnitud());
                            } else {
                                BigDecimal numerador = paIndSeguimientoDTO.getMagnitud()
                                        .subtract(valoreEjecutados.get(paIndicadorAnualizaDTO.getVigencia()));
                                BigDecimal denominador = paIndicadorAnualizaDTO.getMagnitud()
                                        .subtract(valoreEjecutados.get(paIndicadorAnualizaDTO.getVigencia() - 1));
                                ejecutadoAnioAnterior = numerador.divide(denominador, 4, RoundingMode.HALF_EVEN);
                                ejecutadoAnioAnterior = ejecutadoAnioAnterior.multiply(new BigDecimal(100));
                                BigDecimal yearAnterior = ejecutadoAnioAnterior.round(new MathContext(2));
                                spddLogger.mensajeLogger(CONST_VALUE_OF + ejecutadoAnioAnterior + CONST_ROUNDING + yearAnterior, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);
                                paIndSeguimientoDTO.setEjecutadoVigAnteriores(ejecutadoAnioAnterior + "%");
                                paIndSeguimientoDTO.setProgramado(paIndicadorAnualizaDTO.getMagnitud());
                            }

                        }

                    }

                }
                for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaSegIndVigActual) {
                    BigDecimal numerador = paIndSeguimientoDTO.getMagnitud()
                            .subtract(peticion.getMagnitudLbIndicador());
                    BigDecimal denominador = totalProgramado.subtract(peticion.getMagnitudLbIndicador());
                    totalSeguimiento = numerador.divide(denominador, 4, RoundingMode.HALF_DOWN);
                    totalSeguimiento = totalSeguimiento.multiply(new BigDecimal(100));
                    paIndSeguimientoDTO.setEjecucionAcumulada(totalSeguimiento.toString().concat("%"));
                }
            } else {

                for (int i = Integer.parseInt(plan.getYearInicio()); i < peticion.getVigencia(); i++) {
                    GenericoDTO listaSeguimientos = sessionFacadePA
                            .obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(peticion.getIdPaIndicador(),
                                    (long) i);
                    if (!listaSeguimientos.getLstObjectsDTO().isEmpty()) {
                        listaSeguimiento.add((PaIndSeguimientoDTO) listaSeguimientos.getLstObjectsDTO().get(0));
                    }
                }
                GenericoDTO listaProgramado = sessionFacadePA
                        .obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(peticion.getIdPaIndicador());
                List<PaIndicadorAnualizaDTO> listAnua = objectMapper.convertValue(listaProgramado.getLstObjectsDTO(),
                        typeReferenceListPaIndicadorAnualizaDTO);
                for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaSeguimiento) {

                    for (PaIndicadorAnualizaDTO paIndicadorAnualizaDTO : listAnua) {

                        if (paIndSeguimientoDTO.getVigencia().equals(paIndicadorAnualizaDTO.getVigencia())) {
                            BigDecimal ejecutadoAnioAnterior = (paIndSeguimientoDTO.getMagnitud()
                                    .divide(paIndicadorAnualizaDTO.getMagnitud(), 4, RoundingMode.HALF_DOWN));

                            ejecutadoAnioAnterior = ejecutadoAnioAnterior.multiply(new BigDecimal(100));
                            BigDecimal yearAnterior = ejecutadoAnioAnterior.round(new MathContext(2));
                            spddLogger.mensajeLogger(CONST_VALUE_OF + ejecutadoAnioAnterior + CONST_ROUNDING + yearAnterior, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);

                            paIndSeguimientoDTO.setEjecutadoVigAnteriores(ejecutadoAnioAnterior + "%");
                            paIndSeguimientoDTO.setProgramado(paIndicadorAnualizaDTO.getMagnitud());
                        }

                    }
                }

                for (PaIndicadorAnualizaDTO paIndicadorAnualizaDTO : listAnua) {
                    if (paIndicadorAnualizaDTO.getMagnitud().compareTo(new BigDecimal(0)) != 0) {
                        totalProgramado = paIndicadorAnualizaDTO.getMagnitud();
                    }
                }
                for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaSegIndVigActual) {
                    totalSeguimiento = paIndSeguimientoDTO.getMagnitud().divide(totalProgramado, 4,
                            RoundingMode.HALF_DOWN);
                    totalSeguimiento = totalSeguimiento.multiply(new BigDecimal(100));
                    paIndSeguimientoDTO.setEjecucionAcumulada(totalSeguimiento.toString().concat("%"));

                }
            }
        } else if (peticion.getIdLsTipoAnualiza().equals(tipoDesc.getValor())) {

            BigDecimal totalProgramado = new BigDecimal(0);
            BigDecimal totalSeguimiento;
            if (peticion.getMagnitudLbIndicador() == null) {
                for (int i = Integer.parseInt(plan.getYearInicio()); i < peticion.getVigencia(); i++) {
                    GenericoDTO listaSeguimientos = sessionFacadePA
                            .obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(peticion.getIdPaIndicador(),
                                    (long) i);
                    if (!listaSeguimientos.getLstObjectsDTO().isEmpty()) {
                        listaSeguimiento.add((PaIndSeguimientoDTO) listaSeguimientos.getLstObjectsDTO().get(0));
                    }
                }
                GenericoDTO listaProgramado = sessionFacadePA
                        .obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(peticion.getIdPaIndicador());
                List<PaIndicadorAnualizaDTO> listAnua = objectMapper.convertValue(listaProgramado.getLstObjectsDTO(),
                        typeReferenceListPaIndicadorAnualizaDTO);
                for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaSeguimiento) {

                    for (PaIndicadorAnualizaDTO paIndicadorAnualizaDTO : listAnua) {

                        if (paIndSeguimientoDTO.getVigencia().equals(paIndicadorAnualizaDTO.getVigencia())) {
                            BigDecimal ejecutadoAnioAnterior = (paIndicadorAnualizaDTO.getMagnitud()
                                    .divide(paIndSeguimientoDTO.getMagnitud(), 4, RoundingMode.HALF_DOWN));

                            ejecutadoAnioAnterior = ejecutadoAnioAnterior.multiply(new BigDecimal(100));
                            BigDecimal yearAnterior = ejecutadoAnioAnterior.round(new MathContext(2));
                            spddLogger.mensajeLogger(CONST_VALUE_OF + ejecutadoAnioAnterior + CONST_ROUNDING + yearAnterior, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);
                            paIndSeguimientoDTO.setEjecutadoVigAnteriores(ejecutadoAnioAnterior + "%");
                            paIndSeguimientoDTO.setProgramado(paIndicadorAnualizaDTO.getMagnitud());
                        }

                    }
                }

                for (PaIndicadorAnualizaDTO paIndicadorAnualizaDTO : listAnua) {
                    if (paIndicadorAnualizaDTO.getMagnitud().compareTo(new BigDecimal(0)) != 0) {
                        totalProgramado = paIndicadorAnualizaDTO.getMagnitud();
                    }
                }
                for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaSegIndVigActual) {

                    totalSeguimiento = totalProgramado.divide(paIndSeguimientoDTO.getMagnitud(), 4,
                            RoundingMode.HALF_DOWN);
                    totalSeguimiento = totalSeguimiento.multiply(new BigDecimal(100));
                    paIndSeguimientoDTO.setEjecucionAcumulada(totalSeguimiento.toString().concat("%"));

                }
            } else {
                Map<Long, BigDecimal> valoreEjecutados = new HashMap<>();
                for (int i = Integer.parseInt(plan.getYearInicio()); i < peticion.getVigencia(); i++) {
                    GenericoDTO listaSeguimientos = sessionFacadePA
                            .obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(peticion.getIdPaIndicador(),
                                    (long) i);
                    if (!listaSeguimientos.getLstObjectsDTO().isEmpty()) {
                        listaSeguimiento.add((PaIndSeguimientoDTO) listaSeguimientos.getLstObjectsDTO().get(0));
                    }
                }
                GenericoDTO listaProgramado = sessionFacadePA
                        .obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(peticion.getIdPaIndicador());
                List<PaIndicadorAnualizaDTO> listAnua = objectMapper.convertValue(listaProgramado.getLstObjectsDTO(),
                        typeReferenceListPaIndicadorAnualizaDTO);
                for (PaIndicadorAnualizaDTO paIndicadorAnualizaDTO : listAnua) {
                    if (paIndicadorAnualizaDTO.getMagnitud().compareTo(new BigDecimal(0)) != 0) {
                        totalProgramado = paIndicadorAnualizaDTO.getMagnitud();

                    }
                }
                for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaSeguimiento) {
                    valoreEjecutados.put(paIndSeguimientoDTO.getVigencia(), paIndSeguimientoDTO.getMagnitud());
                    for (PaIndicadorAnualizaDTO paIndicadorAnualizaDTO : listAnua) {

                        if (paIndSeguimientoDTO.getVigencia().equals(paIndicadorAnualizaDTO.getVigencia())) {
                            BigDecimal ejecutadoAnioAnterior;
                            if (paIndicadorAnualizaDTO.getMagnitud().compareTo(peticion.getMagnitudLbIndicador()) == 0
                                    && paIndSeguimientoDTO.getMagnitud()
                                    .compareTo(paIndicadorAnualizaDTO.getMagnitud()) < 0) {
                                BigDecimal numerador = peticion.getMagnitudLbIndicador()
                                        .subtract(paIndSeguimientoDTO.getMagnitud());
                                BigDecimal denominador = peticion.getMagnitudLbIndicador().subtract(totalProgramado);
                                ejecutadoAnioAnterior = numerador.divide(denominador, 4, RoundingMode.HALF_DOWN);
                                ejecutadoAnioAnterior = ejecutadoAnioAnterior.multiply(new BigDecimal(100));
                                BigDecimal yearAnterior = ejecutadoAnioAnterior.round(new MathContext(2));
                                spddLogger.mensajeLogger(CONST_VALUE_OF + ejecutadoAnioAnterior + CONST_ROUNDING + yearAnterior, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);
                                paIndSeguimientoDTO.setEjecutadoVigAnteriores(ejecutadoAnioAnterior + "%");
                                paIndSeguimientoDTO.setProgramado(paIndicadorAnualizaDTO.getMagnitud());
                            } else if (paIndicadorAnualizaDTO.getVigencia().equals(new Long(plan.getYearInicio()))) {
                                BigDecimal numerador = peticion.getMagnitudLbIndicador()
                                        .subtract(paIndSeguimientoDTO.getMagnitud());
                                BigDecimal denominador = peticion.getMagnitudLbIndicador()
                                        .subtract(paIndicadorAnualizaDTO.getMagnitud());
                                ejecutadoAnioAnterior = numerador.divide(denominador, 4, RoundingMode.HALF_DOWN);
                                ejecutadoAnioAnterior = ejecutadoAnioAnterior.multiply(new BigDecimal(100));
                                BigDecimal yearAnterior = ejecutadoAnioAnterior.round(new MathContext(2));
                                spddLogger.mensajeLogger(CONST_VALUE_OF + ejecutadoAnioAnterior + CONST_ROUNDING + yearAnterior, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);
                                paIndSeguimientoDTO.setEjecutadoVigAnteriores(ejecutadoAnioAnterior + "%");
                                paIndSeguimientoDTO.setProgramado(paIndicadorAnualizaDTO.getMagnitud());
                            } else {
                                BigDecimal numerador = valoreEjecutados.get(paIndicadorAnualizaDTO.getVigencia() - 1)
                                        .subtract(paIndSeguimientoDTO.getMagnitud());
                                BigDecimal denominador = valoreEjecutados.get(paIndicadorAnualizaDTO.getVigencia() - 1)
                                        .subtract(paIndicadorAnualizaDTO.getMagnitud());
                                ejecutadoAnioAnterior = numerador.divide(denominador, 4, RoundingMode.HALF_DOWN);
                                ejecutadoAnioAnterior = ejecutadoAnioAnterior.multiply(new BigDecimal(100));
                                BigDecimal yearAnterior = ejecutadoAnioAnterior.round(new MathContext(2));
                                spddLogger.mensajeLogger(CONST_VALUE_OF + ejecutadoAnioAnterior + CONST_ROUNDING + yearAnterior, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);
                                paIndSeguimientoDTO.setEjecutadoVigAnteriores(ejecutadoAnioAnterior + "%");
                                paIndSeguimientoDTO.setProgramado(paIndicadorAnualizaDTO.getMagnitud());
                            }

                        }

                    }

                }
                for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaSegIndVigActual) {
                    BigDecimal numerador = peticion.getMagnitudLbIndicador()
                            .subtract(paIndSeguimientoDTO.getMagnitud());
                    BigDecimal denominador = peticion.getMagnitudLbIndicador().subtract(totalProgramado);
                    totalSeguimiento = numerador.divide(denominador, 4, RoundingMode.HALF_DOWN);
                    totalSeguimiento = totalSeguimiento.multiply(new BigDecimal(100));
                    paIndSeguimientoDTO.setEjecucionAcumulada(totalSeguimiento.toString().concat("%"));
                }
            }
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaSeguimiento));
        respuesta.setLstObjectsDTO2(new ArrayList<>(listaSegIndVigActual));
        return respuesta;
    }

    @Override
    public PaAfsPlanificacionDTO obtenerFechaCorteCronogramaTareas(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions {
        ReglaNegocioLsDTO reglaNegocioTipoLocal = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL);
        if (peticion.getIdLsTipoPlan().equals(reglaNegocioTipoLocal.getValor())) {
            PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
            peticion.setIdPlanDesarrollo(pdlDTO.getIdPlanDesarrollo());
        }
        GenericoDTO listaPaAfsPlanificacionGenerica = sessionFacadePA
                .obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(peticion.getIdPlanDesarrollo(),
                        peticion.getIdLsTipoPlan(), peticion.getIdLsProceso(), peticion.getVigencia());
        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(
                listaPaAfsPlanificacionGenerica.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        if (!listaPaAfsPlanificacion.isEmpty())
            respuesta = listaPaAfsPlanificacion.get(0);
        if (listaPaAfsPlanificacion.size() > 1)
            respuesta.setFechaReporteAuxiliar(listaPaAfsPlanificacion.get(1).getFechaReporte());
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosMesEjecutadoEnFechaCorte(PaAfsPlanificacionDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        GenericoDTO listaPaAfsPlanificacionGenerica = sessionFacadePA
                .obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(peticion.getIdPlanDesarrollo(),
                        peticion.getIdLsTipoPlan(), peticion.getIdLsProceso(), peticion.getVigencia());
        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(
                listaPaAfsPlanificacionGenerica.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);

        Long year;
        int mesInicio;
        int mesFin;

        if (listaPaAfsPlanificacion.size() >= 2) {
            String[] auxiliar = listaPaAfsPlanificacion.get(1).getFechaReporte().split("/");
            String[] auxiliar2 = listaPaAfsPlanificacion.get(0).getFechaReporte().split("/");
            Long yearAux1 = Long.parseLong(auxiliar[2]);
            Long yearAux2 = Long.parseLong(auxiliar2[2]);
            if (yearAux1.equals(yearAux2))
                mesInicio = Integer.parseInt(auxiliar[1]);
            else
                mesInicio = 1;
            mesFin = Integer.parseInt(auxiliar2[1]);
            year = yearAux2;
        } else if (listaPaAfsPlanificacion.size() == 1) {
            mesInicio = 1;
            String[] auxiliar = listaPaAfsPlanificacion.get(0).getFechaReporte().split("/");
            mesFin = Integer.parseInt(auxiliar[1]);
            year = Long.parseLong(auxiliar[2]);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_TAREA_SEG_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            return respuesta;
        }
        List<PaTareaSegDTO> meses = new ArrayList<>();
        PaTareaSegDTO mes;
        for (int i = mesInicio; i < mesFin; i++) {
            mes = sessionFacadePA.obtenerPaTareaSegPorIdTareaVigenciaYMes(peticion.getIdTarea(), year, (long) i);
            if (mes != null)
                meses.add(mes);
            else {
                mes = new PaTareaSegDTO();
                mes.setMes((long) i);
                mes.setVigencia(year);
                mes.setIdTarea(peticion.getIdTarea());
                meses.add(mes);
            }
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        respuesta.setLstObjectsDTO(new ArrayList<>(meses));

        return respuesta;
    }

    @Override
    public PddDTO consultarPddSaliente(Long idPlanDesarrolloVigente, Long vigencia) throws SpddExceptions {
        PddDTO respuesta = new PddDTO();

        if (idPlanDesarrolloVigente != null && vigencia != null) {
            ParametroGeneralDTO parametroAnioVigenteSistema = sessionFacadeAFS
                    .consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);

            PddDTO pddDTOVigente = sessionFacadeIP.consultarPddPorID(idPlanDesarrolloVigente);

            if (pddDTOVigente.getYearInicio().equalsIgnoreCase(vigencia.toString())
                    && pddDTOVigente.getYearInicio().equalsIgnoreCase(parametroAnioVigenteSistema.getArgumento())) {
                Long idPlanDesarrolloSaliente = idPlanDesarrolloVigente - 1L;

                respuesta = sessionFacadeIP.consultarPddPorID(idPlanDesarrolloSaliente);

                if (respuesta != null && respuesta.getIdPlanDesarrollo() != null) {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                } else {
                    respuesta = new PddDTO();
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                }
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_VALIDACION_VIGENCIA_SELECCIONADA_NO_CORRESPONDE_A_PRIMER_ANIO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPaTareaSegPorIdTarea(Long idTarea) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.obtenerTodosPaTareaSegPorIdTarea(idTarea);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public PdlDTO consultarPdlSaliente(Long idPlanDesarrolloLocalVigente, Long vigencia) throws SpddExceptions {
        PdlDTO respuesta = new PdlDTO();

        if (idPlanDesarrolloLocalVigente != null && vigencia != null) {
            ParametroGeneralDTO parametroAnioVigenteSistema = sessionFacadeAFS
                    .consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);

            PdlDTO pdlDTOVigente = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(idPlanDesarrolloLocalVigente);

            if (pdlDTOVigente.getYearInicio().equalsIgnoreCase(vigencia.toString())
                    && pdlDTOVigente.getYearInicio().equalsIgnoreCase(parametroAnioVigenteSistema.getArgumento())) {

                respuesta = sessionFacadeIP.consultarPdlUltimoFinalizado(pdlDTOVigente.getCodigoEntidad());

                if (respuesta != null && respuesta.getIdPlanLocal() != null) {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                } else {
                    respuesta = new PdlDTO();
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                }
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_VALIDACION_VIGENCIA_SELECCIONADA_NO_CORRESPONDE_A_PRIMER_ANIO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarIndicadorPDDSeguimiento(PaIndicadorDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta;
        if (peticion.getIdPlanAperturaAnterior() == null || peticion.getIdPlanAperturaAnterior() == 0L) {
            respuesta = sessionFacadePA.obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimiento(
                    peticion.getIdPlanDesarrollo(), peticion.getVigencia(), peticion.getCodigoEntidad());
        } else {
            respuesta = sessionFacadePA.obtenerTodosPaIndicadorHIsPorIdPddYVigenciaYEntidadYIdValidacion(
                    peticion.getIdPlanDesarrollo(), peticion.getVigencia(), peticion.getCodigoEntidad(), peticion.getIdPlanAperturaAnterior());
        }

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public PaIndicadorDTO obtenerPaIndicadorPorId(Long idPaIndicador) throws SpddExceptions {
        PaIndicadorDTO respuesta = sessionFacadePA.consultarPaIndicadorPorId(idPaIndicador);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public PaIndSeguimientoDTO obtenerPaIndSegPorId(Long idSegInd) throws SpddExceptions {
        PaIndSeguimientoDTO respuesta = sessionFacadePA.obtenerPaIndSeguimientoPorId(idSegInd);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarSegMagnitudesPorIdPAUbicacion(Long idPaUbicacion, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (idPlanValidacionAnterior.equals(0L)) {
            List<PaActUbiSegMag> listaRespuesta = sessionFacadePA.consultarPaActUbiSegMagPorIdPaUbicacion(idPaUbicacion, vigencia);

            List<PaActUbiSegMagDTO> listaRespuestatemp = new ArrayList<>();

            for (PaActUbiSegMag paActUbiSegMagTemp : listaRespuesta) {
                // Agregar seguimiento magnitud
                PaActUbiSegMagDTO paActUbiSegMagDTO = consultarPaActUbiSegMagPorIdUbiSeg(paActUbiSegMagTemp.getIdUbiSeg());
                listaRespuestatemp.add(paActUbiSegMagDTO);
            }

            respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuestatemp));
        } else {
            List<PaActUbiSegMagHis> listaRespuesta = sessionFacadePA.consultarPaActUbiSegMagPorIdPaUbicacionHis(idPaUbicacion, idPlanValidacionAnterior);

            List<PaActUbiSegMagHisDTO> listaRespuestatemp = new ArrayList<>();

            for (PaActUbiSegMagHis paActUbiSegMagTemp : listaRespuesta) {
                // Agregar seguimiento magnitud
                PaActUbiSegMagHisDTO paActUbiSegMagDTO = consultarPaActUbiSegMagPorIdUbiSegHis(
                        paActUbiSegMagTemp.getIdUbiSeg().getIdUbiSeg(), idPlanValidacionAnterior);
                listaRespuestatemp.add(paActUbiSegMagDTO);
            }

            respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuestatemp));
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    /**
     * Metodo que permite consultar Pa, Acta, Ubicacion, Seguimieento, Maganitud, por Id Ubi Seg
     *
     * @param idUbiSeg Long que contiene el id de la ubicacion seguimiento para filtrar la consulta
     * @return objeto de tipo PaActUbiSegMagDTO que contiene la informacion requerida filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagDTO consultarPaActUbiSegMagPorIdUbiSeg(Long idUbiSeg) throws SpddExceptions {
        PaActUbiSegMagDTO respuesta = new PaActUbiSegMagDTO();

        if (idUbiSeg != null) {
            respuesta = sessionFacadePA.consultarPaActUbiSegMagPorId(idUbiSeg);

            if (respuesta != null && respuesta.getIdUbiSeg() != null) {
                GenericoDTO genericoPaActUbiSegMagVigDTO = sessionFacadePA
                        .consultarTodosPaActUbiSegMagVigPorIdUbiSeg(respuesta.getIdUbiSeg());
                List<PaActUbiSegMagVigDTO> listaPaActUbiSegMagVigDTO = objectMapper.convertValue(
                        genericoPaActUbiSegMagVigDTO.getLstObjectsDTO(), typeReferenceListPaActUbiSegMagVigDTO);
                List<PaActUbiSegMagVigDTO> listaPaActUbiSegMagVigDTOFinal = new ArrayList<>();

                for (PaActUbiSegMagVigDTO paActUbiSegMagVigDTOTemp : listaPaActUbiSegMagVigDTO) {
                    String[] parteNumericaMagContratada = paActUbiSegMagVigDTOTemp.getMagnitudContString().split(",");
                    String[] parteNumericaMagEntregada = paActUbiSegMagVigDTOTemp.getMagnitudEntString().split(",");

                    //Si es entidad
                    BigDecimal porcentajeContratadoSinDecimales = ((new BigDecimal(parteNumericaMagContratada[0])).
                            divide(paActUbiSegMagVigDTOTemp.getRecursos(), 2, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));

                    BigDecimal porcentajeContratadoConDecimales = porcentajeContratadoSinDecimales.setScale(2, RoundingMode.DOWN);
                    paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudContString(porcentajeContratadoConDecimales.toString());

                    BigDecimal porcentajeEntregadoSinDecimales = ((new BigDecimal(parteNumericaMagEntregada[0])).
                            divide(paActUbiSegMagVigDTOTemp.getRecursos(), 2, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
                    BigDecimal porcentajeEntregadoConDecimales = porcentajeEntregadoSinDecimales.setScale(2, RoundingMode.DOWN);
                    paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudEntString(porcentajeEntregadoConDecimales.toString());

                    BigDecimal porcentajeGirosSinDecimales = (paActUbiSegMagVigDTOTemp.getGirosUbiSeg().
                            divide(paActUbiSegMagVigDTOTemp.getMagnitudContUbiSeg().compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ONE : paActUbiSegMagVigDTOTemp.getMagnitudContUbiSeg(), 2, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));

                    BigDecimal porcentajeGirosConDecimales = porcentajeGirosSinDecimales.setScale(2, RoundingMode.DOWN);
                    paActUbiSegMagVigDTOTemp.setPorcentajeGirosString(porcentajeGirosConDecimales.toString());

                    //Si es Alcaldia
                    BigDecimal porcentajeContratadoSinDecimalesAlc = ((new BigDecimal(parteNumericaMagContratada[0])).
                            divide(respuesta.getMagnitudCont().compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ONE : respuesta.getMagnitudCont(), 2, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));

                    BigDecimal porcentajeContratadoConDecimalesAlc = porcentajeContratadoSinDecimalesAlc.setScale(2, RoundingMode.DOWN);
                    paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudContStringAlcaldia(porcentajeContratadoConDecimalesAlc.toString());


                    BigDecimal porcentajeCompromisosSinDecimales = (paActUbiSegMagVigDTOTemp.getCompromisoUbiSeg().
                            divide(paActUbiSegMagVigDTOTemp.getRecursos().compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ONE : paActUbiSegMagVigDTOTemp.getRecursos(), 2, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));

                    BigDecimal porcentajeCompromisosConDecimales = porcentajeCompromisosSinDecimales.setScale(2, RoundingMode.DOWN);
                    paActUbiSegMagVigDTOTemp.setPorcentajeCompromisosString(porcentajeCompromisosConDecimales.toString());

                    listaPaActUbiSegMagVigDTOFinal.add(paActUbiSegMagVigDTOTemp);
                }
                respuesta.setListaPaActUbiSegMagVig(listaPaActUbiSegMagVigDTOFinal);

            } else {
                respuesta = new PaActUbiSegMagDTO();
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }

        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    /**
     * Metodo que permite consultar Pa, Acta, Ubicacion, Seguimieento, Maganitud,Por Id Ubi Seg His
     *
     * @param idUbiSeg                 Long que contiene el id de la ubicacion seguimiento para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Validacion Anterior para filtrar la consulta
     * @return objeto de tipo PaActUbiSegMagDTO que contiene la informacion requerida filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagHisDTO consultarPaActUbiSegMagPorIdUbiSegHis(Long idUbiSeg, Long idPlanValidacionAnterior) throws SpddExceptions {
        PaActUbiSegMagHisDTO respuesta = new PaActUbiSegMagHisDTO();

        if (idUbiSeg != null) {
            respuesta = sessionFacadePA.consultarPaActUbiSegMagPorIdHis(idUbiSeg, idPlanValidacionAnterior);

            if (respuesta != null && respuesta.getIdUbiSeg() != null) {
                GenericoDTO genericoPaActUbiSegMagVigDTO = sessionFacadePA
                        .consultarTodosPaActUbiSegMagVigPorIdUbiSegHis(respuesta.getIdUbiSeg(), idPlanValidacionAnterior);
                List<PaActUbiSegMagViHisDTO> listaPaActUbiSegMagVigDTO = objectMapper.convertValue(
                        genericoPaActUbiSegMagVigDTO.getLstObjectsDTO(), typeReferenceListPaActUbiSegMagViHisDTO);
                List<PaActUbiSegMagViHisDTO> listaPaActUbiSegMagVigDTOFinal = new ArrayList<>();

                for (PaActUbiSegMagViHisDTO paActUbiSegMagVigDTOTemp : listaPaActUbiSegMagVigDTO) {
                    String[] parteNumericaMagContratada = paActUbiSegMagVigDTOTemp.getMagnitudContString().split(",");
                    String[] parteNumericaMagEntregada = paActUbiSegMagVigDTOTemp.getMagnitudEntString().split(",");

                    //Si es entidad
                    BigDecimal porcentajeContratadoSinDecimales = ((new BigDecimal(parteNumericaMagContratada[0])).
                            divide(paActUbiSegMagVigDTOTemp.getRecursos(), 2, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));

                    BigDecimal porcentajeContratadoConDecimales = porcentajeContratadoSinDecimales.setScale(2, RoundingMode.DOWN);
                    paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudContString(porcentajeContratadoConDecimales.toString());

                    BigDecimal porcentajeEntregadoSinDecimales = ((new BigDecimal(parteNumericaMagEntregada[0])).
                            divide(paActUbiSegMagVigDTOTemp.getRecursos(), 2, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
                    BigDecimal porcentajeEntregadoConDecimales = porcentajeEntregadoSinDecimales.setScale(2, RoundingMode.DOWN);
                    paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudEntString(porcentajeEntregadoConDecimales.toString());

                    BigDecimal porcentajeGirosSinDecimales = (paActUbiSegMagVigDTOTemp.getGirosUbiSeg().
                            divide(paActUbiSegMagVigDTOTemp.getMagnitudContUbiSeg().compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ONE : paActUbiSegMagVigDTOTemp.getMagnitudContUbiSeg(), 2, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));

                    BigDecimal porcentajeGirosConDecimales = porcentajeGirosSinDecimales.setScale(2, RoundingMode.DOWN);
                    paActUbiSegMagVigDTOTemp.setPorcentajeGirosString(porcentajeGirosConDecimales.toString());

                    //Si es Alcaldia
                    BigDecimal porcentajeContratadoSinDecimalesAlc = ((new BigDecimal(parteNumericaMagContratada[0])).
                            divide(respuesta.getMagnitudCont().compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ONE : respuesta.getMagnitudCont(), 2, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));

                    BigDecimal porcentajeContratadoConDecimalesAlc = porcentajeContratadoSinDecimalesAlc.setScale(2, RoundingMode.DOWN);
                    paActUbiSegMagVigDTOTemp.setPorcentajeMagnitudContStringAlcaldia(porcentajeContratadoConDecimalesAlc.toString());


                    BigDecimal porcentajeCompromisosSinDecimales = (paActUbiSegMagVigDTOTemp.getCompromisoUbiSeg().
                            divide(paActUbiSegMagVigDTOTemp.getRecursos().compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ONE : paActUbiSegMagVigDTOTemp.getRecursos(), 2, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));

                    BigDecimal porcentajeCompromisosConDecimales = porcentajeCompromisosSinDecimales.setScale(2, RoundingMode.DOWN);
                    paActUbiSegMagVigDTOTemp.setPorcentajeCompromisosString(porcentajeCompromisosConDecimales.toString());

                    listaPaActUbiSegMagVigDTOFinal.add(paActUbiSegMagVigDTOTemp);
                }
                respuesta.setListaPaActUbiSegMagVigHis(listaPaActUbiSegMagVigDTOFinal);

            } else {
                respuesta = new PaActUbiSegMagHisDTO();
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }

        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    /**
     * Metodo que permite obtener Todos Pa Act Ubi Desagrega Anua Por Id Pa Ubicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (idPaUbicacion != null) {
            List<PaActUbiDesagregaAnua> listaPaActUbiDesagregaAnua = sessionFacadePA.obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(idPaUbicacion);
            List<PaActUbiDesagregaAnuaDTO> listaDesagregacionAnua = new ArrayList<>();
            for (PaActUbiDesagregaAnua paActUbiDesagregaAnuaTemp : listaPaActUbiDesagregaAnua) {
                PaActUbiDesagregaAnuaDTO paActUbiDesagregaAnuaDTOTemp = new PaActUbiDesagregaAnuaDTO();
                GenericoDTO genericoPaActUbiDesagregacionDTO = sessionFacadePA.obtenerTodosPaActUbiDesagregacionPorIdDesagrega(paActUbiDesagregaAnuaTemp.getIdDesagrega());
                TypeReference<List<PaActUbiDesagregacionDTO>> typePaActUbiDesagregacionDTO = new TypeReference<List<PaActUbiDesagregacionDTO>>() {
                };
                List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacionDTO = objectMapper.convertValue(genericoPaActUbiDesagregacionDTO.getLstObjectsDTO(),
                        typePaActUbiDesagregacionDTO);

                paActUbiDesagregaAnuaDTOTemp.setListaPaActUbiDesagregacionDTO(listaPaActUbiDesagregacionDTO);
                paActUbiDesagregaAnuaDTOTemp.setIdDesagrega(paActUbiDesagregaAnuaTemp.getIdDesagrega());
                paActUbiDesagregaAnuaDTOTemp.setIdPaUbicacion(paActUbiDesagregaAnuaTemp.getIdPaUbicacion().getIdPaUbicacion());
                paActUbiDesagregaAnuaDTOTemp.setVigencia(paActUbiDesagregaAnuaTemp.getVigencia());
                paActUbiDesagregaAnuaDTOTemp.setVigencia1(paActUbiDesagregaAnuaTemp.getVigOrigen());

                listaDesagregacionAnua.add(paActUbiDesagregaAnuaDTOTemp);

            }

            respuesta.setLstObjectsDTO(new ArrayList<>(listaDesagregacionAnua));

        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPoblacionAtendidaPorEtarioYUbicacion(Long idUbiEtario, Long vigencia, Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (idUbiEtario != null && idPaUbicacion != null) {
            PaActUbiSegPobDTO dtoFiltros = new PaActUbiSegPobDTO();
            dtoFiltros.setIdUbiEtario(idUbiEtario);
            dtoFiltros.setIdPaUbicacion(idPaUbicacion);
            dtoFiltros.setVigencia(vigencia);
            if (idPlanValidacionAnterior.equals(0L)) {
                respuesta = sessionFacadePA.consultarTodosPaActUbiSegPobPorFiltro(dtoFiltros);
                if (!idUbiEtario.equals(0L) && !idPaUbicacion.equals(0L)) {
                    PaActUbiEtarioDTO etarioPlanAccion = sessionFacadePA.obtenerGrupoEtarioPorIdUbiEtario(idUbiEtario);
                    respuesta.setBooleanGeneral(etarioPlanAccion == null || etarioPlanAccion.getIdUbiEtario() == null);
                }
            } else {
                dtoFiltros.setIdPlanValidacionAnterior(idPlanValidacionAnterior);
                respuesta = sessionFacadePA.consultarTodosPaActUbiSegPobPorFiltroHis(dtoFiltros);
                if (!idUbiEtario.equals(0L) && !idPaUbicacion.equals(0L)) {
                    PaActUbiEtarioHisDTO etarioPlanAccion = sessionFacadePA.obtenerGrupoEtarioPorIdUbiEtarioHisValidacion(idUbiEtario, idPlanValidacionAnterior);
                    respuesta.setBooleanGeneral(etarioPlanAccion == null || etarioPlanAccion.getIdUbiEtario() == null);
                }
            }
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerGrupoAtendidoPorIdSegPob(Long idSegPob, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (idSegPob != null) {
            if (idPlanValidacionAnterior.equals(0L)) {
                respuesta = sessionFacadePA.consultarTodosPaActUbiSegCondPorIdSegPob(idSegPob);
            } else {
                respuesta = sessionFacadePA.consultarTodosPaActUbiSegCondPorIdSegPobHis(idSegPob, idPlanValidacionAnterior);
            }
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerEtarioGrupoPorIdUbiEtario(Long idUbiEtario) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (idUbiEtario != null) {
            respuesta = sessionFacadePA.obtenerEtarioGrupoPorIdUbiEtarioSeguimiento(idUbiEtario);
            GenericoDTO genericoGruposPlanAccion = sessionFacadePA.obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtario(idUbiEtario);
            respuesta.setBooleanGeneral(respuesta.getLstObjectsDTO().size() != genericoGruposPlanAccion.getLstObjectsDTO().size()
                    && genericoGruposPlanAccion.getLstObjectsDTO().isEmpty());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }
        return respuesta;
    }

    @Override
    public GenericoDTO sumaCompromisosingresadosNivelUbicacionDeActivDelProy(
            String idPaUbicaciones, String actividadSeleccionada, Long idProyInversion, Long idPlanValidacionAnterior) throws SpddExceptions {

        GenericoDTO resp = new GenericoDTO();
        if (idPlanValidacionAnterior.equals(0L)) {
            TypeReference<List<PaActUbicacionDTO>> typePaActividadAsociadaDTO = new TypeReference<List<PaActUbicacionDTO>>() {
            };

            BigDecimal sumaCompromisos = new BigDecimal(0);
            BigDecimal sumaGiros = new BigDecimal(0);

            //Se recorren las actividades de PA asociadas al proyecto de inversión
            List<PaActividadAsociadaDTO> actividadesAsociadasProyectoInversion = sessionFacadePA.consultarPaActividadAsociadaPorIdProyInversion(idProyInversion);

            for (PaActividadAsociadaDTO actividadAsociadaDTO : actividadesAsociadasProyectoInversion) {
                GenericoDTO respubicActi = consultarTodosPaActUbicacionPorIdPaActividad(actividadAsociadaDTO.getIdPaActividad());

                //Se recorren las ubicaciones para obtener las magnitudes
                List<PaActUbicacionDTO> listaPaActUbicacionDTO = objectMapper.convertValue(respubicActi.getLstObjectsDTO(),
                        typePaActividadAsociadaDTO);

                //Se obtienen todas las ubicaciones asociadas a la actividad seleccionada
                for (PaActUbicacionDTO paActUbicacionDTO : listaPaActUbicacionDTO) {
                    List<PaActUbiSegMag> listaRespuesta = sessionFacadePA.consultarPaActUbiSegMagPorIdPaUbicacion(paActUbicacionDTO.getIdPaUbicacion(), null);

                    for (PaActUbiSegMag paActUbiSegMagTemp : listaRespuesta) {
                        sumaCompromisos = sumaCompromisos.add(paActUbiSegMagTemp.getCompromiso() != null ? paActUbiSegMagTemp.getCompromiso() : new BigDecimal(0));
                        sumaGiros = sumaGiros.add(paActUbiSegMagTemp.getGiros() != null ? paActUbiSegMagTemp.getGiros() : new BigDecimal(0));
                    }
                }
            }

            resp.setTotal1(sumaCompromisos);
            resp.setTotal2(sumaGiros);

            //Se obtiene el compromiso y el giro de las ubicaciones por actividad

            BigDecimal sumaCompromisosPorAct = new BigDecimal(0);
            BigDecimal sumaGirosPorAct = new BigDecimal(0);

            GenericoDTO respubicActi = consultarTodosPaActUbicacionPorIdPaActividad(new Long(actividadSeleccionada));

            //Se recorren las ubicaciones para obtener las magnitudes
            List<PaActUbicacionDTO> listaPaActUbicacionDTO = objectMapper.convertValue(respubicActi.getLstObjectsDTO(),
                    typePaActividadAsociadaDTO);

            //Se obtienen todas las ubicaciones asociadas a la actividad seleccionada
            for (PaActUbicacionDTO paActUbicacionDTO : listaPaActUbicacionDTO) {
                List<PaActUbiSegMag> listaRespuesta = sessionFacadePA.consultarPaActUbiSegMagPorIdPaUbicacion(paActUbicacionDTO.getIdPaUbicacion(), null);

                for (PaActUbiSegMag paActUbiSegMagTemp : listaRespuesta) {
                    sumaCompromisosPorAct = sumaCompromisosPorAct.add(paActUbiSegMagTemp.getCompromiso() != null ? paActUbiSegMagTemp.getCompromiso() : new BigDecimal(0));
                    sumaGirosPorAct = sumaGirosPorAct.add(paActUbiSegMagTemp.getGiros() != null ? paActUbiSegMagTemp.getGiros() : new BigDecimal(0));
                }
            }

            resp.setTotal3(sumaCompromisosPorAct);
            resp.setTotal4(sumaGirosPorAct);
        } else {
            TypeReference<List<PaActUbicacionHisDTO>> typePaActividadAsociadaDTO = new TypeReference<List<PaActUbicacionHisDTO>>() {
            };

            BigDecimal sumaCompromisos = new BigDecimal(0);
            BigDecimal sumaGiros = new BigDecimal(0);

            //Se recorren las actividades de PA asociadas al proyecto de inversión
            List<PaActividadAsociadaHisDTO> actividadesAsociadasProyectoInversion = sessionFacadePA.consultarPaActividadAsociadaPorIdProyInversionHis(idProyInversion, idPlanValidacionAnterior);

            for (PaActividadAsociadaHisDTO actividadAsociadaDTO : actividadesAsociadasProyectoInversion) {
                GenericoDTO respubicActi = consultarTodosPaActUbicacionPorIdPaActividadHis(actividadAsociadaDTO.getIdPaActividad(), idPlanValidacionAnterior);

                //Se recorren las ubicaciones para obtener las magnitudes
                List<PaActUbicacionHisDTO> listaPaActUbicacionDTO = objectMapper.convertValue(respubicActi.getLstObjectsDTO(),
                        typePaActividadAsociadaDTO);

                //Se obtienen todas las ubicaciones asociadas a la actividad seleccionada
                for (PaActUbicacionHisDTO paActUbicacionDTO : listaPaActUbicacionDTO) {
                    List<PaActUbiSegMagHis> listaRespuesta = sessionFacadePA.consultarPaActUbiSegMagPorIdPaUbicacionHis(paActUbicacionDTO.getIdPaUbicacion(), idPlanValidacionAnterior);

                    for (PaActUbiSegMagHis paActUbiSegMagTemp : listaRespuesta) {
                        sumaCompromisos = sumaCompromisos.add(paActUbiSegMagTemp.getCompromiso() != null ? paActUbiSegMagTemp.getCompromiso() : new BigDecimal(0));
                        sumaGiros = sumaGiros.add(paActUbiSegMagTemp.getGiros() != null ? paActUbiSegMagTemp.getGiros() : new BigDecimal(0));
                    }
                }
            }

            resp.setTotal1(sumaCompromisos);
            resp.setTotal2(sumaGiros);

            //Se obtiene el compromiso y el giro de las ubicaciones por actividad

            BigDecimal sumaCompromisosPorAct = new BigDecimal(0);
            BigDecimal sumaGirosPorAct = new BigDecimal(0);

            GenericoDTO respubicActi = consultarTodosPaActUbicacionPorIdPaActividadHis(new Long(actividadSeleccionada), idPlanValidacionAnterior);

            //Se recorren las ubicaciones para obtener las magnitudes
            List<PaActUbicacionHisDTO> listaPaActUbicacionDTO = objectMapper.convertValue(respubicActi.getLstObjectsDTO(),
                    typePaActividadAsociadaDTO);

            //Se obtienen todas las ubicaciones asociadas a la actividad seleccionada
            for (PaActUbicacionHisDTO paActUbicacionDTO : listaPaActUbicacionDTO) {
                List<PaActUbiSegMagHis> listaRespuesta = sessionFacadePA.consultarPaActUbiSegMagPorIdPaUbicacionHis(paActUbicacionDTO.getIdPaUbicacion(), idPlanValidacionAnterior);

                for (PaActUbiSegMagHis paActUbiSegMagTemp : listaRespuesta) {
                    sumaCompromisosPorAct = sumaCompromisosPorAct.add(paActUbiSegMagTemp.getCompromiso() != null ? paActUbiSegMagTemp.getCompromiso() : new BigDecimal(0));
                    sumaGirosPorAct = sumaGirosPorAct.add(paActUbiSegMagTemp.getGiros() != null ? paActUbiSegMagTemp.getGiros() : new BigDecimal(0));
                }
            }

            resp.setTotal3(sumaCompromisosPorAct);
            resp.setTotal4(sumaGirosPorAct);
        }
        return resp;
    }

    /**
     * Metodo que permite consultar Todos Pa Act Ubicacion Por Id Pa Actividad
     *
     * @param idPaActividad Long que contiene el id del Pa Actividad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbicacionPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.consultarTodosPaActUbicacionPorIdPaActividad(idPaActividad);
        if (respuesta != null) {
            TypeReference<List<PaActUbicacionDTO>> typePaActividadAsociadaDTO = new TypeReference<List<PaActUbicacionDTO>>() {
            };
            List<PaActUbicacionDTO> listaPaActUbicacionDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                    typePaActividadAsociadaDTO);

            if (listaPaActUbicacionDTO != null && !listaPaActUbicacionDTO.isEmpty()) {
                listaPaActUbicacionDTO.forEach(ubicacion -> {
                    GeoLimit geoLimit = sessionFacadePA.obtenerGeoLimitPorIdGeoLimitTx(ubicacion.getCodLimit());
                    if (geoLimit != null) {
                        ubicacion.setCodLimit(geoLimit.getNivelGeografico());
                    }
                });
            }

            respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbicacionDTO));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBICACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBICACION_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    /**
     * Metodo que permite consultar Todos Pa Act Ubicacion Por Id Pa Actividad His
     *
     * @param idPaActividad            Long que contiene el id del Pa Actividad para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbicacionPorIdPaActividadHis(Long idPaActividad, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.consultarTodosPaActUbicacionPorIdPaActividadHisValidacion(idPaActividad, idPlanValidacionAnterior);
        if (respuesta != null) {
            TypeReference<List<PaActUbicacionHisDTO>> typePaActividadAsociadaDTO = new TypeReference<List<PaActUbicacionHisDTO>>() {
            };
            List<PaActUbicacionHisDTO> listaPaActUbicacionDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                    typePaActividadAsociadaDTO);

            if (listaPaActUbicacionDTO != null && !listaPaActUbicacionDTO.isEmpty()) {
                listaPaActUbicacionDTO.forEach(ubicacion -> {
                    GeoLimit geoLimit = sessionFacadePA.obtenerGeoLimitPorIdGeoLimitTx(ubicacion.getCodLimit());
                    if (geoLimit != null) {
                        ubicacion.setCodLimit(geoLimit.getNivelGeografico());
                    }
                });
            }

            respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbicacionDTO));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBICACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBICACION_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    /**
     * Metodo que permite actualizar Estado Actividad Asociada a finalizado por cumplimiento.
     * Después, elimina las anualizaciones de vigencia posterior de cada ubicación asociada
     *
     * @param idEstado      Long que contiene el id del Estado a modificar
     * @param idPaActividad Long que contiene el id del Pa Actividad para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void actualizarEstadoActividadAsociada(Long idEstado, Long idPaActividad) throws SpddExceptions {
        sessionFacadePA.actualizarEstadoActividadAsociada(idEstado, idPaActividad);
        ParametroGeneralDTO parametroAnioVigente = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
        sessionFacadePA.eliminarAnualizacionVigenciasPosterioresUbicacionesPorActividadYVigenciaEnCascada(idPaActividad, Long.parseLong(parametroAnioVigente.getArgumento()));
    }

    /**
     * Método que permite consultar los seguimientos de acuerdo
     * con la anualización que tiene
     *
     * @param idPaIndicador            ID indicador a filtrar
     * @param idPlanValidacionAnterior ID planificacion historica a filtrar
     * @param vigencia                 Vigencia para obtener seguimientos iguales o anteriores
     * @return Generico con datos encontrados
     * @throws SpddExceptions excepcion general
     */
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(
            Long idPaIndicador, Long idPlanValidacionAnterior, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta;
        if (idPlanValidacionAnterior.equals(0L)) {
            respuesta = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(idPaIndicador);
            List<PaIndicadorAnualizaSegDTO> paIndicadorAnualizaDTOS = new ArrayList<>();
            List<PaIndSeguimientoDTO> paIndSeguimientoDTOS = new ArrayList<>();
            if (Objects.nonNull(respuesta) && !respuesta.getLstObjectsDTO().isEmpty()) {


                respuesta.getLstObjectsDTO().forEach(x -> paIndicadorAnualizaDTOS.add((PaIndicadorAnualizaSegDTO) x));


                for (PaIndicadorAnualizaSegDTO anualizaDTO : paIndicadorAnualizaDTOS) {

                    if (Objects.nonNull(anualizaDTO) && anualizaDTO.getIdPaIndicador() != null && anualizaDTO.getVigencia() != null) {
                        List<PaIndSeguimientoDTO> listaSeguimientoVigActual = sessionFacadePA.obtenePaIndSeguimientoPorIdPaIndicadoryVigencia(
                                anualizaDTO.getIdPaIndicador(), anualizaDTO.getVigencia());


                        if (Objects.nonNull(listaSeguimientoVigActual) && !listaSeguimientoVigActual.isEmpty()) {
                            for (PaIndSeguimientoDTO seguimientoDTO : listaSeguimientoVigActual) {
                                if (seguimientoDTO.getVigencia() <= vigencia) {
                                    seguimientoDTO.setIdPaIndicador(anualizaDTO.getIdPaIndicador());
                                    if (anualizaDTO.getIdPaIndicador().equals(seguimientoDTO.getIdPaIndicador())) {
                                        seguimientoDTO.setIdPaIndicador(anualizaDTO.getIdPaIndicador());
                                        seguimientoDTO.setIdAnualizaInd(anualizaDTO.getIdAnualizaInd());
                                        seguimientoDTO.setMagnitudAnualiza(anualizaDTO.getMagnitud());
                                        seguimientoDTO.setVigenciaAnualiza(anualizaDTO.getVigencia());
                                        paIndSeguimientoDTOS.add(seguimientoDTO);
                                    }
                                    respuesta.setPaIndSeguimientoDTOS(paIndSeguimientoDTOS);
                                }
                            }

                        }
                    }
                }
            }
        } else {
            respuesta = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoHis(idPaIndicador, idPlanValidacionAnterior);
            List<PaIndicadorAnualizaHisDTO> paIndicadorAnualizaDTOS = new ArrayList<>();
            List<PaIndSeguimientoHisDTO> paIndSeguimientoDTOS = new ArrayList<>();
            if (Objects.nonNull(respuesta) && !respuesta.getLstObjectsDTO().isEmpty()) {


                respuesta.getLstObjectsDTO().forEach(x -> paIndicadorAnualizaDTOS.add((PaIndicadorAnualizaHisDTO) x));


                for (PaIndicadorAnualizaHisDTO anualizaDTO : paIndicadorAnualizaDTOS) {

                    if (Objects.nonNull(anualizaDTO) && anualizaDTO.getIdPaIndicador() != null && anualizaDTO.getVigencia() != null) {
                        List<PaIndSeguimientoHisDTO> listaSeguimientoVigActual = sessionFacadePA.obtenePaIndSeguimientoPorIdPaIndicadoryVigenciaHis(
                                anualizaDTO.getIdPaIndicador(), anualizaDTO.getVigencia(), idPlanValidacionAnterior);


                        if (Objects.nonNull(listaSeguimientoVigActual) && !listaSeguimientoVigActual.isEmpty()) {
                            for (PaIndSeguimientoHisDTO seguimientoDTO : listaSeguimientoVigActual) {
                                if (seguimientoDTO.getVigencia() <= vigencia) {
                                    seguimientoDTO.setIdPaIndicador(anualizaDTO.getIdPaIndicador());
                                    if (anualizaDTO.getIdPaIndicador().equals(seguimientoDTO.getIdPaIndicador())) {
                                        seguimientoDTO.setIdPaIndicador(anualizaDTO.getIdPaIndicador());
                                        seguimientoDTO.setIdAnualizaInd(anualizaDTO.getIdAnualizaInd());
                                        seguimientoDTO.setMagnitudAnualiza(anualizaDTO.getMagnitud());
                                        seguimientoDTO.setVigenciaAnualiza(anualizaDTO.getVigencia());
                                        paIndSeguimientoDTOS.add(seguimientoDTO);
                                    }
                                    respuesta.setPaIndSeguimientoHisDTOS(paIndSeguimientoDTOS);
                                }
                            }

                        }
                    }
                }
            }
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;

    }

    @Override
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorAlcaldia(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta;
        if (idPlanValidacionAnterior.equals(0L)) {
            respuesta = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(idPaIndicador);
            List<PaIndicadorAnualizaSegDTO> paIndicadorAnualizaDTOS = new ArrayList<>();
            PaIndicadorSegDTO paIndicadorSegDTO = sessionFacadePA.consultarPaIndicadorSegPorId(idPaIndicador);
            PddMpIndicadorEntidadDTO indicadorEntidadDTO = sessionFacadeIP.consultarIndicadorEntidadPorId(paIndicadorSegDTO.getIdMpIndEntidad());
            List<BpProyInvMpIndDTO> listBpProyInvMpIndDTO = sessionFacadeBP.consultarBpProyInvMpIndPorIdMetaProdInd(indicadorEntidadDTO.getIdMetaProdInd());
            List<Long> idsProyInvInd = listBpProyInvMpIndDTO.stream().map(BpProyInvMpIndDTO::getIdProyInvInd).collect(Collectors.toList());
            List<PaActividadAsociadaDTO> actividadAsociadaDTOS = sessionFacadePA.obtenerActividadAsociadaPorIdsProyInd(idsProyInvInd);
            if (Objects.nonNull(respuesta) && !respuesta.getLstObjectsDTO().isEmpty()) {


                respuesta.getLstObjectsDTO().forEach(x -> paIndicadorAnualizaDTOS.add((PaIndicadorAnualizaSegDTO) x));


                for (PaIndicadorAnualizaSegDTO anualizaDTO : paIndicadorAnualizaDTOS) {

                    if (Objects.nonNull(anualizaDTO) && anualizaDTO.getIdPaIndicador() != null && anualizaDTO.getVigencia() != null) {
                        BigDecimal sumatoriaEjecucionPorVigencia = new BigDecimal(0);
                        BigDecimal totalPorcentaje = new BigDecimal(0);
                        for (PaActividadAsociadaDTO actividadAsociadaDTO : actividadAsociadaDTOS) {
                            //Obtiene la programación del indicador por actividad
                            BigDecimal sumatoriaMagnitudProgramadaActividad = new BigDecimal(0);
                            //Obtiene la ejecución del indicador por actividad (seguimiento-ubicacion)
                            BigDecimal sumatoriaEjecucionPorActividad = new BigDecimal(0);

                            GenericoDTO genericoListaUbicaciones = sessionFacadePA.consultarTodosPaActUbicacionPorIdPaActividad(actividadAsociadaDTO.getIdPaActividad());
                            List<PaActUbicacionDTO> listaPaActUbicacionDTO = objectMapper.convertValue(genericoListaUbicaciones.getLstObjectsDTO(), typeReferenceListPaActUbicacionDTO);
                            for (PaActUbicacionDTO ubicacionDTO : listaPaActUbicacionDTO) {

                                BigDecimal sumatoriaPorUbicacion = sessionFacadePA
                                        .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacion(
                                                vigencia, anualizaDTO.getVigencia(), ubicacionDTO.getIdPaUbicacion());
                                if (sumatoriaPorUbicacion == null) {
                                    sumatoriaPorUbicacion = BigDecimal.ZERO;
                                }
                                sumatoriaMagnitudProgramadaActividad = sumatoriaMagnitudProgramadaActividad.add(sumatoriaPorUbicacion);

                                GenericoDTO genericoPaActUbiSegMagVigDTO = sessionFacadePA.obtenerTodosPaActUbiSegMagPorIdPaUbicacionYYearFinanciacion(
                                        ubicacionDTO.getIdPaUbicacion(), anualizaDTO.getVigencia());
                                List<PaActUbiSegMagDTO> listaSeguimientoUbicacion = objectMapper.convertValue(genericoPaActUbiSegMagVigDTO.getLstObjectsDTO(), typeReferenceListPaActUbiSegMagDTO);
                                for (PaActUbiSegMagDTO seguimientoUbicacion : listaSeguimientoUbicacion) {
                                    if (seguimientoUbicacion.getMagnitudCont() != null) {
                                        sumatoriaEjecucionPorActividad = sumatoriaEjecucionPorActividad.add(seguimientoUbicacion.getMagnitudCont());
                                        sumatoriaEjecucionPorVigencia = sumatoriaEjecucionPorVigencia.add(seguimientoUbicacion.getMagnitudCont());
                                    }
                                }
                            }

                            //Hacemos el calculo de porcentaje por actividad y vamos sumando para obtener
                            //porcentaje total por peso de la actividad
                            if (sumatoriaMagnitudProgramadaActividad.compareTo(BigDecimal.ZERO) != 0) {
                                BigDecimal resultado = sumatoriaEjecucionPorActividad
                                        .divide(sumatoriaMagnitudProgramadaActividad, 4, RoundingMode.FLOOR)
                                        .multiply(new BigDecimal(100));
                                BigDecimal peso = anualizaDTO.getMagnitud()
                                        .divide(sumatoriaMagnitudProgramadaActividad, 4, RoundingMode.FLOOR)
                                        .multiply(new BigDecimal(100));
                                if (peso.compareTo(BigDecimal.ZERO) != 0) {
                                    totalPorcentaje = totalPorcentaje.add(resultado
                                            .divide(peso, 4, RoundingMode.FLOOR)
                                            .multiply(new BigDecimal(100)));
                                } else {
                                    totalPorcentaje = totalPorcentaje.add(new BigDecimal(0));
                                }
                            } else {
                                totalPorcentaje = totalPorcentaje.add(new BigDecimal(0));
                            }
                        }

                        anualizaDTO.setMagnitud1(sumatoriaEjecucionPorVigencia);
                        anualizaDTO.setMagnitud2(totalPorcentaje);
                    }
                }
                respuesta.setLstObjectsDTO(new ArrayList<>(paIndicadorAnualizaDTOS));
            }
        } else {
            respuesta = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoHis(idPaIndicador, idPlanValidacionAnterior);
            List<PaIndicadorAnualizaHisDTO> paIndicadorAnualizaDTOS = new ArrayList<>();
            PaIndicadorHisDTO paIndicadorSegDTO = sessionFacadePA.consultarPaIndicadorPorIdHis(idPaIndicador, idPlanValidacionAnterior);
            PddMpIndicadorEntidadDTO indicadorEntidadDTO = sessionFacadeIP.consultarIndicadorEntidadPorId(paIndicadorSegDTO.getIdMpIndEntidad());
            List<BpProyInvMpIndDTO> listBpProyInvMpIndDTO = sessionFacadeBP.consultarBpProyInvMpIndPorIdMetaProdInd(indicadorEntidadDTO.getIdMetaProdInd());
            List<Long> idsProyInvInd = listBpProyInvMpIndDTO.stream().map(BpProyInvMpIndDTO::getIdProyInvInd).collect(Collectors.toList());
            List<PaActividadAsociadaHisDTO> actividadAsociadaDTOS = sessionFacadePA.obtenerActividadAsociadaPorIdsProyIndHisValidacion(idsProyInvInd, idPlanValidacionAnterior);
            if (Objects.nonNull(respuesta) && !respuesta.getLstObjectsDTO().isEmpty()) {


                respuesta.getLstObjectsDTO().forEach(x -> paIndicadorAnualizaDTOS.add((PaIndicadorAnualizaHisDTO) x));


                for (PaIndicadorAnualizaHisDTO anualizaDTO : paIndicadorAnualizaDTOS) {

                    if (Objects.nonNull(anualizaDTO) && anualizaDTO.getIdPaIndicador() != null && anualizaDTO.getVigencia() != null) {
                        BigDecimal sumatoriaEjecucionPorVigencia = new BigDecimal(0);
                        BigDecimal totalPorcentaje = new BigDecimal(0);
                        for (PaActividadAsociadaHisDTO actividadAsociadaDTO : actividadAsociadaDTOS) {
                            //Obtiene la programación del indicador por actividad
                            BigDecimal sumatoriaMagnitudProgramadaActividad = new BigDecimal(0);
                            //Obtiene la ejecución del indicador por actividad (seguimiento-ubicacion)
                            BigDecimal sumatoriaEjecucionPorActividad = new BigDecimal(0);

                            GenericoDTO genericoListaUbicaciones = sessionFacadePA.consultarTodosPaActUbicacionPorIdPaActividadHisValidacion(actividadAsociadaDTO.getIdPaActividad(), idPlanValidacionAnterior);
                            List<PaActUbicacionHisDTO> listaPaActUbicacionDTO = objectMapper.convertValue(genericoListaUbicaciones.getLstObjectsDTO(), typeReferenceListPaActUbicacionHisDTO);
                            List<Long> idsUbicaciones = new ArrayList<>();
                            for (PaActUbicacionHisDTO ubicacionDTO : listaPaActUbicacionDTO) {
                                if (!idsUbicaciones.contains(ubicacionDTO.getIdPaUbicacion())) {
                                    idsUbicaciones.add(ubicacionDTO.getIdPaUbicacion());
                                    BigDecimal sumatoriaPorUbicacion = sessionFacadePA
                                            .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionHis(
                                                    vigencia, anualizaDTO.getVigencia(), ubicacionDTO.getIdPaUbicacion(), idPlanValidacionAnterior);
                                    if (sumatoriaPorUbicacion == null) {
                                        sumatoriaPorUbicacion = BigDecimal.ZERO;
                                    }
                                    sumatoriaMagnitudProgramadaActividad = sumatoriaMagnitudProgramadaActividad.add(sumatoriaPorUbicacion);

                                    GenericoDTO genericoPaActUbiSegMagVigDTO = sessionFacadePA.obtenerTodosPaActUbiSegMagPorIdPaUbicacionYYearFinanciacionHis(
                                            ubicacionDTO.getIdPaUbicacion(), anualizaDTO.getVigencia(), idPlanValidacionAnterior);
                                    List<PaActUbiSegMagHisDTO> listaSeguimientoUbicacion =
                                            objectMapper.convertValue(genericoPaActUbiSegMagVigDTO.getLstObjectsDTO(), typeReferenceListPaActUbiSegMagHisDTO);
                                    for (PaActUbiSegMagHisDTO seguimientoUbicacion : listaSeguimientoUbicacion) {
                                        if (seguimientoUbicacion.getMagnitudCont() != null) {
                                            sumatoriaEjecucionPorActividad = sumatoriaEjecucionPorActividad.add(seguimientoUbicacion.getMagnitudCont());
                                            sumatoriaEjecucionPorVigencia = sumatoriaEjecucionPorVigencia.add(seguimientoUbicacion.getMagnitudCont());
                                        }
                                    }
                                }
                            }

                            //Hacemos el calculo de porcentaje por actividad y vamos sumando para obtener
                            //porcentaje total por peso de la actividad
                            if (sumatoriaMagnitudProgramadaActividad.compareTo(BigDecimal.ZERO) != 0) {
                                BigDecimal resultado = sumatoriaEjecucionPorActividad
                                        .divide(sumatoriaMagnitudProgramadaActividad, 4, RoundingMode.FLOOR)
                                        .multiply(new BigDecimal(100));
                                BigDecimal peso = anualizaDTO.getMagnitud()
                                        .divide(sumatoriaMagnitudProgramadaActividad, 4, RoundingMode.FLOOR)
                                        .multiply(new BigDecimal(100));
                                if (peso.compareTo(BigDecimal.ZERO) != 0) {
                                    totalPorcentaje = totalPorcentaje.add(resultado
                                            .divide(peso, 4, RoundingMode.FLOOR)
                                            .multiply(new BigDecimal(100)));
                                } else {
                                    totalPorcentaje = totalPorcentaje.add(new BigDecimal(0));
                                }
                            } else {
                                totalPorcentaje = totalPorcentaje.add(new BigDecimal(0));
                            }
                        }

                        anualizaDTO.setMagnitud1(sumatoriaEjecucionPorVigencia);
                        anualizaDTO.setMagnitud2(totalPorcentaje);
                    }
                }
                respuesta.setLstObjectsDTO(new ArrayList<>(paIndicadorAnualizaDTOS));
            }
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigenciaAlcaldia(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta;
        ParametroGeneralDTO reglaAnioVigente = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
        if (idPlanValidacionAnterior.equals(0L)) {
            respuesta = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigencia(
                    idPaIndicador, Long.parseLong(reglaAnioVigente.getArgumento()));
            List<PaIndicadorAnualizaSegDTO> paIndicadorAnualizaDTOS = new ArrayList<>();
            PaIndicadorSegDTO paIndicadorSegDTO = sessionFacadePA.consultarPaIndicadorSegPorId(idPaIndicador);
            PddMpIndicadorEntidadDTO indicadorEntidadDTO = sessionFacadeIP.consultarIndicadorEntidadPorId(paIndicadorSegDTO.getIdMpIndEntidad());
            List<BpProyInvMpIndDTO> listBpProyInvMpIndDTO = sessionFacadeBP.consultarBpProyInvMpIndPorIdMetaProdInd(indicadorEntidadDTO.getIdMetaProdInd());
            List<Long> idsProyInvInd = listBpProyInvMpIndDTO.stream().map(BpProyInvMpIndDTO::getIdProyInvInd).collect(Collectors.toList());
            List<PaActividadAsociadaDTO> actividadAsociadaDTOS = sessionFacadePA.obtenerActividadAsociadaPorIdsProyInd(idsProyInvInd);
            if (Objects.nonNull(respuesta) && !respuesta.getLstObjectsDTO().isEmpty()) {


                respuesta.getLstObjectsDTO().forEach(x -> paIndicadorAnualizaDTOS.add((PaIndicadorAnualizaSegDTO) x));


                for (PaIndicadorAnualizaSegDTO anualizaDTO : paIndicadorAnualizaDTOS) {

                    if (Objects.nonNull(anualizaDTO) && anualizaDTO.getIdPaIndicador() != null && anualizaDTO.getVigencia() != null) {
                        BigDecimal sumatoriaEjecucionPorVigencia = new BigDecimal(0);
                        BigDecimal totalPorcentaje = new BigDecimal(0);
                        for (PaActividadAsociadaDTO actividadAsociadaDTO : actividadAsociadaDTOS) {
                            //Obtiene la programación del indicador por actividad
                            BigDecimal sumatoriaMagnitudProgramadaActividad = new BigDecimal(0);
                            //Obtiene la ejecución del indicador por actividad (seguimiento-ubicacion)
                            BigDecimal sumatoriaEjecucionPorActividad = new BigDecimal(0);

                            GenericoDTO genericoListaUbicaciones = sessionFacadePA.consultarTodosPaActUbicacionPorIdPaActividad(actividadAsociadaDTO.getIdPaActividad());
                            List<PaActUbicacionDTO> listaPaActUbicacionDTO = objectMapper.convertValue(genericoListaUbicaciones.getLstObjectsDTO(), typeReferenceListPaActUbicacionDTO);
                            for (PaActUbicacionDTO ubicacionDTO : listaPaActUbicacionDTO) {

                                BigDecimal sumatoriaPorUbicacion = sessionFacadePA
                                        .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacion(
                                                Long.parseLong(reglaAnioVigente.getArgumento()), anualizaDTO.getVigencia(), ubicacionDTO.getIdPaUbicacion());
                                if (sumatoriaPorUbicacion == null) {
                                    sumatoriaPorUbicacion = BigDecimal.ZERO;
                                }
                                sumatoriaMagnitudProgramadaActividad = sumatoriaMagnitudProgramadaActividad.add(sumatoriaPorUbicacion);

                                GenericoDTO genericoPaActUbiSegMagVigDTO = sessionFacadePA.obtenerTodosPaActUbiSegMagPorIdPaUbicacionYYearFinanciacion(
                                        ubicacionDTO.getIdPaUbicacion(), anualizaDTO.getVigencia());
                                List<PaActUbiSegMagDTO> listaSeguimientoUbicacion = objectMapper.convertValue(genericoPaActUbiSegMagVigDTO.getLstObjectsDTO(), typeReferenceListPaActUbiSegMagDTO);
                                for (PaActUbiSegMagDTO seguimientoUbicacion : listaSeguimientoUbicacion) {
                                    if (seguimientoUbicacion.getMagnitudCont() != null) {
                                        anualizaDTO.setFechaReporte(seguimientoUbicacion.getFecha());
                                        sumatoriaEjecucionPorActividad = sumatoriaEjecucionPorActividad.add(seguimientoUbicacion.getMagnitudCont());
                                        sumatoriaEjecucionPorVigencia = sumatoriaEjecucionPorVigencia.add(seguimientoUbicacion.getMagnitudCont());
                                    }
                                }
                            }

                            //Hacemos el calculo de porcentaje por actividad y vamos sumando para obtener
                            //porcentaje total por peso de la actividad
                            if (sumatoriaMagnitudProgramadaActividad.compareTo(BigDecimal.ZERO) != 0) {
                                BigDecimal resultado = sumatoriaEjecucionPorActividad
                                        .divide(sumatoriaMagnitudProgramadaActividad, 4, RoundingMode.FLOOR)
                                        .multiply(new BigDecimal(100));
                                BigDecimal peso = anualizaDTO.getMagnitud()
                                        .divide(sumatoriaMagnitudProgramadaActividad, 4, RoundingMode.FLOOR)
                                        .multiply(new BigDecimal(100));
                                if (peso.compareTo(BigDecimal.ZERO) != 0) {
                                    totalPorcentaje = totalPorcentaje.add(resultado
                                            .divide(peso, 4, RoundingMode.FLOOR)
                                            .multiply(new BigDecimal(100)));
                                } else {
                                    totalPorcentaje = totalPorcentaje.add(new BigDecimal(0));
                                }
                            } else {
                                totalPorcentaje = totalPorcentaje.add(new BigDecimal(0));
                            }
                        }

                        anualizaDTO.setMagnitud1(sumatoriaEjecucionPorVigencia);
                        anualizaDTO.setMagnitud2(totalPorcentaje);
                        if (StringUtils.isEmpty(anualizaDTO.getFechaReporte())) {
                            anualizaDTO.setFechaReporte("");
                        }
                    }
                }
                respuesta.setLstObjectsDTO(new ArrayList<>(paIndicadorAnualizaDTOS));
            }
        } else {
            respuesta = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigenciaHis(
                    idPaIndicador, vigencia, idPlanValidacionAnterior);
            List<PaIndicadorAnualizaHisDTO> paIndicadorAnualizaDTOS = new ArrayList<>();
            PaIndicadorHisDTO paIndicadorSegDTO = sessionFacadePA.consultarPaIndicadorPorIdHis(idPaIndicador, idPlanValidacionAnterior);
            PddMpIndicadorEntidadDTO indicadorEntidadDTO = sessionFacadeIP.consultarIndicadorEntidadPorId(paIndicadorSegDTO.getIdMpIndEntidad());
            List<BpProyInvMpIndDTO> listBpProyInvMpIndDTO = sessionFacadeBP.consultarBpProyInvMpIndPorIdMetaProdInd(indicadorEntidadDTO.getIdMetaProdInd());
            List<Long> idsProyInvInd = listBpProyInvMpIndDTO.stream().map(BpProyInvMpIndDTO::getIdProyInvInd).collect(Collectors.toList());
            List<PaActividadAsociadaHisDTO> actividadAsociadaDTOS = sessionFacadePA.obtenerActividadAsociadaPorIdsProyIndHisValidacion(idsProyInvInd, idPlanValidacionAnterior);
            if (Objects.nonNull(respuesta) && !respuesta.getLstObjectsDTO().isEmpty()) {


                respuesta.getLstObjectsDTO().forEach(x -> paIndicadorAnualizaDTOS.add((PaIndicadorAnualizaHisDTO) x));


                for (PaIndicadorAnualizaHisDTO anualizaDTO : paIndicadorAnualizaDTOS) {

                    if (Objects.nonNull(anualizaDTO) && anualizaDTO.getIdPaIndicador() != null && anualizaDTO.getVigencia() != null) {
                        BigDecimal sumatoriaEjecucionPorVigencia = new BigDecimal(0);
                        BigDecimal totalPorcentaje = new BigDecimal(0);
                        for (PaActividadAsociadaHisDTO actividadAsociadaDTO : actividadAsociadaDTOS) {
                            //Obtiene la programación del indicador por actividad
                            BigDecimal sumatoriaMagnitudProgramadaActividad = new BigDecimal(0);
                            //Obtiene la ejecución del indicador por actividad (seguimiento-ubicacion)
                            BigDecimal sumatoriaEjecucionPorActividad = new BigDecimal(0);

                            GenericoDTO genericoListaUbicaciones = sessionFacadePA.consultarTodosPaActUbicacionPorIdPaActividadHisValidacion(actividadAsociadaDTO.getIdPaActividad(), idPlanValidacionAnterior);
                            List<PaActUbicacionHisDTO> listaPaActUbicacionDTO =
                                    objectMapper.convertValue(genericoListaUbicaciones.getLstObjectsDTO(), typeReferenceListPaActUbicacionHisDTO);
                            List<Long> idsUbicaciones = new ArrayList<>();
                            for (PaActUbicacionHisDTO ubicacionDTO : listaPaActUbicacionDTO) {
                                if (!idsUbicaciones.contains(ubicacionDTO.getIdPaUbicacion())) {
                                    idsUbicaciones.add(ubicacionDTO.getIdPaUbicacion());
                                    BigDecimal sumatoriaPorUbicacion = sessionFacadePA
                                            .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionHis(
                                                    vigencia, anualizaDTO.getVigencia(), ubicacionDTO.getIdPaUbicacion(),
                                                    idPlanValidacionAnterior);
                                    if (sumatoriaPorUbicacion == null) {
                                        sumatoriaPorUbicacion = BigDecimal.ZERO;
                                    }
                                    sumatoriaMagnitudProgramadaActividad = sumatoriaMagnitudProgramadaActividad.add(sumatoriaPorUbicacion);

                                    GenericoDTO genericoPaActUbiSegMagVigDTO = sessionFacadePA.obtenerTodosPaActUbiSegMagPorIdPaUbicacionYYearFinanciacionHis(
                                            ubicacionDTO.getIdPaUbicacion(), anualizaDTO.getVigencia(), idPlanValidacionAnterior);
                                    List<PaActUbiSegMagHisDTO> listaSeguimientoUbicacion =
                                            objectMapper.convertValue(genericoPaActUbiSegMagVigDTO.getLstObjectsDTO(), typeReferenceListPaActUbiSegMagHisDTO);
                                    for (PaActUbiSegMagHisDTO seguimientoUbicacion : listaSeguimientoUbicacion) {
                                        if (seguimientoUbicacion.getMagnitudCont() != null) {
                                            sumatoriaEjecucionPorActividad = sumatoriaEjecucionPorActividad.add(seguimientoUbicacion.getMagnitudCont());
                                            sumatoriaEjecucionPorVigencia = sumatoriaEjecucionPorVigencia.add(seguimientoUbicacion.getMagnitudCont());
                                        }
                                    }
                                }
                            }

                            //Hacemos el calculo de porcentaje por actividad y vamos sumando para obtener
                            //porcentaje total por peso de la actividad
                            if (sumatoriaMagnitudProgramadaActividad.compareTo(BigDecimal.ZERO) != 0) {
                                BigDecimal resultado = sumatoriaEjecucionPorActividad
                                        .divide(sumatoriaMagnitudProgramadaActividad, 4, RoundingMode.FLOOR)
                                        .multiply(new BigDecimal(100));
                                BigDecimal peso = anualizaDTO.getMagnitud()
                                        .divide(sumatoriaMagnitudProgramadaActividad, 4, RoundingMode.FLOOR)
                                        .multiply(new BigDecimal(100));
                                if (peso.compareTo(BigDecimal.ZERO) != 0) {
                                    totalPorcentaje = totalPorcentaje.add(resultado
                                            .divide(peso, 4, RoundingMode.FLOOR)
                                            .multiply(new BigDecimal(100)));
                                } else {
                                    totalPorcentaje = totalPorcentaje.add(new BigDecimal(0));
                                }
                            } else {
                                totalPorcentaje = totalPorcentaje.add(new BigDecimal(0));
                            }
                        }

                        anualizaDTO.setMagnitud1(sumatoriaEjecucionPorVigencia);
                        anualizaDTO.setMagnitud2(totalPorcentaje);
                    }
                    if (anualizaDTO.getIdValidacion() != null) {
                        PaAfsPlanValidacionDTO planValidacionDTO = sessionFacadePA.obtenerPaAfsPlanValidacionPorId(anualizaDTO.getIdValidacion());
                        anualizaDTO.setFechaReporte(planValidacionDTO.getFechaPlanificacionFormatReportes());
                    }
                }
                respuesta.setLstObjectsDTO(new ArrayList<>(paIndicadorAnualizaDTOS));
            }
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public void eliminarSeguimientoMagnitudesPorUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion) throws SpddExceptions, JsonProcessingException {
        List<PaActUbiSegMagVigDTO> listaMagVig = sessionFacadePA.consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYPlanificacion(idUbicacion, idPlanificacion);
        if (!listaMagVig.isEmpty()) {
            for (PaActUbiSegMagVigDTO paActUbiSegMagVigDTO : listaMagVig) {
                sessionFacadePA.eliminarPaActUbiSegMagVig(paActUbiSegMagVigDTO);
            }
            auditoria.crearAuditoria(listaMagVig.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA, NHSPDDConstantes.EVENT_PA_ELIMINAR_PA_ACT_UBI_SEG_MAG_VIG);
        }
        List<PaActUbiSegMagDTO> listaSegMag = sessionFacadePA.obtenerPaActUbiSegMagPorIdUbicacionYPlanificacion(idUbicacion,idPlanificacion);
        sessionFacadePA.eliminarPaActUbiSegMagPorIdUbicacionYPlanificacion(idUbicacion, idPlanificacion);
        auditoria.crearAuditoria(listaSegMag.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA, NHSPDDConstantes.EVENT_PA_ELIMINAR_PA_ACT_UBI_SEG_MAG);
    }

    @Override
    public GenericoDTO eliminarSeguimientoPoblacionPorUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion, Long idUbiEtario) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiSegCondDTO> listaAsociadas = sessionFacadePA.consultarPaActUbiSegCondPorUbicacionPlanificacionYUbiEtario(idUbicacion, idPlanificacion, idUbiEtario);
        if (!listaAsociadas.isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_SEGUIMIENTO_POBLACION_REGISTROS_ASOCIADOS, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            sessionFacadePA.eliminarPaActUbiSegCondPorIdUbicacionPlanificacionYUbiEtario(idUbicacion, idPlanificacion, idUbiEtario);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_SEGUIMIENTO_POBLACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO actualizarEstadoPAIndicadorFinalizadoCumplimiento(Long idPaIndicador) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        PaIndicadorSegDTO indicadorSegDTO = sessionFacadePA.consultarPaIndicadorSegPorId(idPaIndicador);
        PaIndicadorDTO indicadorDTO = sessionFacadePA.consultarPaIndicadorPorId(idPaIndicador);
        ReglaNegocioLsDTO reglaNegocioLsDTO = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_INDICADOR_ESTADO_PA_FINALIZADO_CUMPLIMIENTO);
        indicadorSegDTO.setIdLsEstadoPa(reglaNegocioLsDTO.getValor());
        indicadorDTO.setIdLsEstadoPa(reglaNegocioLsDTO.getValor());
        sessionFacadePA.guardarPaIndicadorSeg(indicadorSegDTO);
        sessionFacadePA.guardarPaIndicador(indicadorDTO);
        ParametroGeneralDTO parametroGeneralDTO = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
        final Long anioVigente = Long.parseLong(parametroGeneralDTO.getArgumento());
        GenericoDTO genericoAnualiza = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(idPaIndicador);
        GenericoDTO genericoAnualizaSeg = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(idPaIndicador);
        List<PaIndicadorAnualizaDTO> anualizaciones = objectMapper.convertValue(genericoAnualiza.getLstObjectsDTO(), typeReferenceListPaIndicadorAnualizaDTO);
        List<PaIndicadorAnualizaSegDTO> anualizacionesSeg = objectMapper.convertValue(genericoAnualizaSeg.getLstObjectsDTO(), typeReferenceListPaIndicadorAnualizaSegDTO);
        if (anualizaciones != null && !anualizaciones.isEmpty()) {
            anualizaciones.forEach(anualizacion -> {
                try {
                    if (anualizacion.getVigencia() > anioVigente) {
                        sessionFacadePA.eliminarPaIndicadorAnualiza(anualizacion.getIdAnualizaInd());
                    }
                } catch (SpddExceptions e) {
                    e.printStackTrace();
                }
            });
        }
        if (anualizacionesSeg != null && !anualizacionesSeg.isEmpty()) {
            anualizacionesSeg.forEach(anualizacion -> {
                try {
                    if (anualizacion.getVigencia() > anioVigente) {
                        sessionFacadePA.eliminarPaIndicadorAnualizaSeg(anualizacion.getIdAnualizaInd(), anualizacion.getVersion());
                    }
                } catch (SpddExceptions e) {
                    e.printStackTrace();
                }
            });
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ACTUALIZACION_ESTADO_FINALIZADO_CUMPLIMIENTO_PA_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyectosInversionAsociadosAPAHistorico(PaProyInvAsociadoDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        List<PaVersionProyectoDTO> versionProyectoDTOS;

        if (peticion.getEntidadDelegar() != null && peticion.getEntidadDelegar().getGestionProyectos() != null
                && peticion.getEntidadDelegar().getGestionProyectos() == 1) {
            List<ProyectosInversionUsuarioDTO> proyectosUsuario = sessionFacadeAFS.consultarProyectosInversionUsuarioPorId(peticion.getUsuarioFiltroProyectos());
            versionProyectoDTOS = sessionFacadePA.obtenerVersionesProyectoPorIdValidacionYProyectosInversion(
                    peticion.getIdPlanApertura(),
                    proyectosUsuario.stream().map(ProyectosInversionUsuarioDTO::getIdProyectoInversion).collect(Collectors.toList())
            );
        } else {
            versionProyectoDTOS = sessionFacadePA.obtenerVersionesProyectoPorIdValidacion(peticion.getIdPlanApertura());
        }
        List<BpProyectoInversionDTO> listaBpProyectoInversionDTO = new ArrayList<>();

        for (PaVersionProyectoDTO paProyInvAsociadoDTO : versionProyectoDTOS) {
            BpProyectoInversionDTO bpProyectoInversionDTOAux = sessionFacadeBP
                    .consultarProyInvPorId(paProyInvAsociadoDTO.getIdProyInversion());
            setCompromisosYEjecucionReservasYGirosDeInformacionPresupuestalParaProyectoInversion(
                    bpProyectoInversionDTOAux, peticion);

            if (bpProyectoInversionDTOAux.getProyectoInversionCompromisos() != null
                    && bpProyectoInversionDTOAux.getProyectoInversionEjecucionReservas() != null
                    && bpProyectoInversionDTOAux.getProyectoInversionGiros() != null) {
                if (peticion.isEsSeguimiento()) {
                    bpProyectoInversionDTOAux.setVersion(peticion.getIdPlanApertura());
                }
                listaBpProyectoInversionDTO.add(bpProyectoInversionDTOAux);
            }

        }

        listaBpProyectoInversionDTO.sort(Comparator.comparing(BpProyectoInversionDTO::getCodigoProyecto));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyectoInversionDTO));
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);

        return respuesta;
    }

    /**
     * Método que permite consulta un planificación de acuerdo con su plan de desarrollo
     *
     * @param idPlanDesarrollo         ID plan desarrollo a filtrar
     * @param idPlanValidacionAnterior ID historico planificacion a filtrar
     * @return Planificacion encontrada
     * @throws SpddExceptions excepcion general
     */
    public PaAfsPlanificacionDTO obtenerFechaReporte(Long idPlanDesarrollo, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        if (idPlanValidacionAnterior.equals(0L)) {
            ReglaNegocioLsDTO reglaNegocioTipoSeguimiento;
            reglaNegocioTipoSeguimiento = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);

            if (Objects.nonNull(reglaNegocioTipoSeguimiento) && reglaNegocioTipoSeguimiento.getValor() != null) {

                List<PaAfsPlanificacionDTO> listaPaAfsPlanificacionGenerica = sessionFacadePA
                        .consultarTodosPlanificacionPorIdPlanDesarrolloYVigencia(idPlanDesarrollo, vigencia, reglaNegocioTipoSeguimiento.getValor());
                if (Objects.nonNull(listaPaAfsPlanificacionGenerica)) {
                    for (PaAfsPlanificacionDTO paAfsPlanificacionDTO : listaPaAfsPlanificacionGenerica) {
                        respuesta.setIdPlanificacion(paAfsPlanificacionDTO.getIdPlanificacion());
                        respuesta.setFechaReporte(paAfsPlanificacionDTO.getFechaReporte());
                        respuesta.setVigencia(paAfsPlanificacionDTO.getVigencia());
                    }

                }
            }
        } else {
            PaAfsPlanValidacionDTO planValidacionDTO = sessionFacadePA.obtenerPaAfsPlanValidacionPorId(idPlanValidacionAnterior);
            if (planValidacionDTO != null && planValidacionDTO.getIdPlanificacion() != null) {
                respuesta = sessionFacadePA.consultarTodosPlanificacionPorIdPlanificacion(planValidacionDTO.getIdPlanificacion());
            }
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO filtroFechaReporte(Long idPlanDesarrollo, Long vigencia, Long idLsProceso) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.consultarTodosPlanVigenciaPlanificacion(idPlanDesarrollo, vigencia, idLsProceso);
        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaAfsPlanificacion));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO fechaReporteTodos(Long idPlanDesarrollo, Long idLsProceso) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.fechaReporteTodos(idPlanDesarrollo, idLsProceso);
        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaAfsPlanificacion));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPlanificacionPorIdDesarrollo(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.consultarTodosPlanificacionPorIdPlanDesarrollo(idPlanDesarrollo);
        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaAfsPlanificacion));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los paIndSeguimiento por idPaindicador y vigencia
     *
     * @param idPaIndicador            Long que representa el identificador del indicador
     * @param vigencia                 Long que representa la vigencia
     * @param idPlanValidacionAnterior Long que representa la planificacion historica a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (idPlanValidacionAnterior.equals(0L)) {
            /**
             * Consultamos las que ya fueron registradas y se debe despúes consular la fecha corte en AFS
             */
            GenericoDTO listaPaIndicadorGenerica = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(
                    idPaIndicador, vigencia);

            List<PaIndSeguimientoDTO> listaPaIndicador = objectMapper.convertValue(listaPaIndicadorGenerica.getLstObjectsDTO(),
                    typeReferenceListPaIndSeguimientoDTO);

            respuesta.setLstObjectsDTO(new ArrayList<>(listaPaIndicador));
        } else {
            /**
             * Consultamos las que ya fueron registradas y se debe despúes consular la fecha corte en AFS
             */
            GenericoDTO listaPaIndicadorGenerica = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigenciaHis(
                    idPaIndicador, vigencia, idPlanValidacionAnterior);

            List<PaIndSeguimientoHisDTO> listaPaIndicador = objectMapper.convertValue(listaPaIndicadorGenerica.getLstObjectsDTO(),
                    typeReferenceListPaIndSeguimientoHisDTO);

            respuesta.setLstObjectsDTO(new ArrayList<>(listaPaIndicador));
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarDevolucion(String codigoEntidad, Long idIndicador) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        List<BuzonNotificacionesDTO> listaPaIndicadorGenerica = sessionFacadePA.consultarDevolucion(
                codigoEntidad, idIndicador);

        ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
        LocalDateTime fechaHoraActual = LocalDateTime.now(zonaHoraria);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);

        for (BuzonNotificacionesDTO buzonNotificacionesDTO : listaPaIndicadorGenerica) {
            if (buzonNotificacionesDTO.getIdPlanificacion() != null) {
                PaAfsPlanificacionDTO planificacionDTO = sessionFacadePA.consultarTodosPlanificacionPorIdPlanificacion(buzonNotificacionesDTO.getIdPlanificacion());
                if (planificacionDTO.getFechaFinN2() != null && planificacionDTO.getFechaInicioN2() != null
                        && planificacionDTO.getHoraFinN2() != null && planificacionDTO.getHoraInicioN2() != null) {
                    ZonedDateTime fechaInicial = ZonedDateTime.parse(planificacionDTO.getFechaInicioN2() + " " + planificacionDTO.getHoraInicioN2(), formatter.withZone(zonaHoraria));
                    ZonedDateTime fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinN2() + " " + planificacionDTO.getHoraFinN2(), formatter.withZone(zonaHoraria));
                    if ((fechaHoraActual.isBefore(fechaFin.toLocalDateTime()) && fechaHoraActual.isAfter(fechaInicial.toLocalDateTime()))
                            || fechaHoraActual.equals(fechaFin.toLocalDateTime()) || fechaHoraActual.equals(fechaInicial.toLocalDateTime())) {
                        respuesta.setBooleanGeneral(true);
                        PaAfsPlanValidacionDTO validacionDTO = sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(planificacionDTO.getIdPlanificacion(), codigoEntidad);
                        respuesta.setIdVersionValidacionPlanificacion(validacionDTO.getIdValidacion());
                    }
                }
            }
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;

    }

    /**
     * Método que permite obtener la magnitud entregada
     *
     * @param idMetaPlan ID meta plan a filtrar
     * @param vigencia   Vigencia a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    public GenericoDTO obtenerSeguimientoUbicacionMagnitugEntregada(Long idMetaPlan, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        if (idMetaPlan != null && vigencia != null) {
            GenericoDTO genericoRespuesta = sessionFacadePA
                    .obtenerSeguimientoUbicacionMagnitugEntregada(idMetaPlan, vigencia);
            List<PaActUbiSegMagVigDTO> listaRespuesta = objectMapper.convertValue(genericoRespuesta.getLstObjectsDTO(),
                    typeReferenceListPaActUbiSegMagVigDTO);
            respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodasPaInconsistenciafiltradoSP(
            Integer idPlanDesarrollo, Integer vigencia, String codigoEntidad, String modUbicacion,
            String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta,
            Integer idProyInversion, Boolean esPdl, Long idPlanValidacionAnterior) throws SQLException, SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        String modulo = "";
        if (modUbicacion.equals("1")) {
            modulo = NHSPDDConstantes.UBICACION_DE_LA_INVERSION_PA_INCONSISTENCIA;
        }
        if (modCronograma.equals("1")) {
            modulo = NHSPDDConstantes.CRONOGRAMA_DE_TAREAS_PA_INCONSISTENCIA;
        }
        if (modIndicadores.equals("1")) {
            modulo= NHSPDDConstantes.INDICADORES_PA_INCONSISTENCIA;
            idProyInversion = -1;
        }
        Long tipo = tipoIncosistencia == 1 ? 0L : 1L;
        List<IPaInconsistenciaSeg> lstDto = Collections.emptyList();
        if (idPlanValidacionAnterior <= (0L)) {
            ejecutarSPInconsistenciasSeguimiento(idPlanDesarrollo, vigencia, codigoEntidad, modUbicacion,
                    modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta,
                    idProyInversion, esPdl);
            lstDto = sessionFacadePA.consultarInconsistenciasSeguimientoPAGeneradas(idPlanDesarrollo, Long.parseLong(""+vigencia), codigoEntidad,
                    Long.valueOf("" + idProyInversion), modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta);
        } else {
            lstDto = sessionFacadePA.consultarInconsistenciasSeguimientoHisPAGeneradas(
                    idPlanDesarrollo, Long.parseLong(""+vigencia), codigoEntidad,
                    Long.valueOf("" + idProyInversion),modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta);
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(lstDto));
        respuesta.setTotal((long) lstDto.size());

        return respuesta;
    }

    private void ejecutarSPInconsistenciasSeguimiento(Integer idPlanDesarrollo, Integer vigencia, String codigoEntidad,
                                           String modUbicacion, String modCronograma, String modIndicadores,
                                           Integer tipoIncosistencia, Integer tipoAlerta,
                                           Integer idProyInversion, Boolean esPdl)
            throws SQLException, SpddExceptions {

        String execRPC = "{call SP_SPDD_INCONSISTENCIAS_SEG(?,?,?,?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;
        ResultSet rs = null;

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            //pStmt.registerOutParameter(10, OracleTypes.CURSOR);

            if (Boolean.TRUE.equals(esPdl)) {
                PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(idPlanDesarrollo.longValue());
                pStmt.setInt(1, pdl.getIdPlanDesarrollo().intValue());
            } else {
                pStmt.setInt(1, idPlanDesarrollo);
            }
            pStmt.setInt(2, vigencia);
            pStmt.setString(3, codigoEntidad);
            pStmt.setString(4, modUbicacion);
            pStmt.setString(5, modCronograma);
            pStmt.setString(6, modIndicadores);
            pStmt.setInt(7, tipoIncosistencia);
            pStmt.setInt(8, tipoAlerta);
            pStmt.setInt(9, idProyInversion);

            spddLogger.mensajeLogger("Query a ejecutar: " + execRPC, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);
            spddLogger.mensajeLogger("-- SP_CONSULTA_INCONSISTENCIAS SEG--" + execRPC, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);

            pStmt.execute();

            spddLogger.mensajeLogger("SP ejecutado correctamente para generar inconsistencias de seguimiento",
                    NHSPDDConstantes.SEVERIDAD_INFO, this.getClass());

        } catch (Exception ex) {
            spddLogger.mensajeLogger("Error al ejecutar SP de inconsistencias de seguimiento: " + ex.getMessage(),
                    NHSPDDConstantes.SEVERIDAD_INFO, this.getClass());
            throw ex;
        } finally {
            if (pStmt != null) {
                try { pStmt.close(); } catch (SQLException ex) {}
            }
            if (conn != null) {
                try { conn.close(); } catch (SQLException ex) {}
            }
        }
    }

    @Override
    public GenericoDTO consultarArchivoTemporalSP(Integer idTipo, Integer idProyInversion) throws SQLException {
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        ResultSet rset = null;
        ArrayList<ParametroGeneralDTO> lstDto = new ArrayList<>();


        String execRPC = "{call SP_CONSULTA_ARCHIVO_TEMPORAL(?,?,?)}";
        spddLogger.mensajeLogger("Query a ejecutar: " + execRPC, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);
        spddLogger.mensajeLogger("-- SP_CONSULTA_ARCHIVO_TEMPORAL --" + execRPC, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);

        try (Connection conn = reportesComponent.conexionBD().getConnection(); CallableStatement pStmt = conn.prepareCall(execRPC)) {

            pStmt.setInt(1, idTipo);
            pStmt.setInt(2, idProyInversion);
            pStmt.registerOutParameter(3, oracle.jdbc.OracleTypes.CURSOR);
            pStmt.execute();
            rset = (ResultSet) pStmt.getObject(3);
            lstDto = new ArrayList<>();

            while (rset.next()) {
                ParametroGeneralDTO dto = new ParametroGeneralDTO();
                dto.setNombre(rset.getString("NOMBRE"));
                dto.setArgumento(rset.getString("RUTA_TEMPORAL"));
                lstDto.add(dto);
            }
            spddLogger.mensajeLogger("Response: " + lstDto, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);
        } catch (SQLException ex) {
            spddLogger.mensajeLogger("-- error --" + ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);
            throw ex;
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(lstDto));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPaActividadAsociadaPorIdProyInversionProgramadas(
            Long idProyInversion, Long idPlanValidacionAnterior, Long vigencia) throws SpddExceptions {
        GenericoDTO aux = sessionFacadeBP.consutarTodosBpProyInvActividadPorIdProyInversion(idProyInversion);
        GenericoDTO respuesta = new GenericoDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInversion);
        if (proyecto.getIdPaProyInv() != null) {
            respuesta.setTotalEntidadALPonderacion(proyecto.getSumPond());
        }
        TypeReference<List<BpProyInvActividadDTO>> typeBpProyInvActividadDTO = new TypeReference<List<BpProyInvActividadDTO>>() {
        };
        List<BpProyInvActividadDTO> listaBpProyInvActividadDTO = objectMapper.convertValue(aux.getLstObjectsDTO(),
                typeBpProyInvActividadDTO);

        Float totalPonderacion = 0f;

        if (listaBpProyInvActividadDTO != null) {

            if (idPlanValidacionAnterior.equals(0L)) {
                List<PaActividadAsociadaDTO> listaPaActividadAsociadaDTO = new ArrayList<>();
                for (BpProyInvActividadDTO bpProyInvActividadDTO : listaBpProyInvActividadDTO) {

                    ParametroGeneralDTO parametroGeneralDTO = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);

                    PaActividadAsociadaDTO paActividadAsociadaDTO = sessionFacadePA
                            .consultarPaActividadAsociadaProgramadaPorIdActividad(bpProyInvActividadDTO.getIdActividad(), Long.valueOf(parametroGeneralDTO.getArgumento()));
                    if (paActividadAsociadaDTO.getIdPaActividad() != null) {
                        totalPonderacion += paActividadAsociadaDTO.getPonderacion();
                        paActividadAsociadaDTO.setDescripcion(bpProyInvActividadDTO.getDescripcion());
                        paActividadAsociadaDTO.setTieneProgramacionMagnitudRecursos(true);
                        listaPaActividadAsociadaDTO.add(paActividadAsociadaDTO);
                    } else {
                        PaActividadAsociadaDTO paActividadAsociadaPoblacionDTO = sessionFacadePA
                                .obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacion(bpProyInvActividadDTO, Long.valueOf(parametroGeneralDTO.getArgumento()));
                        if (paActividadAsociadaPoblacionDTO.getIdPaActividad() != null) {
                            totalPonderacion += paActividadAsociadaPoblacionDTO.getPonderacion();
                            paActividadAsociadaPoblacionDTO.setDescripcion(bpProyInvActividadDTO.getDescripcion());
                            paActividadAsociadaPoblacionDTO.setTieneProgramacionMagnitudRecursos(false);
                            listaPaActividadAsociadaDTO.add(paActividadAsociadaPoblacionDTO);
                        }
                    }
                }
                if (!listaPaActividadAsociadaDTO.isEmpty()) {
                    respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActividadAsociadaDTO));
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, null));
                } else {

                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_INCORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, null));
                }
            } else {
                List<PaActividadAsociadaHisDTO> listaPaActividadAsociadaDTO = new ArrayList<>();
                for (BpProyInvActividadDTO bpProyInvActividadDTO : listaBpProyInvActividadDTO) {

                    PaActividadAsociadaHisDTO paActividadAsociadaDTO = sessionFacadePA
                            .consultarPaActividadAsociadaProgramadaPorIdActividadHis(
                                    bpProyInvActividadDTO.getIdActividad(),
                                    vigencia,
                                    idPlanValidacionAnterior);
                    if (paActividadAsociadaDTO.getIdPaActividad() != null) {
                        totalPonderacion += paActividadAsociadaDTO.getPonderacion();
                        paActividadAsociadaDTO.setDescripcion(bpProyInvActividadDTO.getDescripcion());
                        paActividadAsociadaDTO.setTieneProgramacionMagnitudRecursos(true);
                        listaPaActividadAsociadaDTO.add(paActividadAsociadaDTO);
                    } else {
                        PaActividadAsociadaHisDTO paActividadAsociadaPoblacionDTO = sessionFacadePA
                                .obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacionHis(bpProyInvActividadDTO, vigencia, idPlanValidacionAnterior);
                        if (paActividadAsociadaPoblacionDTO.getIdPaActividad() != null) {
                            totalPonderacion += paActividadAsociadaPoblacionDTO.getPonderacion();
                            paActividadAsociadaPoblacionDTO.setDescripcion(bpProyInvActividadDTO.getDescripcion());
                            paActividadAsociadaPoblacionDTO.setTieneProgramacionMagnitudRecursos(false);
                            listaPaActividadAsociadaDTO.add(paActividadAsociadaPoblacionDTO);
                        }
                    }
                }
                if (!listaPaActividadAsociadaDTO.isEmpty()) {
                    respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActividadAsociadaDTO));
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, null));
                } else {

                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_INCORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, null));
                }
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_BP_PROY_INV_ACTIVIDAD_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
        }
        respuesta.setTotalEntidadALPonderacion(totalPonderacion.doubleValue());

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPaActUbicacionProgramadaPorIdPaActividad(Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        if (idPlanValidacionAnterior.equals(0L)) {
            GenericoDTO respuesta = sessionFacadePA.consultarTodosPaActUbicacionProgramadaPorIdPaActividad(idPaActividad, vigencia);
            if (respuesta != null) {
                TypeReference<List<PaActUbicacionDTO>> typePaActividadAsociadaDTO = new TypeReference<List<PaActUbicacionDTO>>() {
                };
                List<PaActUbicacionDTO> listaPaActUbicacionDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                        typePaActividadAsociadaDTO);

                List<Long> listaIdsUbicacion = listaPaActUbicacionDTO.stream().mapToLong(PaActUbicacionDTO::getIdPaUbicacion).boxed().collect(Collectors.toList());
                if (listaIdsUbicacion.isEmpty()) {
                    listaIdsUbicacion.add(0L);
                }
                List<PaActUbicacionDTO> ubicacionesProgramadasSoloPoblacion =
                        sessionFacadePA.consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitud(
                                idPaActividad, listaIdsUbicacion);
                listaPaActUbicacionDTO.addAll(ubicacionesProgramadasSoloPoblacion);

                if (!listaPaActUbicacionDTO.isEmpty()) {
                    listaPaActUbicacionDTO.forEach(ubicacion -> {
                        try {
                            PddMetaProductoDTO metaProductoDTO = sessionFacadeIP.consultarPddMetaProductoPorId(ubicacion.getIdMetaPlan());
                            String concatenaMeta = metaProductoDTO.getIdMetaProducto() + " " + metaProductoDTO.getNombreVerbo() + " "
                                    + metaProductoDTO.getMagnitud() + " " + metaProductoDTO.getNombreUnidadMedida() + " " + metaProductoDTO.getComplemento();
                            ubicacion.setMetaPlanComp(concatenaMeta);
                            GenericoDTO respuestaVista = sessionFacadePA.consultarVistaUbicacion(ubicacion.getIdPaUbicacion());
                            TypeReference<List<VistaDatosUbicacion>> typeVistaUbicacion = new TypeReference<List<VistaDatosUbicacion>>() {
                            };
                            List<VistaDatosUbicacion> vistaDatosUbicacion = objectMapper.convertValue(respuestaVista.getLstObjectsDTO(),
                                    typeVistaUbicacion);
                            if (vistaDatosUbicacion != null && !vistaDatosUbicacion.isEmpty()) {
                                ubicacion.setStrNivelGeografico(vistaDatosUbicacion.get(0).getNivelGeografico());
                                String uprUpz = vistaDatosUbicacion.get(0).getUpr() != null ? vistaDatosUbicacion.get(0).getUpr() :
                                        vistaDatosUbicacion.get(0).getUpz();
                                ubicacion.setUpzUpr(uprUpz);
                            } else {
                                ubicacion.setStrNivelGeografico(NHSPDDConstantes.VALUE_SIN_DATOS);
                            }
                        } catch (SpddExceptions spddExceptions) {
                            spddExceptions.printStackTrace();
                        }
                    });
                }

                respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbicacionDTO));
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBICACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            } else {
                respuesta = new GenericoDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBICACION_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            }
            return respuesta;
        } else {
            GenericoDTO respuesta = sessionFacadePA.consultarTodosPaActUbicacionProgramadaPorIdPaActividadHis(idPaActividad, vigencia, idPlanValidacionAnterior);
            if (respuesta != null) {
                TypeReference<List<PaActUbicacionHisDTO>> typePaActividadAsociadaDTO = new TypeReference<List<PaActUbicacionHisDTO>>() {
                };
                List<PaActUbicacionHisDTO> listaPaActUbicacionDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                        typePaActividadAsociadaDTO);

                List<Long> listaIdsUbicacion = listaPaActUbicacionDTO.stream().mapToLong(PaActUbicacionHisDTO::getIdPaUbicacion).boxed().collect(Collectors.toList());
                if (listaIdsUbicacion.isEmpty()) {
                    listaIdsUbicacion.add(0L);
                }
                List<PaActUbicacionHisDTO> ubicacionesProgramadasSoloPoblacion =
                        sessionFacadePA.consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitudHis(
                                idPaActividad, listaIdsUbicacion, idPlanValidacionAnterior);
                listaPaActUbicacionDTO.addAll(ubicacionesProgramadasSoloPoblacion);

                if (!listaPaActUbicacionDTO.isEmpty()) {
                    listaPaActUbicacionDTO.forEach(ubicacion -> {
                        try {
                            PddMetaProductoDTO metaProductoDTO = sessionFacadeIP.consultarPddMetaProductoPorId(ubicacion.getIdMetaPlan());
                            String concatenaMeta = metaProductoDTO.getIdMetaProducto() + " " + metaProductoDTO.getNombreVerbo() + " "
                                    + metaProductoDTO.getMagnitud() + " " + metaProductoDTO.getNombreUnidadMedida() + " " + metaProductoDTO.getComplemento();
                            ubicacion.setMetaPlanComp(concatenaMeta);
                            GenericoDTO respuestaVista = sessionFacadePA.consultarVistaUbicacion(ubicacion.getIdPaUbicacion());
                            TypeReference<List<VistaDatosUbicacion>> typeVistaUbicacion = new TypeReference<List<VistaDatosUbicacion>>() {
                            };
                            List<VistaDatosUbicacion> vistaDatosUbicacion = objectMapper.convertValue(respuestaVista.getLstObjectsDTO(),
                                    typeVistaUbicacion);
                            if (vistaDatosUbicacion != null && !vistaDatosUbicacion.isEmpty()) {
                                ubicacion.setStrNivelGeografico(vistaDatosUbicacion.get(0).getNivelGeografico());
                                String uprUpz = vistaDatosUbicacion.get(0).getUpr() != null ? vistaDatosUbicacion.get(0).getUpr() :
                                        vistaDatosUbicacion.get(0).getUpz();
                                ubicacion.setUpzUpr(uprUpz);
                            } else {
                                ubicacion.setStrNivelGeografico(NHSPDDConstantes.VALUE_SIN_DATOS);
                            }
                        } catch (SpddExceptions spddExceptions) {
                            spddExceptions.printStackTrace();
                        }
                    });
                }

                respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbicacionDTO));
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBICACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            } else {
                respuesta = new GenericoDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBICACION_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            }
            return respuesta;
        }
    }

    @Override
    public GenericoDTO obtenerTodosPaActividadAsociadaPorFiltroUbicacionInversionProgramadas(PaActividadAsociadaDTO peticion) throws SpddExceptions {
        List<PaActividadAsociadaDTO> listaPaActividadAsociadaDTO = new ArrayList<>();
        GenericoDTO aux = sessionFacadeBP.consutarTodosBpProyInvActividadPorIdProyInversion(peticion.getIdProyInversion());
        GenericoDTO respuesta = new GenericoDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInversion());
        if (proyecto.getIdPaProyInv() != null) {
            respuesta.setTotalEntidadALPonderacion(proyecto.getSumPond());
        }
        TypeReference<List<BpProyInvActividadDTO>> typeBpProyInvActividadDTO = new TypeReference<List<BpProyInvActividadDTO>>() {
        };
        List<BpProyInvActividadDTO> listaBpProyInvActividadDTO = objectMapper.convertValue(aux.getLstObjectsDTO(),
                typeBpProyInvActividadDTO);

        Float totalPonderacion = 0f;

        if (listaBpProyInvActividadDTO != null) {
            ParametroGeneralDTO parametroGeneralDTO = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);

            for (BpProyInvActividadDTO bpProyInvActividadDTO : listaBpProyInvActividadDTO) {

                String descripcionOriginal = bpProyInvActividadDTO.getDescripcion();
                bpProyInvActividadDTO.setDescripcion(peticion.getDescripcion());
                PaActividadAsociadaDTO paActividadAsociadaDTO = sessionFacadePA
                        .obtenerPorIdActividadFiltroUbicacionInversionProgramada(bpProyInvActividadDTO, Long.valueOf(parametroGeneralDTO.getArgumento()));
                if (paActividadAsociadaDTO.getIdPaActividad() != null) {
                    totalPonderacion += paActividadAsociadaDTO.getPonderacion();
                    paActividadAsociadaDTO.setDescripcion(descripcionOriginal);
                    paActividadAsociadaDTO.setTieneProgramacionMagnitudRecursos(true);
                    listaPaActividadAsociadaDTO.add(paActividadAsociadaDTO);
                } else {
                    PaActividadAsociadaDTO paActividadAsociadaPoblacionDTO = sessionFacadePA
                            .obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacion(bpProyInvActividadDTO, Long.valueOf(parametroGeneralDTO.getArgumento()));
                    if (paActividadAsociadaPoblacionDTO.getIdPaActividad() != null) {
                        totalPonderacion += paActividadAsociadaPoblacionDTO.getPonderacion();
                        paActividadAsociadaPoblacionDTO.setDescripcion(descripcionOriginal);
                        paActividadAsociadaPoblacionDTO.setTieneProgramacionMagnitudRecursos(false);
                        listaPaActividadAsociadaDTO.add(paActividadAsociadaPoblacionDTO);
                    }
                }
            }
            if (!listaPaActividadAsociadaDTO.isEmpty()) {
                respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActividadAsociadaDTO));
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, null));
            } else {

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_BP_PROY_INV_ACTIVIDAD_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
        }
        respuesta.setTotalEntidadALPonderacion(totalPonderacion.doubleValue());

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPaActUbicacionPorIdActividadyDireccionProgramadas(PaActUbicacionDTO peticion) throws SpddExceptions {
        HashSet<PaActUbicacionDTO> listaDirecciones = new HashSet<>();
        GenericoDTO respuesta = new GenericoDTO();
        GenericoDTO aux = sessionFacadeBP.consutarTodosBpProyInvActividadPorIdProyInversion(peticion.getIdProyInv());
        List<BpProyInvActividadDTO> listaBpProyInvActividadDTO = objectMapper.convertValue(aux.getLstObjectsDTO(),
                typeReferenceListBpProyInvActividadDTO);
        ParametroGeneralDTO parametroGeneralDTO = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
        for (BpProyInvActividadDTO bpProyInvActividadDTO : listaBpProyInvActividadDTO) {
            PaActividadAsociadaDTO paActividadAsociadaDTO = sessionFacadePA
                    .consultarPaActividadAsociadaPorIdActividad(bpProyInvActividadDTO.getIdActividad());
            if (paActividadAsociadaDTO.getIdPaActividad() != null) {
                GenericoDTO listaUbicacionesGenerico = sessionFacadePA.obtenerPaActUbicacionPorIdActividadYDenominacionYDireccionProgramadas(
                        paActividadAsociadaDTO.getIdPaActividad(), peticion.getDireccion(), Long.parseLong(parametroGeneralDTO.getArgumento().trim()));
                List<PaActUbicacionDTO> listaUbicaciones = objectMapper
                        .convertValue(listaUbicacionesGenerico.getLstObjectsDTO(), typeReferenceListPaActUbicacionDTO);

                List<PaActUbicacionDTO> ubicacionesProgramadasSoloPoblacion =
                        sessionFacadePA.consultarTodosPaActUbicacionProgramadaPorIdPaActividadYDireccionYNotInProgramadaMagnitud(
                                paActividadAsociadaDTO.getIdPaActividad(), peticion.getDireccion(), listaUbicaciones.stream().mapToLong(PaActUbicacionDTO::getIdPaUbicacion).boxed().collect(Collectors.toList()));
                listaUbicaciones.addAll(ubicacionesProgramadasSoloPoblacion);

                for (PaActUbicacionDTO paActUbicacionDTO : listaUbicaciones) {
                    GenericoDTO respuestaVista = sessionFacadePA.consultarVistaUbicacion(paActUbicacionDTO.getIdPaUbicacion());
                    TypeReference<List<VistaDatosUbicacion>> typeVistaUbicacion = new TypeReference<List<VistaDatosUbicacion>>() {
                    };
                    List<VistaDatosUbicacion> vistaDatosUbicacion = objectMapper.convertValue(respuestaVista.getLstObjectsDTO(),
                            typeVistaUbicacion);
                    if (vistaDatosUbicacion != null && !vistaDatosUbicacion.isEmpty()) {
                        paActUbicacionDTO.setStrNivelGeografico(vistaDatosUbicacion.get(0).getNivelGeografico());
                        String uprUpz = vistaDatosUbicacion.get(0).getUpr() != null ? vistaDatosUbicacion.get(0).getUpr() :
                                vistaDatosUbicacion.get(0).getUpz();
                        paActUbicacionDTO.setUpzUpr(uprUpz);
                    } else {
                        paActUbicacionDTO.setStrNivelGeografico(NHSPDDConstantes.VALUE_SIN_DATOS);
                    }
                    listaDirecciones.add(paActUbicacionDTO);
                }
            }

        }
        if (listaDirecciones.isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setLstObjectsDTO(new ArrayList<>(listaDirecciones));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimiento(Long idProyInversion, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = obtenerActividadesPorTarea(
                sessionFacadePA.obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimiento(idProyInversion, vigencia));
        if (respuesta.getLstObjectsDTO() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION,
                    PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION,
                    PaqueteMensajeEnum.ERRORES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasDesagregar(Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta;
        GenericoDTO resultado;
        if (idPlanValidacionAnterior.equals(0L)) {
            respuesta = obtenerActividadesPorTarea(sessionFacadePA
                    .obtenerPonderacionDeTareasDesagregarSeguimiento(idProyInversion, vigencia, idTipoTarea, idLsEstadoTarea));
            resultado = obtenerFormatoDeCodigoTarea(respuesta);
        } else {
            respuesta = obtenerActividadesPorTareaHis(sessionFacadePA
                    .obtenerPonderacionDeTareasDesagregarSeguimientoHis(idProyInversion, vigencia, idTipoTarea, idLsEstadoTarea, idPlanValidacionAnterior), idPlanValidacionAnterior);
            resultado = obtenerFormatoDeCodigoTarea(respuesta);
        }
        if (resultado.getLstObjectsDTO() != null) {
            resultado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            resultado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION,
                    PaqueteMensajeEnum.MENSAJES, null));
        } else {
            resultado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            resultado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION,
                    PaqueteMensajeEnum.ERRORES, null));
        }

        return resultado;
    }

    /**
     * Metodo que permite obtener Formato De Codigo Tarea
     *
     * @param genericoDTO objeto de tipo GenericoDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    private GenericoDTO obtenerFormatoDeCodigoTarea(GenericoDTO genericoDTO) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaSegDTO> listaCronograma = objectMapper.convertValue(genericoDTO.getLstObjectsDTO(),
                typeReferenceListPaCronogramaTareaSegDTO);
        for (PaCronogramaTareaSegDTO dto : listaCronograma) {
            String concatenador = "";
            StringBuilder builder = new StringBuilder();
            PaCronogramaTareaSegDTO aux = dto;
            while (aux.getIdTareaPadre() != null) {
                builder.append(String.format("%s%s", concatenador, aux.getCodigoTarea().toString()));
                aux = sessionFacadePA.consultarCronogramaTareaSegPorId(aux.getIdTareaPadre());
                concatenador = NHSPDDConstantes.CARACTER_PUNTO;
            }

            if (builder.toString().equals("")) {
                dto.setStringCodigo(aux.getCodigoTarea().toString());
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
                dto.setStringCodigo(codigoNuevo);
            }

        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaCronograma));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerGrupoEtarioPorIdUbicacion(PaActUbiEtarioDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        if (peticion.getIdPaUbicacion() == null || peticion.getIdPaActividad() == null
                || peticion.getIdPaUbicacion() == 0 || peticion.getIdPaActividad() == 0) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }

        if (peticion.getIdPlanAperturaAnterior().equals(0L)) { //ID_VALIDACION
            List<PaActUbiEtarioSegDTO> gruposEtarios = sessionFacadePA
                    .obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividad(peticion.getIdPaUbicacion(), peticion.getIdPaActividad());

            PaActUbicacionDTO aux = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(peticion.getIdPaUbicacion());
            for (PaActUbiEtarioSegDTO item : gruposEtarios) {

                PaActUbiEtarAnualSegDTO anualizacionPorVigencia = sessionFacadePA.obtenerAnualizacionPoblacionPorUbiEtarioVersionVigencia(
                        item.getIdUbiEtario(), item.getVersion(), peticion.getVigencia());
                if (anualizacionPorVigencia != null) {
                    item.setMagnitud(anualizacionPorVigencia.getMagnitud());
                } else {
                    item.setMagnitud(null);
                }

                item.setMagnitudActividad(sessionFacadePA.obtenerTotalPorActividadYGrupoEtarioSeg(aux.getIdPaActividad(),
                        item.getIdPoblacion()));

            }
            respuesta.setLstObjectsDTO(new ArrayList<>(gruposEtarios));
        } else {
            List<PaActUbiEtarioHisDTO> gruposEtarios = sessionFacadePA
                    .obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividadHis(
                            peticion.getIdPaUbicacion(), peticion.getIdPaActividad(), peticion.getIdPlanAperturaAnterior(),
                            peticion.getIdProyInv());

            PaActUbicacionHisDTO aux = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacionHisValidacion(
                    peticion.getIdPaUbicacion(), peticion.getIdPlanAperturaAnterior());
            for (PaActUbiEtarioHisDTO item : gruposEtarios) {

                PaActUbiEtarioAnuHisDTO anualizacionPorVigencia = sessionFacadePA.obtenerAnualizacionPoblacionPorUbiEtarioVersionVigenciaHis(
                        item.getIdUbiEtario(), item.getVersion(), peticion.getVigencia(), peticion.getIdPlanAperturaAnterior());
                if (anualizacionPorVigencia != null) {
                    item.setMagnitud(anualizacionPorVigencia.getMagnitud());
                } else {
                    item.setMagnitud(null);
                }

                item.setMagnitudActividad(sessionFacadePA.obtenerTotalPorActividadYGrupoEtarioSeg(aux.getIdPaActividad(),
                        item.getIdPoblacion()));

            }
            respuesta.setLstObjectsDTO(new ArrayList<>(gruposEtarios));
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public PaCronogramaProgramSegDTO consultarTodosPaCronogramaProgramaPorIdTarea(Long idTarea, Long idPlanValidacionAnterior) throws SpddExceptions {
        PaCronogramaProgramSegDTO respuesta = new PaCronogramaProgramSegDTO();

        if (idPlanValidacionAnterior.equals(0L)) {
            PaCronogramaTareaSegDTO paCronogramaTareaSegDTO = sessionFacadePA.consultarCronogramaTareaSegPorId(idTarea);
            if (paCronogramaTareaSegDTO != null && paCronogramaTareaSegDTO.getIdTarea() != null) {
                BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                        .consultarProyInvPorId(paCronogramaTareaSegDTO.getIdProyectoInversion());
                long yearInicio;
                long yearFinal;
                if (bpProyectoInversionDTO.getIdPlanLocal() != null) {
                    PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(bpProyectoInversionDTO.getIdPlanLocal());
                    yearInicio = Long.parseLong(pdlDTO.getYearInicio());
                    yearFinal = Long.parseLong(pdlDTO.getYearFinal());
                } else {
                    PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
                    yearInicio = new Long(pddDTO.getYearInicio());
                    yearFinal = new Long(pddDTO.getYearFinal());
                }
                StringBuilder valoresConcatenados;
                String concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                float subTotal;
                float total = 0;

                for (Long i = yearInicio, iteracion = 1L; i <= yearFinal; i++, iteracion++) {
                    valoresConcatenados = new StringBuilder(String.format("%s", i));
                    subTotal = 0;

                    List<PaCronogramaProgramSegDTO> listaPaCronogramaProgramaDTO = sessionFacadePA
                            .consultarTodosPaCronogramaProgramaSegPorIdTareaYVigencia(idTarea, i);

                    for (PaCronogramaProgramSegDTO paCronogramaProgramSegDTOTemp : listaPaCronogramaProgramaDTO) {
                        valoresConcatenados
                                .append(String.format("%s%s", concatenador, paCronogramaProgramSegDTOTemp.getStringValor()));
                        subTotal += paCronogramaProgramSegDTOTemp.getValor() == null ? 0 : paCronogramaProgramSegDTOTemp.getValor();
                    }

                    valoresConcatenados.append(String.format("%s%s", concatenador,
                            appCoreUtil.formateadorDecimales(new BigDecimal(Float.toString(subTotal)))));

                    total += subTotal;

                    if (iteracion.equals(1L)) {
                        if (listaPaCronogramaProgramaDTO.isEmpty()) {
                            respuesta.setValoresVigencia1(null);
                        } else {
                            respuesta.setValoresVigencia1(valoresConcatenados.toString());
                        }
                    }

                    if (iteracion.equals(2L)) {
                        if (listaPaCronogramaProgramaDTO.isEmpty()) {
                            respuesta.setValoresVigencia2(null);
                        } else {
                            respuesta.setValoresVigencia2(valoresConcatenados.toString());
                        }
                    }

                    if (iteracion.equals(3L)) {
                        if (listaPaCronogramaProgramaDTO.isEmpty()) {
                            respuesta.setValoresVigencia3(null);
                        } else {
                            respuesta.setValoresVigencia3(valoresConcatenados.toString());
                        }
                    }

                    if (iteracion.equals(4L)) {
                        if (listaPaCronogramaProgramaDTO.isEmpty()) {
                            respuesta.setValoresVigencia4(null);
                        } else {
                            respuesta.setValoresVigencia4(valoresConcatenados.toString());
                        }
                    }

                    if (iteracion.equals(5L)) {
                        if (listaPaCronogramaProgramaDTO.isEmpty()) {
                            respuesta.setValoresVigencia5(null);
                        } else {
                            respuesta.setValoresVigencia5(valoresConcatenados.toString());
                        }
                    }
                }

                respuesta.setTotal(total);
                respuesta.setStringTotal(appCoreUtil.formateadorDecimales(BigDecimal.valueOf(total)));

                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);

            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }
        } else {
            PaCronogramaTareaHisDTO paCronogramaTareaSegDTO = sessionFacadePA.consultarCronogramaTareaPorIdHisValidacion(idTarea, idPlanValidacionAnterior);
            if (paCronogramaTareaSegDTO != null && paCronogramaTareaSegDTO.getIdTarea() != null) {
                BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                        .consultarProyInvPorId(paCronogramaTareaSegDTO.getIdProyectoInversion());
                long yearInicio;
                long yearFinal;
                if (bpProyectoInversionDTO.getIdPlanLocal() != null) {
                    PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(bpProyectoInversionDTO.getIdPlanLocal());
                    yearInicio = Long.parseLong(pdlDTO.getYearInicio());
                    yearFinal = Long.parseLong(pdlDTO.getYearFinal());
                } else {
                    PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
                    yearInicio = new Long(pddDTO.getYearInicio());
                    yearFinal = new Long(pddDTO.getYearFinal());
                }
                StringBuilder valoresConcatenados;
                String concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                float subTotal;
                float total = 0;

                for (Long i = yearInicio, iteracion = 1L; i <= yearFinal; i++, iteracion++) {
                    valoresConcatenados = new StringBuilder(String.format("%s", i));
                    subTotal = 0;

                    List<PaCronogramaProgramaHisDTO> listaPaCronogramaProgramaDTO = sessionFacadePA
                            .consultarTodosPaCronogramaProgramaPorIdTareaYVigenciaHisValidacion(idTarea, i, idPlanValidacionAnterior);

                    for (PaCronogramaProgramaHisDTO paCronogramaProgramSegDTOTemp : listaPaCronogramaProgramaDTO) {
                        valoresConcatenados
                                .append(String.format("%s%s", concatenador, paCronogramaProgramSegDTOTemp.getStringValor()));
                        subTotal += paCronogramaProgramSegDTOTemp.getValor() == null ? 0 : paCronogramaProgramSegDTOTemp.getValor();
                    }

                    valoresConcatenados.append(String.format("%s%s", concatenador,
                            appCoreUtil.formateadorDecimales(new BigDecimal(Float.toString(subTotal)))));

                    total += subTotal;

                    if (iteracion.equals(1L)) {
                        if (listaPaCronogramaProgramaDTO.isEmpty()) {
                            respuesta.setValoresVigencia1(null);
                        } else {
                            respuesta.setValoresVigencia1(valoresConcatenados.toString());
                        }
                    }

                    if (iteracion.equals(2L)) {
                        if (listaPaCronogramaProgramaDTO.isEmpty()) {
                            respuesta.setValoresVigencia2(null);
                        } else {
                            respuesta.setValoresVigencia2(valoresConcatenados.toString());
                        }
                    }

                    if (iteracion.equals(3L)) {
                        if (listaPaCronogramaProgramaDTO.isEmpty()) {
                            respuesta.setValoresVigencia3(null);
                        } else {
                            respuesta.setValoresVigencia3(valoresConcatenados.toString());
                        }
                    }

                    if (iteracion.equals(4L)) {
                        if (listaPaCronogramaProgramaDTO.isEmpty()) {
                            respuesta.setValoresVigencia4(null);
                        } else {
                            respuesta.setValoresVigencia4(valoresConcatenados.toString());
                        }
                    }

                    if (iteracion.equals(5L)) {
                        if (listaPaCronogramaProgramaDTO.isEmpty()) {
                            respuesta.setValoresVigencia5(null);
                        } else {
                            respuesta.setValoresVigencia5(valoresConcatenados.toString());
                        }
                    }
                }

                respuesta.setTotal(total);
                respuesta.setStringTotal(appCoreUtil.formateadorDecimales(BigDecimal.valueOf(total)));

                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);

            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }
        }

        return respuesta;
    }

    @Override
    public PaIndSeguimientoDTO consultarPorIndicador(Long idIndicador, Long idValidacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        if (idPlanValidacionAnterior.equals(0L)) {
            List<PaIndSeguimientoDTO> paIndSeguimientoDTO = sessionFacadePA.obtenerPaIndSeguimientoPorIdIndicador(idIndicador);
            if (paIndSeguimientoDTO != null && !paIndSeguimientoDTO.isEmpty()) {
                return paIndSeguimientoDTO.get(0);
            } else {
                return new PaIndSeguimientoDTO();
            }
        } else {
            List<PaIndSeguimientoHisDTO> paIndSeguimientoDTO =
                    sessionFacadePA.obtenerPaIndSeguimientoPorIdIndicadorYFechaReporteHis(idIndicador, idValidacion, idPlanValidacionAnterior);
            if (paIndSeguimientoDTO != null && !paIndSeguimientoDTO.isEmpty()) {
                PaIndSeguimientoDTO paIndSeguimientoDTO1 = new PaIndSeguimientoDTO();
                paIndSeguimientoDTO1.setAvance(paIndSeguimientoDTO.get(0).getAvance());
                paIndSeguimientoDTO1.setRetraso(paIndSeguimientoDTO.get(0).getRetraso());
                return paIndSeguimientoDTO1;
            } else {
                return new PaIndSeguimientoDTO();
            }
        }
    }

    /**
     * Metodo para obtener las actividades relacionadas a una cronograma tarea
     *
     * @param genericoDto DTO con datos necesarios a filtrar
     * @return Generico con lista de resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    private GenericoDTO obtenerActividadesPorTarea(GenericoDTO genericoDto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        TypeReference<List<PaCronogramaTareaSegDTO>> typeCronogramaTarea = new TypeReference<List<PaCronogramaTareaSegDTO>>() {
        };
        List<PaCronogramaTareaSegDTO> listaCronogramaTarea = objectMapper.convertValue(genericoDto.getLstObjectsDTO(),
                typeCronogramaTarea);
        for (PaCronogramaTareaSegDTO cronogramaTareaSeg : listaCronogramaTarea) {
            List<PaCronoTareaActSegDTO> listaPaCronogramaTareaActDto = sessionFacadePA
                    .consultarCronogramaTareaActividadPorTareaSeguimiento(cronogramaTareaSeg.getIdTarea());
            cronogramaTareaSeg.setDescripcionActividad(obtenerDescripcionActividad(listaPaCronogramaTareaActDto));
            cronogramaTareaSeg.setIdActividad(obtenerIdActividad(listaPaCronogramaTareaActDto));
            cronogramaTareaSeg.setIdActividadesTarea(obtenerIdActividadesCronograma(listaPaCronogramaTareaActDto));
            cronogramaTareaSeg
                    .setDescripcionCompletaActividad(obtenerDescripcionCompletaActividad(listaPaCronogramaTareaActDto));
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaCronogramaTarea));

        return respuesta;
    }

    /**
     * Metodo para obtener las actividades relacionadas a una cronograma tarea
     *
     * @param genericoDto              DTO con los datos necesarios a filtrar
     * @param idPlanValidacionAnterior Long con el ID planificacion historica a filtrar
     * @return Generico con lista de resultados obtenidos
     */
    private GenericoDTO obtenerActividadesPorTareaHis(GenericoDTO genericoDto, Long idPlanValidacionAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        TypeReference<List<PaCronogramaTareaHisDTO>> typeCronogramaTarea = new TypeReference<List<PaCronogramaTareaHisDTO>>() {
        };
        List<PaCronogramaTareaHisDTO> listaCronogramaTarea = objectMapper.convertValue(genericoDto.getLstObjectsDTO(),
                typeCronogramaTarea);
        for (PaCronogramaTareaHisDTO cronogramaTareaSeg : listaCronogramaTarea) {
            List<PaCronograTareaActHisDTO> listaPaCronogramaTareaActDto = sessionFacadePA
                    .consultarCronogramaTareaActividadPorTareaSeguimientoHis(cronogramaTareaSeg.getIdTarea(), idPlanValidacionAnterior);
            cronogramaTareaSeg.setDescripcionActividad(obtenerDescripcionActividadHis(listaPaCronogramaTareaActDto));
            cronogramaTareaSeg.setIdActividad(obtenerIdActividadHis(listaPaCronogramaTareaActDto));
            cronogramaTareaSeg.setIdActividadesTarea(obtenerIdActividadesCronogramaHis(listaPaCronogramaTareaActDto));
            cronogramaTareaSeg
                    .setDescripcionCompletaActividad(obtenerDescripcionCompletaActividadHis(listaPaCronogramaTareaActDto));
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaCronogramaTarea));

        return respuesta;
    }

    /**
     * Metodo para obtener todas las descripciones de actividad relacionadas a un
     * cronograma tarea
     *
     * @param listaPaCronogramaTareaActDto DTO con los datos necesarios a filtrar
     * @return Descripcion de la actividad encontrada
     */
    private String obtenerDescripcionActividad(List<PaCronoTareaActSegDTO> listaPaCronogramaTareaActDto) {
        StringBuilder respuesta = new StringBuilder();
        for (PaCronoTareaActSegDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            if (respuesta.toString().equals(""))
                respuesta = new StringBuilder(paCronogramaTareaActDto.getDescripcionActividad());
            else
                respuesta.append(";").append(paCronogramaTareaActDto.getDescripcionActividad());
        }
        return respuesta.toString();
    }

    /**
     * Metodo para obtener todas las descripciones de actividad relacionadas a un
     * cronograma tarea
     *
     * @param listaPaCronogramaTareaActDto DTO con los datos necesarios a filtrar
     * @return Descripcion de la actividad encontrada
     */
    private String obtenerDescripcionActividadHis(List<PaCronograTareaActHisDTO> listaPaCronogramaTareaActDto) {
        StringBuilder respuesta = new StringBuilder();
        for (PaCronograTareaActHisDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            if (respuesta.toString().equals(""))
                respuesta = new StringBuilder(paCronogramaTareaActDto.getDescripcionActividad());
            else
                respuesta.append(";").append(paCronogramaTareaActDto.getDescripcionActividad());
        }
        return respuesta.toString();
    }

    /**
     * Funcion que permite obtener Descripcion Completa Actividad
     *
     * @param listaPaCronogramaTareaActDto Lista que contiene las actividades del cronograma para ejecutar la funcion
     * @return StringBuilder que contiene las descriciones completas de las actividades
     */
    private String obtenerDescripcionCompletaActividad(
            List<PaCronoTareaActSegDTO> listaPaCronogramaTareaActDto) {
        StringBuilder respuesta = new StringBuilder();
        for (PaCronoTareaActSegDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            if (respuesta.toString().equals(""))
                respuesta = new StringBuilder(paCronogramaTareaActDto.getCodigo() + ","
                        + paCronogramaTareaActDto.getProcesoActividad() + ","
                        + paCronogramaTareaActDto.getMagnitudActividad() + ","
                        + paCronogramaTareaActDto.getStringLsUnidadMedidaActividad() + ","
                        + paCronogramaTareaActDto.getDescripcionActividad());
            else
                respuesta.append("\n")
                        .append(paCronogramaTareaActDto.getCodigo()).append(",")
                        .append(paCronogramaTareaActDto.getProcesoActividad())
                        .append(",").append(paCronogramaTareaActDto.getMagnitudActividad())
                        .append(",").append(paCronogramaTareaActDto.getStringLsUnidadMedidaActividad())
                        .append(",").append(paCronogramaTareaActDto.getDescripcionActividad());
        }
        return respuesta.toString();
    }

    /**
     * Metodo que permite obtener Descripcion Completa Actividad His
     *
     * @param listaPaCronogramaTareaActDto Lista que contiene las actividades his del cronograma para ejecutar la funcion
     * @return StringBuilder que contiene las descriciones completas de las actividades His
     */
    private String obtenerDescripcionCompletaActividadHis(
            List<PaCronograTareaActHisDTO> listaPaCronogramaTareaActDto) {
        StringBuilder respuesta = new StringBuilder();
        for (PaCronograTareaActHisDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            if (respuesta.toString().equals(""))
                respuesta = new StringBuilder(paCronogramaTareaActDto.getCodigo() + ","
                        + paCronogramaTareaActDto.getProcesoActividad() + ","
                        + paCronogramaTareaActDto.getMagnitudActividad() + ","
                        + paCronogramaTareaActDto.getStringLsUnidadMedidaActividad() + ","
                        + paCronogramaTareaActDto.getDescripcionActividad());
            else
                respuesta.append("\n")
                        .append(paCronogramaTareaActDto.getCodigo()).append(",")
                        .append(paCronogramaTareaActDto.getProcesoActividad())
                        .append(",").append(paCronogramaTareaActDto.getMagnitudActividad())
                        .append(",").append(paCronogramaTareaActDto.getStringLsUnidadMedidaActividad())
                        .append(",").append(paCronogramaTareaActDto.getDescripcionActividad());
        }
        return respuesta.toString();
    }

    /**
     * Metodo que permite obtener el id de la actividad
     *
     * @param listaPaCronogramaTareaActDto DTO con los datos necesarios a filtrar
     * @return ID de la actividad encontrada
     */
    private Long obtenerIdActividad(List<PaCronoTareaActSegDTO> listaPaCronogramaTareaActDto) {
        Long id = null;
        for (PaCronoTareaActSegDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            id = paCronogramaTareaActDto.getIdActividad();
        }
        return id;
    }

    /**
     * Metodo que permite obtener el id de la actividad
     *
     * @param listaPaCronogramaTareaActDto DTO con los datos necesarios a filtrar
     * @return ID de la actividad encontrada
     */
    private Long obtenerIdActividadHis(List<PaCronograTareaActHisDTO> listaPaCronogramaTareaActDto) {
        Long id = null;
        for (PaCronograTareaActHisDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            id = paCronogramaTareaActDto.getIdActividad();
        }
        return id;
    }

    /**
     * Metodo que permite obtener los id de las actividades del cronograma
     *
     * @param listaPaCronogramaTareaActDto DTO con los datos necesarios a filtrar
     * @return ID de las actividades encontradas
     */
    private String obtenerIdActividadesCronograma(List<PaCronoTareaActSegDTO> listaPaCronogramaTareaActDto) {

        StringBuilder respuesta = new StringBuilder();
        for (PaCronoTareaActSegDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            if (respuesta.toString().equals(""))
                respuesta = new StringBuilder(paCronogramaTareaActDto.getIdActividad().toString());
            else
                respuesta.append(";").append(paCronogramaTareaActDto.getIdActividad());
        }
        return respuesta.toString();
    }

    /**
     * Metodo que permite obtener los id de las actividades del cronograma
     *
     * @param listaPaCronogramaTareaActDto DTO con los datos necesarios a filtrar
     * @return ID de la actividades encontradas
     */
    private String obtenerIdActividadesCronogramaHis(List<PaCronograTareaActHisDTO> listaPaCronogramaTareaActDto) {

        StringBuilder respuesta = new StringBuilder();
        for (PaCronograTareaActHisDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            if (respuesta.toString().equals(""))
                respuesta = new StringBuilder(paCronogramaTareaActDto.getIdActividad().toString());
            else
                respuesta.append(";").append(paCronogramaTareaActDto.getIdActividad());
        }
        return respuesta.toString();
    }

    @Override
    public GenericoDTO consultarPlanValidacionRequireValidar(PaInconsistenciaDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanValidacionDTO> pafsPaAfsPlanValidacionDTOList = new ArrayList<>();
        ReglaNegocioLsDTO planAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(peticion.getTipoPlanAccion());
        GenericoDTO planificacionesSeguimiento = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(peticion.getIdPlanDesarrollo(), planAccion.getValor());
        if (planificacionesSeguimiento.getLstObjectsDTO() != null && !planificacionesSeguimiento.getLstObjectsDTO().isEmpty()) {
            for (Object objectDto : planificacionesSeguimiento.getLstObjectsDTO()) {
                PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                PaAfsPlanValidacionDTO paAfsPlanValidacionDTO = sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(planificacionDTO.getIdPlanificacion(), peticion.getCodigoEntidad());
                if (paAfsPlanValidacionDTO.getIdPlanificacion() != null) {
                    pafsPaAfsPlanValidacionDTOList.add(paAfsPlanValidacionDTO);
                    break;
                }
            }

            respuesta.setLstObjectsDTO(new ArrayList<>(pafsPaAfsPlanValidacionDTOList));
        }
        return respuesta;
    }
}
