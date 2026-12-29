package co.gov.sdp.spdd.web.ip.controller.programa.gobierno;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.ArbolCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.CompromisoEstrategicoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.ip.icontroller.programa.gobierno.ICompromisosPDDController;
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
 * Clase que maneja los metodos y las peticiones necesarias para compromisos pdd
 *
 * @author Juan David
 * @version 1.0 11/03/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pddDTO", "idCompromiso", "pestana", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class CompromisosPDDController implements ICompromisosPDDController {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddCompromisoDTO> listPddCompromiso;

    @Autowired
    private MetodosRest<ArbolCompromisoDTO> arboldto;

    @Autowired
    private MetodosRest<PddCompromisoDTO> listCompromiso;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    private static final String PESTANA_CONST = "pestana";

    @Value("${ROL_COORDINADOR_FORMULACION}")
    String rolCoordinadorFormulacion;

    @GetMapping("/consultar-compromisos")
    @Override
    public String verProgramas(@ModelAttribute("tokenSesionSeguridad") String token, Model model,
                               @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                               HttpServletRequest request, RedirectAttributes redirectAttributes) {

        listaGenerico.agregarToken(token);


        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {

                GenericoDTO estadoPDD = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("estadosPDD", estadoPDD.getLstObjectsDTO());
                return "ip/programa-gobierno/consultar-programas.html";
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;


    }

    /**
     * Implementación del metodo para listar programa de compromisos de forma paginada
     *
     * @param draw   int que sirve para ejecutar la consulta
     * @param start  int que indica el numero de registro donde va a retornar la consulta
     * @param length int cantidad de registos a retornar
     * @param req    peticion http del cliente
     * @return una respuesta HTTP con la informacion de la lista programa de compromisos
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping(value = "/listaProgramaCompromisosByPage")
    public ResponseEntity listarProgramaCompromisos(@RequestParam("draw") int draw, @RequestParam("start") int start,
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
            pddDTO.setPagina(0);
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

    @PostMapping("/obtener-programa")
    @Override
    public String obtenerPrograma(Model model, PddDTO pddDTO) {

        model.addAttribute("pddDTO", pddDTO);
        model.addAttribute("idCompromiso", "");
        model.addAttribute(PESTANA_CONST, "");
        return NHSPDDConstantes.REDIRECT_VER_PDD;
    }

    @GetMapping("/ver-pdd")
    @Override
    public String verPDD(Model model, @ModelAttribute("pddDTO") PddDTO pddDTO,
                         @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                         @ModelAttribute("idCompromiso") String idCompromiso, @ModelAttribute(PESTANA_CONST) String pestana) {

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

        GenericoDTO tematica = listaGenerico.get("/administracion_lista_simple/obtener_argumento/Tematica",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("tematicas", tematica.getLstObjectsDTO());

        GenericoDTO compromiso = listaGenerico.get(
                "/administracion_lista_simple/obtener_argumento/CompromisoEstrategico",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO tipoMeta = listaGenerico.get("/administracion_lista_simple/obtener_argumento/TipoMeta",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoPddFo = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FORMULACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        ReglaNegocioLsDTO estadoPddFi = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FINALIZADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("estadoPddFoPdd", estadoPddFo.getValor());
        model.addAttribute("estadoPddFiPdd", estadoPddFi.getValor());

        CompromisoEstrategicoDTO peticion = new CompromisoEstrategicoDTO();
        peticion.setPagina(0);
        peticion.setTamanioPagina(Integer.MAX_VALUE);
        peticion.setTipoOrden("asc");
        peticion.setColumnaOrdenar("nombreCompromisoEstrategico");
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        GenericoDTO compromisosEstrategicos = listaGenerico.post(parametro,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_COMPROMISO_ESTRATEGICO,
                NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("listaCompromisos", compromisosEstrategicos.getLstObjectsDTO());
        model.addAttribute("compro", compromiso.getLstObjectsDTO());

        GenericoDTO compro = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDD_COMPROMISO_POR_ID_PLAN + pddDTO.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO tematicasCompromiso = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_TEMATICAS_POR_ID_PLAN + pddDTO.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        if (!idCompromiso.equals("")) {
            ArbolCompromisoDTO compromisoEspecifico = arboldto.get(
                    "/ipformulacion/obtener_pdd_compromiso_especifico_por_id_compromiso/" + idCompromiso,
                    new ParameterizedTypeReference<ArbolCompromisoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            PddCompromisoDTO compromisoAuxiliar = listPddCompromiso.get(
                    "/ipformulacion/obtener_pdd_compromiso_por_id/" + idCompromiso,
                    new ParameterizedTypeReference<PddCompromisoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            if (!pestana.equals("")) {
                model.addAttribute("pestana2", pestana);
                model.addAttribute(PESTANA_CONST, "");
            }
            model.addAttribute("compromisoEspecifico",
                    compromisoEspecifico.getMapObjetos().get(NHSPDDConstantes.MAPA_LLAVE_COMPROMISO));
            model.addAttribute("metas", compromisoEspecifico.getMapObjetos().get(NHSPDDConstantes.MAPA_LLAVE_META));
            model.addAttribute("obras", compromisoEspecifico.getMapObjetos().get(NHSPDDConstantes.MAPA_LLAVE_OBRA));
            model.addAttribute("tipoMeta", tipoMeta.getLstObjectsDTO());
            model.addAttribute(NHSPDDConstantes.RADIO_SELECCIONADO, idCompromiso);
            model.addAttribute("compromisoAuxiliar", compromisoAuxiliar);

        }

        model.addAttribute("compromisoDTO", compro.getLstObjectsDTO());
        model.addAttribute("tematicaCompromiso", tematicasCompromiso.getLstObjectsDTO());
        model.addAttribute("planSeleccionado", planSeleccionado); //Para validar si está en version 3
        model.addAttribute("esCoordinadorFormulacion", esCoordinadorFormulacion);
        return "ip/programa-gobierno/ver-compromisos-programas.html";
    }

    @PostMapping("/agregar-compromiso")
    @Override
    public String crearCompromiso(PddCompromisoDTO compromiso, RedirectAttributes redirectAttributes,
                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(compromiso);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        listCompromiso.agregarUsuario(usuarioSesion);
        PddCompromisoDTO compro = listCompromiso.post(parametro, new ParameterizedTypeReference<PddCompromisoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_COMPROMISO, NHSPDDConstantes.TIPO_CORE);

        redirectAttributes.addFlashAttribute("messageCompromiso", compro.getMsgRespuesta());
        return NHSPDDConstantes.REDIRECT_VER_PDD;

    }

    /**
     * Implementación del metodo para editar compromiso
     *
     * @param compromiso         objeto PddCompromisoDTO
     * @param redirectAttributes objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion      String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_VER_PDD
     */
    @PostMapping("/editar-compromiso")
    public String editarCompromiso(PddCompromisoDTO compromiso, RedirectAttributes redirectAttributes,
                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {

        listCompromiso.agregarUsuario(usuarioSesion);
        PddCompromisoDTO compro = listCompromiso.put(compromiso, PddCompromisoDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_COMPROMISO, NHSPDDConstantes.TIPO_CORE);

        redirectAttributes.addFlashAttribute("messageCompromiso", compro.getMsgRespuesta());
        return NHSPDDConstantes.REDIRECT_VER_PDD;

    }

    /**
     * Implementación del metodo para consultar compromiso especifico
     *
     * @param compromiso objeto PddCompromisoDTO
     * @param model      modelo necesario para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_VER_PDD
     */
    @PostMapping("/consultar-especifico")
    public String consultarCompromisosEspecificos(PddCompromisoDTO compromiso, Model model) {

        model.addAttribute("idCompromiso", compromiso.getIdCompromiso());
        model.addAttribute(PESTANA_CONST, compromiso.getPestana());
        return NHSPDDConstantes.REDIRECT_VER_PDD;
    }

    /**
     * Implementación del metodo para limpiar compromisos pdd
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/compromisospddcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
