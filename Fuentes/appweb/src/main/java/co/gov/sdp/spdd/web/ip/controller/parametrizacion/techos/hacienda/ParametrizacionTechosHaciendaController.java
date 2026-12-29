package co.gov.sdp.spdd.web.ip.controller.parametrizacion.techos.hacienda;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTechoHaciendaDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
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
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para la parametrizacion de los techos de hacienda
 * @author eleal@sumset.com
 * @version 1.0 23/07/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pddDTO",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ParametrizacionTechosHaciendaController {


    @Autowired
    private MetodosRest<PddTechoHaciendaDTO> restTechosHcienda;

    @Autowired
    MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    /**
     * Implementación del metodo para obtener techos hacienda
     * @param model         modelo necesario para la consulta
     * @param pddDTO        objeto PddDTO
     * @return redirección a la ruta mostrar-techos-hacienda
     */
    @PostMapping("/obtener-techos-hacienda")
    public String obtenerTechosHacienda(Model model, PddDTO pddDTO) {

        model.addAttribute("pddDTO", pddDTO);

        return "redirect:/mostrar-techos-hacienda";

    }

    /**
     * Implementación del metodo para mostrar techos hacienda
     * @param pddDTO                    objeto PddDTO
     * @param model                     modelo necesario para la consulta
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return vista ip/techos-hacienda/ver-techos-hacienda.html
     */
    @GetMapping("/mostrar-techos-hacienda")
    public String mostrarTechosHacienda(@ModelAttribute("pddDTO") PddDTO pddDTO, Model model,
                                        RedirectAttributes redirectAttributes) {

        GenericoDTO listaVigencias = listaGenerico.get(
                "/ipformulacion/consultar_pdd_techo_hacienda/" + pddDTO.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        GenericoDTO entidadesBD = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_DE_ENTIDADES_CLASIFICADAS_QUE_NO_SEAN_ALCALDIA_LOCAL,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoPddFo = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FORMULACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("listaEntidades", entidadesBD);
        model.addAttribute("idLsEstadoFo", estadoPddFo.getValor());
        redirectAttributes.addFlashAttribute("listaVigencias", listaVigencias.getLstObjectsDTO());
        redirectAttributes.addFlashAttribute("listaEntidades", entidadesBD);
        redirectAttributes.addFlashAttribute("pddDTO", pddDTO);

        return "/ip/techos-hacienda/ver-techos-hacienda.html";
    }

    /**
     * Implementación del metodo para ver techos hacienda
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param model                         modelo necesario para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/ver-techos-hacienda")
    public String verTechosHacienda(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                    @ModelAttribute("usuarioSesion") String usuarioSesion,
                                    @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                    @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                    @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
                                    RedirectAttributes redirectAttributes, Model model) {


        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {

            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {

                GenericoDTO estadoPDD = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                model.addAttribute("estadosPDD", estadoPDD.getLstObjectsDTO());

                return "/ip/techos-hacienda/consultar-techos-hacienda.html";
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;
    }

    /**
     * Implementación del metodo para registrar editar recursos
     * @param peticion          objeto PddTechoHaciendaDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restTechosHcienda con la información correspondiente
     */
    @PostMapping("/registrar-editar-recursos")
    @ResponseBody
    public PddTechoHaciendaDTO registrarEditarRecursos(PddTechoHaciendaDTO peticion,
                                                       @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        restTechosHcienda.agregarUsuario(usuarioSesion);
        if (peticion.getIdTecho() == null) {
            return restTechosHcienda.post(parametro, new ParameterizedTypeReference<PddTechoHaciendaDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_TECHO_HACIENDA, NHSPDDConstantes.TIPO_CORE);
        } else {
            return restTechosHcienda.put(peticion, PddTechoHaciendaDTO.class,
                    NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_TECHO_HACIENDA,
                    NHSPDDConstantes.TIPO_CORE);
        }

    }

    /**
     * Implementación del metodo para eliminar techo pdd
     * @param peticion          objeto PddTechoHaciendaDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restTechosHcienda con la información correspondiente
     */
    @PostMapping("eliminar-techo-pdd")
    @ResponseBody
    public PddTechoHaciendaDTO eliminarProyecto(PddTechoHaciendaDTO peticion,
                                                @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        restTechosHcienda.agregarUsuario(usuarioSesion);
        return restTechosHcienda.post(parametro, new ParameterizedTypeReference<PddTechoHaciendaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_ELIMIMINAR_PDD_TECHO_HACIENDA, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener recursos techos hacienda
     * @param idPdd     Long que contiene el identificador Pdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-recursos-techos-hacienda/{id}")
    @ResponseBody
    public GenericoDTO obtenerRecursosPorIdPdd(@PathVariable("id") Long idPdd) {
        return listaGenerico.get("/ipformulacion/consultar_pdd_techo_hacienda/" + idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para listar techo hacienda
     * @param draw               int que sirve para ejecutar la consulta
     * @param start              int que indica el numero de registro donde va a retornar la consulta
     * @param length             int cantidad de registos a retornar
     * @param req                peticion http del cliente
     * @return una respuesta HTTP con la informacion de la lista de techo hacienda
     */
    @PostMapping(value = "/lista-techo-hacienda-by-page")
    public ResponseEntity<DataTable<PddDTO>> listarProgramaCompromisos(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                                    @RequestParam("length") int length, HttpServletRequest req) {

        PddDTO pddDTO = new PddDTO();

        String sSearch0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String sSearch1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String sSearch2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String sSearch3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String sSearch4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String sSearch5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (sSearch0.equals("")) {
            pddDTO.setNombrePlan(null);
        } else {
            pddDTO.setNombrePlan(sSearch0);
        }
        if (sSearch1.equals("")) {
            pddDTO.setNombreAlcalde(null);
        } else {
            pddDTO.setNombreAlcalde(sSearch1);
        }
        if (sSearch2.equals("")) {
            pddDTO.setVigencia(null);
        } else {
            pddDTO.setVigencia(sSearch2);
        }
        if (sSearch3.equals("")) {
            pddDTO.setYearInicio(null);
        } else {
            pddDTO.setYearInicio(sSearch3);
        }
        if (sSearch4.equals("")) {
            pddDTO.setYearFinal(null);
        } else {
            pddDTO.setYearFinal(sSearch4);
        }
        if (sSearch5.equals("")) {
            pddDTO.setEstadoPlan(null);
        } else {
            pddDTO.setEstadoPlan(sSearch5);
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

        TypeReference<List<PddDTO>> typeReferencePddDTO = new TypeReference<List<PddDTO>>() {
        };

        Page<PddDTO> responseData = new PageImpl<>(mapper.convertValue(res.getLstObjectsDTO(),typeReferencePddDTO), pageRequest, res.getTotal());

        DataTable<PddDTO> dataTable = new DataTable<>();

        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para limpiar parametrización techos hacienda
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/parametrizciontechoshaciendacontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
