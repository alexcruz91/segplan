package co.gov.sdp.spdd.web.ip.controller.reportes;

import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.util.MetodosRest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para reporte estructura del pot
 * @author Nicolas Zuluaga
 * @version 1.0 06/10/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReporteEstructuraPddEstructuraPot {

    @Autowired
    MetodosRest<String> stringRest;

    @Autowired
    MetodosRest<RespuestaReporteDTO> respuestaResporteRest;

    /**
     * Implementación del metodo para obtener reporte estructura pdd estructura pot
     * @param idPot         Long que contiene el identificador del pot
     * @param tipoDoc       Long que contiene el identificador del tipo doc
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/reporte-estructura-pdd-estructura-pot/{idpot}/{tipodoc}")
    @ResponseBody
    public RespuestaReporteDTO obtenerReporteEstructuraPDDEstructuraPOT(@PathVariable("idpot") Long idPot, @PathVariable("tipodoc") Long tipoDoc) {
        RespuestaReporteDTO res;
        res = respuestaResporteRest.get("/ipreporte/generar_reporte_estructura_pdd_estructura_pot/" + idPot + "/" + tipoDoc, new ParameterizedTypeReference<RespuestaReporteDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
        return res;
    }

    /**
     * Implementación del metodo para limpiar reporte estructura pdd estructura pot
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reporteestructurapddestructurapotcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
