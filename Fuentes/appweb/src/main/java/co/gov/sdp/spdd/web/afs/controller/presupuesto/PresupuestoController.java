package co.gov.sdp.spdd.web.afs.controller.presupuesto;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIGlobalDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl.JustificacionesController;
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
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para PresupuestoController
 * @author Raul londono Murillo
 * @version 1.0 07/02/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class PresupuestoController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<BpProyectoInversionDTO> bpProyecto;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private MetodosRest<ParametroGeneralDTO> parametroGeneralRest;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    MetodosRest<PaAfsPOAIDTO> restPaAfsPOAIDTO;

    @Autowired
    MetodosRest<PaAfsPOAIGlobalDTO> restPaAfsPOAIGlobalDTO;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioLsRest;

    @Autowired
    private MetodosRest<EntidadDTO> restEntidadDTO;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionDTORest;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Value("${ROL_JEFE}")
    private String rolJefe;

    @Value("${ROL_OPERADOR}")
    private String rolOperador;

    @Value("${ROL_AFS}")
    private String rolAdminAfs;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Value("${ROL_GERENCIA}")
    private String rolGerenciaN2;


    public static final String REDIRECT_CONSULTA_PRE = "redirect:/consultar-info-pre";
    public static final String EXPRESION_REGULAR_NUMERO = "\\d*";
    public static final String MESSAGE = "message";
    public static final String ID_ENTIDAD = "idEntidad";
    public static final String ID_DESARROLLO = "idDesarrollo";

    private static final String CONST_PDD_VIGENTE = "pddVigente";

    @Autowired
    private MetodosRest<InformacionPresupuestalDTO> presupuestoDTORest;

    /**
     * Implementación del metodo para filtro presupuestal
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param filtro                    objeto InformacionPresupuestalDTO
     * @param model                     modelo necesario para la consulta
     * @return ruta que contenga REDIRECT_CONSULTA_PRE
     */
    @PostMapping("/filtro-presupuestal")
    public String filtroInformacionPresupuestal(RedirectAttributes redirectAttributes,
                                                InformacionPresupuestalDTO filtro, Model model) {

        PddDTO planDesarrollo = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsNivel2 = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PDD_CANTIDAD_NIVELES_2",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        redirectAttributes.addFlashAttribute(CONST_PDD_VIGENTE, planDesarrollo);
        redirectAttributes.addFlashAttribute("idLsNivel2", idLsNivel2.getValor());
        redirectAttributes.addFlashAttribute("filtro", filtro);
        return REDIRECT_CONSULTA_PRE;
    }

    /**
     * Implementación del metodo para consultar-info-pre
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios
     *                                      para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/consultar-info-pre")
    public String consultarPresupuesto(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                       @ModelAttribute("usuarioSesion") String usuarioSesion,
                                       @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                       @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                       @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
                                       RedirectAttributes redirectAttributes) {

        listaGenerico.getHeaders().add(NHSPDDConstantes.HEADER_AUTHORIZATION, NHSPDDConstantes.TOKEN_PREFIX + tokenSesionSeguridad);
        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {

                RespuestaApiDTO<EntidadSeguridadDTO> prueba = api.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_TODOS,
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        }, NHSPDDConstantes.TIPO_SEGURIDAD);

                GenericoDTO entidades = listaGenerico.get(
                        NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_TODOS,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                GenericoDTO planDesarrollo = listaGenerico.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PRESUPUESTO_GET_OBTENER_PDD_TODOS,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                ReglaNegocioLsDTO clasificacionEntidadAL = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                ReglaNegocioLsDTO clasificacionEntidadEIC = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "CLASIFICACION_EIC",
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                model.addAttribute("entidad", prueba.getObjetos());
                model.addAttribute("entidades", entidades.getLstObjectsDTO());
                model.addAttribute("planDesarrollo", planDesarrollo.getLstObjectsDTO());
                model.addAttribute("clasificacionEntidadAL", clasificacionEntidadAL.getValor());
                model.addAttribute("clasificacionEntidadEIC", clasificacionEntidadEIC.getValor());
                return "afs/presupuesto/consultar-info-pres";
            }

        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;

    }

    /**
     * Implementación del metodo para consultarPddInfoPresPorId por idPdd
     * @param idPdd     Long que contiene el identidicador de idPdd
     * @return objeto pddRest con la información correspondiente
     */
    @GetMapping("/consultarPddInfoPresPorId/{idPdd}")
    @ResponseBody
    public PddDTO consultarPddPorIdPlan(@PathVariable("idPdd") Long idPdd) {
        return pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_PDD_POR_ID + idPdd,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo listar Presupuesto por idplan y entidad de forma paginada
     * @param draw               int que sirve para ejecutar la consulta
     * @param start              int que indica el numero de registro donde va a retornar la consulta
     * @param length             int cantidad de registos a retornar
     * @param req                peticion http del cliente
     * @param idPlan             String que contiene el idPlan
     * @param entidad            String que contiene la entidad
     * @param usuarioSesion      String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return una respuesta HTTP con la informacion de la lista de presupuesto
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    @PostMapping("/listPresupuestoByPage/{idplan}/{entidad}")
    public ResponseEntity listarInformacionPresupuestal(@RequestParam("draw") int draw,
                                                        @RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req,
                                                        @PathVariable("idplan") String idPlan, @PathVariable("entidad") String entidad,
                                                        @ModelAttribute("usuarioSesion") String usuarioSesion) {

        InformacionPresupuestalDTO presupuesto = new InformacionPresupuestalDTO();

        presupuesto.setIdPlanDesarrollo(Long.parseLong(idPlan));
        presupuesto.setCodigoDistrital(entidad);

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        String search6 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_6);
        String search7 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_7);
        String search8 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_8);
        String search9 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_9);
        String search10 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_10);
        String search11 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_11);
        String search12 = req.getParameter("columns[12][search][value]");
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if ("".equals(search0)) {
            presupuesto.setYear(null);

        } else if (search0.matches(EXPRESION_REGULAR_NUMERO)) {
            presupuesto.setYear(Long.parseLong(search0));
        }

        if ("".equals(search1)) {
            presupuesto.setMes(null);
        } else if (search1.matches(EXPRESION_REGULAR_NUMERO)) {
            presupuesto.setMes(Long.parseLong(search1));
        }

        if (!"".equals(search2)) {
            presupuesto.setCodigoClasificacionPresupuestal(search2);
        } else {
            presupuesto.setCodigoClasificacionPresupuestal(null);
        }

        if (!"".equals(search5)) {
            presupuesto.setNombreProyecto(search5);
        } else {
            presupuesto.setNombreProyecto(null);
        }

        if ("".equals(search3)) {
            presupuesto.setCodigoProyecto(null);

        } else if (search3.matches(EXPRESION_REGULAR_NUMERO)) {
            presupuesto.setCodigoProyecto(Long.parseLong(search3));
        }

        if ("".equals(search4)) {
            presupuesto.setCodigoInterno(null);

        } else if (search4.matches(EXPRESION_REGULAR_NUMERO)) {
            presupuesto.setCodigoInterno(Long.parseLong(search4));
        }

        if ("".equals(search6)) {
            presupuesto.setApropiacionDefinitiva(null);
        } else if (search6.matches(EXPRESION_REGULAR_NUMERO)) {
            presupuesto.setApropiacionDefinitiva(new BigDecimal(search6));
        }

        if ("".equals(search7)) {
            presupuesto.setEjecucionVigencia(null);
        } else if (search7.matches(EXPRESION_REGULAR_NUMERO)) {
            presupuesto.setEjecucionVigencia(new BigDecimal(search7));
        }

        if ("".equals(search8)) {
            presupuesto.setGirosVigencia(null);
        } else if (search8.matches(EXPRESION_REGULAR_NUMERO)) {
            presupuesto.setGirosVigencia(new BigDecimal(search8));
        }
        if ("".equals(search9)) {
            presupuesto.setRecursosSuspendidos(null);
        } else if (search9.matches(EXPRESION_REGULAR_NUMERO)) {
            presupuesto.setRecursosSuspendidos(new BigDecimal(search9));
        }
        if ("".equals(search10)) {
            presupuesto.setConstitucionReserva(null);
        } else if (search10.matches(EXPRESION_REGULAR_NUMERO)) {
            presupuesto.setConstitucionReserva(new BigDecimal(search10));
        }
        if ("".equals(search11)) {
            presupuesto.setApropiacionReserva(null);
        } else if (search11.matches(EXPRESION_REGULAR_NUMERO)) {
            presupuesto.setApropiacionReserva(new BigDecimal(search11));
        }
        if ("".equals(search12)) {
            presupuesto.setEjecucionGiroReservas(null);
        } else if (search12.matches(EXPRESION_REGULAR_NUMERO)) {
            presupuesto.setEjecucionGiroReservas(new BigDecimal(search12));
        }

        int pageNo = (start) / length + 1;
        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            presupuesto.setTamanioPagina(Integer.MAX_VALUE);
            presupuesto.setPagina(pageNo - 1);
        } else {
            presupuesto.setTamanioPagina(length);
            presupuesto.setPagina(pageNo - 1);
        }

        if ("codigoClasificacionPresupuestal".equals(name)) {
            name = "codigoClasifPresupuestal";
        }
        switch (name) {
            case "apropiacionDefinitivaString":
                name = "apropiacionDefinitiva";
                break;
            case "ejecucionVigenciaString":
                name = "ejecucionVigencia";
                break;
            case "girosVigenciaString":
                name = "girosVigencia";
                break;
            case "recursosSuspendidosString":
                name = "recursosSuspendidos";
                break;
            case "constitucionReservaString":
                name = "constitucionReserva";
                break;
            case "apropiacionReservaString":
                name = "apropiacionReserva";
                break;
            case "ejecucionGiroReservasString":
                name = "ejecucionGiroReservas";
                break;
            default:
                break;
        }
        presupuesto.setColumnaOrdenar(name);
        presupuesto.setTipoOrden(sortDir);


        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(presupuesto);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_FATAL, PresupuestoController.class);

        }
        listaGenerico.agregarUsuario(usuarioSesion);
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PRESUPUESTO_GET_OBTENER_INFORMACION_PRESUPUESTAL_TODOS,
                NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<InformacionPresupuestalDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest,
                res.getTotal());

        DataTable<InformacionPresupuestalDTO> dataTable = new DataTable<>();

        dataTable.setApropiacionDefinitiva(res.getApropiacionDefinitivaStringSumatoria());
        dataTable.setEjecucionVigencia(res.getEjecucionVigenciaStringSumatoria());
        dataTable.setGirosVigencia(res.getGirosVigenciaStringSumatoria());
        dataTable.setRecursosSuspendidos(res.getRecursosSuspendidosStringSumatoria());
        dataTable.setConstitucionReserva(res.getConstitucionReservaStringSumatoria());
        dataTable.setApropiacionReserva(res.getApropiacionReservaStringSumatoria());
        dataTable.setEjecucionReserva(res.getEjecucionGiroReservasStringSumatoria());
        dataTable.setMensajeRespuesta(res.getMsgRespuesta());
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para crear_info_presupuestal
     * @param presupuestal          objeto InformacionPresupuestalDTO
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto presupuestoDTORest con la información correspondiente
     */
    @PostMapping("/crear_info_presupuestal")
    @ResponseBody
    public InformacionPresupuestalDTO crearInfoPresupuestal(InformacionPresupuestalDTO presupuestal,
                                                            @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(presupuestal);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                    presupuestal.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, PresupuestoController.class);
        }
        presupuestoDTORest.agregarUsuario(usuarioSesion);
        return presupuestoDTORest.post(parametro,
                new ParameterizedTypeReference<InformacionPresupuestalDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PRESUPUESTO_POST_CREAR_INFORMACION_PRESUPUESTAL,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para editar_info_presupuestal
     * @param presupuesto       objeto InformacionPresupuestalDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto presupuestoDTORest con la información correspondiente
     */
    @PostMapping("/editar_info_presupuestal")
    @ResponseBody
    public InformacionPresupuestalDTO editarInfoPresupuestal(InformacionPresupuestalDTO presupuesto,
                                                             @ModelAttribute("usuarioSesion") String usuarioSesion) {

        presupuestoDTORest.agregarUsuario(usuarioSesion);
        return presupuestoDTORest.put(presupuesto, InformacionPresupuestalDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_PRESUPUESTO_PUT_MODIFICAR_INFORMACION_PRESUPUESTAL,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar presupuesto
     * @param eliminar                  objeto InformacionPresupuestalDTO
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return ruta que contenga REDIRECT_CONSULTA_PRE
     */
    @PostMapping("/eliminar-presupuesto")
    public String eliminarInformacionPresupuestal(InformacionPresupuestalDTO eliminar,
                                                  RedirectAttributes redirectAttributes, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        presupuestoDTORest.agregarUsuario(usuarioSesion);
        InformacionPresupuestalDTO res = presupuestoDTORest.delete(
                "/presupuesto/eliminar_informacion_presupuestal/" + eliminar.getIdInfoPresupuestal(),
                new ParameterizedTypeReference<InformacionPresupuestalDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        redirectAttributes.addFlashAttribute(MESSAGE, res.getMsgRespuesta());
        redirectAttributes.addFlashAttribute(ID_ENTIDAD, eliminar.getCodigoDistrital());
        redirectAttributes.addFlashAttribute(ID_DESARROLLO, eliminar.getIdPlanDesarrollo());
        return REDIRECT_CONSULTA_PRE;
    }

    /**
     * Implementación del metodo para obtener nombre del proyecto por identificador, código e identificador del plan
     * @param id                    Long que contiene el identidicador del proyecto
     * @param codigoDistrital       String que contiene informacion sobre el codigo distrital
     * @param idPlan                Long que contiene el identidicador del plan
     * @return objeto bpProyecto con la información correspondiente
     */
    @GetMapping("/obtenerNombreProyecto/{id}/{codigo}/{idPlan}")
    @ResponseBody
    public BpProyectoInversionDTO obtenerNombreProyectoPorCodigo(@PathVariable("id") Long id,
                                                                 @PathVariable("codigo") String codigoDistrital, @PathVariable("idPlan") Long idPlan) {
        InformacionPresupuestalDTO info = new InformacionPresupuestalDTO();
        info.setCodigoDistrital(codigoDistrital);
        info.setIdPlanDesarrollo(idPlan);
        info.setCodigoProyecto(id);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(info);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_FATAL, PresupuestoController.class);

        }
        return bpProyecto.post(parametro, new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_BPPROYECTOINVERSION_PARA_INFORMACIONPRESUPUETAL,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para la cuota global
     * @param model                     modelo necesario para la consulta
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param tokenSesionSeguridad      String que contiene el token de Sesion para la Seguridad de la consulta
     * @param rolDetalle                lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @return vista afs/presupuesto/cuota-global.html
     */
    @GetMapping("/cuota-global")
    public String consultarCuotaGlobal(Model model, RedirectAttributes redirectAttributes,
                                       @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                       @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {

        boolean isAdminAfs = false;

        for (RolDetalle item : rolDetalle) {
            if (item.getAuthority().contains(rolAdminAfs)) {
                isAdminAfs = true;
                break;
            }
        }

        if (!isAdminAfs) {
            redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
            return NHSPDDConstantes.REDIRECT_HOME;
        }

        listaGenerico.agregarToken(tokenSesionSeguridad);

        PddDTO pdd = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        parametroGeneralRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                        .concat(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE),
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO listaSimpleTipoEstadoPOAI = listaGenerico.get("/administracion_lista_simple/obtener_argumento/EstadosPOAI",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioEstadoPoaiFinalizado = reglaNegocioLsRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_POAI_GLOBAL_FINALIZADO),
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioEstadoPlanDesarrolloFinalizado = reglaNegocioLsRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        .concat(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FINALIZADO),
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioEstadoPoaiCerrado = reglaNegocioLsRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_POAI_GLOBAL_CERRADO),
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        List<Long> vigenciasPDD = new ArrayList<>();
        long anioFinal = Long.parseLong(pdd.getYearFinal());
        long anioInicio = Long.parseLong(pdd.getYearInicio());
        long rangoAnios = anioFinal - anioInicio;

        for (int i = 0; i <= rangoAnios; i++) {
            vigenciasPDD.add(anioInicio + i);
        }


        model.addAttribute(CONST_PDD_VIGENTE, pdd);
        model.addAttribute("vigencias", vigenciasPDD);
        model.addAttribute("allTipoEstadoPOAI", listaSimpleTipoEstadoPOAI.getLstObjectsDTO());
        model.addAttribute("estadoFinalizadoPOAI", reglaNegocioEstadoPoaiFinalizado.getValor());
        model.addAttribute("estadoFinalizadoPlanDesarrollo", reglaNegocioEstadoPlanDesarrolloFinalizado.getValor());
        model.addAttribute("estadoCerradoPOAI", reglaNegocioEstadoPoaiCerrado.getValor());


        return "afs/presupuesto/cuota-global.html";
    }

    /**
     * Implementación del metodo para la cuota poai
     * @param model                     modelo necesario para la consulta
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param tokenSesionSeguridad      String que contiene el token de Sesion para la Seguridad de la consulta
     * @param rolDetalle                lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @return vista afs/presupuesto/cuota-poai.html
     */
    @GetMapping("/cuota-poai")
    public String consultarCuotaGlobalPoai(Model model, RedirectAttributes redirectAttributes,
                                           @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                           @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {

        boolean isAdminAfs = false;

        for (RolDetalle item : rolDetalle) {
            if (item.getAuthority().contains(rolAdminAfs)) {
                isAdminAfs = true;
                break;
            }
        }

        if (!isAdminAfs) {
            redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
            return NHSPDDConstantes.REDIRECT_HOME;
        }

        listaGenerico.agregarToken(tokenSesionSeguridad);

        PddDTO pdd = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO entidades = listaGenerico.get(
                "/papoai/obtener_entidades_cuota_poai_por_id_pdd/" + pdd.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute(CONST_PDD_VIGENTE, pdd);
        model.addAttribute("entidades", entidades.getLstObjectsDTO());

        return "afs/presupuesto/cuota-poai.html";
    }

    /**
     * Implementación del metodo para obtener_pa_afs_cuota_global
     * @param peticion      objeto PaAfsPOAIDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener_pa_afs_cuota_global")
    @ResponseBody
    public GenericoDTO obtenerTodosPaAfsGlobal(PaAfsPOAIDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAAFSPOAI_OBTENER_PA_AFS_POAI, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para eliminar cuota global por identificación
     * @param idPaPOAI          Long que contiene el identidicador de la cuota global
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPaAfsPOAIDTO con la información correspondiente
     */
    @GetMapping("/eliminar-cuota-global/{id}")
    @ResponseBody
    public PaAfsPOAIDTO eliminarCuotaGlobal(@PathVariable("id") Long idPaPOAI,
                                            @ModelAttribute("usuarioSesion") String usuarioSesion) {
        restPaAfsPOAIDTO.agregarUsuario(usuarioSesion);
        return restPaAfsPOAIDTO.delete("/paafspoai/eliminar_pa_afs_poai_cuota_global/" + idPaPOAI, new ParameterizedTypeReference<PaAfsPOAIDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para agregar cuota global
     * @param peticion          objeto PaAfsPOAIDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPaAfsPOAIDTO con la información correspondiente
     */
    @PostMapping("/agregar-cuota-global")
    @ResponseBody
    public PaAfsPOAIDTO agregarCuotaGlobal(PaAfsPOAIDTO peticion,
                                           @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        restPaAfsPOAIDTO.agregarUsuario(usuarioSesion);
        return restPaAfsPOAIDTO.post(parametro, new ParameterizedTypeReference<PaAfsPOAIDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_REGISTRAR_PA_AFS_POAI,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener_pa_afs_cuota_poai
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener_pa_afs_cuota_poai")
    @ResponseBody
    public GenericoDTO obtenerTodosPaAfsPoai() {

        PaAfsPOAIGlobalDTO peticion = new PaAfsPOAIGlobalDTO();

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_TODOS_PA_AFS_POAI_GLOGAL, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener-vigencia-afs-poai
     * @param peticion                  objeto PaAfsPOAIDTO
     * @param rolDetalle                lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param codigoEntidadUsuario      String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener-vigencia-afs-poai")
    @ResponseBody
    public GenericoDTO obtenerVigenciaPOAIGlobal(PaAfsPOAIDTO peticion,
                                                 @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle, @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario) {

        ReglaNegocioLsDTO reglaNegocioEstadoPoaiGlobalCerrado = reglaNegocioLsRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_POAI_GLOBAL_ABIERTO),
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        peticion.setIdLsEstadoPOAI(reglaNegocioEstadoPoaiGlobalCerrado.getValor());

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, PresupuestoController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAAFSPOAI_OBTENER_PA_AFS_POAI, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar-modificar-pa-afs-poai
     * @param paAfsPOAIGlobalDTO        objeto PaAfsPOAIGlobalDTO
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPaAfsPOAIGlobalDTO con la información correspondiente
     */
    @PostMapping("/registrar-modificar-pa-afs-poai")
    @ResponseBody
    public PaAfsPOAIGlobalDTO registrarModificarPaAfsPoai(PaAfsPOAIGlobalDTO paAfsPOAIGlobalDTO,
                                                          @ModelAttribute("usuarioSesion") String usuarioSesion) {
        restPaAfsPOAIGlobalDTO.agregarUsuario(usuarioSesion);
        // registrar
        if (paAfsPOAIGlobalDTO.getIdPOAIGlobal() == null) {

            String parametro = "";

            try {
                parametro = mapper.writeValueAsString(paAfsPOAIGlobalDTO);
            } catch (JsonProcessingException e) {

                e.printStackTrace();
            }

            return restPaAfsPOAIGlobalDTO.post(parametro, new ParameterizedTypeReference<PaAfsPOAIGlobalDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_REGISTRAR_PA_AFS_POAI_GLOBAL,
                    NHSPDDConstantes.TIPO_CORE);
        } else {
            return restPaAfsPOAIGlobalDTO.put(paAfsPOAIGlobalDTO, PaAfsPOAIGlobalDTO.class,
                    NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_MODIFICAR_PA_AFS_POAI_GLOBAL,
                    NHSPDDConstantes.TIPO_CORE);
        }

    }

    /**
     * Implementación del metodo para eliminar-pa-afs-poai por identificador
     * @param idPOAIGlobal      Long que contiene el identidicador para eliminar-pa-afs-poai
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPaAfsPOAIGlobalDTO con la información correspondiente
     */
    @GetMapping("/eliminar-pa-afs-poai/{id}")
    @ResponseBody
    public PaAfsPOAIGlobalDTO eliminarCuotaPoai(@PathVariable("id") Long idPOAIGlobal,
                                                @ModelAttribute("usuarioSesion") String usuarioSesion) {
        restPaAfsPOAIGlobalDTO.agregarUsuario(usuarioSesion);
        return restPaAfsPOAIGlobalDTO.delete("/paafspoai/eliminar_pa_afs_poai_global_eliminar/" + idPOAIGlobal, new ParameterizedTypeReference<PaAfsPOAIGlobalDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar presupuesto
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/presupuestocontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
