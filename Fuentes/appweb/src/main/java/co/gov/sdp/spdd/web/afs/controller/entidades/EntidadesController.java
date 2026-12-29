package co.gov.sdp.spdd.web.afs.controller.entidades;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.SectorSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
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

/**
 * Clase que maneja los metodos del controlador y maneja las peticiones necesarias para de EntidadesController
 * @author Raul londono Murillo
 * @version 1.0 07/02/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "entidad",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class EntidadesController {

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;

    @Autowired
    MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    MetodosRest<FuncionarioClaveEntidadDTO> funcionarioRest;

    @Autowired
    MetodosRest<EntidadDTO> entidadRest;

    @Autowired
    MetodosRest<RespuestaApiDTO<HistorialSectorialDTO>> hisSectorialRest;

    @Autowired
    MetodosRest<RespuestaApiDTO<HistorialAdministrativoDTO>> hisAdminRest;

    @Autowired
    MetodosRest<RespuestaApiDTO<FuncionarioClaveEntidadDTO>> funRest;

    @Autowired
    MetodosRest<RespuestaApiDTO<SectorSeguridadDTO>> sectorRest;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    SPDDLogger spddLogger;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    public static final String REDIRECT_EDITAR_ENTIDAD = "redirect:/entidad-editar";

    public static final String SECTOR_ATTRIBUTE = "sector";

    /**
     * Implementación del metodo para consultar entidad
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String con información del token session de seguridad
     * @param usuarioSesion                 String con información del usuario de sesión
     * @param codigoEntidadUsuario          String con información del codigo de entidad del usuario
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto
     * @param nombreUsuarioSesion           String con información del nombre del usuario de sesión
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que le corresponda a NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/consultar-ent")
    public String consultarEntidades(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                     @ModelAttribute("usuarioSesion") String usuarioSesion,
                                     @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                     @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                     @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
                                     RedirectAttributes redirectAttributes) {


        RespuestaApiDTO<EntidadSeguridadDTO> prueba = api.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_TODOS,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                }, NHSPDDConstantes.TIPO_SEGURIDAD);

        List<EntidadSeguridadDTO> entidades = prueba.getObjetos();
        entidades.forEach(entidad -> {
            EntidadDTO entAct = entidadRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_VALIDAR_REGISTRAR_ENTIDAD + entidad.getCodigoDistrital(),
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            entidad.setTipoPlanAccion(entAct.getStringAsociacion());
        });
        model.addAttribute("entidades", entidades);

        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {
                return "afs/entidades/consultar-ent-alc";
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;
    }

    /**
     * Implementación del metodo para crear entidad
     * @param model         modelo necesario para la consulta
     * @param entidad       objeto EntidadSeguridadDTO
     * @return ruta que le corresponda a REDIRECT_EDITAR_ENTIDAD
     */
    @PostMapping("/crear-ent")
    public String crearEntidades(Model model, EntidadSeguridadDTO entidad) {

        model.addAttribute("entidad", entidad);
        return REDIRECT_EDITAR_ENTIDAD;
    }

    /**
     * Implementación del metodo para editar entidad
     * @param model                     modelo necesario para la consulta
     * @param entidadDTO                objeto EntidadDTO
     * @param entidad                   objeto EntidadSeguridadDTO
     * @param redirectAttributes        atributos necesarios para la consulta
     * @param usuarioSesion             usuario de sesión
     * @return ruta que le corresponda a REDIRECT_EDITAR_ENTIDAD
     */
    @PostMapping("editar-ent")
    public String editarEntidad(Model model, EntidadDTO entidadDTO,
                                @ModelAttribute("entidad") EntidadSeguridadDTO entidad, RedirectAttributes redirectAttributes,
                                @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String dto = "";

        if (entidadDTO.getGestionProyectos() == null) {
            entidadDTO.setGestionProyectos(0);
        }

        entidadDTO.setCodigoEntidad(entidad.getCodigoDistrital());

        try {
            dto = mapper.writeValueAsString(entidadDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                    entidadDTO.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, EntidadesController.class);
        }
        entidadRest.agregarUsuario(usuarioSesion);
        EntidadDTO res = entidadRest.post(dto, new ParameterizedTypeReference<EntidadDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CREAR_ENTIDAD, NHSPDDConstantes.TIPO_CORE);
        redirectAttributes.addFlashAttribute("messageConfirma", res.getMsgRespuesta());
        return REDIRECT_EDITAR_ENTIDAD;
    }

    /**
     * Implementación del metodo para listar usuarios profesional
     * @return objeto GenericoDTO con la información correspondiente
     */
    @GetMapping("/listarUsuariosProfesional")
    @ResponseBody
    public GenericoDTO listarUsuariosProfesional() {
        UsuariosDTO user = new UsuariosDTO();
        user.setAplicacion("SPDD");
        user.setEntidad("");
        user.setNombreRoles(rolProfesional);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(user);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOS_POR_ROL, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para editar entidad
     * @param model         modelo necesario para la consulta
     * @param entidad       objeto EntidadSeguridadDTO
     * @return ruta afs/entidades/crear-entidad
     */
    @GetMapping("/entidad-editar")
    public String paginaEntidades(Model model, @ModelAttribute("entidad") EntidadSeguridadDTO entidad) {
        GenericoDTO funcion = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_FUNCION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO genero = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_GENERO,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO clasificacion = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_CLASIFICACION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO asociacion = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ASOCIACION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO banco = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_CONSULTAR_BANCO, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);

        EntidadDTO entAct = entidadRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_VALIDAR_REGISTRAR_ENTIDAD + entidad.getCodigoDistrital(),
                new ParameterizedTypeReference<EntidadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        UsuariosDTO user = new UsuariosDTO();
        user.setAplicacion("SPDD");
        user.setEntidad("");
        user.setNombreRoles(rolProfesional);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(user);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        GenericoDTO usuariosPlaneacion = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOS_POR_ROL, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("usuariosPlaneacion", usuariosPlaneacion.getLstObjectsDTO());
        if (entidad.getCodigoSector() != null) {
            RespuestaApiDTO<SectorSeguridadDTO> sector = sectorRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR + entidad.getCodigoSector(), new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
            }, NHSPDDConstantes.TIPO_SEGURIDAD);
            if (!sector.getObjetos().isEmpty()) {
                model.addAttribute(SECTOR_ATTRIBUTE, sector.getObjetos().get(0));
            } else {
                HistorialSectorialDTO aux = new HistorialSectorialDTO();
                aux.setDescripcion("No tiene un sector asociado");
                model.addAttribute(SECTOR_ATTRIBUTE, aux);
            }
        } else {
            HistorialSectorialDTO aux = new HistorialSectorialDTO();
            aux.setDescripcion("No tiene un sector asociado");
            model.addAttribute(SECTOR_ATTRIBUTE, aux);
        }

        RespuestaApiDTO<HistorialAdministrativoDTO> acto = hisAdminRest.get(
                "/api/historial_administrativo/consultar_acto_administrativo_por_codigo_distrital/" + entidad.getCodigoDistrital(),
                new ParameterizedTypeReference<RespuestaApiDTO<HistorialAdministrativoDTO>>() {
                }, NHSPDDConstantes.TIPO_SEGURIDAD);

        if (!acto.getObjetos().isEmpty()) {
            if (acto.getObjetos().get(0).getFechaFinal() == null) {
                model.addAttribute("acto", acto.getObjetos().get(0));
            } else {
                HistorialAdministrativoDTO auxiliar = new HistorialAdministrativoDTO();
                auxiliar.setActoAdministrativo("No tiene un acto administrativo");
                model.addAttribute("acto", auxiliar);
            }


        } else {
            HistorialAdministrativoDTO auxiliar = new HistorialAdministrativoDTO();
            auxiliar.setActoAdministrativo("No tiene un acto administrativo");
            model.addAttribute("acto", auxiliar);
        }
        ParametroGeneralDTO entidad1 = parametroRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE + NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP, new ParameterizedTypeReference<ParametroGeneralDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);


        ReglaNegocioLsDTO clasificacionEntdidad = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO funcionInt = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + "FUNCION_CONTROL_INTERNO",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        ReglaNegocioLsDTO funcionSecrePlan = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + "FUNCION_SUB_SECRETARIA_PLAN",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO funcionProfesionalSDP = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + "FUNCION_PROFESIONAL_SDP",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("sdp", entidad1);
        model.addAttribute("funcion", funcion.getLstObjectsDTO());

        model.addAttribute("clasificacionEntidad", clasificacionEntdidad.getValor());
        model.addAttribute("funcionInt", funcionInt.getValor());
        model.addAttribute("funcionSecrePlan", funcionSecrePlan.getValor());
        model.addAttribute("funcionProfesionalSdp", funcionProfesionalSDP.getValor());

        model.addAttribute("genero", genero.getLstObjectsDTO());
        model.addAttribute("asociacion", asociacion.getLstObjectsDTO());
        model.addAttribute("clasificacion", clasificacion.getLstObjectsDTO());
        model.addAttribute("banco", banco.getLstObjectsDTO());
        model.addAttribute("entAct", entAct);


        return "afs/entidades/crear-entidad";
    }

    /**
     * Implementación del metodo para crear funcionario
     * @param model                     modelo necesario para la consulta
     * @param funcionario               objeto FuncionarioClaveEntidadDTO
     * @param entidad                   objeto EntidadSeguridadDTO
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion             String con información del usuario de sesión
     * @return ruta que le corresponda a REDIRECT_EDITAR_ENTIDAD
     */
    @PostMapping("/crear-funcionario")
    public String crearFuncionario(Model model, FuncionarioClaveEntidadDTO funcionario,
                                   @ModelAttribute("entidad") EntidadSeguridadDTO entidad, RedirectAttributes redirectAttributes,
                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        funcionario.setCodigoEntidad(entidad.getCodigoDistrital());
        try {
            parametro = mapper.writeValueAsString(funcionario);
        } catch (JsonProcessingException e) {

            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                    funcionario.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, EntidadesController.class);
        }
        funcionarioRest.agregarUsuario(usuarioSesion);
        FuncionarioClaveEntidadDTO res = funcionarioRest.post(parametro, new ParameterizedTypeReference<FuncionarioClaveEntidadDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_REGISTRAR_FUNCIONARIO_CLAVE_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
        redirectAttributes.addFlashAttribute("messageFuncionario", res.getMsgRespuesta());

        return REDIRECT_EDITAR_ENTIDAD;
    }

    /**
     * Implementación del metodo para consultar funcionarios por entidad de forma paginada
     * @param draw 			    	int que sirve para ejecutar la consulta
     * @param start 		    	int que sirve para ejecutar la consulta
     * @param length 		    	int que sirve para ejecutar la consulta
     * @param req 				    respuesta http del servidor
     * @param entidad               String de entidad a consultar
     * @return una respuesta HTTP con la informacion de la lista de funcionarios por entidad
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/consultarfuncionarios/{ent}")
    public ResponseEntity listAllTable(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                       @RequestParam("length") int length, HttpServletRequest req, @PathVariable("ent") String entidad) {
        FuncionarioClaveEntidadDTO funcionario = new FuncionarioClaveEntidadDTO();
        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        funcionario.setNombreIdLsFuncion(search0);
        funcionario.setNombre(search1);
        funcionario.setCargo(search2);
        funcionario.setCorreo(search3);
        funcionario.setNombreIdLsGenero(search4);
        funcionario.setCodigoEntidad(entidad);

        int pageNo = (start) / length + 1;
        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            funcionario.setTamanioPagina(Integer.MAX_VALUE);
            funcionario.setPagina(pageNo - 1);
        } else {
            funcionario.setTamanioPagina(length);
            funcionario.setPagina(pageNo - 1);
        }
        if ("nombreIdLsFuncion".equals(name)) {
            name = "idLsFuncion";
        }
        if ("nombreIdLsGenero".equals(name)) {
            name = "idLsGenero";
        }
        funcionario.setColumnaOrdenar(name);
        funcionario.setTipoOrden(sortDir);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(funcionario);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                    funcionario.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, EntidadesController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_POR_ID_FUNCIONARIO_CLAVE_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<FuncionarioClaveEntidadDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest,
                res.getTotal());
        DataTable<FuncionarioClaveEntidadDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para editar claves de funcionarios
     * @param model                     modelo necesario para la consulta
     * @param funcionario               objeto FuncionarioClaveEntidadDTO
     * @param entidad                   objeto EntidadSeguridadDTO
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion             String con información del usuario que esta realizando la consulta
     * @return ruta que le corresponda a REDIRECT_EDITAR_ENTIDAD
     */
    @PostMapping("/editar_funcionarios_claves")
    public String editarFuncionario(Model model, FuncionarioClaveEntidadDTO funcionario,
                                    @ModelAttribute("entidad") EntidadSeguridadDTO entidad, RedirectAttributes redirectAttributes,
                                    @ModelAttribute("usuarioSesion") String usuarioSesion) {
        funcionario.setCodigoEntidad(entidad.getCodigoDistrital());

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(funcionario);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                    funcionario.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, EntidadesController.class);
        }
        funcionarioRest.agregarUsuario(usuarioSesion);
        FuncionarioClaveEntidadDTO res = funcionarioRest.post(parametro,
                new ParameterizedTypeReference<FuncionarioClaveEntidadDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_MODIFICAR_FUNCIONARIO_CLAVE_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);

        redirectAttributes.addFlashAttribute("messageFuncionario", res.getMsgRespuesta());
        return REDIRECT_EDITAR_ENTIDAD;
    }

    /**
     * Implementación del metodo para limpiar entidades
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/entidadescontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
