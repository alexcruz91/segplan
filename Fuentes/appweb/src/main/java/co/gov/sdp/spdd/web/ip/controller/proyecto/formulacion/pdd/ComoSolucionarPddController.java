package co.gov.sdp.spdd.web.ip.controller.proyecto.formulacion.pdd;

import java.math.BigDecimal;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpAnualizarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para el controlador ComoSolucionarPddController
 * @author eleal@sumset.com
 * @version 1.0 06/07/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion", "nombreUsuarioSesion", "pddDTO",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ComoSolucionarPddController {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddMetaProductoDTO> metaproductoRests;

    @Autowired
    private MetodosRest<PddIndicadorDTO> indicadorRest;

    @Autowired
    private MetodosRest<PddMpIndicadorDTO> mpIndicadorRests;

    @Autowired
    private MetodosRest<PddMetaProductoDTO> metaProductoRest;

    /**
     * Implementación del metodo para obtener pdd meta resultado por identificador prb indicador
     * @param idProblematicaIndicador       Long que contiene el identificador del indicador de la problematica
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_pdd_meta_resultado_por_id_prb_indicador/{id}")
    @ResponseBody
    public GenericoDTO colsultarPddMetaResultadoPorIDProblematicaIndicador(@PathVariable("id") Long idProblematicaIndicador) {
        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDD_META_RESULTADO_ID_PRD + idProblematicaIndicador, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos los meta productos por el id del metaresultado
     * @param draw                  int que sirve para ejecutar la consulta
     * @param start                 int que indica el numero de registro donde va a retornar la consulta
     * @param length                int cantidad de registos a retornar
     * @param req                   peticion http del cliente
     * @param idMetaResultado       Long que contiene el identificador del meta resultado
     * @return una respuesta HTTP con la informacion de la lista de todos los meta productos
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/obtener_todos_meta_producto_mr/{id}")
    public ResponseEntity consultarMetaProductoPorMR(@RequestParam("draw") int draw, @RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req, @PathVariable("id") Long idMetaResultado) {

        PddMetaProductoDTO metaProducto = new PddMetaProductoDTO();
        metaProducto.setIdMetaResultado(idMetaResultado);
        metaProducto.setEsFormulacion(1L);

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (search0.equals("")) {
            metaProducto.setNombreVerbo(null);
        } else {
            metaProducto.setNombreVerbo(search0);
        }
        if (search1.equals("")) {
            metaProducto.setMagnitusString(null);
        } else {
            metaProducto.setMagnitusString(search1.replace(',', '.'));
        }
        if (search2.equals("")) {
            metaProducto.setNombreUnidadMedida(null);
        } else {
            metaProducto.setNombreUnidadMedida(search2);
        }
        if (search3.equals("")) {
            metaProducto.setComplemento(null);
        } else {
            metaProducto.setComplemento(search3);
        }
        if (search4.equals("")) {
            metaProducto.setNombreIdTipoAnualizacion(null);
        } else {
            metaProducto.setNombreIdTipoAnualizacion(search4);
        }

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            metaProducto.setTamanioPagina(Integer.MAX_VALUE);
            metaProducto.setPagina(0);
        } else {
            metaProducto.setTamanioPagina(length);
            metaProducto.setPagina(pageNo - 1);
        }

        metaProducto.setColumnaOrdenar(name);
        metaProducto.setTipoOrden(sortDir);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(metaProducto);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, metaProducto.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComoSolucionarPddController.class);
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_OBTENENER_TODOS_PDD_META_PRODUCTO_ASOCIADOS_A_META_R_FILTRADO, NHSPDDConstantes.TIPO_CORE);

        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<PddMetaProductoDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<PddMetaProductoDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para eliminar un meta producto por su identificador
     * @param id                Long que contiene el identificador del meta producto
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto metaproductoRests con la información correspondiente
     */
    @GetMapping("/eliminar_meta_producto/{id}")
    @ResponseBody
    public PddMetaProductoDTO eliminarMetaProducto(@PathVariable("id") Long id, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        metaproductoRests.agregarUsuario(usuarioSesion);
        return metaproductoRests.delete("/ipplandistrital/eliminar_meta_producto/" + id, new ParameterizedTypeReference<PddMetaProductoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar meta producto
     * @param pddMetaProductoDTO        objeto PddMetaProductoDTO
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto metaProductoRest con la información correspondiente
     */
    @PostMapping("/registrar_meta_producto")
    @ResponseBody
    public PddMetaProductoDTO registrarMetaProducto(PddMetaProductoDTO pddMetaProductoDTO, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        if(pddMetaProductoDTO.getMagnitusString() != null && !pddMetaProductoDTO.getMagnitusString().equals("")){
            pddMetaProductoDTO.setMagnitud(new BigDecimal(pddMetaProductoDTO.getMagnitusString().replace(".", "").replace(',', '.')));
        }else{
            pddMetaProductoDTO.setMagnitud(null);
        }
        metaProductoRest.agregarUsuario(usuarioSesion);
        // registrar
        if (pddMetaProductoDTO.getIdMetaProducto() == null) {

            pddMetaProductoDTO.setEsPdl(0L);
            pddMetaProductoDTO.setSumPond(new BigDecimal(0));
            String parametro = "";

            try {
                parametro = mapper.writeValueAsString(pddMetaProductoDTO);
            } catch (JsonProcessingException e) {

                e.printStackTrace();
            }

            return metaProductoRest.post(parametro, new ParameterizedTypeReference<PddMetaProductoDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_PRODUCTO, NHSPDDConstantes.TIPO_CORE);
        } else {
            return metaProductoRest.put(pddMetaProductoDTO, PddMetaProductoDTO.class, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_META_PRODUCTO, NHSPDDConstantes.TIPO_CORE);
        }

    }

    /**
     * Implementación del metodo para obtener todos los indicadores de un meta producto
     * @param draw                  int que sirve para ejecutar la consulta
     * @param start                 int que indica el numero de registro donde va a retornar la consulta
     * @param length                int cantidad de registos a retornar
     * @param req                   peticion http del cliente
     * @param idMetaProducto        Long que contiene el id para filtrar la consulta
     * @return una respuesta HTTP con la informacion de la lista de todos los indicadores de un meta producto
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/obtener_todos_meta_producto_indicador/{id}")
    public ResponseEntity consultarIndicadoresMetaProducto(@RequestParam("draw") int draw, @RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req, @PathVariable("id") Long idMetaProducto) {

        PddMpIndicadorDTO pddMpIndicadorDTO = new PddMpIndicadorDTO();
        pddMpIndicadorDTO.setIdMetaProducto(idMetaProducto);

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
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (!search0.equals("")) {

            try {
                Long valor = Long.parseLong(search0);
                pddMpIndicadorDTO.setIdMetaProdInd(valor);
            } catch (NumberFormatException excepcion) {
                excepcion.printStackTrace();
            }
        }

        if (!search1.equals("")) {
            pddMpIndicadorDTO.setNombreIndicador(search1);
        }
        if (!search2.equals("")) {
            pddMpIndicadorDTO.setMagnitudString(search2.replace(',', '.'));
        }
        if (!search3.equals("")) {
            pddMpIndicadorDTO.setPeriodicidad(search3);
        }
        if (!search4.equals("")) {
            pddMpIndicadorDTO.setNombreEstado(search4);
        }
        if (!search5.equals("") && !search5.equals("-1")) {

            pddMpIndicadorDTO.setLongFuenteExterna(Long.parseLong(search5));

        }
        if (!search6.equals("")) {
            pddMpIndicadorDTO.setFuente(search6);

        }
        if (!search7.equals("") && !search7.equals("-1")) {

            pddMpIndicadorDTO.setLongLineaBase(Long.parseLong(search7));
        }
        if (!search8.equals("")) {
            pddMpIndicadorDTO.setMagnitudLbString(search8.replace(',', '.'));

        }
        if (!search9.equals("")) {
            pddMpIndicadorDTO.setLineaBaseDesc(search9);
        }

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            pddMpIndicadorDTO.setTamanioPagina(Integer.MAX_VALUE);
            pddMpIndicadorDTO.setPagina(pageNo - 1);
        } else {
            pddMpIndicadorDTO.setTamanioPagina(length);
            pddMpIndicadorDTO.setPagina(pageNo - 1);
        }

        pddMpIndicadorDTO.setColumnaOrdenar(name);
        pddMpIndicadorDTO.setTipoOrden(sortDir);

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(pddMpIndicadorDTO);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_OBTENENER_TODOS_PDD_MP_INDICADOR_ASOCIADOS_A_META_PRODUCTO_FILTRADO, NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<PddMpIndicadorDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<PddMpIndicadorDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);
    }

    /**
     * Implementación del metodo para eliminar meta producto indicador
     * @param id                Long que contiene el identificador correspondiente
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto mpIndicadorRests con la información correspondiente
     */
    @GetMapping("/eliminar_meta_producto_indicador/{id}")
    @ResponseBody
    public PddMpIndicadorDTO eliminarIndicadorMp(@PathVariable("id") Long id, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        mpIndicadorRests.agregarUsuario(usuarioSesion);
        return mpIndicadorRests.delete("/ipplandistrital/eliminar_meta_producto_indicador/" + id, new ParameterizedTypeReference<PddMpIndicadorDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para agregar indicador meta producto
     * @param producto      objeto PddIndicadorDTO
     * @return objeto mpIndicadorRests con la información correspondiente
     */
    @PostMapping("/agregarIndicadorMetaProductoFormulacion")
    @ResponseBody
    public PddMpIndicadorDTO agregarIndicadorMetaProducto(PddIndicadorDTO producto) {

        producto.setEsFormulacion(1L);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(producto);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, producto.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComoSolucionarPddController.class);
        }
        return mpIndicadorRests.post(parametro, new ParameterizedTypeReference<PddMpIndicadorDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_PRODUCTO_INDICADOR, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para editar un meta producto
     * @param indicador         objeto PddIndicadorDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto indicadorRest con la información correspondiente
     */
    @PostMapping("/editarIndicadorMetaProductoFormulacion")
    @ResponseBody
    public PddIndicadorDTO editarIndicadorMetaProducto(PddIndicadorDTO indicador, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        indicador.setEsFormulacion(1L);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(indicador);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, indicador.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComoSolucionarPddController.class);
        }
        indicadorRest.agregarUsuario(usuarioSesion);

        return indicadorRest.post(parametro, new ParameterizedTypeReference<PddIndicadorDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_INDICADOR_Y_PRB_INDICADOR, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener mp anualizar asociado a meta producto filtrado
     * @param draw                  int que sirve para ejecutar la consulta
     * @param start                 int que indica el numero de registro donde va a retornar la consulta
     * @param length                int cantidad de registos a retornar
     * @param req                   peticion http del cliente
     * @param idMetaProducto        Long que contiene el identificador correspondiente
     * @return una respuesta HTTP con la informacion de la lista correspondiente
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/obtener_mp_anualizar_asociado_a_meta_producto_filtrado/{id}")
    public ResponseEntity consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(@RequestParam("draw") int draw, @RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req, @PathVariable("id") Long idMetaProducto) {
        PddMpAnualizarDTO pddMpAnualizarDTO = new PddMpAnualizarDTO();
        pddMpAnualizarDTO.setIdMetaProducto(idMetaProducto);

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (!search0.equals("")) {
            pddMpAnualizarDTO.setVigencia(search0);
        }
        if (!search1.equals("")) {

            pddMpAnualizarDTO.setMagnitudString(search1);

        }
        if (!search2.equals("")) {

            pddMpAnualizarDTO.setRecursosString(search2);

        }

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            pddMpAnualizarDTO.setTamanioPagina(Integer.MAX_VALUE);
            pddMpAnualizarDTO.setPagina(pageNo - 1);
        } else {
            pddMpAnualizarDTO.setTamanioPagina(length);
            pddMpAnualizarDTO.setPagina(pageNo - 1);
        }

        pddMpAnualizarDTO.setColumnaOrdenar(name);
        pddMpAnualizarDTO.setTipoOrden(sortDir);

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(pddMpAnualizarDTO);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_OBTENENER_TODOS_PDD_MPANUALIZAR_ASOCIADOS_A_META_PRODUCTO_FILTRADO, NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<PddMpAnualizarDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<PddMpAnualizarDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para registrar pdd meta producto con anualizar
     * @param peticion          objeto PddMetaProductoDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto metaProductoRest con la información correspondiente
     */
    @PostMapping("/registrar_pdd_metaproducto_anualizar")
    @ResponseBody
    public PddMetaProductoDTO registrarPddMetaProductoConSuAnualizar(PddMetaProductoDTO peticion, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        if (peticion.getMagnitudString1() != null && !peticion.getMagnitudString1().equals("")) {
            peticion.setMagnitud1(new BigDecimal(peticion.getMagnitudString1().replace(".", "").replace(',', '.').replace("$", "")));
        }else {
            peticion.setMagnitud1(null);
        }
        if (peticion.getMagnitudString2() != null && !peticion.getMagnitudString2().equals("")) {
            peticion.setMagnitud2(new BigDecimal(peticion.getMagnitudString2().replace(".", "").replace(',', '.').replace("$", "")));
        }else {
            peticion.setMagnitud2(null);
        }
        if (peticion.getMagnitudString3() != null && !peticion.getMagnitudString3().equals("")) {
            peticion.setMagnitud3(new BigDecimal(peticion.getMagnitudString3().replace(".", "").replace(',', '.').replace("$", "")));
        }else {
            peticion.setMagnitud3(null);
        }
        if (peticion.getMagnitudString4() != null && !peticion.getMagnitudString4().equals("")) {
            peticion.setMagnitud4(new BigDecimal(peticion.getMagnitudString4().replace(".", "").replace(',', '.').replace("$", "")));
        }else {
            peticion.setMagnitud4(null);
        }
        if (peticion.getMagnitudString5() != null && !peticion.getMagnitudString5().equals("")) {
            peticion.setMagnitud5(new BigDecimal(peticion.getMagnitudString5().replace(".", "").replace(',', '.').replace("$", "")));
        }else{
            peticion.setMagnitud5(null);
        }

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComoSolucionarPddController.class);
        }
        metaProductoRest.agregarUsuario(usuarioSesion);
        return metaProductoRest.post(parametro, new ParameterizedTypeReference<PddMetaProductoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_METAPRODUCTO_ANUALIZAR, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para validacion de como vamos a solucionar
     * @param idProblematicaIndicador       Long que contiene el identificador correspondiente
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/validacion_de_como_vamos_a_solucionar/{id}")
    @ResponseBody
    public GenericoDTO validacionDeComoVamosASolucionar(@PathVariable("id") Long idProblematicaIndicador) {

        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_VALIDACION_DE_SOLUCION + idProblematicaIndicador, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar mp con anualizar y total
     * @param idMetaProducto        Long que contiene el identificador correspondiente
     * @return objeto metaProductoRest con la información correspondiente
     */
    @GetMapping("/consultar_MP_con_Anualizar_Y_Total/{id}")
    @ResponseBody
    public PddMetaProductoDTO consultarMPconAnualizarYTotal(@PathVariable("id") Long idMetaProducto) {

        return metaProductoRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_CONSULTAR_MP_ANUALIZACION_TOTAL + idMetaProducto, new ParameterizedTypeReference<PddMetaProductoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener lista de indicadores mp
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_Lista_DeIndicadores_MP")
    @ResponseBody
    public GenericoDTO obtenerListaDeIndicadorMP() {

        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_INDICADORES_META_PRODUCTO, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar todos pdd mp anualizar asociados a meta producto con valores
     * @param idMetaProducto        Long que contiene el identificador correspondiente
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_mp_anualizar_asociado_a_meta_producto_ultma_tabla/{id}")
    @ResponseBody
    public GenericoDTO consultarTodosPddMpAnualizarAsociadosAMetaProductoConValores(@PathVariable("id") Long idMetaProducto) {

        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_MP_ANUALIZAR_META_PRODUCTO + idMetaProducto, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para limpiar como solucionar pdd
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/comosolucionarpddcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
