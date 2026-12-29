package co.gov.sdp.spdd.web.ip.controller.temas.transversales;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PddSubtemaEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddSubtemaTransversalDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTemaTransversalDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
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
 * Clase que maneja los metodos y las peticiones necesarias para los temas transversales
 * @author eleal@sumset.com
 * @version 1.0 21/07/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pddDTO", "tipoPdd", "idPddAgregar",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class TemasTransversalesController {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddTemaTransversalDTO> restPddTemaTransversal;

    @Autowired
    private MetodosRest<PddSubtemaEntidadDTO> restPddSubtemaEntidad;

    @Autowired
    private MetodosRest<PddSubtemaTransversalDTO> restPddSubTemaTransversal;

    @Autowired
    private MetodosRest<RespuestaDTO> restRespuesta;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    /**
     * Implementación del metodo para obtener temas transversales
     * @param model         modelo necesario para la consulta
     * @param pddDTO        objeto PddDTO
     * @return vista ip/temas-transversales/ver-temas-transversales.html
     */
    @PostMapping("/obtener-temas-transversales")
    public String obtenerTemasTransversales(Model model, PddDTO pddDTO) {
        ReglaNegocioLsDTO estadoPddFi = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FINALIZADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("idLsEstadoFi", estadoPddFi.getValor());
        model.addAttribute("pddDTO", pddDTO);
        return "ip/temas-transversales/ver-temas-transversales.html";
    }

    /**
     * Implementación del metodo para ver temas transversales
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param model                         modelo necesario para la consulta
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios
     *                                      para la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/ver-temas-transversales")
    public String verTemasTransversales(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                        @ModelAttribute("usuarioSesion") String usuarioSesion,
                                        @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                        @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                        @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, Model model, RedirectAttributes redirectAttributes,
                                        HttpServletRequest request) {


        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null &&
                    request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {

                GenericoDTO estadoPDD = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                ReglaNegocioLsDTO estadoPddBlo = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PDD_ESTADO_BLOQUEADO",
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);


                model.addAttribute("estadosPDD", estadoPDD.getLstObjectsDTO());
                model.addAttribute("idLsEstadoBlo", estadoPddBlo.getValor());
                return "ip/temas-transversales/consultar-temas-transversales.html";
            }

        }

        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;

    }

    /**
     * Implementación del metodo para el filtro de ordenamiento
     * @param sortableCol       Int con la información del sortableCol
     * @return ruta correspondiente
     */
    private String filtroOrdenamiento(int sortableCol) {
        return NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA;
    }

    /**
     * Implementación del metodo para listar temas transversales
     * @param draw                  int que sirve para ejecutar la consulta
     * @param start                 int que indica el numero de registro donde va a retornar la consulta
     * @param length                int cantidad de registos a retornar
     * @param req                   peticion http del cliente
     * @param idPlanDesarrollo      Long que contiene el identificador del plan de desarrollo
     * @return un objeto de tipo ResponseEntity con la informacion solicitada
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaTemasByPage/{idPlanDesarrollo}")
    public ResponseEntity listarTemasTransversales(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                                   @RequestParam("length") int length, HttpServletRequest req,
                                                   @PathVariable("idPlanDesarrollo") Long idPlanDesarrollo) {

        PddTemaTransversalDTO pddTemaTrasversalDTO = new PddTemaTransversalDTO();
        pddTemaTrasversalDTO.setIdPlanDesarrollo(idPlanDesarrollo);

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(filtroOrdenamiento(sortableCol));

        if (search0.equals("")) {
            pddTemaTrasversalDTO.setDescripcion(null);
        } else {
            pddTemaTrasversalDTO.setDescripcion(search0);
        }

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            pddTemaTrasversalDTO.setTamanioPagina(Integer.MAX_VALUE);
            pddTemaTrasversalDTO.setPagina(0);
        } else {
            pddTemaTrasversalDTO.setTamanioPagina(length);
            pddTemaTrasversalDTO.setPagina(pageNo - 1);
        }

        pddTemaTrasversalDTO.setColumnaOrdenar(name);
        pddTemaTrasversalDTO.setTipoOrden(sortDir);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddTemaTrasversalDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_CONSULTAR_TODOS_PDD_TEMA_TRANSVERSAL_POR_FILTRO,
                NHSPDDConstantes.TIPO_CORE);

        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<PddTemaTransversalDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<PddTemaTransversalDTO> dataTable = new DataTable<>();

        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para listar subtemas transversales de forma paginada
     * @param draw          int que sirve para ejecutar la consulta
     * @param start         int que indica el numero de registro donde va a retornar la consulta
     * @param length        int cantidad de registos a retornar
     * @param req           peticion http del cliente
     * @param idTema        Long que contiene el identificador del tema
     * @return una respuesta HTTP con la informacion de la lista de subtemas
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaSubTemasByPage/{idTema}")
    public ResponseEntity listarSubTemasTransversales(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                                      @RequestParam("length") int length, HttpServletRequest req, @PathVariable("idTema") Long idTema) {

        PddSubtemaTransversalDTO pddTemaTrasversalDTO = new PddSubtemaTransversalDTO();
        pddTemaTrasversalDTO.setIdTema(idTema);

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(filtroOrdenamiento(sortableCol));

        if (search0.equals("")) {
            pddTemaTrasversalDTO.setDescripcion(null);
        } else {
            pddTemaTrasversalDTO.setDescripcion(search0);
        }

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            pddTemaTrasversalDTO.setTamanioPagina(Integer.MAX_VALUE);
            pddTemaTrasversalDTO.setPagina(0);
        } else {
            pddTemaTrasversalDTO.setTamanioPagina(length);
            pddTemaTrasversalDTO.setPagina(pageNo - 1);
        }

        pddTemaTrasversalDTO.setColumnaOrdenar(name);
        pddTemaTrasversalDTO.setTipoOrden(sortDir);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddTemaTrasversalDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_CONSULTAR_TODOS_PDD_SUBTEMA_TRANSVERSAL_POR_FILTRO,
                NHSPDDConstantes.TIPO_CORE);

        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<PddTemaTransversalDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<PddTemaTransversalDTO> dataTable = new DataTable<>();

        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para obtener todos subtema entidad
     * @param idSubTema     Long que contiene el identificador del subtema
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerTodosSubTemaEntidad/{idSubTema}")
    @ResponseBody
    public GenericoDTO obtenerTodosProyeccionAniosPosteriores(@PathVariable("idSubTema") Long idSubTema) {

        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_CONSULTAR_TODOS_PDD_SUBTEMA_ENTIDAD_ID_SUBTEMA + idSubTema,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos entidades
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerTodosEntidades")
    @ResponseBody
    public GenericoDTO obtenerTodosEntidades() {

        return listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_OBTENER_TODAS_LAS_ENTIDADES_ORDEN_DESC,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar tema transversal
     * @param peticion          objeto PddTemaTransversalDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPddTemaTransversal con la información correspondiente
     */
    @PostMapping("/registrarTemaTransversal")
    @ResponseBody
    public PddTemaTransversalDTO registrarTemaTransversal(PddTemaTransversalDTO peticion,
                                                          @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        restPddTemaTransversal.agregarUsuario(usuarioSesion);
        return restPddTemaTransversal.post(parametro, new ParameterizedTypeReference<PddTemaTransversalDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_TEMA_TRANSVERSAL, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para registrar subtema entidad
     * @param peticion          objeto PddSubtemaEntidadDTO con la información correspondiente
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPddSubtemaEntidad con la información correspondiente
     */
    @PostMapping("/registrarSubtemaEntidad")
    @ResponseBody
    public PddSubtemaEntidadDTO registrarSubtemaEntidad(PddSubtemaEntidadDTO peticion,
                                                        @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        restPddSubtemaEntidad.agregarUsuario(usuarioSesion);
        return restPddSubtemaEntidad.post(parametro, new ParameterizedTypeReference<PddSubtemaEntidadDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_SUBTEMA_ENTIDAD, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para registrar subtema transversal
     * @param peticion          objeto PddSubtemaTransversalDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPddSubTemaTransversal con la información correspondiente
     */
    @PostMapping("/registrarSubTemaTransversal")
    @ResponseBody
    public PddSubtemaTransversalDTO registrarSubTemaTransversal(PddSubtemaTransversalDTO peticion,
                                                                @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        restPddSubTemaTransversal.agregarUsuario(usuarioSesion);
        return restPddSubTemaTransversal.post(parametro, new ParameterizedTypeReference<PddSubtemaTransversalDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_SUBTEMA_TRANSVERSAL,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para modificar tema transversal
     * @param peticion          objeto PddTemaTransversalDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPddTemaTransversal con la información correspondiente
     */
    @PostMapping("/modificarTemaTransversal")
    @ResponseBody
    public PddTemaTransversalDTO modificarTemaTransversal(PddTemaTransversalDTO peticion,
                                                          @ModelAttribute("usuarioSesion") String usuarioSesion) {

        restPddTemaTransversal.agregarUsuario(usuarioSesion);
        return restPddTemaTransversal.put(peticion, PddTemaTransversalDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_TEMA_TRANSVERSAL,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para modificar subtema transversal
     * @param peticion          objeto PddSubtemaTransversalDTO con la información correspondiente
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPddSubTemaTransversal con la información correspondiente
     */
    @PostMapping("/modificarSubTemaTransversal")
    @ResponseBody
    public PddSubtemaTransversalDTO modificarSubTemaTransversal(PddSubtemaTransversalDTO peticion,
                                                                @ModelAttribute("usuarioSesion") String usuarioSesion) {

        restPddSubTemaTransversal.agregarUsuario(usuarioSesion);
        return restPddSubTemaTransversal.put(peticion, PddSubtemaTransversalDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_SUBTEMA_TRANSVERSAL,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para modificar subtema entidad
     * @param peticion          objeto PddSubtemaEntidadDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPddSubtemaEntidad con la información correspondiente
     */
    @PostMapping("/modificarSubtemaEntidad")
    @ResponseBody
    public PddSubtemaEntidadDTO modificarSubtemaEntidad(PddSubtemaEntidadDTO peticion,
                                                        @ModelAttribute("usuarioSesion") String usuarioSesion) {

        restPddSubtemaEntidad.agregarUsuario(usuarioSesion);
        return restPddSubtemaEntidad.put(peticion, PddSubtemaEntidadDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_SUBTEMA_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para eliminar tema transversal
     * @param idTema            Long que contiene el identificador del tema
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPddTemaTransversal con la información correspondiente
     */
    @GetMapping("/eliminarTemaTransversal/{idTema}")
    @ResponseBody
    public PddTemaTransversalDTO eliminarTemaTransversal(@PathVariable("idTema") Long idTema,
                                                         @ModelAttribute("usuarioSesion") String usuarioSesion) {

        restPddTemaTransversal.agregarUsuario(usuarioSesion);
        return restPddTemaTransversal.delete("/ipplandistrital/eliminar_pdd_tema_transversal/" + idTema,
                new ParameterizedTypeReference<PddTemaTransversalDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para eliminar subtema transversal
     * @param idSubTema         Long que contiene el identificador del subtema
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPddSubTemaTransversal con la información correspondiente
     */
    @GetMapping("/eliminarSubTemaTransversal/{idSubTema}")
    @ResponseBody
    public PddSubtemaTransversalDTO eliminarSubTemaTransversal(@PathVariable("idSubTema") Long idSubTema,
                                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {

        restPddSubTemaTransversal.agregarUsuario(usuarioSesion);
        return restPddSubTemaTransversal.delete("/ipplandistrital/eliminar_pdd_subtema_transversal/" + idSubTema,
                new ParameterizedTypeReference<PddSubtemaTransversalDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para eliminar sub tema entidad
     * @param peticion          objeto PddSubtemaEntidadDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPddSubtemaEntidad con la información correspondiente
     */
    @PostMapping("/eliminarSubtemaEntidad")
    @ResponseBody
    public PddSubtemaEntidadDTO eliminarSubtemaEntidad(PddSubtemaEntidadDTO peticion,
                                                       @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        restPddSubtemaEntidad.agregarUsuario(usuarioSesion);
        return restPddSubtemaEntidad.post(parametro, new ParameterizedTypeReference<PddSubtemaEntidadDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_SUBTEMA_ENTIDAD, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para lista programa compromisos temas transversales de forma paginada
     * @param draw               int que sirve para ejecutar la consulta
     * @param start              int que indica el numero de registro donde va a retornar la consulta
     * @param length             int cantidad de registos a retornar
     * @param req                peticion http del cliente
     * @return una respuesta HTTP con la informacion de la lista correspondiente
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping(value = "/listaProgramaCompromisosTemasTransversalesByPage")
    public ResponseEntity listarProgramaCompromisosTemasTransversales(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                                                      @RequestParam("length") int length, HttpServletRequest req) {

        PddDTO pddDTO = new PddDTO();

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(filtroOrdenamiento(sortableCol));

        validarCamposListarTemasTransversales(pddDTO, search0, search1, search2, search3, search4, search5);


        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            pddDTO.setTamanioPagina(Integer.MAX_VALUE);
            pddDTO.setPagina(0);
        } else {
            pddDTO.setTamanioPagina(length);
            pddDTO
                    .setPagina(pageNo - 1);
        }

        pddDTO.setColumnaOrdenar(name);
        pddDTO.setTipoOrden(sortDir);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD,
                NHSPDDConstantes.TIPO_CORE);

        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<PddDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<PddDTO> dataTable = new DataTable<>();

        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para validar campos listar temas transversales
     * @param pddDTO        objeto PddDTO
     * @param search0       String que contiene search uno (0)
     * @param search1       String que contiene search uno (1)
     * @param search2       String que contiene search dos (2)
     * @param search3       String que contiene search tres (3)
     * @param search4       String que contiene search cuatro (4)
     * @param search5       String que contiene search cinco (5)
     */
    private void validarCamposListarTemasTransversales(
            PddDTO pddDTO, String search0, String search1, String search2, String search3, String search4, String search5) {
        if (search0.equals("")) {
            pddDTO.setNombrePlan(null);
        } else {
            pddDTO.setNombrePlan(search0);
        }
        if (search1.equals("")) {
            pddDTO.setNombreAlcalde(null);
        } else {
            pddDTO.setNombreAlcalde(search1);
        }
        if (search2.equals("")) {
            pddDTO.setVigencia(null);
        } else {
            pddDTO.setVigencia(search2);
        }
        if (search3.equals("")) {
            pddDTO.setYearInicio(null);
        } else {
            pddDTO.setYearInicio(search3);
        }
        if (search4.equals("")) {
            pddDTO.setYearFinal(null);
        } else {
            pddDTO.setYearFinal(search4);
        }
        if (search5.equals("")) {
            pddDTO.setEstadoPlan(null);
        } else {
            pddDTO.setEstadoPlan(search5);
        }
    }

    /**
     * Implementación del metodo para validacion temas y subtemas
     * @param peticion      Long que contiene la información de la peticion
     * @return objeto restRespuesta con la información correspondiente
     */
    @GetMapping("/validacion-temas-subtemas/{idPlanDesarrollo}")
    @ResponseBody
    public RespuestaDTO validacionTemasYsubtemas(@PathVariable("idPlanDesarrollo") Long peticion) {
        PddTemaTransversalDTO cuerpoTema = new PddTemaTransversalDTO();
        cuerpoTema.setIdPlanDesarrollo(peticion);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(cuerpoTema);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return restRespuesta.post(parametro, new ParameterizedTypeReference<RespuestaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDACION_PDD_TEMA_Y_SUB_TEMA, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para limpiar temas transversales
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/temastransversalescleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
