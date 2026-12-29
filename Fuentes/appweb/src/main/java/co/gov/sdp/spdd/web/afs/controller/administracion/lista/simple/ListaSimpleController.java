package co.gov.sdp.spdd.web.afs.controller.administracion.lista.simple;

import co.gov.sdp.nhspdd.common.dto.ArgumentoListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.simple.IListaSimpleController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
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

/**
 * Clase que maneja los metodos de peticiones get,post,put y delete de listas simples y argumentos
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "listaSimple",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ListaSimpleController implements IListaSimpleController {
    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<ArgumentoListaSimpleDTO> argumentoRest;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private ObjectMapper mapper;

    public static final String REDIRECT_EDITAR_LS = "redirect:/argumento-editar";

    /**
     * Implementacion del metodo para consultar lista simple
     * @param tokenSesionSeguridad          token session de seguridad
     * @param usuarioSesion                 usuario de sesión
     * @param codigoEntidadUsuario          codigo de entidad del usuario
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto
     * @param nombreUsuarioSesion           nombre del usuario de sesión
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/consultar-ls")
    public String consultarLs(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                              @ModelAttribute("usuarioSesion") String usuarioSesion,
                              @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                              @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                              @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
                              RedirectAttributes redirectAttributes) {

        listaGenerico.agregarToken(tokenSesionSeguridad);
        argumentoRest.agregarToken(tokenSesionSeguridad);
        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {
                return "afs/listas/consultar-ls";
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;
    }

    @PostMapping("/argumento-ls")
    @Override
    public String editarListaSimple(Model model, ListaSimpleDTO list) {

        model.addAttribute("listaSimple", list);
        return REDIRECT_EDITAR_LS;

    }

    @GetMapping("/argumento-editar")
    @Override
    public String paginaArgumentos(Model model, @ModelAttribute("listaSimple") ListaSimpleDTO idListaSimple) {

        return "afs/listas/editar-ls";
    }

    /**
     * Implementación del metodo para listar argumentos por página
     * @param draw 				int que sirve para ejecutar la consulta
     * @param start 			int que sirve para ejecutar la consulta
     * @param length 			int que sirve para ejecutar la consulta
     * @param req 				respuesta http del servidor
     * @param idListaSimple     identificador de lista simple
     * @return una respuesta HTTP con la informacion de la lista de argumentos
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    @PostMapping("/listaArgumentosByPage")
    public ResponseEntity listarArgumentos(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                           @RequestParam("length") int length, HttpServletRequest req,
                                           @ModelAttribute("listaSimple") ListaSimpleDTO idListaSimple) {
        ArgumentoListaSimpleDTO listaSimple = new ArgumentoListaSimpleDTO();
        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);
        listaSimple.setIdListaSimple(idListaSimple.getIdListaSimple());

        if ("".equals(search3)) {
            listaSimple.setEstado(null);

        } else {
            listaSimple.setEstado(Integer.parseInt(search3));
        }
        if (!("".equals(search0))) {
            listaSimple.setIdArgumento(Long.parseLong(search0));
            listaSimple.setArgumento(search1);
            listaSimple.setResultado(search2);

        } else {
            listaSimple.setArgumento(search1);
            listaSimple.setResultado(search2);

        }
        listaSimple.setColumnaOrdenar(name);

        listaSimple.setTipoOrden(sortDir);

        int pageNo = (start) / length + 1;
        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            listaSimple.setTamanioPagina(Integer.MAX_VALUE);
            listaSimple.setPagina(pageNo - 1);
        } else {
            listaSimple.setTamanioPagina(length);
            listaSimple.setPagina(pageNo - 1);
        }
        if ("stringEstado".equals(name)) {
            name = "estado";
        }
        listaSimple.setColumnaOrdenar(name);

        listaSimple.setTipoOrden(sortDir);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(listaSimple);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                    listaSimple.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ListaSimpleController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_OBTENER_ARGUMENTO_LISTA_SIMPLE,
                NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<ArgumentoListaSimpleDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<ArgumentoListaSimpleDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    @PostMapping("/crearArgumento")
    @Override
    public String crearArgumento(ArgumentoListaSimpleDTO arg, Model model, RedirectAttributes redirectAttributes,
                                 @ModelAttribute("usuarioSesion") String usuarioSesion) {
        model.addAttribute("arg", new ArgumentoListaSimpleDTO());
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(arg);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, arg.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ListaSimpleController.class);
        }
        argumentoRest.agregarUsuario(usuarioSesion);
        ArgumentoListaSimpleDTO argu = argumentoRest.post(parametro,
                new ParameterizedTypeReference<ArgumentoListaSimpleDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_REGISTRAR_ARGUMENTO_LISTA_SIMPLE,
                NHSPDDConstantes.TIPO_CORE);
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, argu.getMsgRespuesta());
        return REDIRECT_EDITAR_LS;
    }


    @PostMapping("/editar-argumento")
    @Override
    public String postEditarListaSimple(ArgumentoListaSimpleDTO argumento, Model model,
                                        RedirectAttributes redirectAttributes, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        model.addAttribute("argumento", new ArgumentoListaSimpleDTO());
        argumentoRest.agregarUsuario(usuarioSesion);
        ArgumentoListaSimpleDTO argu = argumentoRest.put(argumento, ArgumentoListaSimpleDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_MODIFICAR_ARGUMENTO_LISTA_SIMPLE,
                NHSPDDConstantes.TIPO_CORE);
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, argu.getMsgRespuesta());
        return REDIRECT_EDITAR_LS;

    }

    /**
     * Implementación del metodo para listar la query por página
     * @param draw 				int que sirve para ejecutar la consulta
     * @param start 			int que sirve para ejecutar la consulta
     * @param length 			int que sirve para ejecutar la consulta
     * @param req 				respuesta http del servidor
     * @return una respuesta HTTP con la informacion de la lista de toda la lista de la tabla
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/queryByPage")
    public ResponseEntity listAllTable(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                       @RequestParam("length") int length, HttpServletRequest req) {

        ListaSimpleDTO listaSimple = new ListaSimpleDTO();
        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);

        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        listaSimple.setNombre(search0);
        listaSimple.setDescripcion(search1);
        int pageNo = (start) / length + 1;
        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            listaSimple.setTamanioPagina(Integer.MAX_VALUE);
            listaSimple.setPagina(pageNo - 1);
        } else {
            listaSimple.setTamanioPagina(length);
            listaSimple.setPagina(pageNo - 1);
        }
        listaSimple.setColumnaOrdenar(name);

        listaSimple.setTipoOrden(sortDir);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(listaSimple);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                    listaSimple.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ListaSimpleController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_OBTENER_TODOS, NHSPDDConstantes.TIPO_CORE);
        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<ListaSimpleDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<ListaSimpleDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para limpiar lista simple
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/listasimplecontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
