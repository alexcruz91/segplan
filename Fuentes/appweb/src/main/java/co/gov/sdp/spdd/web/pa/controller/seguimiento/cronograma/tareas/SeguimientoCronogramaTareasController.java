package co.gov.sdp.spdd.web.pa.controller.seguimiento.cronograma.tareas;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaProgramSegDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaTareaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaTareaSegDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.periodos.seguimiento.PeriodosSeguimientoController;
import co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl.JustificacionesController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.EntidadesPAUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para seguimiento cronograma tareas
 * @author Nicolas Zuluaga
 * @version 1.0 07/01/2021
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class SeguimientoCronogramaTareasController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<PaCronogramaTareaDTO> paCronogramaTareaRest;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    @Autowired
    private MetodosRest<PaTareaSegDTO> paTareaSegRest;

    @Value("${CODIGO_INTERNO}")
    private String codInterno;

    @Value("${ROL_AFS}")
    private String rolAdmin;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionRest;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private MetodosRest<PaCronogramaProgramSegDTO> paCronogramaProgramSegRest;

    /**
     * Implementación del metodo para seguimiento cronograma
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios
     *                                      para la consulta
     * @return vista pa/seguimiento/seguimiento-cronograma/seguimiento-cronograma-de-tareas.html
     */
    @GetMapping("/seguimiento-cronograma")
    public String programacionCronogramaTareas(Model model,
                                               @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                               @ModelAttribute("usuarioSesion") String usuarioSesion,
                                               @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                                               @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                               @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                               @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion,
                                               RedirectAttributes redirectAttributes) {

        listaGenerico.agregarToken(tokenSesionSeguridad);
        UsuarioEntidadDTO usuario = new UsuarioEntidadDTO();
        usuario.setCodigoUsuarioBusqueda(usuarioSesion);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(usuario);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO listaEntidades = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOENTIDAD_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);

        //se valida ingreso a la opcion por fechas
        GenericoDTO paValidarIngresoDTO = new GenericoDTO();
        paValidarIngresoDTO.setRolusuario(respuestaAutenticacion.getCodigoRol());
        paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
        paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());
        PddDTO pddVigente = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        paValidarIngresoDTO.setIdPlanDesarrollo(pddVigente.getIdPlanDesarrollo());

        String parametro2 = "";
        try {
            parametro2 = mapper.writeValueAsString(paValidarIngresoDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO respuestaValidacion = listaGenerico.post(parametro2, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_FECHA_INGRESO,
                NHSPDDConstantes.TIPO_CORE);

        if (respuestaValidacion.getLstObjectsDTO() == null || respuestaValidacion.getLstObjectsDTO().isEmpty()) {
            model.addAttribute("messagePermisosNew", "De acuerdo con la planificación del sistema para la opción, no se encuentra dentro del tiempo habilitado para el ingreso de información.");
        }

        ReglaNegocioLsDTO estadoActiva = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PA_ESTADO_CRONOGRAMA_ACTIVO",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsNoDesagrega = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PA_TIPO_CRONOGRAMA_NO_DESAGREGA",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO planificacionSeguimiento = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PA_AFS_PLANIFICACION_SEGUIMIENTO",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO planificacionLocal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO planificacionDistrital = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_DISTRITAL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO entidadAlcaldia = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        ReglaNegocioLsDTO tipoSeguimientoDosPlanes = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_TIPO_SEGUIMIENTO_DOS_PLANES,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("tipoSeguimientoDosPlanes", tipoSeguimientoDosPlanes.getValor());
        model.addAttribute("entidades", listaUsuarioEntidadDTO);
        model.addAttribute("idLsEstadoActivo", estadoActiva.getValor());
        model.addAttribute("idLsNoDesagrega", idLsNoDesagrega.getValor());
        model.addAttribute("planificacionSeguimiento", planificacionSeguimiento.getValor());
        model.addAttribute("planificacionLocal", planificacionLocal.getValor());
        model.addAttribute("planificacionDistrital", planificacionDistrital.getValor());
        model.addAttribute("entidadAlcaldia", entidadAlcaldia.getValor());

        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
                break;
            }
        }
        model.addAttribute("esAdmin", esAdmin);

        EntidadDTO enti;
        ReglaNegocioLsDTO clasificacionAL = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codInterno,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        } else {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }

        if (enti.getIdLsClasificacion().equals(clasificacionAL.getValor())) {

            PdlDTO pdlDTO = new PdlDTO();
            pdlDTO.setCodigoEntidad(enti.getCodigoEntidad());
            parametro = "";
            try {
                parametro = mapper.writeValueAsString(pdlDTO);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            GenericoDTO listaPDL = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_POR_FILTRO_PDL,
                    NHSPDDConstantes.TIPO_CORE);

            model.addAttribute("listaPDL", listaPDL.getLstObjectsDTO());

        } else {
            PddDTO pdd = new PddDTO();
            parametro = "";
            try {
                parametro = mapper.writeValueAsString(pdd);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            GenericoDTO listaPDD = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_PA, NHSPDDConstantes.TIPO_CORE);
            model.addAttribute("listaPDD", listaPDD.getLstObjectsDTO());

        }

        ReglaNegocioLsDTO pdlEstadoVigente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDL_ESTADO_VIGENTE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO pddEstadoVigente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("pddEstadoVigente", pddEstadoVigente.getValor());
        model.addAttribute("pdlEstadoVigente", pdlEstadoVigente.getValor());

        return "pa/seguimiento/seguimiento-cronograma/seguimiento-cronograma-de-tareas.html";
    }

    /**
     * Implementación del metodo para obtener ponderacion de tareas por identificador del proyecto
     * de inversion vigencia seguimiento
     * @param idProyInversion       Long que contiene el identificador del proyecto de inversion
     * @param vigencia              Long que contiene la información de la vigencia
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerPonderacionDeTaresPorIdPadreVersionSeguimiento/{idProyInversion}/{vigencia}")
    @ResponseBody
    public GenericoDTO obtenerPonderacionDeTareasPorIdProyInvVigenciaSeguimiento(
            @PathVariable("idProyInversion") Long idProyInversion, @PathVariable("vigencia") Long vigencia) {
        return listaGenerico.get(
                "/paseguimiento/obtener_ponderacion_tareas_por_proyecto_inversion/" + idProyInversion + "/" + vigencia,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar cronograma tareas
     * @param idProyInv                     Long que contiene el identificador del proyecto de inversion
     * @param vigencia                      Long que contiene la información de la vigencia
     * @param idTipoTarea                   Long que contiene el identificador del tipo de tarea
     * @param idLsEstadoTarea               Long que contiene el identificador de ls estado tarea
     * @param idPlanValidacionAnterior      Long que contiene el identificador del plan de validación anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarCronogramaTareasPaSeguimiento/{idProyInv}/{vigencia}/{idTipoTarea}/{idLsEstadoTarea}/{idPlanValidacionAnterior}")
    @ResponseBody
    public GenericoDTO consultarCronogramaTareas(@PathVariable("idProyInv") Long idProyInv,
                                                 @PathVariable("vigencia") Long vigencia, @PathVariable("idTipoTarea") Long idTipoTarea,
                                                 @PathVariable("idLsEstadoTarea") Long idLsEstadoTarea,
                                                 @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PASEGUIMIENTO_OBTENER_TAREAS_DESAGREGAR + idProyInv + "/" + vigencia
                + "/" + idTipoTarea + "/" + idLsEstadoTarea + "/" + idPlanValidacionAnterior, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener fecha corte cronograma tareas
     * @param peticion      objeto PaAfsPlanificacionDTO
     * @return objeto paAfsPlanificacionRest con la información correspondiente
     */
    @PostMapping("/obtener-fecha-corte-cronograma-tareas")
    @ResponseBody
    public PaAfsPlanificacionDTO obtenerFechaCorteCronogramaTareas(PaAfsPlanificacionDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return paAfsPlanificacionRest.post(parametro, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_FECHA_CORTE_CRONOGRAMA_TAREAS,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener cronograma seguimiento tareas
     * @param idProyInversion               Long que contiene el identificador del proyecto de inversion
     * @param vigencia                      Long que contiene la información de la vigencia
     * @param idTipoTarea                   Long que contiene el identificador del tipo de tarea
     * @param idLsEstadoTarea               Long que contiene el identificador de ls estado tarea
     * @param idPlanValidacionAnterior      Long que contiene el identificador del plan de validación anterior
     * @return objeto paCronogramaTareaRest con la información correspondiente
     */
    @GetMapping("/obtener-cronograma-seguimiento-tareas/{id}/{vigencia}/{idTipoTarea}/{idLsEstadoTarea}/{idPlanValidacionAnterior}")
    @ResponseBody
    public PaCronogramaTareaDTO obtenerCronogramaSeguimientoTareas(
            @PathVariable("id") Long idProyInversion,
            @PathVariable("vigencia") Long vigencia, @PathVariable("idTipoTarea") Long idTipoTarea,
            @PathVariable("idLsEstadoTarea") Long idLsEstadoTarea, @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {

        return paCronogramaTareaRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PASEGUIMIENTO_OBTENER_CRONOGRAMA_SEGUIMIENTO_TAREAS + idProyInversion + "/" + vigencia
                        + "/" + idTipoTarea + "/" + idLsEstadoTarea + "/" + idPlanValidacionAnterior,
                new ParameterizedTypeReference<PaCronogramaTareaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos mes ejecutado en fecha corte
     * @param peticion      objeto PaAfsPlanificacionDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener-todos-mes-ejecutado-en-fecha-corte")
    @ResponseBody
    public GenericoDTO obtenerTodosMesEjecutadoEnFechaCorte(PaAfsPlanificacionDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_MES_EJECUTADO_EN_FECHA_CORTE,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar pa tarea seg
     * @param peticion          objeto PaTareaSegDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paTareaSegRest con la información correspondiente
     */
    @PostMapping("/registrar-pa-tarea-seg")
    @ResponseBody
    public PaTareaSegDTO registrarPaTareaSeg(PaTareaSegDTO peticion,
                                             @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        paTareaSegRest.agregarUsuario(usuarioSesion);
        return paTareaSegRest.post(parametro, new ParameterizedTypeReference<PaTareaSegDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_GUARDAR_PA_TAREA_SEG,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener ejecucion
     * @param idTarea                       Long que contiene el identificador de la tarea
     * @param vigencia                      Long que contiene la información de la vigencia
     * @param idValidacion                  Long que representa la Planificacion para extraer los meses que se van a utilizar
     * @param idPlanValidacionAnterior      Long que contiene el identificador del plan de validacion anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener-pa-tareas-seg-por-id-tarea-filtrados/{id}/{vigencia}/{idValidacion}/{idPlanValidacionAnterior}")
    @ResponseBody
    public GenericoDTO obtenerEjecucion(
            @PathVariable("id") Long idTarea, @PathVariable("vigencia") Long vigencia, @PathVariable("idValidacion") Long idValidacion,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        String parametro = "";
        PaTareaSegDTO peticion = new PaTareaSegDTO();
        peticion.setIdTarea(idTarea);
        peticion.setVigencia(vigencia);
        peticion.setIdPlanValidacionAnterior(idPlanValidacionAnterior);
        peticion.setIdValidacion(idValidacion);
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);

        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_TAREA_SEG_POR_ID_TAREA_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para eliminar seg tarea por vigencia planificacion
     * @param idTarea             Long que contiene el identificador de la tarea
     * @param idValidacionActual  Long que contiene la validacion actual
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/eliminar_seg_tarea_por_vigencia_planificacion/{idTarea}/{idValidacionActual}")
    @ResponseBody
    public GenericoDTO eliminarSegTareaPorVigenciaPlanificacion(
            @PathVariable("idTarea") Long idTarea, @PathVariable("idValidacionActual") Long idValidacionActual) {
        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PASEGUIMIENTO_ELIMINAR_TAREASEG_POR_VALIDACION_PLANIFICACION + idTarea
                        + "/" + idValidacionActual,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }




    /**
     * Implementación del metodo para consultar programa cronograma tareas
     * @param id                            Long que contiene el identificador correspondiente
     * @param idPlanValidacionAnterior      Long que contiene el identificador del plan de validacion anterior
     * @return objeto paCronogramaProgramSegRest con la información correspondiente
     */
    @GetMapping("/consultarProgramaCronogramaTareasPaSeg/{id}/{idPlanValidacionAnterior}")
    @ResponseBody
    public PaCronogramaProgramSegDTO consultarProgramaCronogramaTareas(
            @PathVariable("id") Long id, @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        return paCronogramaProgramSegRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PASEGUIMIENTO_CONSULTAR_TODOS_PACRONOGRAMAPROGRAMA_POR_IDTAREA + id + "/" + idPlanValidacionAnterior,
                new ParameterizedTypeReference<PaCronogramaProgramSegDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener pa tareas seg por identificador tarea filtrado
     * @param draw               int que sirve para ejecutar la consulta
     * @param start              int que indica el numero de registro donde va a retornar la consulta
     * @param length             int cantidad de registos a retornar
     * @param req                peticion http del cliente
     * @param idTarea            Long que contiene el identificador de la tarea
     * @return una respuesta HTTP con la informacion de la lista correspondiente
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/obtener-pa-tareas-seg-por-id-tarea-filtrado/{id}")
    public ResponseEntity obtenerPaTareaSegPorIdTareaFiltrado(@RequestParam("draw") int draw,
                                                              @RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req,
                                                              @PathVariable("id") Long idTarea) {
        PaTareaSegDTO peticion = new PaTareaSegDTO();
        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);
        if (search0.equals("")) {
            peticion.setMes(null);
        } else {
            peticion.setMes(Long.valueOf(search0));
        }
        if (search1.equals("")) {
            peticion.setEjecutado(null);
        } else {
            peticion.setEjecutado(Float.valueOf(search1));
        }
        int pageNo = (start) / length + 1;
        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            peticion.setTamanioPagina(Integer.MAX_VALUE);
            peticion.setPagina(pageNo - 1);
        } else {
            peticion.setTamanioPagina(length);
            peticion.setPagina(pageNo - 1);
        }
        peticion.setColumnaOrdenar(name);
        peticion.setTipoOrden(sortDir);
        peticion.setIdTarea(idTarea);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, PeriodosSeguimientoController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_TAREA_SEG_POR_ID_TAREA_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);
        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<PaTareaSegDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<PaTareaSegDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);
    }

    /**
     * Implementación del metodo para limpiar seguimiento cronograma tareas
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/seguimientocronogramatareascleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
