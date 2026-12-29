package co.gov.sdp.spdd.web.pa.controller.notificaciones;

import co.gov.sdp.nhspdd.common.dto.BuzonNotificacionesDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.spdd.web.util.NotificacionesUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase que maneja los metodos y las peticiones necesarias para notificaciones
 * @author fsabogal
 * @version 1.0 11/10/2021
 */
@Controller
public class NotificacionesController {

    @Autowired
    private NotificacionesUtil notificacionesUtil;

    /**
     * Implementación del metodo para notificar al frontend
     * @param peticion      objeto BuzonNotificacionesDTO
     * @return boolean true
     */
    @PostMapping("/notificarFrontend")
    @ResponseBody
    public boolean notificarFrontend(@RequestBody BuzonNotificacionesDTO peticion) {
        List<String> usuariosANotificar = peticion.getListaUsuariosNotificar().stream().map(UsuariosSeguridadDTO::getUsuario).collect(Collectors.toList());
        notificacionesUtil.recibirNotificacionesPendientes(usuariosANotificar);
        return true;
    }

}
