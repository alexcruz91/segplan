package co.gov.sdp.spdd.web.request.handler;

import co.gov.sdp.nhspdd.common.dto.MensajesDTO;
import co.gov.sdp.spdd.web.socket.service.WebSocketService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import java.util.Date;

/**
 * Clase que maneja el método que detecta cuando una sesión caduca para notificarlo a frontend
 *
 * @author Freddy Sabogal
 * @version 1.0 03/05/2023
 */
@WebListener
@Component
public class SesionListener implements HttpSessionListener {

    @Value("${SEGUNDOS_SESION_INACTIVIDAD_TIMEOUT}")
    public Integer segundosSesionTimeoutInactividad;

    private final Integer segundosInactividadDefault = 43200;

    Logger loggerGestion = LogManager.getLogger(SesionListener.class);

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        HttpSession session = se.getSession();
        if(segundosSesionTimeoutInactividad != null){
            session.setMaxInactiveInterval(segundosSesionTimeoutInactividad);
        }else{
            session.setMaxInactiveInterval(segundosInactividadDefault);
        }
        HttpSessionListener.super.sessionCreated(se);
        loggerGestion.info("Se ha iniciado una nueva sesion con inactividad de {}", session.getMaxInactiveInterval());
        loggerGestion.info("Se crea la fecha: {}", new Date(se.getSession().getCreationTime()));
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        String usuarioSesion = String.valueOf(se.getSession().getAttribute("usuarioSesion"));
        loggerGestion.info("Se ha cerrado la sesion del usuario {}", usuarioSesion);
        MensajesDTO wInfo = new MensajesDTO();
        wInfo.setUsuario(usuarioSesion);
        wInfo.setNotificaciones(-1L);
        wInfo.setMensaje("Se ha terminado el tiempo de sesión, por favor autenticarse nuevamente");
        getWebSocketService(se).notificarFrontend(usuarioSesion, wInfo);
        HttpSessionListener.super.sessionDestroyed(se);
    }

    /**
     * Obtiene el servicio de WebSocket para notificar a frontend cuando la sesión expira
     *
     * @param se Evento de sesión para obtener sesión actual
     * @return Servicio WebSocket
     */
    private WebSocketService getWebSocketService(HttpSessionEvent se) {
        WebApplicationContext context =
                WebApplicationContextUtils.getWebApplicationContext(se.getSession().getServletContext());
        return (WebSocketService) context.getBean("webSocketService");
    }
}
