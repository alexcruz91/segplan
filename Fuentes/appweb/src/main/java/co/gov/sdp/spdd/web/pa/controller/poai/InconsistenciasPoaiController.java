package co.gov.sdp.spdd.web.pa.controller.poai;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaPOAIInconsistenciaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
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

import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para inconsistencias poai
 * @author Nicolas Zuluaga
 * @version 1.0 18/01/2021
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class InconsistenciasPoaiController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    private MetodosRest<RespuestaDTO> listaRespuesta;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionRest;

    @Autowired
    private MetodosRest<PaAfsPlanAperturaDTO> paAfsPlanAperturaRest;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    @Value("${CODIGO_INTERNO}")
    private String codInterno;

    /**
     * Implementación del metodo para poai inconsistencias
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario
     *                                      para realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @return vista pa/poai/inconsistencias/inconsistencias-poai.html
     */
    @GetMapping("/poai-inconsistencias")
    public String poaiInconsistencias(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                      @ModelAttribute("usuarioSesion") String usuarioSesion,
                                      @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                      @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                      @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion,
                                      @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {

        PddDTO listaPDD = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsClasificacionAl = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        PaAfsPlanificacionDTO peticion = new PaAfsPlanificacionDTO();
        peticion.setIdPlanDesarrollo(listaPDD.getIdPlanDesarrollo());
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
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PA_AFS_PLANIFICACION_POAI",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        peticion.setIdLsProceso(reglaNegocioTipoProcesoProgramacion.getValor());

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionCronogramaTareasController.class);
        }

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
        paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI);
        paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());

        PddDTO pddVigente = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        paValidarIngresoDTO.setIdPlanDesarrollo(pddVigente.getIdPlanDesarrollo());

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
        PaAfsPlanificacionDTO planificacionValida = paAfsPlanificacionRest.post(parametro3, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                NHSPDDConstantes.TIPO_CORE);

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
        GenericoDTO listaPDD2 = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_PA, NHSPDDConstantes.TIPO_CORE);


        model.addAttribute("listaPDD", listaPDD2.getLstObjectsDTO());
        model.addAttribute("listaPdl", res.getLstObjectsDTO());
        model.addAttribute("anioVigente", planificacionValida);
        ParametroGeneralDTO anioVigente = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                        + NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("anioSistema", planificacionValida.getVigencia());
        model.addAttribute("anioSistemaParametro", anioVigente.getArgumento());
        model.addAttribute("entidadesInconsistencia", respuestaValidacion.getLstObjectsDTO());
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        model.addAttribute("entidadesInconsistencia", listaUsuarioEntidadDTO);

        return "/pa/poai/inconsistencias/inconsistencias-poai.html";
    }

    /**
     * Implementación del metodo para obtener filtrados inconsistencias poai
     * @param peticion      objeto PaPOAIInconsistenciaDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtenerFiltradosInconsistenciasPoai")
    @ResponseBody
    public GenericoDTO obtenerFiltradosInconsistenciasPoai(PaPOAIInconsistenciaDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_TODOS_PAPOAIINCONSISTENCIAS_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener proyectos inconsistencias poai
     * @param peticion                      objeto PaProyInvAsociadoDTO
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @return objeto res2 con la información correspondiente
     */
    @PostMapping("/obtenerProyectosInconsistenciasPoai")
    @ResponseBody
    public GenericoDTO obtenerProyectosInconsistenciasPoai(
            PaProyInvAsociadoDTO peticion, @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion) {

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
        if(peticion.getEsPdl()){
            paValidarIngresoDTO.setIdPlanLocal(peticion.getIdPlanDesarrollo());
        }else{
            paValidarIngresoDTO.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        }
        paValidarIngresoDTO.setRolusuario(respuestaAutenticacion.getCodigoRol());
        paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI);
        paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());
        paValidarIngresoDTO.setCodigoEntidadFiltroPlanificacionValida(peticion.getCodigoEntidad());
        paValidarIngresoDTO.setVigenciaPlanificacionAnterior(peticion.getVigencia());

        parametro2 = "";
        try {
            parametro2 = mapper.writeValueAsString(paValidarIngresoDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO res = new GenericoDTO();

        PaAfsPlanificacionDTO planificacionValida = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                NHSPDDConstantes.TIPO_CORE);

        if (planificacionValida == null || planificacionValida.getIdPlanificacion() == null) {
            PaAfsPlanAperturaDTO planAperturaAnterior = paAfsPlanAperturaRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_ANTERIOR,
                    NHSPDDConstantes.TIPO_CORE);
            if (planAperturaAnterior != null && planAperturaAnterior.getIdApertura() != null) {
                res.setIdPlanAperturaAnterior(planAperturaAnterior.getIdApertura());
                res.setEstadoPlanAperturaAnterior(planAperturaAnterior.getEstado());
                res.setVigenciaPlanificacionAnterior(planAperturaAnterior.getVigenciaPlanificacion());
                res.setFechaReportePlanificacion(planAperturaAnterior.getFechaFormatInconsistencias());
            }
        }

        //Determina si es historico o no
        peticion.setIdPlanApertura(res.getIdPlanAperturaAnterior());
        peticion.setVigencia(peticion.getVigencia() - 1L);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        GenericoDTO res2 = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA_OPCION_TODAS_ENTIDADES,
                NHSPDDConstantes.TIPO_CORE);
        res2.setIdPlanAperturaAnterior(res.getIdPlanAperturaAnterior());
        res2.setVigenciaPlanificacionAnterior(res.getVigenciaPlanificacionAnterior());
        res2.setFechaReportePlanificacion(res.getFechaReportePlanificacion());
        res2.setEstadoPlanAperturaAnterior(res.getEstadoPlanAperturaAnterior());
        return res2;
    }

    /**
     * Implementación del metodo para proyectos desactualizados ficha ebi poai
     * @param peticion          objeto PaProyInvAsociadoDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/proyectos-desactualizados-ficha-ebi-poai")
    @ResponseBody
    public GenericoDTO proyectosDesactualizadosFichaEbiPoai(
            PaProyInvAsociadoDTO peticion, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        listaGenerico.agregarUsuario(usuarioSesion);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_PROYECTOS_DESACTUALIZADOS_FICHA_EBI,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar inconsistencias poai
     * @param peticion      objeto PaPOAIInconsistenciaDTO
     * @return objeto obtenerFiltradosInconsistenciasPoai con la información correspondiente
     */
    @PostMapping("/consultarInconsistenciasPoai")
    @ResponseBody
    public GenericoDTO consultarInconsistenciasPoai(PaPOAIInconsistenciaDTO peticion) {

        return obtenerFiltradosInconsistenciasPoai(peticion);
    }

    /**
     * Implementación del metodo para consultar todas las inconsistencias poai
     * @param peticion      objeto PaPOAIInconsistenciaDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/consultarTodasInconsistenciasPoai")
    @ResponseBody
    public GenericoDTO consultarTodasInconsistenciasPoai(PaPOAIInconsistenciaDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_TODOS_PAPOAIINCONSISTENCIAS_FILTRADO_OPCION_TODOS_PROYECTOS,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para generar inconsistencias poai
     * @param peticion      objeto PaPOAIInconsistenciaDTO
     * @return objeto listaRespuesta con la información correspondiente
     */
    @PostMapping("/generarInconsistencias")
    @ResponseBody
    public RespuestaDTO generarInconsistenciasPoai(PaPOAIInconsistenciaDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return listaRespuesta.post(parametro, new ParameterizedTypeReference<RespuestaDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_GENERAR_INCONSISTENCIAS,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar inconsistencias poai
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/inconsistenciaspoaicontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}

