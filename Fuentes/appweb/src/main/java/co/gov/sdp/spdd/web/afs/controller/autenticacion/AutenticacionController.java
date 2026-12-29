package co.gov.sdp.spdd.web.afs.controller.autenticacion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.payload.DatosLogin;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.icontroller.autenticacion.IAutenticacionController;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * Clase que maneja los metodos de la autentificación
 *
 * @author Raul londono Murillo
 * @version 1.0 07/02/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "rolDetalle", "resporteEsctruturaPDD", "reporteEstructuraPot"
        , "reporteProgramaEjecucionPot", "reporteEstructuraPotPdd", "reporteEstructuraPddPoliticas",
        "reporteEstructuraPddAvanceMr", "reporteEstructuraPdl", "reporteEstructuraPdlCSV", "reporteMpPdlInd", "reportePondePdl",
        "reportePpiPdl", "reporteLiAlcaldia", "reporteIndicadorPmrAlcaldia", "reporteMpMrIndPdd",
        "reportePondeEstructuraPdd", "reportePPi", "reporteArmonizacion", "reporteTemas",
        "reporteSeguimientoProgramas", "reporteProyectoRecursosSgr",
        "reporteHojaDeVidaInd", "reporteAvancePdl", "reporteAvancePdd",
        "reporteResultadosRecursosGlobal", "reporteRecursosSectorNivel", "reporteRecursosSector", "passwordUsuarioLogueado", "tienePermisosCambiarPassword",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class AutenticacionController implements IAutenticacionController {

    @Autowired
    MetodosRest<RespuestaApiDTO<DatosToken>> api;

    @Autowired
    MetodosRest<GenericoDTO> apiAuditoria;

    @Autowired
    MetodosRest<AuditoriaLoginLogout> auditoriaLoginLogoutRest;

    @Autowired
    MetodosRest<UsuariosDTO> apiUsuarios;

    @Autowired
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Value("${REPORTE_ESTRUCTURA_PLAN_DE_DESAROLLO}")
    public String reporteEstructuraPlanDeDesarrollo;

    @Value("${REPORTE_ESTRUCTURA_POT}")
    public String reporteEstructuraPot;

    @Value("${REPORTE_PROGRAMA_EJECUCION_POT}")
    public String reporteProgramaEjecucionPot;

    @Value("${REPORTE_ESTRUCTURA_POT_ESTRUCTURA_PDD}")
    public String reporteEstructuraPotPdd;

    @Value("${REPORTE_ESTRUCTURA_PDD_POLITICA_PUBLICA}")
    public String reporteEstructuraPddPoliticas;

    @Value("${REPORTE_ESTRUCTURA_PDD_AVANCE_IMR}")
    public String reporteEstructuraPddAvanceMr;

    @Value("${REPORTE_ESTRUCTURA_PDL}")
    public String reporteEstructuraPdl;

    @Value("${REPORTE_ESTRUCTURA_PDL}")
    public String reporteEstructuraPdlCSV;

    @Value("${REPORTE_MP_PDL_IND}")
    public String reporteMpPdlInd;

    @Value("${REPORTE_PONDE_PDL}")
    public String reportePondePdl;

    @Value("${REPORTE_PPI_PDL}")
    public String reportePpiPdl;

    @Value("${REPORTE_LI_ALCALDIA}")
    public String reporteLiAlcaldia;

    @Value("${REPORTE_INDICADOR_PMR_ALCALDIA}")
    public String reporteIndicadorPmrAlcaldia;

    @Value("${REPORTE_MP_MR_IND_PDD}")
    public String reporteMpMrIndPdd;

    @Value("${REPORTE_POND_ESTRUCTURA_PDD}")
    public String reportePondeEstructuraPdd;

    @Value("${REPORTE_PPI}")
    public String reportePPi;

    @Value("${REPORTE_ARMONIZACION}")
    public String reporteArmonizacion;

    @Value("${REPORTE_TEMAS_TRANSVERSALES}")
    public String reporteTemas;

    @Value("${REPORTE_SEGUIMIENTOS_PROGRAMAS}")
    public String reporteSeguimientoProgramas;

    @Value("${REPORTE_PROYECTO_RECURSOS_SGR}")
    public String reporteProyectoRecursosSgr;

    @Value("${REPORTE_HOJA_VIDA_IND}")
    public String reporteHojaDeVidaInd;

    @Value("${REPORTE_AVANCE_PDL}")
    public String reporteAvancePdl;

    @Value("${REPORTE_AVANCE_PDD}")
    public String reporteAvancePdd;

    @Value("${REPORTE_RESULTADOS_RECURSOS_GLOBAL}")
    public String reporteResultadosRecursosGlobal;

    @Value("${REPORTE_RECURSOS_SECTOR_NIVEL}")
    public String reporteRecursosSectorNivel;

    @Value("${REPORTE_RECURSOS_SECTOR}")
    public String reporteRecursosSector;

    @Value("${SEGUNDOS_SESION_INACTIVIDAD_TIMEOUT}")
    public Integer segundosSesionTimeoutInactividad;

    @Value("${com.seguridad.obligatorioAuditoria}")
    public String obligatorioAuditoria;

    @GetMapping(NHSPDDConstantes.WEB_CONTROLLER_REQUEST_INDEX)
    @Override
    public String index(Model model) {

        return NHSPDDConstantes.WEB_CONTROLLER_RETURN_INDEX;

    }

    @GetMapping(NHSPDDConstantes.WEB_CONTROLLER_GET_RESTABLECER_CONTRASENA)
    @Override
    public String restablecer() {
        return "afs/autenticacion/restablecer-contrasena";
    }

    private static final String MESSAGE = "mensaje";
    private static final String MODAL_ATTRIBUTE = "modal";

    @GetMapping(NHSPDDConstantes.WEB_CONTROLLER_GET_HOME)
    @Override
    public String home(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                       @ModelAttribute("usuarioSesion") String usuarioSesion,
                       @ModelAttribute("urlManualUsuario") String urlManualUsuario,
                       @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                       @ModelAttribute("tienePermisosCambiarPassword") Boolean tienePermisosCambiarPassword,
                       @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                       @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion) {

        model.addAttribute("prohibido", 0);
        apiUsuarios.agregarToken(tokenSesionSeguridad);

        return NHSPDDConstantes.WEB_CONTROLLER_RETURN_HOME;
    }

    @PostMapping("/iniciar-sesion")
    @Override
    public String ingreso(Model model, DatosLogin datos, HttpServletRequest request,
                          RedirectAttributes redirectAttributes) throws JsonProcessingException {
        datos.setObligatorioAuditoria(Boolean.parseBoolean(obligatorioAuditoria));
        String retorno = "index";
        Long fecha = System.currentTimeMillis();
        AuditoriaLoginLogout peticion = new AuditoriaLoginLogout();
        peticion.setAccion("Autenticacion");
        peticion.setUsuario(datos.getNombreUsuario());
        peticion.setIp(request.getRemoteAddr());
        peticion.setFecha(fecha);
        peticion.setFechaLogin(fecha);
        peticion.setSistema("SEGPLAN");
        if ("I".equals(datos.getTipoUsuario())) {
            peticion.setOrigen("DA");
        } else {
            peticion.setOrigen("OpenDJ");
        }
        datos.setAuditoriaLoginLogout(peticion);
        model.addAttribute("datos", new DatosLogin());
        datos.setAplicacion("SPDD");
        String parametros = mapper.writeValueAsString(datos);

        RespuestaApiDTO<DatosToken> respuesta = api.post(parametros,
                new ParameterizedTypeReference<RespuestaApiDTO<DatosToken>>() {
                }, "/api/autenticacion/autenticar", NHSPDDConstantes.TIPO_SEGURIDAD);

        if (Boolean.FALSE.equals(respuesta.getExito())) {

            model.addAttribute(MESSAGE, respuesta.getMensaje());
            model.addAttribute(MODAL_ATTRIBUTE, 1);
            return retorno;
        } else {
            List<DatosToken> dt = respuesta.getObjetos();
            PermisoRolEventoDto respuestaAutenticacion = dt.get(0).getPermisos();

            for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
                if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                        && request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {
                    if ("I".equals(datos.getTipoUsuario())) {
                        model.addAttribute("codigoEntidadUsuario", NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION);
                    } else {
                        model.addAttribute("codigoEntidadUsuario", dt.get(0).getCodigoEntidad());
                    }
                    model.addAttribute("nombreUsuarioSesion", dt.get(0).getNombreUsuario());
                    model.addAttribute("tokenSesionSeguridad", dt.get(0).getToken());
                    model.addAttribute("rolDetalle", dt.get(0).getRolDetalles());
                    model.addAttribute("usuarioSesion", dt.get(0).getPermisos().getUsuario());
                    model.addAttribute("passwordUsuarioLogueado", datos.getContrasenia());

                    model.addAttribute("respuestaAutenticacion", dt.get(0).getPermisos());
                    model.addAttribute("resporteEsctruturaPDD", reporteEstructuraPlanDeDesarrollo);
                    model.addAttribute("reporteEstructuraPot", reporteEstructuraPot);
                    model.addAttribute("reporteProgramaEjecucionPot", reporteProgramaEjecucionPot);
                    model.addAttribute("reporteEstructuraPotPdd", reporteEstructuraPotPdd);
                    model.addAttribute("reporteEstructuraPddPoliticas", reporteEstructuraPddPoliticas);
                    model.addAttribute("reporteEstructuraPddAvanceMr", reporteEstructuraPddAvanceMr);
                    model.addAttribute("reporteEstructuraPdl", reporteEstructuraPdl);
                    model.addAttribute("reporteEstructuraPdlCSV", reporteEstructuraPdlCSV);
                    model.addAttribute("reporteMpPdlInd", reporteMpPdlInd);
                    model.addAttribute("reportePondePdl", reportePondePdl);
                    model.addAttribute("reportePpiPdl", reportePpiPdl);
                    model.addAttribute("reporteLiAlcaldia", reporteLiAlcaldia);
                    model.addAttribute("reporteIndicadorPmrAlcaldia", reporteIndicadorPmrAlcaldia);
                    model.addAttribute("reporteMpMrIndPdd", reporteMpMrIndPdd);
                    model.addAttribute("reportePondeEstructuraPdd", reportePondeEstructuraPdd);
                    model.addAttribute("reportePPi", reportePPi);
                    model.addAttribute("reporteArmonizacion", reporteArmonizacion);
                    model.addAttribute("reporteTemas", reporteTemas);
                    model.addAttribute("reporteSeguimientoProgramas", reporteSeguimientoProgramas);
                    model.addAttribute("reporteProyectoRecursosSgr", reporteProyectoRecursosSgr);
                    model.addAttribute("reporteHojaDeVidaInd", reporteHojaDeVidaInd);
                    model.addAttribute("reporteAvancePdl", reporteAvancePdl);
                    model.addAttribute("reporteAvancePdd", reporteAvancePdd);
                    model.addAttribute("reporteResultadosRecursosGlobal", reporteResultadosRecursosGlobal);
                    model.addAttribute("reporteRecursosSectorNivel", reporteRecursosSectorNivel);
                    model.addAttribute("reporteRecursosSector", reporteRecursosSector);

                    apiAuditoria.agregarToken(dt.get(0).getToken());
                    parametros = mapper.writeValueAsString(peticion);
                    GenericoDTO respuestaAuditoria = apiAuditoria.post(parametros,
                            new ParameterizedTypeReference<GenericoDTO>() {
                            },  NHSPDDConstantes.CORE_CONTROLLER_REGISTRAR_AUDITORIA_LOGIN,
                            NHSPDDConstantes.TIPO_CORE);

                    parametroRest.agregarToken(dt.get(0).getToken());

                    ParametroGeneralDTO parametroGeneralURLManualUsuario = parametroRest.get(
                            NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                                    .concat(NHSPDDConstantes.PARAMETRO_GENERAL_URL_MANUAL_USUARIO),
                            new ParameterizedTypeReference<ParametroGeneralDTO>() {
                            }, NHSPDDConstantes.TIPO_CORE);
                    ParametroGeneralDTO parametroGeneralURLManualUsuarioPA = parametroRest.get(
                            NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                                    .concat(NHSPDDConstantes.PARAMETRO_GENERAL_URL_MANUAL_USUARIO_PA),
                            new ParameterizedTypeReference<ParametroGeneralDTO>() {
                            }, NHSPDDConstantes.TIPO_CORE);
                    ParametroGeneralDTO parametroGeneralURLManualUsuarioBP = parametroRest.get(
                            NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                                    .concat(NHSPDDConstantes.PARAMETRO_GENERAL_URL_MANUAL_USUARIO_BP),
                            new ParameterizedTypeReference<ParametroGeneralDTO>() {
                            }, NHSPDDConstantes.TIPO_CORE);
                    ParametroGeneralDTO parametroGeneralURLManualUsuarioIP = parametroRest.get(
                            NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                                    .concat(NHSPDDConstantes.PARAMETRO_GENERAL_URL_MANUAL_USUARIO_IP),
                            new ParameterizedTypeReference<ParametroGeneralDTO>() {
                            }, NHSPDDConstantes.TIPO_CORE);
                    ParametroGeneralDTO parametroGeneralURLManualUsuarioAFS = parametroRest.get(
                            NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                                    .concat(NHSPDDConstantes.PARAMETRO_GENERAL_URL_MANUAL_USUARIO_AFS),
                            new ParameterizedTypeReference<ParametroGeneralDTO>() {
                            }, NHSPDDConstantes.TIPO_CORE);
                    model.addAttribute("urlManualUsuario", parametroGeneralURLManualUsuario.getArgumento());
                    model.addAttribute("urlManualUsuarioPA", parametroGeneralURLManualUsuarioPA.getArgumento());
                    model.addAttribute("urlManualUsuarioBP", parametroGeneralURLManualUsuarioBP.getArgumento());
                    model.addAttribute("urlManualUsuarioIP", parametroGeneralURLManualUsuarioIP.getArgumento());
                    model.addAttribute("urlManualUsuarioAFS", parametroGeneralURLManualUsuarioAFS.getArgumento());


                    boolean tienePermisosCambiarPassword = false;

                    for (int j = 0; j < respuestaAutenticacion.getListaPermisos().size(); j++) {
                        if (respuestaAutenticacion.getListaPermisos().get(j).getNombre() != null &&
                                respuestaAutenticacion.getListaPermisos().get(j).getNombre().equals(NHSPDDConstantes.PERMISO_CAMBIAR_CONTRASENIA)) {
                            tienePermisosCambiarPassword = true;
                            break;
                        }
                    }
                    model.addAttribute("tienePermisosCambiarPassword", tienePermisosCambiarPassword);
                    request.getSession().setMaxInactiveInterval(segundosSesionTimeoutInactividad);


                    retorno = NHSPDDConstantes.REDIRECT_HOME;
                    return retorno;
                }

            }

        }

        model.addAttribute(MESSAGE, "No tiene permisos para ingresar a esta aplicación");
        model.addAttribute(MODAL_ATTRIBUTE, 1);
        return retorno;

    }

    @PostMapping("/restablecer_contrasenia")
    @Override
    public String restablecerContrasenia(Model model, UsuariosDTO user, RedirectAttributes redirectAttributes) {

        String parametros = "";
        try {
            parametros = mapper.writeValueAsString(user);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, user.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, AutenticacionController.class);

        }
        UsuariosDTO respuesta = apiUsuarios.post(parametros, new ParameterizedTypeReference<UsuariosDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PETICION_CORE_AUTENTICACION + NHSPDDConstantes.CORE_CONTROLLER_GET_ENVIAR_CORREO, NHSPDDConstantes.TIPO_CORE);

        redirectAttributes.addFlashAttribute("messageRestablecer", respuesta.getMsgRespuesta());
        return "redirect:/";
    }

    @PostMapping("/cambiar_contrasenia")
    @Override
    public String cambiarContrasenia(Model model, UsuariosDTO user, RedirectAttributes redirectAttributes) {
        user.setAplicacion("SPDD");
        String parametros = "";
        try {
            parametros = mapper.writeValueAsString(user);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, user.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, AutenticacionController.class);
        }
        UsuariosDTO respuesta = apiUsuarios.post(parametros, new ParameterizedTypeReference<UsuariosDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PETICION_CORE_AUTENTICACION + NHSPDDConstantes.CORE_CONTROLLER_AUTENTICACION_POST_CAMBIAR_CLAVE,
                NHSPDDConstantes.TIPO_CORE);
        if (respuesta.getCodigo() != 0) {
            redirectAttributes.addFlashAttribute(MESSAGE, respuesta.getMsgRespuesta());
            redirectAttributes.addFlashAttribute(MODAL_ATTRIBUTE, 1);
        }
        redirectAttributes.addFlashAttribute(MESSAGE, respuesta.getMsgRespuesta());
        return NHSPDDConstantes.REDIRECT_HOME;
    }

    /**
     * Implementación del metodo para cambiar contraseña primera
     *
     * @param model              modelo necesario para la consulta
     * @param user               objeto UsuariosDTO
     * @param redirectAttributes objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return redirección a la raíz de la aplicación
     */
    @PostMapping("/cambiar_contrasenia_primera")
    public String cambiarContraseniaPrimeraVez(Model model, UsuariosDTO user, RedirectAttributes redirectAttributes) {
        user.setAplicacion("SPDD");
        String parametros = "";
        try {
            parametros = mapper.writeValueAsString(user);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, user.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, AutenticacionController.class);
        }
        UsuariosDTO respuesta = apiUsuarios.post(parametros, new ParameterizedTypeReference<UsuariosDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PETICION_CORE_AUTENTICACION + NHSPDDConstantes.CORE_CONTROLLER_AUTENTICACION_POST_CAMBIAR_CLAVE,
                NHSPDDConstantes.TIPO_CORE);

        redirectAttributes.addFlashAttribute(MESSAGE, respuesta.getMsgRespuesta());
        redirectAttributes.addFlashAttribute(MODAL_ATTRIBUTE, 1);

        return "redirect:/";
    }

    @GetMapping("/iniciar-sesion")
    @Override
    public String login(Model model) {
        model.addAttribute(MESSAGE, null);
        return "index";

    }

    /**
     * Implementación del metodo para cerrar sesión
     *
     * @param request              Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param model                modelo necesario para la consulta
     * @param usuarioSesion        String con información del usuario que esta realizando la consulta
     * @param tokenSesionSeguridad String con información del token de Sesion para la Seguridad de la consulta
     * @param codigoEntidadUsuario String con información del codigo de Entidad del Usuario para realizar la consulta
     * @param session              objeto SessionStatus
     * @return ruta que contenga NHSPDDConstantes.WEB_CONTROLLER_RETURN_INDEX
     */
    @GetMapping("/cerrar-sesion")
    public String cerrarSesion(
            HttpServletRequest request,
            Model model, @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
            @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
            SessionStatus session) {
        Long fecha = System.currentTimeMillis();
        AuditoriaLoginLogout peticion = new AuditoriaLoginLogout();
        peticion.setAccion("Autenticacion");
        peticion.setUsuario(usuarioSesion);
        peticion.setIp(request.getRemoteAddr());
        peticion.setFecha(fecha);
        peticion.setToken(tokenSesionSeguridad);
        peticion.setFechaLogout(fecha);
        peticion.setSistema("SEGPLAN");
        if (NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION.equals(codigoEntidadUsuario)) {
            peticion.setOrigen("DA");
        } else {
            peticion.setOrigen("OpenDJ");
        }
        String parametros = "";
        try {
            parametros = mapper.writeValueAsString(peticion);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, AutenticacionController.class);
        }
        auditoriaLoginLogoutRest.post(parametros,
                new ParameterizedTypeReference<AuditoriaLoginLogout>() {
                }, "/api/autenticacion/auditoriaLogout", NHSPDDConstantes.TIPO_SEGURIDAD);
        model.addAttribute("modalLoginAbrir", "1");
        request.getSession().invalidate();
        session.setComplete();
        return NHSPDDConstantes.WEB_CONTROLLER_RETURN_INDEX;
    }

    /**
     * Implementación del metodo para cerrar sesión
     *
     * @param request              Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param model                modelo necesario para la consulta
     * @param usuarioSesion        String con información del usuario que esta realizando la consulta
     * @param tokenSesionSeguridad String con información del token de Sesion para la Seguridad de la consulta
     * @param codigoEntidadUsuario String con información del codigo de Entidad del Usuario para realizar la consulta
     * @param session              objeto SessionStatus
     * @return ruta que contenga NHSPDDConstantes.WEB_CONTROLLER_RETURN_INDEX
     */
    @GetMapping("/cerrar-sesion-pub")
    public String cerrarSesionPub(
            HttpServletRequest request,
            SessionStatus session) {
        request.getSession().invalidate();
        session.setComplete();
        return NHSPDDConstantes.WEB_CONTROLLER_RETURN_INDEX;
    }

}
