package co.gov.sdp.spdd.web.afs.controller.periodos.seguimiento;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl.JustificacionesController;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para EstadoAperturaCierreController
 *
 * @author Nicolas Zuluaga
 * @version 1.0 09/10/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "idPlanificacion", "idLsTipoPlan", "pertenecePlanVigente",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class EstadoAperturaCierreController {
    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;
    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;
    @Autowired
    private ObjectMapper mapper;
    @Autowired
    SPDDLogger spddLogger;
    @Autowired
    private MetodosRest<PaAfsPlanAperturaDTO> restPlanApertura;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaRest;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    /**
     * Implementación del metodo para estado apertura cierre por idPlanificacion y idLsTipoPlan
     *
     * @param model                modelo necesario para la consulta
     * @param tokenSesionSeguridad String con información del token session de seguridad
     * @param idPlanificacion      Long con información del identidicador de la planificación
     * @param idLsTipoPlan         Long con información del idLsTipoPlan
     * @param pertenecePlanVigente Indica si pertenece al PDD vigente
     * @return redirección a la ruta pantalla-estado-apertura-cierre
     */
    @GetMapping("/estado-apertura-cierre/{idPlanificacion}/{idLsTipoPlan}/{pertenecePlanVigente}")
    public String estadoAperturaCierre(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                       @PathVariable("idPlanificacion") Long idPlanificacion, @PathVariable("idLsTipoPlan") Long idLsTipoPlan,
                                       @PathVariable("pertenecePlanVigente") Boolean pertenecePlanVigente) {

        listaGenerico.agregarToken(tokenSesionSeguridad);
        model.addAttribute("idPlanificacion", idPlanificacion);
        model.addAttribute("idLsTipoPlan", idLsTipoPlan);
        model.addAttribute("pertenecePlanVigente", pertenecePlanVigente);
        return "redirect:/pantalla-estado-apertura-cierre";
    }

    /**
     * Implementación del metodo para pantalla estado apertura cierre
     *
     * @param model           modelo necesario para la consulta
     * @param idPlanificacion Long con información del identidicador de la planificación
     * @param idLsTipoPlan    Long con información del idLsTipoPlan
     * @param pertenecePlanVigente Indica si pertenece al PDD vigente
     * @return vista afs/periodos-seguimiento/estado-apertura-cierre.html
     */
    @GetMapping("/pantalla-estado-apertura-cierre")
    public String estadoAperturaCierre2(Model model, @ModelAttribute("idPlanificacion") Long idPlanificacion,
                                        @ModelAttribute("idLsTipoPlan") Long idLsTipoPlan, @ModelAttribute("pertenecePlanVigente") Boolean pertenecePlanVigente) {

        ReglaNegocioLsDTO planificacionLocal = reglaRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL), new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
        if (idLsTipoPlan.equals(planificacionLocal.getValor())) {
            GenericoDTO entidades = listaGenerico.get(
                    NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ALCALDIAS_LOCALES,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            model.addAttribute("entidades", entidades.getLstObjectsDTO());
        } else {
            GenericoDTO entidades = listaGenerico.get(
                    NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_DE_ENTIDADES_CLASIFICADAS_QUE_NO_SEAN_ALCALDIA_LOCAL,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            model.addAttribute("entidades", entidades.getLstObjectsDTO());
        }


        model.addAttribute("idPlanificacion", idPlanificacion);
        model.addAttribute("pertenecePlanVigente", pertenecePlanVigente);
        return "afs/periodos-seguimiento/estado-apertura-cierre.html";
    }

    /**
     * Implementación del metodo para obtener estado apertura cierre por identidicador de la planificación
     *
     * @param idPlanificacion Long con información del identidicador de la planificación
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-estado-apertura-cierre/{idPlanificacion}")
    @ResponseBody
    public GenericoDTO obtenerEstadoAperturaCierre(@PathVariable Long idPlanificacion) {
        return listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PLAN_APERTURA_POR_PLANIFICACION + idPlanificacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para guardar plan apertura cierre
     *
     * @param peticion      objeto PaAfsPlanAperturaDTO
     * @param usuarioSesion String con información del usuario de sesión
     * @return objeto restPlanApertura con la información correspondiente
     */
    @PostMapping("/guardar-plan-apertura-cierre")
    @ResponseBody
    public PaAfsPlanAperturaDTO guardarPlanAperturaCierre(PaAfsPlanAperturaDTO peticion,
                                                          @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        restPlanApertura.agregarUsuario(usuarioSesion);
        return restPlanApertura.post(parametro, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_AFSPLANIFICAALERTA_GUARDAR_PLAN_APERTURA, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar estado apertura cierre
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/estadoaperturacierrecontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
