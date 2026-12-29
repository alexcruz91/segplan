package co.gov.sdp.spdd.core.pa.service.paubicacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ParametroGeneralDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.GeoQueryDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbicacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActividadAsociadaGeoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAvanceRecursoProyPx;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.pa.iservice.paubicacion.IPAUbicacionConsultarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.MetodosRest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo PA
 * capitulo de Ubicacion. Permite que el controlador pueda utilizar los
 * servicios de Consultar
 *
 * @author Juan Sebastian Gonzalez
 * @version 1.0 09/11/2020
 */
@Service
public class PAUbicacionConsultarService implements IPAUbicacionConsultarService {

    /**
     * Inyeccion del SessionFacade del modulo PA
     */
    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    HttpServletRequest request;

    @Override
    public PaActividadAsociadaGeoDTO consultarActividadAsociadaPorIdActividad(Long idPaActividad)
            throws SpddExceptions {
        PaActividadAsociadaGeoDTO respuesta;
        respuesta = sessionFacadePA.obtenerActividadAsociadaPorIdActividad(idPaActividad);

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        if (respuesta.getCodigoEntidad() != null) {
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + respuesta.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            respuesta.setEntidad(entidades.getObjetos().get(0).getNombre());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
            //Se consulta el anio de Vigencia
            //Ctl. 22553 - RCOSTA - 20210625
            ParametroGeneralDTO parametroGeneralDTO = sessionFacadeAFS
                    .consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);

            if (parametroGeneralDTO.getCodigoParametro() != null) {
                respuesta.setYear(parametroGeneralDTO.getArgumento());
            }
        } else {
            respuesta = new PaActividadAsociadaGeoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodasLasTematicasGeo() throws SpddExceptions {
        GenericoDTO respuesta;
        respuesta = sessionFacadePA.consultarTodasLasTematicasGeo();

        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TEMATIC_ALL_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TEMATIC_ALL_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodasLasUbicacionesConInfoGeoPorIdActividad(Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta;
        respuesta = sessionFacadePA.consultarTodasLasUbicacionesConInfoGeoPorIdActividad(idPaActividad);
        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TEMATIC_ALL_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TEMATIC_ALL_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PaActUbicacionDTO consultarUbicacionPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {
        PaActUbicacionDTO respuesta = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(idPaUbicacion);
        if (respuesta != null && respuesta.getIdPaUbicacion() != null) {
            respuesta = sessionFacadePA.obtenerAsociacionGEOUbicacion(respuesta);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TEMATIC_ALL_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new PaActUbicacionDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TEMATIC_ALL_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO ejecutarSqlGEO(GeoQueryDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta;
        respuesta = sessionFacadePA.consultarVistaUbicacion(peticion.getUb());
        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TEMATIC_ALL_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TEMATIC_ALL_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public RespuestaDTO cargarMetaPlan(Long idPaActividad, Long idPaUbicacion) throws SpddExceptions {
        RespuestaDTO respuesta = new RespuestaDTO();
        String aux = "";
        aux = sessionFacadeIP.cargarMetaPlan(idPaActividad, idPaUbicacion);
        if (aux != null) {
            respuesta.setLenguaje(aux);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TEMATIC_ALL_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TEMATIC_ALL_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public List<PaAvanceRecursoProyPx> obtenerAvanceRecursoProyPx(PaActUbicacionDTO peticion) {
        List<PaAvanceRecursoProyPx> respuesta = new ArrayList<>();
        if (peticion.getPg() != null && !peticion.getPg().isEmpty()) {
            respuesta.addAll(sessionFacadePA.obtenerListaPaAvanceRecursoProyPxByidGeoUbiPg(peticion.getPg()));
        }
        if (peticion.getPt() != null && !peticion.getPt().isEmpty()) {
            respuesta.addAll(sessionFacadePA.obtenerListaPaAvanceRecursoProyPxByidGeoUbiPt(peticion.getPt()));
        }
        if (peticion.getPl() != null && !peticion.getPl().isEmpty()) {
            respuesta.addAll(sessionFacadePA.obtenerListaPaAvanceRecursoProyPxByidGeoUbiPl(peticion.getPl()));
        }
        return respuesta;
    }

}
