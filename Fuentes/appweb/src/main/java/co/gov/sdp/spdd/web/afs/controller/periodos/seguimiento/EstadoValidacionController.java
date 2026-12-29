package co.gov.sdp.spdd.web.afs.controller.periodos.seguimiento;

import co.gov.sdp.nhspdd.common.dto.EntidadDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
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

import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para EstadoValidacionController
 * @author eleal@sumset.com
 * @version 1.0 13/10/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "idPlanifi", "entidades", "pertenecePlanVigente",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class EstadoValidacionController {


    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PaAfsPlanValidacionDTO> restPlanValidacion;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaRest;

    private static final String ENTIDAD_ATTRIBUTE = "entidades";

    /**
     * Implementación del metodo para estado validacion por idPlanifi y idLsTipoPlan
     * @param model                     modelo necesario para la consulta
     * @param tokenSesionSeguridad      String con información del token session de seguridad
     * @param idPlanificacion           Long con información del identidicador de la planificación
     * @param idLsTipoPlan              Long con información del idLsTipoPlan
     * @param pertenecePlanVigente Indica si pertenece al PDD vigente
     * @return redirección a la ruta pantalla-estado-validacion
     */
    @GetMapping("/estado-validacion/{idPlanifi}/{idLsTipoPlan}/{pertenecePlanVigente}")
    public String estadoValidacion(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                   @PathVariable("idPlanifi") Long idPlanificacion, @PathVariable("idLsTipoPlan") Long idLsTipoPlan,
                                   @PathVariable("pertenecePlanVigente") Boolean pertenecePlanVigente) {
        listaGenerico.agregarToken(tokenSesionSeguridad);
        ReglaNegocioLsDTO planificacionLocal = reglaRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL), new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
        if (idLsTipoPlan.equals(planificacionLocal.getValor())) {
            GenericoDTO entidades = listaGenerico.get(
                    NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ALCALDIAS_LOCALES,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            model.addAttribute(ENTIDAD_ATTRIBUTE, entidades.getLstObjectsDTO());
        } else {
            GenericoDTO entidades = listaGenerico.get(
                    NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_DE_ENTIDADES_CLASIFICADAS_QUE_NO_SEAN_ALCALDIA_LOCAL,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            model.addAttribute(ENTIDAD_ATTRIBUTE, entidades.getLstObjectsDTO());
        }
        model.addAttribute("idPlanifi", idPlanificacion);
        model.addAttribute("pertenecePlanVigente", pertenecePlanVigente);
        return "redirect:/pantalla-estado-validacion";
    }

    /**
     * Implementación del metodo para la pantalla de estado de validacion
     * @param model                 modelo necesario para la consulta
     * @param idPlanificacion       Long con información del identidicador de la planificación
     * @param respuesta             EntidadSeguridadDTO
     * @param pertenecePlanVigente Indica si pertenece al PDD vigente
     * @return vista afs/periodos-seguimiento/estado-validacion.html
     */
    @GetMapping("/pantalla-estado-validacion")
    public String estadoValidacion2(Model model, @ModelAttribute("idPlanifi") Long idPlanificacion,
                                    @ModelAttribute("pertenecePlanVigente") Boolean pertenecePlanVigente,
                                    @ModelAttribute("entidades") List<EntidadSeguridadDTO> respuesta) {
        model.addAttribute("idPlanifi", idPlanificacion);
        model.addAttribute("pertenecePlanVigente", pertenecePlanVigente);
        model.addAttribute(ENTIDAD_ATTRIBUTE, respuesta);
        return "/afs/periodos-seguimiento/estado-validacion.html";
    }

    /**
     * Implementación del metodo para obtener todos pa afs plan validacion
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("obtener_todos_pa_afs_plan_validacion")
    @ResponseBody
    public GenericoDTO consultarTodosPlanValidacion() {
        return listaGenerico.get("/paafsplanificacion/obtener_todos_pa_afs_plan_validacion",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos pa afs plan validacion por planificacion
     * @param idPlanificacion       Long con información del identidicador de la planificación
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("obtener_todos_pa_afs_plan_validacion_por_planificacion/{idPlanificacion}")
    @ResponseBody
    public GenericoDTO consultarTodosPlanValidacionPorPlanificacion(@PathVariable("idPlanificacion") Long idPlanificacion) {
        return listaGenerico.get("/paafsplanificacion/obtener_todos_pa_afs_plan_validacion_por_planificacion/" + idPlanificacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para agregar entidad validacion
     * @param peticion          objeto PaAfsPlanValidacionDTO
     * @param usuarioSesion     String con información del usuario de sesión
     * @return objeto restPlanValidacion con la correspondiente
     */
    @PostMapping("/agregar_entidad_validacion")
    @ResponseBody
    public PaAfsPlanValidacionDTO agregarEntidadPaAfsPlanValidacion(PaAfsPlanValidacionDTO peticion,
                                                                    @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        restPlanValidacion.agregarUsuario(usuarioSesion);
        return restPlanValidacion.post(parametro, new ParameterizedTypeReference<PaAfsPlanValidacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_AGREGAR_ENTIDAD_PA_AFS_PLAN_VALIDACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar estado entidad validacion
     * @param peticion          objeto PaAfsPlanValidacionDTO
     * @param usuarioSesion     String con información del usuario de sesión
     * @return objeto restPlanValidacion con la correspondiente
     */
    @PostMapping("/modificar_estado_entidad_validacion")
    @ResponseBody
    public PaAfsPlanValidacionDTO modificarEstadoPaAfsPlanValidacion(PaAfsPlanValidacionDTO peticion,
                                                                     @ModelAttribute("usuarioSesion") String usuarioSesion) {

        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        proyecto.setCodigoEntidad(peticion.getCodigoEntidad());

        EntidadDTO entidad = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + peticion.getCodigoEntidad(),
                new ParameterizedTypeReference<EntidadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        proyecto.setEntidadDelegar(entidad);
        proyecto.setUsuarioFiltroProyectos(usuarioSesion);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(proyecto);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA,
                NHSPDDConstantes.TIPO_CORE);
        peticion.setGenericoProyectosInversion(res);

        parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        restPlanValidacion.agregarUsuario(usuarioSesion);
        return restPlanValidacion.post(parametro, new ParameterizedTypeReference<PaAfsPlanValidacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_MODIFICAR_ESTADO_PA_AFS_PLAN_VALIDACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar estado validacion
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/estadovalidacioncontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }


}
