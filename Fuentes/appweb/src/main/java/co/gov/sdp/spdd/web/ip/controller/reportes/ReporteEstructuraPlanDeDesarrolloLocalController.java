package co.gov.sdp.spdd.web.ip.controller.reportes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.util.MetodosRest;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para reporte estructura plan de desarrollo local
 * @author eleal@sumset.com
 * @version 1.0 06/10/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReporteEstructuraPlanDeDesarrolloLocalController {

    @Autowired
    MetodosRest<RespuestaReporteDTO> respuestaResporteRest;

    /**
     * Implementación del metodo para obtener reporte estructura plan de desarrollo local
     * @param idPdl         Long que contiene el identificador del pdl
     * @param tipoDoc       Long que contiene el tipo dic
     * @return objeto respuestaResporteRest con la información correspondiente
     */
    @GetMapping("/reporte-estructura-plan-desarrollo-local/{idPdl}/{tipodoc}")
    @ResponseBody
    public RespuestaReporteDTO obtenerReporteEstructuraPlanDeDesarrolloLocal(@PathVariable("idPdl") Long idPdl,
                                                                             @PathVariable("tipodoc") Long tipoDoc) {
        return respuestaResporteRest.get(
                "/ipreporte/generar_reporte_plan_de_desarrollo_local/" + idPdl + "/" + tipoDoc,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar reporte estructura plan de desarrollo local
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reporteestructuraplandedesarrollolocalcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
