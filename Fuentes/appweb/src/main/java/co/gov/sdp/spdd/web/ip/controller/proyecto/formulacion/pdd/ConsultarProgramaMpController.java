package co.gov.sdp.spdd.web.ip.controller.proyecto.formulacion.pdd;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadAnualizarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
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
import java.math.BigDecimal;

/**
 * Clase que maneja los metodos y las peticiones necesarias para consultar programa mp
 * @author eleal@sumset.com
 * @version 1.0 10/07/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pddDTO",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ConsultarProgramaMpController {
    // INTEGRACION
    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<PddMpEntidadDTO> entidadRest;

    @Autowired
    private MetodosRest<PddMpEntidadAnualizarDTO> mpEntidadAnualizar;

    /**
     * Implementación del metodo para consultar metas de resultado
     * @param idProblematica        Long que contiene el identificador de la problematica
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-metas-de-resultado/{id}")
    @ResponseBody
    public GenericoDTO consultarMetasDeResultadoPorIdProblematica(@PathVariable("id") Long idProblematica) {
        return listaGenerico.get("/ipformulacion/obtener_todos_pdd_metaresultado_por_idproblematica/" + idProblematica,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar metas de producto por identificador meta resultado
     * @param idMetaResultado       Long que contiene el identificador del meta resultado
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-metas-de-producto-por-id-meta-resultado/{id}")
    @ResponseBody
    public GenericoDTO consultarMetasDeProductoPorIdMetaResultado(@PathVariable("id") Long idMetaResultado) {

        return listaGenerico.get(
                "/ipformulacion/obtenener_todos_pdd_meta_producto_asociados_a_meta_resultado/" + idMetaResultado,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para listar todas las metas de producto una vez sea seleccionado una meta de resultado
     * @param draw                  int que sirve para ejecutar la consulta
     * @param start                 int que indica el numero de registro donde va a retornar la consulta
     * @param length                int cantidad de registos a retornar
     * @param req                   peticion http del cliente
     * @param idMetaResultado       Long que contiene el identificador correspondiente
     * @return una respuesta HTTP con la informacion de la lista de las metas
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/consultar-metas-de-producto-por-id-metaresultado/{id}")
    public ResponseEntity consultarMetasDeProductoPorIdMetaResultado(@RequestParam("draw") int draw,
                                                                     @RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req,
                                                                     @PathVariable("id") Long idMetaResultado) {

        PddMetaProductoDTO pddMetaProductoDTO = new PddMetaProductoDTO();
        pddMetaProductoDTO.setIdMetaResultado(idMetaResultado);

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);

        if (!search0.equals("")) {
            pddMetaProductoDTO.setComplemento(search0);
        }
        if (!search1.equals("")) {
//			pddMetaProductoDTO.set
        }

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            pddMetaProductoDTO.setTamanioPagina(Integer.MAX_VALUE);
            pddMetaProductoDTO.setPagina(pageNo - 1);
        } else {
            pddMetaProductoDTO.setTamanioPagina(length);
            pddMetaProductoDTO.setPagina(pageNo - 1);
        }

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(pddMetaProductoDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_OBTENENER_TODOS_PDD_META_PRODUCTO_ASOCIADOS_A_META_R_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<PddMetaProductoDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<PddMetaProductoDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setNumConsecutivo(res.getLstObjectsDTO().size());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para listar todas las entidades resposables una vez sea
     * seleccionada la meta de producto
     * @param idMetaProducto        Long que contiene el identificador correspondiente
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-entidades-encargadas-de-metas-de-producto/{id}")
    @ResponseBody
    public GenericoDTO consultarEntidadesMp(@PathVariable("id") Long idMetaProducto) {
        PddMpEntidadDTO pddMpEntidadDTO = new PddMpEntidadDTO();
        pddMpEntidadDTO.setIdMetaProducto(idMetaProducto);

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(pddMpEntidadDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_CONSULTAR_PDD_MP_ENTIDAD, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para listar todas las entidades anualizada relacionadas a un
     * metaproducto seleccionada una problemática
     * @param idMpEntidad       Long que contiene el identificador correspondiente
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-mp-entidad-anualizar/{id}")
    @ResponseBody
    public GenericoDTO consultarPddMpEntidadAnualizar(@PathVariable("id") Long idMpEntidad) {
        return listaGenerico.get("/ipformulacion/obtener_todos_pddpmentidadanualizar_por_idmpentidad/" + idMpEntidad,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar entidades
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-entidades-asociar-entidad")
    @ResponseBody
    public GenericoDTO consultarEntidades() {

        return listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_DE_ENTIDADES_CLASIFICADAS_QUE_NO_SEAN_ALCALDIA_LOCAL,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para guardar mp entidad
     * @param mpEntidad         objeto PddMpEntidadDTO con la información correspondiente
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto entidadRest con la información correspondiente
     */
    @PostMapping("/guardar-mp-entidad")
    @ResponseBody
    public PddMpEntidadDTO guardarPddMpEntidad(PddMpEntidadDTO mpEntidad,
                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(mpEntidad);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, mpEntidad.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ConsultarProgramaMpController.class);
        }
        entidadRest.agregarUsuario(usuarioSesion);
        if (mpEntidad.getIdMpEntidad() != null) {
            mpEntidad.setEstado(1L);
            return entidadRest.put(mpEntidad, PddMpEntidadDTO.class,
                    NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_MP_ENTIDAD,
                    NHSPDDConstantes.TIPO_CORE);
        }
        return entidadRest.post(parametro, new ParameterizedTypeReference<PddMpEntidadDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_MP_ENTIDAD, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para guardar pdd mp entidad anualizar
     * @param mpEntidad         objeto PddMpEntidadAnualizarDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información corresondiente
     */
    @PostMapping("/guardar-pdd-mp-entidad-anualizar")
    @ResponseBody
    public GenericoDTO guardarPddMpEntidadAnualizar(PddMpEntidadAnualizarDTO mpEntidad,
                                                    @ModelAttribute("usuarioSesion") String usuarioSesion) {


        PddMpEntidadAnualizarDTO anualizar = null;
        PddMpEntidadAnualizarDTO peticion = new PddMpEntidadAnualizarDTO();
        peticion.setIdMpEntidad(mpEntidad.getIdMpEntidad());
        if (mpEntidad.getMagnitudString1() != null && !mpEntidad.getMagnitudString1().isEmpty()) {
            mpEntidad.setMagnitud1(new BigDecimal(mpEntidad.getMagnitudString1().replace(".", "").replace(',', '.').replace("$", "")));
        }else{
            mpEntidad.setMagnitud1(null);
        }
        if (mpEntidad.getMagnitudString2() != null && !mpEntidad.getMagnitudString2().isEmpty()) {
            mpEntidad.setMagnitud2(new BigDecimal(mpEntidad.getMagnitudString2().replace(".", "").replace(',', '.').replace("$", "")));
        }else{
            mpEntidad.setMagnitud2(null);
        }
        if (mpEntidad.getMagnitudString3() != null && !mpEntidad.getMagnitudString3().isEmpty()) {
            mpEntidad.setMagnitud3(new BigDecimal(mpEntidad.getMagnitudString3().replace(".", "").replace(',', '.').replace("$", "")));
        }else {
            mpEntidad.setMagnitud3(null);
        }
        if (mpEntidad.getMagnitudString4() != null && !mpEntidad.getMagnitudString4().isEmpty()) {
            mpEntidad.setMagnitud4(new BigDecimal(mpEntidad.getMagnitudString4().replace(".", "").replace(',', '.').replace("$", "")));
        }else{
            mpEntidad.setMagnitud4(null);
        }
        if (mpEntidad.getMagnitudString5() != null && !mpEntidad.getMagnitudString5().isEmpty()) {
            mpEntidad.setMagnitud5(new BigDecimal(mpEntidad.getMagnitudString5().replace(".", "").replace(',', '.').replace("$", "")));
        }else {
            mpEntidad.setMagnitud5(null);
        }
        if(mpEntidad.getValorA1() != null && !mpEntidad.getValorA1().isEmpty()){
            mpEntidad.setValor1(new BigDecimal(mpEntidad.getValorA1().replace(".", "").replace(',', '.').replace("$", "")));
        }else{
            mpEntidad.setValor1(null);
        }
        if(mpEntidad.getValorA2() != null && !mpEntidad.getValorA2().isEmpty()){
            mpEntidad.setValor2(new BigDecimal(mpEntidad.getValorA2().replace(".", "").replace(',', '.').replace("$", "")));
        }else{
            mpEntidad.setValor2(null);
        }
        if(mpEntidad.getValorA3() != null && !mpEntidad.getValorA3().isEmpty()){
            mpEntidad.setValor3(new BigDecimal(mpEntidad.getValorA3().replace(".", "").replace(',', '.').replace("$", "")));
        }else{
            mpEntidad.setValor3(null);
        }
        if(mpEntidad.getValorA4() != null && !mpEntidad.getValorA4().isEmpty()){
            mpEntidad.setValor4(new BigDecimal(mpEntidad.getValorA4().replace(".", "").replace(',', '.').replace("$", "")));
        }else{
            mpEntidad.setValor4(null);
        }
        if(mpEntidad.getValorA5() != null && !mpEntidad.getValorA5().isEmpty()){
            mpEntidad.setValor5(new BigDecimal(mpEntidad.getValorA5().replace(".", "").replace(',', '.').replace("$", "")));
        }else{
            mpEntidad.setValor5(null);
        }

        GenericoDTO respuesta = new GenericoDTO();
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(mpEntidad);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, mpEntidad.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ConsultarProgramaMpController.class);
        }
        listaGenerico.agregarUsuario(usuarioSesion);
        if (mpEntidad.getIdMpEntAnualiza1() != null || mpEntidad.getIdMpEntAnualiza2() != null
                || mpEntidad.getIdMpEntAnualiza3() != null || mpEntidad.getIdMpEntAnualiza4() != null
                || mpEntidad.getIdMpEntAnualiza5() != null) {

            anualizar = mpEntidadAnualizar.put(mpEntidad, PddMpEntidadAnualizarDTO.class,
                    NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDDMPENTIDADANUALIZAR,
                    NHSPDDConstantes.TIPO_CORE);

            respuesta.setCodigoRespuesta(anualizar.getCodigoRespuesta());
            respuesta.setMsgRespuesta(anualizar.getMsgRespuesta());

            return respuesta;

        }


        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDDMPENTIDADANUALIZAR, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para eliminar pdd mp entidad anualizar
     * @param idMpEntAnualiza       Long que contiene el identificador correspodiente
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto mpEntidadAnualizar con la información correspondiente
     */
    @GetMapping("/eliminar-pdd-mp-entidad-anualizar/{id}")
    @ResponseBody
    public PddMpEntidadAnualizarDTO eliminarPddMpEnidadAnualizar(@PathVariable("id") Long idMpEntAnualiza,
                                                                 @ModelAttribute("usuarioSesion") String usuarioSesion) {
        mpEntidadAnualizar.agregarUsuario(usuarioSesion);
        return mpEntidadAnualizar.delete("/ipformulacion/eliminar_pdd_mp_entidad_anualizar/" + idMpEntAnualiza,
                new ParameterizedTypeReference<PddMpEntidadAnualizarDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar pdd mp entidad
     * @param idMpEntidad       Long que contiene el identificador correspondiente
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto entidadRest con la información correspondiente
     */
    @GetMapping("/eliminar-pdd-mp-entidad/{id}")
    @ResponseBody
    public PddMpEntidadDTO eliminarPddMpEntidad(@PathVariable("id") Long idMpEntidad,
                                                @ModelAttribute("usuarioSesion") String usuarioSesion) {
        entidadRest.agregarUsuario(usuarioSesion);
        return entidadRest.delete("/ipformulacion/eliminar_pdd_mp_entidad/" + idMpEntidad,
                new ParameterizedTypeReference<PddMpEntidadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar mp entidad anualizar unica
     * @param idMpEntidad       Long que contiene el identificador correspondiente
     * @return objeto mpEntidadAnualizar con la información correspondiente
     */
    @GetMapping("/consultar-mp-entidad-anualizar-unica/{id}")
    @ResponseBody
    public PddMpEntidadAnualizarDTO consultarPddMpEntidadAnualizarDTO(@PathVariable("id") Long idMpEntidad) {
        return mpEntidadAnualizar.get("/ipformulacion/consultar_pdd_mp_entidad_anualizar_por_id/" + idMpEntidad,
                new ParameterizedTypeReference<PddMpEntidadAnualizarDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para limpiar consultar programa mp
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/consultarprogramampcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
