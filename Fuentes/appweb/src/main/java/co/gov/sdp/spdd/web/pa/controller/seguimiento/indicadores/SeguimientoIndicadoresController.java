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
 * Clase que maneja los metodos y las peticiones necesarias para seguimiento indicadores
 *
 * @author Nicolas Zuluaga
 * @version 1.0 08/01/2021
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class SeguimientoIndicadoresController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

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
    MetodosRest<PddMetaProductoDTO> restPddMetaProductoDTO;

    @Autowired
    MetodosRest<PaIndSeguimientoDTO> paIndSeguimientoDTOMetodosRest;

    @Autowired
    MetodosRest<PddMetaResultadoDTO> restPddMetaResultadoDTO;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTORest;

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
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    private PermisosUsuarioUtil permisosUsuarioUtil;

    /**
     * Metodo que sirve para consultar los indicadores de seguimiento
     *
     * @param model                  String que contiene informacion necesaria para filtrar la consulta
     * @param usuarioSesion          String que contiene informacion del usuario necesaria para filtrar la consulta
     * @param tokenSesionSeguridad   String que contiene el token de seguriadad para realizar la consulta
     * @param codigoEntidadUsuario   String que contiene informacion necesaria para filtrar la consulta
     * @param respuestaAutenticacion objeto de PermisoRolEventoDto que contiene la respuesta de autenticacion de la consulta
     * @param nombreUsuarioSesion    String que contiene el nombre del usuario que esta logueado
     * @param rolDetalle             objeto de tipo List necesario para la consulta
     * @param request                HttpServletRequest HTTP para conexión a jasperserver
     * @param redirectAttributes     objeto de tipo RedirectAttributes necesario para la consulta
     * @return un dto que contien un listado con los indicadores de seguimiento
     */
    @GetMapping("/seguimiento-indicadores")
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

        ReglaNegocioLsDTO pddEstadoVigente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("pddEstadoVigente", pddEstadoVigente.getValor());
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        model.addAttribute("entidades", listaUsuarioEntidadDTO);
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
                break;
            }
        }
        model.addAttribute("esAFS", esAFS);

        ReglaNegocioLsDTO estadoVigente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "INDICADOR_ESTADO_PA_VIG",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("estadoVigenteIndicador", estadoVigente.getValor());

        GenericoDTO tipoDeAgregacion = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_AGREGACION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("tipoDeAgregacion", tipoDeAgregacion.getLstObjectsDTO());


        ReglaNegocioLsDTO clasificacionAL = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        if (NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION.equals(codigoEntidadUsuario)) {
            enti = restEntidadDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codigoInterno,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        } else {
            enti = restEntidadDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }
        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAfs)) {
                esAdmin = true;
            }
        }

        ReglaNegocioLsDTO tipoSeguimientoDosPlanes = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_TIPO_SEGUIMIENTO_DOS_PLANES,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("tipoSeguimientoDosPlanes", tipoSeguimientoDosPlanes.getValor());
        model.addAttribute("esAdmin", esAdmin);
        ReglaNegocioLsDTO pdlEstadoVigente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDL_ESTADO_VIGENTE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("pdlEstadoVigente", pdlEstadoVigente.getValor());

        ParametroGeneralDTO anioVigente = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                        + NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("anioSistemaParametro", anioVigente.getArgumento());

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
     * Método que modifica el indicador en Seguimiento
     *
     * @param peticion indicador a modificar
     * @return indicador modificado con respuesta exitosa o fallida
     */
    @PostMapping("/modificar_pa_indicador_seguimiento_entidad")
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
     * Método que obtiene las anualizaciones de un indicador determinado
     *
     * @param idPaIndicador            ID del indicador
     * @param idPlanValidacionAnterior id del plan de validacion ncesario para filtrar la consulta
     * @return Generico con lista de anualizaciones encontradas
     */
    @GetMapping("/obtener_todos_pa_indicador_anualiza_por_id_pa_indicador_seguimiento_entidad/{id}/{idPlanValidacionAnterior}/{vigencia}")
    @ResponseBody
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(
            @PathVariable("id") Long idPaIndicador, @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior,
            @PathVariable("vigencia") Long vigencia) {
        return listaGenerico.get(
                "/seguimiento/obtener_todos_pa_indicador_anualiza_por_id_pa_indicador/"
                        + idPaIndicador + "/" + idPlanValidacionAnterior + "/" + vigencia,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Método que obtiene los datos del indicador por su ID
     *
     * @param idPaIndicador ID del indicador
     * @return Indicador encontrado
     */
    @GetMapping("/obtener_pa_indicador_por_id_pa_indicador_seguimiento_entidad/{id}")
    @ResponseBody
    public PaIndicadorDTO obtenerPaIndicadorPorId(@PathVariable("id") Long idPaIndicador) {
        return restPaIndicador.get("/seguimiento/obtener_pa_indicador_por_id/" + idPaIndicador,
                new ParameterizedTypeReference<PaIndicadorDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Método que obtiene los datos del indicador por su ID
     *
     * @param idSegInd ID del indicador
     * @return Seguimiento encontrado
     */
    @GetMapping("/obtener_pa_seg_ind_por_id/{id}")
    @ResponseBody
    public PaIndSeguimientoDTO obtenerPaIndSeguimientoPorId(@PathVariable("id") Long idSegInd) {
        return paIndSeguimientoDTOMetodosRest.get("/seguimiento/obtener_pa_seg_ind_por_id/" + idSegInd,
                new ParameterizedTypeReference<PaIndSeguimientoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    @GetMapping("eliminar_pa_seg_ind_por_id/{id}")
    @ResponseBody
    public GenericoDTO eliminarPaIndSeguimientoPorId(@PathVariable("id") Long idSegInd) {
        return listaGenerico.get("/seguimiento/eliminar_pa_seg_ind_por_id/" + idSegInd,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Método que realiza la copia de los PDDMP a PAINDICADOR
     *
     * @param peticion      Indicador a copiar
     * @param usuarioSesion usuario para auditoria
     * @return respuesta
     */
    @PostMapping("/copiar_todos_pdd_mp_indicador_entidad_to_pa_indicador_seguimiento_entidad")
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
     * Consulta los indicadores del PDD
     *
     * @param peticion               Datos necesarios para la busqueda
     * @param usuarioSesion          String que contiene informacion sobre el usuario logueado
     * @param respuestaAutenticacion objeto de tipo PermisoRolEventoDto que contiene la respuesta de autenticacion
     * @return Lista de indicadores
     */
    @PostMapping("/consultar_indicador_se_entidad")
    @ResponseBody
    public GenericoDTO obtenerIndicadorPDD(PaIndicadorDTO peticion,
                                           @ModelAttribute("usuarioSesion") String usuarioSesion,
                                           @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion) {
        String parametro = "";
        boolean tienePermisosModificarDatosEntidad;
        List<String> codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesModificarDatosPorUsuario(usuarioSesion);
        if (codigoEntidadModificarDatos == null || codigoEntidadModificarDatos.isEmpty()) {
            tienePermisosModificarDatosEntidad = false;
        } else {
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
        paValidarIngresoDTO.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());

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
        Long idVersionValidacionPlanificacion = null;
        Long tipoSeguimiento = null;
        Long idPlanAperturaAnterior = 0L;

        if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
            tieneGestionCrudHabilitada = permisosUsuarioUtil.validarTienePlanificacionGestionInformacionHabilitada(planificacionValida, peticion.getCodigoEntidad());
            idVersionValidacionPlanificacion = planificacionValida.getIdVersionValidacion();
            tipoSeguimiento = planificacionValida.getIdLsTipoSeguimiento();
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
        res.setTipoSeguimiento(tipoSeguimiento);
        res.setIdPlanAperturaAnterior(idPlanAperturaAnterior);
        return res;
    }

    /**
     * Implementación del metodo para obtener información pdd cierre versiones
     *
     * @param idPlanDesarrollo Long que contiene el identificador del plan de desarrollo
     * @return objeto pddRest con la información correspondiente
     */
    @GetMapping("/obtener_info_pdd_cierre_versiones_indicadores_entidad/{id}")
    @ResponseBody
    public PddDTO obtenerInfoPddCierreVersiones(@PathVariable("id") Long idPlanDesarrollo) {

        return pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_PDD_POR_ID + idPlanDesarrollo,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }


    /**
     * Método que permite consulta los rangos y sus respectivos logos
     *
     * @param idPdd Long que contiene el id del plan de desarrollo
     * @return un dto que contiene un listado de indicadores de rangos del plan de desarollo filtrado
     */
    @GetMapping("/consultarRangosPddIndicadores_entidad/{idPdd}")
    @ResponseBody
    public GenericoDTO consultarRangosPddIndicadores(@PathVariable("idPdd") Long idPdd) {
        return listaGenerico.get("/ipplandistrital/obtener_rango_ponderacion_por_id_pdd/" + idPdd, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que sirve par modificar el PaIndicador
     *
     * @param peticion objeto de tipo PaIndSeguimientoDTO que contiene la informacion a modificar
     * @return un dto que contiene un mensaje de exito o fracaso
     */
    @PostMapping("/consultarSeguimientosVigencia")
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
     * Metodo que sirve para actualizar el segumiento del indicador
     *
     * @param peticion   objeto de tipo PaIndSeguimientoDTO que contiene la informacion a modificar del seguimiento
     * @param rolDetalle Lista de roles del usuario
     * @return un dto que contiene un mensaje de exito o fracaso
     */
    @PostMapping("/actualizar_seguimiento_indicador_entidad")
    @ResponseBody
    public PaIndSeguimientoDTO actualizarSeguimientoIndicador(
            PaIndSeguimientoDTO peticion, @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {

        peticion.setEsAFS(rolDetalle.stream().anyMatch(k -> k.getAuthority().contains(rolAfs)));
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
     * Metodo que permite obtener la estructura por id
     *
     * @param idProyEstrategico Long que contiene el id del proyecto estrategico para filtrar la consulta
     * @return un dto que contiene la informacion de la estructura filtrada
     */
    @GetMapping("/obtener_estructura_por_id_pa_indicador_entidad/{id}")
    @ResponseBody
    public GenericoDTO obtenerEstructuraPorId(@PathVariable("id") Long idProyEstrategico) {
        return listaGenerico.get(
                "/ipplandistrital/obtener_estructura_de_plandesarrollo_por_idproyectoestrategico/" + idProyEstrategico,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que sirve para obtener el resultado de la meta por id
     *
     * @param idMetaResultado Long que sirve para filtrar la consulta
     * @return un dto que contiene el resultado de la meta filtrada
     */
    @GetMapping("/obtener_meta_resultado_por_id_pa_indicador_entidad/{id}")
    @ResponseBody
    public PddMetaResultadoDTO obtenerMetaResultadoPorId(@PathVariable("id") Long idMetaResultado) {
        return restPddMetaResultadoDTO.get("/ipformulacion/consultar_meta_resultado_por_id/" + idMetaResultado,
                new ParameterizedTypeReference<PddMetaResultadoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que sirve para obtener la meta del producto por id
     *
     * @param idMetaProducto Long que sirve para filtrar la consulta
     * @return un dto que contiene el resultado de la meta del producto filtrada
     */
    @GetMapping("/obtener_meta_producto_por_id_pa_indicador_entidad/{id}")
    @ResponseBody
    public PddMetaProductoDTO obtenerMetaProductoPorId(@PathVariable("id") Long idMetaProducto) {
        return restPddMetaProductoDTO.get("/ipplandistrital/obtener_meta_producto_por_id/" + idMetaProducto,
                new ParameterizedTypeReference<PddMetaProductoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Método que permite consulta la fecha de corte para un id Plan de desarrollo
     *
     * @param idPlanDesarrollo         contiene el id del pdd para filtrar la consulta
     * @param vigencia                 Long que contiene la vigencia para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un dto que contiene la fecha vigente filtrada
     */
    @GetMapping("/obtener_fecha_vigente/{id}/{vigencia}/{idPlanValidacionAnterior}")
    @ResponseBody
    public PaAfsPlanificacionDTO obtenerFechaVigentePorId(
            @PathVariable("id") Long idPlanDesarrollo, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        return paAfsPlanificacionRest.get("/seguimiento/obtener_pdd_por_id/" + idPlanDesarrollo + "/" + vigencia + "/" + idPlanValidacionAnterior,
                new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Método que permite filtrar por fecha de reporte
     *
     * @param idPlanDesarrollo Long contiene el id del pdd para filtrar la consulta
     * @param vigencia         Long que contiene la vigencia para filtrar la consulta
     * @param idLsProceso      Long contiene el idLsProceso para filtrar la consulta
     * @return un dto que contiene la informacion filtrada
     */
    @GetMapping("/filtro-fecha-reporte/{id}/{vigencia}/{idLsProceso}")
    @ResponseBody
    public GenericoDTO filtroFechaReporte(
            @PathVariable("id") Long idPlanDesarrollo, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idLsProceso") Long idLsProceso) {
        return listaGenerico.get("/seguimiento/filtro-fecha-reporte/" + idPlanDesarrollo + "/" + vigencia + "/" + idLsProceso,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Método que permite obtener todos los pddd filtrados por fecha de reporte
     *
     * @param idPlanDesarrollo Long contiene el id del pdd para filtrar la consulta
     * @param idLsProceso      Long contiene el idLsProceso para filtrar la consulta
     * @return un dto que contiene la informacion filtrada
     */
    @GetMapping("/filtro-fecha-todos/{id}/{idLsProceso}")
    @ResponseBody
    public GenericoDTO fechaReporteTodos(
            @PathVariable("id") Long idPlanDesarrollo, @PathVariable("idLsProceso") Long idLsProceso) {
        return listaGenerico.get("/seguimiento/filtro-fecha-todos/" + idPlanDesarrollo + "/" + idLsProceso,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Método que permite obtener la planificacion por id del pdd
     *
     * @param idPlanDesarrollo Long contiene el id del pdd para filtrar la consulta
     * @return un dto que contiene la informacion de la planificacion filtrada
     */
    @GetMapping("/obtener-planificacion-idPlanDesarrollo/{id}")
    @ResponseBody
    public GenericoDTO obtenerPlanificacionPorIdDesarrollo(@PathVariable("id") Long idPlanDesarrollo) {
        return listaGenerico.get("/seguimiento/obtener-planificacion-idPlanDesarrollo/" + idPlanDesarrollo,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Método que permite actualizar el seguimiento por finalizado
     *
     * @param idPaIndicador Long contiene el id del PaIndicador para filtrar la actualizacion
     * @return un dto que contiene un mensaje de exito o fracaso
     */
    @GetMapping("/actualizar_seguimiento_por_finalizado/{idPaIndicador}")
    @ResponseBody
    public GenericoDTO actualizarSeguimientoPorFinalizado(@PathVariable("idPaIndicador") Long idPaIndicador) {
        return listaGenerico.get("/seguimiento/actualizar_seguimiento_indicador_por_finalizado/" + idPaIndicador,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }


    /**
     * Método que permite consulta todos los seguimientos de acuerdo a la fecha de corte
     * ingresados
     *
     * @param idIndicador              Long que contiene el id del indicador para filtrar la consutla
     * @param vigencia                 Long que contiene la vigencia para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un dto que contiene un listado con el seguimiento del indicador filtrado
     */
    @GetMapping("/obtener_seguimiento_indicado_consolidado/{id}/{vigencia}/{idPlanValidacionAnterior}")
    @ResponseBody
    public GenericoDTO obtenerSeguimientoIndicadorYVigenciaConsolidado(
            @PathVariable("id") Long idIndicador, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        return listaGenerico.get("/seguimiento/obtener_seguimiento_indicador/" + idIndicador + "/" + vigencia + "/" + idPlanValidacionAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Método que permite actualizar el seguimiento del indicador
     *
     * @param idIndicador              Long que contiene el id del indicador para filtrar la consutla
     * @param idValidacion             Long que representa el id de la validacion
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un dto que contiene un mensaje de exito o fracaso
     */
    @GetMapping("/obtener-avance-retraso/{id}/{idValidacion}/{idPlanValidacionAnterior}")
    @ResponseBody
    public PaIndSeguimientoDTO actualizarSeguimientoIndicador(
            @PathVariable("id") Long idIndicador, @PathVariable("idValidacion") Long idValidacion,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        return paIndSeguimientoDTOMetodosRest.get("/seguimiento/obtener_seg_ind_por_idIndicador/" + idIndicador + "/" + idValidacion + "/" + idPlanValidacionAnterior,
                new ParameterizedTypeReference<PaIndSeguimientoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Método que permite consultar la devolucion por filtro
     *
     * @param idIndicador   Long que contiene el id del indicador para filtrar la consutla
     * @param codigoEntidad String que contiene el codigo de la entidad para filtrar la consulta
     * @return un dto que contiene la devolucion del indicador filtrado
     */
    @GetMapping("/consultar-devolucion/{codigoEntidad}/{idIndicador}")
    @ResponseBody
    public GenericoDTO consultarDevolucion(
            @PathVariable("codigoEntidad") String codigoEntidad, @PathVariable("idIndicador") Long idIndicador) {
        return listaGenerico.get("/seguimiento/consultar-devolucion/" + codigoEntidad + "/" + idIndicador,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar actualizacion abrir y cerrar
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/seguimientoindicadorescleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
