package co.gov.sdp.spdd.web.pa.controller.programacion.ubicacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddSubtemaTransversalDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiTransvDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.administracion.lista.compuesta.ComponenteGastoController;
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
 * Clase que maneja los metodos y las peticiones necesarias para programacion ubicacion temas transversales
 * @author Nicolas Zuluaga
 * @version 1.0 15/10/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ProgramacionUbicacionTemasTransversalesController {


    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PaActUbiTransvDTO> transRest;

    @Autowired
    private MetodosRest<PaActUbiTransvDTO> paActUbiTransvRest;

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Implementación del metodo para obtener pa temas transversales por identificador ub
     * @param idPaUbicacion                 Long que contiene el identificador de ubi ubicacion
     * @param idPlanAperturaAnterior        Long que contiene el identificador del plan de apertura anterior
     * @param start                         int que indica el numero de registro donde va a retornar la consulta
     * @param length                        int cantidad de registos a retornar
     * @param req                           peticion http del cliente
     * @param draw                          int que sirve para ejecutar la consulta
     * @return una respuesta HTTP con la informacion de la lista correspondiente
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/obtenerPaTemasTransversalesPorIdUb/{id}/{idPlanAperturaAnterior}")
    public ResponseEntity obtenerPaTemasTransversalesPorIdUb(
            @PathVariable("id") Long idPaUbicacion, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior,
            int start,
            int length, HttpServletRequest req, int draw) {
        PaActUbiTransvDTO peticion = new PaActUbiTransvDTO();
        peticion.setIdPaUbicacion(idPaUbicacion);
        peticion.setIdPlanAperturaAnterior(idPlanAperturaAnterior);
        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);

        peticion.setDescripcionTema(search0);
        peticion.setDescripcion(search1);

        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);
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
        peticion.setColumnaOrdenar(name);
        peticion.setTipoOrden(sortDir);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_PA_PROGRAMACION_ACT_UBI_TRANSVERSALES, NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<PaActUbiTransvDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<PaActUbiTransvDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);
    }

    /**
     * Implementación del metodo para eliminar trans ubi
     * @param idUbiTrans        Long que contiene el identificador de ubi trans
     * @param idProyectInv      Long que contiene el identificador del proyecto de inversion
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto transRest con la información correspondiente
     */
    @GetMapping("/eliminarTransUbi/{id}/{idProyInv}")
    @ResponseBody
    public PaActUbiTransvDTO eliminarTransUbi(@PathVariable("id") Long idUbiTrans, @PathVariable("idProyInv") Long idProyectInv,
                                              @ModelAttribute("usuarioSesion") String usuarioSesion) {
        transRest.agregarUsuario(usuarioSesion);
        return transRest.delete("/eliminar_tema_transversal_por_ubicacion/" + idUbiTrans + "/" + idProyectInv, new ParameterizedTypeReference<PaActUbiTransvDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener temas por codigo entidad
     * @param codigoEntidad     String que contiene el código de entidad
     * @param idPdd             Long que contiene el identificador de pdd
     * @param esAlcaldia        Boolean que dice si es alcaldía
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_temas_por_codigo_entidad/{id}/{idPdd}/{esAlcaldia}")
    @ResponseBody
    public GenericoDTO obtenerTemasPorCodigoEntidad(
            @PathVariable("id") String codigoEntidad, @PathVariable("idPdd") Long idPdd,
            @PathVariable("esAlcaldia") boolean esAlcaldia) {

        return listaGenerico.get("/ipplandistrital/obtener_temas_por_codigo_distrital/" + codigoEntidad + "/" + idPdd + "/" + esAlcaldia,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar todos los subtemas transversales por identificador del tema
     * @param idTema        Long que contiene el identificador del tema
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar_todos_pdd_tema_transversal_por_idTema/{idTema}/{codigoEntidad}")
    @ResponseBody
    public GenericoDTO obtenerTodosSubtemasTransversalesPorIdTema(
            @PathVariable("idTema") Long idTema, @PathVariable("codigoEntidad") String codigoEntidad) {
        PddSubtemaTransversalDTO pddSubtemaTransversalDTO = new PddSubtemaTransversalDTO();
        pddSubtemaTransversalDTO.setIdTema(idTema);
        pddSubtemaTransversalDTO.setCodigoEntidad(codigoEntidad);
        pddSubtemaTransversalDTO.setPagina(0);
        pddSubtemaTransversalDTO.setTamanioPagina(Integer.MAX_VALUE);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddSubtemaTransversalDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_CONSULTAR_TODOS_PDD_SUBTEMA_TRANSVERSAL_POR_FILTRO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar tema transversal ubicacion
     * @param peticion          objeto PaActUbiTransvDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paActUbiTransvRest con la información correspondiente
     */
    @PostMapping("/registrar_tema_transversal_ubicacion_pa")
    @ResponseBody
    public PaActUbiTransvDTO registrarTemaTransversalUbicacion(PaActUbiTransvDTO peticion,
                                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        paActUbiTransvRest.agregarUsuario(usuarioSesion);
        return paActUbiTransvRest.post(parametro, new ParameterizedTypeReference<PaActUbiTransvDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_TEMA_TRANSVERSAL_UBICACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar todos los temas transversales
     * @param idUbicacion       Long que contiene el identificador de la ubicación
     * @param idProyInv         Long que contiene el identificador del proyecto de inversion
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paActUbiTransvRest con la información correspondiente
     */
    @GetMapping("/eliminarTodosLosTemas/{id}/{idProyInv}")
    @ResponseBody
    public PaActUbiTransvDTO eliminarTodosLosTemasTransversales(@PathVariable("id") Long idUbicacion, @PathVariable("idProyInv") Long idProyInv,
                                                                @ModelAttribute("usuarioSesion") String usuarioSesion) {
        paActUbiTransvRest.agregarUsuario(usuarioSesion);
        return paActUbiTransvRest.delete("/paprogramacion/eliminar_todos_temas_transversales_por_ubicacion/" + idUbicacion + "/" + idProyInv, new ParameterizedTypeReference<PaActUbiTransvDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar programacion ubicacion temas transversales
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/programacionubicaciontemastransversalescontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
