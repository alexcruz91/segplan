package co.gov.sdp.spdd.web.pa.controller.programacion.ubicacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraInstrDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.proyecto.formulacion.pdd.ComoSolucionarPddController;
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
 * Clase que maneja los metodos y las peticiones necesarias para programacion ubicacion pot
 * @author Nicolas Zuluaga
 * @version 1.0 09/11/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion", "nombreUsuarioSesion", "codigoUsuario",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ProgramacionUbicacionPOTController {
    @Autowired
    MetodosRest<GenericoDTO> listaGenerico;
    @Autowired
    MetodosRest<PaActUbiPotObraDTO> restPaActUbiPotObraDTO;
    @Autowired
    MetodosRest<PaActUbiPotObraInstrDTO> restPaActUbiPotObraInstrDTO;
    @Autowired
    private ObjectMapper mapper;
    @Autowired
    SPDDLogger spddLogger;

    /**
     * Implementación del metodo para consultar estructura pot por identificador pa ubicacion
     * @param idPaUbicacion                 Long que contiene el identificador de ubi obra
     * @param idPlanAperturaAnterior        Long que contiene el identificador del plan de apertura anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/core_controller_paprogramacion_consultar_estructura_pot_por_id_pa_ubicacion/{idPaUbicacion}/{idPlanAperturaAnterior}")
    @ResponseBody
    public GenericoDTO consultarEstructuraPotPorIdPaUbicacion(@PathVariable("idPaUbicacion") Long idPaUbicacion, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        return listaGenerico.get("/paprogramacion/core_controller_paprogramacion_consultar_estructura_pot_por_id_pa_ubicacion/" + idPaUbicacion + "/" + idPlanAperturaAnterior, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos pa act ubi pot obra instr filtrado
     * @param draw                          int que sirve para ejecutar la consulta
     * @param start                         int que indica el numero de registro donde va a retornar la consulta
     * @param length                        int cantidad de registos a retornar
     * @param req                           peticion http del cliente
     * @param idUbiObra                     Long que contiene el identificador de ubi obra
     * @param idPlanAperturaAnterior        Long que contiene el identificador del plan de apertura anterior
     * @return una respuesta HTTP con la informacion de la lista correspondiente
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/paprogramacionObtenerTodosPaActUbiPotObraInstrFiltrado/{idUbiObra}/{idPlanAperturaAnterior}")
    public ResponseEntity obtenerTodosPaActUbiPotObraInstrFiltrado(@RequestParam("draw") int draw, @RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req, @PathVariable("idUbiObra") Long idUbiObra, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        PaActUbiPotObraInstrDTO paActUbiPotObraInstrDTO = new PaActUbiPotObraInstrDTO();
        paActUbiPotObraInstrDTO.setIdUbiObra(idUbiObra);
        paActUbiPotObraInstrDTO.setIdPlanAperturaAnterior(idPlanAperturaAnterior);

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);
        if (search0.equals("")) {
            paActUbiPotObraInstrDTO.setStringCodigoPotInstrumento(null);
        } else {
            paActUbiPotObraInstrDTO.setStringCodigoPotInstrumento(search0);
        }
        if (search1.equals("")) {
            paActUbiPotObraInstrDTO.setStringLsDenominacionPotInstrumento(null);
        } else {
            paActUbiPotObraInstrDTO.setStringLsDenominacionPotInstrumento(search1);
        }
        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            paActUbiPotObraInstrDTO.setTamanioPagina(Integer.MAX_VALUE);
            paActUbiPotObraInstrDTO.setPagina(pageNo - 1);
        } else {
            paActUbiPotObraInstrDTO.setTamanioPagina(length);
            paActUbiPotObraInstrDTO.setPagina(pageNo - 1);
        }

        paActUbiPotObraInstrDTO.setColumnaOrdenar(name);
        paActUbiPotObraInstrDTO.setTipoOrden(sortDir);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(paActUbiPotObraInstrDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, paActUbiPotObraInstrDTO.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComoSolucionarPddController.class);
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_OBTENER_TODOS_PA_ACT_UBI_POT_OBRA_INSTR_FILTRADO, NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<PaActUbiPotObraInstrDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<PaActUbiPotObraInstrDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);
    }

    /**
     * Implementación del metodo para obtener todos bp proyecto de inversion obra pot asignables
     * por identificador proyecto de inversion
     * @param idProyectoInversion       Long que contiene el identificador del proyecto de inversion
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/paprogramacion_obtener_todos_bp_proy_inv_obra_pot_asignables_por_id_proy_inversion/{idProyectoInversion}")
    @ResponseBody
    public GenericoDTO obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(@PathVariable("idProyectoInversion") Long idProyectoInversion) {
        return listaGenerico.get("/paprogramacion/core_controller_paprogramacion_obtener_todos_bp_proy_inv_obra_pot_asignables_por_id_proy_inversion/" + idProyectoInversion, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para agregar pa act ubi pot obra
     * @param peticion          objeto PaActUbiPotObraDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPaActUbiPotObraDTO con la información correspondiente
     */
    @PostMapping("/agregar_pa_act_ubi_pot_obra")
    @ResponseBody
    public PaActUbiPotObraDTO agregarPaActUbiPotObra(PaActUbiPotObraDTO peticion, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComoSolucionarPddController.class);
        }
        restPaActUbiPotObraDTO.agregarUsuario(usuarioSesion);
        return restPaActUbiPotObraDTO.post(parametro, new ParameterizedTypeReference<PaActUbiPotObraDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_AGREGAR_PA_ACT_UBI_POT_OBRA, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar proyecto pot ubicacion
     * @param idUbiObra             Long que contiene el identificador de ubi obra
     * @param idProyInv             Long que contiene el identificador del proyecto de inversion
     * @param tipoPlanAccion        String que contiene la información del tipo de plan de acción
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPaActUbiPotObraDTO con la información correspondiente
     */
    @GetMapping("/eliminar_paactubipotobra_por_id/{id}/{idProyInv}/{tipoPlanAccion}")
    @ResponseBody
    public PaActUbiPotObraDTO eliminarProyectoPotUbicacion(@PathVariable("id") Long idUbiObra, @PathVariable("idProyInv") Long idProyInv, @PathVariable("tipoPlanAccion") String tipoPlanAccion, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        restPaActUbiPotObraDTO.agregarUsuario(usuarioSesion);
        return restPaActUbiPotObraDTO.delete("/paprogramacion/core_controller_paprogramacion_eliminar_paactubipotobra_por_id/" + idUbiObra + "/" + idProyInv + "/" + tipoPlanAccion, new ParameterizedTypeReference<PaActUbiPotObraDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar pa act ubi pot obra instr
     * @param idPotInstr        Long que contiene el identificador del pot instr
     * @param idProyInv         Long que contiene el identificador del proyecto de inversion
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPaActUbiPotObraInstrDTO con la información correspondiente
     */
    @GetMapping("/eliminar_pa_act_ubi_pot_obra_instr/{idPotInstr}/{idProyINv}")
    @ResponseBody
    public PaActUbiPotObraInstrDTO eliminarPaActUbiPotObraInstr(@PathVariable("idPotInstr") Long idPotInstr, @PathVariable("idProyINv") Long idProyInv, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        restPaActUbiPotObraInstrDTO.agregarUsuario(usuarioSesion);

        return restPaActUbiPotObraInstrDTO.delete("/paprogramacion/eliminar_pa_act_ubi_pot_obra_instr/" + idPotInstr + "/" + idProyInv, new ParameterizedTypeReference<PaActUbiPotObraInstrDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar instrumento proyecto instrumento
     * @param peticion          objeto PaActUbiPotObraInstrDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPaActUbiPotObraInstrDTO con la información correspondiente
     */
    @PostMapping("/registrar_instrumento_proyecto_instrumento")
    @ResponseBody
    public PaActUbiPotObraInstrDTO registrarInstrumentoPaActUbiPotObraInstr(PaActUbiPotObraInstrDTO peticion, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComoSolucionarPddController.class);
        }
        restPaActUbiPotObraInstrDTO.agregarUsuario(usuarioSesion);
        return restPaActUbiPotObraInstrDTO.post(parametro, new ParameterizedTypeReference<PaActUbiPotObraInstrDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_INSTRUMENTO_PROYECTO_INSTRUMENTO, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar pot proyecto instrumento por filtro
     * @param idPotProyecto     Long que contiene el identificador del pot proyecto
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar_pot_proyecto_instrumento_por_filtro/{idPotProyecto}")
    @ResponseBody
    public GenericoDTO consultarPotProyectoInstrumentoDTOPorFiltro(@PathVariable("idPotProyecto") Long idPotProyecto) {
        PotProyectoInstrumentoDTO potProyectoInstrumentoDTO = new PotProyectoInstrumentoDTO();
        potProyectoInstrumentoDTO.setIdPotProyecto(idPotProyecto);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(potProyectoInstrumentoDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, potProyectoInstrumentoDTO.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComoSolucionarPddController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_POT_PROYECTO_INSTRUMENTO_POR_FILTRO, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar programacion ubicacion pot
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/programacionubicacionpotcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}