package co.gov.sdp.spdd.web.pa.controller.reprogramacion.cronograma.tareas;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaProgramaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaTareaDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.pa.controller.programacion.cronograma.tareas.ProgramacionCronogramaTareasController;
import co.gov.sdp.spdd.web.util.EntidadesPAUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para reprogramacion cronograma tareas
 * @author Nicolas Zuluaga
 * @version 1.0 05/01/2021
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "capitulo", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReprogramacionCronogramaTareasController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private MetodosRest<PaCronogramaProgramaDTO> paCronogramaProgramaRest;

    @Value("${CODIGO_INTERNO}")
    private String codInterno;

    @Value("${ROL_AFS}")
    private String rolAfs;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionRest;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private MetodosRest<PaCronogramaTareaDTO> paCronogramaTareaRest;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    /**
     * Implementación del metodo para la reprogramacion actualizacion cronograma
     * @param model                     modelo necesario para la consulta
     * @param idCapitulo                String que contiene el identificador del capitulo
     * @param tokenSesionSeguridad      String que contiene el token de Sesion para la Seguridad de la consulta
     * @return redireccion a la ruta consultar-reprogramacion-actualizacion-cronograma
     */
    @GetMapping("/reprogramacion-actualizacion-cronograma/{id}")
    public String programacionCronogramaTareas(Model model, @PathVariable("id") String idCapitulo,
                                               @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad) {
        listaGenerico.agregarToken(tokenSesionSeguridad);

        model.addAttribute("capitulo", idCapitulo);
        return "redirect:/consultar-reprogramacion-actualizacion-cronograma";
    }

    /**
     * Implementación del metodo para consultar la reprogramacion de actualizacion cronograma
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param idCapitulo                    String que contiene el identificador del capitulo
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle para
     *                                      realizar la consulta
     * @param model                         modelo necesario para la consulta
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return vista pa/reprogramacion/reprogramacion-cronograma/reprogramacion-cronograma-de-tareas.html
     */
    @GetMapping("/consultar-reprogramacion-actualizacion-cronograma")
    public String reprogramacionActualizacionCronogramaController(@ModelAttribute("usuarioSesion") String usuarioSesion,
                                                                  @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                                                  @ModelAttribute("capitulo") String idCapitulo,
                                                                  @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                                                  @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion,
                                                                  @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                                                                  Model model,
                                                                  RedirectAttributes redirectAttributes) {

        GenericoDTO categoriasEquipamento = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_CATEGORIA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("categoriasEquipamento", categoriasEquipamento.getLstObjectsDTO());

        GenericoDTO listaSectores = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_SECTORES,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute(NHSPDDConstantes.ATTRIBUTE_CAMPO_SECTOR_AGREGAR_EQUIPAMIENTO_TAB_EQUIPAMIENTO, listaSectores.getLstObjectsDTO());

        ReglaNegocioLsDTO tipoPoblacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_POBLACION_INDIRECTA,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO tipoProgramacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_PROGRAMADO_POSTERIOR,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO estadoEjecucion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_ESTADO_EJECUCION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("relgaEjecucion", estadoEjecucion.getValor());
        model.addAttribute("reglaPoblacion", tipoPoblacion.getValor());
        model.addAttribute("reglaProgramacion", tipoProgramacion.getValor());

        GenericoDTO listaTipologiaPoblacion = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPOLOGIA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO tipoCronograma = listaGenerico.get(
                "/administracion_lista_simple/obtener_argumento/TipoCronogramaTarea",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO estado = listaGenerico.get("/administracion_lista_simple/obtener_argumento/EstadosCronogramaTarea",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoActivo = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PA_ESTADO_CRONOGRAMA_ACTIVO",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsDesagrega = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PA_TIPO_CRONOGRAMA_DESAGREGA",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsNoDesagrega = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PA_TIPO_CRONOGRAMA_NO_DESAGREGA",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoPddVi = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoPdlVi = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDL_ESTADO_VIGENTE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("idLsEstadoPddVi", estadoPddVi.getValor());
        model.addAttribute("idLsEstadoPdlVi", estadoPdlVi.getValor());
        model.addAttribute("tipoCronograma", tipoCronograma.getLstObjectsDTO());
        model.addAttribute("estado", estado.getLstObjectsDTO());
        model.addAttribute("idLsEstadoActivo", estadoActivo.getValor());
        model.addAttribute("idLsDesagrega", idLsDesagrega.getValor());
        model.addAttribute("idLsNoDesagrega", idLsNoDesagrega.getValor());
        model.addAttribute("listaTopologia", listaTipologiaPoblacion.getLstObjectsDTO());

        EntidadDTO enti;
        ReglaNegocioLsDTO clasificacionAL = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("AL", clasificacionAL.getValor());
        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codInterno,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        } else {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }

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

        GenericoDTO paValidarIngresoDTO = new GenericoDTO();
        paValidarIngresoDTO.setRolusuario(respuestaAutenticacion.getCodigoRol());
        if (idCapitulo.equals("1")) {
            paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION);
        } else {
            paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION);
        }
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

        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        model.addAttribute("entidades", listaUsuarioEntidadDTO);

        model.addAttribute("clasificacion", enti.getStringClasificacion());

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

        boolean esAdmin2 = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAfs)) {
                esAdmin2 = true;
            }
        }
        model.addAttribute("esAdmin", esAdmin2);

        int esAdmin = 0;
        for (RolDetalle detalle : rolDetalle) {
            if (detalle.getAuthority().contains(rolAfs)) {
                esAdmin = 1;
                break;
            }
        }

        model.addAttribute("esAfs", esAdmin);

        return "pa/reprogramacion/reprogramacion-cronograma/reprogramacion-cronograma-de-tareas.html";

    }

    /**
     * Implementación del metodo para obtener vigencia reprogramacion cronograma
     * @param codigoEntidadUsuario      String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @param idPdd                     Long que contiene el identificador de pdd
     * @param esAlcaldia                Boolean que dice si es alcadia
     * @param tipoPlanAccion            String que contiene la información del tipo de plan de accion
     * @param vigencia                  Long que contiene la información de la vigencia
     * @return objeto paAfsPlanificacionRest con la información correspondiente
     */
    @GetMapping("/obtener-vigencia-reprogramacion-cronograma/{idPdd}/{esAlcaldia}/{tipoPlanAccion}/{vigencia}")
    @ResponseBody
    public PaAfsPlanificacionDTO obtenerVigenciaReprogramacionCronograma(
            @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario, @PathVariable("idPdd") Long idPdd,
            @PathVariable("esAlcaldia") Boolean esAlcaldia, @PathVariable("tipoPlanAccion") String tipoPlanAccion,
            @PathVariable("vigencia") Long vigencia) {

        PaAfsPlanificacionDTO peticion = new PaAfsPlanificacionDTO();

        if (esAlcaldia != null && esAlcaldia) {
            peticion.setIdPlanLocal(idPdd);
        } else {
            peticion.setIdPlanDesarrollo(idPdd);
        }
        peticion.setVigencia(vigencia);
        EntidadDTO enti;
        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codInterno,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

        } else {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }

        ReglaNegocioLsDTO idLsClasificacionAl = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        if (enti.getIdLsClasificacion().equals(idLsClasificacionAl.getValor())) {

            ReglaNegocioLsDTO reglaNegocioTipoPlanLocal = reglaNegocioRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                            .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL),
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            peticion.setIdLsTipoPlan(reglaNegocioTipoPlanLocal.getValor());
        } else {
            ReglaNegocioLsDTO reglaNegocioTipoPlanDistrital = reglaNegocioRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                            .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_DISTRITAL),
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            peticion.setIdLsTipoPlan(reglaNegocioTipoPlanDistrital.getValor());

        }

        ReglaNegocioLsDTO reglaNegocioTipoProcesoProgramacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + tipoPlanAccion,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        peticion.setIdLsProceso(reglaNegocioTipoProcesoProgramacion.getValor());

        //Indica que la petición se realiza en cronograma de tareas
        peticion.setDescripcion("cronograma");

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionCronogramaTareasController.class);
        }

        return paAfsPlanificacionRest.post(parametro, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_VIGENCIA_POR_PROCESO, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar reprogramacion cronograma tareas
     * @param id                            Long que contiene el identificador de la tarea
     * @param idPlanAperturaAnterior        Long que contiene el identificador del plan de apertura anterior
     * @return objeto paCronogramaProgramaRest con la información correspondiente
     */
    @GetMapping("/consultarReprogramacionCronogramaTareasPa/{idTarea}/{idPlanAperturaAnterior}")
    @ResponseBody
    public PaCronogramaProgramaDTO consultarReprogramacionCronogramaTareas(
            @PathVariable("idTarea") Long id, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        return paCronogramaProgramaRest.get("/pareprogramacion/consultar_todos_pacronogramaprograma_por_idtarea/" + id + "/" + idPlanAperturaAnterior,
                new ParameterizedTypeReference<PaCronogramaProgramaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener ponderacion de tareas por identificador
     * del proyecto de inversion vigencia reprogramacion
     * @param idProyInversion               Long que contiene el identificador del proyecto de inversion
     * @param vigencia                      Long que contiene la información de la vigencia
     * @param idPlanAperturaAnterior        Long que contiene el identificador del plan de apertura anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerPonderacionDeTaresPorIdPadreVersionReprogramacion/{idProyInversion}/{vigencia}/{idPlanAperturaAnterior}")
    @ResponseBody
    public GenericoDTO obtenerPonderacionDeTareasPorIdProyInvVigenciaReprogramacion(
            @PathVariable("idProyInversion") Long idProyInversion, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {


        return listaGenerico.get("/pareprogramacion/obtener_ponderacion_tareas_por_proyecto_inversion/"
                + idProyInversion + "/" + vigencia + "/" + idPlanAperturaAnterior, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener ponderacion de tareas por identificador de tarea padre reprogramacion
     * @param idTareaPadre                  Long que contiene el identificador de la tarea padre
     * @param idPlanAperturaAnterior        Long que contiene el identificador del plan de apertura anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerPonderacionDeTaresPorIdTareaPadreReprogramacion/{idTareaPadre}/{idPlanAperturaAnterior}")
    @ResponseBody
    public GenericoDTO obtenerPonderacionDeTareasPorIdTareaPadreReprogramacion(
            @PathVariable("idTareaPadre") Long idTareaPadre, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        return listaGenerico.get("/pareprogramacion/consultar_tarea_por_tarea_padre/" + idTareaPadre + "/" + idPlanAperturaAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar ponderacion de tareas por identificador de reprogramacion
     * @param idTarea           Long que contiene el identificador de la tarea
     * @param idProyInv         Long que contiene el identificador del proyecto de inversion
     * @param idPlanAcccion     String que contiene el identificador del plan de accion
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paCronogramaTareaRest con la información correspondiente
     */
    @GetMapping("/eliminarPonderacionDeTareasPorIdReprogramacion/{idTarea}/{idProyInv}/{idPlanAccion}")
    @ResponseBody
    public PaCronogramaTareaDTO eliminarPonderacionTareasPorIdReprogramacion(@PathVariable("idTarea") Long idTarea, @PathVariable("idProyInv") Long idProyInv, @PathVariable("idPlanAccion") String idPlanAcccion,
                                                                             @ModelAttribute("usuarioSesion") String usuarioSesion) {
        paCronogramaTareaRest.agregarUsuario(usuarioSesion);
        return paCronogramaTareaRest.delete("/pareprogramacion/eliminar_tarea_cronograma/" + idTarea + "/" + idProyInv + "/" + idPlanAcccion,
                new ParameterizedTypeReference<PaCronogramaTareaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar cronograma tarea reprogramacion
     * @param peticion          objeto PaCronogramaTareaDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paCronogramaTareaRest con la información correspondiente
     */
    @PostMapping("/registrarCronogramaTareaReprogramacion")
    @ResponseBody
    public PaCronogramaTareaDTO guardarCronogramaTarea(PaCronogramaTareaDTO peticion,
                                                       @ModelAttribute("usuarioSesion") String usuarioSesion) {
        paCronogramaTareaRest.agregarUsuario(usuarioSesion);
        // registrar
        if (peticion.getIdTarea() == null) {

            String parametro = "";

            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {

                e.printStackTrace();
            }

            return paCronogramaTareaRest.post(parametro, new ParameterizedTypeReference<PaCronogramaTareaDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_TAREA_CRONOGRAMA, NHSPDDConstantes.TIPO_CORE);
        } else {
            return paCronogramaTareaRest.put(peticion, PaCronogramaTareaDTO.class,
                    NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_MODIFICAR_TAREA_CRONOGRAMA,
                    NHSPDDConstantes.TIPO_CORE);
        }

    }

    /**
     * Implementación del metodo para limpiar reprogramacion cronograma tareas
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reprogramacioncronogramatareascontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
