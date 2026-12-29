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
 * Clase que maneja los metodos y las peticiones necesarias para estructura Pdl
 * @author Bryan Muñoz
 * @version 1.0 22/04/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class EstructuraPDLController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;

    @Autowired
    private MetodosRest<PdlDTO> pdlRest;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private MetodosRest<ConsecutivoDTO> consecutivoRest;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    SPDDLogger spddLogger;

    private static final String AGREGAR_ATTRIBUTE = "agregar";

    /**
     * Implementación del metodo para estructura pdl
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param model                         modelo necesario para la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/estructura-pdl")
    public String verEstructurasPDL(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                    @ModelAttribute("usuarioSesion") String usuarioSesion,
                                    @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                    @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                    @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, Model model,
                                    HttpServletRequest request, RedirectAttributes redirectAttributes) {


        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {

                GenericoDTO estado = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDL,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("estadosPDD", estado.getLstObjectsDTO());
                return "ip/estructura-pdl/consultar-pdl";
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;
    }

    /**
     * Implementación del metodo para listar pdl
     * @param draw               int que sirve para ejecutar la consulta
     * @param start              int que indica el numero de registro donde va a retornar la consulta
     * @param length             int cantidad de registos a retornar
     * @param req                peticion http del cliente
     * @return una respuesta HTTP con la informacion de la lista pdl
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaPdlByPage")
    public ResponseEntity listarPDL(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                    @RequestParam("length") int length, HttpServletRequest req) {

        PdlDTO pdlDTO = new PdlDTO();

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

        pdlDTO.setNombrePlan(search0);
        pdlDTO.setNombreAlcaldeLocal(search1);
        pdlDTO.setVigencia(search2);
        pdlDTO.setYearInicio(search3);
        pdlDTO.setYearFinal(search4);
        pdlDTO.setEstadoPlan(search5);

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            pdlDTO.setTamanioPagina(Integer.MAX_VALUE);
            pdlDTO.setPagina(0);
        } else {
            pdlDTO.setTamanioPagina(length);
            pdlDTO.setPagina(pageNo - 1);
        }

        pdlDTO.setColumnaOrdenar(name);
        pdlDTO.setTipoOrden(sortDir);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pdlDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pdlDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EstructuraPDLController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_POR_FILTRO_PDL, NHSPDDConstantes.TIPO_CORE);

        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<PdlDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<PdlDTO> dataTable = new DataTable<>();

        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para agregar pdl
     * @param model                         modelo necesario para la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param entidadUsuario                String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @return ruta ip/estructura-pdl/agregar-editar-pdl
     */
    @GetMapping("/agregar-pdl")
    public String agregarPDL(Model model,
                             @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion, @ModelAttribute("codigoEntidadUsuario") String entidadUsuario) {

        RespuestaApiDTO<EntidadSeguridadDTO> entidad = api.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_TODOS,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                }, NHSPDDConstantes.TIPO_SEGURIDAD);

        GenericoDTO listaAlcadiasLocales = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ALCALDIAS_LOCALES, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO adoptado = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ADOPCION_PDD,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        GenericoDTO niveles = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_NIVELES_PDD,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        GenericoDTO avanceSgr = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_OPCION_AVANCE_SGR,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO estado = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDL,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        PddDTO pddVigente = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        ConsecutivoDTO consecutivo = new ConsecutivoDTO();
        consecutivo.setIdPlanDesarrollo(pddVigente.getIdPlanDesarrollo());
        consecutivo.setNombre(NHSPDDConstantes.CORE_CONSECUTIVO_TABLA_SPDD_PDL);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(consecutivo);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            consecutivo.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EstructuraPDLController.class);
        }
        ConsecutivoDTO numConse = consecutivoRest.post(parametro, new ParameterizedTypeReference<ConsecutivoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_OBTENER_CONSECUTIVO_PARA_PDL,
                NHSPDDConstantes.TIPO_CORE);


        ReglaNegocioLsDTO estadoPddVi = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDL_ESTADO_VIGENTE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("idLsEstadoVi", estadoPddVi.getValor());
        model.addAttribute("alcadias", listaAlcadiasLocales.getLstObjectsDTO());
        model.addAttribute("entidades", entidad.getObjetos());
        model.addAttribute("adoptados", adoptado.getLstObjectsDTO());
        model.addAttribute("niveles", niveles.getLstObjectsDTO());
        model.addAttribute("avanceSgr", avanceSgr.getLstObjectsDTO());
        model.addAttribute("estado", estado.getLstObjectsDTO());
        model.addAttribute(AGREGAR_ATTRIBUTE, AGREGAR_ATTRIBUTE);
        model.addAttribute("consecutivoPdl", numConse);

        return "ip/estructura-pdl/agregar-editar-pdl";

    }

    /**
     * Implementación del metodo para crear editar pdl
     * @param pdl                       objeto PdlDTO
     * @param model                     modelo necesario para la consulta
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return redirección a la ruta agregar-pdl
     */
    @PostMapping("/crear-editar-pdl")
    public String crearEditrPDL(PdlDTO pdl, Model model, RedirectAttributes redirectAttributes,
                                @ModelAttribute("usuarioSesion") String usuarioSesion) {
        pdlRest.agregarUsuario(usuarioSesion);
        if (pdl.getIdPlanLocal() == null) {
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(pdl);

            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pdl.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_FATAL, EstructuraPDLController.class);
            }
            PdlDTO componente = pdlRest.post(parametro, new ParameterizedTypeReference<PdlDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDL, NHSPDDConstantes.TIPO_CORE);

            redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, componente.getMsgRespuesta());

            return "redirect:/agregar-pdl";
        } else {

            PdlDTO componente = pdlRest.put(pdl, PdlDTO.class,
                    NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDL, NHSPDDConstantes.TIPO_CORE);
            redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, componente.getMsgRespuesta());
            return "redirect:/agregar-pdl";
        }
    }

    /**
     * Implementación del metodo para modificar pdl
     * @param pdl       objeto PdlDTO
     * @param model     modelo necesario para la consulta
     * @return ruta ip/estructura-pdl/agregar-editar-pdl
     */
    @PostMapping("/modificar-pdl")
    public String modificarPdl(PdlDTO pdl, Model model) {
        RespuestaApiDTO<EntidadSeguridadDTO> entidad = api.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_TODOS,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                }, NHSPDDConstantes.TIPO_SEGURIDAD);

        GenericoDTO listaAlcadiasLocales = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ALCALDIAS_LOCALES, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO adoptado = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ADOPCION_PDD,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        GenericoDTO niveles = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_NIVELES_PDD,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        GenericoDTO avanceSgr = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_OPCION_AVANCE_SGR,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO estado = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDL,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("alcadias", listaAlcadiasLocales.getLstObjectsDTO());
        model.addAttribute("entidades", entidad.getObjetos());
        model.addAttribute("adoptados", adoptado.getLstObjectsDTO());
        model.addAttribute("niveles", niveles.getLstObjectsDTO());
        model.addAttribute("avanceSgr", avanceSgr.getLstObjectsDTO());
        model.addAttribute("estado", estado.getLstObjectsDTO());
        model.addAttribute("pdlDTO", pdl);
        model.addAttribute(AGREGAR_ATTRIBUTE, "editar");


        return "ip/estructura-pdl/agregar-editar-pdl";
    }

    /**
     * Implementación del metodo para limpiar estructura pdl
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/estructuraPDLcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
