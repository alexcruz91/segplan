package co.gov.sdp.spdd.web.pa.controller.programacion.inconsistencias;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.administracion.lista.compuesta.ComponenteGastoController;
import co.gov.sdp.spdd.web.afs.controller.periodos.seguimiento.PeriodosSeguimientoController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.EntidadesPAUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import co.gov.sdp.spdd.web.util.PermisosUsuarioUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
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
 * Clase que maneja los metodos y las peticiones necesarias para programación inconsitencias
 * @author Nicolas Zuluaga
 * @version 1.0 06/10/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ProgramacionInconsitenciasController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<RespuestaDTO> respuestaRest;

    @Autowired
    private MetodosRest<PaInconsistenciaDTO> inconsistenciasRest;

    @Autowired
    private MetodosRest<ParametroGeneralDTO> parametroGeneralRest;

    @Autowired
    private MetodosRest<RespuestaReporteDTO> respuestaReporteRest;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidadRest;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private PermisosUsuarioUtil permisosUsuarioUtil;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    @Value("${ROL_AFS}")
    private String rolAdmin;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionRest;

    @Autowired
    private MetodosRest<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTORest;

    @Autowired
    private MetodosRest<PaAfsPlanAperturaDTO> paAfsPlanAperturaRest;

    /**
     * Implementación del metodo para programacion inconsistencias
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario
     *                                      para realizar la consulta
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle
     *                                      para realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/programacion-inconsistencias")
    public String programacionInconsistencias(Model model,
                                              @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                              @ModelAttribute("usuarioSesion") String usuarioSesion,
                                              @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                              @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                                              @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                              @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
                                              RedirectAttributes redirectAttributes) {


        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {
                String parametro = "";
                PddDTO pdd = new PddDTO();
                parametro = "";
                try {
                    parametro = mapper.writeValueAsString(pdd);
                } catch (JsonProcessingException e) {
                    e.printStackTrace();
                }

                GenericoDTO listaPDD = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_PA, NHSPDDConstantes.TIPO_CORE);


                ParametroGeneralDTO parametroGeneralAnioVigente = parametroGeneralRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                                .concat(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE),
                        new ParameterizedTypeReference<ParametroGeneralDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                UsuarioEntidadDTO usuario = new UsuarioEntidadDTO();
                usuario.setCodigoUsuarioBusqueda(usuarioSesion);
                String parametro2 = "";
                try {
                    parametro2 = mapper.writeValueAsString(usuario);
                } catch (JsonProcessingException e) {
                    e.printStackTrace();
                }
                GenericoDTO listaEntidades = listaGenerico.post(parametro2, new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOENTIDAD_FILTRADO,
                        NHSPDDConstantes.TIPO_CORE);

                //se valida ingreso a la opcion por fechas
                GenericoDTO paValidarIngresoDTO = new GenericoDTO();
                paValidarIngresoDTO.setRolusuario(respuestaAutenticacion.getCodigoRol());
                paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
                paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());

                PddDTO pddVigenteQuery = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                        new ParameterizedTypeReference<PddDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                paValidarIngresoDTO.setIdPlanDesarrollo(pddVigenteQuery.getIdPlanDesarrollo());

                String parametro3 = "";
                try {
                    parametro3 = mapper.writeValueAsString(paValidarIngresoDTO);
                } catch (JsonProcessingException e) {
                    e.printStackTrace();
                }

                GenericoDTO respuestaValidacion = listaGenerico.post(parametro3, new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_FECHA_INGRESO,
                        NHSPDDConstantes.TIPO_CORE);

                if (respuestaValidacion.getLstObjectsDTO() == null || respuestaValidacion.getLstObjectsDTO().isEmpty()) {
                    model.addAttribute("messagePermisosNew", "De acuerdo con la planificación del sistema para la opción, no se encuentra dentro del tiempo habilitado para el ingreso de información.");
                }

                PdlDTO pdlDTO = new PdlDTO();
                pdlDTO.setTamanioPagina(Integer.MAX_VALUE);
                pdlDTO.setPagina(0);
                try {
                    parametro = mapper.writeValueAsString(pdlDTO);
                } catch (JsonProcessingException e) {
                    e.printStackTrace();
                }
                GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_POR_FILTRO_PDL, NHSPDDConstantes.TIPO_CORE);

                model.addAttribute("listaPDD", listaPDD.getLstObjectsDTO());
                model.addAttribute("listaPdl", res.getLstObjectsDTO());
                model.addAttribute("anioVigente", parametroGeneralAnioVigente.getArgumento());
                model.addAttribute("listaPermiso", respuestaAutenticacion.getListaPermisos());

                List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
                model.addAttribute("entidadesInconsistencia", listaUsuarioEntidadDTO);
                model.addAttribute("rolUsuario", respuestaAutenticacion.getCodigoRol());

                boolean esAdmin = false;
                boolean esSdp = false;
                for (RolDetalle rolDetalle2 : rolDetalle) {
                    if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                        esAdmin = true;
                    }
                    if (rolDetalle2.getAuthority().contains(rolProfesional)) {
                        esSdp = true;
                    }
                }
                model.addAttribute("esAdmin", esAdmin);
                model.addAttribute("esSdp", esSdp);

                listaGenerico.agregarToken(tokenSesionSeguridad);
                PddDTO pddVigente = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_SALIENTE, new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
                PaInconsistenciaDTO peticion = new PaInconsistenciaDTO();
                peticion.setIdPlanDesarrollo(pddVigente.getIdPlanDesarrollo());
                peticion.setVigencia(new Long(parametroGeneralAnioVigente.getArgumento()));
                peticion.setMomento(1L);
                try {
                    String parametroIncon = mapper.writeValueAsString(peticion);
                    inconsistenciasRest.post(parametroIncon, new ParameterizedTypeReference<PaInconsistenciaDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_INCONSISTENCIAS_REGISTRAR_INCONSISTENCIAS, NHSPDDConstantes.TIPO_CORE);
                } catch (JsonProcessingException e) {
                    e.printStackTrace();
                }

                return "pa/programacion/programacion-inconsistencias/programcion-inconsistencias.html";
            }
        }

        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;


    }

    /**
     * Implementación del metodo para obtener proyecto registrado inconsistencias
     * @param idPlan                        Long que contiene el identificador del plan
     * @param codigoEntidad                 String que contiene el código de entidad
     * @param vigencia                      String que contiene la información de la vigencia
     * @param esPdl                         Boolean que dice si es pdl
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle
     *                                      para realizar la consulta
     * @param tipoPlanAccion                String que contiene la información del tipo de plan de acción
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtenerProyectoRegistradoInconsistencia/{idPlan}/{codigoEntidad}/{vigencia}/{esPdl}/{tipoPlanAccion}")
    @ResponseBody
    public GenericoDTO obtenerProyectoRegistradoInconsistencias(@PathVariable("idPlan") Long idPlan,
                                                                @PathVariable("codigoEntidad") String codigoEntidad,
                                                                @PathVariable("vigencia") Long vigencia,
                                                                @PathVariable("esPdl") Boolean esPdl,
                                                                @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                                                                @PathVariable("tipoPlanAccion") String tipoPlanAccion,
                                                                @ModelAttribute("usuarioSesion") String usuarioSesion,
                                                                @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion) {

        GenericoDTO res2 = new GenericoDTO();
        PaAfsPlanificacionDTO planificacionValida = new PaAfsPlanificacionDTO();
        String parametro = "";
        UsuarioEntidadDTO usuario = new UsuarioEntidadDTO();
        usuario.setCodigoUsuarioBusqueda(usuarioSesion);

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
        planificacionValida = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                NHSPDDConstantes.TIPO_CORE);
        if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
            PaAfsPlanValidacionDTO planValidacionDTO = paAfsPlanValidacionDTORest.get(
                    "/paafsplanvalidacion_obtener_pa_afs_plan_validacion_por_codigoentidad_y_id_planificacion/" + codigoEntidad + "/" + planificacionValida.getIdPlanificacion(),
                    new ParameterizedTypeReference<PaAfsPlanValidacionDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            res2.setRequiereValidar(planValidacionDTO.getRequiereValidar());
            res2.setAnioSistema(planificacionValida.getVigencia());
            res2.setAnioVigente(planificacionValida);
            res2.setPlanificacionActual(planificacionValida.getIdPlanificacion());
        } else {
            if (tipoPlanAccion.equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO)) {
                PaAfsPlanValidacionDTO planValidacionAnterior = paAfsPlanValidacionDTORest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanValidacionDTO>() {
                        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLAN_VALIDACION_ANTERIOR,
                        NHSPDDConstantes.TIPO_CORE);
                if (planValidacionAnterior != null && planValidacionAnterior.getIdValidacion() != null) {
                    res2.setIdPlanAperturaAnterior(planValidacionAnterior.getIdValidacion());
                    res2.setAnioSistema(planValidacionAnterior.getVigenciaPlanificacion());
                    res2.setAnioVigente(planValidacionAnterior);
                }
            }else{
                PaAfsPlanAperturaDTO planAperturaAnterior = paAfsPlanAperturaRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
                        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_ANTERIOR,
                        NHSPDDConstantes.TIPO_CORE);
                if (planAperturaAnterior != null && planAperturaAnterior.getIdApertura() != null) {
                    res2.setIdPlanAperturaAnterior(planAperturaAnterior.getIdApertura());
                    res2.setAnioSistema(planAperturaAnterior.getVigenciaPlanificacion());
                    res2.setAnioVigente(planAperturaAnterior);
                }
            }

            res2.setRequiereValidar(-1L);
        }


        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        proyecto.setCodigoEntidad(codigoEntidad);
        if (Boolean.TRUE.equals(esPdl)) {
            proyecto.setIdPlanLocal(idPlan);
        } else {
            proyecto.setIdPlanDesarrollo(idPlan);
        }
        if (vigencia.equals(0L)) {
            proyecto.setVigencia(res2.getAnioSistema());
        } else {
            proyecto.setVigencia(vigencia);
        }if(tipoPlanAccion.equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO)){
            proyecto.setEsSeguimiento(true);
        }

        EntidadDTO entidad = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codigoEntidad,
                new ParameterizedTypeReference<EntidadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        proyecto.setEntidadDelegar(entidad);
        proyecto.setUsuarioFiltroProyectos(usuarioSesion);
        proyecto.setIdPlanApertura(res2.getIdPlanAperturaAnterior());

        try {
            parametro = mapper.writeValueAsString(proyecto);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO res;
        if(res2.getIdPlanAperturaAnterior() == null){
            res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA,
                    NHSPDDConstantes.TIPO_CORE);
        }else{
            res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA_HISTORICO,
                    NHSPDDConstantes.TIPO_CORE);
        }
        boolean esSdp = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolProfesional)) {
                esSdp = true;
                break;
            }
        }

        if (vigencia.equals(0L)) {
            res.setRequiereValidar(res2.getRequiereValidar());
            res.setIdPlanAperturaAnterior(res2.getIdPlanAperturaAnterior());
            res.setAnioSistema(res2.getAnioSistema());
            res.setAnioVigente(res2.getAnioVigente());
            res.setPlanificacionActual(res2.getPlanificacionActual());
        } else {
            usuario = new UsuarioEntidadDTO();
            usuario.setCodigoUsuarioBusqueda(usuarioSesion);

            try {
                parametro = mapper.writeValueAsString(usuario);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            listaEntidades = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOENTIDAD_FILTRADO,
                    NHSPDDConstantes.TIPO_CORE);
            //se valida ingreso a la opcion por fechas
             paValidarIngresoDTO = new GenericoDTO();
            paValidarIngresoDTO.setRolusuario(respuestaAutenticacion.getCodigoRol());
            paValidarIngresoDTO.setTipoPlanAccion(tipoPlanAccion);
            paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());
            paValidarIngresoDTO.setCodigoEntidadFiltroPlanificacionValida(codigoEntidad);
            paValidarIngresoDTO.setVigenciaPlanificacionAnterior(vigencia);
            paValidarIngresoDTO.setIdPlanDesarrollo(idPlan);

            parametro2 = "";
            try {
                parametro2 = mapper.writeValueAsString(paValidarIngresoDTO);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            planificacionValida = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                    NHSPDDConstantes.TIPO_CORE);
            if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
                PaAfsPlanValidacionDTO planValidacionDTO = paAfsPlanValidacionDTORest.get(
                        "/paafsplanvalidacion_obtener_pa_afs_plan_validacion_por_codigoentidad_y_id_planificacion/" + codigoEntidad + "/" + planificacionValida.getIdPlanificacion(),
                        new ParameterizedTypeReference<PaAfsPlanValidacionDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                res.setRequiereValidar(planValidacionDTO.getRequiereValidar());
                res.setAnioSistema(planificacionValida.getVigencia());
                res.setAnioVigente(planificacionValida);
                res.setFechaReportePlanificacion(planValidacionDTO.getFechaPlanificacion());
                res.setPlanificacionActual(planificacionValida.getIdPlanificacion());
            } else {
                if (tipoPlanAccion.equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO)) {
                    PaAfsPlanValidacionDTO planValidacionAnterior = paAfsPlanValidacionDTORest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanValidacionDTO>() {
                            }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLAN_VALIDACION_ANTERIOR,
                            NHSPDDConstantes.TIPO_CORE);
                    if (planValidacionAnterior != null && planValidacionAnterior.getIdValidacion() != null) {
                        res.setIdPlanAperturaAnterior(planValidacionAnterior.getIdValidacion());
                        res.setAnioSistema(planValidacionAnterior.getVigenciaPlanificacion());
                        res.setAnioVigente(planValidacionAnterior);
                        res.setFechaReportePlanificacion(planValidacionAnterior.getFechaPlanificacion());
                    }
                }
                res.setRequiereValidar(-1L);
            }
        }
        if (!esSdp) {
            List<String> codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesModificarDatosPorUsuario(usuarioSesion);
            if (codigoEntidadModificarDatos == null || codigoEntidadModificarDatos.isEmpty()) {
                res.setTienePermisosModificarDatosEntidad(false);
            } else res.setTienePermisosModificarDatosEntidad(codigoEntidadModificarDatos.contains(codigoEntidad));

            if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
                res.setTieneGestionCrudHabilitada(permisosUsuarioUtil.validarTienePlanificacionGestionInformacionHabilitada(planificacionValida, codigoEntidad));
            }
        } else {
            res.setTienePermisosModificarDatosEntidad(true);
            res.setTieneGestionCrudHabilitada(true);
        }

        return res;
    }

    /**
     * Implementación del metodo para obtener todas las inconsitencias por identificador del tipo de proyecto y modulo
     * @param req                           peticion http del cliente
     * @param idPlanDesarrollo              Integer que contiene el identificador del plan de desarrollo
     * @param vigencia                      Integer que contiene la información de la vigencia
     * @param codigoEntidad                 String que contiene el código de entidad
     * @param modUbicacion                  String que contiene la información del mod ubicaciones
     * @param modCronograma                 String que contiene la información del mod cronograma
     * @param modIndicadores                String que contiene la información del mod indicadores
     * @param tipoIncosistencia             Integer que contiene la información del tipo de inconsistencia
     * @param tipoAlerta                    Integer que contiene la información del tipo de alerta
     * @param idProyInversion               Integer que contiene el identificador del proyecto de inversion
     * @param momento                       Integer que contiene la información del momento
     * @param esPdl                         Boolean que dice si es pdl
     * @param idPlanAperturaAnterior        Long que contiene el identificador del plan de apertura anterior
     * @return una respuesta HTTP con la informacion correspondiente
     */
    @SuppressWarnings({"rawtypes"})
    @GetMapping("/administrar-inconsistencias-tabla-inconsistencias-sp/{idPlanDesarrollo}/{vigencia}/{codigoEntidad}/{modUbicacion}/{modCronograma}/{modIndicadores}/{tipoIncosistencia}/{tipoAlerta}/{idProyInversion}/{momento}/{esPdl}/{idPlanAperturaAnterior}")
    public ResponseEntity obtenerTodasInconsitenciasPorIdProyTipoYModulo(
            HttpServletRequest req, @PathVariable("idPlanDesarrollo") Integer idPlanDesarrollo,
            @PathVariable("vigencia") Integer vigencia, @PathVariable("codigoEntidad") String codigoEntidad,
            @PathVariable("modUbicacion") String modUbicacion, @PathVariable("modCronograma") String modCronograma,
            @PathVariable("modIndicadores") String modIndicadores, @PathVariable("tipoIncosistencia") Integer tipoIncosistencia,
            @PathVariable("tipoAlerta") Integer tipoAlerta, @PathVariable("idProyInversion") Integer idProyInversion,
            @PathVariable("momento") Integer momento, @PathVariable("esPdl") Boolean esPdl,
            @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {


        String parametro = "";
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, "/paprogramacion/core_controller_paprogramacion_consultar_todos_pa_inconsistencia_por_filtro_sp/" + idPlanDesarrollo
                        + "/" + vigencia + "/" + codigoEntidad + "/" + modUbicacion + "/" + modCronograma + "/" + modIndicadores
                        + "/" + tipoIncosistencia + "/" + tipoAlerta + "/" + idProyInversion + "/" + momento + "/" + esPdl + "/" + idPlanAperturaAnterior,
                NHSPDDConstantes.TIPO_CORE);
        return ResponseEntity.ok(res.getLstObjectsDTO());

    }

    /**
     * Implementación del metodo para proyectos desactualizados ficha ebi entidad
     * @param codigoEntidad         String que contiene el código de entidad
     * @param idPlanDesarrollo      Integer que contiene el idetificador del plan de desarrollo
     * @param vigencia              String que contiene la información de la vigencia
     * @param esAlcaldia            Boolean que dice si es alcaldía
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información corresondiente
     */
    @GetMapping("/proyectos-desactualizados-ficha-ebi-entidad/{codigoEntidad}/{idPlanDesarrollo}/{vigencia}/{esAlcaldia}")
    @ResponseBody
    public GenericoDTO proyectosDesactualizadosFichaEbi(
            @PathVariable("codigoEntidad") String codigoEntidad, @PathVariable("idPlanDesarrollo") Integer idPlanDesarrollo,
            @PathVariable("vigencia") Long vigencia, @PathVariable("esAlcaldia") boolean esAlcaldia,
            @ModelAttribute("usuarioSesion") String usuarioSesion) {
        listaGenerico.agregarUsuario(usuarioSesion);
        return listaGenerico.get("/paprogramacion/core_controller_proyectos_desactualizados_ficha_ebi_entidad/" + codigoEntidad + "/" + idPlanDesarrollo + "/" + vigencia + "/" + esAlcaldia,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todas las inconsitencias por identificación del tipo de proyecto y modulo
     * @param draw                  int que sirve para ejecutar la consulta
     * @param start                 int que indica el numero de registro donde va a retornar la consulta
     * @param length                int cantidad de registos a retornar
     * @param req                   peticion http del cliente
     * @param stringModulo          String que contiene la información del módulo
     * @param stringTipo            String que contiene la información del tipo
     * @param idProyInvIncon        Long que contiene el identificador del proyecto de inversion
     * @return una respuesta HTTP con la informacion de la lista de las inconsitencias
     */
    @PostMapping("/administrar-inconsistencias-tabla-inconsistencias/{stringModulo}/{stringTipo}/{idProyInvIncon}")
    public ResponseEntity<DataTable<PaInconsistenciaDTO>> obtenerTodasInconsitenciasPorIdProyTipoYModulo(@RequestParam("draw") int draw,
                                                                                                         @RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req,
                                                                                                         @PathVariable("stringModulo") String stringModulo, @PathVariable("stringTipo") String stringTipo,
                                                                                                         @PathVariable("idProyInvIncon") Long idProyInvIncon) {

        PaInconsistenciaDTO paInconsistenciaDTO = new PaInconsistenciaDTO();
        if (!stringModulo.equals("") && !stringModulo.equals("8")) {
            paInconsistenciaDTO.setModulosConcatenados(setModuloConcatenadoFinales(stringModulo));
        }
        if (!stringTipo.equals("") && !stringTipo.equals("8")) {
            paInconsistenciaDTO.setTiposConcatenados(setTipoConcatenadoFinales(stringTipo));
        }
        paInconsistenciaDTO.setIdProyInversion(idProyInvIncon);
        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        String search6 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_6);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (search0.equals("")) {
            paInconsistenciaDTO.setModulo(null);
        } else {
            paInconsistenciaDTO.setModulo(search0);
        }
        if (search1.equals("")) {
            paInconsistenciaDTO.setSubModulo(null);
        } else {
            paInconsistenciaDTO.setSubModulo(search1);
        }
        if (search2.equals("")) {
            paInconsistenciaDTO.setTipo(null);
        } else {
            paInconsistenciaDTO.setTipo(Long.valueOf(search2));
        }
        if (search3.equals("")) {
            paInconsistenciaDTO.setBloqueante(null);
        } else {
            paInconsistenciaDTO.setBloqueante(Long.valueOf(search3));
        }
        if (search4.equals("")) {
            paInconsistenciaDTO.setConsecutivo(null);
        } else {
            paInconsistenciaDTO.setConsecutivo(Long.valueOf(search4));
        }
        if (search5.equals("")) {
            paInconsistenciaDTO.setDescripcion(null);
        } else {
            paInconsistenciaDTO.setDescripcion(search5);
        }
        if (search6.equals("")) {
            paInconsistenciaDTO.setStringLsEstadoInc(null);
        } else {
            paInconsistenciaDTO.setStringLsEstadoInc(search6);
        }

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            paInconsistenciaDTO.setTamanioPagina(Integer.MAX_VALUE);
            paInconsistenciaDTO.setPagina(0);
        } else {
            paInconsistenciaDTO.setTamanioPagina(length);
            paInconsistenciaDTO.setPagina(pageNo - 1);
        }

        paInconsistenciaDTO.setColumnaOrdenar(name);
        paInconsistenciaDTO.setTipoOrden(sortDir);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(paInconsistenciaDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            paInconsistenciaDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, PeriodosSeguimientoController.class);
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_PA_INCONSISTENCIA_POR_FILTRO,
                NHSPDDConstantes.TIPO_CORE);

        Pageable pageRequest = PageRequest.of(pageNo, length);
        TypeReference<List<PaInconsistenciaDTO>> typeReferencePaInconsistenciaDTO = new TypeReference<List<PaInconsistenciaDTO>>() {
        };
        Page<PaInconsistenciaDTO> responseData = new PageImpl<>(mapper.convertValue(res.getLstObjectsDTO(), typeReferencePaInconsistenciaDTO), pageRequest, res.getTotal());
        DataTable<PaInconsistenciaDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para añadir modulo concatenado finales
     * @param entrada       String que contiene la información de la entrada
     * @return objeto modulofinal con la información correspondiente
     */
    private String setModuloConcatenadoFinales(String entrada) {
        StringBuilder modulofinal = new StringBuilder();
        if (entrada.length() > 0) {
            for (int i = 0; i < entrada.length(); i++) {
                if (entrada.charAt(i) == '0') {
                    if (modulofinal.length() > 0) {
                        modulofinal.append(";" + NHSPDDConstantes.UBICACION_DE_LA_INVERSION_PA_INCONSISTENCIA);
                    } else {
                        modulofinal.append(NHSPDDConstantes.UBICACION_DE_LA_INVERSION_PA_INCONSISTENCIA);
                    }
                } else if (entrada.charAt(i) == '1') {
                    if (modulofinal.length() > 0) {
                        modulofinal.append(";" + NHSPDDConstantes.INDICADORES_PA_INCONSISTENCIA);
                    } else {
                        modulofinal.append(NHSPDDConstantes.INDICADORES_PA_INCONSISTENCIA);
                    }
                } else if (entrada.charAt(i) == '2') {
                    if (modulofinal.length() > 0) {
                        modulofinal.append(";" + NHSPDDConstantes.CRONOGRAMA_DE_TAREAS_PA_INCONSISTENCIA);
                    } else {
                        modulofinal.append(NHSPDDConstantes.CRONOGRAMA_DE_TAREAS_PA_INCONSISTENCIA);
                    }

                }
            }
        }
        return modulofinal.toString();
    }

    /**
     * Implementación del metodo para añadir tipo concatenado finales
     * @param entrada       String que contiene la información de la entrada
     * @return objeto tipofinal con la información correspondiente
     */
    private String setTipoConcatenadoFinales(String entrada) {
        StringBuilder tipofinal = new StringBuilder();
        if (entrada.length() > 0) {
            for (int i = 0; i < entrada.length(); i++) {
                if (entrada.charAt(i) == '0') {
                    if (tipofinal.length() > 0) {

                        tipofinal.append(";" + NHSPDDConstantes.INCONSISTENCIAS_PA_INCONSISTENCIA);
                    } else {
                        tipofinal.append("" + NHSPDDConstantes.INCONSISTENCIAS_PA_INCONSISTENCIA);
                    }
                } else if (entrada.charAt(i) == '1') {
                    if (tipofinal.length() > 0) {
                        tipofinal.append(";" + NHSPDDConstantes.ALERTAS_PA_INCONSISTENCIA);
                    } else {
                        tipofinal.append("" + NHSPDDConstantes.ALERTAS_PA_INCONSISTENCIA);
                    }
                }
            }
        }
        return tipofinal.toString();
    }

    /**
     * Implementación del metodo para validar inconsistencias alertas
     * @param idInconsistencia      String que contiene el identificador de la inconsistencia
     * @param idProyInv             Long que contiene el identificador del proyecto de inversion
     * @param tipoPlanAccion        String que contiene la información del tipo de plan de acción
     * @param rolUsuario            String que
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto respuestaRest con la información correspondiente
     */
    @GetMapping("/validarInconsistenciasAlertas/{idInconsistencia}/{idProyInv}/{tipoPlanAccion}/{rolUsuario}")
    @ResponseBody
    public RespuestaDTO validarInconsistenciasAlertas(@PathVariable("idInconsistencia") String idInconsistencia, @PathVariable("idProyInv") Long idProyInv, @PathVariable("tipoPlanAccion") String tipoPlanAccion,
                                                      @PathVariable("rolUsuario") String rolUsuario,
                                                      @ModelAttribute("usuarioSesion") String usuarioSesion) {
        respuestaRest.agregarUsuario(usuarioSesion);
        return respuestaRest.get("/paprogramacion/validar_inconsistencias_alertas/" + idInconsistencia + "/" + idProyInv + "/" + tipoPlanAccion + "/" + rolUsuario,
                new ParameterizedTypeReference<RespuestaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para sp consulta fecha reporte
     * @param vigencia                      Long que contiene la información de la vigencia
     * @param idPlanDesarrollo              Long que contiene el identificador del plan de desarrollo
     * @param codigoEntidad                 String que contiene el codigo de Entidad
     * @param momento                       Integer que contiene la información del momento
     * @param tipoPlanAccion                String que contiene la información del tipo de plan de acción
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/sp_consulta_fecha_reporte/{vigencia}/{idPlanDesarrollo}/{codigoEntidad}/{momento}/{tipoPlanAccion}")
    @ResponseBody
    public GenericoDTO spConsultaFechaReporte(@PathVariable("vigencia") Long vigencia, @PathVariable("idPlanDesarrollo") Long idPlanDesarrollo, @PathVariable("codigoEntidad") String codigoEntidad,
                                              @PathVariable("momento") Integer momento,
                                              @PathVariable("tipoPlanAccion") String tipoPlanAccion,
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
        GenericoDTO res = new GenericoDTO();
        PaAfsPlanificacionDTO planificacionValida = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                NHSPDDConstantes.TIPO_CORE);

        if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
            res.setTieneGestionCrudHabilitada(permisosUsuarioUtil.validarTienePlanificacionGestionInformacionHabilitada(planificacionValida, codigoEntidad));
            res.setMsgRespuesta(planificacionValida.getFechaFormatInconsistencias());
        } else {
            PaAfsPlanAperturaDTO planAperturaAnterior = paAfsPlanAperturaRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_ANTERIOR,
                    NHSPDDConstantes.TIPO_CORE);
            if (planAperturaAnterior != null && planAperturaAnterior.getIdApertura() != null) {
                res.setIdPlanAperturaAnterior(planAperturaAnterior.getIdApertura());
                res.setMsgRespuesta(planAperturaAnterior.getFechaFormatInconsistencias());
            } else {
                res.setIdPlanAperturaAnterior(-1L);
            }
            res.setFechaReportePlanificacion(NHSPDDConstantes.VALUE_SIN_DATOS);
        }
        List<String> codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesModificarDatosPorUsuario(usuarioSesion);
        if (codigoEntidadModificarDatos == null || codigoEntidadModificarDatos.isEmpty()) {
            res.setTienePermisosModificarDatosEntidad(false);
        } else res.setTienePermisosModificarDatosEntidad(codigoEntidadModificarDatos.contains(codigoEntidad));
        return res;
    }

    /**
     * Implementación del metodo para solicitar cierre inconsistencias pa
     * @param peticion          objeto PaInconsistenciaDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto inconsistenciasRest con la información correspondiente
     */
    @PostMapping("/solicitarCierreInconsistenciasPa")
    @ResponseBody
    public PaInconsistenciaDTO solcitarCierreInconsistencias(PaInconsistenciaDTO peticion,
                                                             @ModelAttribute("usuarioSesion") String usuarioSesion) {
        inconsistenciasRest.agregarUsuario(usuarioSesion);
        return inconsistenciasRest.put(peticion, PaInconsistenciaDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_MODIFICAR_JUSTIFICACION_INCOSISTENCIA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para generacion reportes general
     * @param peticion      objeto PaInconsistenciaDTO
     * @return objeto respuestaReporteRest con la información correspondiente
     */
    @PostMapping("/generacion-reportes-general")
    @ResponseBody
    public RespuestaReporteDTO controllerGeneracionReportesGeneral(PaInconsistenciaDTO peticion) {

        RespuestaApiDTO<EntidadSeguridadDTO> enti = entidadRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + peticion.getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
        }, NHSPDDConstantes.TIPO_SEGURIDAD);

        peticion.setNombreEntidadLocalidad(enti.getObjetos().get(0).getNombre());
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
        }
        return respuestaReporteRest.post(parametro, new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_INCONSISTENCIAS,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para actualizar inconsistencias sp
     * @param peticion          objeto PaInconsistenciaDTO con la información correspondiente
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto respuestaReporteRest con la información correspondiente
     */
    @PostMapping("/actualizaInconsistenciasSP")
    @ResponseBody
    public RespuestaReporteDTO actualizaInconsistencias(PaInconsistenciaDTO peticion,
                                                        @ModelAttribute("usuarioSesion") String usuarioSesion) {

        RespuestaApiDTO<EntidadSeguridadDTO> enti = entidadRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + peticion.getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
        }, NHSPDDConstantes.TIPO_SEGURIDAD);

        peticion.setNombreEntidadLocalidad(enti.getObjetos().get(0).getNombre());
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
        }
        respuestaReporteRest.agregarUsuario(usuarioSesion);

        return respuestaReporteRest.post(parametro, new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, "/paprogramacion/actualizaInconsistenciasSP",
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar programacion inconsistencias
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/programacioninconsistenciascontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
