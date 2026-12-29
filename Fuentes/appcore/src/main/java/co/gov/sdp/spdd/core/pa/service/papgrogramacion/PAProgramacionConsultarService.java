package co.gov.sdp.spdd.core.pa.service.papgrogramacion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.service.ippot.IPPotConsultarService;
import co.gov.sdp.spdd.core.iservice.administracion.IUsuarioAdmnistracionConsultar;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionConsultarService;
import co.gov.sdp.spdd.core.pa.service.seguimiento.PASeguimientoConsultarService;
import co.gov.sdp.spdd.core.reports.ReportsComponent;
import co.gov.sdp.spdd.data.mapper.PaInconsistenciaMapper;
import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.afs.Entidad;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.pa.IPaInconsistencia;
import co.gov.sdp.spdd.data.model.pa.PaInconsistencia;
import co.gov.sdp.spdd.data.model.view.VistaDatosUbicacion;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import oracle.jdbc.OracleTypes;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * Clase contiene los metodos y servicio para la consulta de Programacion PA
 *
 * @author Nicolas Zuluaga
 * @version 1.0 13/08/2020
 */
@Service
public class PAProgramacionConsultarService extends TipoReferenciaConversion implements IPAProgramacionConsultarService {

    /**
     * Inyeccion del SessionFacade del modulo PA
     */
    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    /**
     * Inyeccion del SessionFacade del modulo BP
     */
    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    /**
     * Inyeccion del SessionFacade del modulo IP
     */
    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    IUsuarioAdmnistracionConsultar usuarioAdmnistracionConsultar;

    @Autowired
    IPPotConsultarService potConsultarService;
    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    HttpServletRequest request;

    @Autowired
    ReportsComponent reportesComponent;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AppCoreUtil appCoreUtil;

    private List<PddMetaProductoDTO> listaMetasProductoDTOParaPdd;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    PaInconsistenciaMapper paInconsistenciaMapper;

    @Override
    public GenericoDTO consultarTodosPaActUbiDesagregacionPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        PaActUbicacionDTO paActUbicacionDTO = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(idPaUbicacion);

        ArrayList<PaActUbiDesagregacionDTO> lista = new ArrayList<>();

        if (paActUbicacionDTO != null) {
            respuesta = sessionFacadePA.consultarTodosPaActUbiDesagregacionPorIdPaUbicacion(idPaUbicacion);
            TypeReference<List<PaActUbiDesagregacionDTO>> typePaActUbiDesagregacionDTO = new TypeReference<List<PaActUbiDesagregacionDTO>>() {
            };
            List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacionDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typePaActUbiDesagregacionDTO);
            if (!listaPaActUbiDesagregacionDTO.isEmpty()) {
                lista.add(listaPaActUbiDesagregacionDTO.get(0));
                for (int i = 1; i < listaPaActUbiDesagregacionDTO.size(); i++) {
                    for (int j = 0; j < lista.size(); j++) {
                        if (Objects.equals(lista.get(j).getVigencia(), listaPaActUbiDesagregacionDTO.get(i).getVigencia())) {
                            lista.get(j).setMagnitud(lista.get(j).getMagnitud().add(listaPaActUbiDesagregacionDTO.get(i).getMagnitud()));
                            lista.get(j).setRecursos(lista.get(j).getRecursos().add(listaPaActUbiDesagregacionDTO.get(i).getRecursos()));
                            break;
                        } else if (j == lista.size() - 1) {
                            lista.add(listaPaActUbiDesagregacionDTO.get(i));
                        }
                    }
                }
            }
            respuesta.setLstObjectsDTO(new ArrayList<>(lista));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerGrupoEtarioPorIdUbicacion(PaActUbiEtarioDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        if (peticion.getIdPaUbicacion() == null || peticion.getIdPaActividad() == null || peticion.getIdPaUbicacion() == 0 || peticion.getIdPaActividad() == 0) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }

        if (peticion.getIdPlanAperturaAnterior().equals(0L)) {
            List<PaActUbiEtarioDTO> gruposEtarios = sessionFacadePA.obtenerGrupoEtarioPorIdUbicacionYIdPaActividad(peticion.getIdPaUbicacion(), peticion.getIdPaActividad());

            PaActUbicacionDTO aux = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(peticion.getIdPaUbicacion());
            for (PaActUbiEtarioDTO item : gruposEtarios) {

                item.setMagnitudActividad(sessionFacadePA.obtenerTotalPorActividadYGrupoEtario(aux.getIdPaActividad(), item.getIdPoblacion()));

            }
            respuesta.setLstObjectsDTO(new ArrayList<>(gruposEtarios));
        } else {
            List<PaActUbiEtarioHisDTO> gruposEtarios = sessionFacadePA.obtenerGrupoEtarioPorIdUbicacionYIdPaActividadHis(peticion.getIdPaUbicacion(), peticion.getIdPaActividad(), peticion.getIdPlanAperturaAnterior());

            PaActUbicacionHisDTO aux = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacionHis(peticion.getIdPaUbicacion(), peticion.getIdPlanAperturaAnterior());
            for (PaActUbiEtarioHisDTO item : gruposEtarios) {

                item.setMagnitudActividad(sessionFacadePA.obtenerTotalPorActividadYGrupoEtarioHis(aux.getIdPaActividad(), item.getIdPoblacion(), peticion.getIdPlanAperturaAnterior()));

            }
            respuesta.setLstObjectsDTO(new ArrayList<>(gruposEtarios));
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerAnualizacionPoblacionPorUbicacion(PaActUbiEtarioAnualDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        if (peticion.getIdPaUbicacion() == null || peticion.getIdPaUbicacion() == 0) {

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }

        List<PaActUbiEtarioAnualDTO> listaAnualizacionesPoblacion = sessionFacadePA.obtenerAnualizacionPoblacionPorUbicacion(peticion.getIdPaUbicacion());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaAnualizacionesPoblacion));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerAnualidadGrupoPorUbicacion(PaActUbiEtGrAnualDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        if (peticion.getIdPaUbicacion() == null || peticion.getIdPaUbicacion() == 0) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }

        List<PaActUbiEtGrAnualDTO> datos = sessionFacadePA.obtenerAnualidadGrupoPorUbicacion(peticion.getIdPaUbicacion());
        for (PaActUbiEtGrAnualDTO item : datos) {
            ArgumentoListaSimpleDTO argumento = sessionFacadeAFS.consultarArgumentoListaSimplePorId(item.getIdLsGrupo());
            if (argumento != null) {
                item.setArgumentoLsGrupo(argumento.getArgumento());
                item.setResultadoLsGrupo(argumento.getResultado());

            }
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(datos));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvActividadPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consutarTodosBpProyInvActividadPorIdProyInversionVigentes(idProyInversion);

        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_BP_PROY_INV_ACTIVIDAD_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_BP_PROY_INV_ACTIVIDAD_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvActividadPorIdProyInversionAsociadasPA(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvActividadPorIdProyInversionAsociadasPA(idProyInversion);

        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_BP_PROY_INV_ACTIVIDAD_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_BP_PROY_INV_ACTIVIDAD_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPaActividadAsociadaPorIdProyInversion(Long idProyInversion, Long idPlanAperturaAnterior) throws SpddExceptions {
        List<PaActividadAsociadaDTO> listaPaActividadAsociadaDTO = new ArrayList<>();
        List<PaActividadAsociadaHisDTO> listaPaActividadAsociadaHisDTO = new ArrayList<>();
        GenericoDTO aux = sessionFacadeBP.consutarTodosBpProyInvActividadPorIdProyInversion(idProyInversion);
        GenericoDTO respuesta = new GenericoDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInversion);
        if (proyecto.getIdPaProyInv() != null) {
            respuesta.setTotalEntidadALPonderacion(proyecto.getSumPond());
        }
        TypeReference<List<BpProyInvActividadDTO>> typeBpProyInvActividadDTO = new TypeReference<List<BpProyInvActividadDTO>>() {
        };
        List<BpProyInvActividadDTO> listaBpProyInvActividadDTO = objectMapper.convertValue(aux.getLstObjectsDTO(), typeBpProyInvActividadDTO);

        Float totalPonderacion = 0f;

        if (listaBpProyInvActividadDTO != null) {

            if (idPlanAperturaAnterior.equals(0L)) {
                for (BpProyInvActividadDTO bpProyInvActividadDTO : listaBpProyInvActividadDTO) {

                    PaActividadAsociadaDTO paActividadAsociadaDTO = sessionFacadePA.consultarPaActividadAsociadaPorIdActividad(bpProyInvActividadDTO.getIdActividad());
                    if (paActividadAsociadaDTO.getIdPaActividad() != null) {
                        totalPonderacion += paActividadAsociadaDTO.getPonderacion();
                        paActividadAsociadaDTO.setDescripcion(bpProyInvActividadDTO.getDescripcion());
                        listaPaActividadAsociadaDTO.add(paActividadAsociadaDTO);
                    }
                }
                if (!listaPaActividadAsociadaDTO.isEmpty()) {
                    respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActividadAsociadaDTO));
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
                } else {

                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
                }
            } else {
                for (BpProyInvActividadDTO bpProyInvActividadDTO : listaBpProyInvActividadDTO) {

                    PaActividadAsociadaHisDTO paActividadAsociadaHisDTO = sessionFacadePA.consultarPaActividadAsociadaHisPorIdActividadYPlanApertura(bpProyInvActividadDTO.getIdActividad(), idPlanAperturaAnterior);
                    if (paActividadAsociadaHisDTO.getIdPaActividad() != null) {
                        totalPonderacion += paActividadAsociadaHisDTO.getPonderacion();
                        paActividadAsociadaHisDTO.setDescripcion(bpProyInvActividadDTO.getDescripcion());
                        listaPaActividadAsociadaHisDTO.add(paActividadAsociadaHisDTO);
                    }
                }
                if (!listaPaActividadAsociadaHisDTO.isEmpty()) {
                    respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActividadAsociadaHisDTO));
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
                } else {

                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
                }
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_BP_PROY_INV_ACTIVIDAD_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        respuesta.setTotalEntidadALPonderacion(totalPonderacion.doubleValue());

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPaActUbicacionPorIdPaActividad(Long idPaActividad, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta;
        if (idPlanAperturaAnterior.equals(0L)) {
            respuesta = sessionFacadePA.consultarTodosPaActUbicacionPorIdPaActividad(idPaActividad);
            if (respuesta != null) {
                TypeReference<List<PaActUbicacionDTO>> typePaActividadAsociadaDTO = new TypeReference<List<PaActUbicacionDTO>>() {
                };
                List<PaActUbicacionDTO> listaPaActUbicacionDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typePaActividadAsociadaDTO);

                if (listaPaActUbicacionDTO != null && !listaPaActUbicacionDTO.isEmpty()) {
                    listaPaActUbicacionDTO.forEach(ubicacion -> {
                        try {
                            PddMetaProductoDTO metaProductoDTO = sessionFacadeIP.consultarPddMetaProductoPorId(ubicacion.getIdMetaPlan());
                            String concatenaMeta = metaProductoDTO.getIdMetaProducto() + " " + metaProductoDTO.getNombreVerbo() + " " + metaProductoDTO.getMagnitud() + " " + metaProductoDTO.getNombreUnidadMedida() + " " + metaProductoDTO.getComplemento();
                            ubicacion.setMetaPlanComp(concatenaMeta);
                            GenericoDTO respuestaVista = sessionFacadePA.consultarVistaUbicacion(ubicacion.getIdPaUbicacion());
                            TypeReference<List<VistaDatosUbicacion>> typeVistaUbicacion = new TypeReference<List<VistaDatosUbicacion>>() {
                            };
                            List<VistaDatosUbicacion> vistaDatosUbicacion = objectMapper.convertValue(respuestaVista.getLstObjectsDTO(), typeVistaUbicacion);
                            if (vistaDatosUbicacion != null && !vistaDatosUbicacion.isEmpty()) {
                                ubicacion.setStrNivelGeografico(vistaDatosUbicacion.get(0).getNivelGeografico());
                                String uprUpz = vistaDatosUbicacion.get(0).getUpr() != null ? vistaDatosUbicacion.get(0).getUpr() : vistaDatosUbicacion.get(0).getUpz();
                                ubicacion.setUpzUpr(uprUpz);
                            } else {
                                ubicacion.setStrNivelGeografico(NHSPDDConstantes.VALUE_SIN_DATOS);
                            }
                        } catch (SpddExceptions spddExceptions) {
                            spddExceptions.printStackTrace();
                        }
                    });
                }

                assert listaPaActUbicacionDTO != null;
                respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbicacionDTO));
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBICACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            } else {
                respuesta = new GenericoDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBICACION_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta = sessionFacadePA.consultarTodosPaActUbicacionPorIdPaActividadHis(idPaActividad, idPlanAperturaAnterior);
            if (respuesta != null) {
                TypeReference<List<PaActUbicacionHisDTO>> typePaActividadAsociadaDTO = new TypeReference<List<PaActUbicacionHisDTO>>() {
                };
                List<PaActUbicacionHisDTO> listaPaActUbicacionDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typePaActividadAsociadaDTO);

                if (listaPaActUbicacionDTO != null && !listaPaActUbicacionDTO.isEmpty()) {
                    listaPaActUbicacionDTO.forEach(ubicacion -> {
                        try {
                            PddMetaProductoDTO metaProductoDTO = sessionFacadeIP.consultarPddMetaProductoPorId(ubicacion.getIdMetaPlan());
                            String concatenaMeta = metaProductoDTO.getIdMetaProducto() + " " + metaProductoDTO.getNombreVerbo() + " " + metaProductoDTO.getMagnitud() + " " + metaProductoDTO.getNombreUnidadMedida() + " " + metaProductoDTO.getComplemento();
                            ubicacion.setMetaPlanComp(concatenaMeta);
                            GenericoDTO respuestaVista = sessionFacadePA.consultarVistaUbicacion(ubicacion.getIdPaUbicacion());
                            TypeReference<List<VistaDatosUbicacion>> typeVistaUbicacion = new TypeReference<List<VistaDatosUbicacion>>() {
                            };
                            List<VistaDatosUbicacion> vistaDatosUbicacion = objectMapper.convertValue(respuestaVista.getLstObjectsDTO(), typeVistaUbicacion);
                            if (vistaDatosUbicacion != null && !vistaDatosUbicacion.isEmpty()) {
                                ubicacion.setStrNivelGeografico(vistaDatosUbicacion.get(0).getNivelGeografico());
                                String uprUpz = vistaDatosUbicacion.get(0).getUpr() != null ? vistaDatosUbicacion.get(0).getUpr() : vistaDatosUbicacion.get(0).getUpz();
                                ubicacion.setUpzUpr(uprUpz);
                            } else {
                                ubicacion.setStrNivelGeografico(NHSPDDConstantes.VALUE_SIN_DATOS);
                            }
                        } catch (SpddExceptions spddExceptions) {
                            spddExceptions.printStackTrace();
                        }
                    });
                }

                assert listaPaActUbicacionDTO != null;
                respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbicacionDTO));
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBICACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            } else {
                respuesta = new GenericoDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBICACION_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            }
        }

        return respuesta;
    }

    @Override
    public PaActividadAsociadaDTO consultarPaActividadAsociadaInfoGeneralPorIdPaActividadYIdProyInversion(PaActividadAsociadaDTO peticion) throws SpddExceptions {
        Double sumPonde;

        PaActividadAsociadaDTO respuesta = sessionFacadePA.consultarPaActividadAsociadaPorIdPaActividad(peticion.getIdPaActividad());

        if (respuesta != null) {
            BpProyInvActividadDTO bpProyInvActividad = sessionFacadeBP.consultarBpProyInvActividadPorIdActividad(respuesta.getIdActividad());

            if (bpProyInvActividad != null) {
                respuesta.setConsecutivo(bpProyInvActividad.getConsecutivo());
                respuesta.setDescripcion(bpProyInvActividad.getDescripcion());
                respuesta.setMagnitud(bpProyInvActividad.getMagnitud());
            }
            sumPonde = setSumaPonderadoActividadesAsociadas(peticion.getIdProyInversion());
            if (sumPonde < 100) {
                respuesta.setSumPonderacion(sumPonde);
                PaProyInvAsociadoDTO paProyInvAsociado = sessionFacadePA.validarPaProyInvAsociadoPorVersionVigenciaYCodigo(peticion.getCodigoProyInversion(), peticion.getVersion());
                if (paProyInvAsociado.getIdPaProyInv() != null) {
                    paProyInvAsociado.setSumPond(sumPonde);
                    sessionFacadePA.guardarPaProyInvAsociado(paProyInvAsociado);
                } else {
                    EntidadDTO entidadDTO = sessionFacadeAFS.consultarEntidad(peticion.getCodigoEntidad());
                    if (entidadDTO.getCodigoEntidad() != null) {

                        if (entidadDTO.getStringClasificacion().equals("AL")) {
                            PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlan());
                            if (pdl.getIdPlanLocal() != null) {
                                paProyInvAsociado = new PaProyInvAsociadoDTO(peticion.getVersion(), null, peticion.getVigencia(), peticion.getCodigoProyInversion(), peticion.getIdProyInversion(), sumPonde, peticion.getCodigoEntidad(), peticion.getIdPlan(), null);
                                sessionFacadePA.guardarPaProyInvAsociado(paProyInvAsociado);
                            } else {
                                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIAR_PLAN_LOCAL_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
                            }
                        } else {
                            PddDTO pdd = sessionFacadeAFS.consultarPddPorId(peticion.getIdPlan());
                            if (pdd.getIdPlanDesarrollo() != null) {
                                paProyInvAsociado = new PaProyInvAsociadoDTO(peticion.getVersion(), null, peticion.getVigencia(), peticion.getCodigoProyInversion(), peticion.getIdProyInversion(), sumPonde, peticion.getCodigoEntidad(), null, peticion.getIdPlan());
                                sessionFacadePA.guardarPaProyInvAsociado(paProyInvAsociado);
                            } else {
                                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIAR_PLAN_DESARROLLO_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
                            }
                        }
                    }
                }
            }
            // Se agrega la parte de alcaldia local
            if (respuesta.getIdProyInvInd() != null) {
                BpProyInvMpIndDTO bpProyInvMpInd = sessionFacadeBP.consultarBpProyInvMpIndPorId(respuesta.getIdProyInvInd());
                if (bpProyInvMpInd.getIdProyInvInd() != null) {
                    PddMpIndicadorDTO mpIndicador = sessionFacadeIP.obtenerIndicadorMp(bpProyInvMpInd.getIdMetaProdInd());
                    if (mpIndicador.getIdMetaProdInd() != null) {
                        PddIndicadorDTO indicador = sessionFacadeIP.consultarPddIndicadorPorId(mpIndicador.getIdIndicador());
                        if (indicador.getIdIndicador() != null) {
                            respuesta.setIndicadorAL(indicador.getCodIndicador());
                            respuesta.setStringIndicadorAL(indicador.getNombre());
                        }
                    }
                }
            }
            // Se agrega lo relacionado con la linea de inversion
            if (respuesta.getIdProyLinea() != null) {
                BpProyInvLineaDTO bpProyInvLinea = sessionFacadeBP.consultarBpProyInvLineaPorId(respuesta.getIdProyLinea());
                if (bpProyInvLinea.getIdProyLinea() != null) {
                    LineaDeInversionDTO lineaDeInversion = sessionFacadeAFS.consultarLineaDeInversionPorId(bpProyInvLinea.getIdLineaInversion());
                    if (lineaDeInversion.getIdLineaInversion() != null) {
                        respuesta.setDescripcionLineaInv(lineaDeInversion.getDescripcion());
                        respuesta.setIdLsSectorLineaInversion(lineaDeInversion.getIdLsSector());
                        respuesta.setResultadoLsSectorLineaInversion(lineaDeInversion.getNombreSector());
                        respuesta.setConceptoLineaInversion(lineaDeInversion.getConcepto());
                    }
                }
            }

            if (respuesta.getIdProyPmr() != null) {
                BpProyInvPmrDTO bpProyInvPmr = sessionFacadeBP.consultarBpProyInvPmrPorId(respuesta.getIdProyPmr());
                if (bpProyInvPmr.getIdProyPmr() != null) {
                    PddMRIndicadorDTO pddMRIndicador = sessionFacadeIP.obtenerPddMRIndicadorPorId(bpProyInvPmr.getIdIndMr());
                    if (pddMRIndicador.getIdIndProxy() != null) {
                        PddIndicadorDTO pddIndicador = sessionFacadeIP.consultarPddIndicadorPorId(pddMRIndicador.getIdIndicador());
                        if (pddIndicador.getIdIndicador() != null) {
                            respuesta.setCodIndicadorPMR(pddIndicador.getCodIndicador());
                            respuesta.setNombreIndicadorPMR(pddIndicador.getNombre());

                        }
                    }
                }
            }
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

        } else {
            respuesta = new PaActividadAsociadaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    /**
     * Metodo que permite setear una Suma del Ponderado de Actividades Asociadas
     *
     * @param idProyInversion Long que contiene el id del proyecto inversion para filtrar la consulta
     * @return Double que contiene el seteo requerido
     * @throws SpddExceptions excepcion general de Segplan
     */
    private Double setSumaPonderadoActividadesAsociadas(Long idProyInversion) throws SpddExceptions {
        Double respuesta = 0.0;
        GenericoDTO aux = consultarTodosPaActividadAsociadaPorIdProyInversion(idProyInversion, 0L);
        TypeReference<List<PaActividadAsociadaDTO>> typePaActividadAsociadaDTO = new TypeReference<List<PaActividadAsociadaDTO>>() {
        };
        List<PaActividadAsociadaDTO> listaPaActividadAsociadaDTO = objectMapper.convertValue(aux.getLstObjectsDTO(), typePaActividadAsociadaDTO);
        if (listaPaActividadAsociadaDTO != null) {

            for (PaActividadAsociadaDTO paActividadAsociadaDTO : listaPaActividadAsociadaDTO) {

                respuesta += paActividadAsociadaDTO.getPonderacion();
            }

        }
        return respuesta;

    }

    @Override
    public GenericoDTO obtenerTodosActividadAsociadaPorIdProyInversion(Long idProyInversion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        GenericoDTO aux = sessionFacadePA.obtenerTodosActividadAsociadaPorIdProyInversion(idProyInversion);

        List<PaActividadAsociadaDTO> lista = objectMapper.convertValue(aux.getLstObjectsDTO(), typeReferenceListPaActividadAsociadaDTO);

        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosLineaInversionPorIdProyInversion(Long idProyInversion) throws SpddExceptions {

        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvLineaPorIdProyectoInversion(idProyInversion);

        TypeReference<List<BpProyInvLineaDTO>> typeBpProyInvLineaDTO = new TypeReference<List<BpProyInvLineaDTO>>() {
        };
        List<BpProyInvLineaDTO> listaBpProyInvLineaDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeBpProyInvLineaDTO);

        if (listaBpProyInvLineaDTO != null) {

            for (BpProyInvLineaDTO lista : listaBpProyInvLineaDTO) {

                LineaDeInversionDTO lineaDeInversionDTO = sessionFacadeAFS.consultarLineaDeInversionPorId(lista.getIdLineaInversion());
                if (lineaDeInversionDTO.getIdLineaInversion() != null) {

                    lista.setStringLineaInversion(lineaDeInversionDTO.getDescripcion());
                    lista.setIdLsSectorLineaInversion(lineaDeInversionDTO.getIdLsSector());
                    lista.setStringLsSectorLineaInversion(lineaDeInversionDTO.getNombreSector());
                    lista.setConceptoLineaInversion(lineaDeInversionDTO.getConcepto());
                }
            }

            respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvLineaDTO));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_LINEAS_INVERSION_CORRECTAS, PaqueteMensajeEnum.MENSAJES, null));

        } else {

            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_LINEAS_INVERSION_INCORRECTAS, PaqueteMensajeEnum.MENSAJES, null));

        }

        return respuesta;
    }

    @Override
    public BpProyInvPmrDTO obtenerLineaInversionPorProyInversionPMR(Long peticion) throws SpddExceptions {
        BpProyInvPmrDTO respuesta = sessionFacadeBP.consultarBpProyInvPmrPorId(peticion);

        if (respuesta != null) {

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

        } else {
            respuesta = new BpProyInvPmrDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvGrupoPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvGrupoPorIdProyInversion(idProyInversion);
        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_BP_PROY_INV_GRUPO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_BP_PROY_INV_GRUPO_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyectoInversionRegistradosParaAsociarAPA(PaProyInvAsociadoDTO peticion) throws SpddExceptions {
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
        if (peticion.getEntidadDelegar() != null && peticion.getEntidadDelegar().getGestionProyectos() != null
                && peticion.getEntidadDelegar().getGestionProyectos() == 1) {
            List<ProyectosInversionUsuarioDTO> proyectosUsuario = sessionFacadeAFS.consultarProyectosInversionUsuarioPorId(peticion.getUsuarioFiltroProyectos());
            AtomicReference<List<BpProyectoInversionDTO>> atomicProyectos = new AtomicReference<>(new ArrayList<>());
            if (proyectosUsuario != null) {
                proyectosUsuario.forEach(proyectoUsuario -> {
                    try {
                        peticionAux.setCodigoProyecto(proyectoUsuario.getCodigoProyecto());
                        peticionAux.setCodigoEntidad(proyectoUsuario.getCodigoEntidad());
                        peticionAux.setIdPlanDesarrolloDistrital(proyectoUsuario.getIdPlanDesarrollo());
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
        setValoresConsultaTodosBpProyectoInversionRegistradosParaAsociarAPA(respuesta, peticion, false);
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        return respuesta;

    }

    @Override
    public GenericoDTO consultarTodosBpProyectoInversionRegistradosPoai(PaProyInvAsociadoDTO peticion) throws SpddExceptions {
        BpProyectoInversionDTO peticionAux = new BpProyectoInversionDTO();

        ReglaNegocioLsDTO reglaNegocioBpProyInvEstadoRegistrado = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);

        peticionAux.setCodigoEntidad(peticion.getCodigoEntidad());
        if(peticion.getIdPlanLocal() != null){
            PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanLocal());
            peticionAux.setIdPlanDesarrolloDistrital(pdl.getIdPlanDesarrollo());
        }else{
            peticionAux.setIdPlanDesarrolloDistrital(peticion.getIdPlanDesarrollo());
        }
        peticionAux.setIdLsEstado(reglaNegocioBpProyInvEstadoRegistrado.getValor());
        peticionAux.setActualizado(0L);
        peticionAux.setTipoOrden("DESC");
        peticionAux.setColumnaOrdenar("version");
        GenericoDTO respuesta = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticionAux);

        setInformacionProyectosPOAI(respuesta, peticion);

        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyectoInversionRegistradosPoaiHistoricos(PaProyInvAsociadoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyectoInversionDTO> proyectos = sessionFacadePA.obtenerProyectosPOAIHistoricosPorIdApertura(peticion.getIdPlanApertura());
        respuesta.setLstObjectsDTO(new ArrayList<>(proyectos));
        respuesta.setTotal((long) proyectos.size());
        setInformacionProyectosPOAIHis(respuesta, peticion);
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyectoInversionRegistradosParaAsociarAPOpcionTodasEntidades(PaProyInvAsociadoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        String stringCodigosEntidades = appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(peticion.getCodigoEntidad(), NHSPDDConstantes.CARACTER_PUNTOYCOMA);
        String[] arregloCodigosEntidades = stringCodigosEntidades.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

        GenericoDTO respuestaTemp;
        List<BpProyectoInversionDTO> listaBpProyectoInversion = new ArrayList<>();

        if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
            peticion.setIdPlanLocal(peticion.getIdPlanDesarrollo());
        }

        for (String codigoEntidadTemp : arregloCodigosEntidades) {
            peticion.setCodigoEntidad(codigoEntidadTemp);
            if (peticion.getIdPlanApertura() == null) {
                respuestaTemp = consultarTodosBpProyectoInversionRegistradosParaAsociarAPA(peticion);
            } else {
                respuestaTemp = consultarTodosBpProyectoInversionRegistradosParaAsociarAPAHistorico(peticion);
            }
            List<BpProyectoInversionDTO> proyectos = objectMapper.convertValue(respuestaTemp.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO);
            listaBpProyectoInversion.addAll(proyectos);
        }

        listaBpProyectoInversion.sort(Comparator.comparing(BpProyectoInversionDTO::getCodigoProyecto));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyectoInversion));
        respuesta.setTotal((long) listaBpProyectoInversion.size());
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
            long mes = 0;

            TypeReference<List<InformacionPresupuestalDTO>> typeInformacionPresupuestalDTO = new TypeReference<List<InformacionPresupuestalDTO>>() {
            };
            List<InformacionPresupuestalDTO> listaInformacionPresupuestalDTO = objectMapper.convertValue(genericoInformacionPresupuestal.getLstObjectsDTO(), typeInformacionPresupuestalDTO);

            for (InformacionPresupuestalDTO informacionPresupuestalDTOAux : listaInformacionPresupuestalDTO) {
                if (informacionPresupuestalDTOAux.getMes() > mes && informacionPresupuestalDTOAux.getApropiacionDefinitiva() != null && informacionPresupuestalDTOAux.getApropiacionReserva() != null) {
                    proyectoInversionApropiacion = informacionPresupuestalDTOAux.getApropiacionDefinitiva();
                    proyectoInversionReservas = informacionPresupuestalDTOAux.getApropiacionReserva();
                    mes = informacionPresupuestalDTOAux.getMes();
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
        infoPresupuestalDTO.setUltimoMes(true);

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

        if (paProyInvAsociadoDTO.getIdPlanApertura() == null) {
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
        } else {
            GenericoDTO genericoProyectosAsociadosHis = sessionFacadePA.consultarTodosPaProyInvAsociadofiltrardoHis(peticionAux);

            if (!genericoProyectosAsociadosHis.getLstObjectsDTO().isEmpty()) {
                PaProyInvAsociadoHisDTO paProyInvAsociadoDTOAux = sessionFacadePA.consultarProyectoInversionAsociadoHis(paProyInvAsociadoDTO.getCodigoProyInv(), paProyInvAsociadoDTO.getCodigoEntidad(), paProyInvAsociadoDTO.getIdPlanDesarrollo(), paProyInvAsociadoDTO.getIdPlanApertura());

                TypeReference<List<PaProyInvAsociadoHisDTO>> typePaProyInvAsociadoHisDTO = new TypeReference<List<PaProyInvAsociadoHisDTO>>() {
                };
                List<PaProyInvAsociadoHisDTO> listaPaProyInvAsociadoHisDTO = objectMapper.convertValue(genericoProyectosAsociadosHis.getLstObjectsDTO(), typePaProyInvAsociadoHisDTO);

                for (PaProyInvAsociadoHisDTO paProyInvAsociadoDTOAuxIterador : listaPaProyInvAsociadoHisDTO) {
                    if (paProyInvAsociadoDTOAuxIterador.getPonderacion() != null) {
                        ponderacionTotal = ponderacionTotal + paProyInvAsociadoDTOAuxIterador.getPonderacion();
                    }

                }

                if (paProyInvAsociadoDTOAux.getIdPaProyInv() != null) {
                    ponderacionTotal = ponderacionTotal - paProyInvAsociadoDTOAux.getPonderacion();
                }
            }
        }

        respuesta.setTotalEntidadALPonderacion(ponderacionTotal);
    }

    /**
     * Metodo que permite setear los valores de la consulta de todos los proyectos de inversion registrados para asociar a PA
     *
     * @param respuesta   objeto de tipo GenericoDTO que contendrá la lista de proyectos de inversion
     * @param peticion    objeto de tipo PaProyInvAsociadoDTO con la información para hacer el filtro y las condiciones de la asignación
     * @param esHistorico booleano que indica si se debe consultar la tabla historica
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void setValoresConsultaTodosBpProyectoInversionRegistradosParaAsociarAPA(GenericoDTO respuesta, PaProyInvAsociadoDTO peticion, boolean esHistorico) throws SpddExceptions {
        appCoreUtil.setSectorABpProyectoInversion(respuesta);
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
                    if (!esHistorico) {
                        PaProyInvAsociadoDTO paProyInvAsociadoDTOAux = sessionFacadePA.consultarProyectoInversionAsociado(bpProyectoInversionDTOAux.getCodigoProyecto(), bpProyectoInversionDTOAux.getCodigoEntidad(), bpProyectoInversionDTOAux.getIdPlanDesarrolloDistrital());

                        if (paProyInvAsociadoDTOAux.getIdPaProyInv() != null) {

                            if (!paProyInvAsociadoDTOAux.getVersion().equals(bpProyectoInversionDTOAux.getVersion())) {
                                Long versionNuevaTemp = bpProyectoInversionDTOAux.getVersion();
                                BigDecimal totalReservas = bpProyectoInversionDTOAux.getProyectoInversionReservas();
                                BigDecimal totalApropiacion = bpProyectoInversionDTOAux.getProyectoInversionApropiacion();
                                String stringSector = bpProyectoInversionDTOAux.getStringSector();
                                String sectoresConcatenados = bpProyectoInversionDTOAux.getSectoresConcatenados();
                                bpProyectoInversionDTOAux = sessionFacadeBP.consultarProyInvPorId(paProyInvAsociadoDTOAux.getIdProyInversion());
                                bpProyectoInversionDTOAux.setVersionNueva(versionNuevaTemp);
                                bpProyectoInversionDTOAux.setProyectoInversionApropiacion(totalApropiacion);
                                bpProyectoInversionDTOAux.setProyectoInversionReservas(totalReservas);
                                bpProyectoInversionDTOAux.setSectoresConcatenados(sectoresConcatenados);
                                bpProyectoInversionDTOAux.setStringSector(stringSector);
                            }
                            bpProyectoInversionDTOAux.setIdProyInvPa(paProyInvAsociadoDTOAux.getIdPaProyInv());
                            bpProyectoInversionDTOAux.setProyectoInversionPonderacion(paProyInvAsociadoDTOAux.getPonderacion());
                        }

                        if (peticion.isEsSeguimiento()) {
                            bpProyectoInversionDTOAux.setVersion(paProyInvAsociadoDTOAux.getVersionSeguimiento());
                        }

                        proyectosAgregados.put(bpProyectoInversionDTOAux.getCodigoProyecto(), bpProyectoInversionDTOAux);
                    } else {
                        PaProyInvAsociadoHisDTO paProyInvAsociadoHisDTOAux;
                        if(peticion.isEsSeguimiento()){
                            paProyInvAsociadoHisDTOAux = sessionFacadePA.consultarProyectoInversionAsociadoSeguimientoHis(bpProyectoInversionDTOAux.getCodigoProyecto(), bpProyectoInversionDTOAux.getCodigoEntidad(), bpProyectoInversionDTOAux.getIdPlanDesarrolloDistrital(), peticion.getIdPlanApertura());
                        }else{
                            paProyInvAsociadoHisDTOAux = sessionFacadePA.consultarProyectoInversionAsociadoHis(bpProyectoInversionDTOAux.getCodigoProyecto(), bpProyectoInversionDTOAux.getCodigoEntidad(), bpProyectoInversionDTOAux.getIdPlanDesarrolloDistrital(), peticion.getIdPlanApertura());
                        }


                        if (paProyInvAsociadoHisDTOAux!=null && paProyInvAsociadoHisDTOAux.getIdPaProyInv() != null) {

                            if (!paProyInvAsociadoHisDTOAux.getVersion().equals(bpProyectoInversionDTOAux.getVersion())) {
                                Long versionNuevaTemp = bpProyectoInversionDTOAux.getVersion();
                                BigDecimal totalReservas = bpProyectoInversionDTOAux.getProyectoInversionReservas();
                                BigDecimal totalApropiacion = bpProyectoInversionDTOAux.getProyectoInversionApropiacion();
                                String stringSector = bpProyectoInversionDTOAux.getStringSector();
                                String sectoresConcatenados = bpProyectoInversionDTOAux.getSectoresConcatenados();
                                bpProyectoInversionDTOAux = sessionFacadeBP.consultarProyInvPorId(paProyInvAsociadoHisDTOAux.getIdProyInversion());
                                bpProyectoInversionDTOAux.setVersionNueva(versionNuevaTemp);
                                bpProyectoInversionDTOAux.setProyectoInversionApropiacion(totalApropiacion);
                                bpProyectoInversionDTOAux.setProyectoInversionReservas(totalReservas);
                                bpProyectoInversionDTOAux.setSectoresConcatenados(sectoresConcatenados);
                                bpProyectoInversionDTOAux.setStringSector(stringSector);
                            }
                            bpProyectoInversionDTOAux.setIdProyInvPa(paProyInvAsociadoHisDTOAux.getIdPaProyInv());
                            bpProyectoInversionDTOAux.setProyectoInversionPonderacion(paProyInvAsociadoHisDTOAux.getPonderacion());
                        }

                        if (peticion.isEsSeguimiento()) {
                            bpProyectoInversionDTOAux.setVersion(paProyInvAsociadoHisDTOAux.getVersionSeguimiento());
                        }

                        proyectosAgregados.put(bpProyectoInversionDTOAux.getCodigoProyecto(), bpProyectoInversionDTOAux);
                    }
                }
            }
        }
        List<BpProyectoInversionDTO> listaBpProyectosAgregados = new ArrayList<>(proyectosAgregados.values());
        AtomicReference<Double> ponderacionTotal = new AtomicReference<>(0.0);
        listaBpProyectosAgregados.forEach(bpProyectosAgregados -> {
            try {
                if (peticion.getIdPlanApertura() == null) {
                    PaProyInvAsociadoDTO paProyInvAsociadoDTOAux = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(bpProyectosAgregados.getIdProyInversion());
                    if (paProyInvAsociadoDTOAux.getPonderacion() != null) {
                        ponderacionTotal.updateAndGet(v -> v + paProyInvAsociadoDTOAux.getPonderacion());
                    }
                } else {
                    PaProyInvAsociadoHisDTO paProyInvAsociadoHisDTOAux = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInvHis(bpProyectosAgregados.getIdProyInversion(), peticion.getIdPlanApertura());
                    if (paProyInvAsociadoHisDTOAux.getPonderacion() != null) {
                        ponderacionTotal.updateAndGet(v -> v + paProyInvAsociadoHisDTOAux.getPonderacion());
                    }
                }
            } catch (SpddExceptions e) {
                spddLogger.mensajeLogger("Error ponderacion total: " + e, NHSPDDConstantes.SEVERIDAD_ERROR, PAProgramacionConsultarService.class);
            }

        });
        listaBpProyectosAgregados.sort(Comparator.comparing(BpProyectoInversionDTO::getCodigoProyecto));
        respuesta.setTotalEntidadALPonderacion(ponderacionTotal.get());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyectosAgregados));
        respuesta.setTotal((long) listaBpProyectosAgregados.size());
    }

    @Override
    public GenericoDTO obtenerTodosTemasPorIdUbicacionDePaActUicacion(Long idUbicacion) throws SpddExceptions {

        GenericoDTO respuesta = sessionFacadePA.consultarTodosPaActUbiTransvPorIdUbicacion(idUbicacion);
        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBI_TRANSV_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBI_TRANSV_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiEquipamentoPorIdUbicacion(Long idUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta;
        if (idPlanAperturaAnterior.equals(0L)) {
            respuesta = sessionFacadePA.obtenerTodosPaActUbiEquipamentoPorIdUbicacion(idUbicacion);

            if (!respuesta.getLstObjectsDTO().isEmpty()) {

                EquipamientoDTO auxiliar;

                List<PaActUbiEquipamentoDTO> listaEquipamentoDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaActUbiEquipamentoDTO);

                ArgumentoListaSimpleDTO argumento;

                for (int i = 0; i < listaEquipamentoDTO.size(); i++) {
                    auxiliar = sessionFacadeAFS.obtenerEquipamentoPorId(listaEquipamentoDTO.get(i).getIdEquipamento());

                    if (auxiliar != null) {
                        listaEquipamentoDTO.get(i).setCodigo(auxiliar.getCodigo());

                        listaEquipamentoDTO.get(i).setIdLsSector(auxiliar.getIdLsSector());
                        argumento = sessionFacadeAFS.consultarArgumentoListaSimplePorId(auxiliar.getIdLsSector());
                        listaEquipamentoDTO.get(i).setNombreSector(argumento.getResultado());

                        listaEquipamentoDTO.get(i).setIdLsCategoria(auxiliar.getIdLsCategoria());
                        argumento = sessionFacadeAFS.consultarArgumentoListaSimplePorId(auxiliar.getIdLsCategoria());
                        listaEquipamentoDTO.get(i).setNombreCategoria(argumento.getResultado());

                        listaEquipamentoDTO.get(i).setNombre(auxiliar.getNombre());
                    }
                }

                respuesta.setLstObjectsDTO(new ArrayList<>(listaEquipamentoDTO));
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBI_EQUIPAMENTO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            } else {
                respuesta = new GenericoDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBI_EQUIPAMENTO_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta = sessionFacadePA.obtenerTodosPaActUbiEquipamentoPorIdUbicacionHis(idUbicacion, idPlanAperturaAnterior);

            if (!respuesta.getLstObjectsDTO().isEmpty()) {

                EquipamientoDTO auxiliar;

                List<PaActUbiEquipamentHisDTO> listaEquipamentoDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaActUbiEquipamentHisDTO);

                ArgumentoListaSimpleDTO argumento;

                for (int i = 0; i < listaEquipamentoDTO.size(); i++) {
                    auxiliar = sessionFacadeAFS.obtenerEquipamentoPorId(listaEquipamentoDTO.get(i).getIdEquipamento());

                    if (auxiliar != null) {
                        listaEquipamentoDTO.get(i).setCodigo(auxiliar.getCodigo());

                        listaEquipamentoDTO.get(i).setIdLsSector(auxiliar.getIdLsSector());
                        argumento = sessionFacadeAFS.consultarArgumentoListaSimplePorId(auxiliar.getIdLsSector());
                        listaEquipamentoDTO.get(i).setNombreSector(argumento.getResultado());

                        listaEquipamentoDTO.get(i).setIdLsCategoria(auxiliar.getIdLsCategoria());
                        argumento = sessionFacadeAFS.consultarArgumentoListaSimplePorId(auxiliar.getIdLsCategoria());
                        listaEquipamentoDTO.get(i).setNombreCategoria(argumento.getResultado());

                        listaEquipamentoDTO.get(i).setNombre(auxiliar.getNombre());
                    }
                }

                respuesta.setLstObjectsDTO(new ArrayList<>(listaEquipamentoDTO));
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBI_EQUIPAMENTO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            } else {
                respuesta = new GenericoDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBI_EQUIPAMENTO_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            }
        }
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiPoliticaPorIdUbicacion(Long idUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta;
        if (idPlanAperturaAnterior.equals(0L)) {
            respuesta = sessionFacadePA.obtenerTodosPaActUbiPoliticaPorIdUbicacion(idUbicacion);
        } else {
            respuesta = sessionFacadePA.obtenerTodosPaActUbiPoliticaPorIdUbicacionHis(idUbicacion, idPlanAperturaAnterior);
        }

        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBI_POLITICA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBI_POLITICA_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO consultarEstructuraPotPorNivel(Long idNivel) throws SpddExceptions {

        GenericoDTO respuesta = potConsultarService.consultarEstructuraPotPorIdNivel(idNivel);
        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBI_POT_OBRA_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO consultarEstructuraPotPorIdPaUbicacion(Long idPaUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (idPlanAperturaAnterior.equals(0L)) {
            GenericoDTO consultaPaActUbicacion = sessionFacadePA.obtenerTodosPaActUbiPotObraDTOPorIdPaUbicacion(idPaUbicacion);
            List<PaActUbiPotObraDTO> paActUbiPotObraAsociados = objectMapper.convertValue(consultaPaActUbicacion.getLstObjectsDTO(), typeReferenceListPaActUbiPotObraDTO);
            if (!paActUbiPotObraAsociados.isEmpty()) {
                PaActUbiPotObraDTO paActUbiPotObra = paActUbiPotObraAsociados.get(0);
                BpProyInvObraPotDTO bpProyInvObraPotAsociada = sessionFacadeBP.consultarBpProyInvObraPotPorId(paActUbiPotObra.getIdPiObraPot());
                respuesta = potConsultarService.consultarEstructuraPotPorIdNivel(bpProyInvObraPotAsociada.getIdNivelPot());
                respuesta.setIdUbiObra(paActUbiPotObra.getIdUbiObra());
                respuesta.setIdObraProyPot(bpProyInvObraPotAsociada.getIdObraProyPot());
                if (!respuesta.getLstObjectsDTO().isEmpty()) {
                    List<PotNivelDTO> listaNiveles = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPotNivelDTO);
                    PotRamaDTO rama = sessionFacadeIP.obtenerRamaPotPorid(listaNiveles.get(0).getIdRamaPot());
                    PotNivelDTO potNivelDTO = new PotNivelDTO();
                    potNivelDTO.setDescripcion(bpProyInvObraPotAsociada.getStringObraProyPot());
                    Collections.reverse(listaNiveles);
                    listaNiveles.add(potNivelDTO);
                    Collections.reverse(listaNiveles);
                    PotNivelDTO potNivelRamaDTO = new PotNivelDTO();
                    potNivelRamaDTO.setDescripcion(rama.getNombre());
                    listaNiveles.add(potNivelRamaDTO);
                    respuesta.setLstObjectsDTO(new ArrayList<>(listaNiveles));
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBI_POT_OBRA_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            GenericoDTO consultaPaActUbicacion = sessionFacadePA.obtenerTodosPaActUbiPotObraDTOPorIdPaUbicacionHis(idPaUbicacion, idPlanAperturaAnterior);
            List<PaActUbiPotObraHisDTO> paActUbiPotObraAsociados = objectMapper.convertValue(consultaPaActUbicacion.getLstObjectsDTO(), typeReferenceListPaActUbiPotObraHisDTO);
            if (!paActUbiPotObraAsociados.isEmpty()) {
                PaActUbiPotObraHisDTO paActUbiPotObra = paActUbiPotObraAsociados.get(0);
                BpProyInvObraPotDTO bpProyInvObraPotAsociada = sessionFacadeBP.consultarBpProyInvObraPotPorId(paActUbiPotObra.getIdPiObraPot());
                respuesta = potConsultarService.consultarEstructuraPotPorIdNivel(bpProyInvObraPotAsociada.getIdNivelPot());
                respuesta.setIdUbiObra(paActUbiPotObra.getIdUbiObra());
                respuesta.setIdObraProyPot(bpProyInvObraPotAsociada.getIdObraProyPot());
                if (!respuesta.getLstObjectsDTO().isEmpty()) {
                    List<PotNivelDTO> listaNiveles = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPotNivelDTO);
                    PotNivelDTO potNivelDTO = new PotNivelDTO();
                    potNivelDTO.setDescripcion(bpProyInvObraPotAsociada.getStringObraProyPot());
                    Collections.reverse(listaNiveles);
                    listaNiveles.add(potNivelDTO);
                    Collections.reverse(listaNiveles);
                    respuesta.setLstObjectsDTO(new ArrayList<>(listaNiveles));
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBI_POT_OBRA_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
            }
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosBpProyectoInversionRegistradosPorCodigoEntidadYIdPdd(BpProyectoInversionDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = sessionFacadePA.obtenerTodosBpProyectoInversionRegistradosPorCodigoEntidadYIdPdd(peticion.getCodigoEntidad(), peticion.getIdPlanDesarrolloDistrital());

        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosEquipamentoPorSector(Long sector) throws SpddExceptions {

        GenericoDTO respuesta = sessionFacadePA.obtenerTodosEquipamentoPorSector(sector);

        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarDesagregacionPorVigenciaOrigen(Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.obtenerDesagregacionPorVigenciaOrigen(vigencia);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Pa Ubi Trans Por Filtro
     *
     * @param peticion DTO con filtros a realizar un objeto de tipo PaActUbiTransvDTO con los datos necesarios
     *                 para el filtrado y ordenado que se requieran
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPaUbiTransPorFiltro(PaActUbiTransvDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta;
        if (peticion.getIdPlanAperturaAnterior().equals(0L)) {
            respuesta = sessionFacadePA.consultarPaUbiTransPorFiltro(peticion);
        } else {
            respuesta = sessionFacadePA.consultarPaUbiTransPorFiltroHis(peticion);
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Todos Pa Indicador Anualiza Por Id Pa Indicador
     *
     * @param idPaIndicador          ID indicador a filtrar
     * @param idPlanAperturaAnterior planificacion historica a filtrar
     * @param esReprogramacion       indica si el metodo se ejecuto en reprogramacion o actualizacion
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(Long idPaIndicador, Long idPlanAperturaAnterior, Boolean esReprogramacion) throws SpddExceptions {

        GenericoDTO respuesta;
        if (idPlanAperturaAnterior.equals(0L)) {
            respuesta = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(idPaIndicador);
            //Se realiza validación para reprogramación si el seguimiento es mayor a lo anualizado (Issue Redmine 26331)
            if (Boolean.TRUE.equals(esReprogramacion)) {
                ParametroGeneralDTO parametroAnioVigenteSistema = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
                long anioVigente = Long.parseLong(parametroAnioVigenteSistema.getArgumento());
                List<PaIndicadorAnualizaDTO> lista = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaIndicadorAnualizaDTO);
                PaIndicadorDTO paIndicadorDTO = sessionFacadePA.obtenerPaIndicadorPorId(idPaIndicador);
                paIndicadorDTO = sessionFacadePA.consultarPaIndicadorPorIdMpIndEntidadYVigencia(paIndicadorDTO.getIdMpIndEntidad(), anioVigente - 1L);
                if (paIndicadorDTO != null) {
                    for (PaIndicadorAnualizaDTO anualizacion : lista) {
                        if (anualizacion.getVigencia().equals(anioVigente - 1L)) { //Si se encuentra anualización de la vigencia anterior a la actual
                            List<PaIndSeguimientoDTO> indSeguimientoDTO = sessionFacadePA.obtenePaIndSeguimientoPorIdPaIndicadoryVigencia(paIndicadorDTO.getIdPaIndicador(), anioVigente - 1L);
                            if (indSeguimientoDTO != null && !indSeguimientoDTO.isEmpty()) {
                                PaIndSeguimientoDTO indSeguimiento = indSeguimientoDTO.get(0);
                                // Si la ejecución es mayor a lo programado
                                respuesta.setBooleanGeneral(indSeguimiento.getMagnitud() != null && indSeguimiento.getMagnitud().compareTo(anualizacion.getMagnitud()) > 0);
                            }
                        }
                    }
                }
            }
        } else {
            respuesta = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorHis(idPaIndicador, idPlanAperturaAnterior);
        }

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;

    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversion(Long idProyInversion) throws SpddExceptions {

        GenericoDTO respuesta = sessionFacadePA.obtenerPonderacionDeTareasPorProyectoInversion(idProyInversion);
        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    /**
     * Metodo que permite obtener Todos Indicadores PMR Por Id Proyecto Inversion
     *
     * @param idProyInversion ID proyecto inversion a filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosIndicadoresPMRPorIdProyectoInversion(Long idProyInversion) throws SpddExceptions {

        BpProyInvPmrDTO aux = new BpProyInvPmrDTO();
        aux.setIdProyInversion(idProyInversion);
        /*
         * Me obtiene la respuesta del método sin la información de los indicadores
         */
        GenericoDTO respuesta;
        respuesta = sessionFacadeBP.consultarTodosBpProyInvPmrDTOFiltrado(aux);
        TypeReference<List<BpProyInvPmrDTO>> typeBpProyInvPmrDTO = new TypeReference<List<BpProyInvPmrDTO>>() {
        };
        List<BpProyInvPmrDTO> listaBpProyInvPmrDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeBpProyInvPmrDTO);
        if (!listaBpProyInvPmrDTO.isEmpty()) {
            for (BpProyInvPmrDTO lista : listaBpProyInvPmrDTO) {
                PddMRIndicadorDTO indicadorMr = sessionFacadeIP.obtenerPddMRIndicadorPorId(lista.getIdIndMr());
                if (indicadorMr.getIdIndProxy() != null) {
                    PddIndicadorDTO indicador = sessionFacadeIP.consultarPddIndicadorPorId(indicadorMr.getIdIndicador());
                    if (indicador.getIdIndicador() != null) {
                        lista.setCodIndicador(indicador.getCodIndicador());
                        lista.setNombreIndicador(indicador.getNombre());
                    }

                }
            }
            respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvPmrDTO));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    /**
     * Metodo que permite obtener Equipamentos Por Sector Y Categoria
     *
     * @param peticion DTO con datos a filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerEquipamentosPorSectorYCategoria(EquipamientoDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = sessionFacadeAFS.obtenerEquipamentosPorSectorYCategoria(peticion.getIdLsCategoria(), peticion.getIdLsSector());

        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;

    }

    @Override
    public GenericoDTO obtenerEquipamientoPlanDesarrollo(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeAFS.obtenerEquipamientoPlanDesarrollo(idPlanDesarrollo);
        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerEntidadEquipamientoPlanificacion(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions {
        List<Long> equipamientoLst = new ArrayList<>();
        String[] equipamientos = reportesParamsDTO.getEquipamiento().split(";");
        for (String equip : equipamientos) {
            equipamientoLst.add(new Long(equip));
        }
        GenericoDTO respuesta = sessionFacadeAFS.obtenerEntidadEquipamientoPlanificacion(equipamientoLst, reportesParamsDTO.getIdPlanificacion());
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        TypeReference<List<BpProyectoInversionDTO>> typeListaPddSubtemaEntidadDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> listProyectoInversionDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeListaPddSubtemaEntidadDTO);
        ParametroGeneralDTO parametroEntidadSDP = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP);
        for (BpProyectoInversionDTO bpProyectoInversion : listProyectoInversionDTO) {
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + bpProyectoInversion.getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
            });

            if (!entidades.getObjetos().isEmpty()) {
                if (parametroEntidadSDP.getArgumento().equals(entidades.getObjetos().get(0).getCodigoDistrital())) {
                    bpProyectoInversion.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                } else {
                    bpProyectoInversion.setNombreEntidad(entidades.getObjetos().get(0).getCodigoEntidad());
                }
            }
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listProyectoInversionDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerEntidadPorIdEquipamiento(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions {
        List<Long> equipamientoLst = new ArrayList<>();
        String[] equipamientos = reportesParamsDTO.getEquipamiento().split(";");
        for (String equip : equipamientos) {
            equipamientoLst.add(new Long(equip));
        }
        GenericoDTO respuesta = sessionFacadeAFS.obtenerEntidadPorIdEquipamiento(equipamientoLst);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        TypeReference<List<BpProyectoInversionDTO>> typeListaPddSubtemaEntidadDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> listProyectoInversionDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeListaPddSubtemaEntidadDTO);
        ParametroGeneralDTO parametroEntidadSDP = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP);
        for (BpProyectoInversionDTO bpProyectoInversion : listProyectoInversionDTO) {
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + bpProyectoInversion.getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
            });

            if (!entidades.getObjetos().isEmpty()) {
                if (parametroEntidadSDP.getArgumento().equals(entidades.getObjetos().get(0).getCodigoDistrital())) {
                    bpProyectoInversion.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                } else {
                    bpProyectoInversion.setNombreEntidad(entidades.getObjetos().get(0).getCodigoEntidad());
                }
            }
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listProyectoInversionDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerIndicadoresALPorActividad(Long idProyMetaPlan) throws SpddExceptions {

        List<BpProyInvMpIndDTO> listaRespuesta = new ArrayList<>();
        GenericoDTO respuesta = new GenericoDTO();
        GenericoDTO genericoProyIndMp = sessionFacadeBP.consultarTodosBpProyInvMpIndTodosPorIdProyMetaPlan(idProyMetaPlan);
        List<BpProyInvMpIndDTO> listaBpProyIndMp = objectMapper.convertValue(genericoProyIndMp.getLstObjectsDTO(), typeReferenceListBpProyInvMpIndDTO);
        for (BpProyInvMpIndDTO bpProyInvMpIndDTO : listaBpProyIndMp) {
            PddIndicadorDTO indicador = sessionFacadeIP.consultarPddIndicadorPorId(bpProyInvMpIndDTO.getIdIndicadorDeMetaProdInd());
            bpProyInvMpIndDTO.setCodIndicador(indicador.getCodIndicador());
            bpProyInvMpIndDTO.setNombreIndicador(indicador.getNombre());
            listaRespuesta.add(bpProyInvMpIndDTO);
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Bp Proy Inv Actividad Por Id
     *
     * @param idActividad ID actividad a filtrar
     * @return objeto de tipo BpProyInvActividadDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvActividadDTO obtenerBpProyInvActividadPorId(Long idActividad) throws SpddExceptions {

        BpProyInvActividadDTO respuesta = sessionFacadeBP.consultarBpProyInvActividadPorId(idActividad);

        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new BpProyInvActividadDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;

    }

    @Override
    public GenericoDTO consultarIndicadorPDD(PddMpIndicadorDTO peticion) {
        return consultarIndicadorPDD(peticion);
    }

    @Override
    public GenericoDTO obtenerPaActUbiEtarioAnualPorIdUbiEtario(Long idUbiEtario, Long idPlanAperturaAnterior) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        if (idPlanAperturaAnterior.equals(0L)) {
            GenericoDTO listaGenerica = sessionFacadePA.obtenerPaActUbiEtarioAnualPorIdUbiEtario(idUbiEtario);

            List<PaActUbiEtarioAnualDTO> lista = objectMapper.convertValue(listaGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiEtarioAnualDTO);

            List<PaActUbiEtarioAnualDTO> listaAuxiliar = new ArrayList<>();

            PaActUbiEtarioAnualDTO auxiliar = new PaActUbiEtarioAnualDTO();

            if (!lista.isEmpty()) {

                auxiliar.setIdUbiEtario(lista.get(0).getIdUbiEtario());
                auxiliar.setIdLsTipologia(lista.get(0).getIdLsTipologia());
                auxiliar.setResultadoLsTipologia(lista.get(0).getResultadoLsTipologia());
                auxiliar.setIdEtAnual1(lista.get(0).getIdEtAnual());
                auxiliar.setVigencia1(lista.get(0).getVigencia());
                auxiliar.setMagnitud1(lista.get(0).getMagnitud());

                for (int i = 1; i < lista.size(); i++) {

                    if (lista.get(i).getResultadoLsTipologia().equals(auxiliar.getResultadoLsTipologia())) {
                        if (auxiliar.getIdEtAnual1() == null) {
                            auxiliar.setIdEtAnual1(lista.get(i).getIdEtAnual());
                            auxiliar.setVigencia1(lista.get(i).getVigencia());
                            auxiliar.setMagnitud1(lista.get(i).getMagnitud());
                        } else if (auxiliar.getIdEtAnual2() == null) {
                            auxiliar.setIdEtAnual2(lista.get(i).getIdEtAnual());
                            auxiliar.setVigencia2(lista.get(i).getVigencia());
                            auxiliar.setMagnitud2(lista.get(i).getMagnitud());
                        } else if (auxiliar.getIdEtAnual3() == null) {
                            auxiliar.setIdEtAnual3(lista.get(i).getIdEtAnual());
                            auxiliar.setVigencia3(lista.get(i).getVigencia());
                            auxiliar.setMagnitud3(lista.get(i).getMagnitud());
                        } else if (auxiliar.getIdEtAnual4() == null) {
                            auxiliar.setIdEtAnual4(lista.get(i).getIdEtAnual());
                            auxiliar.setVigencia4(lista.get(i).getVigencia());
                            auxiliar.setMagnitud4(lista.get(i).getMagnitud());
                        } else if (auxiliar.getIdEtAnual5() == null) {
                            auxiliar.setIdEtAnual5(lista.get(i).getIdEtAnual());
                            auxiliar.setVigencia5(lista.get(i).getVigencia());
                            auxiliar.setMagnitud5(lista.get(i).getMagnitud());
                        }

                    } else {

                        listaAuxiliar.add(auxiliar);
                        auxiliar = new PaActUbiEtarioAnualDTO();

                        auxiliar.setIdUbiEtario(lista.get(i).getIdUbiEtario());
                        auxiliar.setIdLsTipologia(lista.get(i).getIdLsTipologia());
                        auxiliar.setResultadoLsTipologia(lista.get(i).getResultadoLsTipologia());
                        auxiliar.setIdEtAnual1(lista.get(i).getIdEtAnual());
                        auxiliar.setVigencia1(lista.get(i).getVigencia());
                        auxiliar.setMagnitud1(lista.get(i).getMagnitud());

                    }
                }

                listaAuxiliar.add(auxiliar);

                respuesta.setLstObjectsDTO(new ArrayList<>(listaAuxiliar));
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            GenericoDTO listaGenerica = sessionFacadePA.obtenerPaActUbiEtarioAnualPorIdUbiEtarioHis(idUbiEtario, idPlanAperturaAnterior);

            List<PaActUbiEtarioAnuHisDTO> lista = objectMapper.convertValue(listaGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiEtarioAnuHisDTO);

            List<PaActUbiEtarioAnuHisDTO> listaAuxiliar = new ArrayList<>();

            PaActUbiEtarioAnuHisDTO auxiliar = new PaActUbiEtarioAnuHisDTO();

            if (!lista.isEmpty()) {

                auxiliar.setIdUbiEtario(lista.get(0).getIdUbiEtario());
                auxiliar.setIdLsTipologia(lista.get(0).getIdLsTipologia());
                auxiliar.setResultadoLsTipologia(lista.get(0).getResultadoLsTipologia());
                auxiliar.setIdEtAnual1(lista.get(0).getIdEtAnual());
                auxiliar.setVigencia1(lista.get(0).getVigencia());
                auxiliar.setMagnitud1(lista.get(0).getMagnitud());

                for (int i = 1; i < lista.size(); i++) {

                    if (lista.get(i).getResultadoLsTipologia().equals(auxiliar.getResultadoLsTipologia())) {
                        if (auxiliar.getIdEtAnual1() == null) {
                            auxiliar.setIdEtAnual1(lista.get(i).getIdEtAnual());
                            auxiliar.setVigencia1(lista.get(i).getVigencia());
                            auxiliar.setMagnitud1(lista.get(i).getMagnitud());
                        } else if (auxiliar.getIdEtAnual2() == null) {
                            auxiliar.setIdEtAnual2(lista.get(i).getIdEtAnual());
                            auxiliar.setVigencia2(lista.get(i).getVigencia());
                            auxiliar.setMagnitud2(lista.get(i).getMagnitud());
                        } else if (auxiliar.getIdEtAnual3() == null) {
                            auxiliar.setIdEtAnual3(lista.get(i).getIdEtAnual());
                            auxiliar.setVigencia3(lista.get(i).getVigencia());
                            auxiliar.setMagnitud3(lista.get(i).getMagnitud());
                        } else if (auxiliar.getIdEtAnual4() == null) {
                            auxiliar.setIdEtAnual4(lista.get(i).getIdEtAnual());
                            auxiliar.setVigencia4(lista.get(i).getVigencia());
                            auxiliar.setMagnitud4(lista.get(i).getMagnitud());
                        } else if (auxiliar.getIdEtAnual5() == null) {
                            auxiliar.setIdEtAnual5(lista.get(i).getIdEtAnual());
                            auxiliar.setVigencia5(lista.get(i).getVigencia());
                            auxiliar.setMagnitud5(lista.get(i).getMagnitud());
                        }

                    } else {

                        listaAuxiliar.add(auxiliar);
                        auxiliar = new PaActUbiEtarioAnuHisDTO();

                        auxiliar.setIdUbiEtario(lista.get(i).getIdUbiEtario());
                        auxiliar.setIdLsTipologia(lista.get(i).getIdLsTipologia());
                        auxiliar.setResultadoLsTipologia(lista.get(i).getResultadoLsTipologia());
                        auxiliar.setIdEtAnual1(lista.get(i).getIdEtAnual());
                        auxiliar.setVigencia1(lista.get(i).getVigencia());
                        auxiliar.setMagnitud1(lista.get(i).getMagnitud());

                    }
                }

                listaAuxiliar.add(auxiliar);

                respuesta.setLstObjectsDTO(new ArrayList<>(listaAuxiliar));
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
            }
        }

        return respuesta;
    }

    @Override
    public PaActUbiEtarioDTO obtenerTotalDistribuidoPorActividadGrupoEtario(PaActUbiEtarioDTO peticion) throws SpddExceptions {

        PaActUbiEtarioDTO respuesta = new PaActUbiEtarioDTO();

        GenericoDTO listaPaActUbicacionGenerica = sessionFacadePA.obtenerUbicacionAsocidaPorActividad(peticion.getIdPaActividad());
        List<PaActUbicacionDTO> listaUbicacion = objectMapper.convertValue(listaPaActUbicacionGenerica.getLstObjectsDTO(), typeReferenceListPaActUbicacionDTO);

        List<PaActUbiEtarioDTO> listaUbiEtario;

        BigDecimal magnitudActividad = new BigDecimal("0");

        for (int i = 0; i < listaUbicacion.size(); i++) {
            listaUbiEtario = sessionFacadePA.obtenerGrupoEtarioPorIdUbicacion(listaUbicacion.get(i).getIdPaUbicacion());
            for (int j = 0; j < listaUbiEtario.size(); j++) {

                if (listaUbiEtario.get(j).getMagnitud() != null)
                    magnitudActividad = magnitudActividad.add(listaUbiEtario.get(j).getMagnitud());
            }
        }

        respuesta.setMagnitudActividad(magnitudActividad);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerGrupoSituacionesCondicionesSectoresPorIdUbiEtario(Long idUbiEtario, Long idPlanAperturaAnterior) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        if (idPlanAperturaAnterior.equals(0L)) {
            GenericoDTO listaGenericaPaActUbiEtarioGrupoDTO = sessionFacadePA.obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtario(idUbiEtario);

            List<PaActUbiEtarioGrupoDTO> listaPaActUbiEtarioGrupoDTO = objectMapper.convertValue(listaGenericaPaActUbiEtarioGrupoDTO.getLstObjectsDTO(), typeReferenceListPaActUbiEtarioGrupoDTO);

            GenericoDTO listaGenericaPaActUbiEtGrAnualDTO;

            List<PaActUbiEtGrAnualDTO> listaPaActUbiEtGrAnualDTO;

            for (PaActUbiEtarioGrupoDTO paActUbiEtarioGrupoDTO : listaPaActUbiEtarioGrupoDTO) {

                listaGenericaPaActUbiEtGrAnualDTO = sessionFacadePA.obtenerTodosPaActUbiEtGrAnualPorIdEtGrupo(paActUbiEtarioGrupoDTO.getIdEtGrupo());

                listaPaActUbiEtGrAnualDTO = objectMapper.convertValue(listaGenericaPaActUbiEtGrAnualDTO.getLstObjectsDTO(), typeReferenceListPaActUbiEtGrAnualDTO);

                for (PaActUbiEtGrAnualDTO paActUbiEtGrAnualDTO : listaPaActUbiEtGrAnualDTO) {

                    if (paActUbiEtarioGrupoDTO.getIdUbiGrAnual1() == null) {
                        paActUbiEtarioGrupoDTO.setIdUbiGrAnual1(paActUbiEtGrAnualDTO.getIdUbiGrAnual());
                        paActUbiEtarioGrupoDTO.setVigencia1(paActUbiEtGrAnualDTO.getVigencia());
                        paActUbiEtarioGrupoDTO.setMagnitud1(paActUbiEtGrAnualDTO.getMagnitud());
                    } else if (paActUbiEtarioGrupoDTO.getIdUbiGrAnual2() == null) {
                        paActUbiEtarioGrupoDTO.setIdUbiGrAnual2(paActUbiEtGrAnualDTO.getIdUbiGrAnual());
                        paActUbiEtarioGrupoDTO.setVigencia2(paActUbiEtGrAnualDTO.getVigencia());
                        paActUbiEtarioGrupoDTO.setMagnitud2(paActUbiEtGrAnualDTO.getMagnitud());
                    } else if (paActUbiEtarioGrupoDTO.getIdUbiGrAnual3() == null) {
                        paActUbiEtarioGrupoDTO.setIdUbiGrAnual3(paActUbiEtGrAnualDTO.getIdUbiGrAnual());
                        paActUbiEtarioGrupoDTO.setVigencia3(paActUbiEtGrAnualDTO.getVigencia());
                        paActUbiEtarioGrupoDTO.setMagnitud3(paActUbiEtGrAnualDTO.getMagnitud());
                    } else if (paActUbiEtarioGrupoDTO.getIdUbiGrAnual4() == null) {
                        paActUbiEtarioGrupoDTO.setIdUbiGrAnual4(paActUbiEtGrAnualDTO.getIdUbiGrAnual());
                        paActUbiEtarioGrupoDTO.setVigencia4(paActUbiEtGrAnualDTO.getVigencia());
                        paActUbiEtarioGrupoDTO.setMagnitud4(paActUbiEtGrAnualDTO.getMagnitud());
                    } else if (paActUbiEtarioGrupoDTO.getIdUbiGrAnual5() == null) {
                        paActUbiEtarioGrupoDTO.setIdUbiGrAnual5(paActUbiEtGrAnualDTO.getIdUbiGrAnual());
                        paActUbiEtarioGrupoDTO.setVigencia5(paActUbiEtGrAnualDTO.getVigencia());
                        paActUbiEtarioGrupoDTO.setMagnitud5(paActUbiEtGrAnualDTO.getMagnitud());
                    }

                }

            }

            respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbiEtarioGrupoDTO));
        } else {
            GenericoDTO listaGenericaPaActUbiEtarioGrupoDTO = sessionFacadePA.obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioHis(idUbiEtario, idPlanAperturaAnterior);

            List<PaActUbiEtariGrpoHisDTO> listaPaActUbiEtarioGrupoDTO = objectMapper.convertValue(listaGenericaPaActUbiEtarioGrupoDTO.getLstObjectsDTO(), typeReferenceListPaActUbiEtariGrpoHisDTO);

            GenericoDTO listaGenericaPaActUbiEtGrAnualDTO;

            List<PaActUbiEtGrAnuaHisDTO> listaPaActUbiEtGrAnualDTO;

            for (PaActUbiEtariGrpoHisDTO paActUbiEtariGrpoHisDTO : listaPaActUbiEtarioGrupoDTO) {

                listaGenericaPaActUbiEtGrAnualDTO = sessionFacadePA.obtenerTodosPaActUbiEtGrAnualPorIdEtGrupoHis(paActUbiEtariGrpoHisDTO.getIdEtGrupo(), idPlanAperturaAnterior);

                listaPaActUbiEtGrAnualDTO = objectMapper.convertValue(listaGenericaPaActUbiEtGrAnualDTO.getLstObjectsDTO(), typeReferenceListPaActUbiEtGrAnuaHisDTO);

                for (PaActUbiEtGrAnuaHisDTO paActUbiEtGrAnuaHisDTO : listaPaActUbiEtGrAnualDTO) {

                    if (paActUbiEtariGrpoHisDTO.getIdUbiGrAnual1() == null) {
                        paActUbiEtariGrpoHisDTO.setIdUbiGrAnual1(paActUbiEtGrAnuaHisDTO.getIdUbiGrAnual());
                        paActUbiEtariGrpoHisDTO.setVigencia1(paActUbiEtGrAnuaHisDTO.getVigencia());
                        paActUbiEtariGrpoHisDTO.setMagnitud1(paActUbiEtGrAnuaHisDTO.getMagnitud());
                    } else if (paActUbiEtariGrpoHisDTO.getIdUbiGrAnual2() == null) {
                        paActUbiEtariGrpoHisDTO.setIdUbiGrAnual2(paActUbiEtGrAnuaHisDTO.getIdUbiGrAnual());
                        paActUbiEtariGrpoHisDTO.setVigencia2(paActUbiEtGrAnuaHisDTO.getVigencia());
                        paActUbiEtariGrpoHisDTO.setMagnitud2(paActUbiEtGrAnuaHisDTO.getMagnitud());
                    } else if (paActUbiEtariGrpoHisDTO.getIdUbiGrAnual3() == null) {
                        paActUbiEtariGrpoHisDTO.setIdUbiGrAnual3(paActUbiEtGrAnuaHisDTO.getIdUbiGrAnual());
                        paActUbiEtariGrpoHisDTO.setVigencia3(paActUbiEtGrAnuaHisDTO.getVigencia());
                        paActUbiEtariGrpoHisDTO.setMagnitud3(paActUbiEtGrAnuaHisDTO.getMagnitud());
                    } else if (paActUbiEtariGrpoHisDTO.getIdUbiGrAnual4() == null) {
                        paActUbiEtariGrpoHisDTO.setIdUbiGrAnual4(paActUbiEtGrAnuaHisDTO.getIdUbiGrAnual());
                        paActUbiEtariGrpoHisDTO.setVigencia4(paActUbiEtGrAnuaHisDTO.getVigencia());
                        paActUbiEtariGrpoHisDTO.setMagnitud4(paActUbiEtGrAnuaHisDTO.getMagnitud());
                    } else if (paActUbiEtariGrpoHisDTO.getIdUbiGrAnual5() == null) {
                        paActUbiEtariGrpoHisDTO.setIdUbiGrAnual5(paActUbiEtGrAnuaHisDTO.getIdUbiGrAnual());
                        paActUbiEtariGrpoHisDTO.setVigencia5(paActUbiEtGrAnuaHisDTO.getVigencia());
                        paActUbiEtariGrpoHisDTO.setMagnitud5(paActUbiEtGrAnuaHisDTO.getMagnitud());
                    }

                }

            }

            respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbiEtarioGrupoDTO));
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiPotObraInstrFiltrado(PaActUbiPotObraInstrDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta;
        if (peticion.getIdPlanAperturaAnterior().equals(0L)) {
            respuesta = sessionFacadePA.obtenerTodosPaActUbiPotObraInstrFiltrado(peticion);
        } else {
            respuesta = sessionFacadePA.obtenerTodosPaActUbiPotObraInstrFiltradoHis(peticion);
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(Long idProyectoInversion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(idProyectoInversion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO validarProgramaSeguimientoPrograma(PddNivelAtributoDTO peticion) throws SpddExceptions, ParseException {

        // Aqui obtenemos todos los datos de planificacion
        GenericoDTO listaPaAfsPlanificacionGenerica = sessionFacadePA.consultarTodosPlanificacionPorIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(listaPaAfsPlanificacionGenerica.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);

        // Variables de fechas
        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        String fechaActual = date.format(new Date());
        Date fecha = date.parse(fechaActual);

        // Auxiliares fechas
        Date fechaInicio;
        Date fechaFinal;

        // Fecha reporte
        String fechaReporte = "";

        // Aqui validamos la fecha de reporte que se encuentre actualmente abierta
        for (PaAfsPlanificacionDTO paAfsPlanificacionDTO : listaPaAfsPlanificacion) {

            if (StringUtils.isNotEmpty(paAfsPlanificacionDTO.getFechaInicioN2()) && StringUtils.isNotEmpty(paAfsPlanificacionDTO.getFechaFinN2())) {
                fechaInicio = date.parse(paAfsPlanificacionDTO.getFechaInicioN2());
                fechaFinal = date.parse(paAfsPlanificacionDTO.getFechaFinN2());

                if (fechaInicio.equals(fecha) || fechaFinal.equals(fecha) || (fechaInicio.before(fecha) && fechaFinal.after(fecha))) {
                    fechaReporte = paAfsPlanificacionDTO.getFechaReporte();
                }
            }
        }

        // Lista auxiliar de respuesta
        List<PddProyectoSgrDTO> listaRespuesta = new ArrayList<>();

        // Listas para realizar las valiaciones

        GenericoDTO listaProyectoSGRGenerica = sessionFacadeIP.obtenerTodosPddProyectoSgrPorIdNivelAtributo(peticion.getIdAtributo());
        List<PddProyectoSgrDTO> listaProyectoSGR = objectMapper.convertValue(listaProyectoSGRGenerica.getLstObjectsDTO(), typeReferenceListPddProyectoSgrDTO);

        GenericoDTO listaProyectoSGRAvanceGenerica;
        List<PddProyectoSgrAvanceDTO> listaProyectoSGRAvance;

        // Variable aux
        boolean aux;

        if (!fechaReporte.equals("")) {

            for (int i = 0; i < listaProyectoSGR.size(); i++) {
                listaProyectoSGRAvanceGenerica = sessionFacadeIP.obtenerTodosPddProyectoSgrAvancePorIdProySgr(listaProyectoSGR.get(i).getIdProySgr());
                listaProyectoSGRAvance = objectMapper.convertValue(listaProyectoSGRAvanceGenerica.getLstObjectsDTO(), typeReferenceListPddProyectoSgrAvanceDTO);

                aux = false;

                for (int j = 0; j < listaProyectoSGRAvance.size(); j++) {
                    if (listaProyectoSGRAvance.get(j).getFechaReporte().equals(fechaReporte)) {
                        aux = true;
                    }
                }

                if (!aux) {
                    listaRespuesta.add(listaProyectoSGR.get(i));
                }

            }

        }

        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO validarMetaProductoConsolidacionSeguimientoPrograma(PddNivelAtributoDTO peticion) throws SpddExceptions, ParseException {

        // Aqui se llena la lista con todos los metaProductos relacionados al programa
        listaMetasProductoDTOParaPdd = new ArrayList<>();
        PddNivelAtributoDTO nivelAtributo = sessionFacadeIP.consultarPddNivelAtributoPorId(peticion.getIdAtributo());
        consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdd(nivelAtributo);

        // Aqui obtenemos todos los datos de planificacion
        GenericoDTO listaPaAfsPlanificacionGenerica = sessionFacadePA.consultarTodosPlanificacionPorIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(listaPaAfsPlanificacionGenerica.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);

        // Variables de fechas
        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        String fechaActual = date.format(new Date());
        Date fecha = date.parse(fechaActual);

        // Auxiliares fechas
        Date fechaInicio;
        Date fechaFinal;

        // Fecha reporte
        Long idPlanificacion = 0L;

        // Aqui validamos la fecha de reporte que se encuentre actualmente abierta
        for (PaAfsPlanificacionDTO paAfsPlanificacionDTO : listaPaAfsPlanificacion) {

            if (StringUtils.isNotEmpty(paAfsPlanificacionDTO.getFechaInicioN2()) && StringUtils.isNotEmpty(paAfsPlanificacionDTO.getFechaFinN2())) {
                fechaInicio = date.parse(paAfsPlanificacionDTO.getFechaInicioN2());
                fechaFinal = date.parse(paAfsPlanificacionDTO.getFechaFinN2());

                if (fechaInicio.equals(fecha) || fechaFinal.equals(fecha) || (fechaInicio.before(fecha) && fechaFinal.after(fecha))) {
                    idPlanificacion = paAfsPlanificacionDTO.getIdPlanificacion();
                }
            }
        }

        // Lista auxiliar de respuesta
        List<PddMetaProductoDTO> listaRespuesta = new ArrayList<>();

        GenericoDTO listaMetaProductoSegGenerica;
        List<PddMetaProductoSegDTO> listaMetaProductoSeg;

        // Variable aux
        boolean aux;

        for (PddMetaProductoDTO pddMetaProductoDTO : listaMetasProductoDTOParaPdd) {
            listaMetaProductoSegGenerica = sessionFacadeIP.obtenerTodosPddMetaProductoSegPorIdMetaProducto(pddMetaProductoDTO.getIdMetaProducto());
            listaMetaProductoSeg = objectMapper.convertValue(listaMetaProductoSegGenerica.getLstObjectsDTO(), typeReferenceListPddMetaProductoSegDTO);

            aux = false;

            for (PddMetaProductoSegDTO pddMetaProductoSegDTO : listaMetaProductoSeg) {
                if (pddMetaProductoSegDTO.getIdPlanificacion().equals(idPlanificacion)) {
                    aux = true;
                }
            }

            if (!aux) {
                listaRespuesta.add(pddMetaProductoDTO);
            }
        }

        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO validarMetaProductoConsolidacionCampoSeguimientoPrograma(PddMetaProductoDTO peticion) throws SpddExceptions, ParseException {
        // Aqui obtenemos todos los datos de planificacion
        GenericoDTO listaPaAfsPlanificacionGenerica = sessionFacadePA.consultarTodosPlanificacionPorIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(listaPaAfsPlanificacionGenerica.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);

        // Variables de fechas
        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        String fechaActual = date.format(new Date());
        Date fecha = date.parse(fechaActual);

        // Auxiliares fechas
        Date fechaInicio;
        Date fechaFinal;

        // Fecha reporte
        Long idPlanificacion = 0L;

        // Aqui validamos la fecha de reporte que se encuentre actualmente abierta
        for (PaAfsPlanificacionDTO paAfsPlanificacionDTO : listaPaAfsPlanificacion) {

            if (StringUtils.isNotEmpty(paAfsPlanificacionDTO.getFechaInicioN2()) && StringUtils.isNotEmpty(paAfsPlanificacionDTO.getFechaFinN2())) {
                fechaInicio = date.parse(paAfsPlanificacionDTO.getFechaInicioN2());
                fechaFinal = date.parse(paAfsPlanificacionDTO.getFechaFinN2());

                if (fechaInicio.equals(fecha) || fechaFinal.equals(fecha) || (fechaInicio.before(fecha) && fechaFinal.after(fecha))) {
                    idPlanificacion = paAfsPlanificacionDTO.getIdPlanificacion();
                }
            }
        }

        // lista PddMpIndicador
        GenericoDTO listaPddMpIndicadorGenerica = sessionFacadeIP.obtenerTodosMPIndicadorPorIdMetaProducto(peticion.getIdMetaProducto());
        List<PddMpIndicadorDTO> listaPddMpIndicador = objectMapper.convertValue(listaPddMpIndicadorGenerica.getLstObjectsDTO(), typeReferenceListaPddMpIndicadorDTO);
        List<PddMpIndicadorDTO> listaPddMpIndicadorSinConsolidar = new ArrayList<>();
        if (idPlanificacion != 0L) {
            for (PddMpIndicadorDTO indicadorDTO : listaPddMpIndicador) {
                List<PddMetaProductoSegDTO> seguimientos = sessionFacadeIP.obtenerPddMetaProductoSegPorIdMetaProIndicadorYPlanificacion(indicadorDTO.getIdMetaProdInd(), idPlanificacion);
                if (seguimientos == null || seguimientos.isEmpty()) {
                    if (!listaPddMpIndicadorSinConsolidar.contains(indicadorDTO)) {
                        listaPddMpIndicadorSinConsolidar.add(indicadorDTO);
                    }
                } else {
                    for (PddMetaProductoSegDTO seguimiento : seguimientos) {
                        if (StringUtils.isEmpty(seguimiento.getAvance()) || StringUtils.isEmpty(seguimiento.getRetrasos()) || StringUtils.isEmpty(seguimiento.getBeneficios())
                                && !listaPddMpIndicadorSinConsolidar.contains(indicadorDTO)) {
                            listaPddMpIndicadorSinConsolidar.add(indicadorDTO);
                        }
                    }
                }

            }
        }
        PddMetaProductoDTO metaProductoDTO = sessionFacadeIP.consultarPddMetaProductoPorId(peticion.getIdMetaProducto());
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setStringGeneral(metaProductoDTO.getIdMetaProducto() + " - " + metaProductoDTO.getNombreVerbo() + ", " + metaProductoDTO.getMagnitud() + ", " + metaProductoDTO.getNombreUnidadMedida() + ", " + metaProductoDTO.getComplemento());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddMpIndicadorSinConsolidar));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerAnualizacionesVigenciaMenorIgualActualPorActividadPA(Long idPaActividad) throws SpddExceptions {
        ParametroGeneralDTO parametroAnioVigente = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
        return sessionFacadePA.obtenerAnualizacionesVigenciaMenorIgualActualPorActividadPA(idPaActividad, Long.parseLong(parametroAnioVigente.getArgumento()));
    }

    @Override
    public GenericoDTO obtenerCantidadProgramacionesPorTarea(Long idTarea) throws SpddExceptions {
        return sessionFacadePA.obtenerCantidadProgramacionesPorTarea(idTarea);
    }

    @Override
    public GenericoDTO consultarTodosBpProyectoInversionRegistradosParaAsociarAPAHistorico(PaProyInvAsociadoDTO peticion) throws SpddExceptions {
        BpProyectoInversionDTO peticionAux = new BpProyectoInversionDTO();

        GenericoDTO respuesta = new GenericoDTO();
        List<PaVersionProyectoDTO> versionProyectoDTOS;
        if (peticion.getEntidadDelegar() != null && peticion.getEntidadDelegar().getGestionProyectos() != null && peticion.getEntidadDelegar().getGestionProyectos() == 1) {
            List<ProyectosInversionUsuarioDTO> proyectosUsuario = sessionFacadeAFS.consultarProyectosInversionUsuarioPorId(peticion.getUsuarioFiltroProyectos());
            if (peticion.isEsSeguimiento()) {
                versionProyectoDTOS = sessionFacadePA.obtenerVersionesProyectoPorIdValidacionYProyectosInversion(
                        peticion.getIdPlanApertura(),
                        proyectosUsuario.stream().map(ProyectosInversionUsuarioDTO::getIdProyectoInversion).collect(Collectors.toList())
                );
            } else {
                versionProyectoDTOS = sessionFacadePA.obtenerVersionesProyectoPorIdAperturaYProyectosInversion(
                        peticion.getIdPlanApertura(),
                        proyectosUsuario.stream().map(ProyectosInversionUsuarioDTO::getIdProyectoInversion).collect(Collectors.toList())
                );
            }
        } else {
            if (peticion.isEsSeguimiento()) {
                versionProyectoDTOS = sessionFacadePA.obtenerVersionesProyectoPorIdValidacion(
                        peticion.getIdPlanApertura()
                );
            } else {
                versionProyectoDTOS = sessionFacadePA.obtenerVersionesProyectoPorIdApertura(
                        peticion.getIdPlanApertura()
                );
            }
        }
        AtomicReference<List<BpProyectoInversionDTO>> atomicProyectos = new AtomicReference<>(new ArrayList<>());
        versionProyectoDTOS.forEach(versionProyecto -> {
            try {
                peticionAux.setIdProyInversion(versionProyecto.getIdProyInversion());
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
        setValoresConsultaTodosBpProyectoInversionRegistradosParaAsociarAPA(respuesta, peticion, true);
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public GenericoDTO validarMetaProductoEntidadesSeguimientoPrograma(PddNivelAtributoDTO peticion) throws SpddExceptions, ParseException {

        // Aqui se llena la lista con todos los metaProductos relacionados al programa
        listaMetasProductoDTOParaPdd = new ArrayList<>();
        PddNivelAtributoDTO nivelAtributo = sessionFacadeIP.consultarPddNivelAtributoPorId(peticion.getIdAtributo());
        consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdd(nivelAtributo);

        // Aqui obtenemos todos los datos de planificacion
        GenericoDTO listaPaAfsPlanificacionGenerica = sessionFacadePA.consultarTodosPlanificacionPorIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(listaPaAfsPlanificacionGenerica.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);

        // Variables de fechas
        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        String fechaActual = date.format(new Date());
        Date fecha = date.parse(fechaActual);

        // Auxiliares fechas
        Date fechaInicio;
        Date fechaFinal;

        // Fecha reporte
        Long idPlanificacion = 0L;

        // Aqui validamos la fecha de reporte que se encuentre actualmente abierta
        for (PaAfsPlanificacionDTO paAfsPlanificacionDTO : listaPaAfsPlanificacion) {

            if (StringUtils.isNotEmpty(paAfsPlanificacionDTO.getFechaInicioN2()) && StringUtils.isNotEmpty(paAfsPlanificacionDTO.getFechaFinN2())) {
                fechaInicio = date.parse(paAfsPlanificacionDTO.getFechaInicioN2());
                fechaFinal = date.parse(paAfsPlanificacionDTO.getFechaFinN2());

                if (fechaInicio.equals(fecha) || fechaFinal.equals(fecha) || (fechaInicio.before(fecha) && fechaFinal.after(fecha))) {
                    idPlanificacion = paAfsPlanificacionDTO.getIdPlanificacion();
                }
            }
        }

        // Lista auxiliar de respuesta
        List<PddMetaProductoDTO> listaRespuesta = new ArrayList<>();

        GenericoDTO listaPaIndSeguimientoGenerico;
        List<PaIndSeguimientoDTO> listaPaIndSeguimiento;

        // Variable aux
        boolean aux;

        // Listas simples
        ReglaNegocioLsDTO regla = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_IND_SEGUIMIENTO_VALIDADO);

        ParametroGeneralDTO parametroEntidadSDP = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP);

        if (!idPlanificacion.equals(0L)) {

            for (PddMetaProductoDTO pddMetaProductoDTO : listaMetasProductoDTOParaPdd) {

                GenericoDTO genericoSeguimientoMP = sessionFacadeIP.obtenerTodosPddMetaProductoSegPorIdMetaProducto(pddMetaProductoDTO.getIdMetaProducto());

                List<PddMetaProductoSegDTO> lista = objectMapper.convertValue(genericoSeguimientoMP.getLstObjectsDTO(), typeReferenceListPddMetaProductoSegDTO);

                Long finalIdPlanificacion = idPlanificacion;
                if (lista.stream().anyMatch(p -> p.getIdPlanificacion().equals(finalIdPlanificacion))) {
                    listaPaIndSeguimientoGenerico = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIdMetaProducto(pddMetaProductoDTO.getIdMetaProducto());
                    listaPaIndSeguimiento = objectMapper.convertValue(listaPaIndSeguimientoGenerico.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);

                    aux = false;
                    StringBuilder codigosEntidadesConcatenados = new StringBuilder();

                    for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaPaIndSeguimiento) {
                        if (!paIndSeguimientoDTO.getIdLsEstadoSeg().equals(regla.getValor())) {
                            if (!codigosEntidadesConcatenados.toString().contains(paIndSeguimientoDTO.getCodigoEntidad())) {
                                String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                                entidad.agregarToken(token.substring(6));
                                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + paIndSeguimientoDTO.getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                                });
                                EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);
                                String nombreEntidad;
                                if (parametroEntidadSDP.getArgumento().equals(entidadDTO.getCodigoDistrital())) {
                                    nombreEntidad = entidadDTO.getNombre();
                                } else {
                                    nombreEntidad = entidadDTO.getCodigoEntidad();
                                }
                                codigosEntidadesConcatenados.append(paIndSeguimientoDTO.getCodigoEntidad()).append("-").append(nombreEntidad).append(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                            }
                            aux = true;
                        }
                    }

                    if (aux) {
                        pddMetaProductoDTO.setCodigoEntidadConcatenado(appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(codigosEntidadesConcatenados.toString(), NHSPDDConstantes.CARACTER_PUNTOYCOMA));
                        listaRespuesta.add(pddMetaProductoDTO);
                    }
                } else {
                    listaPaIndSeguimientoGenerico = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIdMetaProducto(pddMetaProductoDTO.getIdMetaProducto());
                    listaPaIndSeguimiento = objectMapper.convertValue(listaPaIndSeguimientoGenerico.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);

                    aux = false;
                    StringBuilder codigosEntidadesConcatenados = new StringBuilder();

                    for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaPaIndSeguimiento) {
                        if (!paIndSeguimientoDTO.getIdLsEstadoSeg().equals(regla.getValor())) {
                            if (!codigosEntidadesConcatenados.toString().contains(paIndSeguimientoDTO.getCodigoEntidad())) {
                                String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                                entidad.agregarToken(token.substring(6));
                                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + paIndSeguimientoDTO.getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                                });
                                EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);
                                String nombreEntidad;
                                if (parametroEntidadSDP.getArgumento().equals(entidadDTO.getCodigoDistrital())) {
                                    nombreEntidad = entidadDTO.getNombre();
                                } else {
                                    nombreEntidad = entidadDTO.getCodigoEntidad();
                                }
                                codigosEntidadesConcatenados.append(paIndSeguimientoDTO.getCodigoEntidad()).append("-").append(nombreEntidad).append(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                            }
                        }
                    }
                    pddMetaProductoDTO.setCodigoEntidadConcatenado(appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(codigosEntidadesConcatenados.toString(), NHSPDDConstantes.CARACTER_PUNTOYCOMA));
                    listaRespuesta.add(pddMetaProductoDTO);
                }
            }
        }

        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO validarMetaProductoSinAvanceEntidadesSeguimientoPrograma(PddNivelAtributoDTO peticion) throws SpddExceptions, ParseException {

        // Aqui se llena la lista con todos los metaProductos relacionados al programa
        listaMetasProductoDTOParaPdd = new ArrayList<>();
        PddNivelAtributoDTO nivelAtributo = sessionFacadeIP.consultarPddNivelAtributoPorId(peticion.getIdAtributo());
        consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdd(nivelAtributo);

        // Aqui obtenemos todos los datos de planificacion
        GenericoDTO listaPaAfsPlanificacionGenerica = sessionFacadePA.consultarTodosPlanificacionPorIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(listaPaAfsPlanificacionGenerica.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);

        // Variables de fechas
        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        String fechaActual = date.format(new Date());
        Date fecha = date.parse(fechaActual);

        // Auxiliares fechas
        Date fechaInicio;
        Date fechaFinal;

        // Aqui validamos la fecha de reporte que se encuentre actualmente abierta
        for (PaAfsPlanificacionDTO paAfsPlanificacionDTO : listaPaAfsPlanificacion) {

            if (StringUtils.isNotEmpty(paAfsPlanificacionDTO.getFechaInicioN2()) && StringUtils.isNotEmpty(paAfsPlanificacionDTO.getFechaFinN2())) {
                fechaInicio = date.parse(paAfsPlanificacionDTO.getFechaInicioN2());
                fechaFinal = date.parse(paAfsPlanificacionDTO.getFechaFinN2());

                if (fechaInicio.equals(fecha) || fechaFinal.equals(fecha) || (fechaInicio.before(fecha) && fechaFinal.after(fecha))) {
                    paAfsPlanificacionDTO.getFechaReporte();
                }
            }
        }

        // Lista auxiliar de respuesta
        List<PddMetaProductoDTO> listaRespuesta = new ArrayList<>();

        GenericoDTO listaPaIndSeguimientoGenerico;
        List<PaIndSeguimientoDTO> listaPaIndSeguimiento;

        // Variable aux
        boolean aux;

        // Listas simples
        ReglaNegocioLsDTO reglaNegocioSinEstado = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_IP_SEGUIMIENTO_SIN_ESTADO);

        ReglaNegocioLsDTO reglaNegocioEnEjecucion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_ESTADO_EJECUCION);

        for (PddMetaProductoDTO pddMetaProductoDTO : listaMetasProductoDTOParaPdd) {
            listaPaIndSeguimientoGenerico = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIdMetaProducto(pddMetaProductoDTO.getIdMetaProducto());
            listaPaIndSeguimiento = objectMapper.convertValue(listaPaIndSeguimientoGenerico.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);

            aux = false;
            StringBuilder codigosEntidadesConcatenados = new StringBuilder();

            for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaPaIndSeguimiento) {
                if (paIndSeguimientoDTO.getIdLsEstadoSeg().equals(reglaNegocioSinEstado.getValor()) || paIndSeguimientoDTO.getIdLsEstadoSeg().equals(reglaNegocioEnEjecucion.getValor())) {
                    if (!codigosEntidadesConcatenados.toString().contains(paIndSeguimientoDTO.getCodigoEntidad())) {
                        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                        entidad.agregarToken(token.substring(6));
                        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + paIndSeguimientoDTO.getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });
                        EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);
                        codigosEntidadesConcatenados.append(paIndSeguimientoDTO.getCodigoEntidad()).append("-").append(entidadDTO.getCodigoEntidad()).append(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                    }
                    aux = true;
                }
            }

            if (aux) {
                pddMetaProductoDTO.setCodigoEntidadConcatenado(appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(codigosEntidadesConcatenados.toString(), NHSPDDConstantes.CARACTER_PUNTOYCOMA));
                listaRespuesta.add(pddMetaProductoDTO);
            }
        }

        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosPaActividadAsociadaPorFiltro(PaActividadAsociadaDTO peticion) throws SpddExceptions {
        List<PaActividadAsociadaDTO> listaPaActividadAsociadaDTO = new ArrayList<>();
        GenericoDTO respuesta = new GenericoDTO();
        GenericoDTO aux = sessionFacadeBP.consutarTodosBpProyInvActividadPorIdProyInversion(peticion.getIdProyInversion());
        List<BpProyInvActividadDTO> listaBpProyInvActividadDTO = objectMapper.convertValue(aux.getLstObjectsDTO(), typeReferenceListBpProyInvActividadDTO);
        sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInversion());
        Float totalPonderacion = 0f;
        for (BpProyInvActividadDTO bpProyInvActividadDTO : listaBpProyInvActividadDTO) {
            PaActividadAsociadaDTO filtro = new PaActividadAsociadaDTO();
            filtro.setIdActividad(bpProyInvActividadDTO.getIdActividad());
            filtro.setDescripcion(peticion.getDescripcion());
            PaActividadAsociadaDTO actividad = sessionFacadePA.obtenerPorIdActividadFiltro(filtro);

            if (actividad.getIdPaActividad() != null) {
                actividad.setConsecutivo(bpProyInvActividadDTO.getConsecutivo());
                actividad.setDescripcion(bpProyInvActividadDTO.getDescripcion());
                listaPaActividadAsociadaDTO.add(actividad);
                totalPonderacion += actividad.getPonderacion();
            }
        }
        respuesta.setTotalEntidadALPonderacion(totalPonderacion.doubleValue());
        if (listaPaActividadAsociadaDTO.isEmpty()) {
            respuesta.setLstObjectsDTO2(new ArrayList<>());
            GenericoDTO actividadesAsociadas = sessionFacadePA.obtenerTodosActividadAsociadaPorIdProyInversion(peticion.getIdProyInversion());
            List<PaActividadAsociadaDTO> listaActi = objectMapper.convertValue(actividadesAsociadas.getLstObjectsDTO(), typeReferenceListPaActividadAsociadaDTO);
            for (PaActividadAsociadaDTO paActividadAsociadaDTO : listaActi) {
                GenericoDTO listaUbi = sessionFacadePA.consultarUbicacionPorDenominacionYIdPaActividad(peticion.getDescripcion(), paActividadAsociadaDTO.getIdPaActividad());
                if (!listaUbi.getLstObjectsDTO().isEmpty()) {

                    respuesta.getLstObjectsDTO().add(paActividadAsociadaDTO);
                    respuesta.getLstObjectsDTO2().addAll(listaUbi.getLstObjectsDTO());
                }
            }
        } else {
            respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActividadAsociadaDTO));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosPaActividadAsociadaPorFiltroUbicacionInversion(PaActividadAsociadaDTO peticion) throws SpddExceptions {
        List<PaActividadAsociadaDTO> listaPaActividadAsociadaDTO = new ArrayList<>();
        GenericoDTO respuesta = new GenericoDTO();
        GenericoDTO aux = sessionFacadeBP.consutarTodosBpProyInvActividadPorIdProyInversion(peticion.getIdProyInversion());
        List<BpProyInvActividadDTO> listaBpProyInvActividadDTO = objectMapper.convertValue(aux.getLstObjectsDTO(), typeReferenceListBpProyInvActividadDTO);
        Float totalPonderacion = 0f;
        for (BpProyInvActividadDTO bpProyInvActividadDTO : listaBpProyInvActividadDTO) {

            PaActividadAsociadaDTO paActividadAsociadaDTO = sessionFacadePA.consultarPaActividadAsociadaPorIdActividad(bpProyInvActividadDTO.getIdActividad());
            if (paActividadAsociadaDTO.getIdPaActividad() != null) {
                totalPonderacion += paActividadAsociadaDTO.getPonderacion();
            }

            PaActividadAsociadaDTO filtro = new PaActividadAsociadaDTO();
            filtro.setIdActividad(bpProyInvActividadDTO.getIdActividad());
            filtro.setDescripcion(peticion.getDescripcion());
            PaActividadAsociadaDTO actividad = sessionFacadePA.obtenerPorIdActividadFiltroUbicacionInversion(filtro);

            if (actividad.getIdPaActividad() != null) {
                actividad.setConsecutivo(bpProyInvActividadDTO.getConsecutivo());
                actividad.setDescripcion(bpProyInvActividadDTO.getDescripcion());
                listaPaActividadAsociadaDTO.add(actividad);
            }
        }
        respuesta.setTotalEntidadALPonderacion(totalPonderacion.doubleValue());
        if (listaPaActividadAsociadaDTO.isEmpty()) {
            respuesta.setLstObjectsDTO2(new ArrayList<>());
            GenericoDTO actividadesAsociadas = sessionFacadePA.obtenerTodosActividadAsociadaPorIdProyInversion(peticion.getIdProyInversion());
            List<PaActividadAsociadaDTO> listaActi = objectMapper.convertValue(actividadesAsociadas.getLstObjectsDTO(), typeReferenceListPaActividadAsociadaDTO);
            for (PaActividadAsociadaDTO paActividadAsociadaDTO : listaActi) {
                GenericoDTO listaUbi = sessionFacadePA.consultarUbicacionPorDenominacionYIdPaActividad(peticion.getDescripcion(), paActividadAsociadaDTO.getIdPaActividad());
                if (!listaUbi.getLstObjectsDTO().isEmpty()) {

                    respuesta.getLstObjectsDTO().add(paActividadAsociadaDTO);
                    respuesta.getLstObjectsDTO2().addAll(listaUbi.getLstObjectsDTO());
                }
            }
        } else {
            respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActividadAsociadaDTO));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO proyectosDesactualizadosFichaEbi(String codigoEntidad, Integer idPlanDesarrollo, Long vigencia, boolean esAlcaldia) throws SpddExceptions, JsonProcessingException {
        String usuarioSesion = request.getHeader(NHSPDDConstantes.USUARIO_SESSION);
        GenericoDTO respuestaDTO = new GenericoDTO();
        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        proyecto.setCodigoEntidad(codigoEntidad);
        ReglaNegocioLsDTO estadoVigente = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE);
        PddDTO pdd;
        if (esAlcaldia) {
            proyecto.setIdPlanLocal(idPlanDesarrollo.longValue());
            PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(idPlanDesarrollo.longValue());
            pdd = sessionFacadeIP.consultarPddPorID(pdlDTO.getIdPlanDesarrollo());
        } else {
            proyecto.setIdPlanDesarrollo(idPlanDesarrollo.longValue());
            pdd = sessionFacadeIP.consultarPddPorID(idPlanDesarrollo.longValue());
        }
        proyecto.setVigencia(vigencia);

        proyecto.setUsuarioFiltroProyectos(usuarioSesion);
        GenericoDTO genericoProyectosPA = consultarTodosBpProyectoInversionRegistradosParaAsociarAPA(proyecto);
        List<BpProyectoInversionDTO> listaProyectosPA = objectMapper.convertValue(genericoProyectosPA.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO);
        AtomicReference<String> codigosProyectosDesactualizados = new AtomicReference<>("");
        listaProyectosPA.forEach(bpProyecto -> {
            if (bpProyecto.getVersionNueva() != null) {
                codigosProyectosDesactualizados.getAndUpdate(v -> v + "," + bpProyecto.getCodigoProyecto());
            }
        });
        String codigos = codigosProyectosDesactualizados.get();
        if (!StringUtils.isEmpty(codigos) && pdd.getIdLsEstadoPlan().equals(estadoVigente.getValor())) {
            codigos = codigos.substring(1);
            respuestaDTO.setMsgRespuesta(codigos);
            respuestaDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
        } else {
            respuestaDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        }
        return respuestaDTO;
    }

    @Override
    public GenericoDTO obtenerTemasTransversalesActividad(Long idPaActividad, Long idPlanAperturaAnterior) throws SpddExceptions {
        if (idPlanAperturaAnterior.equals(0L)) {
            return sessionFacadePA.obtenerTemasTransversalesActividad(idPaActividad);
        } else {
            return sessionFacadePA.obtenerTemasTransversalesActividadHis(idPaActividad, idPlanAperturaAnterior);
        }
    }

    /**
     * Metodo que permite obtener todos los meta productos relacionados a los
     * niveles atributos de nivel 2 del PDD que se asociaron al proyecto de
     * inversion. Este metodo es recursivo ya que dependindo del objeto que se le
     * pase como parametro determina el flujo o accion que debe tomar, ya que el PDD
     * nivel atributo tiene una relacion recursiva que pueden tener hijos de
     * diferente nivel, entonces se tiene que navegar recursivamente hasta llegar al
     * ultimo nivel atributo el cual contiene las meta resultados, y esta a su vez
     * contienen las meta productos que son las requeridas.
     *
     * @param obj objeto de tipo Object que representa el DTO el cual estoy tratando
     *            actualmente
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdd(Object obj) throws SpddExceptions {
        GenericoDTO hijos = new GenericoDTO();

        if (obj instanceof PddMetaProductoDTO) {
            if (((PddMetaProductoDTO) obj).getIdPddMrPdl() == null) {
                listaMetasProductoDTOParaPdd.add((PddMetaProductoDTO) obj);
            }

            return;
        } else if (obj instanceof BpProyInvAtribPddDTO) {
            PddNivelAtributoDTO pddNivelAtributoDTOAux = sessionFacadeIP.consultarPddNivelAtributoPorId(((BpProyInvAtribPddDTO) obj).getIdAtributo());
            consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdd(pddNivelAtributoDTOAux);
        } else if (obj instanceof PddNivelAtributoDTO) {
            if (((PddNivelAtributoDTO) obj).getProyectoEstrategico().equals(0L)) {
                PddNivelAtributoDTO pddNivelAtributoDTOAux = new PddNivelAtributoDTO();
                pddNivelAtributoDTOAux.setIdAtributoPadre(((PddNivelAtributoDTO) obj).getIdAtributo());
                hijos = sessionFacadeIP.consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(pddNivelAtributoDTOAux, null);
            } else {
                PddMetaResultadoDTO pddMetaResultadoDTOAux = new PddMetaResultadoDTO();
                pddMetaResultadoDTOAux.setIdProyEstrategico(((PddNivelAtributoDTO) obj).getIdAtributo());
                hijos = sessionFacadeIP.consultarPddMetaResultado(pddMetaResultadoDTOAux);
            }
        } else if (obj instanceof PddMetaResultadoDTO) {
            PddMetaProductoDTO pddMetaProductoDTOAux = new PddMetaProductoDTO();
            pddMetaProductoDTOAux.setIdMetaResultado(((PddMetaResultadoDTO) obj).getIdMetaResultado());
            hijos = sessionFacadeIP.consultarMetaProductoPorMR(pddMetaProductoDTOAux);
        }

        for (Object objAux : hijos.getLstObjectsDTO()) {
            consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdd(objAux);
        }

    }

    @Override
    public GenericoDTO consultarPotProyectoInstrumentoDTOPorFiltro(PotProyectoInstrumentoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta;
        respuesta = sessionFacadeIP.consultarPotProyectoInstrumentoDTOPorFiltro(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPaActUnicacionPorIdActividadyDireccion(PaActUbicacionDTO peticion) throws SpddExceptions {

        HashSet<PaActUbicacionDTO> listaDirecciones = new HashSet<>();
        GenericoDTO respuesta = new GenericoDTO();
        GenericoDTO aux = sessionFacadeBP.consutarTodosBpProyInvActividadPorIdProyInversion(peticion.getIdProyInv());
        List<BpProyInvActividadDTO> listaBpProyInvActividadDTO = objectMapper.convertValue(aux.getLstObjectsDTO(), typeReferenceListBpProyInvActividadDTO);
        for (BpProyInvActividadDTO bpProyInvActividadDTO : listaBpProyInvActividadDTO) {
            PaActividadAsociadaDTO paActividadAsociadaDTO = sessionFacadePA.consultarPaActividadAsociadaPorIdActividad(bpProyInvActividadDTO.getIdActividad());
            if (paActividadAsociadaDTO.getIdPaActividad() != null) {
                GenericoDTO listaUbicacionesGenerico = sessionFacadePA.obtenerPaActUnicacionPorIdActividadYDenominacionYDireccion(paActividadAsociadaDTO.getIdPaActividad(), peticion.getDireccion());
                List<PaActUbicacionDTO> listaUbicaciones = objectMapper.convertValue(listaUbicacionesGenerico.getLstObjectsDTO(), typeReferenceListPaActUbicacionDTO);

                for (PaActUbicacionDTO paActUbicacionDTO : listaUbicaciones) {
                    GenericoDTO respuestaVista = sessionFacadePA.consultarVistaUbicacion(paActUbicacionDTO.getIdPaUbicacion());
                    TypeReference<List<VistaDatosUbicacion>> typeVistaUbicacion = new TypeReference<List<VistaDatosUbicacion>>() {
                    };
                    List<VistaDatosUbicacion> vistaDatosUbicacion = objectMapper.convertValue(respuestaVista.getLstObjectsDTO(), typeVistaUbicacion);
                    if (vistaDatosUbicacion != null && !vistaDatosUbicacion.isEmpty()) {
                        paActUbicacionDTO.setStrNivelGeografico(vistaDatosUbicacion.get(0).getNivelGeografico());
                        String uprUpz = vistaDatosUbicacion.get(0).getUpr() != null ? vistaDatosUbicacion.get(0).getUpr() : vistaDatosUbicacion.get(0).getUpz();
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
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setLstObjectsDTO(new ArrayList<>(listaDirecciones));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;

    }

    @Override
    public FiltroPaDTO filtroActividades(FiltroPaDTO peticion) throws SpddExceptions {
        FiltroPaDTO respuesta = new FiltroPaDTO();
        List<PaActividadAsociadaDTO> listaActividades = new ArrayList<>();
        List<PaActUbicacionDTO> listaUbi = new ArrayList<>();
        String[] actividadesConcatenadas = peticion.getActividadesConcatenadas().split(";");
        List<String> actividadesC = Arrays.asList(actividadesConcatenadas);
        List<String> listaAux = new ArrayList<>(actividadesC);
        PaProyInvAsociadoDTO proyInvAsociadoDTO = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        respuesta.setTotalPonderacionProy(proyInvAsociadoDTO.getSumPond());
        String[] ubicaciones = peticion.getUbicacionesConcatenadas().split(";");
        List<String> ubicacionesConcatenadas = Arrays.asList(ubicaciones);
        actividadesC.forEach(x -> {
            if (!"".equals(x)) {
                PaActividadAsociadaDTO aux;
                try {
                    aux = sessionFacadePA.consultarPaActividadAsociadaPorIdPaActividad(Long.parseLong(x));
                    listaActividades.add(aux);
                } catch (NumberFormatException | SpddExceptions e) {
                    e.printStackTrace();
                }

            }
        });
        ubicacionesConcatenadas.forEach(ubi -> {
            if (!"".equals(ubi)) {
                GenericoDTO aux;
                try {

                    aux = sessionFacadeBP.consutarTodosBpProyInvActividadPorIdProyInversion(peticion.getIdProyInv());
                    List<BpProyInvActividadDTO> listaBpProyInvActividadDTO = objectMapper.convertValue(aux.getLstObjectsDTO(), typeReferenceListBpProyInvActividadDTO);
                    for (BpProyInvActividadDTO bpProyInvActividadDTO : listaBpProyInvActividadDTO) {
                        PaActividadAsociadaDTO paActividadAsociadaDTO;
                        paActividadAsociadaDTO = sessionFacadePA.consultarPaActividadAsociadaPorIdActividad(bpProyInvActividadDTO.getIdActividad());
                        if (paActividadAsociadaDTO.getIdPaActividad() != null) {
                            GenericoDTO listaUbicacionesGenerico;
                            listaUbicacionesGenerico = sessionFacadePA.obtenerPaActUnicacionPorIdActividadYDenominacionYDireccion(paActividadAsociadaDTO.getIdPaActividad(), ubi);
                            List<PaActUbicacionDTO> listaUbicaciones = objectMapper.convertValue(listaUbicacionesGenerico.getLstObjectsDTO(), typeReferenceListPaActUbicacionDTO);
                            if (!listaUbicaciones.isEmpty()) {
                                PaActUbicacionDTO auxUbi = objectMapper.convertValue(listaUbicaciones.get(0), typeReferencePaActUbicacionDTO);
                                listaUbi.add(auxUbi);
                                if (!listaAux.contains(auxUbi.getIdPaActividad().toString())) {
                                    PaActividadAsociadaDTO auxAct = sessionFacadePA.consultarPaActividadAsociadaPorIdPaActividad(auxUbi.getIdPaActividad());
                                    listaActividades.add(auxAct);
                                    listaAux.add(auxAct.getIdPaActividad().toString());
                                }

                            }

                        }
                    }
                } catch (SpddExceptions e2) {

                    e2.printStackTrace();
                }

            }
        });
        respuesta.setListaActividades(listaActividades);
        respuesta.setListaUbicaciones(listaUbi);
        return respuesta;

    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigen(PaActUbiDesagregaAnuaDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        ReglaNegocioLsDTO tipoProgramacionNormal = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_PROGRAMACION_NORMAL);
        ReglaNegocioLsDTO tipoProgramacionEjecucionReservas = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_EJECUCION_RESERVAS);
        ReglaNegocioLsDTO tipoProgramacionEntregaProducto = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_ENTREGA_PRODUCTO);
        ReglaNegocioLsDTO tipoProgramacionGestionProductos = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_GESTION_PRODUCTOS);
        ReglaNegocioLsDTO tipoProgramacionGestionRecursos = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_GESTION_RECURSOS);
        ReglaNegocioLsDTO tipoProgramacionVigenciaPosterior = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_PROGRAMADO_POSTERIOR);

        if (peticion.getIdPlanAperturaAnterior().equals(0L)) {
            PaActUbicacionDTO ubicacion = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(peticion.getIdPaUbicacion());
            PaActividadAsociadaDTO actividad = sessionFacadePA.consultarPaActividadAsociadaPorIdPaActividad(ubicacion.getIdPaActividad());
            List<PaActUbiDesagregaAnuaDTO> listaPaActUbiDesagregaAnua = sessionFacadePA.obtenerTodosPaActUbiDesagregaAnuaDTOPorIdPaUbicacion(peticion.getIdPaUbicacion());
            GenericoDTO listaPaActUbiDesagregacionGenerica;
            List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion;
            List<BigDecimal> totales = new ArrayList<>();
            totales.add(new BigDecimal("0"));
            totales.add(new BigDecimal("0"));
            BigDecimal totalMagnitud = new BigDecimal("0");
            BigDecimal totalRecursos = new BigDecimal("0");
            for (PaActUbiDesagregaAnuaDTO paActUbiDesagregaAnuaDTO : listaPaActUbiDesagregaAnua) {
                listaPaActUbiDesagregacionGenerica = sessionFacadePA.obtenerTodosPaActUbiDesagregacionPorIdDesagrega(paActUbiDesagregaAnuaDTO.getIdDesagrega());
                listaPaActUbiDesagregacion = objectMapper.convertValue(listaPaActUbiDesagregacionGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregacionDTO);
                if (peticion.getTipoPlanAccion() != null && peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION)) {
                    for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
                        if (paActUbiDesagregacionDTO.getMagnitud() != null && paActUbiDesagregaAnuaDTO.getMagnitud() != null) {
                            paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregaAnuaDTO.getMagnitud().add(paActUbiDesagregacionDTO.getMagnitud()));
                        } else if (paActUbiDesagregacionDTO.getMagnitud() != null) {
                            paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
                        }
                        if (paActUbiDesagregacionDTO.getRecursos() != null && paActUbiDesagregacionDTO.getVigencia().equals(paActUbiDesagregaAnuaDTO.getVigencia()))
                            paActUbiDesagregaAnuaDTO.setRecursos(paActUbiDesagregacionDTO.getRecursos());
                        if (paActUbiDesagregaAnuaDTO.getMagnitud() != null) {
                            totalMagnitud = totalMagnitud.add(paActUbiDesagregaAnuaDTO.getMagnitud());
                        }
                        if (paActUbiDesagregaAnuaDTO.getRecursos() != null) {
                            totalRecursos = totalRecursos.add(paActUbiDesagregaAnuaDTO.getRecursos());
                        }
                    }
                } else {
                    if (tipoProgramacionNormal.getValor().equals(actividad.getIdLsTipoProgr())) {
                        calcularAnualizacionNormal(totales, paActUbiDesagregaAnuaDTO, listaPaActUbiDesagregacion, peticion.getVigOrigen());
                    } else if (tipoProgramacionEjecucionReservas.getValor().equals(actividad.getIdLsTipoProgr())) {
                        calcularAnualizacionEjecucionReservas(totales, paActUbiDesagregaAnuaDTO, listaPaActUbiDesagregacion, peticion.getVigOrigen());
                    } else if (tipoProgramacionEntregaProducto.getValor().equals(actividad.getIdLsTipoProgr())) {
                        calcularAnualizacionEntregaProducto(totales, paActUbiDesagregaAnuaDTO, listaPaActUbiDesagregacion, peticion.getVigOrigen());
                    } else if (tipoProgramacionGestionProductos.getValor().equals(actividad.getIdLsTipoProgr())) {
                        calcularAnualizacionGestionProducto(totales, paActUbiDesagregaAnuaDTO, listaPaActUbiDesagregacion, peticion.getVigOrigen());
                    } else if (tipoProgramacionGestionRecursos.getValor().equals(actividad.getIdLsTipoProgr())) {
                        calcularAnualizacionGestionRecursos(totales, paActUbiDesagregaAnuaDTO, listaPaActUbiDesagregacion);
                    } else if (tipoProgramacionVigenciaPosterior.getValor().equals(actividad.getIdLsTipoProgr())) {
                        calcularAnualizacionVigenciaPosterior(totales, paActUbiDesagregaAnuaDTO, listaPaActUbiDesagregacion);
                    }
                }
            }
            List<PaActUbiDesagregaAnuaDTO2> listaPaActUbiDesagregaAnua2 = new ArrayList<>();
            if (peticion.getTipoPlanAccion() == null || !peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION)) {
                totalMagnitud = listaPaActUbiDesagregaAnua.stream().map(PaActUbiDesagregaAnuaDTO::getMagnitud).filter(Objects::nonNull).reduce(new BigDecimal(0), BigDecimal::add);
                totalRecursos = listaPaActUbiDesagregaAnua.stream().map(PaActUbiDesagregaAnuaDTO::getRecursos).filter(Objects::nonNull).reduce(new BigDecimal(0), BigDecimal::add);
            }
            final BigDecimal finalTotalMagnitud = totalMagnitud;
            final BigDecimal finalTotalRecursos = totalRecursos;
            listaPaActUbiDesagregaAnua.forEach(paActUbiDesagregaAnuaDTO -> {
                PaActUbiDesagregaAnuaDTO2 paActUbiDesagregaAnuaDTO2 = new PaActUbiDesagregaAnuaDTO2();
                paActUbiDesagregaAnuaDTO2.setIdDesagrega(paActUbiDesagregaAnuaDTO.getIdDesagrega());
                paActUbiDesagregaAnuaDTO2.setVigencia(paActUbiDesagregaAnuaDTO.getVigencia());
                paActUbiDesagregaAnuaDTO2.setIdPaUbicacion(paActUbiDesagregaAnuaDTO.getIdPaUbicacion());
                paActUbiDesagregaAnuaDTO2.setVigOrigen(paActUbiDesagregaAnuaDTO.getVigOrigen());
                paActUbiDesagregaAnuaDTO2.setVigencia1(paActUbiDesagregaAnuaDTO.getVigencia1());
                paActUbiDesagregaAnuaDTO2.setVigencia2(paActUbiDesagregaAnuaDTO.getVigencia2());
                paActUbiDesagregaAnuaDTO2.setMagnitud1(paActUbiDesagregaAnuaDTO.getMagnitud1() != null ? String.valueOf(paActUbiDesagregaAnuaDTO.getMagnitud1()) : null);
                paActUbiDesagregaAnuaDTO2.setMagnitud2(paActUbiDesagregaAnuaDTO.getMagnitud2() != null ? String.valueOf(paActUbiDesagregaAnuaDTO.getMagnitud2()) : null);
                paActUbiDesagregaAnuaDTO2.setRecursos1(paActUbiDesagregaAnuaDTO.getRecursos1() != null ? String.valueOf(paActUbiDesagregaAnuaDTO.getRecursos1()) : null);
                paActUbiDesagregaAnuaDTO2.setRecursos2(paActUbiDesagregaAnuaDTO.getRecursos2() != null ? String.valueOf(paActUbiDesagregaAnuaDTO.getRecursos2()) : null);
                paActUbiDesagregaAnuaDTO2.setRecursos(paActUbiDesagregaAnuaDTO.getRecursos() != null ? String.valueOf(paActUbiDesagregaAnuaDTO.getRecursos()) : null);
                paActUbiDesagregaAnuaDTO2.setMagnitud(paActUbiDesagregaAnuaDTO.getMagnitud() != null ? String.valueOf(paActUbiDesagregaAnuaDTO.getMagnitud()) : null);
                paActUbiDesagregaAnuaDTO2.setListaPaActUbiDesagregacionDTO(paActUbiDesagregaAnuaDTO.getListaPaActUbiDesagregacionDTO());
                paActUbiDesagregaAnuaDTO2.setMagnitud1(String.valueOf(finalTotalMagnitud));
                paActUbiDesagregaAnuaDTO2.setRecursos1(String.valueOf(finalTotalRecursos));
                listaPaActUbiDesagregaAnua2.add(paActUbiDesagregaAnuaDTO2);
            });
            respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbiDesagregaAnua2));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            PaActUbicacionHisDTO ubicacion = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacionHis(peticion.getIdPaUbicacion(), peticion.getIdPlanAperturaAnterior());
            if (ubicacion != null) {
                PaActividadAsociadaHisDTO actividad = sessionFacadePA.consultarPaActividadAsociadaPorIdPaActividadHis(ubicacion.getIdPaActividad(), peticion.getIdPlanAperturaAnterior());
                respuesta = sessionFacadePA.obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionHis(peticion.getIdPaUbicacion(), peticion.getIdPlanAperturaAnterior());
                List<PaActUbiDesagAnuaHisDTO> listaPaActUbiDesagregaAnua = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaActUbiDesagAnuaHisDTO);
                GenericoDTO listaPaActUbiDesagregacionGenerica;
                List<PaActUbiDesagregacHisDTO> listaPaActUbiDesagregacion;
                List<BigDecimal> totales = new ArrayList<>();
                totales.add(new BigDecimal("0"));
                totales.add(new BigDecimal("0"));
                BigDecimal totalMagnitud = new BigDecimal("0");
                BigDecimal totalRecursos = new BigDecimal("0");
                for (PaActUbiDesagAnuaHisDTO paActUbiDesagregaAnuaDTO : listaPaActUbiDesagregaAnua) {
                    listaPaActUbiDesagregacionGenerica = sessionFacadePA.obtenerTodosPaActUbiDesagregacionPorIdDesagregaHis(paActUbiDesagregaAnuaDTO.getIdDesagrega(), peticion.getIdPlanAperturaAnterior());
                    listaPaActUbiDesagregacion = objectMapper.convertValue(listaPaActUbiDesagregacionGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregacHisDTO);
                    if (peticion.getTipoPlanAccion() != null && peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION)) {
                        for (PaActUbiDesagregacHisDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
                            if (paActUbiDesagregacionDTO.getMagnitud() != null && paActUbiDesagregaAnuaDTO.getMagnitud() != null) {
                                paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregaAnuaDTO.getMagnitud().add(paActUbiDesagregacionDTO.getMagnitud()));
                            } else if (paActUbiDesagregacionDTO.getMagnitud() != null) {
                                paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
                            }
                            if (paActUbiDesagregacionDTO.getRecursos() != null && paActUbiDesagregacionDTO.getVigencia().equals(paActUbiDesagregaAnuaDTO.getVigencia()))
                                paActUbiDesagregaAnuaDTO.setRecursos(paActUbiDesagregacionDTO.getRecursos());
                            if (paActUbiDesagregaAnuaDTO.getMagnitud() != null) {
                                totalMagnitud = totalMagnitud.add(paActUbiDesagregaAnuaDTO.getMagnitud());
                            }
                            if (paActUbiDesagregaAnuaDTO.getRecursos() != null) {
                                totalRecursos = totalRecursos.add(paActUbiDesagregaAnuaDTO.getRecursos());
                            }
                        }
                    } else {
                        if (tipoProgramacionNormal.getValor().equals(actividad.getIdLsTipoProgr())) {
                            calcularAnualizacionNormalHis(totales, paActUbiDesagregaAnuaDTO, listaPaActUbiDesagregacion, peticion.getVigOrigen());
                        } else if (tipoProgramacionEjecucionReservas.getValor().equals(actividad.getIdLsTipoProgr())) {
                            calcularAnualizacionEjecucionReservasHis(totales, paActUbiDesagregaAnuaDTO, listaPaActUbiDesagregacion, peticion.getVigOrigen());
                        } else if (tipoProgramacionEntregaProducto.getValor().equals(actividad.getIdLsTipoProgr())) {
                            calcularAnualizacionEntregaProductoHis(totales, paActUbiDesagregaAnuaDTO, listaPaActUbiDesagregacion, peticion.getVigOrigen());
                        } else if (tipoProgramacionGestionProductos.getValor().equals(actividad.getIdLsTipoProgr())) {
                            calcularAnualizacionGestionProductoHis(totales, paActUbiDesagregaAnuaDTO, listaPaActUbiDesagregacion, peticion.getVigOrigen());
                        } else if (tipoProgramacionGestionRecursos.getValor().equals(actividad.getIdLsTipoProgr())) {
                            calcularAnualizacionGestionRecursosHis(totales, paActUbiDesagregaAnuaDTO, listaPaActUbiDesagregacion);
                        } else if (tipoProgramacionVigenciaPosterior.getValor().equals(actividad.getIdLsTipoProgr())) {
                            calcularAnualizacionVigenciaPosteriorHis(totales, paActUbiDesagregaAnuaDTO, listaPaActUbiDesagregacion, peticion.getVigOrigen());
                        }
                    }
                }
                List<PaActUbiDesagAnuaHisDTO2> listaPaActUbiDesagregaAnua2 = new ArrayList<>();
                if (peticion.getTipoPlanAccion() == null || !peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION)) {
                    totalMagnitud = totales.get(0);
                    totalRecursos = totales.get(1);
                }
                final BigDecimal finalTotalMagnitud = totalMagnitud;
                final BigDecimal finalTotalRecursos = totalRecursos;
                listaPaActUbiDesagregaAnua.forEach(paActUbiDesagregaAnuaDTO -> {
                    PaActUbiDesagAnuaHisDTO2 paActUbiDesagregaAnuaDTO2 = new PaActUbiDesagAnuaHisDTO2();
                    paActUbiDesagregaAnuaDTO2.setIdDesagrega(paActUbiDesagregaAnuaDTO.getIdDesagrega());
                    paActUbiDesagregaAnuaDTO2.setVigencia(paActUbiDesagregaAnuaDTO.getVigencia());
                    paActUbiDesagregaAnuaDTO2.setIdPaUbicacion(paActUbiDesagregaAnuaDTO.getIdPaUbicacion());
                    paActUbiDesagregaAnuaDTO2.setVigOrigen(paActUbiDesagregaAnuaDTO.getVigOrigen());
                    paActUbiDesagregaAnuaDTO2.setVigencia1(paActUbiDesagregaAnuaDTO.getVigencia1());
                    paActUbiDesagregaAnuaDTO2.setVigencia2(paActUbiDesagregaAnuaDTO.getVigencia2());
                    paActUbiDesagregaAnuaDTO2.setMagnitud1(paActUbiDesagregaAnuaDTO.getMagnitud1() != null ? String.valueOf(paActUbiDesagregaAnuaDTO.getMagnitud1()) : null);
                    paActUbiDesagregaAnuaDTO2.setMagnitud2(paActUbiDesagregaAnuaDTO.getMagnitud2() != null ? String.valueOf(paActUbiDesagregaAnuaDTO.getMagnitud2()) : null);
                    paActUbiDesagregaAnuaDTO2.setRecursos1(paActUbiDesagregaAnuaDTO.getRecursos1() != null ? String.valueOf(paActUbiDesagregaAnuaDTO.getRecursos1()) : null);
                    paActUbiDesagregaAnuaDTO2.setRecursos2(paActUbiDesagregaAnuaDTO.getRecursos2() != null ? String.valueOf(paActUbiDesagregaAnuaDTO.getRecursos2()) : null);
                    paActUbiDesagregaAnuaDTO2.setRecursos(paActUbiDesagregaAnuaDTO.getRecursos() != null ? String.valueOf(paActUbiDesagregaAnuaDTO.getRecursos()) : null);
                    paActUbiDesagregaAnuaDTO2.setMagnitud(paActUbiDesagregaAnuaDTO.getMagnitud() != null ? String.valueOf(paActUbiDesagregaAnuaDTO.getMagnitud()) : null);
                    paActUbiDesagregaAnuaDTO2.setListaPaActUbiDesagregacionDTO(paActUbiDesagregaAnuaDTO.getListaPaActUbiDesagregacionDTO());
                    paActUbiDesagregaAnuaDTO2.setMagnitud1(String.valueOf(finalTotalMagnitud));
                    paActUbiDesagregaAnuaDTO2.setRecursos1(String.valueOf(finalTotalRecursos));
                    listaPaActUbiDesagregaAnua2.add(paActUbiDesagregaAnuaDTO2);
                });
                respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbiDesagregaAnua2));
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
            }
        }
        List<PaActUbiDesagregacionDTO> desagregaciones = sessionFacadePA.obtenerDesagregacionPorUbicacionVigenciaSoloReservas(peticion.getIdPaUbicacion(), peticion.getVigOrigen());
        respuesta.setBooleanGeneral(desagregaciones != null && !desagregaciones.isEmpty());
        return respuesta;
    }

    /**
     * Método que realiza el calculo de magnitudes para la tabla de Anualización en programación Normal
     *
     * @param totales                    total de magnitud para calcular
     * @param paActUbiDesagregaAnuaDTO   desagregación anual
     * @param listaPaActUbiDesagregacion lista de desagregaciones
     * @param vigencia                   vigencia para cumplir las reglas descritas para Programación Normal
     */
    private void calcularAnualizacionNormal(List<BigDecimal> totales, PaActUbiDesagregaAnuaDTO paActUbiDesagregaAnuaDTO, List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion, Long vigencia) {
        Long vigenciaAnterior = vigencia - 1L;
        BigDecimal sumatoriaMagnitudes = new BigDecimal("0");
        for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
            PaActUbiDesagregacionDTO paActUbiDesagregacionAnteriorDTO = listaPaActUbiDesagregacion.get(0);
            if (paActUbiDesagregacionDTO.getVigencia().equals(vigenciaAnterior) && paActUbiDesagregacionDTO.getMagnitud() != null) {
                sumatoriaMagnitudes = sumatoriaMagnitudes.add(paActUbiDesagregacionDTO.getMagnitud());
                paActUbiDesagregaAnuaDTO.setMagnitud(sumatoriaMagnitudes);
            }
            if (paActUbiDesagregacionDTO.getVigencia().equals(vigencia)) {
                //Magnitud y recursos para las dos vigencias
                if ((paActUbiDesagregacionAnteriorDTO.getMagnitud() != null || paActUbiDesagregacionAnteriorDTO.getRecursos() != null) && (paActUbiDesagregacionDTO.getMagnitud() != null || paActUbiDesagregacionDTO.getRecursos() != null)) {
                    if (paActUbiDesagregacionDTO.getMagnitud() != null) {
                        sumatoriaMagnitudes = paActUbiDesagregacionDTO.getMagnitud().add(sumatoriaMagnitudes);
                        paActUbiDesagregaAnuaDTO.setMagnitud(sumatoriaMagnitudes);
                    } else if (paActUbiDesagregacionAnteriorDTO.getMagnitud() != null) {
                        paActUbiDesagregaAnuaDTO.setMagnitud(sumatoriaMagnitudes);
                    }
                    //Magnitud y recursos del año anterior
                } else if ((paActUbiDesagregacionAnteriorDTO.getMagnitud() != null || paActUbiDesagregacionAnteriorDTO.getRecursos() != null) && paActUbiDesagregacionDTO.getMagnitud() == null && paActUbiDesagregacionDTO.getRecursos() == null) {
                    paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
                    //Magnitud y recursos de la vigencia actual y recursos de la vigencia anterior
                } else if (paActUbiDesagregacionAnteriorDTO.getMagnitud() == null && paActUbiDesagregacionAnteriorDTO.getRecursos() != null && (paActUbiDesagregacionDTO.getMagnitud() != null || paActUbiDesagregacionDTO.getRecursos() != null)) {
                    paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
                    //Magnitud y recursos de la vigencia actual
                } else if (paActUbiDesagregacionAnteriorDTO.getMagnitud() == null && paActUbiDesagregacionAnteriorDTO.getRecursos() == null && (paActUbiDesagregacionDTO.getMagnitud() != null || paActUbiDesagregacionDTO.getRecursos() != null)) {
                    paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
                }
            } else {
                paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
            }
            paActUbiDesagregaAnuaDTO.setRecursos(paActUbiDesagregacionDTO.getRecursos());
            if (paActUbiDesagregaAnuaDTO.getMagnitud() != null) {
                totales.set(0, totales.get(0).add(paActUbiDesagregaAnuaDTO.getMagnitud()));
            }
            if (paActUbiDesagregaAnuaDTO.getRecursos() != null) {
                totales.set(1, totales.get(1).add(paActUbiDesagregaAnuaDTO.getRecursos()));
            }
        }
    }

    /**
     * Método que realiza el calculo de magnitudes para la tabla de Anualización en programación ejecución reservas
     * o entrega de producto (ya que los cálculos son iguales)
     *
     * @param totales                    total de magnitud para calcular
     * @param paActUbiDesagregaAnuaDTO   desagregación anual
     * @param listaPaActUbiDesagregacion lista de desagregaciones
     * @param vigencia                   vigencia para cumplir las reglas descritas
     */
    private void calcularAnualizacionEjecucionReservas(List<BigDecimal> totales, PaActUbiDesagregaAnuaDTO paActUbiDesagregaAnuaDTO, List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion, Long vigencia) {
        for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
            if (paActUbiDesagregacionDTO.getVigencia().equals(vigencia)) {
                paActUbiDesagregaAnuaDTO.setMagnitud(null);
                paActUbiDesagregaAnuaDTO.setRecursos(null);
            } else {
                paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
                paActUbiDesagregaAnuaDTO.setRecursos(paActUbiDesagregacionDTO.getRecursos());
            }
            if (paActUbiDesagregaAnuaDTO.getMagnitud() != null) {
                totales.set(0, totales.get(0).add(paActUbiDesagregaAnuaDTO.getMagnitud()));
            }
            if (paActUbiDesagregaAnuaDTO.getRecursos() != null) {
                totales.set(1, totales.get(1).add(paActUbiDesagregaAnuaDTO.getRecursos()));
            }
        }
    }

    /**
     * Método que realiza el calculo de magnitudes para la tabla de Anualización en programación ejecución reservas
     * o entrega de producto (ya que los cálculos son iguales)
     *
     * @param totales                    total de magnitud para calcular
     * @param paActUbiDesagregaAnuaDTO   desagregación anual
     * @param listaPaActUbiDesagregacion lista de desagregaciones
     * @param vigencia                   vigencia para cumplir las reglas descritas
     */
    private void calcularAnualizacionEntregaProducto(List<BigDecimal> totales, PaActUbiDesagregaAnuaDTO paActUbiDesagregaAnuaDTO, List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion, Long vigencia) {
        for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
            if (paActUbiDesagregacionDTO.getMagnitud() != null) {
                totales.set(0, totales.get(0).add(paActUbiDesagregacionDTO.getMagnitud()));
                paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
            }
            if (paActUbiDesagregacionDTO.getRecursos() != null) {
                totales.set(1, totales.get(1).add(paActUbiDesagregacionDTO.getRecursos()));
                paActUbiDesagregaAnuaDTO.setRecursos(paActUbiDesagregacionDTO.getRecursos());
            }
        }
    }

    /**
     * Método que realiza el calculo de magnitudes para la tabla de Anualización en programación gestión de productos
     *
     * @param totales                    total de magnitud para calcular
     * @param paActUbiDesagregaAnuaDTO   desagregación anual
     * @param listaPaActUbiDesagregacion lista de desagregaciones
     * @param vigencia                   vigencia para cumplir las reglas descritas
     */
    private void calcularAnualizacionGestionProducto(List<BigDecimal> totales, PaActUbiDesagregaAnuaDTO paActUbiDesagregaAnuaDTO, List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion, Long vigencia) {
        Long vigenciaAnterior = vigencia - 1L;
        for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
            if (paActUbiDesagregacionDTO.getVigencia().equals(vigenciaAnterior)) {
                paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
                paActUbiDesagregaAnuaDTO.setRecursos(paActUbiDesagregacionDTO.getRecursos());
            }
            if (paActUbiDesagregacionDTO.getVigencia().equals(vigencia)) {
                paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
                paActUbiDesagregaAnuaDTO.setRecursos(paActUbiDesagregacionDTO.getRecursos());
            } else {
                paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
            }
            if (paActUbiDesagregaAnuaDTO.getMagnitud() != null) {
                totales.set(0, totales.get(0).add(paActUbiDesagregaAnuaDTO.getMagnitud()));
            }
            if (paActUbiDesagregaAnuaDTO.getRecursos() != null) {
                totales.set(1, totales.get(1).add(paActUbiDesagregaAnuaDTO.getRecursos()));
            }
        }
    }

    /**
     * Método que realiza el calculo de magnitudes para la tabla de Anualización en programación gestión de recursos
     *
     * @param totales                    total de magnitud para calcular
     * @param paActUbiDesagregaAnuaDTO   desagregación anual
     * @param listaPaActUbiDesagregacion lista de desagregaciones
     */
    private void calcularAnualizacionGestionRecursos(List<BigDecimal> totales, PaActUbiDesagregaAnuaDTO paActUbiDesagregaAnuaDTO, List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion) {
        for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
            paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
            paActUbiDesagregaAnuaDTO.setRecursos(paActUbiDesagregacionDTO.getRecursos());
            if (paActUbiDesagregaAnuaDTO.getMagnitud() != null) {
                totales.set(0, totales.get(0).add(paActUbiDesagregaAnuaDTO.getMagnitud()));
            }
            if (paActUbiDesagregaAnuaDTO.getRecursos() != null) {
                totales.set(1, totales.get(1).add(paActUbiDesagregaAnuaDTO.getRecursos()));
            }
        }
    }

    /**
     * Método que realiza el calculo de magnitudes para la tabla de Anualización en programación vigencia posterior
     *
     * @param totales                    total de magnitud para calcular
     * @param paActUbiDesagregaAnuaDTO   desagregación anual
     * @param listaPaActUbiDesagregacion lista de desagregaciones
     */
    private void calcularAnualizacionVigenciaPosterior(List<BigDecimal> totales, PaActUbiDesagregaAnuaDTO paActUbiDesagregaAnuaDTO, List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion) {
        for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
            paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
            paActUbiDesagregaAnuaDTO.setRecursos(paActUbiDesagregacionDTO.getRecursos());
            if (paActUbiDesagregaAnuaDTO.getMagnitud() != null) {
                totales.set(0, totales.get(0).add(paActUbiDesagregaAnuaDTO.getMagnitud()));
            }
            if (paActUbiDesagregaAnuaDTO.getRecursos() != null) {
                totales.set(1, totales.get(1).add(paActUbiDesagregaAnuaDTO.getRecursos()));
            }
        }
    }


    //**********************************HISTORICAS******************************//

    /**
     * Método que realiza el calculo de magnitudes para la tabla de Anualización en programación Normal
     *
     * @param totales                    total de magnitud para calcular
     * @param paActUbiDesagregaAnuaDTO   desagregación anual
     * @param listaPaActUbiDesagregacion lista de desagregaciones
     * @param vigencia                   vigencia para cumplir las reglas descritas para Programación Normal
     */
    private void calcularAnualizacionNormalHis(List<BigDecimal> totales, PaActUbiDesagAnuaHisDTO paActUbiDesagregaAnuaDTO, List<PaActUbiDesagregacHisDTO> listaPaActUbiDesagregacion, Long vigencia) {
        Long vigenciaAnterior = vigencia - 1L;
        BigDecimal sumatoriaMagnitudes = new BigDecimal("0");
        for (PaActUbiDesagregacHisDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
            PaActUbiDesagregacHisDTO paActUbiDesagregacionAnteriorDTO = listaPaActUbiDesagregacion.get(0);
            if (paActUbiDesagregacionDTO.getVigencia().equals(vigenciaAnterior) && paActUbiDesagregacionDTO.getMagnitud() != null) {
                sumatoriaMagnitudes = sumatoriaMagnitudes.add(paActUbiDesagregacionDTO.getMagnitud());
                paActUbiDesagregaAnuaDTO.setMagnitud(sumatoriaMagnitudes);
            }
            if (paActUbiDesagregacionDTO.getVigencia().equals(vigencia)) {
                //Magnitud y recursos para las dos vigencias
                if ((paActUbiDesagregacionAnteriorDTO.getMagnitud() != null || paActUbiDesagregacionAnteriorDTO.getRecursos() != null) && (paActUbiDesagregacionDTO.getMagnitud() != null || paActUbiDesagregacionDTO.getRecursos() != null)) {
                    if (paActUbiDesagregacionDTO.getMagnitud() != null) {
                        sumatoriaMagnitudes = paActUbiDesagregacionDTO.getMagnitud().add(sumatoriaMagnitudes);
                        paActUbiDesagregaAnuaDTO.setMagnitud(sumatoriaMagnitudes);
                    } else if (paActUbiDesagregacionAnteriorDTO.getMagnitud() != null) {
                        paActUbiDesagregaAnuaDTO.setMagnitud(sumatoriaMagnitudes);
                    }
                    //Magnitud y recursos del año anterior
                } else if ((paActUbiDesagregacionAnteriorDTO.getMagnitud() != null || paActUbiDesagregacionAnteriorDTO.getRecursos() != null) && paActUbiDesagregacionDTO.getMagnitud() == null && paActUbiDesagregacionDTO.getRecursos() == null) {
                    paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
                    //Magnitud y recursos de la vigencia actual y recursos de la vigencia anterior
                } else if (paActUbiDesagregacionAnteriorDTO.getMagnitud() == null && paActUbiDesagregacionAnteriorDTO.getRecursos() != null && (paActUbiDesagregacionDTO.getMagnitud() != null || paActUbiDesagregacionDTO.getRecursos() != null)) {
                    paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
                    //Magnitud y recursos de la vigencia actual
                } else if (paActUbiDesagregacionAnteriorDTO.getMagnitud() == null && paActUbiDesagregacionAnteriorDTO.getRecursos() == null && (paActUbiDesagregacionDTO.getMagnitud() != null || paActUbiDesagregacionDTO.getRecursos() != null)) {
                    paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
                }
            } else {
                paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
            }
            paActUbiDesagregaAnuaDTO.setRecursos(paActUbiDesagregacionDTO.getRecursos());
            if (paActUbiDesagregaAnuaDTO.getMagnitud() != null) {
                totales.set(0, totales.get(0).add(paActUbiDesagregaAnuaDTO.getMagnitud()));
            }
            if (paActUbiDesagregaAnuaDTO.getRecursos() != null) {
                totales.set(1, totales.get(1).add(paActUbiDesagregaAnuaDTO.getRecursos()));
            }
        }
    }

    /**
     * Método que realiza el calculo de magnitudes para la tabla de Anualización en programación ejecución reservas
     * o entrega de producto (ya que los cálculos son iguales)
     *
     * @param totales                    total de magnitud para calcular
     * @param paActUbiDesagregaAnuaDTO   desagregación anual
     * @param listaPaActUbiDesagregacion lista de desagregaciones
     * @param vigencia                   vigencia para cumplir las reglas descritas
     */
    private void calcularAnualizacionEjecucionReservasHis(List<BigDecimal> totales, PaActUbiDesagAnuaHisDTO paActUbiDesagregaAnuaDTO, List<PaActUbiDesagregacHisDTO> listaPaActUbiDesagregacion, Long vigencia) {
        for (PaActUbiDesagregacHisDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
            if (paActUbiDesagregacionDTO.getVigencia().equals(vigencia)) {
                paActUbiDesagregaAnuaDTO.setMagnitud(null);
                paActUbiDesagregaAnuaDTO.setRecursos(null);
            } else {
                paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
                paActUbiDesagregaAnuaDTO.setRecursos(paActUbiDesagregacionDTO.getRecursos());
            }
            if (paActUbiDesagregaAnuaDTO.getMagnitud() != null) {
                totales.set(0, totales.get(0).add(paActUbiDesagregaAnuaDTO.getMagnitud()));
            }
            if (paActUbiDesagregaAnuaDTO.getRecursos() != null) {
                totales.set(1, totales.get(1).add(paActUbiDesagregaAnuaDTO.getRecursos()));
            }
        }
    }

    /**
     * Método que realiza el calculo de magnitudes para la tabla de Anualización en programación ejecución reservas
     * o entrega de producto (ya que los cálculos son iguales)
     *
     * @param totales                    total de magnitud para calcular
     * @param paActUbiDesagregaAnuaDTO   desagregación anual
     * @param listaPaActUbiDesagregacion lista de desagregaciones
     * @param vigencia                   vigencia para cumplir las reglas descritas
     */
    private void calcularAnualizacionEntregaProductoHis(List<BigDecimal> totales, PaActUbiDesagAnuaHisDTO paActUbiDesagregaAnuaDTO, List<PaActUbiDesagregacHisDTO> listaPaActUbiDesagregacion, Long vigencia) {
        for (PaActUbiDesagregacHisDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
            if (paActUbiDesagregacionDTO.getMagnitud() != null) {
                paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
                totales.set(0, totales.get(0).add(paActUbiDesagregaAnuaDTO.getMagnitud()));
            }
            if (paActUbiDesagregacionDTO.getRecursos() != null) {
                totales.set(1, totales.get(1).add(paActUbiDesagregacionDTO.getRecursos()));
                paActUbiDesagregaAnuaDTO.setRecursos(paActUbiDesagregacionDTO.getRecursos());
            }
        }
    }

    /**
     * Método que realiza el calculo de magnitudes para la tabla de Anualización en programación gestión de productos
     *
     * @param totales                    total de recursos para calcular
     * @param paActUbiDesagregaAnuaDTO   desagregación anual
     * @param listaPaActUbiDesagregacion lista de desagregaciones
     * @param vigencia                   vigencia para cumplir las reglas descritas
     */
    private void calcularAnualizacionGestionProductoHis(List<BigDecimal> totales, PaActUbiDesagAnuaHisDTO paActUbiDesagregaAnuaDTO, List<PaActUbiDesagregacHisDTO> listaPaActUbiDesagregacion, Long vigencia) {
        Long vigenciaAnterior = vigencia - 1L;
        BigDecimal sumatoriaMagnitudes = new BigDecimal("0");
        BigDecimal sumatoriaRecursos = new BigDecimal("0");
        for (PaActUbiDesagregacHisDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
            if (paActUbiDesagregacionDTO.getVigencia().equals(vigenciaAnterior)) {
                sumatoriaMagnitudes = sumatoriaMagnitudes.add(paActUbiDesagregacionDTO.getMagnitud() == null ? new BigDecimal(0) : paActUbiDesagregacionDTO.getMagnitud());
                sumatoriaRecursos = sumatoriaRecursos.add(paActUbiDesagregacionDTO.getRecursos() == null ? new BigDecimal(0) : paActUbiDesagregacionDTO.getRecursos());
                paActUbiDesagregaAnuaDTO.setRecursos(sumatoriaRecursos);
                paActUbiDesagregaAnuaDTO.setMagnitud(sumatoriaMagnitudes);
            }
            if (paActUbiDesagregacionDTO.getVigencia().equals(vigencia)) {
                sumatoriaMagnitudes = sumatoriaMagnitudes.add(paActUbiDesagregacionDTO.getMagnitud() == null ? new BigDecimal(0) : paActUbiDesagregacionDTO.getMagnitud());
                sumatoriaRecursos = sumatoriaRecursos.add(paActUbiDesagregacionDTO.getRecursos() == null ? new BigDecimal(0) : paActUbiDesagregacionDTO.getRecursos());
                paActUbiDesagregaAnuaDTO.setMagnitud(sumatoriaMagnitudes);
                paActUbiDesagregaAnuaDTO.setRecursos(sumatoriaRecursos);
            } else {
                paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
            }
            if (paActUbiDesagregaAnuaDTO.getMagnitud() != null) {
                totales.set(0, totales.get(0).add(paActUbiDesagregaAnuaDTO.getMagnitud()));
            }
            if (paActUbiDesagregaAnuaDTO.getRecursos() != null) {
                totales.set(1, totales.get(1).add(paActUbiDesagregaAnuaDTO.getRecursos()));
            }
        }
    }

    /**
     * Método que realiza el calculo de magnitudes para la tabla de Anualización en programación gestión de recursos
     *
     * @param totales                    total de recursos para calcular
     * @param paActUbiDesagregaAnuaDTO   desagregación anual
     * @param listaPaActUbiDesagregacion lista de desagregaciones
     */
    private void calcularAnualizacionGestionRecursosHis(List<BigDecimal> totales, PaActUbiDesagAnuaHisDTO paActUbiDesagregaAnuaDTO, List<PaActUbiDesagregacHisDTO> listaPaActUbiDesagregacion) {
        for (PaActUbiDesagregacHisDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
            paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
            paActUbiDesagregaAnuaDTO.setRecursos(paActUbiDesagregacionDTO.getRecursos());
            if (paActUbiDesagregaAnuaDTO.getMagnitud() != null) {
                totales.set(0, totales.get(0).add(paActUbiDesagregaAnuaDTO.getMagnitud()));
            }
            if (paActUbiDesagregaAnuaDTO.getRecursos() != null) {
                totales.set(1, totales.get(1).add(paActUbiDesagregaAnuaDTO.getRecursos()));
            }
        }
    }

    /**
     * Método que realiza el calculo de magnitudes para la tabla de Anualización en programación vigencia posterior
     *
     * @param totales                    total de recursos para calcular
     * @param paActUbiDesagregaAnuaDTO   desagregación anual
     * @param listaPaActUbiDesagregacion lista de desagregaciones
     * @param vigencia                   vigencia para cumplir las reglas descritas
     */
    private void calcularAnualizacionVigenciaPosteriorHis(List<BigDecimal> totales, PaActUbiDesagAnuaHisDTO paActUbiDesagregaAnuaDTO, List<PaActUbiDesagregacHisDTO> listaPaActUbiDesagregacion, Long vigencia) {
        Long vigenciaAnterior = vigencia - 1L;
        for (PaActUbiDesagregacHisDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
            if (paActUbiDesagregacionDTO.getVigencia().equals(vigencia) || paActUbiDesagregacionDTO.getVigencia().equals(vigenciaAnterior)) {
                paActUbiDesagregaAnuaDTO.setMagnitud(null);
                paActUbiDesagregaAnuaDTO.setRecursos(null);
            } else {
                paActUbiDesagregaAnuaDTO.setMagnitud(paActUbiDesagregacionDTO.getMagnitud());
                paActUbiDesagregaAnuaDTO.setRecursos(paActUbiDesagregacionDTO.getRecursos());
            }
            if (paActUbiDesagregaAnuaDTO.getMagnitud() != null) {
                totales.set(0, totales.get(0).add(paActUbiDesagregaAnuaDTO.getMagnitud()));
            }
            if (paActUbiDesagregaAnuaDTO.getRecursos() != null) {
                totales.set(1, totales.get(1).add(paActUbiDesagregaAnuaDTO.getRecursos()));
            }
        }
    }

    // ------------------ Programacion - Cronograma ----------------------------//

    @Override
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigencia(Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta;
        if (idPlanAperturaAnterior.equals(0L)) {
            respuesta = obtenerActividadesPorTarea(sessionFacadePA.obtenerPonderacionDeTareasPorProyectoInversion(idProyInversion));
        } else {
            respuesta = obtenerActividadesPorTareaHis(sessionFacadePA.obtenerPonderacionDeTareasPorProyectoInversionHis(idProyInversion, idPlanAperturaAnterior), idPlanAperturaAnterior);
        }
        if (respuesta.getLstObjectsDTO() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION, PaqueteMensajeEnum.ERRORES, null));
        }
        //Se verifica que el proyecto tenga ponderación desde Ubicación de la inversión
        PaProyInvAsociadoDTO paProyInvAsociadoDTO = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInversion);
        respuesta.setBooleanGeneral(paProyInvAsociadoDTO != null && paProyInvAsociadoDTO.getPonderacion() != null);
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasDesagregar(Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanAperturaAnterior) throws SpddExceptions {

        GenericoDTO respuesta;
        GenericoDTO resultado;
        if (idPlanAperturaAnterior.equals(0L)) {
            respuesta = obtenerActividadesPorTarea(sessionFacadePA.obtenerPonderacionDeTareasDesagregarSinVigencia(idProyInversion, idTipoTarea, idLsEstadoTarea));
            resultado = obtenerFormatoDeCodigoTarea(respuesta);
        } else {
            respuesta = obtenerActividadesPorTarea(sessionFacadePA.obtenerPonderacionDeTareasDesagregarSinVigenciaHis(idProyInversion, idTipoTarea, idLsEstadoTarea, idPlanAperturaAnterior));
            resultado = obtenerFormatoDeCodigoTareaHis(respuesta, idPlanAperturaAnterior);
        }
        if (resultado.getLstObjectsDTO() != null) {
            resultado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            resultado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            resultado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            resultado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION, PaqueteMensajeEnum.ERRORES, null));
        }

        return resultado;
    }

    @Override
    public GenericoDTO consultarTareaPorTareaPadre(Long idTareaPadre, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta;
        if (idPlanAperturaAnterior.equals(0L)) {
            respuesta = obtenerActividadesPorTarea(sessionFacadePA.consultarTareaPorTareaPadre(idTareaPadre));
        } else {
            respuesta = obtenerActividadesPorTareaHis(sessionFacadePA.consultarTareaPorTareaPadreHis(idTareaPadre, idPlanAperturaAnterior), idPlanAperturaAnterior);
        }
        if (respuesta.getLstObjectsDTO() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION, PaqueteMensajeEnum.ERRORES, null));
        }
        return respuesta;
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
        List<PaCronogramaTareaDTO> listaCronograma = objectMapper.convertValue(genericoDTO.getLstObjectsDTO(), typeReferenceListPaCronogramaTareaDTO);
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
                    codigoNuevo = arreglo[2] + NHSPDDConstantes.CARACTER_PUNTO + arreglo[1] + NHSPDDConstantes.CARACTER_PUNTO + arreglo[0];
                } else {
                    codigoNuevo = arreglo[1] + NHSPDDConstantes.CARACTER_PUNTO + arreglo[0];
                }
                dto.setStringCodigo(codigoNuevo);
            }

        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaCronograma));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Formato De Codigo TareaHis
     *
     * @param genericoDTO            objeto de tipo GenericoDTO que contiene la informacion para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del plan de apertura anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    private GenericoDTO obtenerFormatoDeCodigoTareaHis(GenericoDTO genericoDTO, Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaHisDTO> listaCronograma = objectMapper.convertValue(genericoDTO.getLstObjectsDTO(), typeReferenceListPaCronogramaTareaHisDTO);
        for (PaCronogramaTareaHisDTO dto : listaCronograma) {
            String concatenador = "";
            StringBuilder builder = new StringBuilder("");
            PaCronogramaTareaHisDTO aux = dto;
            while (aux.getIdTareaPadre() != null) {
                builder.append(String.format("%s%s", concatenador, aux.getCodigoTarea().toString()));
                aux = sessionFacadePA.consultarCronogramaTareaPorIdHis(aux.getIdTareaPadre(), idPlanAperturaAnterior);
                concatenador = NHSPDDConstantes.CARACTER_PUNTO;
            }

            if (builder.toString().equals("")) {
                dto.setStringCodigo(aux.getCodigoTarea().toString());
            } else {
                String codigoNuevo = "";
                builder.append(String.format("%s%s", concatenador, aux.getCodigoTarea().toString()));

                String[] arreglo = builder.toString().split("\\.");
                if (arreglo.length > 2) {
                    codigoNuevo = arreglo[2] + NHSPDDConstantes.CARACTER_PUNTO + arreglo[1] + NHSPDDConstantes.CARACTER_PUNTO + arreglo[0];
                } else {
                    codigoNuevo = arreglo[1] + NHSPDDConstantes.CARACTER_PUNTO + arreglo[0];
                }
                dto.setStringCodigo(codigoNuevo);
            }

        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaCronograma));
        return respuesta;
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
        List<PaCronogramaTareaDTO> listaCronogramaTarea = objectMapper.convertValue(genericoDto.getLstObjectsDTO(), typeCronogramaTarea);
        for (PaCronogramaTareaDTO cronogramaTarea : listaCronogramaTarea) {
            List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto = sessionFacadePA.consultarCronogramaTareaActividadPorTarea(cronogramaTarea.getIdTarea());
            cronogramaTarea.setDescripcionActividad(obtenerDescripcionActividad(listaPaCronogramaTareaActDto));
            cronogramaTarea.setIdActividad(obtenerIdActividad(listaPaCronogramaTareaActDto));
            cronogramaTarea.setIdActividadesTarea(obtenerIdActividadesCronograma(listaPaCronogramaTareaActDto));
            cronogramaTarea.setDescripcionCompletaActividad(obtenerDescripcionCompletaActividad(listaPaCronogramaTareaActDto));
            cronogramaTarea.setTieneProgramacion(!sessionFacadePA.consultarTodosPaCronogramaProgramaPorIdTarea(cronogramaTarea.getIdTarea()).getLstObjectsDTO().isEmpty());
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaCronogramaTarea));

        return respuesta;
    }

    /**
     * Metodo para obtener las actividades relacionadas a una cronograma tarea
     *
     * @param genericoDto            Objeto de tipo GenericoDTO que contiene la informacion para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el identificador del plan de apertura
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    private GenericoDTO obtenerActividadesPorTareaHis(GenericoDTO genericoDto, Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        TypeReference<List<PaCronogramaTareaHisDTO>> typeCronogramaTarea = new TypeReference<List<PaCronogramaTareaHisDTO>>() {
        };
        List<PaCronogramaTareaHisDTO> listaCronogramaTarea = objectMapper.convertValue(genericoDto.getLstObjectsDTO(), typeCronogramaTarea);
        for (PaCronogramaTareaHisDTO cronogramaTarea : listaCronogramaTarea) {
            List<PaCronograTareaActHisDTO> listaPaCronogramaTareaActDto = sessionFacadePA.consultarCronogramaTareaActividadPorTareaHis(cronogramaTarea.getIdTarea(), idPlanAperturaAnterior);
            cronogramaTarea.setDescripcionActividad(obtenerDescripcionActividadHis(listaPaCronogramaTareaActDto));
            cronogramaTarea.setIdActividad(obtenerIdActividadHis(listaPaCronogramaTareaActDto));
            cronogramaTarea.setIdActividadesTarea(obtenerIdActividadesCronogramaHis(listaPaCronogramaTareaActDto));
            cronogramaTarea.setDescripcionCompletaActividad(obtenerDescripcionCompletaActividadHis(listaPaCronogramaTareaActDto));
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaCronogramaTarea));

        return respuesta;
    }

    /**
     * Metodo para obtener todas las descripciones de actividad relacionadas a un
     * cronograma tarea historica
     *
     * @param listaPaCronogramaTareaActDto List que contiene la lista de tareas del cronograma
     * @return StringBuilder que contiene la descripcion de las actividades
     */
    private String obtenerDescripcionActividadHis(List<PaCronograTareaActHisDTO> listaPaCronogramaTareaActDto) {
        StringBuilder respuesta = new StringBuilder();
        for (PaCronograTareaActHisDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            if (respuesta.toString().equals(""))
                respuesta = new StringBuilder(paCronogramaTareaActDto.getDescripcionActividad());
            else respuesta.append(";").append(paCronogramaTareaActDto.getDescripcionActividad());
        }
        return respuesta.toString();
    }

    /**
     * Metodo para obtener todas las descripciones de actividad relacionadas a un
     * cronograma tarea
     *
     * @param listaPaCronogramaTareaActDto List que contiene la lista de tareas del cronograma
     * @return StringBuilder que contiene la descripcion de la actividad
     */
    private String obtenerDescripcionActividad(List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto) {
        StringBuilder respuesta = new StringBuilder();
        for (PaCronogramaTareaActividadDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            if (respuesta.toString().equals(""))
                respuesta = new StringBuilder(paCronogramaTareaActDto.getDescripcionActividad());
            else respuesta.append(";").append(paCronogramaTareaActDto.getDescripcionActividad());
        }
        return respuesta.toString();
    }

    /**
     * Obtiene el nombre completo de la actividad historica
     *
     * @param listaPaCronogramaTareaActDto List que contiene la lista de campos
     * @return StringBuilder que contiene las descripciones completas de las actividades
     */
    private String obtenerDescripcionCompletaActividadHis(List<PaCronograTareaActHisDTO> listaPaCronogramaTareaActDto) {
        StringBuilder respuesta = new StringBuilder();
        for (PaCronograTareaActHisDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            if (respuesta.toString().equals(""))
                respuesta = new StringBuilder(paCronogramaTareaActDto.getCodigo() + "," + paCronogramaTareaActDto.getProcesoActividad() + "," + paCronogramaTareaActDto.getMagnitudActividad() + "," + paCronogramaTareaActDto.getStringLsUnidadMedidaActividad() + "," + paCronogramaTareaActDto.getDescripcionActividad());
            else
                respuesta.append("\n").append(paCronogramaTareaActDto.getCodigo()).append(",").append(paCronogramaTareaActDto.getProcesoActividad()).append(",").append(paCronogramaTareaActDto.getMagnitudActividad()).append(",").append(paCronogramaTareaActDto.getStringLsUnidadMedidaActividad()).append(",").append(paCronogramaTareaActDto.getDescripcionActividad());
        }
        return respuesta.toString();
    }

    /**
     * Obtiene el nonbre completo de la actividad
     *
     * @param listaPaCronogramaTareaActDto List que contiene la lista de tareas del cronograma
     * @return StringBuilder que contiene la descripcion completa de la actividad
     */
    private String obtenerDescripcionCompletaActividad(List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto) {
        StringBuilder respuesta = new StringBuilder();
        for (PaCronogramaTareaActividadDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            if (respuesta.toString().equals(""))
                respuesta = new StringBuilder(paCronogramaTareaActDto.getCodigo() + "," + paCronogramaTareaActDto.getProcesoActividad() + "," + paCronogramaTareaActDto.getMagnitudActividad() + "," + paCronogramaTareaActDto.getStringLsUnidadMedidaActividad() + "," + paCronogramaTareaActDto.getDescripcionActividad());
            else
                respuesta.append("\n").append(paCronogramaTareaActDto.getCodigo()).append(",").append(paCronogramaTareaActDto.getProcesoActividad()).append(",").append(paCronogramaTareaActDto.getMagnitudActividad()).append(",").append(paCronogramaTareaActDto.getStringLsUnidadMedidaActividad()).append(",").append(paCronogramaTareaActDto.getDescripcionActividad());
        }
        return respuesta.toString();
    }

    /**
     * Metodo que permite obtener el id de la actividad historica
     *
     * @param listaPaCronogramaTareaActDto List que contiene la lista de tareas del cronograma
     * @return Long que contiene el id de la actividad his
     */
    private Long obtenerIdActividadHis(List<PaCronograTareaActHisDTO> listaPaCronogramaTareaActDto) {
        Long id = null;
        for (PaCronograTareaActHisDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            id = paCronogramaTareaActDto.getIdActividad();
        }
        return id;
    }

    /**
     * Metodo que permite obtener el id de la actividad
     *
     * @param listaPaCronogramaTareaActDto List que contiene la lista de tareas del cronograma
     * @return Long que contiene el id de la actividad
     */
    private Long obtenerIdActividad(List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto) {
        Long id = null;
        for (PaCronogramaTareaActividadDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            id = paCronogramaTareaActDto.getIdActividad();
        }
        return id;
    }

    /**
     * Metodo que permite obtener los id de las actividades del cronograma
     *
     * @param listaPaCronogramaTareaActDto List que contiene la lista de tareas del cronograma
     * @return StringBuilder que contiene los ids de las actividades del cronograma his
     */
    private String obtenerIdActividadesCronogramaHis(List<PaCronograTareaActHisDTO> listaPaCronogramaTareaActDto) {

        StringBuilder respuesta = new StringBuilder();
        for (PaCronograTareaActHisDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            if (respuesta.toString().equals(""))
                respuesta = new StringBuilder(paCronogramaTareaActDto.getIdActividad().toString());
            else respuesta.append(";").append(paCronogramaTareaActDto.getIdActividad());
        }
        return respuesta.toString();
    }

    /**
     * Metodo que permite obtener los id de las actividades del cronograma
     *
     * @param listaPaCronogramaTareaActDto List que contiene la lista de tareas del cronograma
     * @return StringBuilder que contiene los ids de las actividades del cronograma
     */
    private String obtenerIdActividadesCronograma(List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto) {

        StringBuilder respuesta = new StringBuilder();
        for (PaCronogramaTareaActividadDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            if (respuesta.toString().equals(""))
                respuesta = new StringBuilder(paCronogramaTareaActDto.getIdActividad().toString());
            else respuesta.append(";").append(paCronogramaTareaActDto.getIdActividad());
        }
        return respuesta.toString();
    }

    @Override
    public PaCronogramaProgramaDTO consultarTodosPaCronogramaProgramaPorIdTarea(Long idTarea, Long idPlanAperturaAnterior) throws SpddExceptions {
        PaCronogramaProgramaDTO respuesta = new PaCronogramaProgramaDTO();

        if (idPlanAperturaAnterior.equals(0L)) {
            PaCronogramaTareaDTO paCronogramaTareaDTO = sessionFacadePA.consultarCronogramaTareaPorId(idTarea);
            if (paCronogramaTareaDTO != null && paCronogramaTareaDTO.getIdTarea() != null) {
                BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(paCronogramaTareaDTO.getIdProyectoInversion());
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
                StringBuilder valoresConcatenados;
                String concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                float subTotal;
                float total = 0;

                for (Long i = yearInicio, iteracion = 1L; i <= yearFinal; i++, iteracion++) {
                    valoresConcatenados = new StringBuilder(String.format("%s", i.toString()));
                    subTotal = 0;

                    GenericoDTO genericoPaCronogramaProgramaDTO = sessionFacadePA.consultarTodosPaCronogramaProgramaPorIdTareaYVigencia(idTarea, i);

                    List<PaCronogramaProgramaDTO> listaPaCronogramaProgramaDTO = objectMapper.convertValue(genericoPaCronogramaProgramaDTO.getLstObjectsDTO(), typeReferenceListPaCronogramaProgramaDTO);

                    for (PaCronogramaProgramaDTO paCronogramaProgramaDTOTemp : listaPaCronogramaProgramaDTO) {
                        valoresConcatenados.append(String.format("%s%s", concatenador, paCronogramaProgramaDTOTemp.getStringValor()));
                        subTotal += paCronogramaProgramaDTOTemp.getValor() == null ? 0 : paCronogramaProgramaDTOTemp.getValor();
                    }

                    valoresConcatenados.append(String.format("%s%s", concatenador, appCoreUtil.formateadorDecimales(new BigDecimal(Float.toString(subTotal)))));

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

                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            }
        } else {
            PaCronogramaTareaHisDTO paCronogramaTareaDTO = sessionFacadePA.consultarCronogramaTareaPorIdHis(idTarea, idPlanAperturaAnterior);
            if (paCronogramaTareaDTO != null && paCronogramaTareaDTO.getIdTarea() != null) {
                BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(paCronogramaTareaDTO.getIdProyectoInversion());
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
                float total = 0f;

                for (Long i = yearInicio, iteracion = 1L; i <= yearFinal; i++, iteracion++) {
                    valoresConcatenados = new StringBuilder(String.format("%s", i));
                    subTotal = 0f;

                    GenericoDTO genericoPaCronogramaProgramaDTO = sessionFacadePA.consultarTodosPaCronogramaProgramaPorIdTareaYVigenciaHis(idTarea, i, idPlanAperturaAnterior);

                    List<PaCronogramaProgramaHisDTO> listaPaCronogramaProgramaDTO = objectMapper.convertValue(genericoPaCronogramaProgramaDTO.getLstObjectsDTO(), typeReferenceListPaCronogramaProgramaHisDTO);

                    for (PaCronogramaProgramaHisDTO paCronogramaProgramaDTOTemp : listaPaCronogramaProgramaDTO) {
                        valoresConcatenados.append(String.format("%s%s", concatenador, paCronogramaProgramaDTOTemp.getStringValor()));
                        subTotal += paCronogramaProgramaDTOTemp.getValor() == null ? 0 : paCronogramaProgramaDTOTemp.getValor();
                    }

                    valoresConcatenados.append(String.format("%s%s", concatenador, appCoreUtil.formateadorDecimales(new BigDecimal(Float.toString(subTotal)))));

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

                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            }
        }

        return respuesta;
    }

    // ------------------ Programacion - Cronograma ----------------------------//

    @Override
    public GenericoDTO obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(PaIndicadorDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        if (peticion.getIdPlanAperturaAnterior() == null || peticion.getIdPlanAperturaAnterior().equals(0L)) {
            GenericoDTO listaPaIndicadorGenerica = sessionFacadePA.obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(peticion.getIdPlanDesarrollo(), peticion.getVigencia(), peticion.getCodigoEntidad());

            List<PaIndicadorDTO> listaPaIndicador = objectMapper.convertValue(listaPaIndicadorGenerica.getLstObjectsDTO(), typeReferenceListPaIndicadorDTO);

            respuesta.setLstObjectsDTO(new ArrayList<>(listaPaIndicador));
        } else {
            GenericoDTO listaPaIndicadorGenerica = sessionFacadePA.obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadHis(peticion.getIdPlanDesarrollo(), peticion.getVigencia(), peticion.getCodigoEntidad(), peticion.getIdPlanAperturaAnterior());

            List<PaIndicadorHisDTO> listaPaIndicador = objectMapper.convertValue(listaPaIndicadorGenerica.getLstObjectsDTO(), typeReferenceListPaIndicadorHisDTO);

            respuesta.setLstObjectsDTO(new ArrayList<>(listaPaIndicador));
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public PaActUbiDesagregacionDTO obtenerPaActUbiDesagregacionPorId(Long idDesagrega) throws SpddExceptions {
        PaActUbiDesagregacionDTO respuesta = sessionFacadePA.consultarPaActUbiDesagregacion(idDesagrega);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodasPaInconsistenciafiltrardo(PaInconsistenciaDTO paInconsistenciaDTO) throws SpddExceptions {
        GenericoDTO respuesta;
        respuesta = sessionFacadePA.consultarTodasPaInconsistenciafiltrardo(paInconsistenciaDTO);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodasPaInconsistenciafiltradoSP(
            Integer idPlanDesarrollo, Integer vigencia, String codigoEntidad, String modUbicacion,
            String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta,
            Integer idProyInversion, Integer momento, Boolean esPdl,
            Long idPlanAperturaAnterior, boolean generaConsulta) throws SQLException, SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        List<IPaInconsistencia> lstDto = Collections.emptyList();

        if (idPlanAperturaAnterior <= (0L)) {
            ejecutarSPInconsistencias(idPlanDesarrollo, vigencia, codigoEntidad, modUbicacion,
                    modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta,
                    idProyInversion, momento, esPdl);
            lstDto = sessionFacadePA.consultarInconsistenciasPAGeneradas(momento, idPlanDesarrollo, Long.parseLong(""+vigencia), codigoEntidad,
                    Long.valueOf("" + idProyInversion), modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta);
        } else {
            lstDto = sessionFacadePA.consultarInconsistenciasHisPAGeneradas(momento, idPlanDesarrollo, Long.parseLong(""+vigencia), codigoEntidad,
                    Long.valueOf("" + idProyInversion), modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta);
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(lstDto));
        respuesta.setTotal((long) lstDto.size());
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    private void ejecutarSPInconsistencias(Integer idPlanDesarrollo, Integer vigencia, String codigoEntidad,
                                           String modUbicacion, String modCronograma, String modIndicadores,
                                           Integer tipoIncosistencia, Integer tipoAlerta,
                                           Integer idProyInversion, Integer momento, Boolean esPdl)
            throws SQLException, SpddExceptions {

        String execRPC = "{call SP_CONSULTA_INCONSISTENCIA(?,?,?,?,?,?,?,?,?,?)}";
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
            pStmt.setInt(10, momento);

            spddLogger.mensajeLogger("Query a ejecutar: " + execRPC, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);
            spddLogger.mensajeLogger("-- SP_CONSULTA_INCONSISTENCIAS --" + execRPC, NHSPDDConstantes.SEVERIDAD_INFO, PASeguimientoConsultarService.class);

            pStmt.execute();

            spddLogger.mensajeLogger("SP ejecutado correctamente para generar inconsistencias",
                    NHSPDDConstantes.SEVERIDAD_INFO, this.getClass());

        } catch (Exception ex) {
            spddLogger.mensajeLogger("Error al ejecutar SP de inconsistencias: " + ex.getMessage(),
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


    // ------------------ Programacion - Cronograma ----------------------------//

    @Override
    public BpProyInvActividadDTO obtenerTotalMagnitudDistribuidaUbicacionesInversionPorActividad(Long idPaActividad, Long idPlanAperturaAnterior) throws SpddExceptions {

        BpProyInvActividadDTO respuesta = new BpProyInvActividadDTO();

        if (idPlanAperturaAnterior.equals(0L)) {
            PaActividadAsociadaDTO paActividadAsociada = sessionFacadePA.consultarPaActividadAsociadaPorIdPaActividad(idPaActividad);

            if (paActividadAsociada != null && paActividadAsociada.getIdActividad() != null) {
                respuesta = sessionFacadeBP.consultarBpProyInvActividadPorId(paActividadAsociada.getIdActividad());
                GenericoDTO listaPaActUbiDesagregacionGenerica = sessionFacadePA.obtenerTodosPaActUbiDesagregacionPorIdPaActividad(idPaActividad);
                List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion = objectMapper.convertValue(listaPaActUbiDesagregacionGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregacionDTO);
                BigDecimal totalMagnitud = new BigDecimal("0");

                for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
                    if (paActUbiDesagregacionDTO.getMagnitud() != null)
                        totalMagnitud = totalMagnitud.add(paActUbiDesagregacionDTO.getMagnitud());
                }
                respuesta.setTotalMagnitudDistribuida(String.valueOf(totalMagnitud));
                respuesta.setAuxtotalMagnitud(totalMagnitud.equals(respuesta.getMagnitud()));

            }
        } else {
            PaActividadAsociadaHisDTO paActividadAsociada = sessionFacadePA.consultarPaActividadAsociadaPorIdPaActividadHis(idPaActividad, idPlanAperturaAnterior);

            if (paActividadAsociada != null && paActividadAsociada.getIdActividad() != null) {
                respuesta = sessionFacadeBP.consultarBpProyInvActividadPorId(paActividadAsociada.getIdActividad());
                GenericoDTO listaPaActUbiDesagregacionGenerica = sessionFacadePA.obtenerTodosPaActUbiDesagregacionPorIdPaActividadHis(idPaActividad, idPlanAperturaAnterior);
                List<PaActUbiDesagregacHisDTO> listaPaActUbiDesagregacion = objectMapper.convertValue(listaPaActUbiDesagregacionGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregacHisDTO);
                BigDecimal totalMagnitud = new BigDecimal("0");

                for (PaActUbiDesagregacHisDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
                    if (paActUbiDesagregacionDTO.getMagnitud() != null)
                        totalMagnitud = totalMagnitud.add(paActUbiDesagregacionDTO.getMagnitud());
                }
                respuesta.setTotalMagnitudDistribuida(String.valueOf(totalMagnitud));
                respuesta.setAuxtotalMagnitud(totalMagnitud.equals(respuesta.getMagnitud()));

            }
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public PaActUbiDesagregacionDTO obtenerTotalRecursosDistribuidoPorProyecto(Long idProyInversion, Long anioFiltro) throws SpddExceptions {
        PaActUbiDesagregacionDTO respuesta = new PaActUbiDesagregacionDTO();

        GenericoDTO listaPaActUbiDesagregacionGenerica = sessionFacadePA.obtenerTodosPaActUbiDesagregacionPorIdProyInversion(idProyInversion, anioFiltro);

        List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion = objectMapper.convertValue(listaPaActUbiDesagregacionGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregacionDTO);

        respuesta.setTotalProyecto(new BigDecimal("0"));

        int vigenciaActual = anioFiltro.intValue();

        for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
            if (paActUbiDesagregacionDTO.getRecursos() != null && paActUbiDesagregacionDTO.getVigencia().intValue() == vigenciaActual)
                respuesta.setTotalProyecto(respuesta.getTotalProyecto().add(paActUbiDesagregacionDTO.getRecursos()));
        }
        respuesta.setTotalProyectoString(String.valueOf(respuesta.getTotalProyecto()));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPaIndicadorfiltradosPorCampo(PaIndicadorDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta;
        if (peticion.getIdPlanAperturaAnterior().equals(0L)) {
            respuesta = sessionFacadePA.consultarTodosPaIndicadorfiltradosPorCampo(peticion);
        } else {
            respuesta = sessionFacadePA.consultarTodosPaIndicadorfiltradosPorCampoHis(peticion);
        }
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public PaIndicadorDTO obtenerPaIndicadorPorId(Long idPaIndicador) throws SpddExceptions {
        PaIndicadorDTO respuesta = sessionFacadePA.consultarPaIndicadorPorId(idPaIndicador);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    /**
     * Metodo que permite consultar la Sumatoria De Magnitudes De Indicador AL Por Id Pa Indicador
     *
     * @param peticion DTO con ID indicador a filtrar Long que representa el identificador del paIndicador que
     *                 quiero consular
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarSumatoriaDeMagnitudesDeIndicadorALPorIdPaIndicador(PaIndicadorDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacionDTO = new ArrayList<>();

        if (peticion.getIdPlanLocal() != null && peticion.getVigencia() != null && peticion.getIdPaIndicador() != null) {
            PaIndicadorDTO paIndicadorDTO = sessionFacadePA.obtenerPaIndicadorPorId(peticion.getIdPaIndicador());
            PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanLocal());
            if (paIndicadorDTO != null && paIndicadorDTO.getIdPaIndicador() != null && pdlDTO != null && pdlDTO.getIdPlanLocal() != null) {
                long yearInicio = Long.parseLong(pdlDTO.getYearInicio());
                long yearFinal = Long.parseLong(pdlDTO.getYearFinal());

                BigDecimal sumatoriaMaginitud;

                PaActUbiDesagregacionDTO paActUbiDesagregacionDTO;

                for (long anio = yearInicio, i = 1L; anio <= yearFinal; anio++, i++) {
                    sumatoriaMaginitud = sessionFacadePA.consultarSumatoriaDeMagnitudDePaActUbiDesagregacionPorVigenciaOrigenYVigenciaYIdMetaProdInd(peticion.getVigencia(), anio, paIndicadorDTO.getIdMetaProdInd());

                    paActUbiDesagregacionDTO = new PaActUbiDesagregacionDTO();

                    paActUbiDesagregacionDTO.setVigencia(anio);
                    paActUbiDesagregacionDTO.setMagnitud(sumatoriaMaginitud);
                    paActUbiDesagregacionDTO.setMagnitudString(appCoreUtil.formateadorDecimales(sumatoriaMaginitud));
                    spddLogger.mensajeLogger("-- prueba--" + i, NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionConsultarService.class);
                    listaPaActUbiDesagregacionDTO.add(paActUbiDesagregacionDTO);
                }

                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);

            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);

            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbiDesagregacionDTO));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosBpProyInvEtnicoPorIdPoblacion(Long idPoblacion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.obtenerTodosBpProyInvEtnicoPorIdPoblacion(idPoblacion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarIndicadorPDDReprogramacion(PddMpIndicadorDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = sessionFacadeIP.consultarIndicadorMetaProducto(peticion);
        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_INDICADOR_MP_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_INDICADOR_MP_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdDesagrega(Long idDesagrega, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta;
        List<PaActUbiDesagregaAnuaDTO2> listaPaActUbiDesagregaAnua2 = new ArrayList<>();

        if (idPlanAperturaAnterior.equals(0L)) {
            respuesta = sessionFacadePA.obtenerTodosPaActUbiDesagregacionPorIdDesagrega(idDesagrega);

            List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregaAnua = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregacionDTO);


            listaPaActUbiDesagregaAnua.forEach(paActUbiDesagregaAnuaDTO -> {
                PaActUbiDesagregaAnuaDTO2 paActUbiDesagregaAnuaDTO2 = new PaActUbiDesagregaAnuaDTO2();
                paActUbiDesagregaAnuaDTO2.setMagnitudString(paActUbiDesagregaAnuaDTO.getMagnitudString());
                paActUbiDesagregaAnuaDTO2.setRecursosString(paActUbiDesagregaAnuaDTO.getRecursosString());
                paActUbiDesagregaAnuaDTO2.setIdDesagrega(paActUbiDesagregaAnuaDTO.getIdDesagrega());
                paActUbiDesagregaAnuaDTO2.setVigencia(paActUbiDesagregaAnuaDTO.getVigencia());
                paActUbiDesagregaAnuaDTO2.setVigencia1(paActUbiDesagregaAnuaDTO.getVigencia1());
                paActUbiDesagregaAnuaDTO2.setVigencia2(paActUbiDesagregaAnuaDTO.getVigencia2());
                paActUbiDesagregaAnuaDTO2.setMagnitud1(String.valueOf(paActUbiDesagregaAnuaDTO.getMagnitud1()));
                paActUbiDesagregaAnuaDTO2.setMagnitud2(String.valueOf(paActUbiDesagregaAnuaDTO.getMagnitud2()));
                paActUbiDesagregaAnuaDTO2.setRecursos1(String.valueOf(paActUbiDesagregaAnuaDTO.getRecursos1()));
                paActUbiDesagregaAnuaDTO2.setRecursos2(String.valueOf(paActUbiDesagregaAnuaDTO.getRecursos2()));
                paActUbiDesagregaAnuaDTO2.setRecursos(String.valueOf(paActUbiDesagregaAnuaDTO.getRecursos()));
                paActUbiDesagregaAnuaDTO2.setMagnitud(String.valueOf(paActUbiDesagregaAnuaDTO.getMagnitud()));
                listaPaActUbiDesagregaAnua2.add(paActUbiDesagregaAnuaDTO2);
            });
        } else {
            respuesta = sessionFacadePA.obtenerTodosPaActUbiDesagregacionPorIdDesagregaHis(idDesagrega, idPlanAperturaAnterior);

            List<PaActUbiDesagregacHisDTO> listaPaActUbiDesagregaAnua = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregacHisDTO);


            listaPaActUbiDesagregaAnua.forEach(paActUbiDesagregaAnuaDTO -> {
                PaActUbiDesagregaAnuaDTO2 paActUbiDesagregaAnuaDTO2 = new PaActUbiDesagregaAnuaDTO2();
                paActUbiDesagregaAnuaDTO2.setMagnitudString(paActUbiDesagregaAnuaDTO.getMagnitudString());
                paActUbiDesagregaAnuaDTO2.setRecursosString(paActUbiDesagregaAnuaDTO.getRecursosString());
                paActUbiDesagregaAnuaDTO2.setIdDesagrega(paActUbiDesagregaAnuaDTO.getIdDesagrega());
                paActUbiDesagregaAnuaDTO2.setVigencia(paActUbiDesagregaAnuaDTO.getVigencia());
                paActUbiDesagregaAnuaDTO2.setVigencia1(paActUbiDesagregaAnuaDTO.getVigencia1());
                paActUbiDesagregaAnuaDTO2.setVigencia2(paActUbiDesagregaAnuaDTO.getVigencia2());
                paActUbiDesagregaAnuaDTO2.setMagnitud1(String.valueOf(paActUbiDesagregaAnuaDTO.getMagnitud1()));
                paActUbiDesagregaAnuaDTO2.setMagnitud2(String.valueOf(paActUbiDesagregaAnuaDTO.getMagnitud2()));
                paActUbiDesagregaAnuaDTO2.setRecursos1(String.valueOf(paActUbiDesagregaAnuaDTO.getRecursos1()));
                paActUbiDesagregaAnuaDTO2.setRecursos2(String.valueOf(paActUbiDesagregaAnuaDTO.getRecursos2()));
                paActUbiDesagregaAnuaDTO2.setRecursos(String.valueOf(paActUbiDesagregaAnuaDTO.getRecursos()));
                paActUbiDesagregaAnuaDTO2.setMagnitud(String.valueOf(paActUbiDesagregaAnuaDTO.getMagnitud()));
                listaPaActUbiDesagregaAnua2.add(paActUbiDesagregaAnuaDTO2);
            });
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbiDesagregaAnua2));

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public BigDecimal obtenerTotalPorActividadYGrupoEtario(Long idPaActividad, Long idPoblacion) throws SpddExceptions {

        return sessionFacadePA.obtenerTotalPorActividadYGrupoEtario(idPaActividad, idPoblacion);
    }

    @Override
    public PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorIdPddVigenciaYCodigoEntidad(PaAfsPlanAperturaDTO peticion) throws SpddExceptions {

        PaAfsPlanAperturaDTO respuesta = new PaAfsPlanAperturaDTO();

        ReglaNegocioLsDTO reglaProfesional = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL);

        GenericoDTO listaPaAfsPlanificacionGenerica;

        if (reglaProfesional.getValor().equals(peticion.getIdLsTipoPlan()) && !peticion.isEsAdminFiltroAbrirCerrar()) {
            PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());

            listaPaAfsPlanificacionGenerica = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(pdlDTO.getIdPlanDesarrollo(), peticion.getIdLsTipoPlan(), peticion.getIdLsProceso(), peticion.getVigencia());

        } else {
            listaPaAfsPlanificacionGenerica = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(peticion.getIdPlanDesarrollo(), peticion.getIdLsTipoPlan(), peticion.getIdLsProceso(), peticion.getVigencia());
        }
        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(listaPaAfsPlanificacionGenerica.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);

        if (!listaPaAfsPlanificacion.isEmpty()) {
            PaAfsPlanAperturaDTO planApertura = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(peticion.getCodigoEntidad(), listaPaAfsPlanificacion.get(0).getIdPlanificacion());
            respuesta = planApertura;
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

            return respuesta;
        }

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_INDICADOR_MP_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorPlanificacionYEntidad(PaAfsPlanificacionDTO peticion) throws SpddExceptions {
        PaAfsPlanAperturaDTO respuesta = new PaAfsPlanAperturaDTO();

        PaAfsPlanificacionDTO planificacion = new PaAfsPlanificacionDTO();

        EntidadDTO consultarEntidad = sessionFacadeAFS.consultarEntidad(peticion.getCodigoEntidad());

        ReglaNegocioLsDTO reglaNegocioTipoPlanLocal = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL);

        ReglaNegocioLsDTO reglaNegocioTipoPlanDistrital = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_DISTRITAL);

        ReglaNegocioLsDTO reglaNegocioClasificacionEntidadAl = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

        GenericoDTO listaPaAfsPlanificacionGenerica;
        if (consultarEntidad.getIdLsClasificacion().equals(reglaNegocioClasificacionEntidadAl.getValor())) {

            listaPaAfsPlanificacionGenerica = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(peticion.getIdPlanDesarrollo(), reglaNegocioTipoPlanLocal.getValor(), peticion.getIdLsProceso(), peticion.getVigencia());
        } else {

            listaPaAfsPlanificacionGenerica = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(peticion.getIdPlanDesarrollo(), reglaNegocioTipoPlanDistrital.getValor(), peticion.getIdLsProceso(), peticion.getVigencia());
        }

        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(listaPaAfsPlanificacionGenerica.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);

        for (PaAfsPlanificacionDTO lista : listaPaAfsPlanificacion) {
            if (lista.getIdLsTipoPlan().equals(reglaNegocioTipoPlanLocal.getValor())) {
                if (validacionRangoEnFechaActual(lista.getFechaInicioEal(), lista.getHoraInicioEal(), lista.getFechaFinalSdp(), lista.getHoraFinalSdp())) {
                    planificacion = lista;
                }
            } else {
                if (validacionRangoEnFechaActual(lista.getFechaInicioEal(), lista.getHoraInicioEal(), lista.getFechaFinN2(), lista.getHoraFinN2())) {
                    planificacion = lista;
                }
            }
        }

        if (planificacion.getIdPlanificacion() != null) {
            respuesta = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(peticion.getCodigoEntidad(), planificacion.getIdPlanificacion());
        }

        return respuesta;

    }

    @Override
    public PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorPlanificacionYEntidadSolamente(PaAfsPlanificacionDTO peticion) throws SpddExceptions {
        return sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(peticion.getCodigoEntidad(), peticion.getIdPlanificacion());
    }

    /**
     * Metodo que permite la validacion Rango En Fecha Actual
     *
     * @param fechaInicio1 String que contiene la fecha Inicio 1 para la validacion
     * @param horaInicio1  String que contiene la hora Inicio 1 para la validacion
     * @param fechaFinal1  String que contiene la fecha Final 1 para la validacion
     * @param horaFinal1   String que contiene la hora Final 1 para la validacion
     * @return un boleano que contiene true o false dependiendo la consulta
     */
    private boolean validacionRangoEnFechaActual(String fechaInicio1, String horaInicio1, String fechaFinal1, String horaFinal1) {
        boolean validador1 = false;
        boolean validador2 = false;
        Date fechaSistema = new Date();
        Date fechaCompletaInicio1 = parseFechaHoraConsulta(fechaInicio1, horaInicio1);
        if (fechaFinal1 != null) {
            Date fechaCompletaFinal1 = parseFechaHoraConsulta(fechaFinal1, horaFinal1);
            if (fechaSistema.before(fechaCompletaFinal1)) {
                validador2 = true;
            }
        } else {
            validador2 = true;
        }

        if (fechaSistema.after(fechaCompletaInicio1)) {
            validador1 = true;
        }

        return validador1 && validador2;
    }

    /**
     * Metodo que permite convertir una fecha y hora a String compuesto
     *
     * @param fecha String que contiene la fecha a modificar
     * @param hora  String que contiene la hora a modificar
     * @return String que contiene la fecha y hora unidos
     */
    private Date parseFechaHoraConsulta(String fecha, String hora) {
        String fechaFinal = "";
        fechaFinal = fecha;
        fechaFinal += " " + hora;
        SimpleDateFormat formato = new SimpleDateFormat(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);
        Date fechaDate = null;
        try {
            fechaDate = formato.parse(fechaFinal);
        } catch (ParseException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, PAProgramacionConsultarService.class);
        }
        return fechaDate;
    }

    @Override
    public GenericoDTO obtenerGrupoEtarioPorActividad(Long idActividad) throws SpddExceptions {
        return sessionFacadePA.obtenerGrupoEtarioPorActividad(idActividad);
    }

    @Override
    public PaActividadAsociadaDTO obtenerActividadAsociadaPorId(Long idActividad) throws SpddExceptions {
        return sessionFacadePA.consultarPaActividadAsociadaPorIdPaActividad(idActividad);
    }

    /**
     * Método que permite asignar los datos de los proyectos asociados a POAI
     *
     * @param respuesta objeto que contiene la respuesta de la consulta con los proyectos asociados
     * @param peticion  objeto que contiene la peticion de la consulta
     * @throws SpddExceptions excepcion que se lanza en caso de error
     */
    private void setInformacionProyectosPOAI(GenericoDTO respuesta, PaProyInvAsociadoDTO peticion) throws SpddExceptions {
        appCoreUtil.setSectorABpProyectoInversion(respuesta);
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
                    PaProyInvAsociadoDTO paProyInvAsociadoDTOAux = sessionFacadePA.consultarProyectoInversionAsociado(bpProyectoInversionDTOAux.getCodigoProyecto(), bpProyectoInversionDTOAux.getCodigoEntidad(), bpProyectoInversionDTOAux.getIdPlanDesarrolloDistrital());

                    if (paProyInvAsociadoDTOAux.getIdPaProyInv() != null) {

                        if (!paProyInvAsociadoDTOAux.getVersion().equals(bpProyectoInversionDTOAux.getVersion())) {
                            Long versionNuevaTemp = bpProyectoInversionDTOAux.getVersion();
                            BigDecimal totalReservas = bpProyectoInversionDTOAux.getProyectoInversionReservas();
                            BigDecimal totalApropiacion = bpProyectoInversionDTOAux.getProyectoInversionApropiacion();
                            String stringSector = bpProyectoInversionDTOAux.getStringSector();
                            String sectoresConcatenados = bpProyectoInversionDTOAux.getSectoresConcatenados();
                            bpProyectoInversionDTOAux = sessionFacadeBP.consultarProyInvPorId(paProyInvAsociadoDTOAux.getIdProyInversion());
                            bpProyectoInversionDTOAux.setVersionNueva(versionNuevaTemp);
                            bpProyectoInversionDTOAux.setProyectoInversionApropiacion(totalApropiacion);
                            bpProyectoInversionDTOAux.setProyectoInversionReservas(totalReservas);
                            bpProyectoInversionDTOAux.setSectoresConcatenados(sectoresConcatenados);
                            bpProyectoInversionDTOAux.setStringSector(stringSector);
                        }
                        bpProyectoInversionDTOAux.setIdProyInvPa(paProyInvAsociadoDTOAux.getIdPaProyInv());
                        bpProyectoInversionDTOAux.setProyectoInversionPonderacion(paProyInvAsociadoDTOAux.getPonderacion());
                    }

                    proyectosAgregados.put(bpProyectoInversionDTOAux.getCodigoProyecto(), bpProyectoInversionDTOAux);
                }
            }
        }
        List<BpProyectoInversionDTO> listaBpProyectosAgregados = new ArrayList<>(proyectosAgregados.values());
        listaBpProyectosAgregados.forEach(proyecto -> {
            if (proyecto.getNombrePoai() != null) {
                proyecto.setNombreProyecto(proyecto.getNombrePoai());
            }
        });
        listaBpProyectosAgregados.sort(Comparator.comparing(BpProyectoInversionDTO::getCodigoProyecto));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyectosAgregados));
        respuesta.setTotal((long) listaBpProyectosAgregados.size());
    }

    /**
     * Método que permite asignar los datos de los proyectos asociados a POAI Historico
     *
     * @param respuesta objeto que contiene la respuesta de la consulta con los proyectos asociados
     * @param peticion  objeto que contiene la peticion de la consulta
     * @throws SpddExceptions excepcion que se lanza en caso de error
     */
    private void setInformacionProyectosPOAIHis(GenericoDTO respuesta, PaProyInvAsociadoDTO peticion) throws SpddExceptions {
        appCoreUtil.setSectorABpProyectoInversion(respuesta);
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
                    PaProyInvAsociadoHisDTO paProyInvAsociadoDTOAux = sessionFacadePA.consultarProyectoInversionAsociadoHis(bpProyectoInversionDTOAux.getCodigoProyecto(), bpProyectoInversionDTOAux.getCodigoEntidad(), bpProyectoInversionDTOAux.getIdPlanDesarrolloDistrital(), peticion.getIdPlanApertura());

                    if (paProyInvAsociadoDTOAux.getIdPaProyInv() != null) {

                        bpProyectoInversionDTOAux.setIdProyInvPa(paProyInvAsociadoDTOAux.getIdPaProyInv());
                        bpProyectoInversionDTOAux.setProyectoInversionPonderacion(paProyInvAsociadoDTOAux.getPonderacion());
                    }

                    proyectosAgregados.put(bpProyectoInversionDTOAux.getCodigoProyecto(), bpProyectoInversionDTOAux);
                }
            }
        }
        List<BpProyectoInversionDTO> listaBpProyectosAgregados = new ArrayList<>(proyectosAgregados.values());
        listaBpProyectosAgregados.forEach(proyecto -> {
            if (proyecto.getNombrePoai() != null) {
                proyecto.setNombreProyecto(proyecto.getNombrePoai());
            }
        });
        listaBpProyectosAgregados.sort(Comparator.comparing(BpProyectoInversionDTO::getCodigoProyecto));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyectosAgregados));
        respuesta.setTotal((long) listaBpProyectosAgregados.size());
    }

}
