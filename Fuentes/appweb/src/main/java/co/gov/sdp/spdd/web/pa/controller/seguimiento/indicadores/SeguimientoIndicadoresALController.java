package co.gov.sdp.spdd.web.pa.controller.seguimiento.indicadores;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMrPdlDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl.JustificacionesController;
import co.gov.sdp.spdd.web.pa.controller.programacion.indicadores.ProgramacionIndicadoresController;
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
 * Clase que maneja los metodos y las peticiones necesarias para Seguimiento Indicadores AL
 * @author Nicolas Zuluaga
 * @version 1.0 08/01/2021
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class SeguimientoIndicadoresALController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<RespuestaDTO> respuestaDTO;

    @Autowired
    private MetodosRest<EntidadDTO> restEntidadDTO;

    @Autowired
    private MetodosRest<PddMrPdlDTO> restPddMrPdlDTO;

    @Autowired
    private MetodosRest<PdlDTO> restPdlDTO;

    @Autowired
    MetodosRest<PaIndicadorAnualizaDTO> restPaIndicadorAnualiza;

    @Autowired
    MetodosRest<PaIndicadorDTO> restPaIndicador;


    @Autowired
    MetodosRest<PaIndSeguimientoDTO> paIndSeguimientoDTOMetodosRest;


    @Autowired
    MetodosRest<PddMetaProductoDTO> restPddMetaProductoDTO;

    @Autowired
    MetodosRest<PddMetaResultadoDTO> restPddMetaResultadoDTO;


    @Autowired
    MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionDTOMetodosRest;

    @Autowired
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    private MetodosRest<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTORest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    MetodosRest<PddDTO> pddRest;

    @Value("${ROL_AFS}")
    private String rolAfs;

    @Value("${CODIGO_INTERNO}")
    private String codigoInterno;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private PermisosUsuarioUtil permisosUsuarioUtil;

    /**
     * Implementación del metodo para consultar seguimiento indicadores
     * @param model                         modelo necesario para la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle para
     *                                     realizar la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios
     *                                      para la consulta
     * @return vista según corresponda
     */
    @GetMapping("/seguimiento-indicadores-al")
    public String consultarSeguimientoIndicadores(Model model, @ModelAttribute("usuarioSesion") String usuarioSesion,
                                                  @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                                  @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                                  @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                                  @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion,
                                                  @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle, HttpServletRequest request,
                                                  RedirectAttributes redirectAttributes) {

        PddDTO pdd = new PddDTO();
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pdd);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        GenericoDTO allPDD = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_PA, NHSPDDConstantes.TIPO_CORE);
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

        ReglaNegocioLsDTO pdlEstadoVigente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDL_ESTADO_VIGENTE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("pdlEstadoVigente", pdlEstadoVigente.getValor());
        model.addAttribute("entidades", listaEntidades.getLstObjectsDTO());
        model.addAttribute("allPdds", allPDD.getLstObjectsDTO());

        ReglaNegocioLsDTO tipologiaSuma = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "MP_ENT_ANUAL_SUMA",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("tipologiaSuma", tipologiaSuma.getValor());


        ReglaNegocioLsDTO tipologiaCreciente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "MP_ENT_ANUAL_CRECI",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("tipologiaCreciente", tipologiaCreciente.getValor());

        ReglaNegocioLsDTO reglaEstadoFinalizadoCumplimiento = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_INDICADOR_ESTADO_PA_FINALIZADO_CUMPLIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("idEstadoFinalizadoCumplimiento", reglaEstadoFinalizadoCumplimiento.getValor());


        ReglaNegocioLsDTO tipologiaDecreciente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "MP_ENT_ANUAL_DECRE",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("tipologiaDecreciente", tipologiaDecreciente.getValor());


        ReglaNegocioLsDTO tipologiaConstante = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "MP_ENT_ANUAL_CONST",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("tipologiaConstante", tipologiaConstante.getValor());


        GenericoDTO tipoDeAnualizacion = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPO_ANUALIZACION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("tipoDeAnualizacion", tipoDeAnualizacion.getLstObjectsDTO());

        GenericoDTO estadosIndicadorPA = listaGenerico.get(
                "/administracion_lista_simple/obtener_argumento/estadosIndicadorPA",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("estadosIndicadorPA", estadosIndicadorPA.getLstObjectsDTO());

        EntidadDTO enti;
        boolean esAFS = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAfs)) {
                esAFS = true;
            }
        }
        model.addAttribute("esAFS", esAFS);

        GenericoDTO tipoDeAgregacion = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_AGREGACION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("tipoDeAgregacion", tipoDeAgregacion.getLstObjectsDTO());


        ReglaNegocioLsDTO clasificacionAL = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ParametroGeneralDTO anioVigente = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                        + NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("anioSistemaParametro", anioVigente.getArgumento());

        if (NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION.equals(codigoEntidadUsuario)) {
            enti = restEntidadDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codigoInterno,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        } else {
            enti = restEntidadDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }
        if (enti.getIdLsClasificacion().equals(clasificacionAL.getValor())) {

            PdlDTO pdl = restPdlDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL_VIGENTE + enti.getCodigoEntidad(),
                    new ParameterizedTypeReference<PdlDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            model.addAttribute("pdl", pdl);

            return "pa/seguimiento/seguimiento-indicadores/seguimiento-indicadores-AL.html";
        }


        return "/pa/seguimiento/seguimiento-indicadores/seguimiento-indicadores.html";
    }

    /**
     * Metodo que sirve para modificar el indicador
     * @param peticion      objeto PaIndicadorDTO
     * @return objeto restPaIndicador con la información correspondiente
     */
    @PostMapping("/modificar_pa_indicador_seguimiento_alcaldia")
    @ResponseBody
    public PaIndicadorDTO modificarPaIndicador(PaIndicadorDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return restPaIndicador.post(parametro, new ParameterizedTypeReference<PaIndicadorDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_SEGUIMIENTO_MODIFICAR_PA_INDICADOR, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que sirve para obtener todos los indocadores Anualiza por filtros
     * @param idPaIndicador                 Long que contiene el identificador de pa indicador
     * @param vigencia                      Long que contiene la información de la vigencia
     * @param idPlanValidacionAnterior      Long que contiene el identificador del plan de validacion anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_todos_pa_indicador_anualiza_por_id_pa_indicador_seguimiento_alcaldia/{id}/{vigencia}/{idPlanValidacionAnterior}")
    @ResponseBody
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(
            @PathVariable("id") Long idPaIndicador, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        return listaGenerico.get(
                "/seguimiento/obtener_todos_pa_indicador_anualiza_por_id_pa_indicador_alcaldia/" + idPaIndicador + "/" + vigencia + "/" + idPlanValidacionAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que sirve para obtener los PAIndicador por id
     * @param idPaIndicador     Long que contiene el identificador de pa indicador
     * @return objeto restPaIndicador con la información correspondiente
     */
    @GetMapping("/obtener_pa_indicador_por_id_pa_indicador_seguimiento_alcaldia/{id}")
    @ResponseBody
    public PaIndicadorDTO obtenerPaIndicadorPorId(@PathVariable("id") Long idPaIndicador) {
        return restPaIndicador.get("/seguimiento/obtener_pa_indicador_por_id/" + idPaIndicador,
                new ParameterizedTypeReference<PaIndicadorDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que sirve para obtener todos los PddMpIndicadorEntidadToPaIndicador
     * @param peticion          objeto PaIndicadorDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto respuestaDTO con la información correspondiente
     */
    @PostMapping("/copiar_todos_pdd_mp_indicador_entidad_to_pa_indicador_seguimiento_alcaldia")
    @ResponseBody
    public RespuestaDTO copiarTodosPddMpIndicadorEntidadToPaIndicador(PaIndicadorDTO peticion,
                                                                      @ModelAttribute("usuarioSesion") String usuarioSesion) {
        peticion.setCodigoUsuario(usuarioSesion);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionIndicadoresController.class);
        }
        return respuestaDTO.post(parametro, new ParameterizedTypeReference<RespuestaDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_COPIAR_PDD_INDICADOR_A_PAINDICADOR,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que sirve para obtener los Indicadores del plan de desarrollo
     * @param peticion                      objeto PaIndicadorDTO
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @return objeto res con la información correspondiente
     */
    @PostMapping("/consultar_indicador_se_alcaldia")
    @ResponseBody
    public GenericoDTO obtenerIndicadorPDD(PaIndicadorDTO peticion,
                                           @ModelAttribute("usuarioSesion") String usuarioSesion,
                                           @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion) {
        PdlDTO pdlDTO = restPdlDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL + peticion.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<PdlDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        peticion.setIdPlanDesarrollo(pdlDTO.getIdPlanDesarrollo());
        String parametro = "";

        boolean tienePermisosModificarDatosEntidad;

        List<String> codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesModificarDatosPorUsuario(usuarioSesion);
        if (codigoEntidadModificarDatos == null || codigoEntidadModificarDatos.isEmpty()) {
            tienePermisosModificarDatosEntidad = false;
        } else{
            tienePermisosModificarDatosEntidad = codigoEntidadModificarDatos.contains(peticion.getCodigoEntidad());
        }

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
        paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
        paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());
        paValidarIngresoDTO.setCodigoEntidadFiltroPlanificacionValida(peticion.getCodigoEntidad());
        paValidarIngresoDTO.setVigenciaPlanificacionAnterior(peticion.getVigencia());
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

        PaAfsPlanificacionDTO planificacionValida = paAfsPlanificacionDTOMetodosRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                NHSPDDConstantes.TIPO_CORE);

        boolean tieneGestionCrudHabilitada = false;
        Long idVersionValidacionPlanificacion = null;
        Long idPlanAperturaAnterior = null;

        if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
            tieneGestionCrudHabilitada = permisosUsuarioUtil.validarTienePlanificacionGestionInformacionHabilitada(planificacionValida, peticion.getCodigoEntidad());
            idVersionValidacionPlanificacion = planificacionValida.getIdVersionValidacion();
        } else {
            PaAfsPlanValidacionDTO planValidacionAnterior = paAfsPlanValidacionDTORest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanValidacionDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLAN_VALIDACION_ANTERIOR,
                    NHSPDDConstantes.TIPO_CORE);
            if (planValidacionAnterior != null && planValidacionAnterior.getIdValidacion() != null) {
                idPlanAperturaAnterior = planValidacionAnterior.getIdValidacion();
                idVersionValidacionPlanificacion = planValidacionAnterior.getIdValidacion();
            } else {
                idPlanAperturaAnterior = -1L;
            }
        }

        peticion.setIdPlanAperturaAnterior(idPlanAperturaAnterior);

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionIndicadoresController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_MP_INDICADOR_SEGUIMIENTO,
                NHSPDDConstantes.TIPO_CORE);
        res.setTienePermisosModificarDatosEntidad(tienePermisosModificarDatosEntidad);
        res.setTieneGestionCrudHabilitada(tieneGestionCrudHabilitada);
        res.setIdVersionValidacionPlanificacion(idVersionValidacionPlanificacion);
        res.setIdPlanAperturaAnterior(idPlanAperturaAnterior);

        return res;
    }

    /**
     * Metodo que sirve para obtener el plan de desarollo con el cierre de versiones
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return objeto restPdlDTO con la información correspondiente
     */
    @GetMapping("/obtener_info_pdd_cierre_versiones_indicadores_alcaldia/{id}")
    @ResponseBody
    public PdlDTO obtenerInfoPddCierreVersiones(@PathVariable("id") Long idPlanDesarrollo) {

        return restPdlDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL + idPlanDesarrollo,
                new ParameterizedTypeReference<PdlDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }


    /**
     * Método que permite consulta los rangos y sus respectivos logos
     * @param idPdd     Long que contiene el identificador del pdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarRangosPddIndicadores_alcaldia/{idPdd}")
    @ResponseBody
    public GenericoDTO consultarRangosPddIndicadores(@PathVariable("idPdd") Long idPdd) {
        PdlDTO pdlDTO = restPdlDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL + idPdd,
                new ParameterizedTypeReference<PdlDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        return listaGenerico.get("/ipplandistrital/obtener_rango_ponderacion_por_id_pdd/" + pdlDTO.getIdPlanDesarrollo(), new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que modifica el PaIndicador
     * @param peticion      objeto PaIndSeguimientoDTO
     * @return objeto paIndSeguimientoDTOMetodosRest con la información correspondiente
     */
    @PostMapping("/consultarSeguimientosVigencia_alcaldia")
    @ResponseBody
    public PaIndSeguimientoDTO modificarPaIndicador(PaIndSeguimientoDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return paIndSeguimientoDTOMetodosRest.post(parametro, new ParameterizedTypeReference<PaIndSeguimientoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_SEGUIMIENTO_MODIFICAR_PA_INDICADOR, NHSPDDConstantes.TIPO_CORE);
    }


    /**
     * Metodo que sirve para actualizar el seguimiento del indicador
     * @param peticion      objeto PaIndSeguimientoDTO
     * @param rolDetalle Lista de roles del usuario logueado
     * @return objeto paIndSeguimientoDTOMetodosRest con la información correspondiente
     */
    @PostMapping("/actualizar_seguimiento_indicador_alcandia")
    @ResponseBody
    public PaIndSeguimientoDTO actualizarSeguimientoIndicador(
            PaIndSeguimientoDTO peticion, @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {

        peticion.setEsAFS(rolDetalle.stream().anyMatch(k->k.getAuthority().contains(rolAfs)));
        String parametroPaIndSeguimientoDTO = "";
        try {
            if (peticion.getSumaPorcentajesTotal() != null && peticion.getSumaPorcentajesTotal() >= NHSPDDConstantes.CUMPLIMIENTO_INDICADOR_PORCENTAJE) {
                peticion.setFinalizadoPorCumplimiento(Boolean.TRUE);
            } else {
                peticion.setFinalizadoPorCumplimiento(Boolean.FALSE);
            }

            parametroPaIndSeguimientoDTO = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        return paIndSeguimientoDTOMetodosRest.post(parametroPaIndSeguimientoDTO, new ParameterizedTypeReference<PaIndSeguimientoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_CREAR_SEGUIMIENTO_INDICADOR, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener estructura por identificador
     * @param idProyEstrategico     Long que contiene el identificador del proyecto estrategico
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_estructura_por_id_pa_indicador_alcaldia/{id}")
    @ResponseBody
    public GenericoDTO obtenerEstructuraPorId(@PathVariable("id") Long idProyEstrategico) {
        return listaGenerico.get(
                "/ipplandistrital/obtener_estructura_de_plandesarrollo_por_idproyectoestrategico/" + idProyEstrategico,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener meta resultado por id
     * @param idMetaResultado       Long que contiene el identificador de meta resultado
     * @return objeto restPddMetaResultadoDTO con la información correspondiente
     */
    @GetMapping("/obtener_meta_resultado_por_id_pa_indicador_alcandia/{id}")
    @ResponseBody
    public PddMetaResultadoDTO obtenerMetaResultadoPorId(@PathVariable("id") Long idMetaResultado) {
        return restPddMetaResultadoDTO.get("/ipformulacion/consultar_meta_resultado_por_id/" + idMetaResultado,
                new ParameterizedTypeReference<PddMetaResultadoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener meta producto por identificador
     * @param idMetaProducto        Long que contiene el identificador de la meta producto
     * @return objeto restPddMetaProductoDTO con la información correspondiente
     */
    @GetMapping("/obtener_meta_producto_por_id_pa_indicador_alcandia/{id}")
    @ResponseBody
    public PddMetaProductoDTO obtenerMetaProductoPorId(@PathVariable("id") Long idMetaProducto) {
        return restPddMetaProductoDTO.get("/ipplandistrital/obtener_meta_producto_por_id/" + idMetaProducto,
                new ParameterizedTypeReference<PddMetaProductoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }


    /**
     * Método que permite consulta la fecha de corte para un id Plan de desarrollo
     * @param idPlanDesarrollo              Long que contiene la información del plan de desarrollo
     * @param vigencia                      Long que contiene la información de la vigencia
     * @param idPlanValidacionAnterior      Long que contiene el identificador del plan de validacion anterior
     * @return objeto paAfsPlanificacionDTOMetodosRest con la información correspondiente
     */
    @GetMapping("/obtener_fecha_vigente_al/{id}/{vigencia}/{idPlanValidacionAnterior}")
    @ResponseBody
    public PaAfsPlanificacionDTO obtenerFechaVigentePorId(
            @PathVariable("id") Long idPlanDesarrollo, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        PdlDTO pdlDTO = restPdlDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL + idPlanDesarrollo,
                new ParameterizedTypeReference<PdlDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        return paAfsPlanificacionDTOMetodosRest.get("/seguimiento/obtener_pdd_por_id/" + pdlDTO.getIdPlanDesarrollo() + "/" + vigencia + "/" + idPlanValidacionAnterior,
                new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }


    /**
     * Método que permite consulta todos los seguimientos de acuerdo a la fecha de corte ingresados
     * @param idIndicador                   Long que contiene el identificador del indicador
     * @param vigencia                      Long que contiene la información de la vigencia
     * @param idPlanValidacionAnterior      Long que contiene el identificador del plan de validacion anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_seguimiento_indicado_consolidado_al/{id}/{vigencia}/{idPlanValidacionAnterior}")
    @ResponseBody
    public GenericoDTO obtenerSeguimientoIndicadorYVigenciaConsolidado(
            @PathVariable("id") Long idIndicador, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        return listaGenerico.get("/seguimiento/obtener_seguimiento_indicador_alcaldia/" + idIndicador + "/" + vigencia + "/" + idPlanValidacionAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }


    /**
     * Método que permite consulta todos los seguimientos de acuerdo a la fecha de corte ingresados
     * @param idMetaPlan        Long que contiene el identificador de la meta plan
     * @param vigencia          Long que contiene la información de la vigencia
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_seguimiento_ubicacion_consolidado_magnitud/{idMetaPlan}/{vigencia}")
    @ResponseBody
    public GenericoDTO obtenerSeguimientoUbicacionMagnitugEntregada(@PathVariable("idMetaPlan") Long idMetaPlan, @PathVariable("vigencia") Long vigencia) {
        return listaGenerico.get("/seguimiento/obtener_seguimiento_ubicacion_magnitud_entregada/" + idMetaPlan + "/" + vigencia,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar seguimiento indicadores al
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/seguimientoindicadoresalcleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
