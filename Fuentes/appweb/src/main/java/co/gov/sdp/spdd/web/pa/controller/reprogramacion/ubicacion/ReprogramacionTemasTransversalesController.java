package co.gov.sdp.spdd.web.pa.controller.reprogramacion.ubicacion;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiTransvDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.util.MetodosRest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para reprogramacion temas transversales
 *
 * @author eleal@sumset.com
 * @version 1.0 28/01/2021
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle", "proyecto",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class ReprogramacionTemasTransversalesController {


    @Autowired
    MetodosRest<PaActUbiTransvDTO> temaRest;

    /**
     * Implementación del metodo para eliminar tema transversal reprogramacion
     *
     * @param idTema              Long que contiene el identificador del tema
     * @param idPaUbicacion       Long que contiene el identificador de pa ubicacion
     * @param idProyInv           Long que contiene el identificador del proyecto de inversion
     * @param idPlanAccion        String que contiene el identoficador del plan de accion
     * @param planificacionActual Planificacion actual a filtrar
     * @param usuarioSesion       String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto temaRest con la información correspondiente
     */
    @GetMapping("/eliminar-tema-transversal-reprogramacion/{idTema}/{idPaUbicacion}/{idProyInv}/{planAccion}/{planificacionActual}")
    @ResponseBody
    public PaActUbiTransvDTO eliminarTemaTransversalReprogramacion(
            @PathVariable("idTema") Long idTema, @PathVariable("idPaUbicacion") Long idPaUbicacion,
            @PathVariable("idProyInv") Long idProyInv, @PathVariable("planAccion") String idPlanAccion,
            @PathVariable("planificacionActual") Long planificacionActual,
            @ModelAttribute("usuarioSesion") String usuarioSesion) {
        temaRest.agregarUsuario(usuarioSesion);
        return temaRest.delete("/pareprogramacion/eliminar_tema_transversal/" + idTema + "/" + idPaUbicacion + "/" + idProyInv + "/" + idPlanAccion + "/" + planificacionActual,
                new ParameterizedTypeReference<PaActUbiTransvDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar todos los temas transversales
     *
     * @param idUbicacion  Long que contiene el identificador de la ubicacion
     * @param idProyInv    Long que contiene el identificador del proyecto de inversion
     * @param idPlanAccion String que contiene el identoficador del plan de accion
     * @return objeto temaRest con la información correspondiente
     */
    @GetMapping("/eliminar-temas-trans-reprogramacion/{id}/{idProyInv}/{planAccion}")
    @ResponseBody
    public PaActUbiTransvDTO eliminarTodosTemasTransversales(@PathVariable("id") Long idUbicacion, @PathVariable("idProyInv") Long idProyInv, @PathVariable("planAccion") String idPlanAccion) {
        return temaRest.delete("/pareprogramacion/eliminar_todos_temas_transversales/" + idUbicacion + "/" + idProyInv + "/" + idPlanAccion, new ParameterizedTypeReference<PaActUbiTransvDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar reprogramacion temas transversales
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/reprogramaciontemastransversalescontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
