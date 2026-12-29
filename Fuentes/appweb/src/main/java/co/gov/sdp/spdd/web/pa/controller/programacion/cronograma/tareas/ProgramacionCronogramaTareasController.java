package co.gov.sdp.spdd.web.pa.controller.programacion.cronograma.tareas;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.EntidadesPAUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import co.gov.sdp.spdd.web.util.PermisosUsuarioUtil;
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

import javax.servlet.http.HttpServletRequest;
import java.util.List;


/**
 * Clase que maneja los metodos y las peticiones necesarias para Programacion Cronograma Tareas
 * @author Nicolas Zuluaga
 * @version 1.0 05/10/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "rolDetalle", "codigoUsuario",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ProgramacionCronogramaTareasController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private MetodosRest<PaCronogramaTareaDTO> paCronogramaTareaRest;

    @Autowired
    private MetodosRest<PaCronogramaProgramaDTO> paCronogramaProgramaRest;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionRest;

    @Autowired
    private MetodosRest<PaAfsPlanAperturaDTO> paAfsPlanAperturaRest;

    @Autowired
    private MetodosRest<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTORest;

    @Value("${CODIGO_INTERNO}")
    private String codInterno;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Value("${ROL_PROFESIONAL}")
    String rolProfesional;

    @Value("${ROL_AFS}")
    private String rolAdmin;

    @Autowired
    private PermisosUsuarioUtil permisosUsuarioUtil;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    /**
     * Implementación del metodo para la programación del cronograma
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param rolDetalle                    lista olDetalle Listado de roles con Detalle para realizar la consulta
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios
     *                                      para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/programacion-cronograma")
    public String programacionCronogramaTareas(Model model,
                                               @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                               @ModelAttribute("usuarioSesion") String usuarioSesion,
                                               @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                               @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                               @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                                               @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
                                               RedirectAttributes redirectAttributes) {
        listaGenerico.agregarToken(tokenSesionSeguridad);


        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {
                GenericoDTO categoriasEquipamento = listaGenerico.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_CATEGORIA,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("categoriasEquipamento", categoriasEquipamento.getLstObjectsDTO());

                model.addAttribute("autorizadoEditar", !respuestaAutenticacion.getCodigoRol().equals(rolProfesional));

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

                //se valida ingreso a la opcion por fechas
                GenericoDTO paValidarIngresoDTO = new GenericoDTO();
                paValidarIngresoDTO.setRolusuario(respuestaAutenticacion.getCodigoRol());
                paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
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
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_POR_FILTRO_PDL, NHSPDDConstantes.TIPO_CORE);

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

                boolean esAdmin = false;
                for (RolDetalle rolDetalle2 : rolDetalle) {
                    if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                        esAdmin = true;
                    }
                }
                model.addAttribute("esAdmin", esAdmin);

                return "pa/programacion/programacion-cronograma/programacion-cronograma-de-tareas.html";
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;


    }

    /**
     * Implementación del metodo para obtener proyecto registrado tareas
     * @param idPlan                        Long que contiene el identificador del plan
     * @param codigoEntidad                 String que contiene el codigo de Entidad
     * @param vigencia                      Long que contiene la información de la vigencia
     * @param tipoPlanAccion                String que contiene la infomación del tipo del plan de acción
     * @param esSeguimiento                 Integer que dice si es seguimiento
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtenerProyectoInversionCronogramaTareas/{idPlan}/{codigoEntidad}/{vigencia}/{tipoPlanAccion}/{esSeguimiento}")
    @ResponseBody
    public GenericoDTO obtenerProyectoRegistradoTareas(@PathVariable("idPlan") Long idPlan,
                                                       @PathVariable("codigoEntidad") String codigoEntidad,
                                                       @PathVariable("vigencia") Long vigencia,
                                                       @PathVariable("tipoPlanAccion") String tipoPlanAccion,
                                                       @PathVariable("esSeguimiento") Integer esSeguimiento,
                                                       @ModelAttribute("usuarioSesion") String usuarioSesion,
                                                       @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion) {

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
        paValidarIngresoDTO.setTipoPlanAccion(tipoPlanAccion);
        paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());
        paValidarIngresoDTO.setCodigoEntidadFiltroPlanificacionValida(codigoEntidad);
        paValidarIngresoDTO.setVigenciaPlanificacionAnterior(vigencia);
        paValidarIngresoDTO.setIdPlanDesarrollo(idPlan);

        String parametro2 = "";
        try {
            parametro2 = mapper.writeValueAsString(paValidarIngresoDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        PaAfsPlanificacionDTO planificacionValida = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                NHSPDDConstantes.TIPO_CORE);

        boolean tieneGestionCrudHabilitada = false;
        String fechaReportePlanificacion = "";
        Long idPlanAperturaAnterior = null;
        Long planificacionActual = null;
        Long tipoSeguimiento = 0L;

        if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
            tieneGestionCrudHabilitada = permisosUsuarioUtil.validarTienePlanificacionGestionInformacionHabilitada(planificacionValida, codigoEntidad);
            fechaReportePlanificacion = planificacionValida.getFechaReporte();
            tipoSeguimiento = planificacionValida.getIdLsTipoSeguimiento();
            if(tipoSeguimiento == null){
                tipoSeguimiento = 0L;
            }
            PaAfsPlanValidacionDTO planValidacionActual = paAfsPlanValidacionDTORest.get("/paafsplanvalidacion_obtener_pa_afs_plan_validacion_por_codigoentidad_y_id_planificacion/" + codigoEntidad + "/" + planificacionValida.getIdPlanificacion(), new ParameterizedTypeReference<PaAfsPlanValidacionDTO>() {
            }, NHSPDDConstantes.TIPO_CORE);
            if (planValidacionActual != null) {
                planificacionActual = planValidacionActual.getIdValidacion();
            }
        } else {
            if (tipoPlanAccion.equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO)) {
                PaAfsPlanValidacionDTO planValidacionAnterior = paAfsPlanValidacionDTORest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanValidacionDTO>() {
                        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLAN_VALIDACION_ANTERIOR,
                        NHSPDDConstantes.TIPO_CORE);
                if (planValidacionAnterior != null && planValidacionAnterior.getIdValidacion() != null) {
                    idPlanAperturaAnterior = planValidacionAnterior.getIdValidacion();
                    fechaReportePlanificacion = planValidacionAnterior.getFechaPlanificacion();
                } else {
                    idPlanAperturaAnterior = -1L;
                    fechaReportePlanificacion = NHSPDDConstantes.VALUE_SIN_DATOS;
                }
            } else {
                PaAfsPlanAperturaDTO planAperturaAnterior = paAfsPlanAperturaRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
                        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_ANTERIOR,
                        NHSPDDConstantes.TIPO_CORE);
                if (planAperturaAnterior != null && planAperturaAnterior.getIdApertura() != null) {
                    idPlanAperturaAnterior = planAperturaAnterior.getIdApertura();
                    fechaReportePlanificacion =planAperturaAnterior.getFechaFormatInconsistencias();
                } else {
                    idPlanAperturaAnterior = -1L;
                    fechaReportePlanificacion = NHSPDDConstantes.VALUE_SIN_DATOS;
                }
            }
        }

        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        proyecto.setCodigoEntidad(codigoEntidad);
        proyecto.setIdPlanDesarrollo(idPlan);
        proyecto.setVigencia(vigencia);
        proyecto.setEsSeguimiento(esSeguimiento == 1);

        EntidadDTO entidad = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codigoEntidad,
                new ParameterizedTypeReference<EntidadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        proyecto.setEntidadDelegar(entidad);
        proyecto.setUsuarioFiltroProyectos(usuarioSesion);
        proyecto.setIdPlanApertura(idPlanAperturaAnterior);

        parametro = "";
        try {
            parametro = mapper.writeValueAsString(proyecto);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO res;
        if(idPlanAperturaAnterior == null){
            res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA,
                    NHSPDDConstantes.TIPO_CORE);
        }else{
            res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA_HISTORICO,
                    NHSPDDConstantes.TIPO_CORE);
        }
        List<String> codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesModificarDatosPorUsuario(usuarioSesion);
        if (codigoEntidadModificarDatos == null || codigoEntidadModificarDatos.isEmpty()) {
            res.setTienePermisosModificarDatosEntidad(false);
        } else res.setTienePermisosModificarDatosEntidad(codigoEntidadModificarDatos.contains(codigoEntidad));
        res.setTieneGestionCrudHabilitada(tieneGestionCrudHabilitada);
        res.setFechaReportePlanificacion(fechaReportePlanificacion);
        res.setIdPlanAperturaAnterior(idPlanAperturaAnterior);
        res.setPlanificacionActual(planificacionActual);
        res.setTipoSeguimiento(tipoSeguimiento);
        return res;
    }

    /**
     * Implementación del metodo para obtener ponderacion de tares por identificación de padre version
     * @param idProyInversion               Long que contiene el identificador del proyecto de inversion
     * @param vigencia                      long que contiene la información de la vigencia
     * @param idPlanAperturaAnterior        Long que contiene el identificador del plan de apertura anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerPonderacionDeTaresPorIdPadreVersion/{idProyInversion}/{vigencia}/{idPlanAperturaAnterior}")
    @ResponseBody
    public GenericoDTO obtenerPonderacionDeTareasPorIdProyInvVigencia(
            @PathVariable("idProyInversion") Long idProyInversion, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        return listaGenerico.get(
                "/paprogramacion/obtener_ponderacion_tareas_por_proyecto_inversion/" + idProyInversion + "/" + vigencia + "/" + idPlanAperturaAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener cantidad programaciones por tarea
     * @param idTarea       Long que contiene el identificador de la tarea
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/cantidadProgramacionesPorTarea/{idTarea}")
    @ResponseBody
    public GenericoDTO obtenerCantidadProgramacionesPorTarea(@PathVariable("idTarea") Long idTarea) {
        return listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_PAPROGRAMACION_OBTENER_CANTIDAD_PROGRAMACIONES_TAREA + idTarea,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener ponderacion de tares por el identificador de la tarea padre
     * @param idTareaPadre                  Long que contiene el identificador de la tarea padre
     * @param idPlanAperturaAnterior        Long que contiene e3l identificador del plan de apertura anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerPonderacionDeTaresPorIdTareaPadre/{idTareaPadre}/{idPlanAperturaAnterior}")
    @ResponseBody
    public GenericoDTO obtenerPonderacionDeTareasPorIdTareaPadre(
            @PathVariable("idTareaPadre") Long idTareaPadre, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        return listaGenerico.get("/paprogramacion/consultar_tarea_por_tarea_padre/" + idTareaPadre + "/" + idPlanAperturaAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar ponderacion de tareas por su identificador
     * @param idTarea           Long que contiene el identificador de la tarea
     * @param idProyInv         Long que contiene el identificador del proyecto de inversion
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paCronogramaTareaRest con la información correspondiente
     */
    @GetMapping("/eliminarPonderacionDeTareasPorId/{idTarea}/{idProyInv}")
    @ResponseBody
    public PaCronogramaTareaDTO eliminarPonderacionTareasPorId(@PathVariable("idTarea") Long idTarea, @PathVariable("idProyInv") Long idProyInv,
                                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {
        paCronogramaTareaRest.agregarUsuario(usuarioSesion);
        return paCronogramaTareaRest.delete("/paprogramacion/eliminar_tarea_cronograma/" + idTarea + "/" + idProyInv,
                new ParameterizedTypeReference<PaCronogramaTareaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar cronograma tarea
     * @param peticion          objeto PaCronogramaTareaDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paCronogramaTareaRest con la información correspondinte
     */
    @PostMapping("/registrarCronogramaTarea")
    @ResponseBody
    public PaCronogramaTareaDTO guardarCronogramaTarea(PaCronogramaTareaDTO peticion,
                                                       @ModelAttribute("usuarioSesion") String usuarioSesion) {
        paCronogramaProgramaRest.agregarUsuario(usuarioSesion);

        // registrar
        peticion.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
        if (peticion.getIdTarea() == null) {

            String parametro = "";

            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {

                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionCronogramaTareasController.class);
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
     * Implementación del metodo para consultar cronograma tareas pa
     * @param idProyInv                     Long que contiene el identificador del proyecto de inversión
     * @param vigencia                      Long que contiene la información de la vigencia
     * @param idTipoTarea                   Long que contiene el identificador del tipo de tarea
     * @param idLsEstadoTarea               Long que contiene el identificador ls estado tarea
     * @param idPlanAperturaAnterior        Long que contiene el identificador del plan de apertura anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarCronogramaTareasPa/{idProyInv}/{vigencia}/{idTipoTarea}/{idLsEstadoTarea}/{idPlanAperturaAnterior}")
    @ResponseBody
    public GenericoDTO consultarCronogramaTareas(
            @PathVariable("idProyInv") Long idProyInv, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idTipoTarea") Long idTipoTarea, @PathVariable("idLsEstadoTarea") Long idLsEstadoTarea,
            @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        return listaGenerico.get("/paprogramacion/obtener_ponderacion_tareas_desagregar/" + idProyInv + "/" + vigencia
                + "/" + idTipoTarea + "/" + idLsEstadoTarea + "/" + idPlanAperturaAnterior, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar programa cronograma tareas pa
     * @param id                            Long que contiene el identificador correspondiente
     * @param idPlanAperturaAnterior        Long que contiene el identificador de plan de apertura anterior
     * @return objeto paCronogramaProgramaRest con la información correspondiente
     */
    @GetMapping("/consultarProgramaCronogramaTareasPa/{id}/{idPlanAperturaAnterior}")
    @ResponseBody
    public PaCronogramaProgramaDTO consultarProgramaCronogramaTareas(
            @PathVariable("id") Long id, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        return paCronogramaProgramaRest.get("/paprogramacion/consultar_todos_pacronogramaprograma_por_idtarea/" + id + "/" + idPlanAperturaAnterior,
                new ParameterizedTypeReference<PaCronogramaProgramaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar programa cronograma tareas pa
     * @param peticion          objeto PaCronogramaProgramaDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paCronogramaProgramaRest con la información correspondiente
     */
    @PostMapping("/registrarProgramaCronogramaTareasPa")
    @ResponseBody
    public PaCronogramaProgramaDTO registrarProgramaCronogramaTareasPa(PaCronogramaProgramaDTO peticion,
                                                                       @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        paCronogramaProgramaRest.agregarUsuario(usuarioSesion);
        return paCronogramaProgramaRest.post(parametro, new ParameterizedTypeReference<PaCronogramaProgramaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_CRONOGRAMA_PROGRAMA, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para modificar programa cronograma tareas pa
     * @param peticion          objeto PaCronogramaProgramaDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paCronogramaProgramaRest con la información correspondiente
     */
    @PostMapping("/modificarProgramaCronogramaTareasPa")
    @ResponseBody
    public PaCronogramaProgramaDTO modificarProgramaCronogramaTareasPa(PaCronogramaProgramaDTO peticion,
                                                                       @ModelAttribute("usuarioSesion") String usuarioSesion) {
        paCronogramaProgramaRest.agregarUsuario(usuarioSesion);
        return paCronogramaProgramaRest.put(peticion, PaCronogramaProgramaDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_CRONOGRAMA_PROGRAMA,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener vigencia programacion cronograma
     * @param codigoEntidadUsuario      String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @param idPdd                     Long que contiene el identificador de pdd
     * @param esAlcaldia                Boolean que dice si es alcaldía
     * @param vigencia                  Long que contiene la información de la vigencia
     * @return objeto paAfsPlanificacionRest con la información correspondiente
     */
    @GetMapping("/obtener-vigencia-programacion-cronograma/{idPdd}/{esAlcaldia}/{vigencia}")
    @ResponseBody
    public PaAfsPlanificacionDTO obtenerVigenciaProgramacionCronograma(
            @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario, @PathVariable("idPdd") Long idPdd,
            @PathVariable("esAlcaldia") Boolean esAlcaldia, @PathVariable("vigencia") Long vigencia) {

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
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PA_AFS_PLANIFICACION_PROGRAMACION",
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
     * Implementación del metodo para obtener actividades programadas por proyecto
     * @param idProyInv     Long que contiene el identificador del proyecto de inversion
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerActividadesProgramadasPorProyecto/{idProyecto}")
    @ResponseBody
    public GenericoDTO obtenerActividadesPorProyectosDeInversion(@PathVariable("idProyecto") Long idProyInv) {
        return listaGenerico.get(
                "/paprogramacion/obtener_todos_pa_actividad_asociada_por_id_proy_inversion/" + idProyInv,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener estado apertura
     * @param idPdd             Long que contiene el identificador de pdd
     * @param codigoEntidad     String que contiene el codigo de Entidad
     * @return objeto paAfsPlanAperturaRest con la información correspondiente
     */
    @GetMapping("/obtenerEstadoApertura/{idPdd}/{codigoEntidad}")
    @ResponseBody
    public PaAfsPlanAperturaDTO obtenerEstadoApertura(@PathVariable("idPdd") Long idPdd, @PathVariable("codigoEntidad") String codigoEntidad) {

        ReglaNegocioLsDTO reglaNegocioTipoProcesoProgramacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PA_AFS_PLANIFICACION_PROGRAMACION",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        PaAfsPlanificacionDTO peticion = new PaAfsPlanificacionDTO();

        peticion.setCodigoEntidad(codigoEntidad);
        peticion.setIdPlanDesarrollo(idPdd);
        peticion.setIdLsProceso(reglaNegocioTipoProcesoProgramacion.getValor());


        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionCronogramaTareasController.class);
        }
        return paAfsPlanAperturaRest.post(parametro, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_AFS_PLAN_APERTURA_POR_PLANIFICACION_Y_ENTIDAD, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para limpiar programacion cronograma tareas
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/programacioncronogramatareascontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
