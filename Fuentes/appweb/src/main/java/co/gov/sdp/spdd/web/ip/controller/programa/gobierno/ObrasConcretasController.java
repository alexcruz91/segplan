package co.gov.sdp.spdd.web.ip.controller.programa.gobierno;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddObraConcretaDTO;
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
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;

/**
 * Clase que maneja los metodos y las peticiones necesarias para las obras concretas
 * @author Bryan Muñoz
 * @version 1.0 24/03/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ObrasConcretasController {

    @Autowired
    private MetodosRest<PddObraConcretaDTO> listaGenerico;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico1;

    @Autowired
    private ObjectMapper mapper;

    /**
     * Implementación del metodo para lista obras concretas por identificador especifico de forma paginada
     * @param draw              int que sirve para ejecutar la consulta
     * @param start             int que indica el numero de registro donde va a retornar la consulta
     * @param length            int cantidad de registos a retornar
     * @param req               peticion http del cliente
     * @param idCompromiso      Long que contiene el identificador correspondiente
     * @return una respuesta HTTP con la informacion de la lista de obras concretas
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaObrasConcretasByPage/{idEspecifico}")
    public ResponseEntity listarMetas(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                      @RequestParam("length") int length, HttpServletRequest req, @PathVariable("idEspecifico") Long idCompromiso) {


        PddObraConcretaDTO obraContretaDTO = new PddObraConcretaDTO();
        obraContretaDTO.setIdCompromiso(idCompromiso);

        String sSearch0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String sSearch1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String sSearch2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (sSearch0.equals("")) {
            obraContretaDTO.setTipoMeta(null);
        } else {
            obraContretaDTO.setTipoMeta(sSearch0);
        }
        if (sSearch1.equals("")) {
            obraContretaDTO.setMeta(null);
        } else {
            obraContretaDTO.setMeta(sSearch1);
        }
        if (sSearch2.equals("")) {
            obraContretaDTO.setObraConcreta(null);
        } else {
            obraContretaDTO.setObraConcreta(sSearch2);
        }


        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            obraContretaDTO.setTamanioPagina(Integer.MAX_VALUE);
            obraContretaDTO.setPagina(pageNo - 1);
        } else {
            obraContretaDTO.setTamanioPagina(length);
            obraContretaDTO
                    .setPagina(pageNo - 1);
        }

        obraContretaDTO.setColumnaOrdenar(name);
        obraContretaDTO.setTipoOrden(sortDir);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(obraContretaDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        GenericoDTO res = listaGenerico1.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_OBRA_CONCRETA,
                NHSPDDConstantes.TIPO_CORE);

        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<PddObraConcretaDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<PddObraConcretaDTO> dataTable = new DataTable<>();

        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para agregar obras
     * @param obra                      objeto PddObraConcretaDTO
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/agregar-obras")
    @ResponseBody
    public PddObraConcretaDTO agregarMetas(PddObraConcretaDTO obra, RedirectAttributes redirectAttributes,
                                           @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(obra);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        listaGenerico.agregarUsuario(usuarioSesion);
        return listaGenerico.post(parametro, new ParameterizedTypeReference<PddObraConcretaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_OBRA_CONCRETA, NHSPDDConstantes.TIPO_CORE);


    }

    /**
     * Implementación del metodo para obtener metas por identificador del compromiso
     * @param idCompromiso      Long que cnotiene el identificador del compromiso
     * @return objeto listaGenerico1 con la información correspondiente
     */
    @PostMapping("/obtener-metas/{idCompromiso}")
    @ResponseBody
    public GenericoDTO obtenerMetas(@PathVariable("idCompromiso") Long idCompromiso) {


        PddObraConcretaDTO obra = new PddObraConcretaDTO();
        obra.setIdCompromiso(idCompromiso);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(obra);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return listaGenerico1.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_META_COMPROMISO, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para
     * @param obra                      objeto PddObraConcretaDTO
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/editar-obras")
    @ResponseBody
    public PddObraConcretaDTO editarObrasConcretas(PddObraConcretaDTO obra, RedirectAttributes redirectAttributes,
                                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {
        listaGenerico.agregarUsuario(usuarioSesion);
        return listaGenerico.put(obra, PddObraConcretaDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_OBRA_CONCRETA, NHSPDDConstantes.TIPO_CORE);


    }

    /**
     * Implementación del metodo para eliminar obra por su identificador
     * @param id                        Long que contiene el identificador de la obra
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/eliminar-obra/{idObra}")
    @ResponseBody
    public PddObraConcretaDTO eliminarCompromisoEspecifico(@PathVariable(name = "idObra") String id,
                                                           RedirectAttributes redirectAttributes, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        listaGenerico.agregarUsuario(usuarioSesion);
        return listaGenerico.delete("/ipformulacion/eliminar_obra_concreta/" + id,
                new ParameterizedTypeReference<PddObraConcretaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para limpiar obras concretas
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/obrasconcretascontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
