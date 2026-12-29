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
 * Clase que maneja los metodos y las peticiones necesarias para reporte ppi cuatro anios por cada alcaldia local
 * @author eleal@sumset.com
 * @version 1.0 05/11/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReportePPICuatroAniosPorCadaAlcaldiaLocalController {


    @Autowired
    MetodosRest<RespuestaReporteDTO> respuestaResporteRest;

    /**
     * Implementación del metodo para obtener reporte ponderacion del pdl
     * @param idPdl         Long que contiene el identificador del pdl
     * @param tipoDoc       Long que contiene el tipo doc
     * @return objeto respuestaResporteRest con la información correspondiente
     */
    @GetMapping("/generar_reporte_plan_plurianual_inversion_para_cuatro_anios_por_alcaldia_local/{idPdl}/{tipodoc}")
    @ResponseBody
    public RespuestaReporteDTO obtenerReportePonderaciondelPDL(@PathVariable("idPdl") Long idPdl,
                                                               @PathVariable("tipodoc") Long tipoDoc) {
        return respuestaResporteRest.get(
                "/ipreporte/generar_reporte_plan_plurianual_inversion_para_cuatro_anios_por_alcaldia_local/" + idPdl + "/" + tipoDoc,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar reporte ppi cuatro años por cada alcaldia local
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reporteppicuatroaniosporcadaalcaldialocalcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
