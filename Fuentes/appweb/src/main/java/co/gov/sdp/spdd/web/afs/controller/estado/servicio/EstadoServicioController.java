package co.gov.sdp.spdd.web.afs.controller.estado.servicio;

import co.gov.sdp.nhspdd.common.dto.EstadoServicioDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.icontroller.estado.servicio.IEstadoServicioController;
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
 * Clase que maneja las peticiones e implementa los metodos del controlador estado de servicio
 * @author Raul londono Murillo
 * @version 1.0 07/02/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class EstadoServicioController implements IEstadoServicioController {


    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Implementación del metodo para consultar estados de servicios
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String con información del token session de seguridad
     * @param usuarioSesion                 String con información del usuario de sesión
     * @param codigoEntidadUsuario          String con información del codigo de entidad del usuario
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto
     * @param nombreUsuarioSesion           String con información del nombre del usuario de sesión
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que le corresponda NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/consultar_estado_servicio")
    public String consultarServicio(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                    @ModelAttribute("usuarioSesion") String usuarioSesion,
                                    @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                    @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                    @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
                                    RedirectAttributes redirectAttributes) {

        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null &&
                    request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {
                return "afs/servicios-web/consultar-sw";
            }

        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;

    }

    /**
     * Implementación del metodo para consultar estados de servicios por página
     * @param draw 			    	int que sirve para ejecutar la consulta
     * @param start 		    	int que sirve para ejecutar la consulta
     * @param length 		    	int que sirve para ejecutar la consulta
     * @param req 				    respuesta http del servidor
     * @return una respuesta HTTP con la informacion de la lista de estados de servicios
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaEstadoServicioByPage")
    public ResponseEntity listarEstadoServicio(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                               @RequestParam("length") int length, HttpServletRequest req) {

        EstadoServicioDTO estadoServicioDTO = new EstadoServicioDTO();
        String parametro = "";
        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);

        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        estadoServicioDTO.setColumnaOrdenar(name);
        estadoServicioDTO.setTipoOrden(sortDir);

        estadoServicioDTO.setEstadoSolicitud(search3);
        estadoServicioDTO.setFechaRespuesta(search4);
        estadoServicioDTO.setFechaSolicitud(search2);
        estadoServicioDTO.setNombreServicio(search0);
        estadoServicioDTO.setTarea(search1);

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            estadoServicioDTO.setTamanioPagina(Integer.MAX_VALUE);
            estadoServicioDTO.setPagina(0);
        } else {
            estadoServicioDTO.setTamanioPagina(length);
            estadoServicioDTO.setPagina(pageNo - 1);
        }
        try {
            parametro = mapper.writeValueAsString(estadoServicioDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, estadoServicioDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EstadoServicioController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_ESTADO_DE_SERVICIO_OBTENER_TODOS, NHSPDDConstantes.TIPO_CORE);


        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<EstadoServicioDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<EstadoServicioDTO> dataTable = new DataTable<>();

        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para limpiar estado del servicio
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/estadoserviciocontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
