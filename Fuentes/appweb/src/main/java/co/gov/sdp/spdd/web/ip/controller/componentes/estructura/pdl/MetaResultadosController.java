package co.gov.sdp.spdd.web.ip.controller.componentes.estructura.pdl;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMrPdlDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.componentes.estructura.pdd.ComponentesController;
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
 * Clase que maneja los metodos y las peticiones necesarias para Meta resultados
 * @author Nicolas Zuluaga
 * @version 1.0 10/09/2020
 */
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pdlDTO",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
@Controller
public class MetaResultadosController {

    @Autowired
    ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<PddMrPdlDTO> pdlrest;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    /**
     * Implementación del metodo para consultar Meta resultado pdl
     * @param idAtributo        Long que contiene el identificador del atributo
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/consultarMetaResultadoPdl/{idAtributo}")
    @ResponseBody
    public GenericoDTO consultaMetaResultado(@PathVariable("idAtributo") Long idAtributo) {
        PddMetaResultadoDTO meta = new PddMetaResultadoDTO();
        GenericoDTO res;
        meta.setIdProyEstrategicoLocal(idAtributo);
        meta.setPagina(0);
        meta.setTamanioPagina(Integer.MAX_VALUE);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(meta);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, meta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDMETARESULTADO_PARA_PDL_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);

        return res;
    }

    /**
     * Implementación del metodo para listar Meta resultados
     * @param draw              int que sirve para ejecutar la consulta
     * @param start             int que indica el numero de registro donde va a retornar la consulta
     * @param length            int cantidad de registos a retornar
     * @param req               peticion http del cliente
     * @param idAtributo        Long que contiene el identificador del atributo
     * @return una respuesta HTTP con la informacion de la lista Meta resultados
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaMetaResultadoPdlByPage/{idAtributo}")
    public ResponseEntity listarMetaResultados(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                               @RequestParam("length") int length, HttpServletRequest req, @PathVariable("idAtributo") Long idAtributo) {

        PddMrPdlDTO meta = new PddMrPdlDTO();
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
        if (!search0.equals("") && search0.matches("\\d*")) {
            meta.setIdMetaResultado(Long.parseLong(search0));
        }

        if (!"".equals(search1)) {
            meta.setNombreVerbo(search1);
        }

        if (search2.equals("")) {
            meta.setMagnitud(null);
        } else {
            if (search2.matches("\\d*")) {
                meta.setMagnitud(new BigDecimal(search2));
            } else {
                meta.setMagnitud(new BigDecimal(String.valueOf(Integer.MIN_VALUE)));
            }
        }
        if (search3.equals("")) {
            meta.setNombreUnidadMedida(null);
        } else {
            meta.setNombreUnidadMedida(search3);
        }
        if (search4.equals("")) {
            meta.setComplemento(null);
        } else {
            meta.setComplemento(search4);
        }
        if (search5.equals("")) {
            meta.setNombreIndicador(null);
        } else {
            meta.setNombreIndicador(search5);
        }
        if (search6.equals("")) {
            meta.setTipoIndicador(null);
        } else {
            meta.setTipoIndicador(search6);
        }
        if (search7.equals("")) {
            meta.setNombreTipoAnulacion(null);
        } else {
            meta.setNombreTipoAnulacion(search7);
        }
        if (!search8.equals("")) {
            if (!search8.contains(".")) {
                search8 = search8.replace(",", ".");

                meta.setPonderacionStringFiltro(search8);

            } else {
                meta.setPonderacionStringFiltro("null");
            }

        } else {
            meta.setPonderacionStringFiltro(null);
        }
        if (search9.equals("")) {
            meta.setNombreEstedo(null);
        } else {
            meta.setNombreEstedo(search9);
        }

        if (search10 != null && !"".equals(search10)) {
            meta.setEsPdd(Long.parseLong(search10));
        } else {
            meta.setEsPdd(null);
        }
        if (!search11.equals("") && !search11.matches("\\d*")) {
            meta.setFechaCreacion(search11);
        }

        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        meta.setIdProyEstrategicoLocal(idAtributo);

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            meta.setTamanioPagina(Integer.MAX_VALUE);
            meta.setPagina(pageNo - 1);
        } else {
            meta.setTamanioPagina(length);
            meta.setPagina(pageNo - 1);
        }

        if (name.equals("nombreVerbo")) {
            name = "idLsVerbo";
        }
        if (name.equals("nombreUnidadMedida")) {
            name = "idLsUnidadMedida";
        }

        meta.setColumnaOrdenar(name);
        meta.setTipoOrden(sortDir);
        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(meta);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, meta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDMETARESULTADO_PARA_PDL_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<PddMrPdlDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<PddMrPdlDTO> dataTable = new DataTable<>();

        dataTable.setTotalPonderacion(res.getTotalPonderacion());
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para agregar Meta resultado
     * @param meta              objeto PddMrPdlDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/agregarMetaResultadoPdl")
    @ResponseBody
    public GenericoDTO agregarMetaResultad(PddMrPdlDTO meta,
                                           @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(meta);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, meta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        listaGenerico.agregarUsuario(usuarioSesion);
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_RESULTADO_A_PDL,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para editar Meta resultado
     * @param meta              objeto PddMrPdlDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/editarMetaResultadoPdl")
    @ResponseBody
    public GenericoDTO editarMetaResultado(PddMrPdlDTO meta,
                                           @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(meta);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, meta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        listaGenerico.agregarUsuario(usuarioSesion);
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_META_RESULTADO_A_PDL,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para eliminar Meta resultado pdl
     * @param id                Long que contiene el identificador Pdd Mr Pdl
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto pdlrest con la información correspondiente
     */
    @GetMapping("/eliminarMetaResultadoPdl/{idPddMrPdl}")
    @ResponseBody
    public PddMrPdlDTO eliminarIndicadorMetaResultado(@PathVariable("idPddMrPdl") Long id,
                                                      @ModelAttribute("usuarioSesion") String usuarioSesion) {

        pdlrest.agregarUsuario(usuarioSesion);
        return pdlrest.delete("/ipplandistrital/eliminar_asociacion_meta_resultado_a_pdl/" + id,
                new ParameterizedTypeReference<PddMrPdlDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar Metas pdd
     * @param idPlanDesarrollo      Long que contiene el identificador del plan de desarrollo
     * @param idPlanLocal           Long que contiene el identificador del plan local
     * @param idProyecto            Long que contiene el identificador del proyecto
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarMetasPddAPdl/{idPlanDesarrollo}/{idPlanLocal}/{idProyecto}")
    @ResponseBody
    public GenericoDTO consultarMetasPdd(@PathVariable("idPlanDesarrollo") Long idPlanDesarrollo,
                                         @PathVariable("idPlanLocal") Long idPlanLocal, @PathVariable("idProyecto") Long idProyecto) {

        PdlDTO pdl = new PdlDTO();
        pdl.setIdPlanDesarrollo(idPlanDesarrollo);
        pdl.setIdPlanLocal(idPlanLocal);
        pdl.setIdPdlNivelAtributoSeleccionado(idProyecto);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pdl);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pdl.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, MetaResultadosController.class);
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_META_RESULTADO_DISPONIBLES_PARA_ASOCIAR_A_PDL,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para limpiar Meta resultados
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/metaresultadoscontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
