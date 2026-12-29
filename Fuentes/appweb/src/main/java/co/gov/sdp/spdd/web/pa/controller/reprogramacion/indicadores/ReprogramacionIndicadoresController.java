package co.gov.sdp.spdd.web.pa.controller.reprogramacion.indicadores;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorAnualizaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.periodos.seguimiento.PeriodosSeguimientoController;
import co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl.JustificacionesController;
import co.gov.sdp.spdd.web.pa.controller.programacion.indicadores.ProgramacionIndicadoresController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.EntidadesPAUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import co.gov.sdp.spdd.web.util.PermisosUsuarioUtil;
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
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para reprogramacion indicadores
 * @author Nicolas Zuluaga
 * @version 1.0 05/01/2021
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle", "capitulo",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReprogramacionIndicadoresController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    MetodosRest<PaIndicadorDTO> restPaIndicador;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<EntidadDTO> restEntidadDTO;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionRest;

    @Autowired
    private MetodosRest<PaAfsPlanAperturaDTO> paAfsPlanAperturaRest;

    @Value("${ROL_AFS}")
    private String rolAfs;

    @Value("${CODIGO_INTERNO}")
    private String codigoInterno;

    @Autowired
    private MetodosRest<PdlDTO> restPdlDTO;

    @Autowired
    private MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private MetodosRest<PaIndicadorAnualizaDTO> restPaIndicadorAnualiza;

    @Autowired
    private MetodosRest<RespuestaDTO> respuestaDTO;

    @Autowired
    private PermisosUsuarioUtil permisosUsuarioUtil;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    /**
     * Implementación del metodo para la reprogramacion indicadores
     * @param model                     modelo necesario para la consulta
     * @param idCapitulo                String que contiene el identificador del capitulo
     * @param tokenSesionSeguridad      String que contiene el token de Sesion para la Seguridad de la consulta
     * @return redireccion a la ruta consultar-reprogramacion-actualizacion-indicadores
     */
    @GetMapping("/reprogramacion-actualizacion-indicadores/{id}")
    public String reprogramacionIndicadores(Model model, @PathVariable("id") String idCapitulo,
                                            @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad) {
        listaGenerico.agregarToken(tokenSesionSeguridad);

        model.addAttribute("capitulo", idCapitulo);
        return "redirect:/consultar-reprogramacion-actualizacion-indicadores";

    }

    /**
     * Implementación del metodo para consultar reprogramacion actualizacion indicadores
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param idCapitulo                    String que contiene el identificador del capitulo
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param model                         modelo necesario para la consulta
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle para
     *                                      realizar la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios
     *                                      para la consulta
     * @return vista según corresponda
     */
    @GetMapping("/consultar-reprogramacion-actualizacion-indicadores")
    public String reprogramacionActualizacionIndicadoresController(
            @ModelAttribute("usuarioSesion") String usuarioSesion, @ModelAttribute("capitulo") String idCapitulo,
            @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
            Model model, @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle, @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
            RedirectAttributes redirectAttributes) {
        model.addAttribute("fechaActualSistema", new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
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

        ReglaNegocioLsDTO pddEstadoVigente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("pddEstadoVigente", pddEstadoVigente.getValor());

        ParametroGeneralDTO anioVigente = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                        + NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("anioVigente", anioVigente.getArgumento());
        ReglaNegocioLsDTO tipologiaSuma = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "MP_ENT_ANUAL_SUMA",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipologiaCreciente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "MP_ENT_ANUAL_CRECI",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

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

        ReglaNegocioLsDTO estadoVigente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "INDICADOR_ESTADO_PA_VIG",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("estadoVigente", estadoVigente.getValor());
        ReglaNegocioLsDTO estadoSuspendido = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "INDICADOR_ESTADO_PA_SUSP",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("estadoSuspendido", estadoSuspendido.getValor());
        ReglaNegocioLsDTO estadoFinalizadoCump = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "INDICADOR_ESTADO_PA_FINA_CUMP",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("estadoFinalizadoCump", estadoFinalizadoCump.getValor());
        ReglaNegocioLsDTO estadoFinalizado = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "INDICADOR_ESTADO_PA_FINA",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("estadoFinalizado", estadoFinalizado.getValor());
        GenericoDTO estadosIndicadorPA = listaGenerico.get(
                "/administracion_lista_simple/obtener_argumento/estadosIndicadorPA",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAfs)) {
                esAdmin = true;
            }
        }
        model.addAttribute("esAdmin", esAdmin);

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


        ReglaNegocioLsDTO clasificacionAL = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("tipoDeAgregacion", tipoDeAgregacion.getLstObjectsDTO());
        model.addAttribute("estadosIndicadorPA", estadosIndicadorPA.getLstObjectsDTO());

        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        model.addAttribute("entidades", listaUsuarioEntidadDTO);

        ReglaNegocioLsDTO estadoIndicadorPAVigente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_INDICADOR_ESTADO_PA_VIGENTE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("allPdds", allPDD.getLstObjectsDTO());
        model.addAttribute("tipologiaSuma", tipologiaSuma.getValor());
        model.addAttribute("tipologiaCreciente", tipologiaCreciente.getValor());
        model.addAttribute("tipologiaDecreciente", tipologiaDecreciente.getValor());
        model.addAttribute("tipoDeAnualizacion", tipoDeAnualizacion.getLstObjectsDTO());
        model.addAttribute("estadoIndicadorPAVigente", estadoIndicadorPAVigente.getValor());
        if (idCapitulo.equals("1")) {
            model.addAttribute("moduloPA", NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION);
        } else {
            model.addAttribute("moduloPA", NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION);
        }

        EntidadDTO enti;
        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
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

            return "pa/reprogramacion/reprogramacion-indicadores/reprogramacion-indicadoresAL.html";
        }

        return "/pa/reprogramacion/reprogramacion-indicadores/reprogramacion-indicadores.html";
    }

    /**
     * Implementación del metodo para obtener indicador pdd
     * @param peticion                      objeto PaIndicadorDTO
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @return objeto res con la información correspondiente
     */
    @PostMapping("/consultar_indicadores")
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
        paValidarIngresoDTO.setTipoPlanAccion(peticion.getTipoPlanAccion());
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

        PaAfsPlanificacionDTO planificacionValida = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                NHSPDDConstantes.TIPO_CORE);

        boolean tieneGestionCrudHabilitada = false;
        Long idPlanAperturaAnterior = null;
        if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
            tieneGestionCrudHabilitada = permisosUsuarioUtil.validarTienePlanificacionGestionInformacionHabilitada(planificacionValida, peticion.getCodigoEntidad());
        } else {
            PaAfsPlanAperturaDTO planAperturaAnterior = paAfsPlanAperturaRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_ANTERIOR,
                    NHSPDDConstantes.TIPO_CORE);
            if (planAperturaAnterior != null && planAperturaAnterior.getIdApertura() != null) {
                idPlanAperturaAnterior = planAperturaAnterior.getIdApertura();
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
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_INDICADOR_POR_ID_PDD_VIGENCIA_Y_CODIGO_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
        res.setTienePermisosModificarDatosEntidad(tienePermisosModificarDatosEntidad);
        res.setTieneGestionCrudHabilitada(tieneGestionCrudHabilitada);
        res.setIdPlanAperturaAnterior(idPlanAperturaAnterior);

        return res;
    }

    /**
     * Implementación del metodo para modificar pa indicador
     * @param peticion          objeto PaIndicadorDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPaIndicador con la información correspondiente
     */
    @PostMapping("/modificar_pa_indicador_reprogramacion")
    @ResponseBody
    public PaIndicadorDTO modificarPaIndicador(PaIndicadorDTO peticion,
                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        restPaIndicador.agregarUsuario(usuarioSesion);
        return restPaIndicador.post(parametro, new ParameterizedTypeReference<PaIndicadorDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_MODIFICAR_PA_INDICADOR, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener pa indicador por id
     * @param idPaIndicador     Long que contiene el identificador de pa indicador
     * @return objeto restPaIndicador con la información correspondiente
     */
    @GetMapping("/obtener_pa_indicador_reprogramacion_por_id_pa_indicador/{id}")
    @ResponseBody
    public PaIndicadorDTO obtenerPaIndicadorPorId(@PathVariable("id") Long idPaIndicador) {
        return restPaIndicador.get("/reprogramacion/obtener_pa_indicador_por_id_reprogramacion/" + idPaIndicador,
                new ParameterizedTypeReference<PaIndicadorDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar pa indicador anualiza por identificador
     * @param idIndicador           Long que contiene el identificador del indicador
     * @param idPlanDesarrollo      Long que contiene el identificador del plan de desarrollo
     * @param codEntidad            String que contiene el codigo de entidad
     * @param tipoPlanAccion        String que contiene la información del tipo de plan de accion
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPaIndicadorAnualiza con la información correspondiente
     */
    @GetMapping("/eliminar_todos_pa_indicador_anualiza_por_id_pa_indicador_reprogramacion/{idIndicador}/{idPDD}/{codEntidad}/{tipoPlanAccion}")
    @ResponseBody
    public PaIndicadorAnualizaDTO eliminarPaIndicadorAnualizaPorId(@PathVariable("idIndicador") Long idIndicador, @PathVariable("idPDD") Long idPlanDesarrollo,
                                                                   @PathVariable("codEntidad") String codEntidad, @PathVariable("tipoPlanAccion") String tipoPlanAccion,
                                                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {
        restPaIndicadorAnualiza.agregarUsuario(usuarioSesion);
        return restPaIndicadorAnualiza
                .delete("/pareprogramacion/eliminar_pa_indicador_anualiza/" + idIndicador + "/" + idPlanDesarrollo + "/" + codEntidad + "/" + tipoPlanAccion,
                        new ParameterizedTypeReference<PaIndicadorAnualizaDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para guardar indicador anualiza reprogramacion
     * @param peticion          objeto PaIndicadorAnualizaDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/guardar_indicador_anualiza_reprogramacion")
    @ResponseBody
    public GenericoDTO guardarPaIndicadorAnualiza(PaIndicadorAnualizaDTO peticion,
                                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionIndicadoresController.class);
        }
        listaGenerico.agregarUsuario(usuarioSesion);
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_REGISTRAR_PA_INDICADOR_ANUALIZAR, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos pa indicador anualiza por identificador pa indicador
     * @param idPaIndicador                 Long que contiene el identificador de pa indicador
     * @param idPlanAperturaAnterior        Long que contiene el identificador del plan de apertura anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_todos_pa_indicador_anualiza_por_id_pa_indicador_reprogramacion/{id}/{idPlanAperturaAnterior}")
    @ResponseBody
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(
            @PathVariable("id") Long idPaIndicador, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        return listaGenerico.get(
                "/paprogramacion/obtener_todos_pa_indicador_anualiza_por_id_pa_indicador/" + idPaIndicador + "/" + idPlanAperturaAnterior + "/" + false,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar todos pa indicador filtrados por campos
     * @param draw               int que sirve para ejecutar la consulta
     * @param start              int que indica el numero de registro donde va a retornar la consulta
     * @param length             int cantidad de registos a retornar
     * @param req                peticion http del cliente
     * @param idplanlocal        Long que contiene el identificador del plan local
     * @param vigencia           Long que contiene la información de la vigencia
     * @param entidad            String que contiene la información de la entidad
     * @return una respuesta HTTP con la informacion de la lista correspondiente
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/consultar_todos_pa_indicador_filtrados_por_campos_reprogramacion/{id}/{id2}/{id3}")
    public ResponseEntity consultarTodosPaIndicadorFiltradosPorCampos(@RequestParam("draw") int draw,
                                                                      @RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req,
                                                                      @PathVariable("id") Long idplanlocal, @PathVariable("id2") Long vigencia,
                                                                      @PathVariable("id3") String entidad) {

        PaIndicadorDTO peticion = new PaIndicadorDTO();

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (search0.equals("")) {
            peticion.setIdMetaProdInd(null);
        } else {
            try {
                peticion.setIdMetaProdInd(Long.valueOf(search0));
            } catch (Exception e) {
                peticion.setIdMetaProdInd(Long.MIN_VALUE);
            }
        }
        if (search1.equals("")) {
            peticion.setNombreIndicador(null);
        } else {
            peticion.setNombreIndicador(search1);
        }
        if (search2.equals("")) {
            peticion.setIdLsTipoAgregacionMpIndicador(null);
        } else {
            peticion.setIdLsTipoAgregacionMpIndicador(Long.valueOf(search2));
        }
        if (!"".equals(search3)) {
            peticion.setMagnitudString(search3);
        }
        if (search4.equals("")) {
            peticion.setIdLsTipoAnualiza(null);
        } else {
            peticion.setIdLsTipoAnualiza(Long.valueOf(search4));
        }
        if (search5.equals("")) {
            peticion.setIdLsEstadoPa(null);
        } else {
            peticion.setIdLsEstadoPa(Long.valueOf(search5));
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

        peticion.setIdPlanLocal(idplanlocal);
        peticion.setVigencia(vigencia);
        peticion.setCodigoEntidad(entidad);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, PeriodosSeguimientoController.class);
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_CONSULTAR_PA_INDICADOR_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<PaIndicadorDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<PaIndicadorDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);
    }

    /**
     * Implementación del metodo para copiar todos pdd mp indicador entidad to pa indicador
     * @param peticion                      objeto PaIndicadorDTO
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @return objeto res con la información correspondiente
     */
    @PostMapping("/copiar_todos_pdd_mp_indicador_entidad_to_pa_indicador_reprogramacion")
    @ResponseBody
    public GenericoDTO copiarTodosPddMpIndicadorEntidadToPaIndicador(
            PaIndicadorDTO peticion,
            @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
            @ModelAttribute("usuarioSesion") String usuarioSesion) {
        peticion.setCodigoUsuario(usuarioSesion);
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
        paValidarIngresoDTO.setTipoPlanAccion(peticion.getTipoPlanAccion());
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
        Long idPlanAperturaAnterior = null;

        PaAfsPlanificacionDTO planificacionValida = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                NHSPDDConstantes.TIPO_CORE);
        if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
            peticion.setIdPlanAperturaAnterior(0L);
        } else {
            PaAfsPlanAperturaDTO planAperturaAnterior = paAfsPlanAperturaRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_ANTERIOR,
                    NHSPDDConstantes.TIPO_CORE);
            if (planAperturaAnterior != null && planAperturaAnterior.getIdApertura() != null) {
                idPlanAperturaAnterior = planAperturaAnterior.getIdApertura();
                peticion.setIdPlanAperturaAnterior(idPlanAperturaAnterior);
            } else {
                idPlanAperturaAnterior = -1L;
                peticion.setIdPlanAperturaAnterior(-1L);
            }
        }
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionIndicadoresController.class);
        }
        GenericoDTO res = new GenericoDTO();
        if(peticion.getIdPlanAperturaAnterior().equals(0L)){
            res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_COPIAR_PDD_INDICADOR_A_PAINDICADOR,
                    NHSPDDConstantes.TIPO_CORE);
        }

        try {
            mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionIndicadoresController.class);
        }
        List<String> codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesModificarDatosPorUsuario(usuarioSesion);
        if (codigoEntidadModificarDatos == null || codigoEntidadModificarDatos.isEmpty()) {
            res.setTienePermisosModificarDatosEntidad(false);
        } else res.setTienePermisosModificarDatosEntidad(codigoEntidadModificarDatos.contains(peticion.getCodigoEntidad()));

        if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
            res.setTieneGestionCrudHabilitada(permisosUsuarioUtil.validarTienePlanificacionGestionInformacionHabilitada(planificacionValida, peticion.getCodigoEntidad()));
        }

        res.setIdPlanAperturaAnterior(idPlanAperturaAnterior);
        return res;
    }

    /**
     * Implementación del metodo para consultar anualizacion al reprogramacion
     * @param peticion      objeto PaIndicadorDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/consultarAnualizacionAlReprogramacion")
    @ResponseBody
    public GenericoDTO consultarAnualizacionesAl(PaIndicadorDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_SUMATORIA_DE_MAGNITUDES_DE_INDICADOR_AL_POR_IDPAINDICADOR,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar reprogramacion indicadores
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reprogramacionindicadorescontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
