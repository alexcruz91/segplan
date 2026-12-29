package co.gov.sdp.spdd.web.pa.controller.programacion.ubicacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoblacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioAnualDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioGrupoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActividadAsociadaDTO;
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

import java.math.BigDecimal;

/**
 * Clase que maneja los metodos y las peticiones necesarias para programacion ubicacion poblacion
 * @author Nicolas Zuluaga
 * @version 1.0 09/11/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ProgramacionUbicacionPoblacion {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PaActUbiEtarioDTO> listaPaActUbiEtarioDTO;

    @Autowired
    private MetodosRest<PaActUbiEtarioAnualDTO> listaPaActUbiEtarioAnualDTO;

    @Autowired
    private MetodosRest<PaActUbiEtarioGrupoDTO> listaPaActUbiEtarioGrupoDTO;

    @Autowired
    private MetodosRest<PaActividadAsociadaDTO> listaPaActividadAsociadaDTO;

    @Autowired
    private MetodosRest<BigDecimal> decimalRest;

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Implementación del metodo para obtener grupo etario por ir ubicacion
     * @param peticion      objeto PaActUbiEtarioDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener-grupo-etario-por-ir-ubicacion")
    @ResponseBody
    public GenericoDTO obtenerGrupoEtarioPorIdUbicacion(PaActUbiEtarioDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_GRUPO_ETARIO_POR_UBICACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener grupo etario por identificador del proyecto de inversion
     * @param peticion      objeto BpProyInvPoblacionDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener-grupo-etario-por-id-proy-inversion")
    @ResponseBody
    public GenericoDTO obtenerGrupoEtarioPorIdProyInversion(BpProyInvPoblacionDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PROYECTOS_INVERSION_POBLACION_ASOCIADOS_A_PROYECTO_INVERSION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para guardar pa act ubicacion poblacion
     * @param peticion          objeto PaActUbiEtarioDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaPaActUbiEtarioDTO con la información correspondiente
     */
    @PostMapping("/guardar-pa-act-ubicacion-poblacion")
    @ResponseBody
    public PaActUbiEtarioDTO guardarPaActUbicacionPoblacion(PaActUbiEtarioDTO peticion,
                                                            @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        listaPaActUbiEtarioDTO.agregarUsuario(usuarioSesion);
        return listaPaActUbiEtarioDTO.post(parametro, new ParameterizedTypeReference<PaActUbiEtarioDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_GRUPO_ETARIO_POR_UBICACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener pa act ubi etario anual por identificador ubi etario
     * @param idUbiEtario                   Long que contiene el identificador de ubi etario
     * @param idPlanAperturaAnterior        Long que contiene el identificador del plan de apertura anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-pa-act-ubi-etario-anual-por-id-ubi-etario/{id}/{idPlanAperturaAnterior}")
    @ResponseBody
    public GenericoDTO obtenerPaActUbiEtarioAnualPorIdUbiEtario(
            @PathVariable("id") Long idUbiEtario, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        return listaGenerico.get("/paprogramacion/obtener_pa_act_ubi_etario_anual_por_id_ubi_etario/" + idUbiEtario + "/" + idPlanAperturaAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para agregar anualizacion de la poblacion
     * @param peticion          objeto PaActUbiEtarioAnualDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaPaActUbiEtarioAnualDTO con la información correspondiente
     */
    @PostMapping("/agregar-anualizacion-de-la-poblacion")
    @ResponseBody
    public PaActUbiEtarioAnualDTO agregarAnualizacionDeLaPoblacion(PaActUbiEtarioAnualDTO peticion,
                                                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        listaPaActUbiEtarioAnualDTO.agregarUsuario(usuarioSesion);
        return listaPaActUbiEtarioAnualDTO.post(parametro, new ParameterizedTypeReference<PaActUbiEtarioAnualDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_PA_ACT_UBI_ETARIO_ANUAL,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener-total-distribuido por actividad grupo etario
     * @param peticion      objeto PaActUbiEtarioDTO
     * @return objeto listaPaActUbiEtarioDTO con la información correspondiente
     */
    @PostMapping("/obtener-total-distribuido-por-actividad-grupo-etario")
    @ResponseBody
    public PaActUbiEtarioDTO obtenerTotalDistribuidoPorActividadGrupoEtario(PaActUbiEtarioDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaPaActUbiEtarioDTO.post(parametro, new ParameterizedTypeReference<PaActUbiEtarioDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TOTAL_DISTRIBUIDO_POR_ACTIVIDAD_GRUPO_ETARIO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar pa grupo etario ubicacion
     * @param idUbiEtario       Long que contiene el identificador de ubi etario
     * @param idProyectoInv     Long que contiene el identificador del proyecto de inversion
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaPaActUbiEtarioDTO con la información correspondiente
     */
    @GetMapping("/eliminar-pa-grupo-etario-ubicacion/{id}/{idProyInv}")
    @ResponseBody
    public PaActUbiEtarioDTO eliminarPAGrupoEtarioUbicacion(@PathVariable("id") Long idUbiEtario, @PathVariable("idProyInv") Long idProyectoInv,
                                                            @ModelAttribute("usuarioSesion") String usuarioSesion) {
        listaPaActUbiEtarioDTO.agregarUsuario(usuarioSesion);
        return listaPaActUbiEtarioDTO.delete("/paprogramacion/eliminar_pa_act_ubi_etario/" + idUbiEtario + "/" + idProyectoInv,
                new ParameterizedTypeReference<PaActUbiEtarioDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar pa act ubi etario anual
     * @param peticion          objeto PaActUbiEtarioAnualDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto agregarAnualizacionDeLaPoblacion con la información correspondiente
     */
    @PostMapping("/registrar-pa-act-ubi-etario-anual")
    @ResponseBody
    public PaActUbiEtarioAnualDTO registrarPaActUbiEtarioAnual(PaActUbiEtarioAnualDTO peticion,
                                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {

        return agregarAnualizacionDeLaPoblacion(peticion, usuarioSesion);
    }

    /**
     * Implementación del metodo para registrar pa act ubi etario grupo
     * @param peticion          objeto PaActUbiEtarioGrupoDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaPaActUbiEtarioGrupoDTO con la información correspondiente
     */
    @PostMapping("/registrar-pa-act-ubi-etario-grupo")
    @ResponseBody
    public PaActUbiEtarioGrupoDTO registrarPaActUbiEtarioGrupo(PaActUbiEtarioGrupoDTO peticion,
                                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        listaPaActUbiEtarioGrupoDTO.agregarUsuario(usuarioSesion);
        return listaPaActUbiEtarioGrupoDTO.post(parametro, new ParameterizedTypeReference<PaActUbiEtarioGrupoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_PA_ACT_UBI_ETARIO_GRUPO_Y_ANUALIZACIONES_MAGNITUD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener grupo situaciones condiciones sectores por identificador ubi etario
     * @param idUbiEtario                   Long que contiene el identificador de ubi etario
     * @param idPlanAperturaAnterior        Long que contiene el identificador del plan de apertura anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-grupo-situaciones-condiciones-sectores-por-id-ubi-etario/{id}/{idPlanAperturaAnterior}")
    @ResponseBody
    public GenericoDTO obtenerGrupoSituacionesCondicionesSectoresPorIdUbiEtario(
            @PathVariable("id") Long idUbiEtario, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        return listaGenerico.get(
                "/paprogramacion/obtener_grupos_situaciones_condiciones_sectores_por_id_ubi_etario/" + idUbiEtario + "/" + idPlanAperturaAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar todos bp proyecto de inversion grupo
     * por identificador proyecto de inversion
     * @param idProyInversion       Long que contiene el identificador del proyecto de inversion
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-todos-bp-proy-inv-grupo-por-id-proy-inversion/{id}")
    @ResponseBody
    public GenericoDTO consultarTodosBpProyInvGrupoPorIdProyInversion(@PathVariable("id") Long idProyInversion) {
        return listaGenerico.get(
                "/paprogramacion/obtener_todos_bp_proy_inv_grupo_por_id_proy_inversion/" + idProyInversion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar pa act ubi etario anual poblacion
     * @param peticion          PaActUbiEtarioAnualDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaPaActUbiEtarioAnualDTO con la información correspondiente
     */
    @PostMapping("/eliminar-pa-act-ubi-etario-anual-poblacion")
    @ResponseBody
    public PaActUbiEtarioAnualDTO eliminarPaActUbiEtarioAnualPoblacion(PaActUbiEtarioAnualDTO peticion,
                                                                       @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        listaPaActUbiEtarioAnualDTO.agregarUsuario(usuarioSesion);
        return listaPaActUbiEtarioAnualDTO.post(parametro, new ParameterizedTypeReference<PaActUbiEtarioAnualDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_ACT_UBI_ETARIO_ANUAL,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar gscs poblacion
     * @param peticion          objeto PaActUbiEtarioGrupoDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaPaActUbiEtarioGrupoDTO con la información correspondiente
     */
    @PostMapping("/eliminar-gscs-poblacion")
    @ResponseBody
    public PaActUbiEtarioGrupoDTO eliminarGSCSPoblacion(PaActUbiEtarioGrupoDTO peticion,
                                                        @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            peticion.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        listaPaActUbiEtarioGrupoDTO.agregarUsuario(usuarioSesion);
        return listaPaActUbiEtarioGrupoDTO.post(parametro, new ParameterizedTypeReference<PaActUbiEtarioGrupoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_GSCS_POBLACION, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar pa act ubi etario anual
     * @param peticion          objeto PaActUbiEtarioAnualDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaPaActUbiEtarioAnualDTO con la información correspondiente
     */
    @PostMapping("/modificar-pa-act-ubi-etario-anual")
    @ResponseBody
    public PaActUbiEtarioAnualDTO modificarPaActUbiEtarioAnual(PaActUbiEtarioAnualDTO peticion,
                                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        listaPaActUbiEtarioAnualDTO.agregarUsuario(usuarioSesion);
        return listaPaActUbiEtarioAnualDTO.post(parametro, new ParameterizedTypeReference<PaActUbiEtarioAnualDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_PA_ACT_UBI_ETARIO_ANUAL,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar pa act ubi etario grupo
     * @param peticion          objeto PaActUbiEtarioGrupoDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaPaActUbiEtarioGrupoDTO con la información correspondiente
     */
    @PostMapping("/modificar-pa-act-ubi-etario-grupo-poblacion")
    @ResponseBody
    public PaActUbiEtarioGrupoDTO modificarPaActUbiEtarioGrupo(PaActUbiEtarioGrupoDTO peticion,
                                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        listaPaActUbiEtarioGrupoDTO.agregarUsuario(usuarioSesion);
        return listaPaActUbiEtarioGrupoDTO.post(parametro, new ParameterizedTypeReference<PaActUbiEtarioGrupoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_PA_ACT_UBI_ETARIO_GRUPO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos bp proyecto de inversion etnico por identificador de la población
     * @param idPoblacion       Long que contiene el identificador de la población
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-todos-bp-proy-inv-etnico-por-id-poblacion/{id}")
    @ResponseBody
    public GenericoDTO obtenerTodosBpProyInvEtnicoPorIdPoblacion(@PathVariable("id") Long idPoblacion) {
        return listaGenerico.get("/paprogramacion/obtener_todos_bp_proy_inv_etnico_por_id_poblacion/" + idPoblacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener total por actividad
     * @param idPaActividad     Long que contiene el identificador de pa actividad
     * @param idPoblacion       Long que contiene el identificador de la población
     * @return objeto decimalRest con la información correspondiente
     */
    @GetMapping("/obtener-total-por-actividad/{idPaActividad}/{idPoblacion}")
    @ResponseBody
    public BigDecimal obtenerTotalPorGrupoEtarioYActividad(@PathVariable("idPaActividad") Long idPaActividad,
                                                           @PathVariable("idPoblacion") Long idPoblacion) {
        return decimalRest.get("/paprogramacion/consultar_total_grupo_etario_por_actividad/" + idPaActividad + "/" + idPoblacion, new ParameterizedTypeReference<BigDecimal>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener grupo etario por actividad
     * @param idPaActividad     Long que contiene el identificador de pa actividad
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-grupo-etario-por-actividad/{idPaActividad}")
    @ResponseBody
    public GenericoDTO obtenerGrupoEtarioPorActividad(@PathVariable("idPaActividad") Long idPaActividad) {
        return listaGenerico.get(
                "/paprogramacion/consultar_grupo_etario_por_actividad/" + idPaActividad,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener actividad asociada por identificador
     * @param idPaActividad     Long que contiene el identificador de pa actividad
     * @return objeto listaPaActividadAsociadaDTO con la información correspondiente
     */
    @GetMapping("/obtener-actividad-asociada-por-id/{idPaActividad}")
    @ResponseBody
    public PaActividadAsociadaDTO obtenerActividadAsociadaPorIdActividad(@PathVariable("idPaActividad") Long idPaActividad) {
        return listaPaActividadAsociadaDTO.get(
                "/paprogramacion/obtener_actividad_asociada_por_id/" + idPaActividad,
                new ParameterizedTypeReference<PaActividadAsociadaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar programacion ubicacion población
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/programacionubicacionpoblacioncontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
