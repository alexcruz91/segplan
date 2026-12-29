
package co.gov.sdp.spdd.core.pa.service.pareprogramacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvActividadDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.iservice.pareprogramacion.IPAReprogramacionConsultarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo PA
 * capitulo de reprogramacion. Permite que el controlador pueda utilizar los
 * servicios de consultar
 *
 * @author DANIEL
 * @version 1.0 13/01/2021
 */
@Service
public class PaReprogramacionConsultarService extends TipoReferenciaConversion
        implements IPAReprogramacionConsultarService {

    /**
     * Inyeccion del SessionFacade del modulo PA
     */
    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Inyeccion del SessionFacade del modulo IP
     */
    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Override
    public GenericoDTO obtenerPaActUbiDesagregacionPorId(Long idDesagrega, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.consultarPaReprogramacionActUbiDesagregacion(idDesagrega, vigencia);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarIndicadorPDDReprogramacion(PaIndicadorDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        GenericoDTO listaPaIndicadorGenerica = sessionFacadePA.obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(
                peticion.getIdPlanDesarrollo(), peticion.getVigencia(), peticion.getCodigoEntidad());

        List<PaIndicadorDTO> listaPaIndicador = objectMapper.convertValue(listaPaIndicadorGenerica.getLstObjectsDTO(),
                typeReferenceListPaIndicadorDTO);

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaIndicador));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarActividadesAsociadasSeguimientoPorProyecto(Long idProyInv, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO aux = sessionFacadeBP.consutarTodosBpProyInvActividadPorIdProyInversion(idProyInv);
        GenericoDTO respuesta = new GenericoDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInv);
        if (proyecto.getIdPaProyInv() != null) {
            respuesta.setTotalEntidadALPonderacion(proyecto.getSumPond());
        }
        TypeReference<List<BpProyInvActividadDTO>> typeBpProyInvActividadDTO = new TypeReference<List<BpProyInvActividadDTO>>() {
        };
        List<BpProyInvActividadDTO> listaBpProyInvActividadDTO = objectMapper.convertValue(aux.getLstObjectsDTO(),
                typeBpProyInvActividadDTO);

        Float totalPonderacion = 0f;

        if (listaBpProyInvActividadDTO != null) {

            if (idPlanAperturaAnterior.equals(0L)) {
                List<PaActividadAsociadaDTO> listaPaActividadAsociadaDTO = new ArrayList<>();
                for (BpProyInvActividadDTO bpProyInvActividadDTO : listaBpProyInvActividadDTO) {

                    PaActividadAsociadaDTO paActividadAsociadaDTO = sessionFacadePA
                            .consultarPaActividadAsociadaPorIdActividad(bpProyInvActividadDTO.getIdActividad());
                    if (paActividadAsociadaDTO.getIdPaActividad() != null) {
                        totalPonderacion += paActividadAsociadaDTO.getPonderacion();
                        GenericoDTO listaUbicacionesGenerico = sessionFacadePA
                                .consultarTodosPaActUbicacionPorIdPaActividad(paActividadAsociadaDTO.getIdPaActividad());
                        List<PaActUbicacionDTO> listaUbicaciones = objectMapper.convertValue(
                                listaUbicacionesGenerico.getLstObjectsDTO(), typeReferenceListPaActUbicacionDTO);
                        listaUbicaciones.stream().forEach(ubi -> {
                            try {
                                paActividadAsociadaDTO.setSeguimiento(
                                        appCoreUtil.consultarRegistrosDeSeguimientoUbicacion(ubi.getIdPaUbicacion()));
                                paActividadAsociadaDTO.setSeguimientoPob(
                                        appCoreUtil.consultarRegistrosDeSeguimientoUbicacionPoblacion(ubi.getIdPaUbicacion()));
                            } catch (SpddExceptions e) {
                                e.printStackTrace();
                            }
                        });
                        paActividadAsociadaDTO.setDescripcion(bpProyInvActividadDTO.getDescripcion());
                        listaPaActividadAsociadaDTO.add(paActividadAsociadaDTO);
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
                            .consultarPaActividadAsociadaHisPorIdActividadYPlanApertura(bpProyInvActividadDTO.getIdActividad(), idPlanAperturaAnterior);
                    if (paActividadAsociadaDTO.getIdPaActividad() != null) {
                        totalPonderacion += paActividadAsociadaDTO.getPonderacion();
                        GenericoDTO listaUbicacionesGenerico = sessionFacadePA
                                .consultarTodosPaActUbicacionPorIdPaActividad(paActividadAsociadaDTO.getIdPaActividad());
                        List<PaActUbicacionDTO> listaUbicaciones = objectMapper.convertValue(
                                listaUbicacionesGenerico.getLstObjectsDTO(), typeReferenceListPaActUbicacionDTO);
                        listaUbicaciones.forEach(ubi -> {
                            try {
                                paActividadAsociadaDTO.setSeguimiento(
                                        appCoreUtil.consultarRegistrosDeSeguimientoUbicacion(ubi.getIdPaUbicacion()));
                            } catch (SpddExceptions e) {
                                e.printStackTrace();
                            }
                        });
                        paActividadAsociadaDTO.setDescripcion(bpProyInvActividadDTO.getDescripcion());
                        listaPaActividadAsociadaDTO.add(paActividadAsociadaDTO);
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
    public GenericoDTO consultarPaIndicadorFiltradoPorCampoReprogramacion(PaIndicadorDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.consultarTodosPaIndicadorfiltradosPorCampo(peticion);
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                peticion.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public GenericoDTO consultarSumatoriaDeMagnitudesDeIndicadorALPorIdPaIndicadorReprogramacion(
            PaIndicadorDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacionDTO = new ArrayList<>();

        if (peticion.getIdPlanLocal() != null && peticion.getVigencia() != null
                && peticion.getIdPaIndicador() != null) {
            PaIndicadorDTO paIndicadorDTO = sessionFacadePA.obtenerPaIndicadorPorId(peticion.getIdPaIndicador());
            PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanLocal());
            if (paIndicadorDTO != null && paIndicadorDTO.getIdPaIndicador() != null && pdlDTO != null
                    && pdlDTO.getIdPlanLocal() != null) {
                long yearInicio = Long.parseLong(pdlDTO.getYearInicio());
                long yearFinal = Long.parseLong(pdlDTO.getYearFinal());

                BigDecimal sumatoriaMaginitud;

                PaActUbiDesagregacionDTO paActUbiDesagregacionDTO;

                for (Long anio = yearInicio, i = 1L; anio <= yearFinal; anio++, i++) {
                    sumatoriaMaginitud = sessionFacadePA
                            .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionPorVigenciaOrigenYVigenciaYIdMetaProdInd(
                                    peticion.getVigencia(), anio, paIndicadorDTO.getIdMetaProdInd());

                    paActUbiDesagregacionDTO = new PaActUbiDesagregacionDTO();

                    paActUbiDesagregacionDTO.setVigencia(anio);
                    paActUbiDesagregacionDTO.setMagnitud(sumatoriaMaginitud);

                    listaPaActUbiDesagregacionDTO.add(paActUbiDesagregacionDTO);
                    spddLogger.mensajeLogger("Prueba" + i, NHSPDDConstantes.SEVERIDAD_INFO, PaReprogramacionConsultarService.class);
                }

                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                        peticion.getLenguaje(), null);

            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                        peticion.getLenguaje(), null);

            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(),
                    null);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbiDesagregacionDTO));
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
    public PaCronogramaProgramaDTO consultarTodosPaCronogramaProgramaPorIdTarea(Long idTarea, Long idPlanAperturaAnterior) throws SpddExceptions {
        PaCronogramaProgramaDTO respuesta = new PaCronogramaProgramaDTO();
        if (idPlanAperturaAnterior.equals(0L)) {
            PaTareaSegDTO paTareaSegDTO = new PaTareaSegDTO();
            GenericoDTO genericoTareaSegDTO;
            PaCronogramaTareaDTO paCronogramaTareaDTO = sessionFacadePA.consultarCronogramaTareaPorId(idTarea);
            if (paCronogramaTareaDTO != null && paCronogramaTareaDTO.getIdTarea() != null) {
                // Consultar PaTareaSeg por IdTarea
                paTareaSegDTO.setIdTarea(idTarea);
                sessionFacadePA.obtenerTodosPaTareaSegPorIdTarea(paTareaSegDTO.getIdTarea());

                BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                        .consultarProyInvPorId(paCronogramaTareaDTO.getIdProyectoInversion());
                PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
                Long yearInicio = new Long(pddDTO.getYearInicio());
                Long yearFinal = new Long(pddDTO.getYearFinal());
                StringBuilder valoresConcatenados;
                StringBuilder valoresConcatenadosEjecucion;
                String concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                float subTotal;
                float total = 0;

                for (Long i = yearInicio, iteracion = 1L; i <= yearFinal; i++, iteracion++) {
                    valoresConcatenados = new StringBuilder(String.format("%s", i));
                    valoresConcatenadosEjecucion = new StringBuilder(String.format("%s", i));
                    subTotal = 0;

                    GenericoDTO genericoPaCronogramaProgramaDTO = sessionFacadePA
                            .consultarTodosPaCronogramaProgramaPorIdTareaYVigencia(idTarea, i);

                    paTareaSegDTO.setIdTarea(idTarea);
                    paTareaSegDTO.setVigencia(i);

                    genericoTareaSegDTO = sessionFacadePA.obtenerTodosTareaSegPorIdTareaYVigencia(paTareaSegDTO);

                    List<PaCronogramaProgramaDTO> listaPaCronogramaProgramaDTO = objectMapper.convertValue(
                            genericoPaCronogramaProgramaDTO.getLstObjectsDTO(), typeReferenceListPaCronogramaProgramaDTO);

                    List<PaTareaSegDTO> listaPaTareaSegDTO = objectMapper
                            .convertValue(genericoTareaSegDTO.getLstObjectsDTO(), typeReferenceListPaTareaSegDTO);

                    /*
                     * Comparar si lo ejecutado es menor que lo programado
                     */
                    List<PaCronogramaProgramaDTO> listaPaCronogramaProgramaDTOTemp = compararCronogramaProgramaTareaSeg(
                            listaPaCronogramaProgramaDTO, listaPaTareaSegDTO);

                    for (PaCronogramaProgramaDTO paCronogramaProgramaDTOTemp : listaPaCronogramaProgramaDTOTemp) {

                        valoresConcatenados
                                .append(String.format("%s%s", concatenador, paCronogramaProgramaDTOTemp.getStringValor()));

                        subTotal += paCronogramaProgramaDTOTemp.getValor() != null
                                && paCronogramaProgramaDTOTemp.getValor() > 0 ? paCronogramaProgramaDTOTemp.getValor() : 0;
                    }

                    valoresConcatenadosEjecucion = armarCamposConcatenadosEjecucion(listaPaCronogramaProgramaDTO,
                            listaPaTareaSegDTO, valoresConcatenadosEjecucion);

                    valoresConcatenados.append(String.format("%s%s", concatenador,
                            appCoreUtil.formateadorDecimales(new BigDecimal(Float.toString(subTotal)))));

                    valoresConcatenadosEjecucion.append(String.format("%s%s", concatenador,
                            appCoreUtil.formateadorDecimales(new BigDecimal(Float.toString(subTotal)))));

                    total += subTotal;
                    if (listaPaCronogramaProgramaDTO != null) {
                        if (iteracion.equals(1L)) {
                            if (listaPaCronogramaProgramaDTO.isEmpty()) {
                                respuesta.setValoresVigencia1(null);
                                respuesta.setEjecucion1(null);
                            } else {
                                respuesta.setValoresVigencia1(valoresConcatenados.toString());
                                respuesta.setEjecucion1(valoresConcatenadosEjecucion.toString());
                            }
                        }

                        if (iteracion.equals(2L)) {
                            if (listaPaCronogramaProgramaDTO.isEmpty()) {
                                respuesta.setValoresVigencia2(null);
                                respuesta.setEjecucion2(null);
                            } else {
                                respuesta.setValoresVigencia2(valoresConcatenados.toString());
                                respuesta.setEjecucion2(valoresConcatenadosEjecucion.toString());
                            }
                        }

                        if (iteracion.equals(3L)) {
                            if (listaPaCronogramaProgramaDTO.isEmpty()) {
                                respuesta.setValoresVigencia3(null);
                                respuesta.setEjecucion3(null);
                            } else {
                                respuesta.setValoresVigencia3(valoresConcatenados.toString());
                                respuesta.setEjecucion3(valoresConcatenadosEjecucion.toString());
                            }
                        }

                        if (iteracion.equals(4L)) {
                            if (listaPaCronogramaProgramaDTO.isEmpty()) {
                                respuesta.setValoresVigencia4(null);
                                respuesta.setEjecucion4(null);
                            } else {
                                respuesta.setValoresVigencia4(valoresConcatenados.toString());
                                respuesta.setEjecucion4(valoresConcatenadosEjecucion.toString());
                            }
                        }

                        if (iteracion.equals(5L)) {
                            if (listaPaCronogramaProgramaDTO.isEmpty()) {
                                respuesta.setValoresVigencia5(null);
                                respuesta.setEjecucion5(null);
                            } else {
                                respuesta.setValoresVigencia5(valoresConcatenados.toString());
                                respuesta.setEjecucion5(valoresConcatenadosEjecucion.toString());
                            }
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
            PaTareaSegHisDTO paTareaSegDTO = new PaTareaSegHisDTO();
            GenericoDTO genericoTareaSegDTO;
            PaCronogramaTareaHisDTO paCronogramaTareaDTO = sessionFacadePA.consultarCronogramaTareaPorIdHis(idTarea, idPlanAperturaAnterior);
            if (paCronogramaTareaDTO != null && paCronogramaTareaDTO.getIdTarea() != null) {
                // Consultar PaTareaSeg por IdTarea
                paTareaSegDTO.setIdTarea(idTarea);

                BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                        .consultarProyInvPorId(paCronogramaTareaDTO.getIdProyectoInversion());
                PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
                Long yearInicio = new Long(pddDTO.getYearInicio());
                Long yearFinal = new Long(pddDTO.getYearFinal());
                StringBuilder valoresConcatenados;
                StringBuilder valoresConcatenadosEjecucion;
                String concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                float subTotal;
                float total = 0f;

                for (Long i = yearInicio, iteracion = 1L; i <= yearFinal; i++, iteracion++) {
                    valoresConcatenados = new StringBuilder(String.format("%s", i.toString()));
                    valoresConcatenadosEjecucion = new StringBuilder(String.format("%s", i.toString()));
                    subTotal = 0f;

                    GenericoDTO genericoPaCronogramaProgramaDTO = sessionFacadePA
                            .consultarTodosPaCronogramaProgramaPorIdTareaYVigenciaHis(idTarea, i, idPlanAperturaAnterior);

                    paTareaSegDTO.setIdTarea(idTarea);
                    paTareaSegDTO.setVigencia(i);
                    paTareaSegDTO.setIdPlanAperturaAnterior(idPlanAperturaAnterior);

                    genericoTareaSegDTO = sessionFacadePA.obtenerTodosTareaSegPorIdTareaYVigenciaHis(paTareaSegDTO);

                    List<PaCronogramaProgramaHisDTO> listaPaCronogramaProgramaDTO = objectMapper.convertValue(
                            genericoPaCronogramaProgramaDTO.getLstObjectsDTO(), typeReferenceListPaCronogramaProgramaHisDTO);

                    List<PaTareaSegHisDTO> listaPaTareaSegDTO = objectMapper
                            .convertValue(genericoTareaSegDTO.getLstObjectsDTO(), typeReferenceListPaTareaSegHisDTO);

                    /*
                     * Comparar si lo ejecutado es menor que lo programado
                     */
                    List<PaCronogramaProgramaHisDTO> listaPaCronogramaProgramaDTOTemp = compararCronogramaProgramaTareaSegHis(
                            listaPaCronogramaProgramaDTO, listaPaTareaSegDTO);

                    for (PaCronogramaProgramaHisDTO paCronogramaProgramaDTOTemp : listaPaCronogramaProgramaDTOTemp) {

                        valoresConcatenados
                                .append(String.format("%s%s", concatenador, paCronogramaProgramaDTOTemp.getStringValor()));

                        subTotal += paCronogramaProgramaDTOTemp.getValor() != null
                                && paCronogramaProgramaDTOTemp.getValor() > 0 ? paCronogramaProgramaDTOTemp.getValor() : 0;
                    }

                    valoresConcatenadosEjecucion = armarCamposConcatenadosEjecucionHis(listaPaCronogramaProgramaDTO,
                            listaPaTareaSegDTO, valoresConcatenadosEjecucion);

                    valoresConcatenados.append(String.format("%s%s", concatenador,
                            appCoreUtil.formateadorDecimales(new BigDecimal(Float.toString(subTotal)))));

                    valoresConcatenadosEjecucion.append(String.format("%s%s", concatenador,
                            appCoreUtil.formateadorDecimales(new BigDecimal(Float.toString(subTotal)))));

                    total += subTotal;

                    if (iteracion.equals(1L)) {
                        if (listaPaCronogramaProgramaDTO.isEmpty()) {
                            respuesta.setValoresVigencia1(null);
                            respuesta.setEjecucion1(null);
                        } else {
                            respuesta.setValoresVigencia1(valoresConcatenados.toString());
                            respuesta.setEjecucion1(valoresConcatenadosEjecucion.toString());
                        }
                    }

                    if (iteracion.equals(2L)) {
                        if (listaPaCronogramaProgramaDTO.isEmpty()) {
                            respuesta.setValoresVigencia2(null);
                            respuesta.setEjecucion2(null);
                        } else {
                            respuesta.setValoresVigencia2(valoresConcatenados.toString());
                            respuesta.setEjecucion2(valoresConcatenadosEjecucion.toString());
                        }
                    }

                    if (iteracion.equals(3L)) {
                        if (listaPaCronogramaProgramaDTO.isEmpty()) {
                            respuesta.setValoresVigencia3(null);
                            respuesta.setEjecucion3(null);
                        } else {
                            respuesta.setValoresVigencia3(valoresConcatenados.toString());
                            respuesta.setEjecucion3(valoresConcatenadosEjecucion.toString());
                        }
                    }

                    if (iteracion.equals(4L)) {
                        if (listaPaCronogramaProgramaDTO.isEmpty()) {
                            respuesta.setValoresVigencia4(null);
                            respuesta.setEjecucion4(null);
                        } else {
                            respuesta.setValoresVigencia4(valoresConcatenados.toString());
                            respuesta.setEjecucion4(valoresConcatenadosEjecucion.toString());
                        }
                    }

                    if (iteracion.equals(5L)) {
                        if (listaPaCronogramaProgramaDTO.isEmpty()) {
                            respuesta.setValoresVigencia5(null);
                            respuesta.setEjecucion5(null);
                        } else {
                            respuesta.setValoresVigencia5(valoresConcatenados.toString());
                            respuesta.setEjecucion5(valoresConcatenadosEjecucion.toString());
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

    /**
     * Método que permite comparar listas
     *
     * @param lstCronogramaPrograma Lista del cronograma programa a comparar
     * @param lstTareaSeg           lista de tareas a comparar
     * @return un lista con las comparaciones
     */
    private List<PaCronogramaProgramaDTO> compararCronogramaProgramaTareaSeg(
            List<PaCronogramaProgramaDTO> lstCronogramaPrograma, List<PaTareaSegDTO> lstTareaSeg) {

        List<PaCronogramaProgramaDTO> lstCronogramaProgramaTemp = new ArrayList<>();

        if (lstCronogramaPrograma != null && !lstCronogramaPrograma.isEmpty()) {
            if (lstTareaSeg == null || lstTareaSeg.isEmpty()) {
                lstCronogramaProgramaTemp = lstCronogramaPrograma;
            } else {
                for (PaCronogramaProgramaDTO paCronogramaProgramaDTO : lstCronogramaPrograma) {
                    for (PaTareaSegDTO paTareaSegDTO : lstTareaSeg) {
                        boolean cond1 = paCronogramaProgramaDTO.getIdTarea().equals(paTareaSegDTO.getIdTarea());
                        boolean cond2 = paCronogramaProgramaDTO.getVigencia().equals(paTareaSegDTO.getVigencia());
                        boolean cond3 = paCronogramaProgramaDTO.getMes().equals(paTareaSegDTO.getMes());
                        boolean cond = cond1 && cond2 && cond3;
                        if (cond) {
                            if (paTareaSegDTO.getEjecutado() == null || paCronogramaProgramaDTO.getValor() == null) {
                                paCronogramaProgramaDTO.setValor(-1F);
                                paCronogramaProgramaDTO.setStringValor("NA");
                            } else if (paTareaSegDTO.getEjecutado() < paCronogramaProgramaDTO.getValor()) {
                                String strValorEjecutado = appCoreUtil
                                        .formateadorDecimales(new BigDecimal(paTareaSegDTO.getEjecutado().toString()));

                                paCronogramaProgramaDTO.setValor(paTareaSegDTO.getEjecutado());
                                paCronogramaProgramaDTO.setStringValor(strValorEjecutado);
                            }
                        }
                    }
                    lstCronogramaProgramaTemp.add(paCronogramaProgramaDTO);
                }
            }
        }
        return lstCronogramaProgramaTemp;
    }

    /**
     * Método que permite comparar listas historicas
     *
     * @param lstCronogramaPrograma Lista del cronograma programa a comparar
     * @param lstTareaSeg           lista de tareas a comparar
     * @return un lista con las comparaciones
     */
    private List<PaCronogramaProgramaHisDTO> compararCronogramaProgramaTareaSegHis(
            List<PaCronogramaProgramaHisDTO> lstCronogramaPrograma, List<PaTareaSegHisDTO> lstTareaSeg) {

        List<PaCronogramaProgramaHisDTO> lstCronogramaProgramaTemp = new ArrayList<>();

        if (lstCronogramaPrograma != null && !lstCronogramaPrograma.isEmpty()) {
            if (lstTareaSeg == null || lstTareaSeg.isEmpty()) {
                lstCronogramaProgramaTemp = lstCronogramaPrograma;
            } else {
                for (PaCronogramaProgramaHisDTO paCronogramaProgramaDTO : lstCronogramaPrograma) {
                    for (PaTareaSegHisDTO paTareaSegDTO : lstTareaSeg) {
                        boolean cond1 = paCronogramaProgramaDTO.getIdTarea().equals(paTareaSegDTO.getIdTarea());
                        boolean cond2 = paCronogramaProgramaDTO.getVigencia().equals(paTareaSegDTO.getVigencia());
                        boolean cond3 = paCronogramaProgramaDTO.getMes().equals(paTareaSegDTO.getMes());
                        boolean cond = cond1 && cond2 && cond3;
                        if (cond && paTareaSegDTO.getEjecutado() < paCronogramaProgramaDTO.getValor()) {
                            String strValorEjecutado = appCoreUtil
                                    .formateadorDecimales(new BigDecimal(paTareaSegDTO.getEjecutado().toString()));

                            paCronogramaProgramaDTO.setValor(paTareaSegDTO.getEjecutado());
                            paCronogramaProgramaDTO.setStringValor(strValorEjecutado);
                        }
                    }
                    lstCronogramaProgramaTemp.add(paCronogramaProgramaDTO);
                }
            }
        }
        return lstCronogramaProgramaTemp;
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigencia(Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior)
            throws SpddExceptions {
        GenericoDTO respuesta;
        if (idPlanAperturaAnterior.equals(0L)) {
            respuesta = obtenerActividadesPorTarea(
                    sessionFacadePA.obtenerPonderacionDeTareasPorProyectoInversion(idProyInversion));
        } else {
            respuesta = obtenerActividadesPorTareaHis(
                    sessionFacadePA.obtenerPonderacionDeTareasPorProyectoInversionHis(idProyInversion, idPlanAperturaAnterior));
        }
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
        //Se verifica que el proyecto tenga ponderación desde Ubicación de la inversión
        PaProyInvAsociadoDTO paProyInvAsociadoDTO = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInversion);
        respuesta.setBooleanGeneral(paProyInvAsociadoDTO != null && paProyInvAsociadoDTO.getPonderacion() != null);
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasDesagregar(Long idProyInversion, Long vigencia, Long idTipoTarea,
                                                            Long idLsEstadoTarea) throws SpddExceptions {
        GenericoDTO respuesta = obtenerActividadesPorTarea(sessionFacadePA
                .obtenerPonderacionDeTareasDesagregar(idProyInversion, vigencia, idTipoTarea, idLsEstadoTarea));
        GenericoDTO resultado = obtenerFormatoDeCodigoTarea(respuesta);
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
     * Metodo que permite armar Campos Concatenados Ejecucion
     *
     * @param lstCronogramaPrograma        Lista del cronograma programa a comparar
     * @param lstTareaSeg                  lista de tareas a comparar
     * @param valoresConcatenadosEjecucion StringBuilder que contiene los valores concatenados
     * @return StringBuilder que contiene la construccion de los campos
     */
    private StringBuilder armarCamposConcatenadosEjecucion(List<PaCronogramaProgramaDTO> lstCronogramaPrograma,
                                                           List<PaTareaSegDTO> lstTareaSeg, StringBuilder valoresConcatenadosEjecucion) {

        boolean encontrado = false;

        if (lstCronogramaPrograma != null && !lstCronogramaPrograma.isEmpty()) {
            if (lstTareaSeg == null || lstTareaSeg.isEmpty()) {
                valoresConcatenadosEjecucion.append(String.format("%s%s", NHSPDDConstantes.CARACTER_PUNTOYCOMA, "1"));
                return valoresConcatenadosEjecucion;
            } else {
                for (PaCronogramaProgramaDTO paCronogramaProgramaDTO : lstCronogramaPrograma) {
                    encontrado = false;
                    for (PaTareaSegDTO paTareaSegDTO : lstTareaSeg) {
                        boolean cond1 = paCronogramaProgramaDTO.getIdTarea().equals(paTareaSegDTO.getIdTarea());
                        boolean cond2 = paCronogramaProgramaDTO.getVigencia().equals(paTareaSegDTO.getVigencia());
                        boolean cond3 = paCronogramaProgramaDTO.getMes().equals(paTareaSegDTO.getMes());
                        boolean cond = cond1 && cond2 && cond3;
                        if (cond) {
                            encontrado = true;
                            valoresConcatenadosEjecucion
                                    .append(String.format("%s%s", NHSPDDConstantes.CARACTER_PUNTOYCOMA, "0"));
                        }
                    }
                    if (!encontrado) {
                        valoresConcatenadosEjecucion
                                .append(String.format("%s%s", NHSPDDConstantes.CARACTER_PUNTOYCOMA, "1"));
                    }
                }
                return valoresConcatenadosEjecucion;
            }
        } else {
            return valoresConcatenadosEjecucion;
        }
    }

    /**
     * Metodo que permite armar Campos Concatenados Ejecucion His
     *
     * @param lstCronogramaPrograma        Lista del cronograma programa a comparar
     * @param lstTareaSeg                  lista de tareas a comparar
     * @param valoresConcatenadosEjecucion StringBuilder que contiene los valores concatenados
     * @return StringBuilder que contiene la construccion de los campos
     */
    private StringBuilder armarCamposConcatenadosEjecucionHis(List<PaCronogramaProgramaHisDTO> lstCronogramaPrograma,
                                                              List<PaTareaSegHisDTO> lstTareaSeg, StringBuilder valoresConcatenadosEjecucion) {

        boolean encontrado;

        if (lstCronogramaPrograma != null && !lstCronogramaPrograma.isEmpty()) {
            if (lstTareaSeg == null || lstTareaSeg.isEmpty()) {
                valoresConcatenadosEjecucion.append(String.format("%s%s", NHSPDDConstantes.CARACTER_PUNTOYCOMA, "1"));
                return valoresConcatenadosEjecucion;
            } else {
                for (PaCronogramaProgramaHisDTO paCronogramaProgramaDTO : lstCronogramaPrograma) {
                    encontrado = false;
                    for (PaTareaSegHisDTO paTareaSegDTO : lstTareaSeg) {
                        boolean cond1 = paCronogramaProgramaDTO.getIdTarea().equals(paTareaSegDTO.getIdTarea());
                        boolean cond2 = paCronogramaProgramaDTO.getVigencia().equals(paTareaSegDTO.getVigencia());
                        boolean cond3 = paCronogramaProgramaDTO.getMes().equals(paTareaSegDTO.getMes());
                        boolean cond = cond1 && cond2 && cond3;
                        if (cond) {
                            encontrado = true;
                            valoresConcatenadosEjecucion
                                    .append(String.format("%s%s", NHSPDDConstantes.CARACTER_PUNTOYCOMA, "0"));
                        }
                    }
                    if (!encontrado) {
                        valoresConcatenadosEjecucion
                                .append(String.format("%s%s", NHSPDDConstantes.CARACTER_PUNTOYCOMA, "1"));
                    }
                }
                return valoresConcatenadosEjecucion;
            }
        } else {
            return valoresConcatenadosEjecucion;
        }
    }

    /**
     * Metodo para obtener las actividades relacionadas a una cronograma tarea
     *
     * @param genericoDto objeto de tipo GenericoDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    private GenericoDTO obtenerActividadesPorTarea(GenericoDTO genericoDto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        TypeReference<List<PaCronogramaTareaDTO>> typeCronogramaTarea = new TypeReference<List<PaCronogramaTareaDTO>>() {
        };
        List<PaCronogramaTareaDTO> listaCronogramaTarea = objectMapper.convertValue(genericoDto.getLstObjectsDTO(),
                typeCronogramaTarea);
        for (PaCronogramaTareaDTO cronogramaTarea : listaCronogramaTarea) {
            List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto = sessionFacadePA
                    .consultarCronogramaTareaActividadPorTarea(cronogramaTarea.getIdTarea());
            // Consultar si la tarea tiene ejecución
            PaTareaSegDTO paTareaSegDTO = new PaTareaSegDTO();
            paTareaSegDTO.setIdTarea(cronogramaTarea.getIdTarea());
            GenericoDTO genericoTareaSegDTO = sessionFacadePA
                    .obtenerTodosPaTareaSegPorIdTarea(paTareaSegDTO.getIdTarea());
            if (genericoTareaSegDTO != null && !genericoTareaSegDTO.getLstObjectsDTO().isEmpty()) {
                List<PaTareaSegDTO> lista = objectMapper.convertValue(genericoTareaSegDTO.getLstObjectsDTO(), typeReferenceListPaTareaSegDTO);
                if (lista.stream().anyMatch(p -> p.getEjecutado() != null)) {
                    cronogramaTarea.setTieneEjecucion(1L);
                }
            } else {
                cronogramaTarea.setTieneEjecucion(0L);
            }
            cronogramaTarea.setDescripcionActividad(obtenerDescripcionActividad(listaPaCronogramaTareaActDto));
            cronogramaTarea.setIdActividad(obtenerIdActividad(listaPaCronogramaTareaActDto));
            cronogramaTarea.setIdActividadesTarea(obtenerIdActividadesCronograma(listaPaCronogramaTareaActDto));
            cronogramaTarea
                    .setDescripcionCompletaActividad(obtenerDescripcionCompletaActividad(listaPaCronogramaTareaActDto));
            cronogramaTarea.setTieneProgramacion(
                    !sessionFacadePA.consultarTodosPaCronogramaProgramaPorIdTarea(cronogramaTarea.getIdTarea()).getLstObjectsDTO().isEmpty());

        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaCronogramaTarea));
        return respuesta;
    }

    /**
     * Metodo para obtener las actividades relacionadas a una cronograma tarea
     *
     * @param genericoDto objeto de tipo GenericoDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    private GenericoDTO obtenerActividadesPorTareaHis(GenericoDTO genericoDto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        TypeReference<List<PaCronogramaTareaHisDTO>> typeCronogramaTarea = new TypeReference<List<PaCronogramaTareaHisDTO>>() {
        };
        List<PaCronogramaTareaHisDTO> listaCronogramaTarea = objectMapper.convertValue(genericoDto.getLstObjectsDTO(),
                typeCronogramaTarea);
        for (PaCronogramaTareaHisDTO cronogramaTarea : listaCronogramaTarea) {
            List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto = sessionFacadePA
                    .consultarCronogramaTareaActividadPorTarea(cronogramaTarea.getIdTarea());
            cronogramaTarea.setDescripcionActividad(obtenerDescripcionActividad(listaPaCronogramaTareaActDto));
            cronogramaTarea.setIdActividad(obtenerIdActividad(listaPaCronogramaTareaActDto));
            cronogramaTarea.setIdActividadesTarea(obtenerIdActividadesCronograma(listaPaCronogramaTareaActDto));
            cronogramaTarea
                    .setDescripcionCompletaActividad(obtenerDescripcionCompletaActividad(listaPaCronogramaTareaActDto));
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaCronogramaTarea));

        return respuesta;
    }

    /**
     * Metodo que permite obtener los id de las actividades del cronograma
     *
     * @param listaPaCronogramaTareaActDto Lista que contiene el cronograma de tareas y actrividades
     * @return String que contiene la respuesta esperada
     */
    private String obtenerIdActividadesCronograma(List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto) {

        StringBuilder respuesta = new StringBuilder();
        for (PaCronogramaTareaActividadDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            if (respuesta.toString().equals(""))
                respuesta = new StringBuilder(paCronogramaTareaActDto.getIdActividad().toString());
            else
                respuesta.append(";").append(paCronogramaTareaActDto.getIdActividad());
        }
        return respuesta.toString();
    }

    /**
     * Metodo para obtener todas las descripciones de actividad relacionadas a un
     * cronograma tarea
     *
     * @param listaPaCronogramaTareaActDto Lista que contiene el cronograma de tareas y actrividades
     * @return String que contiene la respuesta esperada
     */
    private String obtenerDescripcionActividad(List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto) {
        StringBuilder respuesta = new StringBuilder();
        for (PaCronogramaTareaActividadDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            if (respuesta.toString().equals(""))
                respuesta = new StringBuilder(paCronogramaTareaActDto.getDescripcionActividad());
            else
                respuesta.append(";").append(paCronogramaTareaActDto.getDescripcionActividad());
        }
        return respuesta.toString();
    }

    private String obtenerDescripcionCompletaActividad(
            List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto) {
        StringBuilder respuesta = new StringBuilder();
        for (PaCronogramaTareaActividadDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            if (respuesta.toString().equals(""))
                respuesta = new StringBuilder(paCronogramaTareaActDto.getCodigo() + " "
                        + paCronogramaTareaActDto.getProcesoActividad() + " "
                        + paCronogramaTareaActDto.getMagnitudActividad() + " "
                        + paCronogramaTareaActDto.getStringLsUnidadMedidaActividad() + " "
                        + paCronogramaTareaActDto.getDescripcionActividad());
            else
                respuesta.append("\n").append(paCronogramaTareaActDto.getCodigo()).append(" ").append(paCronogramaTareaActDto.getProcesoActividad())
                        .append(" ").append(paCronogramaTareaActDto.getMagnitudActividad())
                        .append(" ").append(paCronogramaTareaActDto.getStringLsUnidadMedidaActividad())
                        .append(" ").append(paCronogramaTareaActDto.getDescripcionActividad());
        }
        return respuesta.toString();
    }

    /**
     * Metodo que permite obtener el id de la actividad
     *
     * @param listaPaCronogramaTareaActDto Lista que contiene el cronograma de tareas y actrividades
     * @return String que contiene la respuesta esperada
     */
    private Long obtenerIdActividad(List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto) {
        Long id = null;
        for (PaCronogramaTareaActividadDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            id = paCronogramaTareaActDto.getIdActividad();
        }
        return id;
    }

    /**
     * Metodo que permite obtener Formato De Codigo Tarea
     *
     * @param genericoDTO objeto de tipo GenericoDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    private GenericoDTO obtenerFormatoDeCodigoTarea(GenericoDTO genericoDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaDTO> listaCronograma = objectMapper.convertValue(genericoDTO.getLstObjectsDTO(),
                typeReferenceListPaCronogramaTareaDTO);
        for (PaCronogramaTareaDTO dto : listaCronograma) {
            String concatenador = "";
            StringBuilder builder = new StringBuilder("");
            PaCronogramaTareaDTO aux = dto;
            while (aux.getIdTareaPadre() != null) {
                builder.append(String.format("%s%s", concatenador, aux.getCodigoTarea().toString()));
                aux = sessionFacadePA.consultarCronogramaTareaPorId(aux.getIdTareaPadre());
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
    public GenericoDTO consultarTareaPorTareaPadre(Long idTareaPadre, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta;
        if (idPlanAperturaAnterior.equals(0L)) {
            respuesta = obtenerActividadesPorTarea(sessionFacadePA.consultarTareaPorTareaPadre(idTareaPadre));
        } else {
            respuesta = obtenerActividadesPorTareaHis(sessionFacadePA.consultarTareaPorTareaPadreHis(idTareaPadre, idPlanAperturaAnterior));
        }
        if (respuesta.getLstObjectsDTO() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION,
                    PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION,
                    PaqueteMensajeEnum.ERRORES, null));
        }
        return respuesta;
    }

    @Override
    public PaActUbiDesagregacionDTO obtenerTotalRecursosDistribuidoReservas(Long idProyInversion, Long vigencia)
            throws SpddExceptions {
        PaActUbiDesagregacionDTO respuesta = new PaActUbiDesagregacionDTO();
        GenericoDTO listaPaActUbiDesagregaAnuaGenerica = sessionFacadePA
                .obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversionYVigencia(idProyInversion, vigencia);
        List<PaActUbiDesagregaAnuaDTO> listaPaActUbiDesagregaAnua = objectMapper.convertValue(
                listaPaActUbiDesagregaAnuaGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregaAnuaDTO);
        GenericoDTO listaPaActUbiDesagregacionGenerica;
        List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion;
        respuesta.setTotalProyecto(new BigDecimal("0"));
        for (PaActUbiDesagregaAnuaDTO paActUbiDesagregaAnuaDTO : listaPaActUbiDesagregaAnua) {
            listaPaActUbiDesagregacionGenerica = sessionFacadePA
                    .obtenerTodosPaActUbiDesagregacionPorIdDesagrega(paActUbiDesagregaAnuaDTO.getIdDesagrega());
            listaPaActUbiDesagregacion = objectMapper.convertValue(
                    listaPaActUbiDesagregacionGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregacionDTO);
            for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
                if (paActUbiDesagregacionDTO.getRecursos() != null && paActUbiDesagregaAnuaDTO.getVigencia()
                        .compareTo(paActUbiDesagregacionDTO.getVigencia()) != 0)
                    respuesta
                            .setTotalProyecto(respuesta.getTotalProyecto().add(paActUbiDesagregacionDTO.getRecursos()));
            }
            respuesta.setTotalProyectoString(String.valueOf(respuesta.getTotalProyecto()));
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

}
