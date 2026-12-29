package co.gov.sdp.spdd.web.ip.controller.reportes;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddReporteRecursosNivelDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.administracion.lista.compuesta.ComponenteGastoController;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para reporte recursos por sector
 * @author Nicolas Zuluaga
 * @version 1.0 13/09/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReporteRecursosPorSector {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    MetodosRest<RespuestaReporteDTO> respuestaResporteRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Implementación del metodo para resultado recursos por sector
     * @param idPDD     Long que contiene el identificador pdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/core_ip_formulacion_controller_get_todas_versiones_his_pdd_por_id/{id}")
    @ResponseBody
    public GenericoDTO resultadoRecursosPorSector(@PathVariable("id") Long idPDD) {

        return listaGenerico.get("/ipformulacion/core_ip_formulacion_controller_get_todas_versiones_his_pdd_por_id/" + idPDD,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener reporte resultado recursos por sector
     * @param idPdd         Lod que contiene el identificador pdd
     * @param version       String que contiene la version
     * @param tipoDoc       Long que contiene el tipo doc
     * @param sector        String que contiene el sector
     * @return objeto respuestaResporteRest con la información correspondiente
     */
    @GetMapping("/reporte-resultado-recursos-por-sector/{idpdd}/{version}/{tipodoc}/{sector}")
    @ResponseBody
    public RespuestaReporteDTO obtenerReporteResultadoRecursosPorSector(@PathVariable("idpdd") Long idPdd, @PathVariable("version") String version,
                                                                        @PathVariable("tipodoc") Long tipoDoc, @PathVariable("sector") String sector) {
        PddReporteRecursosNivelDTO peticion = new PddReporteRecursosNivelDTO();
        peticion.setIdPdd(idPdd);
        if (version.equals("vacio")) {
            peticion.setVersion(null);
        } else {
            peticion.setVersion(version);
        }

        peticion.setFormatoArchivo(tipoDoc);
        if (sector.equals("vacio")) {
            peticion.setCodigoSector(null);
        } else {
            peticion.setCodigoSector(sector);
        }

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
        }
        return respuestaResporteRest.post(parametro, new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_RECURSOS_SECTOR,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar reporte recursos por sector
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reporterecursosporsectorcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
