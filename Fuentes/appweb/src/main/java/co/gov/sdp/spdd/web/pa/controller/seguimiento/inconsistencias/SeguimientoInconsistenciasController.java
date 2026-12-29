package co.gov.sdp.spdd.web.pa.controller.seguimiento.inconsistencias;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaInconsistenciaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.administracion.lista.compuesta.ComponenteGastoController;
import co.gov.sdp.spdd.web.util.EntidadesPAUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para seguimiento inconsistencias
 * @author Nicolas Zuluaga
 * @version 1.0 04/02/2021
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class SeguimientoInconsistenciasController {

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
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionRest;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    @Autowired
    private MetodosRest<PdlDTO> restPdlDTO;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private MetodosRest<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTORest;

    @Value("${CODIGO_INTERNO}")
    private String codInterno;

    @Value("${ROL_AFS}")
    private String rolAdmin;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Value("${ROL_JEFE}")
    private String rolJefePlan;

    /**
     * Implementación del metodo para el seguimiento de inconsistencias
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @return vista pa/seguimiento/seguimiento-inconsistencias/seguimiento-inconsistencias.html
     * @throws JsonProcessingException      excepción al momento de que se invalide el JSON enviado
     */
    @GetMapping("/seguimiento-inconsistencias")
    public String programacionInconsistencias(Model model,
                                              @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                              @ModelAttribute("usuarioSesion") String usuarioSesion,
                                              @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                                              @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                              @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                              @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion) throws JsonProcessingException {
        String parametro = "";
        PddDTO pdd = new PddDTO();
        parametro = mapper.writeValueAsString(pdd);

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

        boolean esAlcaldia = false;
        if (enti.getIdLsClasificacion().equals(clasificacionAL.getValor())) {
            PdlDTO pdl = restPdlDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL_VIGENTE + enti.getCodigoEntidad(),
                    new ParameterizedTypeReference<PdlDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            model.addAttribute("pdl", pdl);
            esAlcaldia = true;
        } else {
            PddDTO listaPDD = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                    new ParameterizedTypeReference<PddDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            model.addAttribute("pdd", listaPDD);
        }
        model.addAttribute("esAlcaldia", esAlcaldia);

        GenericoDTO listaPDD = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_PA, NHSPDDConstantes.TIPO_CORE);

        UsuarioEntidadDTO usuario = new UsuarioEntidadDTO();
        usuario.setCodigoUsuarioBusqueda(usuarioSesion);
        String parametro2 = mapper.writeValueAsString(usuario);
        GenericoDTO listaEntidades = listaGenerico.post(parametro2, new ParameterizedTypeReference<GenericoDTO>() {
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

        String parametro3 = mapper.writeValueAsString(paValidarIngresoDTO);

        GenericoDTO respuestaValidacion = listaGenerico.post(parametro3, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_FECHA_INGRESO,
                NHSPDDConstantes.TIPO_CORE);

        PaAfsPlanificacionDTO planificacionValida = null;

        if (respuestaValidacion.getLstObjectsDTO() == null || respuestaValidacion.getLstObjectsDTO().isEmpty()) {
            model.addAttribute("messagePermisosNew", "De acuerdo con la planificación del sistema para la opción, no se encuentra dentro del tiempo habilitado para el ingreso de información.");
        } else {
            planificacionValida = paAfsPlanificacionRest.post(parametro3, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                    NHSPDDConstantes.TIPO_CORE);
        }

        boolean esAdmin = rolDetalle.stream().anyMatch(p-> p.getAuthority().contains(rolAdmin));
        model.addAttribute("esAdmin", esAdmin);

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
        model.addAttribute("listaPdl", res.getLstObjectsDTO());
        model.addAttribute("listaPDD", listaPDD.getLstObjectsDTO());
        model.addAttribute("listaPermiso", respuestaAutenticacion.getListaPermisos());
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        model.addAttribute("entidadesInconsistencia", listaUsuarioEntidadDTO);
        model.addAttribute("rolusuario", respuestaAutenticacion.getCodigoRol());

        boolean esSdp = false;
        boolean esJefe = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolProfesional)) {
                esSdp = true;
            }
            if (rolDetalle2.getAuthority().contains(rolJefePlan)) {
                esJefe = true;
            }
        }
        model.addAttribute("esSdp", esSdp);
        model.addAttribute("esJefe", esJefe);

        listaGenerico.agregarToken(tokenSesionSeguridad);
        PaInconsistenciaDTO peticion = new PaInconsistenciaDTO();
        if (planificacionValida != null) {
            peticion.setIdPlanificacion(planificacionValida.getIdPlanificacion());
        }
        return "pa/seguimiento/seguimiento-inconsistencias/seguimiento-inconsistencias.html";
    }

    /**
     * Implementación del metodo para obtener todas las inconsitencias de seguimiento por
     * identificador del proyecto tipo y modulo
     * @param req                           Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param idPlanDesarrollo              Integer que contiene el identificador del plan de desarrollo
     * @param vigencia                      Intenger que contiene la información de la vigencia
     * @param codigoEntidad                 String que contiene el codigo de entidad
     * @param modUbicacion                  String que contiene la información de mod ubicacion
     * @param modCronograma                 String que contiene la información de mod cronograma
     * @param modIndicadores                String que contiene la información de mod indicadores
     * @param tipoIncosistencia             Integer que contiene la información del tipo de inconsistencia
     * @param tipoAlerta                    Integer que contiene la información del tipo de alerta
     * @param idProyInversion               Long que contiene el identificador del proyecto de inversion
     * @param esPdl                         Boolean que dice si es pdl
     * @param idPlanValidacionAnterior      Long que contiene el identificador del plan de validación anterior
     * @return una respuesta HTTP con la informacion correspondiente
     */
    @GetMapping("/administrar-inconsistencias-tabla-inconsistencias-seguimiento/{idPlanDesarrollo}/{vigencia}/{codigoEntidad}/{modUbicacion}/{modCronograma}/{modIndicadores}/{tipoIncosistencia}/{tipoAlerta}/{idProyInversion}/{esPdl}/{idPlanValidacionAnterior}")
    public ResponseEntity<List<Object>> obtenerTodasInconsitenciasSeguimientoPorIdProyTipoYModulo(HttpServletRequest req,
                                                                                                  @PathVariable("idPlanDesarrollo") Integer idPlanDesarrollo,
                                                                                                  @PathVariable("vigencia") Integer vigencia,
                                                                                                  @PathVariable("codigoEntidad") String codigoEntidad,
                                                                                                  @PathVariable("modUbicacion") String modUbicacion,
                                                                                                  @PathVariable("modCronograma") String modCronograma,
                                                                                                  @PathVariable("modIndicadores") String modIndicadores,
                                                                                                  @PathVariable("tipoIncosistencia") Integer tipoIncosistencia,
                                                                                                  @PathVariable("tipoAlerta") Integer tipoAlerta,
                                                                                                  @PathVariable("idProyInversion") Integer idProyInversion,
                                                                                                  @PathVariable("esPdl") Boolean esPdl,
                                                                                                  @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {


        GenericoDTO res = listaGenerico.get("/paseguimiento/core_controller_paseguimiento_consultar_todos_pa_inconsistencia_por_filtro_sp/" + idPlanDesarrollo + "/" + vigencia + "/" + codigoEntidad + "/" + modUbicacion + "/" + modCronograma + "/" + modIndicadores + "/" + tipoIncosistencia + "/" + tipoAlerta + "/" + idProyInversion + "/" + esPdl + "/" + idPlanValidacionAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        return ResponseEntity.ok(res.getLstObjectsDTO());

    }

    /**
     * Implementación del metodo para actualizar inconsistencias
     * @param peticion          objeto PaInconsistenciaDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto respuestaReporteRest con la información correspondiente
     */
    @PostMapping("/actualizaInconsistenciasSeguimeintoSP")
    @ResponseBody
    public RespuestaReporteDTO actualizaInconsistencias(PaInconsistenciaDTO peticion,
                                                        @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        peticion.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
        }
        respuestaReporteRest.agregarUsuario(usuarioSesion);

        return respuestaReporteRest.post(parametro, new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, "/paseguimiento/actualizaInconsistenciasSeguimientoSP",
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para solicitar validacion seguimiento
     * @param peticion      objeto PaInconsistenciaDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/solicitarValidacionInconsistencias")
    @ResponseBody
    public GenericoDTO solicitarValidacionSeguimiento(PaInconsistenciaDTO peticion) {
        String parametro = "";
        peticion.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, "/paseguimiento/solicitarValidacionSeguimiento",
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar plan validacion require verificar
     * @param peticion      objeto PaInconsistenciaDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/consultarRequireValidar")
    @ResponseBody
    public GenericoDTO consultarPlanValidacionRequireVerificar(PaInconsistenciaDTO peticion) {
        String parametro = "";
        peticion.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_CONSULTAR_PENDIENTES_VALIDACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para validar seguimiento sdp
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param peticion          objeto PaInconsistenciaDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/validarSeguimientoSDP")
    @ResponseBody
    public GenericoDTO validarSeguimientoSDP(
            @ModelAttribute("usuarioSesion") String usuarioSesion,
            PaInconsistenciaDTO peticion) {

        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        proyecto.setCodigoEntidad(peticion.getCodigoEntidad());
        if (Boolean.TRUE.equals(peticion.getEsPdl())) {
            proyecto.setIdPlanLocal(peticion.getIdPlanDesarrollo());
        } else {
            proyecto.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        }
        proyecto.setVigencia(peticion.getVigencia());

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
        peticion.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_VALIDAR_SEGUIMIENTO,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para limpiar seguimiento inconsistencias
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/seguimientoinconsistenciascleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
