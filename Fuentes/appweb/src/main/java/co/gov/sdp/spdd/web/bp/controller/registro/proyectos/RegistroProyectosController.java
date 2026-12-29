package co.gov.sdp.spdd.web.bp.controller.registro.proyectos;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.bp.controller.proyecto.inversion.ProyectoInversionController;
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
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * Clase que permite controlar las peticiones que se necesiten para el registro de proyectos
 *
 * @author eleal@sumset.com
 * @version 1.0 28/07/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle", "proyecto",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class RegistroProyectosController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<BpProyectoInversionDTO> listaProyecto;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private MetodosRest<RespuestaDTO> respuestaRest;

    @Value("${ROL_JEFE}")
    private String rolJefe;

    @Value("${ROL_CERTIFICADOR_POT}")
    private String rolCertificadorPot;

    @Value("${ROL_OPERADOR}")
    private String rolOperador;

    @Value("${CODIGO_INTERNO}")
    private String codInterno;

    @Value("${ROL_AFS}")
    private String rolAdmin;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private ObjectMapper mapper;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Autowired
    MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    MetodosRest<EntidadDTO> entidadRest;

    @Autowired
    private PermisosUsuarioUtil permisosUsuarioUtil;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    private static final String CONST_ROL_JEFE = "rolJefe";
    private static final String CONST_CERTIFICADOR_POT = "rolCertificadorPot";
    private static final String CONST_ROL_DETALLE = "rolDetalle";
    private static final String CONST_PROYECTO = "proyecto";

    private static final String CONST_RUTA = "bp/registro-proyectos/encabezado-proyecto-registro.html";

    /**
     * Implementación del metodo para consultar proyectos de registro
     *
     * @param model                  modelo necesario para la consulta
     * @param tokenSesionSeguridad   String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion          String que contiene informacion sobre el usuario q
     *                               ue esta realizando la consulta
     * @param codigoEntidadUsuario   String que contiene el codigo de Entidad del Usuario
     *                               para realizar la consulta
     * @param respuestaAutenticacion objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion    String que contiene el nombre del Usuario que esta realizando la consulta
     * @param rolDetalle             lista RolDetalle Listado de roles con Detalle
     *                               para realizar la consulta
     * @param redirectAttributes     objeto RedirectAttributes que contiene atributos
     *                               necesarios para la consulta
     * @param request                Interfaz para proporcionar información de solicitud para servlets HTTP
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/consultar-proyectos-registro")
    public String consultarProyectoRegistro(Model model,
                                            @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                            @ModelAttribute("usuarioSesion") String usuarioSesion,
                                            @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                            @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                            @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion,
                                            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle, RedirectAttributes redirectAttributes,
                                            HttpServletRequest request) {

        ReglaNegocioLsDTO bpProyInvRegistrado = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsAsociacionAdsrita = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + "ENTIDAD_ADSCRITA",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ParametroGeneralDTO entidad1 = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE + NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO cabezaSector = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_ENTIDAD_CABEZA_SECTOR,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {
                int esJefePlan = 0;
                for (RolDetalle rolDetalle2 : rolDetalle) {
                    if (rolDetalle2.getAuthority().contains(rolJefe)) {
                        esJefePlan = 1;
                        break;
                    }
                }
                EntidadDTO enti = new EntidadDTO();
                EntidadDTO entiCabeza;
                if (!codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
                    entiCabeza = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                            new ParameterizedTypeReference<EntidadDTO>() {
                            }, NHSPDDConstantes.TIPO_CORE);
                } else {
                    entiCabeza = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + entidad1.getArgumento(),
                            new ParameterizedTypeReference<EntidadDTO>() {
                            }, NHSPDDConstantes.TIPO_CORE);
                }

                RespuestaDTO entidadesAdscritas = new RespuestaDTO();
                if (esJefePlan == 1 && entiCabeza.getIdLsAsociacion().equals(cabezaSector.getValor())) {
                    entidadesAdscritas = respuestaRest.get(
                            "/administracion/obtener_entidades_adscritas/" + entiCabeza.getIdSector(),
                            new ParameterizedTypeReference<RespuestaDTO>() {
                            }, NHSPDDConstantes.TIPO_CORE);
                }

                ReglaNegocioLsDTO etapaPreinversionFactibilidad = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                + NHSPDDConstantes.REGLA_LS_ETAPA_PREINVERSION_FACTIBILIDAD,
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                ReglaNegocioLsDTO etapaInversion = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                + NHSPDDConstantes.REGLA_LS_ETAPA_INVERSION,
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                ReglaNegocioLsDTO etapaOperacion = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                + NHSPDDConstantes.REGLA_LS_ETAPA_OPERACION,
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                model.addAttribute("idLsEntidadAdscrita", idLsAsociacionAdsrita.getValor());
                model.addAttribute("etapaOperacion", etapaOperacion.getValor());
                model.addAttribute("etapaInversion", etapaInversion.getValor());
                model.addAttribute("etapaPreinversionFactibilidad", etapaPreinversionFactibilidad.getValor());
                model.addAttribute("idLsEstadoRegistrado", bpProyInvRegistrado.getValor());
                model.addAttribute("entidadUsuario", enti.getCodigoEntidad());
                model.addAttribute(CONST_ROL_JEFE, rolJefe);
                model.addAttribute(CONST_CERTIFICADOR_POT, rolCertificadorPot);
                model.addAttribute("rolOperador", rolOperador);
                model.addAttribute(CONST_ROL_DETALLE, rolDetalle);
                if (esJefePlan == 1 && entiCabeza.getIdLsAsociacion().equals(cabezaSector.getValor())) {
                    List<String> codigosEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesModificarDatosPorUsuario(usuarioSesion);
                    String[] entidadesAdscritasSplit = entidadesAdscritas.getMsgRespuesta().split(";");
                    codigosEntidadModificarDatos.addAll(Arrays.asList(entidadesAdscritasSplit));
                    model.addAttribute("codigoEntidadModificarDatos", codigosEntidadModificarDatos);
                } else {
                    String codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesConcatModificarDatosPorUsuario(usuarioSesion);
                    model.addAttribute("codigoEntidadModificarDatos", codigoEntidadModificarDatos);
                }
                return "bp/registro-proyectos/consultar-proyecto-registro";
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;
    }

    /**
     * Implementación del metodo para agregar proyecto registro
     *
     * @param model modelo necesario para la consulta
     * @return redirección a la ruta agregar-registro-proyecto
     */
    @GetMapping("agregar-proyecto-registro")
    public String agregarProyectoRegistro(Model model) {

        return "redirect:/agregar-registro-proyecto";

    }

    /**
     * Implementación del metodo para agregar registro proyecto
     *
     * @return ruta que contenga CONST_RUTA
     */
    @GetMapping("/agregar-registro-proyecto")
    public String agregarRegistroProyecto() {

        return CONST_RUTA;

    }

    /**
     * Implementación del metodo para consultar proyecto registro
     *
     * @param model    modelo necesario para la consulta
     * @param proyecto objeto BpProyectoInversionDTO
     * @return redirección a la ruta editar-registro-proyecto
     */
    @PostMapping("/consultar-proyecto-registro")
    public String consultarProyectoRegistro(Model model, BpProyectoInversionDTO proyecto) {
        BpProyectoInversionDTO proyectoDto = listaProyecto.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + proyecto.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        proyectoDto.setTipoAccion("consul");
        model.addAttribute(CONST_PROYECTO, proyectoDto);

        return "redirect:/editar-registro-proyecto";
    }

    /**
     * Implementación del metodo para consultar2 registro proyecto
     *
     * @param proyecto   objeto BpProyectoInversionDTO
     * @param model      modelo necesario para la consulta
     * @param rolDetalle lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param entidad    String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @return ruta que contenga CONST_RUTA
     */
    @GetMapping("/consultar2-registro-proyecto")
    public String consultarProyectoRegistroA(@ModelAttribute("proyecto") BpProyectoInversionDTO proyecto, Model model,
                                             @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                                             @ModelAttribute("codigoEntidadUsuario") String entidad) {

        EntidadDTO enti;
        ParametroGeneralDTO entidad1 = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE + NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        if (entidad.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + entidad1.getArgumento(),
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        } else {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + entidad,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }

        GenericoDTO lineaInversionLocal = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_LINEAS_INVERSION_LOCAL,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO estadosProyecto = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PROYECTO_INVERSION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
//		VARIABLES DEL MODEL
        model.addAttribute("estadosProyecto", estadosProyecto.getLstObjectsDTO());
        model.addAttribute("listLineaLocal", lineaInversionLocal.getLstObjectsDTO());
        model.addAttribute(CONST_PROYECTO, proyecto);
        model.addAttribute("editar", "2");
        model.addAttribute("entidad", enti);
        model.addAttribute(CONST_ROL_JEFE, rolJefe);
        model.addAttribute(CONST_ROL_DETALLE, rolDetalle);
        model.addAttribute(CONST_CERTIFICADOR_POT, rolCertificadorPot);
        model.addAttribute("auxConsulta", "consulta");
        return CONST_RUTA;
    }

    /**
     * Implementación del metodo para modificar proyecto registro
     *
     * @param model    modelo necesario para la consulta
     * @param proyecto objeto BpProyectoInversionDTO
     * @return redirección a la ruta editar-registro-proyecto
     */
    @PostMapping("/modificar-proyecto-registro")
    public String modificarProyectoRegistro(Model model, BpProyectoInversionDTO proyecto) {
        BpProyectoInversionDTO proyectoDto = listaProyecto.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + proyecto.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute(CONST_PROYECTO, proyectoDto);
        return "redirect:/editar-registro-proyecto";

    }

    /**
     * Implementación del metodo para editar registro del proyecto
     *
     * @param proyecto             objeto BpProyectoInversionDTO
     * @param model                modelo necesario para la consulta
     * @param rolDetalle           lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param usuarioSesion        String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param codigoEntidadUsuario String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @param entidad              String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @param redirectAttributes   objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que contenga CONST_RUTA
     */
    @GetMapping("/editar-registro-proyecto")
    public String modificarRegistroProyecto(@ModelAttribute("proyecto") BpProyectoInversionDTO proyecto, Model model,
                                            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                                            @ModelAttribute("usuarioSesion") String usuarioSesion,
                                            @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                            @ModelAttribute("codigoEntidadUsuario") String entidad, RedirectAttributes redirectAttributes) {

        int esJefePlan = 0;
        int esOperador = 0;
        int esAdmin = 0;
        for (RolDetalle rolDetalle2 : rolDetalle) {

            if (rolDetalle2.getAuthority().contains(rolJefe)) {
                esJefePlan = 1;
            }

            if (rolDetalle2.getAuthority().contains(rolOperador)) {
                esOperador = 1;
            }

            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = 1;
            }
        }

        BpProyectoInversionDTO proyectoModel = (BpProyectoInversionDTO) model.getAttribute(CONST_PROYECTO);
        if (esJefePlan == 1 || esOperador == 1 && proyectoModel == null || Objects.requireNonNull(proyectoModel).getTipoAccion() == null || !proyectoModel.getTipoAccion().equals("consul")) {
            ReglaNegocioLsDTO cabezaSector = reglaNegocioRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                            + NHSPDDConstantes.REGLA_LS_ENTIDAD_CABEZA_SECTOR,
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            EntidadDTO entiCabeza;
            ParametroGeneralDTO entidad1 = parametroRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE + NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP,
                    new ParameterizedTypeReference<ParametroGeneralDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            if (!codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
                entiCabeza = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                        new ParameterizedTypeReference<EntidadDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
            } else {
                entiCabeza = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + entidad1.getArgumento(),
                        new ParameterizedTypeReference<EntidadDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
            }
            if (esJefePlan == 1 && entiCabeza.getIdLsAsociacion().equals(cabezaSector.getValor())) {
                RespuestaDTO entidadesAdscritas = respuestaRest.get(
                        "/administracion/obtener_entidades_adscritas/" + entiCabeza.getIdSector(),
                        new ParameterizedTypeReference<RespuestaDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                List<String> codigosEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesModificarDatosPorUsuario(usuarioSesion);
                String[] entidadesAdscritasSplit = entidadesAdscritas.getMsgRespuesta().split(";");
                codigosEntidadModificarDatos.addAll(Arrays.asList(entidadesAdscritasSplit));
                if (!codigosEntidadModificarDatos.isEmpty()) {
                    boolean tienePermisos = false;
                    for (String codigoEntidadModificarDatos : codigosEntidadModificarDatos) {
                        if (proyecto.getCodigoEntidad().equals(codigoEntidadModificarDatos)) {
                            tienePermisos = true;
                            break;
                        }
                    }
                    if (!tienePermisos) {
                        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_NO_TIENE_PERMISOS_MODIFICAR_DATOS_ENTIDAD, PaqueteMensajeEnum.MENSAJES, null));
                        return NHSPDDConstantes.REDIRECT_HOME;
                    }
                } else {
                    redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_NO_TIENE_PERMISOS_MODIFICAR_DATOS_ENTIDAD, PaqueteMensajeEnum.MENSAJES, null));
                    return NHSPDDConstantes.REDIRECT_HOME;
                }
            } else {
                String codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesConcatModificarDatosPorUsuario(usuarioSesion);
                if (codigoEntidadModificarDatos == null || codigoEntidadModificarDatos.isEmpty()) {
                    redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_NO_TIENE_PERMISOS_MODIFICAR_DATOS, PaqueteMensajeEnum.MENSAJES, null));
                    return NHSPDDConstantes.REDIRECT_HOME;
                } else if (!Arrays.asList(codigoEntidadModificarDatos.split(";")).contains(proyecto.getCodigoEntidad())) {
                    redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_NO_TIENE_PERMISOS_MODIFICAR_DATOS_ENTIDAD, PaqueteMensajeEnum.MENSAJES, null));
                    return NHSPDDConstantes.REDIRECT_HOME;
                }
            }
        }

        ReglaNegocioLsDTO cabezaSector = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_ENTIDAD_CABEZA_SECTOR,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO adscrita = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_ENTIDAD_ADSCRITA,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO dirigidoAdscrita = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_DIRIGIDO_ADSCRITA,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO dirigidoCabeza = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_DIRIGIDO_CABEZA_SECTOR,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO dirigidoEntidad = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_DIRIGIDO_ENTIDAD,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO dirigidoAL = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_DIRIGIDO_ALCALDIA_LOCAL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO dirigidoSDP = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_DIRIGIDO_SDP,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsClasificacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsEstadoRegistrado = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        EntidadDTO enti;
        ParametroGeneralDTO entidad1 = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE + NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        if (entidad.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            model.addAttribute("SDP", "1");
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + entidad1.getArgumento(),
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        } else {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + proyecto.getCodigoEntidad(),
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }
        EntidadDTO entiCabeza;
        if (entidad.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            entiCabeza = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + entidad1.getArgumento(),
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        } else {
            entiCabeza = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + entidad,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }

        if (esJefePlan == 1 && entiCabeza.getIdLsAsociacion().equals(cabezaSector.getValor())
                && enti.getIdLsAsociacion().equals(adscrita.getValor())) {
            model.addAttribute("esCabeza", "1");

        }

        ParametroGeneralDTO parametroRequiereViabilidadCabeza = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE + NHSPDDConstantes.PARAMETRO_GENERAL_REQUIERE_VIABILIDAD_CABEZA_SECTOR,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("requiereViabilidadCabeza",
                parametroRequiereViabilidadCabeza.getArgumento().trim().equalsIgnoreCase("Activo") ? "1" : "0");

        GenericoDTO lineaInversionLocal = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_LINEAS_INVERSION_LOCAL,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO estadosProyecto = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PROYECTO_INVERSION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        Boolean esRolCertificadorPot = false;

        for (RolDetalle item : rolDetalle) {
            if (item.getAuthority().contains(rolCertificadorPot)) {
                esRolCertificadorPot = true;
            }
        }

        model.addAttribute("estadosProyecto", estadosProyecto.getLstObjectsDTO());
        model.addAttribute("listLineaLocal", lineaInversionLocal.getLstObjectsDTO()); // listo
        model.addAttribute("entidad", enti); // listo
        model.addAttribute(CONST_ROL_JEFE, rolJefe); // listo
        model.addAttribute(CONST_ROL_DETALLE, rolDetalle); // listo
        model.addAttribute(CONST_CERTIFICADOR_POT, rolCertificadorPot);
        model.addAttribute("esRolCertificadorPor", esRolCertificadorPot);
        model.addAttribute("isCertificadorPOT", esRolCertificadorPot);
        model.addAttribute("esOperador", esOperador);
        model.addAttribute("esAdmin", esAdmin);
        model.addAttribute("rolOperador", rolOperador);
        model.addAttribute(CONST_PROYECTO, proyecto); // listo
        model.addAttribute("editar", "1"); // listo
        model.addAttribute("dirigidoAdscrita", dirigidoAdscrita);
        model.addAttribute("dirigidoCabeza", dirigidoCabeza);
        model.addAttribute("dirigidoEntidad", dirigidoEntidad);
        model.addAttribute("dirigidoAL", dirigidoAL);
        model.addAttribute("dirigidoSdp", dirigidoSDP);
        model.addAttribute("adscrita", adscrita);
        model.addAttribute("idLsClasificacionAl", idLsClasificacion.getValor());
        model.addAttribute("idLsEstadoRegistrado", idLsEstadoRegistrado.getValor());

        model.addAttribute("fechaActual", new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        return CONST_RUTA;

    }

    /**
     * Implementación del metodo para obtener entidad por codigo
     *
     * @param codigoEntidad String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @return objeto listaEntidad con la información correspondiente
     */
    @GetMapping("/bp_obtener_entidad_por_codigo_registro/{codigo}")
    @ResponseBody
    public EntidadDTO obtenerEntidadPorCodigo(@PathVariable("codigo") String codigoEntidad) {

        return listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codigoEntidad,
                new ParameterizedTypeReference<EntidadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para limpiar proyectos
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/registrarproyectoscontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
