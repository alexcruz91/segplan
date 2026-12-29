package co.gov.sdp.spdd.web.ip.controller.estructura.pd;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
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
 * Clase que maneja los metodos y las peticiones necesarias para estructura Pdd
 * @author Bryan Muñoz
 * @version 1.0 03/04/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pddDTO", "tipoPdd", "idPddAgregar",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class EstructuraPDDController {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private MetodosRest<PddNivelDTO> pddNivelRest;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    SPDDLogger spddLogger;

    private static final String ID_LS_ESTADO_FO = "idLsEstadoFo";
    private static final String TIPO_PDD = "tipoPdd";

    private static final String PDD_DTO = "pddDTO";

    /**
     * Implementación del metodo para ver estructuras pdd
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param idPdd                         String que contiene el identificador Pdd
     * @param model                         modelo necesario para la consulta
     * @return redirección a la ruta consultar-PDD
     */
    @GetMapping("/estructura-pdd/{idPdd}")
    public String verEstructurasPDD(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                    @ModelAttribute("usuarioSesion") String usuarioSesion,
                                    @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                    @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                    @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, @PathVariable("idPdd") String idPdd,
                                    Model model) {

        switch (idPdd) {
            case "1":
                model.addAttribute(TIPO_PDD, "1");
                break;
            case "2":
                model.addAttribute(TIPO_PDD, "2");
                break;
            case "3":
                model.addAttribute(TIPO_PDD, "3");
                break;
            default:
                break;
        }


        return "redirect:/consultar-PDD";
    }

    /**
     * Implementación del metodo para consultar Pdd
     * @param idPdd                         String que contiene el identificador Pdd
     * @param model                         modelo necesario para la consulta
     * @param token                         String que contiene el token de Sesion para la Seguridad de la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("consultar-PDD")
    public String consultarPdd(@ModelAttribute("tipoPdd") String idPdd, Model model,
                               @ModelAttribute("tokenSesionSeguridad") String token, @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                               HttpServletRequest request, RedirectAttributes redirectAttributes) {

        listaGenerico.agregarToken(token);

        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {

                GenericoDTO estadoPDD = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                ReglaNegocioLsDTO estadoPddBlo = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PDD_ESTADO_BLOQUEADO",
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                model.addAttribute("idLsPddBlo", estadoPddBlo.getValor());
                model.addAttribute("estadosPDD", estadoPDD.getLstObjectsDTO());
                return "ip/general/consultar-pdd.html";
            }
        }

        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;

    }

    /**
     * Implementación del metodo para listar programas compromisos
     * @param draw               int que sirve para ejecutar la consulta
     * @param start              int que indica el numero de registro donde va a retornar la consulta
     * @param length             int cantidad de registos a retornar
     * @param req                peticion http del cliente
     * @return una respuesta HTTP con la informacion de la lista de programas compromisos
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaProgramaEstructuraByPage")
    public ResponseEntity listarProgramaCompromisos(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                                    @RequestParam("length") int length, HttpServletRequest req) {

        PddDTO pddDTO = new PddDTO();

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);

        String name = "";
        String sortDir = "";
        if (req.getParameter(NHSPDDConstantes.ORDER_COLUMN) != null) {
            int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
            name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);
            sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        }

        pddDTO.setNombrePlan(search0);
        pddDTO.setNombreAlcalde(search1);
        pddDTO.setVigencia(search2);
        pddDTO.setYearInicio(search3);
        pddDTO.setYearFinal(search4);
        pddDTO.setEstadoPlan(search5);

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            pddDTO.setTamanioPagina(Integer.MAX_VALUE);
            pddDTO.setPagina(pageNo - 1);
        } else {
            pddDTO.setTamanioPagina(length);
            pddDTO.setPagina(pageNo - 1);
        }

        pddDTO.setColumnaOrdenar(name);
        pddDTO.setTipoOrden(sortDir);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pddDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EstructuraPDDController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD, NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<PddDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<PddDTO> dataTable = new DataTable<>();

        dataTable.setNumConsecutivo(res.getNumeroConsecutivo());
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para obtener niveles
     * @param model         modelo necesario para la consulta
     * @param pddDTO        objeto PddDTO
     * @return ruta que contenga NHSPDDConstantes.CORE_CONTROLLER_PETICION_REDIRECT_VER_NIVELES
     */
    @PostMapping("/obtener-niveles")
    public String obtenerNiveles(Model model, PddDTO pddDTO) {
        model.addAttribute(PDD_DTO, pddDTO);
        return NHSPDDConstantes.CORE_CONTROLLER_PETICION_REDIRECT_VER_NIVELES;

    }

    /**
     * Implementación del metodo para ver plan plurianualidad pdd
     * @param model         modelo necesario para la consulta
     * @param pddDTO        objeto PddDTO
     * @return vista ip/proyecto-formulacion-pdd/ver-proyecto-formulacion-estructura.html
     */
    @GetMapping("ver-plan-plurianualidad-pdd")
    public String verFormulacionEstructuraPdd(Model model, @ModelAttribute("pddDTO") PddDTO pddDTO) {

        return "ip/proyecto-formulacion-pdd/ver-proyecto-formulacion-estructura.html";
    }

    /**
     * Implementación del metodo para ver niveles
     * @param model             modelo necesario para la consulta
     * @param pddDTO            objeto PddDTO
     * @param idPdd             String que contiene el identificador Pdd
     * @param entidadLog        String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @return vista ip/estructura-pdd/ver-niveles.html
     */
    @GetMapping("/ver-niveles")
    public String verNiveles(Model model, @ModelAttribute("pddDTO") PddDTO pddDTO,
                             @ModelAttribute("tipoPdd") String idPdd, @ModelAttribute("codigoEntidadUsuario") String entidadLog) {

        GenericoDTO niveles = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_TODOS_PDD_NIVEL + pddDTO.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        RespuestaApiDTO<EntidadSeguridadDTO> entidad = api.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_TODOS,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                }, NHSPDDConstantes.TIPO_SEGURIDAD);

        ReglaNegocioLsDTO estadoPddFo = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FORMULACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoPddFi = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FINALIZADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoPddVi = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("pddDTOGet", pddDTO);
        model.addAttribute("nivelConsulta", niveles.getLstObjectsDTO());
        model.addAttribute(TIPO_PDD, idPdd);
        model.addAttribute("entidad", entidad.getObjetos());
        model.addAttribute("entidadLog", entidadLog);
        model.addAttribute(ID_LS_ESTADO_FO, estadoPddFo.getValor());
        model.addAttribute("idLsEstadoFi", estadoPddFi.getValor());
        model.addAttribute("idLsEstadoVi", estadoPddVi.getValor());
        return "ip/estructura-pdd/ver-niveles.html";
    }

    /**
     * Implementación del metodo para agregar pdd
     * @param model             modelo necesario para la consulta
     * @param idPddAgregar      String que contiene el identificador Pdd agregar
     * @return redirección a la ruta registrar-pdd
     */
    @GetMapping("/agregar-pdd/{idPddAgregar}")
    public String agregarPDD(Model model, @PathVariable("idPddAgregar") String idPddAgregar) {
        model.addAttribute("idPddAgregar", idPddAgregar);
        return "redirect:/registrar-pdd";

    }

    /**
     * Implementación del metodo para registrar pdd
     * @param idPddAgregar      String que contiene el identificador idPddAgregar
     * @param model             modelo necesario para la consulta
     * @return ruta ip/estructura-pdd/agregar-pdd
     */
    @GetMapping("/registrar-pdd")
    public String registrarPddGet(@ModelAttribute("idPddAgregar") String idPddAgregar, Model model) {
        GenericoDTO adoptado = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ADOPCION_PDD,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("adoptados", adoptado.getLstObjectsDTO());

        GenericoDTO niveles = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_NIVELES_PDD,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("niveles", niveles.getLstObjectsDTO());

        GenericoDTO avanceSgr = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_OPCION_AVANCE_SGR,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO estado = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        ReglaNegocioLsDTO estadoPddFo = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FORMULACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute(ID_LS_ESTADO_FO, estadoPddFo.getValor());
        model.addAttribute("avanceSgr", avanceSgr.getLstObjectsDTO());
        model.addAttribute("estado", estado.getLstObjectsDTO());
        model.addAttribute(PDD_DTO, new PddDTO());
        model.addAttribute("idPddAgregar", idPddAgregar);

        return "ip/estructura-pdd/agregar-pdd";
    }

    /**
     * Implementación del metodo para crear PDD
     * @param pdd                       objeto PddDTO
     * @param model                     modelo necesario para la consulta
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param idPdd                     Long que contiene el identificador del Pdd
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return redirección a la ruta registrar-pdd
     */
    @PostMapping("/crearPddPost")
    public String crearPDD(PddDTO pdd, Model model, RedirectAttributes redirectAttributes,
                           @ModelAttribute("tipoPdd") String idPdd, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        if (pdd.getFechaActo().equals("")) {
            pdd.setFechaActo(null);
        }
        try {
            parametro = mapper.writeValueAsString(pdd);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pdd.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EstructuraPDDController.class);
        }
        pddRest.agregarUsuario(usuarioSesion);

        PddDTO componente = pddRest.post(parametro, new ParameterizedTypeReference<PddDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD, NHSPDDConstantes.TIPO_CORE);
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, componente.getMsgRespuesta());
        return "redirect:/registrar-pdd";
    }

    /**
     * Implementación del metodo para modificar Pdd post
     * @param pdd                       objeto PddDTO
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return redirección a la ruta modificar-pdd
     */
    @PostMapping("/modificarPddPost")
    public String modificarPddPost(PddDTO pdd, RedirectAttributes redirectAttributes,
                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {
        if ("".equals(pdd.getFechaActo())) {
            pdd.setFechaActo(null);
        }
        pddRest.agregarUsuario(usuarioSesion);
        PddDTO componente = pddRest.put(pdd, PddDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD, NHSPDDConstantes.TIPO_CORE);
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, componente.getMsgRespuesta());

        return "redirect:/modificar-pdd";

    }

    /**
     * Implementación del metodo para editar pdd
     * @param model     modelo necesario para la consulta
     * @param pdd       objeto PddDTO
     * @return redirección a la ruta modificar-pdd
     */
    @PostMapping("/modificar-pdd-post")
    public String editarPDD(Model model, PddDTO pdd) {
        model.addAttribute(PDD_DTO, pdd);
        return "redirect:/modificar-pdd";
    }

    /**
     * Implementación del metodo para modificar pdd
     * @param model     modelo necesario para la consulta
     * @param pdd       objeto PddDTO
     * @return ruta ip/estructura-pdd/editar-pdd
     */
    @GetMapping("/modificar-pdd")
    public String getModificarPdd(Model model, @ModelAttribute("pddDTO") PddDTO pdd) {
        GenericoDTO adoptado = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ADOPCION_PDD,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO niveles = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_NIVELES_PDD,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO avanceSgr = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_OPCION_AVANCE_SGR,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO estado = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsNivel2 = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + "PDD_CANTIDAD_NIVELES_2",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        ReglaNegocioLsDTO estadoPddVigente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoPddFo = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FORMULACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("adoptados", adoptado.getLstObjectsDTO());
        model.addAttribute("niveles", niveles.getLstObjectsDTO());
        model.addAttribute("avanceSgr", avanceSgr.getLstObjectsDTO());
        model.addAttribute("estado", estado.getLstObjectsDTO());
        model.addAttribute(PDD_DTO, pdd);
        model.addAttribute("estadoVigente", estadoPddVigente.getValor());
        model.addAttribute("llaveIdNivel2", idLsNivel2.getValor());
        model.addAttribute(ID_LS_ESTADO_FO, estadoPddFo.getValor());

        return "ip/estructura-pdd/editar-pdd";
    }

    /**
     * Implementación del metodo para agregar editar Pdd Niveles
     * @param pddNivel                  objeto PddNivelDTO
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return ruta que contenga NHSPDDConstantes.CORE_CONTROLLER_PETICION_REDIRECT_VER_NIVELES
     */
    @PostMapping("/agregar-editar-PddNiveles")
    public String agregarEditarPddNiveles(PddNivelDTO pddNivel, RedirectAttributes redirectAttributes,
                                          @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddNivel);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pddNivel.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EstructuraPDDController.class);
        }
        pddNivelRest.agregarUsuario(usuarioSesion);
        PddNivelDTO niveles = pddNivelRest.post(parametro, new ParameterizedTypeReference<PddNivelDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_NIVEL, NHSPDDConstantes.TIPO_CORE);

        redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, niveles.getMsgRespuesta());

        return NHSPDDConstantes.CORE_CONTROLLER_PETICION_REDIRECT_VER_NIVELES;
    }

    /**
     * Implementación del metodo para copiar estructura
     * @param pdl                       objeto PdlDTO
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param entidad                   String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return ruta que contenga NHSPDDConstantes.CORE_CONTROLLER_PETICION_REDIRECT_VER_NIVELES
     */
    @PostMapping("/copiar-estructura")
    public String copiarEstructuraPddaPdl(PdlDTO pdl, RedirectAttributes redirectAttributes,
                                          @ModelAttribute("codigoEntidadUsuario") String entidad,
                                          @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pdl);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pdl.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EstructuraPDDController.class);
        }
        listaGenerico.agregarUsuario(usuarioSesion);
        GenericoDTO copia = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_COPIAR_ESTRUCTURA_DE_PDD_A_PDL, NHSPDDConstantes.TIPO_CORE);

        redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, copia.getMsgRespuesta());
        return NHSPDDConstantes.CORE_CONTROLLER_PETICION_REDIRECT_VER_NIVELES;
    }

    /**
     * Implementación del metodo para limpiar estructura pdd
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/estructurapddcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
