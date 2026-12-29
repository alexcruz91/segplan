package co.gov.sdp.spdd.web.afs.controller.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.EstructuraMetaDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IEstructurasMetaController;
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
 * Clase que implementa los metodos del controlador y maneja las peticiones de estructuraMeta
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion","urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class EstructuraMetaController implements IEstructurasMetaController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<EstructuraMetaDTO> estructuraMetaRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    private static final String REDIRECT = "redirect:/consultar-em";

    /**
     * Implementacion del metodo consultarEstructura
     *
     * @see co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IEstructurasMetaController
     */
    @GetMapping("/consultar-em")
    @Override
    public String consultarEstructura(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                      @ModelAttribute("usuarioSesion") String usuarioSesion,
                                      @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                      @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                      @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request) {


        GenericoDTO verbo = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_VERBO,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO unidadMedida = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_UNIDAD_DE_MEDIDA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        model.addAttribute("verbo", verbo.getLstObjectsDTO());
        model.addAttribute("unidadMedida", unidadMedida.getLstObjectsDTO());
        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null &&
                    request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {
                return "afs/listas/consultar-em";
            }

        }
        return NHSPDDConstantes.REDIRECT_HOME;

    }

    /**
     * Implementacion del metodo crearEstructura
     *
     * @see co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IEstructurasMetaController
     */
    @PostMapping("/crear_estructura_meta")
    @Override
    public String crearEstructura(EstructuraMetaDTO estructurasMeta, Model model, RedirectAttributes redirectAttribute,
                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {

        model.addAttribute("estructuraMeta", new EstructuraMetaDTO());
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(estructurasMeta);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, estructurasMeta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EstructuraMetaController.class);
        }
        estructuraMetaRest.agregarUsuario(usuarioSesion);
        EstructuraMetaDTO estructura = estructuraMetaRest.post(parametro, new ParameterizedTypeReference<EstructuraMetaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_POST_CREAR_ESTRUCTURA_METAS, NHSPDDConstantes.TIPO_CORE);
        redirectAttribute.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, estructura.getMsgRespuesta());
        return REDIRECT;
    }

    /**
     * Implementacion del metodo modificarEstructura
     *
     * @see co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IEstructurasMetaController
     */
    @PostMapping("/editar_estructura_meta")
    @Override
    public String modificarEstructura(EstructuraMetaDTO estructurasMeta, Model model, RedirectAttributes redirectAttribute,
                                      @ModelAttribute("usuarioSesion") String usuarioSesion) {
        model.addAttribute("estructuraMeta", new EstructuraMetaDTO());
        estructuraMetaRest.agregarUsuario(usuarioSesion);
        EstructuraMetaDTO estructura = estructuraMetaRest.put(estructurasMeta, EstructuraMetaDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_PUT_MODIFICAR_ESTRUCTURA_METAS,
                NHSPDDConstantes.TIPO_CORE);
        redirectAttribute.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, estructura.getMsgRespuesta());
        return REDIRECT;
    }

    @GetMapping("/cambiar_estado_estructura/{id}")
    @Override
    public String cambiarEstadoEstructura(@PathVariable("id") Long id) {
        estructuraMetaRest.put(null, null, "/administracion/lista_compuesta/cambiar_estado_estructura_meta/" + id,
                NHSPDDConstantes.TIPO_CORE);
        return REDIRECT;
    }

    /**
     * Implementación del metodo para listar estructura meta por página
     * @param draw 			    int que sirve para ejecutar la consulta
     * @param start 	    	int que sirve para ejecutar la consulta
     * @param length 	    	int que sirve para ejecutar la consulta
     * @param req 			    respuesta http del servidor
     * @param usuarioSesion     usuario de sesión
     * @return una respuesta HTTP con la informacion de equipamientos
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaEstructuraMetaByPage")
    public ResponseEntity listarEstructuraMeta(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                               @RequestParam("length") int length, HttpServletRequest req,
                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {

        EstructuraMetaDTO estructuraMetaDTO = new EstructuraMetaDTO();

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (!("".equals(search0))) {
            estructuraMetaDTO.setIdEstructuraMetas(Long.parseLong(search0));
            estructuraMetaDTO.setNombreVerbo(search1);
            estructuraMetaDTO.setNombreUnidadMedida(search2);
        } else {
            estructuraMetaDTO.setIdEstructuraMetas(null);
            estructuraMetaDTO.setNombreVerbo(search1);
            estructuraMetaDTO.setNombreUnidadMedida(search2);
        }

        if (!("".equals(search4))) {
            estructuraMetaDTO.setEstado(Integer.parseInt(search4));
        } else {
            estructuraMetaDTO.setEstado(null);
        }

        if (!("".equals(search3))) {
            estructuraMetaDTO.setTipo(Long.parseLong(search3));
        } else {
            estructuraMetaDTO.setTipo(null);
        }


        int pageNo = (start) / length + 1;
        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            estructuraMetaDTO.setTamanioPagina(Integer.MAX_VALUE);
            estructuraMetaDTO.setPagina(pageNo - 1);
        } else {
            estructuraMetaDTO.setTamanioPagina(length);
            estructuraMetaDTO.setPagina(pageNo - 1);
        }

        if (!("idEstructuraMetas".equals(name))) {
            switch (name) {

                case "nombreVerbo":
                    name = "idLsVerbo";
                    break;
                case "nombreUnidadMedida":
                    name = "idLsUnidadMedida";
                    break;
                case "stringTipo":
                    name = "tipo";
                    break;
                default:
                    name = "estado";
                    break;
            }
        }

        estructuraMetaDTO.setColumnaOrdenar(name);
        estructuraMetaDTO.setTipoOrden(sortDir);


        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(estructuraMetaDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, estructuraMetaDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EstructuraMetaController.class);
        }
        listaGenerico.agregarUsuario(usuarioSesion);
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_GET_OBTENER_ESTRUCTURA_METAS_TODOS,
                NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<EstructuraMetaDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<EstructuraMetaDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para limpiar estructura meta
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/estructurametacontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
