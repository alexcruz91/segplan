package co.gov.sdp.spdd.web.socket.service;

import co.gov.sdp.nhspdd.common.dto.MensajesDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

/**
 * Clase que maneja los metodos y las peticiones necesarias para WebSocketService
 * @author fsabogal
 * @version 1.0 05/10/2021
 */
@Service
public class WebSocketService {
    // Servicio que permite mandar los mensajes a diferentes usuarios
    private SimpMessagingTemplate template;

    /**
     * Implementación del metodo para web socket service
     * @param template      objeto SimpMessagingTemplate
     */
    @Autowired
    public WebSocketService(SimpMessagingTemplate template) {
        this.template = template;
    }

    /**
     * Implementación del metodo para notificar al frontend
     * @param name      String que contiene el nombre del Usuario que esta realizando la consulta
     * @param wInfo     objeto MensajesDTO
     */
    public void notificarFrontend(String name, MensajesDTO wInfo){
        this.template.convertAndSend("/topic/notificacion/" + name, wInfo);
    }
}
