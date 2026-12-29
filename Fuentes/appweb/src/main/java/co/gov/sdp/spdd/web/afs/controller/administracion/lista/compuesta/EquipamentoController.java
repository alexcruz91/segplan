package co.gov.sdp.spdd.web.afs.controller.administracion.lista.compuesta;

import javax.servlet.http.HttpServletRequest;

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

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.EquipamientoDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IEquipamentoController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos get,post,put y delete del controlador de equipamiento
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion","urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class EquipamentoController implements IEquipamentoController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<EquipamientoDTO> equipamentoDTORest;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    ObjectMapper mapper;

    /**
     * Implementaicon del metodo consultar equipamiento
     *
     * @see co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IEquipamentoController
     */
    @GetMapping("/consultar-eq")
    @Override
    public String consultarEquipamento(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                       @ModelAttribute("usuarioSesion") String usuarioSesion,
                                       @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                       @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                       @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request) {

        GenericoDTO listaSectores = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_SECTORES,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO listaCategorias = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_CATEGORIA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("sectores", listaSectores.getLstObjectsDTO());
        model.addAttribute("categorias", listaCategorias.getLstObjectsDTO());
        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null &&
                    request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {
                return "afs/listas/consultar-eq";
            }

        }

        return NHSPDDConstantes.REDIRECT_HOME;

    }

    /**
     * Implementacion del metodo crearEquipamiento
     *
     * @see co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IEquipamentoController
     */
    @PostMapping("/crear_equipamientos")
    @ResponseBody
    @Override
    public EquipamientoDTO crearEquipamento(EquipamientoDTO equipamiento,
                                            @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(equipamiento);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, equipamiento.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EquipamentoController.class);
        }
        equipamentoDTORest.agregarUsuario(usuarioSesion);
        return equipamentoDTORest.post(parametro, new ParameterizedTypeReference<EquipamientoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_POST_CREAR_EQUIPAMIENTO, NHSPDDConstantes.TIPO_CORE);


    }

    /**
     * Implementacion del metodo editarEquipamiento
     *
     * @see co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IEquipamentoController
     */
    @PostMapping("/editar_equipamientos")
    @ResponseBody
    @Override
    public EquipamientoDTO editarEquipamento(EquipamientoDTO equipamiento,
                                             @ModelAttribute("usuarioSesion") String usuarioSesion) {
        listaGenerico.agregarUsuario(usuarioSesion);
        return equipamentoDTORest.put(equipamiento, EquipamientoDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_PUT_MODIFICAR_EQUIPAMIENTO,
                NHSPDDConstantes.TIPO_CORE);

    }


    /**
     * Implementación del metodo para listar equipamiento por página
     * @param draw 			    int que sirve para ejecutar la consulta
     * @param start 	    	int que sirve para ejecutar la consulta
     * @param length 	    	int que sirve para ejecutar la consulta
     * @param req 			    respuesta http del servidor
     * @param usuarioSesion     usuario de sesión
     * @return una respuesta HTTP con la informacion de equipamientos
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    @PostMapping("/listaEquipamientoByPage")
    public ResponseEntity listarEquipamiento(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                             @RequestParam("length") int length, HttpServletRequest req,
                                             @ModelAttribute("usuarioSesion") String usuarioSesion) {

        EquipamientoDTO equipamientoDTO = new EquipamientoDTO();

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);


        if ("".equals(search5)) {
            equipamientoDTO.setEstado(null);

        } else {
            equipamientoDTO.setEstado(Integer.parseInt(search5));
        }
        if (!("".equals(search0))) {
            equipamientoDTO.setIdEquipamento(Long.parseLong(search0));
            equipamientoDTO.setNombre(search1);
            equipamientoDTO.setDescripcion(search2);
            equipamientoDTO.setNombreSector(search3);
            equipamientoDTO.setNombreCategoria(search4);
        } else {
            equipamientoDTO.setIdEquipamento(null);
            equipamientoDTO.setNombre(search1);
            equipamientoDTO.setDescripcion(search2);
            equipamientoDTO.setNombreSector(search3);
            equipamientoDTO.setNombreCategoria(search4);
        }


        int pageNo = (start) / length + 1;
        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            equipamientoDTO.setTamanioPagina(Integer.MAX_VALUE);
            equipamientoDTO.setPagina(0);
        } else {
            equipamientoDTO.setTamanioPagina(length);
            equipamientoDTO.setPagina(pageNo - 1);
        }

        switch (name) {
            case "nombreSector":
                name = "idLsSector";
                break;
            case "nombreCategoria":
                name = "idLsCategoria";
                break;
            case "idEquipamento":
                name = "idEquipamento";
                break;
            default:
//                name = "estado";
                break;

        }

        equipamientoDTO.setColumnaOrdenar(name);
        equipamientoDTO.setTipoOrden(sortDir);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(equipamientoDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, equipamientoDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EquipamentoController.class);
        }
        listaGenerico.agregarUsuario(usuarioSesion);
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_GET_OBTENER_EQUIPAMIENTOS_TODOS,
                NHSPDDConstantes.TIPO_CORE);

        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<EquipamientoDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<EquipamientoDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para limpiar equipamiento
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/equipamientocontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }


}
