package co.gov.sdp.spdd.core.pa.service.papoai;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvActividadDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.iservice.papoai.IPaPOAIConsultarService;
import co.gov.sdp.spdd.core.pa.service.papgrogramacion.PAProgramacionConsultarService;
import co.gov.sdp.spdd.data.model.view.VistaDatosUbicacion;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * Clase que contiene los metodos y servicios para la consulta de Pa POAI
 *
 * @author Nicolas Zuluaga
 * @version 1.0 24/11/2020
 */
@Service
public class PaPOAIConsultarService extends TipoReferenciaConversion implements IPaPOAIConsultarService {

    /**
     * Inyeccion del SessionFacade del modulo PA
     */
    @Autowired
    ISessionFacadePA sessionFacadePA;

    /**
     * Inyección del SessionFacade del modulo IP
     */
    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    /**
     * Inyección del SessionFacade del modulo BP
     */
    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    /**
     * Inyección del SessionFacade del modulo AFS
     */
    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    HttpServletRequest request;

    @Value("${ROL_PROFESIONAL}")
    String rolProfesional;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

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

    @Override
    public GenericoDTO obtenerTodosPaAfsPOAIPorIdPddYVigencia(PaAfsPOAIDTO peticion) throws SpddExceptions {
        if(peticion.isEsAlcaldia()){
            PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
            peticion.setIdPlanDesarrollo(pdl.getIdPlanDesarrollo());
        }
        GenericoDTO respuesta = sessionFacadePA.obtenerTodosPaAfsPOAIPorIdPddYVigencia(peticion.getIdPlanDesarrollo(),
                peticion.getVigencia());
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public PaAfsPOAIGlobalDTO obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(PaAfsPOAIGlobalDTO peticion)
            throws SpddExceptions {
        if(peticion.isEsAlcaldia()){
            PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
            peticion.setIdPlanDesarrollo(pdl.getIdPlanDesarrollo());
        }
        GenericoDTO listaPaAfsPOAIGenerica = sessionFacadePA
                .obtenerTodosPaAfsPOAIPorIdPddYVigencia(peticion.getIdPlanDesarrollo(), peticion.getVigencia());
        List<PaAfsPOAIDTO> listaPaAfsPOAI = objectMapper.convertValue(listaPaAfsPOAIGenerica.getLstObjectsDTO(),
                typeReferenceListPaAfsPOAIDTO);
        PaAfsPOAIGlobalDTO respuesta = new PaAfsPOAIGlobalDTO();
        for (PaAfsPOAIDTO paAfsPOAIDTO : listaPaAfsPOAI) {
            respuesta = sessionFacadePA.obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(
                    paAfsPOAIDTO.getIdPaPOAI(), peticion.getCodigoEntidad());
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPaAfsPOAIfiltrado(PaAfsPOAIDTO paAfsPOAIDTO) throws SpddExceptions {

        GenericoDTO listaGenericaPaAfsPOAI = sessionFacadePA.consultarTodosPaAfsPOAIfiltrado(paAfsPOAIDTO);
        if (!listaGenericaPaAfsPOAI.getLstObjectsDTO().isEmpty()) {
            listaGenericaPaAfsPOAI.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            listaGenericaPaAfsPOAI.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            listaGenericaPaAfsPOAI.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            listaGenericaPaAfsPOAI.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_LISTA_VACIA,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return listaGenericaPaAfsPOAI;

    }

    /**
     * Metodo que permite obtenerTodosPaPOAIProyectoPorIdProyInversion
     *
     * @param idProyInversion Long que contiene el id del proyecto inversion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIProyectoPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta;
        respuesta = sessionFacadePA.obtenerTodosPaPOAIProyectoPorIdProyInversion(idProyInversion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerActividadesPaPOAIPorIdProyInversionYAnio(PaActividadAsociadaDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        if (peticion.getIdPlanAperturaAnterior().equals(0L)) {
            // Lista PaActividadAsociadaHis
            respuesta = sessionFacadePA
                    .obtenerTodosPaPOAIVActividadPorIdProyInversionYAnio(peticion.getIdProyInversion(), peticion.getAnio(), peticion.getIdPlanAperturaPOAI());

        } else {
            // Lista PaActividadAsociadaHis
            respuesta = sessionFacadePA
                    .obtenerTodosPaPOAIVActividadPorIdProyInversionYAnioHis(
                            peticion.getIdProyInversion(), peticion.getAnio(), peticion.getIdPlanAperturaAnterior());
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public BpProyectoInversionDTO obtenerValorDistribuidoPOAIPorIdProyInversionYVigencia(
            BpProyectoInversionDTO peticion) throws SpddExceptions {

        peticion.setValorDistribuido(new BigDecimal("0"));

        if (peticion.getIdPlanAperturaAnterior().equals(0L)) {
            GenericoDTO listaValorDistribuidoGenerica = sessionFacadePA
                    .obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigencia(peticion.getIdProyInversion(),
                            peticion.getVigencia());

            List<PaActUbiDesagregacionDTO> listaValorDistribuido = objectMapper.convertValue(
                    listaValorDistribuidoGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregacionDTO);

            for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaValorDistribuido) {
                if (paActUbiDesagregacionDTO.getRecursos() != null
                        && paActUbiDesagregacionDTO.getVigencia().equals(peticion.getVigencia()))
                    peticion.setValorDistribuido(
                            peticion.getValorDistribuido().add(paActUbiDesagregacionDTO.getRecursos()));
            }
        } else {
            Long vigencia = peticion.getVigencia();
            if (vigencia == null) {
                vigencia = 0L;
            }
            List<PaPOAIVProyectoHisDTO> proyectos = sessionFacadePA.obtenerTodosPAPOAIVProyectoPorIdProyInversionYPlanAperturaHis(peticion.getIdProyInversion(), peticion.getIdPlanAperturaAnterior(), vigencia);
            PaPOAIVProyectoHisDTO proyecto = proyectos.get(0);
            List<PaPOAIVActividadHisDTO> actividades = sessionFacadePA.obtenerTodosPaPOAIVActividadPorIdPOAIVProyectoYPlanAperturaHis(
                    proyecto.getIdPaPOAIVProy(), peticion.getIdPlanAperturaAnterior());
            for (PaPOAIVActividadHisDTO actividad : actividades) {
                if (actividad.getRecursos() != null) {
                    peticion.setValorDistribuido(
                            peticion.getValorDistribuido().add(actividad.getRecursos()));
                }
            }
        }

        peticion.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return peticion;
    }

    @Override
    public BpProyectoInversionDTO obtenerValorDistribuidoPOAIPorIdPddYCodigoEntidad(BpProyectoInversionDTO peticion)
            throws SpddExceptions {

        BigDecimal sumador = new BigDecimal("0");

        if (peticion.isEsAlcaldia()) {
            PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrolloDistrital());
            peticion.setIdPlanDesarrolloDistrital(pdl.getIdPlanDesarrollo());
        }

        if (peticion.getIdPlanAperturaAnterior().equals(0L)) {
            GenericoDTO listaPaProyInvAsociadoGenerica = sessionFacadePA
                    .obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(peticion.getIdPlanDesarrolloDistrital(),
                            peticion.getCodigoEntidad());
            List<PaProyInvAsociadoDTO> listaPaProyInvAsociado = objectMapper
                    .convertValue(listaPaProyInvAsociadoGenerica.getLstObjectsDTO(), typeReferenceListPaProyInvAsociadoDTO);

            BpProyectoInversionDTO aux;

            for (PaProyInvAsociadoDTO paProyInvAsociadoDTO : listaPaProyInvAsociado) {

                peticion.setIdProyInversion(paProyInvAsociadoDTO.getIdProyInversion());

                aux = obtenerValorDistribuidoPOAIPorIdProyInversionYVigencia(peticion);

                if (aux.getValorDistribuido() != null) {
                    sumador = sumador.add(aux.getValorDistribuido());
                }

            }
        } else {

            List<PaPOAIVProyectoHisDTO> poaiProyectosHis =
                    sessionFacadePA.obtenerTodosPaPOAIVProyectoHisPorIdPlanAperturaAnterior(
                            peticion.getIdPlanAperturaAnterior(), peticion.getVigencia());

            BpProyectoInversionDTO aux;

            for (PaPOAIVProyectoHisDTO paPOAIVProyectoHisDTO : poaiProyectosHis) {

                peticion.setIdProyInversion(paPOAIVProyectoHisDTO.getIdProyInversion());

                aux = obtenerValorDistribuidoPOAIPorIdProyInversionYVigencia(peticion);

                if (aux.getValorDistribuido() != null) {
                    sumador = sumador.add(aux.getValorDistribuido());
                }

            }
        }
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        respuesta.setValorDistribuido(sumador);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;

    }

    @Override
    public GenericoDTO obtenerUbicacionInversionMPDPaPOAIPorIdPaActividadYAnio(PaActividadAsociadaDTO peticion)
            throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        if (peticion.getIdPlanAperturaAnterior().equals(0L)) {
            // Lista PaActUbicacionHis
            GenericoDTO listaPaPoaiVUbicacionGenerica = sessionFacadePA
                    .obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnio(peticion.getIdProyInversion(), peticion.getIdPaActividad(), peticion.getAnio(), peticion.getIdPlanAperturaPOAI());
            List<PaPOAIVUbicacionDTO> listaPaPoaiVUbicacion = objectMapper
                    .convertValue(listaPaPoaiVUbicacionGenerica.getLstObjectsDTO(), typeReferenceListPaPOAIVUbicacionDTO);

            List<PaPOAIVUbicacionDTO> listaUltima = new ArrayList<>();
            for (PaPOAIVUbicacionDTO obj : listaPaPoaiVUbicacion) {
                if (!listaUltima.stream().mapToLong(PaPOAIVUbicacionDTO::getIdPaUbicacion).boxed().collect(Collectors.toList()).contains(obj.getIdPaUbicacion())) {
                    listaUltima.add(obj);
                }
            }

            for (PaPOAIVUbicacionDTO paPOAIVUbicacionDTO : listaUltima) {
                PaActUbicacionDTO ubicacion = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(paPOAIVUbicacionDTO.getIdPaUbicacion());
                GenericoDTO genericoDatosUbicacion = sessionFacadePA.consultarVistaUbicacion(paPOAIVUbicacionDTO.getIdPaUbicacion());
                TypeReference<List<VistaDatosUbicacion>> typeVistaUbicacion = new TypeReference<List<VistaDatosUbicacion>>() {
                };
                List<VistaDatosUbicacion> vistaDatosUbicacion = objectMapper.convertValue(genericoDatosUbicacion.getLstObjectsDTO(), typeVistaUbicacion);
                if (vistaDatosUbicacion != null && !vistaDatosUbicacion.isEmpty()) {
                    ubicacion.setStrNivelGeografico(vistaDatosUbicacion.get(0).getNivelGeografico());
                    String uprUpz = vistaDatosUbicacion.get(0).getUpr() != null ? vistaDatosUbicacion.get(0).getUpr() : vistaDatosUbicacion.get(0).getUpz();
                    ubicacion.setUpzUpr(uprUpz);
                }
                paPOAIVUbicacionDTO.setDireccion(ubicacion.getDireccion() == null ? "N/A" : ubicacion.getDireccion());
                paPOAIVUbicacionDTO.setDenominacion(ubicacion.getDenominacion() == null ? "N/A" : ubicacion.getDenominacion());
                paPOAIVUbicacionDTO.setNombre(ubicacion.getUpzUpr() == null ? "N/A" : ubicacion.getUpzUpr());
            }

            respuesta.setLstObjectsDTO(new ArrayList<>(listaUltima));
        } else {
            // Lista PaActUbicacionHis
            GenericoDTO listaPaPoaiVUbicacionGenerica = sessionFacadePA
                    .obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnioHis(
                            peticion.getIdPaActividad(), peticion.getAnio(), peticion.getIdPlanAperturaAnterior());
            List<PaPOAIVUbicacionHisDTO> listaPaPoaiVUbicacion = objectMapper
                    .convertValue(listaPaPoaiVUbicacionGenerica.getLstObjectsDTO(), typeReferenceListPaPOAIVUbicacionHisDTO);

            List<PaPOAIVUbicacionHisDTO> listaUltima = new ArrayList<>();
            for (PaPOAIVUbicacionHisDTO obj : listaPaPoaiVUbicacion) {
                if (!listaUltima.stream().mapToLong(PaPOAIVUbicacionHisDTO::getIdPaUbicacion).boxed().collect(Collectors.toList()).contains(obj.getIdPaUbicacion())) {
                    listaUltima.add(obj);
                }
            }

            for (PaPOAIVUbicacionHisDTO paPOAIVUbicacionDTO : listaUltima) {
                PaActUbicacionDTO ubicacion = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(paPOAIVUbicacionDTO.getIdPaUbicacion());
                GenericoDTO genericoDatosUbicacion = sessionFacadePA.consultarVistaUbicacion(paPOAIVUbicacionDTO.getIdPaUbicacion());
                TypeReference<List<VistaDatosUbicacion>> typeVistaUbicacion = new TypeReference<List<VistaDatosUbicacion>>() {
                };
                List<VistaDatosUbicacion> vistaDatosUbicacion = objectMapper.convertValue(genericoDatosUbicacion.getLstObjectsDTO(), typeVistaUbicacion);
                if (vistaDatosUbicacion != null && !vistaDatosUbicacion.isEmpty()) {
                    ubicacion.setStrNivelGeografico(vistaDatosUbicacion.get(0).getNivelGeografico());
                    String uprUpz = vistaDatosUbicacion.get(0).getUpr() != null ? vistaDatosUbicacion.get(0).getUpr() : vistaDatosUbicacion.get(0).getUpz();
                    ubicacion.setUpzUpr(uprUpz);
                }
                paPOAIVUbicacionDTO.setDireccion(ubicacion.getDireccion() == null ? "N/A" : ubicacion.getDireccion());
                paPOAIVUbicacionDTO.setDenominacion(ubicacion.getDenominacion() == null ? "N/A" : ubicacion.getDenominacion());
                paPOAIVUbicacionDTO.setNombre(ubicacion.getUpzUpr() == null ? "N/A" : ubicacion.getUpzUpr());
            }

            respuesta.setLstObjectsDTO(new ArrayList<>(listaUltima));
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosPaAfsPOAIGlobal() throws SpddExceptions {
        GenericoDTO listaGenericaPaAfsPOAIGlobal = sessionFacadePA.obtenerTodosPaAfsPOAIGlobal();
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        if (!listaGenericaPaAfsPOAIGlobal.getLstObjectsDTO().isEmpty()) {
            List<PaAfsPOAIGlobalDTO> lista = objectMapper.convertValue(listaGenericaPaAfsPOAIGlobal.getLstObjectsDTO(),
                    typeReferenceListPaAfsPOAIGlobalDTO);
            for (PaAfsPOAIGlobalDTO paAfsPOAIGlobalDTO : lista) {

                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                + paAfsPOAIGlobalDTO.getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });
                paAfsPOAIGlobalDTO.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
            }

            listaGenericaPaAfsPOAIGlobal.setLstObjectsDTO(new ArrayList<>(lista));
            listaGenericaPaAfsPOAIGlobal.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            listaGenericaPaAfsPOAIGlobal.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        } else {
            listaGenericaPaAfsPOAIGlobal.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            listaGenericaPaAfsPOAIGlobal.setMsgRespuesta(NHSPDDMensajes
                    .obtenerMensaje(NHSPDDConstantes.MENSAJE_LISTA_VACIA, PaqueteMensajeEnum.MENSAJES, null));
        }
        return listaGenericaPaAfsPOAIGlobal;
    }

    @Override
    public RespuestaDTO validarPOAI(BpProyectoInversionDTO peticion) throws SpddExceptions, JsonProcessingException {
        RespuestaDTO respuesta = new RespuestaDTO();
        String[] idsProyectoInversion = peticion.getProyectosConcatenados().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
        String[] idsPOAIProyectos = peticion.getIdsPOAIProyectoConcatenados().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
        //Valida si tienen inconsistencias
        int primeraEjecucion = 1;
        for (String strProyectoInversion : idsProyectoInversion) {
            Long idProyInversion = Long.parseLong(strProyectoInversion.trim());
            BpProyectoInversionDTO proyecto = sessionFacadeBP.consultarProyInvPorId(idProyInversion);
            sessionFacadePA.inconsistenciasPOAI(idProyInversion, proyecto.getCodigoEntidad(), peticion.getIdPlanDesarrolloDistrital(), peticion.getVigencia(), primeraEjecucion);
            primeraEjecucion = 0;
        }
        for (String strIdPoaiProyecto : idsPOAIProyectos) {
            Long idPOAIProyecto = Long.parseLong(strIdPoaiProyecto.trim());
            GenericoDTO listaPaPOAIInconsistenciaGenerica = sessionFacadePA
                    .obtenerTodosPaPOAIInconsistenciaPorIdPOAIProyecto(idPOAIProyecto);
            List<PaPOAIInconsistenciaDTO> listaPaPOAIInconsistencia = objectMapper.convertValue(
                    listaPaPOAIInconsistenciaGenerica.getLstObjectsDTO(), typeReferenceListPaPOAIInconsistenciaDTO);
            if (!listaPaPOAIInconsistencia.isEmpty()) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_VALIDAR_POAI_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

                return respuesta;
            }
        }
        //Actualiza estados en caso de no tener inconsistencias
        for (String strIdPoaiProyecto : idsPOAIProyectos) {
            Long idPOAIProyecto = Long.parseLong(strIdPoaiProyecto.trim());
            PaPOAIProyectoDTO paPOAIProyecto = sessionFacadePA.obtenerPaPOAIProyectoPorId(idPOAIProyecto);
            paPOAIProyecto.setEstado(2L);
            sessionFacadePA.registrarPaPOAIProyecto(paPOAIProyecto);
        }

        Long idProyInversionLong = Long.parseLong(idsProyectoInversion[0].trim());
        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        BpProyectoInversionDTO proyectoInversion = sessionFacadeBP.consultarProyInvPorId(idProyInversionLong);
        proyecto.setIdPlanDesarrollo(proyectoInversion.getIdPlanDesarrolloDistrital());
        proyecto.setCodigoEntidad(proyectoInversion.getCodigoEntidad());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            PaAfsPlanAperturaDTO planAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorId(proyecto.getIdPlanApertura());
            planAperturaDTO.setEstado(NHSPDDConstantes.PLAN_APERTURA_POAI_VALIDADO); //Estado validado
            DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
            planAperturaDTO.setFecha(LocalDate.now().format(formatoFecha));
            sessionFacadePA.modificarPaAfsPlanAperturaDTO(planAperturaDTO);
            sessionFacadePA.realizarBorradoHistoricoPOAI(planAperturaDTO.getIdApertura());
            for (String strProyectoInversion : idsProyectoInversion) {
                Long idProyInversion = Long.parseLong(strProyectoInversion.trim());
                sessionFacadePA.realizarCopiaHistoricoPOAI(planAperturaDTO.getIdApertura(), idProyInversion);
            }
        }

        ConfiguracionNotificacionDTO configuracionNotificacionDTO =
                sessionFacadeAFS.consultarConfiguracionNotificacionPorOperacionOrigenYModulo(NHSPDDConstantes.OPERACION_VALIDAR_POAI, NHSPDDConstantes.MODULO_PA);

        BpProyectoInversionDTO proyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(idProyInversionLong);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + proyectoInversionDTO.getCodigoEntidad(),
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });
        EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);

        String usuarioSesion = request.getHeader(NHSPDDConstantes.USUARIO_SESSION);

        String mensaje = String.format(configuracionNotificacionDTO.getMensaje(),
                usuarioSesion, entidadDTO.getCodigoDistrital(), entidadDTO.getCodigoEntidad());

        appCoreUtil.generarAlertasAutomaticas(rolProfesional, NHSPDDConstantes.OPERACION_VALIDAR_POAI, NHSPDDConstantes.MODULO_PA, mensaje, null);

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDAR_POAI_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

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
                        peticion.setIdPlanApertura(paAfsPlanAperturaDTO.getIdApertura());
                        esValido = true;
                    }
                }
            }
        }

        return esValido;
    }

    @Override
    public PaAfsPlanificacionDTO obtenerVigenciaPOAI(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions, ParseException {

        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();

        ReglaNegocioLsDTO reglaNegocioTipoProcesoPOAI = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI);

        GenericoDTO listaPaAfsPlanificacionGenerica = sessionFacadePA
                .obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(peticion.getIdPlanDesarrollo(), reglaNegocioTipoProcesoPOAI.getValor());
        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(
                listaPaAfsPlanificacionGenerica.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);

        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMATO_FECHA_FILTRO);
        Date fechaActual = new Date();

        Date fechaInicio;
        Date fechaFinal;

        if (peticion.getTipoUsuario() == 0) {
            for (PaAfsPlanificacionDTO paAfsPlanificacionDTO : listaPaAfsPlanificacion) {
                fechaInicio = date.parse(paAfsPlanificacionDTO.getFechaInicioEal() + " "
                        + paAfsPlanificacionDTO.getHoraInicioEal() + NHSPDDConstantes.FECHA_HORA_INICIAL_AUX);
                fechaFinal = date.parse(paAfsPlanificacionDTO.getFechaFinalEal() + " "
                        + paAfsPlanificacionDTO.getHoraFinalEal() + NHSPDDConstantes.FECHA_HORA_INICIAL_AUX);
                if (fechaInicio.before(fechaActual) && fechaFinal.after(fechaActual)) {
                    respuesta.setVigencia(paAfsPlanificacionDTO.getVigencia());
                }
            }
        } else {
            for (PaAfsPlanificacionDTO paAfsPlanificacionDTO : listaPaAfsPlanificacion) {
                fechaInicio = date.parse(paAfsPlanificacionDTO.getFechaInicioEal() + " "
                        + paAfsPlanificacionDTO.getHoraInicioSdp() + NHSPDDConstantes.FECHA_HORA_INICIAL_AUX);

                fechaFinal = date.parse(paAfsPlanificacionDTO.getFechaFinalSdp() + " "
                        + paAfsPlanificacionDTO.getHoraFinalSdp() + NHSPDDConstantes.FECHA_HORA_INICIAL_AUX);

                if (fechaInicio.before(fechaActual) && fechaFinal.after(fechaActual)) {
                    respuesta.setVigencia(paAfsPlanificacionDTO.getVigencia());
                }
            }
        }

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public PaAfsPlanificacionDTO obtenerVigenciaPaAfsPlanificacionPorProcesoYRol(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions {

        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        ReglaNegocioLsDTO reglaNegocioTipoPlanLocal = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL);

        GenericoDTO listaPaAfsPlanificacionGenerica = sessionFacadePA
                .obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(peticion.getIdPlanDesarrollo(),
                        peticion.getIdLsTipoPlan(), peticion.getIdLsProceso(), peticion.getVigencia());

        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(
                listaPaAfsPlanificacionGenerica.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);

        for (PaAfsPlanificacionDTO lista : listaPaAfsPlanificacion) {
            if (peticion.getTipoUsuarioEal() == 1L && validacionRangoEnFechaActual(lista.getFechaInicioEal(), lista.getHoraInicioEal(),
                    lista.getFechaFinalEal(), lista.getHoraFinalEal())) {
                respuesta = lista;
            }
            if (peticion.getTipoUsuarioSdp() == 1L && validacionRangoEnFechaActual(lista.getFechaInicioSdp(), lista.getHoraInicioSdp(),
                    lista.getFechaFinalSdp(), lista.getHoraFinalSdp())) {
                respuesta = lista;
            }


            if (peticion.getIdLsTipoPlan().equals(reglaNegocioTipoPlanLocal.getValor()) && peticion.getTipoUsuarioGerenciaN2() == 1L && validacionRangoEnFechaActual(lista.getFechaInicioN2(), lista.getHoraInicioN2(),
                    lista.getFechaFinN2(), lista.getHoraFinN2())) {
                respuesta = lista;
            }

        }
        if (respuesta.getIdPlanificacion() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    /**
     * Metodo que permite la validacion del Rango En Fecha Actual
     *
     * @param fechaInicio1 String que contiene la fecha Inicio 1 para la validacion
     * @param horaInicio1  String que contiene la hora Inicio 1 para la validacion
     * @param fechaFinal1  String que contiene la fecha Final 1 para la validacion
     * @param horaFinal1   String que contiene la hora Final 1 para la validacion
     * @return un boleano que contiene true o false dependiendo la consulta
     */
    private boolean validacionRangoEnFechaActual(String fechaInicio1, String horaInicio1, String fechaFinal1,
                                                 String horaFinal1) {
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
        String fechaFinal;
        fechaFinal = fecha;
        fechaFinal += " " + hora;
        SimpleDateFormat formato = new SimpleDateFormat(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);
        Date fechaDate = null;
        try {
            fechaDate = formato.parse(fechaFinal);
        } catch (ParseException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, PaPOAIConsultarService.class);
        }
        return fechaDate;
    }

    @Override
    public GenericoDTO consultarTodosPaPOAIInconsistenciaPorFiltro(PaPOAIInconsistenciaDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta;
        if (peticion.getIdPlanAperturaAnterior().equals(0L)) {
            respuesta = sessionFacadePA.consultarTodosPaPOAIInconsistenciaPorFiltro(peticion);
        } else {
            respuesta = sessionFacadePA.consultarTodosPaPOAIInconsistenciaPorFiltroHis(peticion);
        }
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPaPOAIInconsistenciaPorFiltroOpcionTodosProyectos(PaPOAIInconsistenciaDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        String[] arregloIdsProyInversion = peticion.getIdProyInversionConcatenados().split(NHSPDDConstantes.CARACTER_COMA);
        List<Object> listaPaPOAIInconsistencia = new ArrayList<>();
        GenericoDTO respuestaTemp;
        for (String idProyInversionTemp : arregloIdsProyInversion) {
            peticion.setIdProyInversion(Long.parseLong(idProyInversionTemp));
            respuestaTemp = sessionFacadePA.consultarTodosPaPOAIInconsistenciaPorFiltro(peticion);
            listaPaPOAIInconsistencia.addAll(respuestaTemp.getLstObjectsDTO());
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaPOAIInconsistencia));
        respuesta.setTotal((long) listaPaPOAIInconsistencia.size());
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public PaAfsPlanificacionDTO obtenerVigenciaPaAfsPlanificacionPorProceso(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions {
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        ReglaNegocioLsDTO reglaNegocioTipoPlanLocal = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL);

        if (peticion.getIdPlanLocal() != null && peticion.getIdPlanDesarrollo() == null) {
            PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanLocal());
            peticion.setIdPlanDesarrollo(pdl.getIdPlanDesarrollo());
        }

        GenericoDTO listaPaAfsPlanificacionGenerica = sessionFacadePA
                .obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(peticion.getIdPlanDesarrollo(),
                        peticion.getIdLsTipoPlan(), peticion.getIdLsProceso(), peticion.getVigencia());

        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(
                listaPaAfsPlanificacionGenerica.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);

        for (PaAfsPlanificacionDTO lista : listaPaAfsPlanificacion) {
            if (peticion.getIdLsTipoPlan().equals(reglaNegocioTipoPlanLocal.getValor())) {

                if (validacionRangoEnFechaActual(lista.getFechaInicioEal(), lista.getHoraInicioEal(),
                        lista.getFechaFinalSdp(), lista.getHoraFinalSdp())) {
                    respuesta = lista;
                }

            } else {

                if (validacionRangoEnFechaActual(lista.getFechaInicioEal(), lista.getHoraInicioEal(),
                        lista.getFechaFinN2(), lista.getHoraFinN2())) {
                    respuesta = lista;
                }
                if (validacionRangoEnFechaActual(lista.getFechaInicioEal(), lista.getHoraInicioEal(),
                        lista.getFechaFinalSdp(), lista.getHoraFinalSdp())) {
                    respuesta = lista;
                }
            }
        }


        if (respuesta.getIdLsProceso() != null && peticion.getDescripcion() != null && peticion.getDescripcion().equals("cronograma")) {
            ReglaNegocioLsDTO reglaNegocioActualizacion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION);
            if (respuesta.getIdLsProceso().equals(reglaNegocioActualizacion.getValor())) { //Si se está consultando actualización
                ReglaNegocioLsDTO reglaNegocioProgramacion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
                ReglaNegocioLsDTO reglaNegocioReprogramacion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION);
                List<PaAfsPlanificacionDTO> planificaciones = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYVigenciaDiferenteIDDesc(respuesta.getIdPlanDesarrollo(), respuesta.getVigencia(), respuesta.getIdPlanificacion(), respuesta.getIdLsTipoPlan());

                //Si la planificación de actualización es la primera del año (despues de programacion o reprogramacion)
                if (planificaciones.get(0).getIdLsProceso().equals(reglaNegocioProgramacion.getValor())
                        || planificaciones.get(0).getIdLsProceso().equals(reglaNegocioReprogramacion.getValor())) {
                    respuesta.setFechaReporte(planificaciones.get(0).getFechaReporte());
                }
            }
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbicacionHisPorIdPaActividad(Long idPaActividad) throws SpddExceptions {

        GenericoDTO listaPaActUbicacionHisGenerica = sessionFacadePA
                .obtenerTodosPaActUbicacionHisPorIdPaActividad(idPaActividad);
        List<PaActUbicacionHisDTO> listaPaActUbicacionHis = objectMapper
                .convertValue(listaPaActUbicacionHisGenerica.getLstObjectsDTO(), typeReferenceListPaActUbicacionHisDTO);

        GenericoDTO listaPaActUbiDesagregacHisGenerica;

        for (PaActUbicacionHisDTO paActUbicacionHisDTO : listaPaActUbicacionHis) {
            listaPaActUbiDesagregacHisGenerica = sessionFacadePA
                    .obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacion(paActUbicacionHisDTO.getIdPaUbicacion());
            objectMapper.convertValue(listaPaActUbiDesagregacHisGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregacHisDTO);
        }

        return null;
    }

    @Override
    public GenericoDTO pruebaPOAI(Long id) throws SpddExceptions {

        return sessionFacadePA.obtenerTodosPaActUbicacionHisPorIdPaActividad(id);
    }

    @Override
    public GenericoDTO obtenerEntidadesCuotaPoaiPorPDD(Long idPlanDesarrollo) throws SpddExceptions {
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL);

        ReglaNegocioLsDTO reglaNegocioTipoProcesoPoai = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI);

        GenericoDTO listaPaAfsPlanificacionGenerica = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(
                idPlanDesarrollo, reglaNegocioTipoProcesoPoai.getValor());

        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(
                listaPaAfsPlanificacionGenerica.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);

        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacionFinal = new ArrayList<>();

        List<PaAfsPlanAperturaDTO> listaPaAfsPlanAperturaEntidades = new ArrayList<>();

        GenericoDTO genericoDto;
        GenericoDTO respuesta = new GenericoDTO();

        for (PaAfsPlanificacionDTO lista : listaPaAfsPlanificacion) {
            if (validacionRangoEnFechaActual(lista.getFechaInicioEal(), lista.getHoraInicioEal(),
                    lista.getFechaFinalSdp(), lista.getHoraFinalSdp())) {
                listaPaAfsPlanificacionFinal.add(lista);
            }
        }

        if (listaPaAfsPlanificacionFinal.size() > 1) {
            for (PaAfsPlanificacionDTO listaPla : listaPaAfsPlanificacionFinal) {
                genericoDto = sessionFacadePA.obtenerPlanAperturaPorPlanificacion(listaPla.getIdPlanificacion());
                if (genericoDto != null && genericoDto.getLstObjectsDTO() != null) {

                    List<PaAfsPlanAperturaDTO> listaPaAfsPlanAperturaDto = objectMapper
                            .convertValue(genericoDto.getLstObjectsDTO(), typeReferenceListPaAfsPlanAperturaDTO);

                    listaPaAfsPlanAperturaEntidades.addAll(listaPaAfsPlanAperturaDto);
                }
            }

        } else if (listaPaAfsPlanificacionFinal.size() == 1) {
            genericoDto = sessionFacadePA
                    .obtenerPlanAperturaPorPlanificacion(listaPaAfsPlanificacionFinal.get(0).getIdPlanificacion());
            if (genericoDto != null && genericoDto.getLstObjectsDTO() != null) {

                List<PaAfsPlanAperturaDTO> listaPaAfsPlanAperturaDto = objectMapper
                        .convertValue(genericoDto.getLstObjectsDTO(), typeReferenceListPaAfsPlanAperturaDTO);

                listaPaAfsPlanAperturaEntidades.addAll(listaPaAfsPlanAperturaDto);
            }
        }

        for (PaAfsPlanAperturaDTO listaPaAfsPlanAperturaDTO : listaPaAfsPlanAperturaEntidades) {

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + listaPaAfsPlanAperturaDTO.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            listaPaAfsPlanAperturaDTO.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
        }
        listaPaAfsPlanAperturaEntidades.sort(Comparator.comparing(PaAfsPlanAperturaDTO::getCodigoEntidad));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaAfsPlanAperturaEntidades));
        return respuesta;
    }

    @Override
    public RespuestaDTO inconsistenciasPOAI(PaPOAIInconsistenciaDTO peticion)
            throws SpddExceptions {
        RespuestaDTO response = new RespuestaDTO();
        String[] idProyectos = peticion.getIdProyInversionConcatenados().split(NHSPDDConstantes.CARACTER_COMA);
        Long idPlanDesarrollo;
        if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
            PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
            idPlanDesarrollo = pdl.getIdPlanDesarrollo();
        } else {
            idPlanDesarrollo = peticion.getIdPlanDesarrollo();
        }
        //Para que no elimine los proyectos concatenados sino únicamente en la primera ejecución
        int primeraVez = 1;
        if (peticion.getIdPlanAperturaAnterior().equals(0L)) {
            for (String idProyecto : idProyectos) {
                sessionFacadePA.inconsistenciasPOAI(Long.parseLong(idProyecto.trim()), peticion.getCodigoEntidad(), idPlanDesarrollo, peticion.getVigencia(), primeraVez);
                primeraVez = 0;
            }
        }
        return response;

    }

    @Override
    public GenericoDTO consultarProyectosDesactualizadosFichaEbiPoai(PaProyInvAsociadoDTO peticion) throws SpddExceptions {
        String usuarioSesion = request.getHeader(NHSPDDConstantes.USUARIO_SESSION);
        ParametroGeneralDTO parametroAnioVigente = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
        GenericoDTO respuestaDTO = new GenericoDTO();
        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        if (Boolean.TRUE.equals(peticion.getEsPdl())) {
            proyecto.setIdPlanLocal(peticion.getIdPlanDesarrollo());
        } else {
            proyecto.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        }
        proyecto.setVigencia(Long.valueOf(parametroAnioVigente.getArgumento()));
        proyecto.setUsuarioFiltroProyectos(usuarioSesion);
        String[] arregloIdsProyInversion = peticion.getCodigoEntidad().split(NHSPDDConstantes.CARACTER_COMA);
        AtomicReference<String> codigosProyectosDesactualizados = new AtomicReference<>("");
        for (String codigoEntidad : arregloIdsProyInversion) {
            proyecto.setCodigoEntidad(codigoEntidad);
            GenericoDTO genericoProyectosPA = consultarTodosBpProyectoInversionRegistradosParaAsociarAPA(proyecto);
            List<BpProyectoInversionDTO> listaProyectosPA = objectMapper.convertValue(genericoProyectosPA.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO);
            listaProyectosPA.forEach(bpProyecto -> {
                if (bpProyecto.getVersionNueva() != null) {
                    codigosProyectosDesactualizados.getAndUpdate(v -> v + ", " + bpProyecto.getCodigoEntidad() + "-" + bpProyecto.getCodigoProyecto());
                }
            });
        }
        String codigos = codigosProyectosDesactualizados.get();
        if (!StringUtils.isEmpty(codigos)) {
            codigos = codigos.substring(1);
            respuestaDTO.setMsgRespuesta(codigos);
            respuestaDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
        } else {
            respuestaDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        }
        return respuestaDTO;
    }

    /**
     * Metodo que permite consultar Todos Bp Proyecto Inversion Registrados Para Asociar APA
     *
     * @param peticion objeto de tipo PaProyInvAsociadoDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    private GenericoDTO consultarTodosBpProyectoInversionRegistradosParaAsociarAPA(PaProyInvAsociadoDTO peticion)
            throws SpddExceptions {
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
        if (peticion.getEntidadDelegar() != null && peticion.getEntidadDelegar().getGestionProyectos() != null
                && peticion.getEntidadDelegar().getGestionProyectos() == 1) {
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
        appCoreUtil.setSectorABpProyectoInversion(respuesta);
        HashMap<Long, BpProyectoInversionDTO> proyectosAgregados = new HashMap<>();

        TypeReference<List<BpProyectoInversionDTO>> typeBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> listaBpProyectoInversionDTO = objectMapper
                .convertValue(respuesta.getLstObjectsDTO(), typeBpProyectoInversionDTO);

        setApropiacionYReservasDeInformacionPresupuestalParaEntidadAL(respuesta, peticion);
        setPonderacionParaEntidadAL(respuesta, peticion);

        for (BpProyectoInversionDTO bpProyectoInversionDTOAux : listaBpProyectoInversionDTO) {
            if (!proyectosAgregados.containsKey(bpProyectoInversionDTOAux.getCodigoProyecto())) {
                setApropiacionYReservasDeInformacionPresupuestalParaProyectoInversion(bpProyectoInversionDTOAux,
                        peticion);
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
        }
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

            for (InformacionPresupuestalDTO informacionPresupuestalDTOAux : listaInformacionPresupuestalDTO) {
                if (informacionPresupuestalDTOAux.getApropiacionDefinitiva() != null) {
                    proyectoInversionApropiacion = proyectoInversionApropiacion
                            .add(informacionPresupuestalDTOAux.getApropiacionDefinitiva());
                }
                if (informacionPresupuestalDTOAux.getApropiacionReserva() != null) {
                    proyectoInversionReservas = proyectoInversionReservas
                            .add(informacionPresupuestalDTOAux.getApropiacionReserva());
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
     * @throws SpddExceptions excepcion general de Segplan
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
}
