package co.gov.sdp.spdd.core.pa.service.afsplanificaalerta;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.ArgumentoListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.pa.iservice.afsplanificaalerta.IAFSPlanificaAlertaConsultarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.MetodosRest;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;

/**
 * Clase contiene los metodos y servicio para la consulta del modulo de planficacion de alertas AFS
 *
 * @author Nicolas Zuluaga
 * @version 1.0 09/11/2020
 */
@Service
public class AFSPlanificaAlertaConsultarService extends TipoReferenciaConversion
        implements IAFSPlanificaAlertaConsultarService {

    /**
     * Inyeccion del SessionFacade del modulo PA
     */
    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    HttpServletRequest request;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Override
    public GenericoDTO obtenerPlanAperturaPorPlanificacion(Long idPlanificacion) throws SpddExceptions {
        GenericoDTO genericoDto = sessionFacadePA.obtenerPlanAperturaPorPlanificacion(idPlanificacion);
        if (genericoDto != null && genericoDto.getLstObjectsDTO() != null) {
            com.fasterxml.jackson.core.type.TypeReference<List<PaAfsPlanAperturaDTO>> typeListaPlanApertura = new com.fasterxml.jackson.core.type.TypeReference<List<PaAfsPlanAperturaDTO>>() {
            };
            List<PaAfsPlanAperturaDTO> listaPaAfsPlanAperturaDto = objectMapper
                    .convertValue(genericoDto.getLstObjectsDTO(), typeListaPlanApertura);

            String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
            entidad.agregarToken(token.substring(6));

            for (PaAfsPlanAperturaDTO paAfsPlanAperturaDTO : listaPaAfsPlanAperturaDto) {
                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                + paAfsPlanAperturaDTO.getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });
                paAfsPlanAperturaDTO.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                switch (String.valueOf(paAfsPlanAperturaDTO.getEstado())) {
                    case "1":
                        paAfsPlanAperturaDTO.setStringEstado("Abierto");
                        break;
                    case "2":
                        paAfsPlanAperturaDTO.setStringEstado("Cerrado sin validación");
                        break;
                    case "3":
                        paAfsPlanAperturaDTO.setStringEstado("Validado");
                        break;
                    default:
                        paAfsPlanAperturaDTO.setStringEstado("Cerrado");
                }
                paAfsPlanAperturaDTO.setFecha(paAfsPlanAperturaDTO.getFecha() == null ? NHSPDDConstantes.VALUE_SIN_DATOS : paAfsPlanAperturaDTO.getFecha());
            }
            genericoDto.setLstObjectsDTO(new ArrayList<>(listaPaAfsPlanAperturaDto));
            genericoDto.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            genericoDto.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PLAN_APERTURA_POR_PLANIFICACION,
                            PaqueteMensajeEnum.MENSAJES, null));
        } else {
            genericoDto = new GenericoDTO();
            genericoDto.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            genericoDto.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_OBTENER_PLAN_APERTURA_POR_PLANIFICACION, PaqueteMensajeEnum.ERRORES,
                    null));
            genericoDto.setLstObjectsDTO(null);
        }
        return genericoDto;
    }

    @Override
    public GenericoDTO consultarTodosPaAfsPlanificacionfiltrardo(PaAfsPlanificacionDTO paAfsPlanificacionDTO)
            throws SpddExceptions {
        // Variables de respuesta y consulta del pdd vigente
        PddDTO pddVigente = sessionFacadeIP.consultarPddVigente();

//        paAfsPlanificacionDTO.setIdPlanDesarrollo(pddVigente.getIdPlanDesarrollo());
        // lista de PaAfsPlanificacion existentes
        GenericoDTO listaGenericaPaAfsPlanificacion = sessionFacadePA
                .consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
        if (!listaGenericaPaAfsPlanificacion.getLstObjectsDTO().isEmpty()) {
            List<PaAfsPlanificacionDTO> planes = objectMapper.convertValue(listaGenericaPaAfsPlanificacion.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);
            planes.forEach(k-> k.setPertenecePlanVigente(k.getIdPlanDesarrollo().equals(pddVigente.getIdPlanDesarrollo())));
            listaGenericaPaAfsPlanificacion.setLstObjectsDTO(new ArrayList<>(planes));
            listaGenericaPaAfsPlanificacion.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            listaGenericaPaAfsPlanificacion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            listaGenericaPaAfsPlanificacion.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            listaGenericaPaAfsPlanificacion.setMsgRespuesta(NHSPDDMensajes
                    .obtenerMensaje(NHSPDDConstantes.MENSAJE_LISTA_VACIA, PaqueteMensajeEnum.MENSAJES, null));
        }
        return listaGenericaPaAfsPlanificacion;
    }

    @Override
    public GenericoDTO consultarTodosPaAfsPlanValidacion() throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.consultarTodosPaAfsPlanValidacion();
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        RespuestaApiDTO<EntidadSeguridadDTO> entidades;
        entidad.agregarToken(token.substring(6));
        List<PaAfsPlanValidacionDTO> listaPaAfsPlanValidacionDTO = objectMapper
                .convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaAfsPlanValidacionDTO);
        List<PaAfsPlanValidacionDTO> listaFinal = new ArrayList<>();
        if (!listaPaAfsPlanValidacionDTO.isEmpty()) {
            for (PaAfsPlanValidacionDTO paAfsPlanValidacionDTO : listaPaAfsPlanValidacionDTO) {
                PaAfsPlanValidacionDTO auxiliar = new PaAfsPlanValidacionDTO();
                auxiliar.setIdValidacion(paAfsPlanValidacionDTO.getIdValidacion());
                auxiliar.setIdPlanificacion(paAfsPlanValidacionDTO.getIdPlanificacion());
                auxiliar.setValidado(paAfsPlanValidacionDTO.getValidado());
                auxiliar.setObservaciones(paAfsPlanValidacionDTO.getObservaciones());
                auxiliar.setFecha(paAfsPlanValidacionDTO.getFecha());
                auxiliar.setCodigoEntidad(paAfsPlanValidacionDTO.getCodigoEntidad());
                entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                + paAfsPlanValidacionDTO.getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });

                auxiliar.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                listaFinal.add(auxiliar);
            }

        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaFinal));
        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_LISTA_VACIA,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PaAfsPlanValidacionDTO obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(String codigoEntidad,
                                                                                         Long idPlanificacion) throws SpddExceptions {

        PaAfsPlanValidacionDTO respuesta;
        respuesta = sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(idPlanificacion,
                codigoEntidad);

        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_AFS_PLAN_VALIDACION_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new PaAfsPlanValidacionDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_AFS_PLAN_VALIDACION_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodasLasPlanificacionesOrdenadasConsecutivoDesc() throws SpddExceptions {
        GenericoDTO respuesta;
        respuesta = sessionFacadePA.obtenerTodasLasPlanificacionesOrdenadasConsecutivoDesc();
        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_LISTA_VACIA,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO validacionSelectTipoProcesoPlanificacion(Long idPlanDesarrollo, Long idLsTipoPlan) throws SpddExceptions {
        GenericoDTO listaSimple = new GenericoDTO();

        ReglaNegocioLsDTO reglaNegocioTipoSeguimiento = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
        ArgumentoListaSimpleDTO argumentoProgamacion = sessionFacadeAFS.consultarArgumentoListaSimplePorId(reglaNegocioTipoSeguimiento.getValor());

        GenericoDTO planificacion = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(idPlanDesarrollo, idLsTipoPlan, reglaNegocioTipoSeguimiento.getValor(), null);
        if (planificacion.getLstObjectsDTO().isEmpty()) {
            listaSimple.getLstObjectsDTO().add(argumentoProgamacion);
        } else {
            listaSimple = sessionFacadeAFS.obtenerArgumentoPorNombre(NHSPDDConstantes.NOMBRE_LISTA_SIMPLE_SEGUIMIENTO);
        }

        return listaSimple;
    }

    @Override
    public GenericoDTO obtenerPlanAperturaPorPlanificacionTrigger(Long idPlanificacion) throws SpddExceptions {
        GenericoDTO genericoDto = sessionFacadePA.obtenerPlanAperturaPorPlanificacion(idPlanificacion);
        if (genericoDto != null && genericoDto.getLstObjectsDTO() != null) {
            TypeReference<List<PaAfsPlanAperturaDTO>> typeListaPlanApertura = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
            };
            List<PaAfsPlanAperturaDTO> listaPaAfsPlanAperturaDto = objectMapper
                    .convertValue(genericoDto.getLstObjectsDTO(), typeListaPlanApertura);

            for (PaAfsPlanAperturaDTO paAfsPlanAperturaDTO : listaPaAfsPlanAperturaDto) {
                switch (String.valueOf(paAfsPlanAperturaDTO.getEstado())) {
                    case "1":
                        paAfsPlanAperturaDTO.setStringEstado("Abierto");
                        break;
                    case "2":
                        paAfsPlanAperturaDTO.setStringEstado("Cerrado sin validación");
                        break;
                    case "3":
                        paAfsPlanAperturaDTO.setStringEstado("Validado");
                        break;
                    default:
                        paAfsPlanAperturaDTO.setStringEstado("Cerrado");
                }
                paAfsPlanAperturaDTO.setFecha(paAfsPlanAperturaDTO.getFecha() == null ? NHSPDDConstantes.VALUE_SIN_DATOS : paAfsPlanAperturaDTO.getFecha());

            }
            genericoDto.setLstObjectsDTO(new ArrayList<>(listaPaAfsPlanAperturaDto));
            genericoDto.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            genericoDto.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PLAN_APERTURA_POR_PLANIFICACION,
                            PaqueteMensajeEnum.MENSAJES, null));
        } else {
            genericoDto = new GenericoDTO();
            genericoDto.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            genericoDto.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_OBTENER_PLAN_APERTURA_POR_PLANIFICACION, PaqueteMensajeEnum.ERRORES,
                    null));
            genericoDto.setLstObjectsDTO(null);
        }
        return genericoDto;
    }

    @Override
    public GenericoDTO consultarTodosPlanValidacionPorPlanificacion(Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.consultarTodosPlanValidacionPorPlanificacion(idPlanificacion);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        RespuestaApiDTO<EntidadSeguridadDTO> entidades;
        entidad.agregarToken(token.substring(6));
        List<PaAfsPlanValidacionDTO> listaPaAfsPlanValidacionDTO = objectMapper
                .convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaAfsPlanValidacionDTO);
        List<PaAfsPlanValidacionDTO> listaFinal = new ArrayList<>();
        if (!listaPaAfsPlanValidacionDTO.isEmpty()) {
            for (PaAfsPlanValidacionDTO paAfsPlanValidacionDTO : listaPaAfsPlanValidacionDTO) {
                PaAfsPlanValidacionDTO auxiliar = new PaAfsPlanValidacionDTO();
                auxiliar.setIdValidacion(paAfsPlanValidacionDTO.getIdValidacion());
                auxiliar.setIdPlanificacion(paAfsPlanValidacionDTO.getIdPlanificacion());
                auxiliar.setValidado(paAfsPlanValidacionDTO.getValidado());
                auxiliar.setObservaciones(paAfsPlanValidacionDTO.getObservaciones());
                auxiliar.setFecha(paAfsPlanValidacionDTO.getFecha());
                auxiliar.setCodigoEntidad(paAfsPlanValidacionDTO.getCodigoEntidad());
                entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                + paAfsPlanValidacionDTO.getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });

                auxiliar.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                listaFinal.add(auxiliar);
            }

        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaFinal));
        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_LISTA_VACIA,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPlanValidacionPorPlanificacionPublic(Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.consultarTodosPlanValidacionPorPlanificacion(idPlanificacion);
        List<PaAfsPlanValidacionDTO> listaPaAfsPlanValidacionDTO = objectMapper
                .convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaAfsPlanValidacionDTO);
        List<PaAfsPlanValidacionDTO> listaFinal = new ArrayList<>();
        if (!listaPaAfsPlanValidacionDTO.isEmpty()) {
            for (PaAfsPlanValidacionDTO paAfsPlanValidacionDTO : listaPaAfsPlanValidacionDTO) {
                PaAfsPlanValidacionDTO auxiliar = new PaAfsPlanValidacionDTO();
                auxiliar.setIdValidacion(paAfsPlanValidacionDTO.getIdValidacion());
                auxiliar.setIdPlanificacion(paAfsPlanValidacionDTO.getIdPlanificacion());
                auxiliar.setValidado(paAfsPlanValidacionDTO.getValidado());
                auxiliar.setObservaciones(paAfsPlanValidacionDTO.getObservaciones());
                auxiliar.setFecha(paAfsPlanValidacionDTO.getFecha());
                auxiliar.setCodigoEntidad(paAfsPlanValidacionDTO.getCodigoEntidad());
                listaFinal.add(auxiliar);
            }

        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaFinal));
        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_LISTA_VACIA,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }
}
