package co.gov.sdp.spdd.web.afs.controller.administracion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ListaCompuestaDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.icontroller.administracion.IListaCompuestaController;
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
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;


/**
 * Clase que maneja los metodos de lista compuesta
 * @author Raul londono Murillo
 * @version 1.0 07/02/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ListaCompuestaController implements IListaCompuestaController {

    @Autowired
    private MetodosRest<GenericoDTO> rest;

    @Autowired
    private MetodosRest<ListaCompuestaDTO> listaCompuesta;


    @Autowired
    SPDDLogger spddLogger;


    @Autowired
    ObjectMapper mapper;

    /**
     * Implementacion del metodo para consultar lista compuesta
     * @param tokenSesionSeguridad          String con información del token session de seguridad
     * @param usuarioSesion                 String con información del usuario de sesión
     * @param codigoEntidadUsuario          String con información del codigo de entidad del usuario
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto
     * @param nombreUsuarioSesion           String con información del nombre del usuario de sesión
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping(NHSPDDConstantes.WEB_CONTROLLER_GET_CONSULTAR_LISTA_COMPUESTA)
    public String consultarListaCompuestaTodos(
            @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
            @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
            @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
            @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
            RedirectAttributes redirectAttributes) {


        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {

            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null &&
                    request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {
                return NHSPDDConstantes.WEB_RESOURCE_LISTA_CONSULTAR_CONTENIDO_LISTA_COMPUESTA;
            }

        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;
    }

    @GetMapping("/lista_compuesta/{id}")
    @Override
    public String consultarTablaListaCompuesta(@PathVariable(name = "id") Long id) {

        ListaCompuestaDTO tabla = listaCompuesta.get("/administracion/listacompuesta/obtener_lista/" + id,
                new ParameterizedTypeReference<ListaCompuestaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        if ("Equipamiento".equals(tabla.getTabla())) {
            return "redirect:/consultar-eq";
        }
        if ("PotProyectoInstrumento".equals(tabla.getTabla())) {
            return "redirect:/consultar-pot";
        }
        if ("Territorializacion".equals(tabla.getTabla())) {
            return "redirect:/consultar-terr";
        }
        if ("LineaDeInversion".equals(tabla.getTabla())) {
            return "redirect:/consultar-li";
        }

        if ("EstructuraMeta".equals(tabla.getTabla())) {
            return "redirect:/consultar-em";
        }
        if ("ComponenteGasto".equals(tabla.getTabla())) {
            return "redirect:/consultar-cg";
        }
        if ("CompromisoEstrategico".equals(tabla.getTabla())) {
            return "redirect:/consultar-ce";
        }
        if ("BpPreguntasViabilidad".equals(tabla.getTabla())) {
            return "redirect:/consultar-pv";
        }
        if ("PddCompetenciaAsociada".equals(tabla.getTabla())) {
            return "redirect:/consultar-competencia";
        }
        return "redirect:/consultar_lista_compuesta";
    }

    /**
     * Implementación del metodo para listar la lista compuesta por página
     * @param draw 				int que sirve para ejecutar la consulta
     * @param start 			int que sirve para ejecutar la consulta
     * @param length 			int que sirve para ejecutar la consulta
     * @param req 				respuesta http del servidor
     * @return una respuesta HTTP con la informacion de lista compuesta
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    @PostMapping("/listaCompuestaByPage")
    public ResponseEntity listarListasCompuestas(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                                 @RequestParam("length") int length, HttpServletRequest req) {

        ListaCompuestaDTO listCompuestaDTO = new ListaCompuestaDTO();

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        listCompuestaDTO.setNombre(search0);
        listCompuestaDTO.setDescripcion(search1);


        int pageNo = (start) / length + 1;
        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            listCompuestaDTO.setTamanioPagina(Integer.MAX_VALUE);
            listCompuestaDTO.setPagina(pageNo - 1);
        } else {
            listCompuestaDTO.setTamanioPagina(length);
            listCompuestaDTO.setPagina(pageNo - 1);

        }

        listCompuestaDTO.setColumnaOrdenar(name);
        listCompuestaDTO.setTipoOrden(sortDir);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(listCompuestaDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, listCompuestaDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ListaCompuestaController.class);
        }
        GenericoDTO res = rest.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_LISTAS_COMPUESTAS,
                NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<ListaCompuestaDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<ListaCompuestaDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para limpiar lista compuesta
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/listacompuestacontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
