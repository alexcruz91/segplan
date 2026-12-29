package co.gov.sdp.spdd.web.afs.controller.buzon.notificaciones;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.RolSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.icontroller.buzon.notificaciones.IBuzonNotificacionesController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;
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
import java.util.List;
import java.util.regex.Pattern;

/**
 * Clase que implementa y controla las vistas y metodos asociados a un buzon notificaciones
 * @author Raul londono Murillo
 * @version 1.0 07/02/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "admin", "rolDetalle", "codigoEntidadUsuarioBuzon",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class BuzonNotificacionesController implements IBuzonNotificacionesController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<BuzonNotificacionesDTO> buzonRest;

    @Autowired
    MetodosRest<RespuestaApiDTO<RolSeguridadDTO>> roles;

    @Autowired
    MetodosRest<ConfiguracionNotificacionDTO> configNotificacion;

    @Autowired
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Value("${ROL_AFS}")
    private String rolAdmin;

    public static final String REDIRECT_CONSULTAR_BUZON = "redirect:/consultar_buzon_todos";

    /**
     * Implementacion del metodo para consultar buzon todos
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String con información del token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String con información del usuario que esta realizando la consulta
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param codigoEntidadUsuario          String con información del codigo de Entidad del Usuario para realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String con información del nombre del Usuario que esta realizando la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que contenga el String retorno
     */
    @GetMapping("/consultar_buzon_todos")
    public String buzonTodos(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                             @ModelAttribute("usuarioSesion") String usuarioSesion, @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                             @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                             @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                             @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
                             RedirectAttributes redirectAttributes) {
        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
                break;
            }
        }
        model.addAttribute("esAdmin", esAdmin);
        RespuestaApiDTO<RolSeguridadDTO> rol = roles.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_OBTENER_ROLES_POR_APLICACION,
                new ParameterizedTypeReference<RespuestaApiDTO<RolSeguridadDTO>>() {
                }, NHSPDDConstantes.TIPO_SEGURIDAD);

        buzonRest.agregarToken(tokenSesionSeguridad);
        configNotificacion.agregarToken(tokenSesionSeguridad);
        model.addAttribute("roles", rol.getObjetos());
        model.addAttribute("token", tokenSesionSeguridad);

        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            ParametroGeneralDTO entidad1 = parametroRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE + NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP, new ParameterizedTypeReference<ParametroGeneralDTO>() {
            }, NHSPDDConstantes.TIPO_CORE);
            model.addAttribute("codigoEntidadUsuarioBuzon", entidad1.getArgumento());
        }else{
            model.addAttribute("codigoEntidadUsuarioBuzon", codigoEntidadUsuario);
        }

        String retorno = NHSPDDConstantes.REDIRECT_HOME;
        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null) {
                if (request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {
                    model.addAttribute("admin", "");

                    retorno = "afs/buzon-notificaciones/buzon-todos";
                }
                if ("/crear_mensaje".equals(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {

                    model.addAttribute("boton", 1);
                    model.addAttribute("boton2", 1);

                }
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return retorno;

    }

    /**
     * Implementacion del metodo buzonAdmin
     *
     * @param model                  objeto Model
     * @param respuestaAutenticacion objeto PermisoRolEventoDto
     * @param request                interfaz para proporcionar información de solicitud para servlets HTTP
     * @param rolDetalle             Lista de rol detalle
     * @return String - consulta buzon admin
     * @see co.gov.sdp.spdd.web.afs.icontroller.buzon.notificaciones.IBuzonNotificacionesController
     */
    @GetMapping("/consultar_buzon_admin")
    @Override
    public String buzonAdmin(Model model,
                             @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                             HttpServletRequest request, @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                             @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario) {

        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            ParametroGeneralDTO entidad1 = parametroRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE + NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP, new ParameterizedTypeReference<ParametroGeneralDTO>() {
            }, NHSPDDConstantes.TIPO_CORE);
            model.addAttribute("codigoEntidadUsuarioBuzon", entidad1.getArgumento());
        }else{
            model.addAttribute("codigoEntidadUsuarioBuzon", codigoEntidadUsuario);
        }
        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {
                RespuestaApiDTO<RolSeguridadDTO> rol = roles.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_OBTENER_ROLES_POR_APLICACION,
                        new ParameterizedTypeReference<RespuestaApiDTO<RolSeguridadDTO>>() {
                        }, NHSPDDConstantes.TIPO_SEGURIDAD);
                model.addAttribute("roles", rol.getObjetos());
                model.addAttribute("admin", "activo");
                model.addAttribute("boton", 1);
                model.addAttribute("boton2", 0);
                boolean esAdmin = false;
                for (RolDetalle rolDetalle2 : rolDetalle) {
                    if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                        esAdmin = true;
                        break;
                    }
                }
                model.addAttribute("esAdmin", esAdmin);
                return "afs/buzon-notificaciones/buzon-todos";
            }

        }
        return REDIRECT_CONSULTAR_BUZON;

    }

    /**
     * Implementacion del metodo plantillaNotificacion
     *
     * @param model                  objeto Model
     * @param respuestaAutenticacion objeto PermisoRolEventoDto
     * @param request                interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes     objeto RedirectAttributes
     * @return String - Plantilla notificación
     * @see co.gov.sdp.spdd.web.afs.icontroller.buzon.notificaciones.IBuzonNotificacionesController
     */
    @GetMapping("/consultar_plantilla_notificacion")
    @Override
    public String plantillaNotificacion(Model model,
                                        @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                        HttpServletRequest request, RedirectAttributes redirectAttributes) {

        GenericoDTO listaNotificaciones = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_BUZON_NOTIFICACION_OBTENER_AUTOMATICOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {
                model.addAttribute("listaNotificaciones", listaNotificaciones.getLstObjectsDTO());
                return "afs/buzon-notificaciones/plantilla";

            }
        }

        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;
    }

    /**
     * Implementacion del metodo para editar plantilla
     * @param config                    objeto ConfiguracionNotificacionDTO que contiene
     *                                  la configuracion de la notificacion
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion             String con información del usuario que esta realizando la consulta
     * @return redirección a la ruta consultar_plantilla_notificacion
     */
    @PostMapping("/editar-plantilla")
    public String editarPlantillaNotificacion(ConfiguracionNotificacionDTO config,
                                              RedirectAttributes redirectAttributes,
                                              @ModelAttribute("usuarioSesion") String usuarioSesion) {

        try {
            String parametro = mapper.writeValueAsString(config);
            configNotificacion.agregarUsuario(usuarioSesion);
            configNotificacion.post(parametro, new ParameterizedTypeReference<ConfiguracionNotificacionDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_CONFIGURACION_NOTIFICACION_MODIFICAR_CONFIGURACION,
                    NHSPDDConstantes.TIPO_CORE);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, config.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, BuzonNotificacionesController.class);
        }
        redirectAttributes.addFlashAttribute("messagePlantilla", "Se ha actualizado la notificaion exitosamente");
        return "redirect:/consultar_plantilla_notificacion";
    }

    /**
     * Implementacion del metodo responderMensaje
     *
     * @param model               objeto Model
     * @param buzonNotificaciones objeto BuzonNotificacionesDTO
     * @return String - Mensaje
     * @see co.gov.sdp.spdd.web.afs.icontroller.buzon.notificaciones.IBuzonNotificacionesController
     */
    @PostMapping("/responder_mensaje")
    @Override
    public String responderMensaje(BuzonNotificacionesDTO buzonNotificaciones, Model model) {
        model.addAttribute("buzonNotificaciones", new BuzonNotificacionesDTO());
        buzonRest.put(buzonNotificaciones, BuzonNotificacionesDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_BUZON_NOTIFICACION_DAR_RESPUESTA, NHSPDDConstantes.TIPO_CORE);
        return REDIRECT_CONSULTAR_BUZON;
    }

    /**
     * Implementación del metodo para listar buzón de notificaciones por página
     * @param draw 			    	int que sirve para ejecutar la consulta
     * @param start 		    	int que sirve para ejecutar la consulta
     * @param length 		    	int que sirve para ejecutar la consulta
     * @param req 				    respuesta http del servidor
     * @param usuarioSesion         String con información del usuario que esta realizando la consulta
     * @param admin                 String con información del admin que esta realizando la consulta
     * @return una respuesta HTTP con la informacion de la lista de buzon de notificaciónes
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaBuzonNotificacionesByPage")
    public ResponseEntity listarBuzonNotificaciones(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                                    @RequestParam("length") int length, HttpServletRequest req,
                                                    @ModelAttribute("usuarioSesion") String usuarioSesion, @ModelAttribute("admin") String admin) {

        BuzonNotificacionesDTO buzonNotificacionesDTO = new BuzonNotificacionesDTO();

        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        String search6 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_6);

        String search7 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_7);
        String search8 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_8);
        String search9 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_9);
        String search10 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_10);

        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        String parametro = "";

        if ("".equals(search1)) {
            buzonNotificacionesDTO.setIdNotificacion(null);
        } else if (Pattern.matches("\\d+", search1)) {
            buzonNotificacionesDTO.setIdNotificacion(Long.parseLong(search1));
        }

        if (!"".equals(search7)) {
            buzonNotificacionesDTO.setEstado(Integer.parseInt(search7));
        }
        buzonNotificacionesDTO.setNombreOperacionOrigen(search6);


        buzonNotificacionesDTO.setAsunto(search4);
        buzonNotificacionesDTO.setMensaje(search5);

        buzonNotificacionesDTO.setFechaEscritura(search8);
        buzonNotificacionesDTO.setFechaRespuesta(search9);
        buzonNotificacionesDTO.setFechaLectura(search10);


        int pageNo = (start) / length + 1;
        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            buzonNotificacionesDTO.setTamanioPagina(Integer.MAX_VALUE);
            buzonNotificacionesDTO.setPagina(0);
        } else {
            buzonNotificacionesDTO.setTamanioPagina(length);
            buzonNotificacionesDTO.setPagina(pageNo - 1);
        }

        if ("stringEstado".equals(name)) {
            name = "estado";
        }
        if ("nombreEntidad".equals(name) || "nombreOperacionOrigen".equals(name)) {
            name = "idNotificacion";
        }

        buzonNotificacionesDTO.setColumnaOrdenar(name);
        buzonNotificacionesDTO.setTipoOrden(sortDir);
        buzonNotificacionesDTO.setAdmin(0L);

        buzonNotificacionesDTO.setCodigoUsuarioDestino(usuarioSesion);
        if ("activo".equals(admin)) {
            buzonNotificacionesDTO.setCodigoUsuarioDestino(search3);
            buzonNotificacionesDTO.setAdmin(1L);
        }

        try {
            parametro = mapper.writeValueAsString(buzonNotificacionesDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            buzonNotificacionesDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, BuzonNotificacionesDTO.class);
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BUZON_NOTIFICACION_OBTENER_ADMIN, NHSPDDConstantes.TIPO_CORE);

        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<BuzonNotificacionesDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<BuzonNotificacionesDTO> dataTable = new DataTable<>();

        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para crear mensaje
     * @param model                       modelo necesario para la consulta
     * @param buz                         objeto BuzonNotificacionesDTO
     * @param tokenSesionSeguridad        String con información del token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion               String con información del usuario que esta realizando la consulta
     * @param redirectAttributes          atributos necesarios para la consulta
     * @return ruta que contenga REDIRECT_CONSULTAR_BUZON
     */
    @PostMapping("/crear_mensaje")
    public String crear(Model model, BuzonNotificacionesDTO buz,
                        @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                        @ModelAttribute("usuarioSesion") String usuarioSesion, RedirectAttributes redirectAttributes) {
        String parametro = "";

        buz.setToken(tokenSesionSeguridad);
        buz.setCodigoUsuarioOrigina(usuarioSesion);
        model.addAttribute("buzonMensaje", new BuzonNotificacionesDTO());
        buzonRest.agregarUsuario(usuarioSesion);
        try {
            parametro = mapper.writeValueAsString(buz);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, buz.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, BuzonNotificacionesController.class);
        }

        buzonRest.post(parametro, new ParameterizedTypeReference<BuzonNotificacionesDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BUZON_NOTIFICACION_CREAR_BUZON, NHSPDDConstantes.TIPO_CORE);
        redirectAttributes.addFlashAttribute("messageExito", "Se ha creado el mensaje con exito");

        return REDIRECT_CONSULTAR_BUZON;

    }

    /**
     * Implementación del metodo para leer mensaje
     * @param idNotificacion    Long que contiene el identificador de la notificación
     * @return objeto buzonRest con la información correspondiente
     */
    @GetMapping("/leerMensaje/{idNotificacion}")
    @ResponseBody
    public BuzonNotificacionesDTO leerInformativo(@PathVariable("idNotificacion") Long idNotificacion) {
        return buzonRest.get(NHSPDDConstantes.CORE_CONTROLLER_BUZON_NOTIFICACION_LEER_INFORMATIVO + idNotificacion, new ParameterizedTypeReference<BuzonNotificacionesDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar buzon de notificaciones
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/buzonnotificacionescontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
