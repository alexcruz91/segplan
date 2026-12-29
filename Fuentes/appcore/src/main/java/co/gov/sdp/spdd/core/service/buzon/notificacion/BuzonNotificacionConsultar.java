package co.gov.sdp.spdd.core.service.buzon.notificacion;

import co.gov.sdp.nhspdd.common.dto.BuzonNotificacionesDTO;
import co.gov.sdp.nhspdd.common.dto.ConfiguracionNotificacionDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.buzon.notificacion.IBuzonNotificacionConsultar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IBuzonNotificacioneServiceRepo;
import co.gov.sdp.spdd.data.mapper.BuzonNotificacionesMapper;
import co.gov.sdp.spdd.data.model.afs.BuzonNotificaciones;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.MetodosRest;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Clase que implementa los metodos de consulta de la clase buzonNotificaciones
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class BuzonNotificacionConsultar extends TipoReferenciaConversion
        implements IBuzonNotificacionConsultar {

    // Servicio que permite convertir un dto a una entidad y viceversa
    @Autowired
    BuzonNotificacionesMapper mapper;

    // Servicio que permite traer las operaciones basicas de la bd
    @Autowired
    IBuzonNotificacioneServiceRepo buzonNotificacionesServiceRepo;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    MetodosRest<RespuestaApiDTO<UsuariosSeguridadDTO>> usuario;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    HttpServletRequest request;

    @Override
    public GenericoDTO obtenerTodosAdmin() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BuzonNotificaciones> entidad = buzonNotificacionesServiceRepo.obtenerTodos();
        List<BuzonNotificacionesDTO> listaRespuesta = mapper.buzonNotificacionesEntitiesToDTO(entidad);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_ADMIN_BUZON_NOTIFICACION, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;

    }

    @Transactional
    @Override
    public GenericoDTO obtenerTodosPorUsuario(String usuario) throws SpddExceptions {
        GenericoDTO genericoDTO = sessionFacadeAFS.obtenerBuzonPorUsuario(usuario);
        genericoDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        genericoDTO.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_POR_USUARIO_BUZON_NOTIFICACION,
                        PaqueteMensajeEnum.MENSAJES, null));

        return genericoDTO;
    }

    @Transactional
    @Override
    public Long notificacionesPorUsuario(BuzonNotificacionesDTO buzonNotificacionesDTO) throws SpddExceptions {
        return sessionFacadeAFS.notificacionesPorUsuario(buzonNotificacionesDTO);
    }

    @Override
    public GenericoDTO obtenerPaginado(BuzonNotificacionesDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeAFS.consultarBuzonNotificacionesPorFiltro(peticion);
        List<BuzonNotificacionesDTO> buzones = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListaBuzonNotificacionesDTO);
        buzones.forEach(notificacion -> {
            try {
                ConfiguracionNotificacionDTO configuracion = sessionFacadeAFS.consultarConfiguracionNotificacionPorId(notificacion.getIdConfigNotificacion());
                if (StringUtils.isNotEmpty(notificacion.getFechaRespuesta())) {
                    SimpleDateFormat formatoFecha = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                    LocalDateTime fechaActual = LocalDateTime.now();
                    LocalDateTime fechaFinal = formatoFecha.parse(notificacion.getFechaRespuesta()).toInstant().atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toLocalDateTime();
                    LocalDateTime fechaAlerta = fechaFinal.minusDays(configuracion.getDiasAlerta());
                    if (fechaFinal.isBefore(fechaActual)) {
                        notificacion.setColorEstado("rojo");
                    }else if(fechaActual.isEqual(fechaAlerta)
                            || (fechaActual.isBefore(fechaFinal) && fechaActual.isAfter(fechaAlerta))
                            || fechaActual.isEqual(fechaFinal)){
                        notificacion.setColorEstado("amarillo");
                    }else{
                        notificacion.setColorEstado("verde");
                    }
                } else {
                    notificacion.setColorEstado("verde");
                }
            } catch (Exception e) {
                spddLogger.mensajeLogger("Error "+e,NHSPDDConstantes.SEVERIDAD_ERROR, BuzonNotificacionConsultar.class);
                notificacion.setColorEstado("rojo");
            }
        });
        respuesta.setLstObjectsDTO(new ArrayList<>(buzones));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CONSECUTIVO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

}
