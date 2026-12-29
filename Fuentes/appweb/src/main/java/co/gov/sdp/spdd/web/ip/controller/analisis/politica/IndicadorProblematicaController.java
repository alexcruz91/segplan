package co.gov.sdp.spdd.web.ip.controller.analisis.politica;


import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbIndicadorDTO;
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
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import javax.servlet.http.HttpServletRequest;

/**
 * Clase que maneja los metodos y las peticiones necesarias para el indicador de la problematica
 * @author eleal@sumset.com
 * @version 1.0 05/06/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pddDTO", "idCompromiso",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class IndicadorProblematicaController {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddPrbIndicadorDTO> listaIndicador;

    /**
     * Implementación del metodo para agregar indicador de la problematica
     * @param indicador         objeto PddIndicadorDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaIndicador con la información correspondiente
     */
    @PostMapping("/agregarIndicadorProblematica")
    @ResponseBody
    public PddPrbIndicadorDTO agregarIndicador(PddIndicadorDTO indicador,
                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {
        PddPrbIndicadorDTO indicadorAux = new PddPrbIndicadorDTO();
        indicadorAux.setIdProblematica(indicador.getIdMetaProducto());
        indicadorAux.setIdIndicador(indicador.getIdIndicador());

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(indicadorAux);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, indicador.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IndicadorProblematicaController.class);
        }
        listaIndicador.agregarUsuario(usuarioSesion);
        return listaIndicador.post(parametro, new ParameterizedTypeReference<PddPrbIndicadorDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_PRB_INDICADOR, NHSPDDConstantes.TIPO_CORE);


    }

    /**
     * Implementación del metodo para listar indicador de problematica su identificador
     * @param draw                  int que sirve para ejecutar la consulta
     * @param start                 int que indica el numero de registro donde va a retornar la consulta
     * @param length                int cantidad de registos a retornar
     * @param req                   peticion http del cliente
     * @param idProblematica        Long que contiene el identificador de la problematica
     * @return una respuesta HTTP con la informacion de la lista de problematica
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listarIndicadorProblematica/{id}")
    public ResponseEntity listarIndicadorProblematica(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                                      @RequestParam("length") int length, HttpServletRequest req, @PathVariable("id") Long idProblematica) {


        PddPrbIndicadorDTO indicador = new PddPrbIndicadorDTO();
        indicador.setIdProblematica(idProblematica);
        indicador.setEsIndicadorArchivo(1L);

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        String search6 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_6);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);


        if (search0.matches("\\d*") && !search0.equals("")) {
            indicador.setIdIndicador(Long.parseLong(search0));
        }
        indicador.setNombre(search1);
        indicador.setOrigen(search2);

        if (!search3.equals("")) {
            indicador.setLineaBaseDesc(search3);
        }
        indicador.setFuente(search4);
        indicador.setYearLineaBase(search5);
        indicador.setInformacionSoporte(search6);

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
        }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_INDICADORES_DE_PROBLEMATICA_FILTRADO, NHSPDDConstantes.TIPO_CORE);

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
     * Implementación del metodo para eliminar indicador de politica
     * @param id                String que contiene el identificador del indicador
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaIndicador con la información correspondiente
     */
    @GetMapping("/eliminarIndicadorPolitica/{idIndicador}")
    @ResponseBody
    public PddPrbIndicadorDTO eliminarIndicadorPolitica(@PathVariable("idIndicador") String id,
                                                        @ModelAttribute("usuarioSesion") String usuarioSesion) {
        listaIndicador.agregarUsuario(usuarioSesion);
        return listaIndicador.delete("/ipformulacion/eliminar_indicador/" + id,
                new ParameterizedTypeReference<PddPrbIndicadorDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para editar indicador de politica
     * @param indicador         objeto PddPrbIndicadorDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaIndicador con la información correspondiente
     */
    @PostMapping("/editarIndicadorPolitica")
    @ResponseBody
    public PddPrbIndicadorDTO editarIndicadorPolitica(PddPrbIndicadorDTO indicador,
                                                      @ModelAttribute("usuarioSesion") String usuarioSesion) {
        listaIndicador.agregarUsuario(usuarioSesion);
        return listaIndicador.put(indicador, PddPrbIndicadorDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PRB_INDICADOR, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para limpiar analisis politica
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/indicadorproblematicacontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
