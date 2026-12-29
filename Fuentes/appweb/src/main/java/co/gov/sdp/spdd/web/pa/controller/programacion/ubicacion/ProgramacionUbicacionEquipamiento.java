package co.gov.sdp.spdd.web.pa.controller.programacion.ubicacion;

import co.gov.sdp.nhspdd.common.dto.EquipamientoDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEquipamentoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para programacion ubicacion equipamiento
 * @author eleal@sumset.com
 * @version 1.0 17/11/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ProgramacionUbicacionEquipamiento {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<PaActUbiEquipamentoDTO> paActUbiEquipamentoRest;

    @Autowired
    private MetodosRest<RespuestaDTO> respuestaRest;

    /**
     * Implementación del metodo para obtener poblacion por identficador de proyecto de inversion
     * @param idUbicacion                   Long que contiene el identificador de la ubicación
     * @param idPlanAperturaAnterior        Long que contiene el identificador del plan de apertura anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerEquipamientoPaProgramacion/{id}/{idPlanAperturaAnterior}")
    @ResponseBody
    public GenericoDTO obtenerPoblacionPorIdProyectoInversion(
            @PathVariable("id") Long idUbicacion, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        return listaGenerico.get("/paprogramacion/obtener_pa_act_ubi_equipamento/" + idUbicacion + "/" + idPlanAperturaAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para guardar equipamiento pa programacion
     * @param peticion          objeto PaActUbiEquipamentoDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return ojeto paActUbiEquipamentoRest con la información correspondiente
     */
    @PostMapping("/guardarEquipamientoPaProgramacion")
    @ResponseBody
    public PaActUbiEquipamentoDTO guardarPaActUbiEquipamento(PaActUbiEquipamentoDTO peticion,
                                                             @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionUbicacionEquipamiento.class);
        }
        paActUbiEquipamentoRest.agregarUsuario(usuarioSesion);
        return paActUbiEquipamentoRest.post(parametro, new ParameterizedTypeReference<PaActUbiEquipamentoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CREAR_PA_ACT_UBI_EQUIPAMENTO, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener equipamientos por sector y categoria
     * @param idCategoria       String que contiene el identificador de la categoría
     * @param idSector          String que contiene el identificador del sector
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerEquipamientosPorSectorYCategoria/{idCategoria}/{idSector}")
    @ResponseBody
    public GenericoDTO obtenerEquipamentosPorSectorYCategoria(@PathVariable("idCategoria") String idCategoria,
                                                              @PathVariable("idSector") String idSector) {
        EquipamientoDTO peticion = new EquipamientoDTO();
        peticion.setIdLsCategoria(Long.valueOf(idCategoria));
        peticion.setIdLsSector(Long.valueOf(idSector));
        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionUbicacionEquipamiento.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_EQUIPAMENTOS_POR_SECTOR_Y_CATEGORIA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar pa act ubi equipamento
     * @param idUbiEquip        Long que contiene el identificador del ubi equipo
     * @param idProyInv         Long que contiene el identificador del proyecto de inversion
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto respuestaRest con la información correspondiente
     */
    @GetMapping("/eliminarPaActUbiEquipamento/{id}/{idProyInv}")
    @ResponseBody
    public RespuestaDTO eliminarPaActUbiEquipamento(@PathVariable("id") Long idUbiEquip, @PathVariable("idProyInv") Long idProyInv,
                                                    @ModelAttribute("usuarioSesion") String usuarioSesion) {
        respuestaRest.agregarUsuario(usuarioSesion);
        return respuestaRest.delete("/paprogramacion/eliminar_pa_act_ubi_equipamento_por_id/" + idUbiEquip + "/" + idProyInv,
                new ParameterizedTypeReference<RespuestaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar programacion ubicacion equipamiento
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/programacionubicacionequipamientocontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
