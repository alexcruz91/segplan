package co.gov.sdp.spdd.web.ip.controller.analisis.politica;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbPoblacionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbValoracionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.administracion.lista.compuesta.ComponenteGastoController;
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
 * Clase que maneja los metodos y las peticiones necesarias para análisis de politica
 *
 * @author Bryan Muñoz
 * @version 1.0 24/03/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pddDTO", "idCompromiso", "rolDetalle",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class AnalisisPoliticaController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddProblematicaDTO> problematicaRest;

    @Autowired
    private MetodosRest<PddPrbPoblacionDTO> poblacionRest;

    @Autowired
    private MetodosRest<PddPrbValoracionDTO> valoracionRest;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Value("${ROL_COORDINADOR_FORMULACION}")
    String rolCoordinadorFormulacion;

    /**
     * Implementación del metodo para consultar analisis de politica
     *
     * @param token                  String que contiene el token de Sesion para la Seguridad de la consulta
     * @param model                  modelo necesario para la consulta
     * @param respuestaAutenticacion objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param request                Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes     objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/consultar-politica")
    public String consultarAnalisisPolitica(@ModelAttribute("tokenSesionSeguridad") String token, Model model,
                                            @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                            HttpServletRequest request, RedirectAttributes redirectAttributes) {

        listaGenerico.agregarToken(token);

        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {

                GenericoDTO estadoPDD = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("estadosPDD", estadoPDD.getLstObjectsDTO());
                return "ip/analisis-politica/consultar-politica.html";
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;

    }

    /**
     * Implementación del metodo para obtener analisis de politica
     *
     * @param model  modelo necesario para la consulta
     * @param pddDTO objeto PddDTO
     * @return redirección a la ruta ver-politica
     */
    @PostMapping("/obtener-politica")
    public String obtenerAnalisisPolitica(Model model, PddDTO pddDTO) {

        model.addAttribute("pddDTO", pddDTO);
        model.addAttribute("idCompromiso", "");
        return "redirect:/ver-politica";
    }

    /**
     * Implementación del metodo para ver politica
     *
     * @param model        modelo necesario para la consulta
     * @param pddDTO       objeto PddDTO
     * @param rolDetalle   Lista de roles del usuario logueado
     * @param idCompromiso String que contiene información del compromiso
     * @return vista ip/analisis-politica/ver-compromisos-politica.html
     */
    @GetMapping("/ver-politica")
    public String verPolitica(Model model, @ModelAttribute("pddDTO") PddDTO pddDTO,
                              @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                              @ModelAttribute("idCompromiso") String idCompromiso) {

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

        GenericoDTO localizacion = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_LOCALIZACION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO localidades = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_LOCALIDAD,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        GenericoDTO listaCompetencias = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODAS_PDD_COMPETENCIAS_ASOCIADAS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO sectores = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_SECTORES,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO dimensiones = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_DIMENSION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO problematicas = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICA_TODOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO indicadorProblematica = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDINDICADOR_CARGADO_DE_ARCHIVO,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO todosUpzUpr = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_TODAS_UPZ_UPR,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoPlanFo = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FORMULACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoPlanFi = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FINALIZADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoPlanVi = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO localizacionLocalizacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "LOCALIZACION_LOCALIDAD",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO localizacionDistrital = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "LOCALIZACION_DISTRITAL",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        ReglaNegocioLsDTO todasUpr = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "TODAS_UPR",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO todasUpz = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "TODAS_UPZ",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("idLsEstadoPlanFo", estadoPlanFo.getValor());
        model.addAttribute("idLsEstadoPlanFi", estadoPlanFi.getValor());
        model.addAttribute("idLsEstadoPlanVi", estadoPlanVi.getValor());
        model.addAttribute("localizacionLocal", localizacionLocalizacion.getValor());
        model.addAttribute("localizacionDistrital", localizacionDistrital.getValor());
        model.addAttribute("idLsTodasUpr", todasUpr.getValor());
        model.addAttribute("idLsTodasUpz", todasUpz.getValor());

        model.addAttribute("listUpzUprTodos", todosUpzUpr.getLstObjectsDTO());
        model.addAttribute("compromisoDTO", compro.getLstObjectsDTO());
        model.addAttribute("tematicaCompromiso", tematicasCompromiso.getLstObjectsDTO());
        model.addAttribute("localizacion", localizacion.getLstObjectsDTO());
        model.addAttribute("localidades", localidades.getLstObjectsDTO());

        model.addAttribute("problematicas", problematicas.getLstObjectsDTO());
        model.addAttribute("competencias", listaCompetencias.getLstObjectsDTO());
        model.addAttribute("sectores", sectores.getLstObjectsDTO());
        model.addAttribute("dimensiones", dimensiones.getLstObjectsDTO());

        model.addAttribute("listaIndicadorProblematica", indicadorProblematica.getLstObjectsDTO());
        model.addAttribute("planSeleccionado", planSeleccionado); //Para validar si está en version 3 - Ajustada-Final
        model.addAttribute("esCoordinadorFormulacion", esCoordinadorFormulacion);

        return "ip/analisis-politica/ver-compromisos-politica.html";
    }

    /**
     * Implementación del metodo para agregar problematica
     *
     * @param pddProblematicaDTO objeto PddProblematicaDTO
     * @param usuarioSesion      String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto problematicaRest con la información correspondiente
     */
    @PostMapping("/agregar-problematica")
    @ResponseBody
    public PddProblematicaDTO agregarProblematica(PddProblematicaDTO pddProblematicaDTO,
                                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddProblematicaDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, AnalisisPoliticaController.class);
        }
        problematicaRest.agregarUsuario(usuarioSesion);
        return problematicaRest.post(parametro,
                new ParameterizedTypeReference<PddProblematicaDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_PROBLEMATICA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar problematicas por identificador del compromiso
     *
     * @param idCompromiso Long que contiene el identificador del compromiso
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-problematicas/{id}")
    @ResponseBody
    public GenericoDTO consultarProblematicas(@PathVariable("id") Long idCompromiso) {

        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PROBLEMATICA_POR_ID_COMPROMISO + idCompromiso,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar problematica
     *
     * @param pddProblematicaDTO objeto PddProblematicaDTO
     * @param usuarioSesion      String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto problematicaRest con la información correspondiente
     */
    @PostMapping("/modificar-problematica")
    @ResponseBody
    public PddProblematicaDTO modificarProblematica(PddProblematicaDTO pddProblematicaDTO,
                                                    @ModelAttribute("usuarioSesion") String usuarioSesion) {
        problematicaRest.agregarUsuario(usuarioSesion);
        return problematicaRest.put(pddProblematicaDTO, PddProblematicaDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_PROBLEMATICA, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar problematica de reconocimiento
     *
     * @param pddProblematicaDTO objeto PddProblematicaDTO
     * @param usuarioSesion      String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto problematicaRest con la información correspondiente
     */
    @PostMapping("/modificar-problematica-reconocimiento")
    @ResponseBody
    public PddProblematicaDTO modificarProblematicaReconocimiento(PddProblematicaDTO pddProblematicaDTO,
                                                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {
        problematicaRest.agregarUsuario(usuarioSesion);
        return problematicaRest.put(pddProblematicaDTO, PddProblematicaDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_PROBLEMATICA_MULTIPLES_SUBLOCALIZACIONES_Y_UPZUPR, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para listar poblacion por identificador
     *
     * @param draw           int que sirve para ejecutar la consulta
     * @param start          int que indica el numero de registro donde va a retornar la consulta
     * @param length         int cantidad de registos a retornar
     * @param req            peticion http del cliente
     * @param idProblematica Long que contiene el identificador de la problematica
     * @return una respuesta HTTP con la informacion de la lista de población
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listarPoblacionPorId/{id}")
    public ResponseEntity listarPoblacionPorIdProblematica(@RequestParam("draw") int draw,
                                                           @RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req,
                                                           @PathVariable("id") Long idProblematica) {

        PddPrbPoblacionDTO pddPrbPoblacionDTO = new PddPrbPoblacionDTO();
        GenericoDTO res;
        pddPrbPoblacionDTO.setIdProblematica(idProblematica);
        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);

        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        pddPrbPoblacionDTO.setDescripcion(search0);
        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            pddPrbPoblacionDTO.setTamanioPagina(Integer.MAX_VALUE);
            pddPrbPoblacionDTO.setPagina(pageNo - 1);
        } else {
            pddPrbPoblacionDTO.setTamanioPagina(length);
            pddPrbPoblacionDTO.setPagina(pageNo - 1);
        }
        pddPrbPoblacionDTO.setColumnaOrdenar(name);
        pddPrbPoblacionDTO.setTipoOrden(sortDir);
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

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<PddPrbPoblacionDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<PddPrbPoblacionDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para consultar poblacion y actores por identificador de la problematica
     *
     * @param idProblematica Long que contiene el identificador de la problematica
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/consultarPoblacionYactores/{idProblematica}")
    @ResponseBody
    public GenericoDTO consultarPoblacionActores(@PathVariable("idProblematica") Long idProblematica) {
        PddPrbPoblacionDTO problematica = new PddPrbPoblacionDTO();
        GenericoDTO res;
        problematica.setIdProblematica(idProblematica);
        problematica.setPagina(0);
        problematica.setTamanioPagina(Integer.MAX_VALUE);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(problematica);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            problematica.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, AnalisisPoliticaController.class);
        }
        res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICAS_POBLACION_POR_ID_PROBLEMATICA,
                NHSPDDConstantes.TIPO_CORE);

        return res;
    }

    /**
     * Implementación del metodo para registrar poblacion
     *
     * @param pddPrbPoblacionDTO objeto PddPrbPoblacionDTO
     * @param usuarioSesion      String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto poblacionRest con la información correspondiente
     */
    @PostMapping("/registrar-poblacion")
    @ResponseBody
    public PddPrbPoblacionDTO registrarPddPrbPoblacion(PddPrbPoblacionDTO pddPrbPoblacionDTO,
                                                       @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddPrbPoblacionDTO);
        } catch (Exception e) {
            spddLogger.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, AnalisisPoliticaController.class);
        }
        poblacionRest.agregarUsuario(usuarioSesion);
        return poblacionRest.post(parametro, new ParameterizedTypeReference<PddPrbPoblacionDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PBR_POBLACION, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar poblacion
     *
     * @param pddPrbPoblacionDTO objeto PddPrbPoblacionDTO
     * @param usuarioSesion      String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto poblacionRest con la información correspondiente
     */
    @PostMapping("/modificar-poblacion")
    @ResponseBody
    public PddPrbPoblacionDTO modificarPddPrbPoblacion(PddPrbPoblacionDTO pddPrbPoblacionDTO,
                                                       @ModelAttribute("usuarioSesion") String usuarioSesion) {

        poblacionRest.agregarUsuario(usuarioSesion);
        return poblacionRest.put(pddPrbPoblacionDTO, PddPrbPoblacionDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PBR_POBLACION, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar poblacion por su identificador
     *
     * @param idPoblacion   Long que contiene el identificador de la publación
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto poblacionRest con la información correspondiente
     */
    @GetMapping("/eliminar-poblacion/{id}")
    @ResponseBody
    public PddPrbPoblacionDTO eliminarPddPrbPoblacion(@PathVariable("id") Long idPoblacion,
                                                      @ModelAttribute("usuarioSesion") String usuarioSesion) {
        poblacionRest.agregarUsuario(usuarioSesion);
        return poblacionRest.delete("/ipformulacion/eliminar_pbr_poblacion/" + idPoblacion,
                new ParameterizedTypeReference<PddPrbPoblacionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener problematica por si identificador
     *
     * @param idProblematica Long que contiene el identificador de la problematica
     * @return objeto problematicaRest con la información correspondiente
     */
    @GetMapping("/obtener-problematica/{id}")
    @ResponseBody
    public PddProblematicaDTO obtenerTerritoriosPorIdLocalidad(@PathVariable("id") Long idProblematica) {
        return problematicaRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PROBLEMATICA_SUBLOCALIZACION_UPZ_UPR_CONCAT + idProblematica,
                new ParameterizedTypeReference<PddProblematicaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar valoracion
     *
     * @param pddPrbValoracionDTO objeto PddPrbValoracionDTO
     * @param usuarioSesion       String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto valoracionRest con la información correspondiente
     */
    @PostMapping("/crear-prb-valoracion")
    @ResponseBody
    public PddPrbValoracionDTO registrarValoracion(PddPrbValoracionDTO pddPrbValoracionDTO,
                                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddPrbValoracionDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        valoracionRest.agregarUsuario(usuarioSesion);
        return valoracionRest.post(parametro, new ParameterizedTypeReference<PddPrbValoracionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_MODIFICAR_PDD_PRB_VALORACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener valoracion por identificación del priblema y por el momento
     *
     * @param idProblematica Long que contiene el identificador de la problematica
     * @param momento        Long que contiene el momento
     * @return objeto valoracionRest con la información correspondiente
     */
    @GetMapping("/obtener-valoracion/{idProblematica}/{momento}")
    @ResponseBody
    public PddPrbValoracionDTO obtenerValoracionPorIdYMomento(@PathVariable("idProblematica") Long idProblematica,
                                                              @PathVariable("momento") Long momento) {
        PddPrbValoracionDTO pddPrbValoracionDTO = new PddPrbValoracionDTO();
        pddPrbValoracionDTO.setIdProblematica(idProblematica);
        pddPrbValoracionDTO.setMomento(momento);
        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(pddPrbValoracionDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return valoracionRest.post(parametro, new ParameterizedTypeReference<PddPrbValoracionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_PR_VALORACION_POR_ID_PROBLEMATICA_Y_MOMENTO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar valoracion
     *
     * @param pddPrbValoracionDTO objeto PddPrbValoracionDTO
     * @param usuarioSesion       String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto registrarValoracion con la información correspondiente
     */
    @PostMapping("/modificar-valoracion")
    @ResponseBody
    public PddPrbValoracionDTO modificarPddPrbValoracion(PddPrbValoracionDTO pddPrbValoracionDTO,
                                                         @ModelAttribute("usuarioSesion") String usuarioSesion) {
        return registrarValoracion(pddPrbValoracionDTO, usuarioSesion);
    }

    /**
     * Implementación del metodo para listar analisis politica de forma paginada
     *
     * @param draw   int que sirve para ejecutar la consulta
     * @param start  int que indica el numero de registro donde va a retornar la consulta
     * @param length int cantidad de registos a retornar
     * @param req    peticion http del cliente
     * @return una respuesta HTTP con la informacion de la lista de analisis politica
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping(value = "/listaAnalisisPoliticaByPage")
    public ResponseEntity listarAnalisisPolitica(@RequestParam("draw") int draw, @RequestParam("start") int start,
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
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (search0.equals("")) {
            pddDTO.setProgramaGobierno(null);
        } else {
            pddDTO.setProgramaGobierno(search0);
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
            pddDTO.setEstadoPg(null);
        } else {
            pddDTO.setEstadoPg(Long.parseLong(search5));
        }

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
            e.printStackTrace();
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD, NHSPDDConstantes.TIPO_CORE);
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
     * Implementación del metodo para listar upzupr por identificador de sublocalizacion
     *
     * @param idSublocalizacion String que contiene informacion sobre la sublocalización
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/listarUpzUprByIdSublocalizacion/{idSublocalizacion}")
    @ResponseBody
    public GenericoDTO listarUpzUprPorIdDeSublocalizacion(@PathVariable("idSublocalizacion") String idSublocalizacion) {
        return listaGenerico.get("/ipformulacion/obtenener_todos_opciones_pddproblematilzupzupr_por_sublocalizaciones_concatenadas/" + idSublocalizacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar analisis politica
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/analisispoliticacontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }


}
