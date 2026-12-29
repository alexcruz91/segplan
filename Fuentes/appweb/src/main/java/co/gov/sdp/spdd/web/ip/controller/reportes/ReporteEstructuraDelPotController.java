package co.gov.sdp.spdd.web.ip.controller.reportes;

import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.util.MetodosRest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import javax.servlet.http.HttpServletResponse;

/**
 * Clase que maneja los metodos y las peticiones necesarias para reporte estructura del pot
 * @author eleal@sumset.com
 * @version 1.0 13/09/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReporteEstructuraDelPotController {

    @Autowired
    MetodosRest<String> stringRest;

    @Autowired
    MetodosRest<RespuestaReporteDTO> respuestaResporteRest;

    @Autowired
    HttpServletResponse response;

    /**
     * Implementación del metodo para obtener reporte estructura del pot por identificador del pot
     * @param idPot         Long
     * @param tipoDoc       Long
     * @param token         String que contiene el token de Sesion para la Seguridad de la consulta
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/reporte-estructura-del-pot/{idpot}/{tipodoc}")
    @ResponseBody
    public RespuestaReporteDTO obtenerReporteEstructuraDelPotPorIdPot(@PathVariable("idpot") Long idPot, @PathVariable("tipodoc") Long tipoDoc, @ModelAttribute("tokenSesionSeguridad") String token) {
        RespuestaReporteDTO res;
        res = respuestaResporteRest.get("/ipreporte/generar_reporte_estructura_del_pot/" + idPot + "/" + tipoDoc, new ParameterizedTypeReference<RespuestaReporteDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);

        return res;
    }

    /**
     * Implementación del metodo para limpiar reporte estructura del pot
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reporteestructuradelpotcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
