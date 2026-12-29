package co.gov.sdp.spdd.web.ip.controller.programa.gobierno;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.ip.icontroller.programa.gobierno.IMetasController;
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
 * Clase que maneja los metodos y las peticiones necesarias para las Metas
 * @author Bryan Muñoz
 * @version 1.0 24/03/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class MetaController implements IMetasController {

    @Autowired
    private MetodosRest<PddMetaDTO> listaGenerico;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico1;

    @Autowired
    private ObjectMapper mapper;

    /**
     * Implementación del metodo para lista metas de forma paginada
     * @param draw              int que sirve para ejecutar la consulta
     * @param start             int que indica el numero de registro donde va a retornar la consulta
     * @param length            int cantidad de registos a retornar
     * @param req               peticion http del cliente
     * @param idCompromiso      Long que contiene el identificador correspondiente
     * @return una respuesta HTTP con la informacion de la lista metas
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaMetasByPage/{idEspecifico}")
    public ResponseEntity listarMetas(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                      @RequestParam("length") int length, HttpServletRequest req, @PathVariable("idEspecifico") Long idCompromiso) {


        PddMetaDTO metaDTO = new PddMetaDTO();
        metaDTO.setIdCompromiso(idCompromiso);

        String sSearch0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String sSearch1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String sSearch2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String sSearch3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);

        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);
        if (sSearch0.equals("")) {
            metaDTO.setStringEspecifico(null);
        } else {
            metaDTO.setStringEspecifico(sSearch0);
        }
        if (sSearch1.equals("")) {
            metaDTO.setNombreidTipoMetaLs(null);
        } else {
            metaDTO.setNombreidTipoMetaLs(sSearch1);
        }
        if (sSearch2.equals("")) {
            metaDTO.setMeta(null);
        } else {
            metaDTO.setMeta(sSearch2);
        }


        if (sSearch3.equals("")) {
            metaDTO.setStringMagnitud(sSearch3.replace(',', '.'));
        }


        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            metaDTO.setTamanioPagina(Integer.MAX_VALUE);
            metaDTO.setPagina(pageNo - 1);
        } else {
            metaDTO.setTamanioPagina(length);
            metaDTO
                    .setPagina(pageNo - 1);
        }

        metaDTO.setColumnaOrdenar(name);
        metaDTO.setTipoOrden(sortDir);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(metaDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        GenericoDTO res = listaGenerico1.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_META_COMPROMISO,
                NHSPDDConstantes.TIPO_CORE);

        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<PddMetaDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<PddMetaDTO> dataTable = new DataTable<>();

        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para agregar metas
     * @param meta                      objeto PddMetaDTO
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/agregar-metas")
    @ResponseBody
    public PddMetaDTO agregarMetas(PddMetaDTO meta, RedirectAttributes redirectAttributes,
                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(meta);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        listaGenerico.agregarUsuario(usuarioSesion);
        return listaGenerico.post(parametro, new ParameterizedTypeReference<PddMetaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_META_COMPROMISO, NHSPDDConstantes.TIPO_CORE);
    }

    /***
     * Implementación del metodo para editar metas
     * @param meta                      objeto PddMetaDTO
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/editar-metas")
    @ResponseBody
    public PddMetaDTO editarObrasConcretas(PddMetaDTO meta, RedirectAttributes redirectAttributes,
                                           @ModelAttribute("usuarioSesion") String usuarioSesion) {

        listaGenerico.agregarUsuario(usuarioSesion);
        return listaGenerico.put(meta, PddMetaDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_METAS, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar meta por si identificador
     * @param id                        String que contiene el identificador de la meta
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/eliminar-meta/{idMeta}")
    @ResponseBody
    public PddMetaDTO eliminarCompromisoEspecifico(@PathVariable(name = "idMeta") String id,
                                                   RedirectAttributes redirectAttributes, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        listaGenerico.agregarUsuario(usuarioSesion);
        return listaGenerico.delete("/ipformulacion/eliminar_meta/" + id,
                new ParameterizedTypeReference<PddMetaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar meta
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/metacontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
