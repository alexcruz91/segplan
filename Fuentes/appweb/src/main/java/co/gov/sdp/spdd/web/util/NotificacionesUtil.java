package co.gov.sdp.spdd.web.util;

import co.gov.sdp.nhspdd.common.dto.BuzonNotificacionesDTO;
import co.gov.sdp.nhspdd.common.dto.MensajesDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.socket.controller.WebSocketController;
import co.gov.sdp.spdd.web.socket.service.WebSocketService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para NotificacionesUtil
 * @author fsabogal
 * @version 1.0 05/10/2021
 */
@Component
public class NotificacionesUtil {

    @Autowired
    private WebSocketService webSocketService;

    @Autowired
    MetodosRest<Long> notificacionesRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private SPDDLogger spddLogger;

    /**
     * Método que actualiza el número de notificaciones al momento de enviar una nueva
     * @param usuariosAEnviar       lista String que contiene la información de usuarios a enviar
     */
    public void recibirNotificacionesPendientes(List<String> usuariosAEnviar) {
        usuariosAEnviar.forEach(usuarioSesion -> {
            MensajesDTO wInfo = new MensajesDTO();
            BuzonNotificacionesDTO buzonNotificacionesDTO = new BuzonNotificacionesDTO();
            buzonNotificacionesDTO.setCodigoUsuarioDestino(usuarioSesion);
            buzonNotificacionesDTO.setEstado(NHSPDDConstantes.ESTADO_MENSAJE_NO_LEIDO);
            String parametro3 = "";

            try {
                parametro3 = mapper.writeValueAsString(buzonNotificacionesDTO);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, ""),
                        NHSPDDConstantes.SEVERIDAD_ERROR, WebSocketController.class);
            }
            Long notificaciones = notificacionesRest.post(parametro3, new ParameterizedTypeReference<Long>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_BUZON_NOTIFICACION_OBTENER_NOTIFICACIONES, NHSPDDConstantes.TIPO_CORE);

            wInfo.setUsuario(usuarioSesion);
            wInfo.setNotificaciones(notificaciones);

            webSocketService.notificarFrontend(usuarioSesion, wInfo);
        });
    }

}
