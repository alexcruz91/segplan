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
 * Clase que maneja los metodos y las peticiones necesarias para reporte ponderacion pdl
 * @author eleal@sumset.com
 * @version 1.0 04/11/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReportePonderacionPDLController {


    @Autowired
    MetodosRest<RespuestaReporteDTO> respuestaResporteRest;

    /**
     * Implementación del metodo para obtener reporte ponderacion del pdl
     * @param idPdl         Long que contiene el identificador pdl
     * @param tipoDoc       Long que contiene el tipo doc
     * @return objeto respuestaResporteRest con la información correspondiente
     */
    @GetMapping("/generar_reporte_ponderacion_del_pdl/{idPdl}/{tipodoc}")
    @ResponseBody
    public RespuestaReporteDTO obtenerReportePonderaciondelPDL(@PathVariable("idPdl") Long idPdl,
                                                               @PathVariable("tipodoc") Long tipoDoc) {
        return respuestaResporteRest.get(
                "/ipreporte/generar_reporte_ponderacion_del_pdl/" + idPdl + "/" + tipoDoc,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar reporte ponderacion pdl
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reporteponderacionpdlcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
