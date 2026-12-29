package co.gov.sdp.spdd.web.ip.controller.proyecto.formulacion.pdd;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbPoblacionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.administracion.lista.compuesta.ComponenteGastoController;
import co.gov.sdp.spdd.web.ip.controller.analisis.politica.IndicadorProblematicaController;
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
 * Clase que maneja los metodos y las peticiones necesarias para proyecto formulacion pdd
 *
 * @author eleal@sumset.com
 * @version 1.0 27/05/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pddDTO", "rolDetalle",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class ProyectoFormulacionPddController {

    @Autowired
    MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Value("${ROL_COORDINADOR_FORMULACION}")
    String rolCoordinadorFormulacion;

    /**
     * Implementación del metodo para ver programas formulacion
     *
     * @param token                  String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion          String que contiene informacion sobre el usuario que esta
     *                               realizando la consulta
     * @param codigoEntidadUsuario   String que contiene el codigo de Entidad del Usuario para
     *                               realizar la consulta
     * @param respuestaAutenticacion objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion    String que contiene el nombre del Usuario que esta realizando la consulta
     * @param model                  modelo necesario para la consulta
     * @param request                Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes     objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/ver-programas-formulacion")
    public String verProgramasFormulacion(@ModelAttribute("tokenSesionSeguridad") String token,
                                          @ModelAttribute("usuarioSesion") String usuarioSesion,
                                          @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                          @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                          @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, Model model,
                                          HttpServletRequest request, RedirectAttributes redirectAttributes) {

        listaGenerico.agregarToken(token);

        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {

                GenericoDTO estadoPDD = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                model.addAttribute("estadosPDD", estadoPDD.getLstObjectsDTO());
                return "ip/proyecto-formulacion-pdd/consultar-proyectos-formulacion.html";
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;

    }

    /**
     * Implementación del metodo para obtener formulación pdd
     *
     * @param model                  modelo necesario para la consulta
     * @param tokenSesionSeguridad   String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion          String que contiene informacion sobre el usuario que esta
     *                               realizando la consulta
     * @param codigoEntidadUsuario   String que contiene el codigo de Entidad del Usuario para
     *                               realizar la consulta
     * @param respuestaAutenticacion objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion    String que contiene el nombre del Usuario que esta realizando la consulta
     * @param pddDTO                 objeto PddDTO
     * @return redireccion a la ruta ver-formulacion-pdd
     */
    @PostMapping("/obtener-formulacion-pdd")
    public String obtenerFormulacionPdd(Model model,
                                        @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                        @ModelAttribute("usuarioSesion") String usuarioSesion,
                                        @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                        @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                        @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, PddDTO pddDTO) {
        model.addAttribute("pddDTO", pddDTO);
        return "redirect:/ver-formulacion-pdd";
    }

    /**
     * Implementación del metodo para ver formulacion pdd
     *
     * @param model      modelo necesario para la consulta
     * @param pddDTO     objeto PddDTO
     * @param rolDetalle Lista de roles del usuario logueado
     * @return vista ip/proyecto-formulacion-pdd/ver-proyecto-formulacion.html
     */
    @GetMapping("ver-formulacion-pdd")
    public String verFormulacionPdd(Model model, @ModelAttribute("pddDTO") PddDTO pddDTO,
                                    @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {

        int esCoordinadorFormulacion = 0;
        for (RolDetalle detalle : rolDetalle) {
            if (detalle.getAuthority().contains(rolCoordinadorFormulacion)) {
                esCoordinadorFormulacion = 1;
                break;
            }
        }

        PddDTO planSeleccionado = pddRest.get("/ipplandistrital/obtener_pdd_por_id/" + pddDTO.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO tematicasCompromiso = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_TEMATICAS_POR_ID_PLAN + pddDTO.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO compro = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDD_COMPROMISO_POR_ID_PLAN + pddDTO.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO listaVerbo = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_VERBO,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO listaUnidades = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_UNIDAD_DE_MEDIDA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO listaTipoAnualizacion = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPO_ANUALIZACION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO estadoIndicador = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_INDICADOR,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO indicadorProblematica = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDINDICADOR_CARGADO_DE_ARCHIVO_MAS_OPCION_OTROINDICADOR,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO problematicas = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICA_TODOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoPdd = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FORMULACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO anualizaSuma = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + "MP_ENT_ANUAL_SUMA",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO localizacionLocalidad = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + "LOCALIZACION_LOCALIDAD",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("listaVerbos", listaVerbo.getLstObjectsDTO());
        model.addAttribute("listaUnidades", listaUnidades.getLstObjectsDTO());
        model.addAttribute("listaTipoAnualizacion", listaTipoAnualizacion.getLstObjectsDTO());
        model.addAttribute("problematicas", problematicas.getLstObjectsDTO());
        model.addAttribute("compromisoDTO", compro.getLstObjectsDTO());
        model.addAttribute("tematicaCompromiso", tematicasCompromiso.getLstObjectsDTO());
        model.addAttribute("indicadorProblematica", indicadorProblematica.getLstObjectsDTO());
        model.addAttribute("estadoIndicador", estadoIndicador.getLstObjectsDTO());
        model.addAttribute("idLsEstadoFor", estadoPdd.getValor());
        model.addAttribute("idLsAnualizaSuma", anualizaSuma.getValor());
        model.addAttribute("idLsLocalidad", localizacionLocalidad.getValor());
        model.addAttribute("planSeleccionado", planSeleccionado); //Para validar si está en version 3 - Ajustada-Final
        model.addAttribute("esCoordinadorFormulacion", esCoordinadorFormulacion);

        return "ip/proyecto-formulacion-pdd/ver-proyecto-formulacion.html";

    }

    /**
     * Implementación del metodo para listar poblacion por identificador problematica
     *
     * @param idProblematica Long que contiene el identificador de la problematica
     * @return objeto res con la información correspondiente
     */
    @PostMapping("/listarPoblacionPorIdProblematica/{id}")
    @ResponseBody
    public GenericoDTO listarPoblacionPorIdProblematica(@PathVariable("id") Long idProblematica) {

        PddPrbPoblacionDTO pddPrbPoblacionDTO = new PddPrbPoblacionDTO();
        GenericoDTO res;
        pddPrbPoblacionDTO.setIdProblematica(idProblematica);
        pddPrbPoblacionDTO.setPagina(0);
        pddPrbPoblacionDTO.setTamanioPagina(Integer.MAX_VALUE);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddPrbPoblacionDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            pddPrbPoblacionDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
        }
        res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICAS_POBLACION_POR_ID_PROBLEMATICA,
                NHSPDDConstantes.TIPO_CORE);

        return res;

    }

    /**
     * Implementación del metodo para listar indicador problematica
     *
     * @param draw           int que sirve para ejecutar la consulta
     * @param start          int que indica el numero de registro donde va a retornar la consulta
     * @param length         int cantidad de registos a retornar
     * @param req            peticion http del cliente
     * @param idProblematica Long que contiene el identificador del la problematica
     * @return una respuesta HTTP con la informacion de la lista de los indicadores problematica
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listarIndicadorProblematicaQ/{id}")
    public ResponseEntity listarIndicadorProblematica(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                                      @RequestParam("length") int length, HttpServletRequest req, @PathVariable("id") Long idProblematica) {

        PddPrbIndicadorDTO indicador = new PddPrbIndicadorDTO();
        indicador.setIdProblematica(idProblematica);

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);
        indicador.setNombre(search0);
        indicador.setOrigen(search1);

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            indicador.setTamanioPagina(Integer.MAX_VALUE);
            indicador.setPagina(pageNo - 1);
        } else {
            indicador.setTamanioPagina(length);
            indicador.setPagina(pageNo - 1);
        }
        indicador.setColumnaOrdenar(name);
        indicador.setTipoOrden(sortDir);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(indicador);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, indicador.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IndicadorProblematicaController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_INDICADORES_DE_PROBLEMATICA_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<PddPrbIndicadorDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<PddPrbIndicadorDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para limpiar proyecto formulacion pdd
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/proyectoformulacionpddcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
