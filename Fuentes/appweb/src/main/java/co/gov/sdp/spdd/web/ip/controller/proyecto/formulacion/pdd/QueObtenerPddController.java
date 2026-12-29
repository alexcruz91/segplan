package co.gov.sdp.spdd.web.ip.controller.proyecto.formulacion.pdd;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbIndicadorDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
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
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;

/**
 * Clase que maneja los metodos y las peticiones necesarias para que obtener pdd
 * @author eleal@sumset.com
 * @version 1.0 14/07/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pddDTO",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class QueObtenerPddController {


    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddPrbIndicadorDTO> indicadorPrbRest;

    @Autowired
    private MetodosRest<PddMetaResultadoDTO> pddMetaResultadoRest;

    /**
     * Implementación del metodo para crear prb indicador
     * @param peticion          objeto PddPrbIndicadorDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto indicadorPrbRest con la información correspondiente
     */
    @PostMapping("/crear-prb-indicador")
    @ResponseBody
    public PddPrbIndicadorDTO registrarPrbIndicador(PddPrbIndicadorDTO peticion,
                                                    @ModelAttribute("usuarioSesion") String usuarioSesion) {
        indicadorPrbRest.agregarUsuario(usuarioSesion);
        if (peticion.getIdProbInd() == null) {
            String parametro = "";

            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            return indicadorPrbRest.post(parametro, new ParameterizedTypeReference<PddPrbIndicadorDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_PRB_INDICADOR_CON_INFORMACION_INDICADOR, NHSPDDConstantes.TIPO_CORE);
        } else {
            return indicadorPrbRest.put(peticion, PddPrbIndicadorDTO.class, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_PRB_INDICADOR_CON_INFORMACION_INDICADOR, NHSPDDConstantes.TIPO_CORE);
        }
    }

    /**
     * Implementación del metodo para eliminar prb indicador
     * @param idPrbIndicador        Long que contiene el identificador correspondiente
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto indicadorPrbRest con la información correspondiente
     */
    @GetMapping("/eliminar-prb-indicador/{id}")
    @ResponseBody
    public PddPrbIndicadorDTO eliminarPrbIndicador(@PathVariable("id") Long idPrbIndicador,
                                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {
        indicadorPrbRest.agregarUsuario(usuarioSesion);
        return indicadorPrbRest.delete("/ipformulacion/eliminar_indicador/" + idPrbIndicador, new ParameterizedTypeReference<PddPrbIndicadorDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para cargar meta resultado
     * @param draw                  int que sirve para ejecutar la consulta
     * @param start                 int que indica el numero de registro donde va a retornar la consulta
     * @param length                int cantidad de registos a retornar
     * @param req                   peticion http del cliente
     * @param idPrbIndicador        Long que contiene el identificador correspondiente
     * @return una respuesta HTTP con la informacion de la lista de meta resultado
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/cargarMetaResultado/{id}")
    public ResponseEntity listarMetaResultadoPorPrbIndicador(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                                             @RequestParam("length") int length, HttpServletRequest req, @PathVariable("id") Long idPrbIndicador) {
        PddMetaResultadoDTO peticion = new PddMetaResultadoDTO();
        peticion.setIdProbInd(idPrbIndicador);

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            peticion.setTamanioPagina(Integer.MAX_VALUE);
            peticion.setPagina(pageNo - 1);
        } else {
            peticion.setTamanioPagina(length);
            peticion.setPagina(pageNo - 1);
        }

        peticion.setNombreVerbo(search0);

        if (!search1.equals("")) {
            peticion.setMagnitudString(search1.replace(',', '.'));
        }
        peticion.setNombreUnidadMedida(search2);
        peticion.setComplemento(search3);
        peticion.setNombreTipoAnulacion(search4);

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_META_RESULTADO_POR_PROYECTO, NHSPDDConstantes.TIPO_CORE);
        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<PddMetaResultadoDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<PddMetaResultadoDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);
    }

    /**
     * Implementación del metodo para registrar prb indicafor mr
     * @param peticion          objeto PddMetaResultadoDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto pddMetaResultadoRest con la información correspondiente
     */
    @PostMapping("/registrar-prb-indicador-mr")
    @ResponseBody
    public PddMetaResultadoDTO registarPddMetaResultado(PddMetaResultadoDTO peticion,
                                                        @ModelAttribute("usuarioSesion") String usuarioSesion) {
        pddMetaResultadoRest.agregarUsuario(usuarioSesion);
        if(peticion.getMagnitudString() != null && !peticion.getMagnitudString().equals("")){
            peticion.setMagnitud(new BigDecimal(peticion.getMagnitudString().replace(',', '.')));
        }
        if (peticion.getIdMetaResultado() == null) {
            peticion.setSumPond(new BigDecimal(0));
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            return pddMetaResultadoRest.post(parametro, new ParameterizedTypeReference<PddMetaResultadoDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_META_RESULTADO, NHSPDDConstantes.TIPO_CORE);

        } else {
            return pddMetaResultadoRest.put(peticion, PddMetaResultadoDTO.class, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_META_RESULTADO,
                    NHSPDDConstantes.TIPO_CORE);
        }
    }

    /**
     * Implementación del metodo para eliminar pdd meta resultado
     * @param idMetaResultado       Long que contiene el identificador del meta resultado
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto pddMetaResultadoRest con la información correspondiente
     */
    @GetMapping("/eliminar-pdd-meta-prb-indicador/{id}")
    @ResponseBody
    public PddMetaResultadoDTO eliminarPddMetaResultado(@PathVariable("id") Long idMetaResultado,
                                                        @ModelAttribute("usuarioSesion") String usuarioSesion) {
        pddMetaResultadoRest.agregarUsuario(usuarioSesion);
        return pddMetaResultadoRest.delete("/ipplandistrital/eliminar_meta_resultado_para_capitulos_de_formulacion/" + idMetaResultado, new ParameterizedTypeReference<PddMetaResultadoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar que obtener pdd
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/queobtenerpddcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
