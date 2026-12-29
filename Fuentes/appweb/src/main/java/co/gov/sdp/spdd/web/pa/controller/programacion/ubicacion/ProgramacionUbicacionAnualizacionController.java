package co.gov.sdp.spdd.web.pa.controller.programacion.ubicacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvActividadDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagregaAnuaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagregacionDTO;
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
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para programacion ubicacion anualizacion
 *
 * @author eleal@sumset.com
 * @version 1.0 16/10/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class ProgramacionUbicacionAnualizacionController {

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    MetodosRest<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion;

    @Autowired
    MetodosRest<BpProyInvActividadDTO> listaBpProyInvActividad;

    @Autowired
    MetodosRest<PaActUbiDesagregaAnuaDTO> listaPaActUbiDesagregaAnua;

    @Autowired
    private ObjectMapper mapper;

    /**
     * Implementación del metodo para obtener todos pa act ubi desagrega anual por
     * identificador pa ubicacion y vig origen
     *
     * @param peticion objeto PaActUbiDesagregaAnuaDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener-todos-pa-act-ubi-desagrega-anua-por-id-pa-ubicacion-y-vig-origen")
    @ResponseBody
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigen(PaActUbiDesagregaAnuaDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_ACT_UBI_DESAGREGA_ANUA_POR_ID_PA_UBICACION_Y_VIG_ORIGEN,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos pa act ubi desagregacion por identificador desagrega
     *
     * @param idDesagrega            Long que contiene el identificador para desagrega
     * @param idPlanAperturaAnterior Long que contiene el identificador del plan de apertura
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-todos-pa-act-ubi-desagregacion-por-id-desagrega/{id}/{idPlanAperturaAnterior}")
    @ResponseBody
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdDesagrega(
            @PathVariable("id") Long idDesagrega, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {

        return listaGenerico.get(
                "/paprogramacion/obtener-todos_pa_act_ubi_desagregacion_por_id_desagrega/" + idDesagrega + "/" + idPlanAperturaAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar pa act ubi desagregacion
     *
     * @param peticion      objeto PaActUbiDesagregaAnuaDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaPaActUbiDesagregaAnua con la información correspondiente
     */
    @PostMapping("/registrar-pa-act-ubi-desagregacion")
    @ResponseBody
    public PaActUbiDesagregaAnuaDTO registrarPaActUbiDesagregacion(PaActUbiDesagregaAnuaDTO peticion,
                                                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        listaPaActUbiDesagregaAnua.agregarUsuario(usuarioSesion);
        return listaPaActUbiDesagregaAnua.post(parametro, new ParameterizedTypeReference<PaActUbiDesagregaAnuaDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_PA_ACT_UBI_DESAGREGACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar pa act ubi desagregacion
     *
     * @param peticion      objeto PaActUbiDesagregacionDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaPaActUbiDesagregacion con la información correspondiente
     */
    @PostMapping("/modificar-pa-act-ubi-desagregacion")
    @ResponseBody
    public PaActUbiDesagregacionDTO modificarPaActUbiDesagregacion(PaActUbiDesagregacionDTO peticion,
                                                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        listaPaActUbiDesagregacion.agregarUsuario(usuarioSesion);
        return listaPaActUbiDesagregacion.post(parametro, new ParameterizedTypeReference<PaActUbiDesagregacionDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_EDITAR_PA_ACT_UBI_DESAGREGACION, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar desagregacion por ubicacion
     *
     * @param idPaDesagregacion   Long que contiene el identificador de pa desagregacion
     * @param idProyInv           Long que contiene el identificador del proyecto de inversion
     * @param tipoPlanAccion      String que contiene la información del tipo de plan de acción
     * @param idPlanLocal         Long que contiene el identificador del plan actual
     * @param planificacionActual Long que contiene la información de la planificación actual
     * @param usuarioSesion       String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaPaActUbiDesagregacion con la información correspondiente
     */
    @GetMapping("/eliminar-desagregacion-por-ubicacion/{id}/{idProyInv}/{tipoPlanAccion}/{idPlanLocal}/{planificacionActual}")
    @ResponseBody
    public PaActUbiDesagregacionDTO eliminarPAUbiDesagregacion(@PathVariable("id") Long idPaDesagregacion,
                                                               @PathVariable("idProyInv") Long idProyInv,
                                                               @PathVariable("tipoPlanAccion") String tipoPlanAccion,
                                                               @PathVariable("idPlanLocal") Long idPlanLocal,
                                                               @PathVariable("planificacionActual") Long planificacionActual,
                                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {
        listaPaActUbiDesagregacion.agregarUsuario(usuarioSesion);
        return listaPaActUbiDesagregacion.delete(
                "/paprogramacion/eliminar-desagregacion-por-ubicacion/" + idPaDesagregacion + "/" + idProyInv + "/" + tipoPlanAccion + "/" + idPlanLocal + "/" + planificacionActual,
                new ParameterizedTypeReference<PaActUbiDesagregacionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener total magnitud distribuida ubicaciones inversion por actividad
     *
     * @param idPaActividad          Long que contiene el identificador de pa actividad
     * @param idPlanAperturaAnterior Long que contiene el identificador del plan de apertura anterior
     * @return objeto listaBpProyInvActividad con la información correspondiente
     */
    @GetMapping("/obtener-total-magnitud-distribuida-ubicaciones-inversion-por-actividad/{id}/{idPlanAperturaAnterior}")
    @ResponseBody
    public BpProyInvActividadDTO obtenerTotalMagnitudDistribuidaUbicacionesInversionPorActividad(
            @PathVariable("id") Long idPaActividad, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        return listaBpProyInvActividad
                .get("/paprogramacion/obtener_total_magnitud_distribuida_ubicaciones_de_inversion_actividad/"
                        + idPaActividad + "/" + idPlanAperturaAnterior, new ParameterizedTypeReference<BpProyInvActividadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener el total de recursos distribuidos por proyecto
     *
     * @param idProyInversion Long que contiene el identificador del proyecto de inversion
     * @param anioFiltro      Long que contiene la información de año filtro
     * @return objeto listaPaActUbiDesagregacion con la información correspondiente
     */
    @GetMapping("/obtener-total-recursos-distribuido-por-proyecto/{id}/{anio}")
    @ResponseBody
    public PaActUbiDesagregacionDTO obtenerTotalRecursosDistribuidoPorProyecto(
            @PathVariable("id") Long idProyInversion, @PathVariable("anio") Long anioFiltro) {
        return listaPaActUbiDesagregacion.get(
                "/paprogramacion/obtener_total_recursos_distribuido_por_proyecto/" + idProyInversion + "/" + anioFiltro,
                new ParameterizedTypeReference<PaActUbiDesagregacionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    // Viejos

    /**
     * Implementación del metodo para obtener desagregacion por vigencia
     *
     * @param vigencia Long que contiene la información de la vigencia
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-desagregacion-por-vigencia/{vigencia}")
    @ResponseBody
    public GenericoDTO obtenerAnualizacionPorVigencia(@PathVariable("vigencia") Long vigencia) {
        return listaGenerico.get("/paprogramacion/consultar_desagregacion_por_vigencia_origen/" + vigencia,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener pa act ubi desagregacion por id
     *
     * @param idDesagrega Long que contiene el identificador para desagrega
     * @return objeto listaPaActUbiDesagregacion con la información correspondiente
     */
    @GetMapping("/obtener-pa-act-ubi-desagregacion-por-id/{id}")
    @ResponseBody
    public PaActUbiDesagregacionDTO obtenerPaActUbiDesagregacionPorId(@PathVariable("id") Long idDesagrega) {
        return listaPaActUbiDesagregacion.get(
                "/paprogramacion/obtener_pa_act_ubi_desagregacion_por_su_id/" + idDesagrega,
                new ParameterizedTypeReference<PaActUbiDesagregacionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar magnitud recurso anualizacion
     *
     * @param peticion objeto PaActUbiDesagregacionDTO
     * @return objeto listaPaActUbiDesagregacion con la información correspondiente
     */
    @PostMapping("/modificar-magnitud-recurso-anualizacion")
    @ResponseBody
    public PaActUbiDesagregacionDTO modificarPaActUbiDesagregacionDTO(PaActUbiDesagregacionDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaPaActUbiDesagregacion.post(parametro, new ParameterizedTypeReference<PaActUbiDesagregacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_MODIFICACION_DESAGREGACION_MAGNITUD_RECURSOS,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener total recursos distribuido reservas
     *
     * @param idProyInversion Long que contiene el identificador del proyecto de inversion
     * @param vigencia Long que contiene la vigencia para filtrar vigencias anteriores
     * @return objeto listaPaActUbiDesagregacion con la información correspondiente
     */
    @GetMapping("/obtener-total-recursos-distribuido-reservas/{id}/{vigencia}")
    @ResponseBody
    public PaActUbiDesagregacionDTO obtenerTotalRecursosDistribuidoReservas(
            @PathVariable("id") Long idProyInversion, @PathVariable("vigencia") Long vigencia) {
        return listaPaActUbiDesagregacion.get(
                "/pareprogramacion/obtener_total_recursos_distribuidos_reservas/" + idProyInversion
                        + "/" + vigencia,
                new ParameterizedTypeReference<PaActUbiDesagregacionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar programacion ubicacion anualizacion
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/programacionubicacionanualizacioncontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
