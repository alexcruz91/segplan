package co.gov.sdp.spdd.web.afs.controller.administracion.usuario;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.icontroller.administracion.usuario.IAdministracionUsuariosController;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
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
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase que maneja los metodos de administración de usuarios
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "usuario", "rolDetalle", "gestionUser", "entidadUser",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class AdministracionUsuariosController implements IAdministracionUsuariosController {

    @Value("${ROL_JEFE}")
    private String rolJefe;

    @Value("${ROL_GERENCIA}")
    private String rolGerencia;

    @Value("${ROL_AFS}")
    private String rolAdmin;

    @Value("${ROL_OPERADOR}")
    private String rolOperador;

    @Value("${CODIGO_INTERNO}")
    private String codigoInterno;

    @Autowired
    private MetodosRest<GenericoDTO> dto;

    @Autowired
    private MetodosRest<UsuarioEntidadDTO> usuarioRest;

    @Autowired
    private MetodosRest<EntidadDTO> entidadRest;

    @Autowired
    private MetodosRest<ProyectosInversionUsuarioDTO> proyectoRest;

    @Autowired
    private MetodosRest<ComponenteGestionUsuarioDTO> componenteRest;

    @Autowired
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;

    public static final String REDIRECT_EDITAR_GESTION = "redirect:/editar-gestion";

    @PostMapping("/gestion-usuario")
    @Override
    public String gestionUsuarios(Model model, UsuariosSeguridadDTO user, RedirectAttributes redirectAttributes) {

        EntidadDTO entidad = entidadRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + user.getSegEntidad().getCodigoDistrital(),
                new ParameterizedTypeReference<EntidadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        user.getSegEntidad().setDelegar(entidad.getGestionProyectos());

        model.addAttribute("usuario", user);
        model.addAttribute("gestionUser", entidad.getGestionUsuarios() == null ? "" : entidad.getGestionUsuarios());
        model.addAttribute("entidadUser", user.getSegEntidad().getCodigoDistrital());

        return REDIRECT_EDITAR_GESTION;

    }

    @GetMapping("/editar-gestion")
    @Override
    public String editarGestionUsuario(Model model, @ModelAttribute("usuario") UsuariosSeguridadDTO usuarioSesion,
                                       @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle, @ModelAttribute("codigoEntidadUsuario") String entidad,
                                       @ModelAttribute("gestionUser") String userGestion, @ModelAttribute("entidadUser") String entidadUser) {

        EntidadDTO enti = entidadRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + entidadUser,
                new ParameterizedTypeReference<EntidadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("gestionUserLogueado", Integer.parseInt(userGestion));
        model.addAttribute("entidadUserLogueado", enti.getCodigoEntidad());


        RespuestaApiDTO<EntidadSeguridadDTO> res = api.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_TODOS,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                }, NHSPDDConstantes.TIPO_SEGURIDAD);

        GenericoDTO entidades = dto.get(
                NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_TODOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        String parametro = "";
        UsuariosDTO usuario = new UsuariosDTO();

        usuario.setNombreUsuario(usuarioSesion.getUsuario());

        try {
            parametro = mapper.writeValueAsString(usuario);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, usuario.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, AdministracionUsuariosController.class);
        }
        GenericoDTO res1 = dto.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BPPROYECTOINVERSION_DISPONIBLES_PARA_ASOCIAR_A_USUARIO, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO res2 = dto.get(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_OBTENER_COMPONENTE_LIBRE,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO entidadAsignada = dto.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_ASIGNADOS, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("entidadAsignada", entidadAsignada.getLstObjectsDTO());

        GenericoDTO res3 = dto.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_OBTENER_COMPONENTES_USUARIO, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO res4 = dto.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_PROYECTOS_INVERSION_ASIGNADOS,
                NHSPDDConstantes.TIPO_CORE);


        model.addAttribute("userGestion", userGestion);
        TypeReference<List<ProyectosInversionUsuarioDTO>> typeu = new TypeReference<List<ProyectosInversionUsuarioDTO>>() {
        };
        List<ProyectosInversionUsuarioDTO> listu = mapper.convertValue(res4.getLstObjectsDTO(), typeu);
        model.addAttribute("proyectoInversionAct", listu.stream().sorted(
                Comparator.comparing(ProyectosInversionUsuarioDTO::getCodigoProyecto)).collect(Collectors.toList()));
        model.addAttribute("componenteGestionDisponible", res2.getLstObjectsDTO());
        model.addAttribute("componenteGestionAsignado", res3.getLstObjectsDTO());
        TypeReference<List<BpProyectoInversionDTO>> type = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> list = mapper.convertValue(res1.getLstObjectsDTO(), type);
        model.addAttribute("proyectoInversion", list.stream().sorted(
                Comparator.comparing(BpProyectoInversionDTO::getCodigoProyecto)).collect(Collectors.toList()));
        model.addAttribute("entidades", res.getObjetos());
        model.addAttribute("entidadesBack", entidades.getLstObjectsDTO());
        model.addAttribute("rolUsuario", rolDetalle);
        model.addAttribute("rolGerencia", rolGerencia);
        model.addAttribute("rolAdmin", rolAdmin);
        model.addAttribute("rolJefePlaneacion", rolJefe);
        model.addAttribute("rolOperador", rolOperador);
        return "afs/admin-usuarios/gestion-usuarios";

    }

    /**
     * Implementacion del metodo para consultar administracion de usuarios
     *
     * @param model                  modelo necesario para la consulta
     * @param tokenSesionSeguridad   String con información del token session de seguridad
     * @param usuarioSesion          String con información del usuario de sesión
     * @param codigoEntidadUsuario   String con información del codigo de entidad del usuario
     * @param respuestaAutenticacion objeto PermisoRolEventoDto
     * @param rolDetalle             objeto rolDetalle
     * @param nombreUsuarioSesion    String con información del nombre del usuario de sesión
     * @param request                Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes     objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que contenga el string retorno
     */
    @GetMapping("/admin-usuario")
    public String administracionUsuarios(Model model,
                                         @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                         @ModelAttribute("usuarioSesion") String usuarioSesion,
                                         @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                         @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                         @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                                         @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
                                         RedirectAttributes redirectAttributes) {
        String parametro = "";
        UsuariosDTO usuario = new UsuariosDTO();
        String retorno = NHSPDDConstantes.REDIRECT_HOME;

        EntidadDTO enti;
        boolean esAFS = false;
        boolean esJefe = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAFS = true;
            }
            if (rolDetalle2.getAuthority().contains(rolJefe)) {
                esJefe = true;
            }
        }

        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            enti = entidadRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codigoInterno,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        } else {
            enti = entidadRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }

        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && (esAFS || (esJefe && enti.getGestionUsuarios() != null && enti.getGestionUsuarios() == 1)
                        || (esJefe && enti.getGestionProyectos() != null && enti.getGestionProyectos() == 1))) {

                usuario.setToken(tokenSesionSeguridad);
                usuario.setNombreUsuario(usuarioSesion);

                dto.agregarToken(tokenSesionSeguridad);
                api.agregarToken(tokenSesionSeguridad);
                entidadRest.agregarToken(tokenSesionSeguridad);
                usuarioRest.agregarToken(tokenSesionSeguridad);
                componenteRest.agregarToken(tokenSesionSeguridad);
                proyectoRest.agregarToken(tokenSesionSeguridad);

                try {
                    parametro = mapper.writeValueAsString(usuario);

                } catch (JsonProcessingException e) {

                    spddLogger.mensajeLogger(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                                    usuario.getLenguaje()),
                            NHSPDDConstantes.SEVERIDAD_FATAL, AdministracionUsuariosController.class);

                }

                GenericoDTO res = dto.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_USUARIOS,
                        NHSPDDConstantes.TIPO_CORE);


                model.addAttribute("list3", res.getLstObjectsDTO());
                model.addAttribute("rolJefePlaneacion", rolJefe);
                model.addAttribute("rolUsuario", rolDetalle);
                model.addAttribute("entidadUsuario", codigoEntidadUsuario);
                model.addAttribute("codigoInterno", codigoInterno);
                retorno = "afs/admin-usuarios/adm-usuarios";
                if ("/asignarComponentes".equals(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {

                    redirectAttributes.addFlashAttribute("tabComponente", 1);
                } else {
                    redirectAttributes.addFlashAttribute("tabComponente", "0");
                }
                break;
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return retorno;
    }

    @PostMapping("/asignarProyectos")
    @Override
    public String asignarProyectoInversion(Model model, ProyectosInversionUsuarioDTO inversion,
                                           @ModelAttribute("usuario") UsuariosSeguridadDTO usuarioSesion,
                                           @ModelAttribute("usuarioSesion") String usuarioSesionAuditoria) {

        String parametro = "";
        inversion.setCodigoUsuario(usuarioSesion.getUsuario());
        inversion.setIdProyectoInversion(-1L);
        try {
            parametro = mapper.writeValueAsString(inversion);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, inversion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, AdministracionUsuariosController.class);
        }
        proyectoRest.agregarUsuario(usuarioSesionAuditoria);
        proyectoRest.post(parametro, new ParameterizedTypeReference<ProyectosInversionUsuarioDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_ASIGNAR_PROYECTO_INVERSION, NHSPDDConstantes.TIPO_CORE);

        return REDIRECT_EDITAR_GESTION;
    }

    @PostMapping("/asignarComponentes")
    @Override
    public String asignarComponentesGestion(Model model, ComponenteGestionUsuarioDTO componente,
                                            @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        componente.setIdComponenteGestion(-1L);
        try {
            parametro = mapper.writeValueAsString(componente);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            componente.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, AdministracionUsuariosController.class);
        }
        componenteRest.agregarUsuario(usuarioSesion);
        componenteRest.post(parametro, new ParameterizedTypeReference<ComponenteGestionUsuarioDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_POST_ASIGNAR_COMPONENTE_GESTION_USUARIO, NHSPDDConstantes.TIPO_CORE);

        return REDIRECT_EDITAR_GESTION;
    }

    @PostMapping("/asignarEntidades")
    @Override
    public String asignarEntidades(Model model, UsuarioEntidadDTO user, RedirectAttributes redirectAttributes,
                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {
        UsuarioEntidadDTO res = null;
        usuarioRest.agregarUsuario(usuarioSesion);
        try {
            String parametro = mapper.writeValueAsString(user);

            res = usuarioRest.post(parametro, new ParameterizedTypeReference<UsuarioEntidadDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_ASIGNAR_ENTIDAD, NHSPDDConstantes.TIPO_CORE);
        } catch (JsonProcessingException e) {
            String mensaje = NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, user.getLenguaje());
            spddLogger.mensajeLogger(
                    mensaje,
                    NHSPDDConstantes.SEVERIDAD_FATAL, AdministracionUsuariosController.class);
            res = new UsuarioEntidadDTO();
            res.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            res.setMsgRespuesta(mensaje);
        }
        if (res.getCodigoRespuesta() == NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO) {
            redirectAttributes.addFlashAttribute("mensajeRes", res.getMsgRespuesta());
        }


        return REDIRECT_EDITAR_GESTION;
    }

    /**
     * Implementación del metodo para limpiar administración usuarios
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/administracionusuarioscontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
