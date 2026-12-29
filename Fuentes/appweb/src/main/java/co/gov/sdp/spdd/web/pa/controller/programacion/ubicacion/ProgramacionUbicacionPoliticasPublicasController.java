package co.gov.sdp.spdd.web.pa.controller.programacion.ubicacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoliticaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPoliticaDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl.JustificacionesController;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para programacion ubicacion politicas publicas
 * @author Nicolas Zuluaga
 * @version 1.0 09/11/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ProgramacionUbicacionPoliticasPublicasController {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    MetodosRest<PaActUbiPoliticaDTO> restPaActUbiPolitica;

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Implementación del metodo para obtener politicas publicas por ubicacion
     * @param idPaUbicacion                 Long que contiene el identificador de pa ubicación
     * @param idPlanAperturaAnterior        Long que contiene el identificador del plan de apertura anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-politicas-publicas-por-ubicacion/{id}/{idPlanAperturaAnterior}")
    @ResponseBody
    public GenericoDTO obtenerPoliticasPublicasPorUbicacion(
            @PathVariable("id") Long idPaUbicacion, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        return listaGenerico.get("/paprogramacion/obtener_pa_act_ubi_politica/" + idPaUbicacion + "/" + idPlanAperturaAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar politica publica por ubicacion
     * @param idPaUbicacion     Long que contiene el identificador de pa ubicación
     * @param idProyInv         Long que contiene el identificador del proyecto de inversion
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPaActUbiPolitica con la información correspondiente
     */
    @GetMapping("/eliminar-politica-publica-por-ubicacion/{id}/{idProyInv}")
    @ResponseBody
    public PaActUbiPoliticaDTO eliminarPoliticaPublicaPorUbicacion(@PathVariable("id") Long idPaUbicacion, @PathVariable("idProyInv") Long idProyInv,
                                                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {
        restPaActUbiPolitica.agregarUsuario(usuarioSesion);
        return restPaActUbiPolitica.delete("/paprogramacion/eliminar-pa-act-ubi-politica/" + idPaUbicacion + "/" + idProyInv, new ParameterizedTypeReference<PaActUbiPoliticaDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para guardar pa act ubi politica
     * @param peticion          objeto PaActUbiPoliticaDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPaActUbiPolitica con la información correspondiente
     */
    @PostMapping("/guardar_pa_act_ubi_politica")
    @ResponseBody
    public PaActUbiPoliticaDTO guardarPaActUbiPoliticaDTO(PaActUbiPoliticaDTO peticion,
                                                          @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        restPaActUbiPolitica.agregarUsuario(usuarioSesion);
        return restPaActUbiPolitica.post(parametro, new ParameterizedTypeReference<PaActUbiPoliticaDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_GUARDAR_PA_ACT_UBI_POLITICA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener reporte resultado recursos por sector
     * @param peticion      objeto BpProyInvPoliticaDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener_todos_bp_proy_inv_politica_filtrado")
    @ResponseBody
    public GenericoDTO obtenerReporteResultadoRecursosPorSector(BpProyInvPoliticaDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionUbicacionPoliticasPublicasController.class);
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_POLITICA_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener politicas por proyecto y sin ubicacion
     * @param peticion      objeto BpProyInvPoliticaDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener_todos_bp_proy_inv_politica_por_proyecto_y_sin_ubicacion")
    @ResponseBody
    public GenericoDTO obtenerPoliticasPorProyectoNoInUbicacion(BpProyInvPoliticaDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionUbicacionPoliticasPublicasController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_POLITICA_POR_PROYECTO_NO_IN_UBICACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar programacion ubicacion politicas publicas
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/programacionubicacionpoliticaspublicascontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
