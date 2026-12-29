package co.gov.sdp.spdd.web.ip.controller.reportes;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.util.MetodosRest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para reporte ponderacion estructura plan de desarollo
 * @author Nicolas Zuluaga
 * @version 1.0 09/11/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReportePonderacionEstructuraPlanDeDesarolloController {
    @Autowired
    MetodosRest<RespuestaReporteDTO> respuestaResporteRest;

    @Autowired
    MetodosRest<GenericoDTO> genericoDTORest;

    /**
     * Implementación del metodo para obtener todos los pdd nivel por identificador plan de desarrollo
     * @param idPdd     Long que contiene el identificador del pdd
     * @return objeto genericoDTORest con la información correspondiente
     */
    @GetMapping("/obtener_todos_pdd_nivel/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerTodosLosPddNivelPorIdPlanDeDesarrollo(@PathVariable("idPdd") Long idPdd) {
        return genericoDTORest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_TODOS_PDD_NIVEL + idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar reporte ponderacion estructura plan de desarrollo
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reporteponderacionestructuraplandedesarrollocontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
