package co.gov.sdp.spdd.web.pa.controller.reprogramacion.ubicacion;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraInstrDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.util.MetodosRest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class ReprogramacionPOTController {

    @Autowired
    MetodosRest<PaActUbiPotObraDTO> obraRest;

    @Autowired
    MetodosRest<PaActUbiPotObraInstrDTO> obraInstrRest;

    /**
     * Implementación del metodo para eliminar obra pot ubicacion
     *
     * @param idObra              Long que contiene el identificador de la obra
     * @param idUbicacion         Long que contiene el identificador de ubicacion
     * @param idProyInv           Long que contiene el identificador del proyecto de inversion
     * @param idPlanAccion        String que contiene el identificador del plan de accion
     * @param planificacionActual Planificacion actual a filtrar
     * @param usuarioSesion       String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return obra obraRest con la información correspondiente
     */
    @GetMapping("/eliminar-obra-pot-ubicacion-reprogramacion/{idObra}/{idUbicacion}/{idProyInv}/{idPlanAccion}/{planificacionActual}")
    @ResponseBody
    public PaActUbiPotObraDTO eliminarObraPotUbicacion(
            @PathVariable("idObra") Long idObra, @PathVariable("idUbicacion") Long idUbicacion,
            @PathVariable("idProyInv") Long idProyInv, @PathVariable("idPlanAccion") String idPlanAccion,
            @PathVariable("planificacionActual") Long planificacionActual, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        obraRest.agregarUsuario(usuarioSesion);
        return obraRest.delete("/pareprogramacion/eliminar_pa_obra_pot_ubicacion/" + idObra + "/" + idUbicacion + "/" + idProyInv + "/" + idPlanAccion + "/" + planificacionActual,
                new ParameterizedTypeReference<PaActUbiPotObraDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar obra pot instrumento ubi
     *
     * @param idPotInstr          Long que contiene el identificador de pot instr
     * @param idPaUbicacion       Long que contiene el identificador de pa ubicacion
     * @param idProyInv           Long que contiene el identificador del proyecto de inversion
     * @param idPlanAccion        String que contiene el identificador del plan de accion
     * @param planificacionActual Planificacion actual a filtrar
     * @param usuarioSesion       String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto obraInstrRest con la información correspondiente
     */
    @GetMapping("/eliminar-obra-instrumento-pot-ubi/{idPotInstr}/{idPaUbicacion}/{idProyInv}/{idPlanAccion}/{planificacionActual}")
    @ResponseBody
    public PaActUbiPotObraInstrDTO eliminarObraPotInstrumentoUbi(
            @PathVariable("idPotInstr") Long idPotInstr, @PathVariable("idPaUbicacion") Long idPaUbicacion,
            @PathVariable("idProyInv") Long idProyInv, @PathVariable("idPlanAccion") String idPlanAccion,
            @PathVariable("planificacionActual") Long planificacionActual,
            @ModelAttribute("usuarioSesion") String usuarioSesion) {
        obraInstrRest.agregarUsuario(usuarioSesion);
        return obraInstrRest.delete("/pareprogramacion/eliminar_instrumento_pot_ubi/" + idPotInstr + "/" + idPaUbicacion + "/" + idProyInv + "/" + idPlanAccion + "/" + planificacionActual, new ParameterizedTypeReference<PaActUbiPotObraInstrDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar reprogramacion pot
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/reprogramacionpotcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
