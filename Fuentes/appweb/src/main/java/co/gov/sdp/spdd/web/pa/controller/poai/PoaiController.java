package co.gov.sdp.spdd.web.pa.controller.poai;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl.JustificacionesController;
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
 * Clase que maneja los metodos y las peticiones necesarias para poai
 * @author Nicolas Zuluaga
 * @version 1.0 18/01/2021
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class PoaiController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionDTORest;

    @Autowired
    private MetodosRest<BpProyectoInversionDTO> bpProyectoInversionDTORest;

    @Autowired
    private MetodosRest<PaAfsPOAIGlobalDTO> paAfsPOAIGlobalDTORest;

    @Autowired
    private MetodosRest<RespuestaDTO> respuestaDTORest;

    @Autowired
    private MetodosRest<PaPOAIProyectoDTO> paPOAIProyectoDTORest;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<ParametroGeneralDTO> parametroGeneralRest;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private MetodosRest<EntidadDTO> restEntidadDTO;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Value("${ROL_AFS}")
    private String rolAfs;

    @Value("${ROL_OPERADOR}")
    private String rolOperador;

    @Value("${ROL_JEFE}")
    private String rolJefe;

    @Value("${CODIGO_INTERNO}")
    private String codigoInterno;

    /**
     * Implementación del metodo para plan operativo anual inversion
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return vista pa/poai/poai/poai.html
     */
    @GetMapping("/poai")
    public String planOperaritvoAnualInversion(Model model,
                                               @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                               @ModelAttribute("usuarioSesion") String usuarioSesion,
                                               @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                               @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                               @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion,
                                               @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                                               RedirectAttributes redirectAttributes) {

        UsuarioEntidadDTO usuario = new UsuarioEntidadDTO();
        usuario.setCodigoUsuarioBusqueda(usuarioSesion);

        int esAdmin = 0;
        int esProfesional = 0;
        int esJefe = 0;
        int esSDP = 0;
        for (int i = 0; i < rolDetalle.size(); i++) {
            if (rolDetalle.get(i).getAuthority().contains(rolOperador)) {
                esProfesional = 1;
            } else if (rolDetalle.get(i).getAuthority().contains(rolAfs)) {
                esAdmin = 1;
            } else if (rolDetalle.get(i).getAuthority().contains(rolJefe)) {
                esJefe = 1;
            } else if (rolDetalle.get(i).getAuthority().contains(rolProfesional)) {
                esSDP = 1;
            }
        }

        model.addAttribute("esProfesional", esProfesional);
        model.addAttribute("esAdmin", esAdmin);
        model.addAttribute("esJefe", esJefe);
        model.addAttribute("esSDP", esSDP);

        ReglaNegocioLsDTO estadoPoaiCerrado = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "ESTADO_POAI_GLOBAL_CERRADO",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("estadoPoaiCerrado", estadoPoaiCerrado.getValor());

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


        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        model.addAttribute("entidades", listaUsuarioEntidadDTO);

        ParametroGeneralDTO parametroGeneralEstadoPrecuota = parametroGeneralRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                        .concat(NHSPDDConstantes.PARAMETRO_GENERAL_ESTADO_PRECUOTA),
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("estadoPrecuota", parametroGeneralEstadoPrecuota.getArgumento());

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
        ReglaNegocioLsDTO clasificacionAL = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("AL", clasificacionAL.getValor());
        boolean esAlcaldia = enti.getIdLsClasificacion().equals(clasificacionAL.getValor());
        model.addAttribute("esAlcaldia", esAlcaldia);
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
        model.addAttribute("listaPdl", res.getLstObjectsDTO());

        listaGenerico.agregarToken(tokenSesionSeguridad);
        return "/pa/poai/poai/poai.html";
    }

    /**
     * Implementación del metodo para obtener vigencia poai
     * @param peticion          objeto PaAfsPlanificacionDTO
     * @param rolDetalle        lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @return objeto paAfsPlanificacionDTORest con la información correspondiente
     */
    @PostMapping("/obtener-vigencia-poai")
    @ResponseBody
    public PaAfsPlanificacionDTO obtenerVigenciaPOAI(PaAfsPlanificacionDTO peticion,
                                                     @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolOperador) || rolDetalle2.getAuthority().contains(rolJefe)) {
                peticion.setTipoUsuario(0L);
            } else if (rolDetalle2.getAuthority().contains(rolProfesional)) {
                peticion.setTipoUsuario(1L);
            } else if (rolDetalle2.getAuthority().contains(rolAfs)) {
                peticion.setTipoUsuario(2L);
            }
        }
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return paAfsPlanificacionDTORest.post(parametro, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_VIGENCIA_POAI, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener actividades pa poai por identificador proyecto inversion y año
     * @param peticion      objeto PaActividadAsociadaDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener-actividades-pa-poai-por-id-proy-inversion-y-anio")
    @ResponseBody
    public GenericoDTO obtenerActividadesPaPOAIPorIdProyInversionYAnio(PaActividadAsociadaDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_ACTIVIDADES_PA_POAI_POR_ID_PROY_INVERSION_Y_ANIO,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener ubicacion inversion mpd pa poai por identificador pa actividad y año
     * @param peticion      objeto PaActividadAsociadaDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener-ubicacion-inversion-mpd-pa-poai-por-id-pa-actividad-y-anio")
    @ResponseBody
    public GenericoDTO obtenerUbicacionInversionMPDPaPOAIPorIdPaActividadYAnio(PaActividadAsociadaDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_UBICACION_INVERSION_MPD_PA_POAI_POR_ID_ACTIVIDAD_Y_ANIO,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener valor distribuido poai por identificador proyecto inversion y vigencia
     * @param peticion      objeto BpProyectoInversionDTO
     * @return objeto bpProyectoInversionDTORest con la información correspondiente
     */
    @PostMapping("/obtener_valor_distribuido_poai_por_id_proy_inversion_y_vigencia")
    @ResponseBody
    public BpProyectoInversionDTO obtenerValorDistribuidoPOAIPorIdProyInversionYVigencia(
            BpProyectoInversionDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return bpProyectoInversionDTORest.post(parametro, new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_VALOR_DISTRIBUIDO_POAI_POR_ID_PROY_INVERSION_Y_VIGENCIA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos pa afs poai por identificador pdd y vigencia
     * @param peticion      objeto PaAfsPOAIDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener_todos_pa_afs_poai_por_id_pdd_y_vigencia")
    @ResponseBody
    public GenericoDTO obtenerTodosPaAfsPOAIPorIdPddYVigencia(PaAfsPOAIDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_TODOS_PA_AFS_POAI_POR_ID_PDD_Y_VIGENCIA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener pa afs poai global por identificador pa poai y codigo entidad
     * @param peticion      objeto PaAfsPOAIGlobalDTO
     * @return objeto paAfsPOAIGlobalDTORest con la información correspondiente
     */
    @PostMapping("/obtener_pa_afs_poai_global_por_id_pa_poai_y_codigo_entidad")
    @ResponseBody
    public PaAfsPOAIGlobalDTO obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(PaAfsPOAIGlobalDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return paAfsPOAIGlobalDTORest.post(parametro, new ParameterizedTypeReference<PaAfsPOAIGlobalDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_PA_AFS_POAI_GLOBAL_POR_ID_PAPOAI_Y_CODIGO_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener valor distribuido poai por identificador pdd y codigo entidad
     * @param peticion      objeto BpProyectoInversionDTO
     * @return objeto bpProyectoInversionDTORest con la información correspondiente
     */
    @PostMapping("/obtener-valor-distribuido-poai-por-id-pdd-y-codigo-entidad")
    @ResponseBody
    public BpProyectoInversionDTO obtenerValorDistribuidoPOAIPorIdPddYCodigoEntidad(BpProyectoInversionDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return bpProyectoInversionDTORest.post(parametro, new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_VALOR_DISTRIBUIDO_POAI_POR_ID_PDD_Y_CODIGO_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para copiar version poai
     * @param peticion      objeto BpProyectoInversionDTO
     * @return objeto respuestaDTORest con la información correspondiente
     */
    @PostMapping("/copiar-version-poai")
    @ResponseBody
    public RespuestaDTO copiarVersionPOAI(BpProyectoInversionDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return respuestaDTORest.post(parametro, new ParameterizedTypeReference<RespuestaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_COPIAR_VERSION_POAI, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para cambiar estado pa poai proyecto
     * @param peticion      objeto PaPOAIProyectoDTO
     * @return objeto paPOAIProyectoDTORest con la información correspondiente
     */
    @PostMapping("/cambiar-estado-pa-poai-proyecto")
    @ResponseBody
    public PaPOAIProyectoDTO cambiarEstadoPaPOAIProyecto(PaPOAIProyectoDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return paPOAIProyectoDTORest.post(parametro, new ParameterizedTypeReference<PaPOAIProyectoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_CAMBIAR_ESTADO_POAI_PROYECTO, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para validar poai
     * @param peticion          objeto BpProyectoInversionDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto respuestaDTORest con la información correspondiente
     */
    @PostMapping("/validar-poai")
    @ResponseBody
    public RespuestaDTO validarPOAI(BpProyectoInversionDTO peticion,
                                    @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        respuestaDTORest.agregarUsuario(usuarioSesion);
        return respuestaDTORest.post(parametro, new ParameterizedTypeReference<RespuestaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_VALIDAR_POAI, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener identificador pa poai proyecto
     * @param peticion      objeto PaPOAIProyectoDTO
     * @return un objeto tipo GenericoDTO con la informacion solicitada
     */
    @PostMapping("/obtener-id-pa-poai-proyecto")
    @ResponseBody
    public GenericoDTO obteneridPaPOAIProyecto(PaPOAIProyectoDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_ID_PA_POAI_PROYECTO, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para limpiar poai
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/poaicontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
