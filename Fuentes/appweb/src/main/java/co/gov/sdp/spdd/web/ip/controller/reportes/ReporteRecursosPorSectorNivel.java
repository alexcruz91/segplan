package co.gov.sdp.spdd.web.ip.controller.reportes;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddReporteRecursosNivelDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.SectorSeguridadDTO;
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

import javax.servlet.http.HttpServletRequest;

/**
 * Clase que maneja los metodos y las peticiones necesarias para reporte recursos por sector nivel
 * @author eleal@sumset.com
 * @version 1.0 13/10/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReporteRecursosPorSectorNivel {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    MetodosRest<RespuestaReporteDTO> respuestaResporteRest;

    @Autowired
    MetodosRest<RespuestaApiDTO<SectorSeguridadDTO>> sector;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    HttpServletRequest request;

    /**
     * Implementación del metodo para obtener todos pdd reportes ip
     * @param peticion      objetp PddDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener-todos-pdd-reportes-ip")
    @ResponseBody
    public GenericoDTO resultadoRecursosPorSectorNivel(PddDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener reporte resultado recursos por sector nivel
     * @param idPdd         Long que contine el identificador pdd
     * @param version       String que contiene la version
     * @param tipoDoc       Long que contiene el tipo doc
     * @param sector        String que contiene el sector
     * @return objeto respuestaResporteRest con la información correspondiente
     */
    @GetMapping("/reporte-resultado-recursos-por-sector-nivel/{idpdd}/{version}/{tipodoc}/{sector}")
    @ResponseBody
    public RespuestaReporteDTO obtenerReporteResultadoRecursosPorSectorNivel(@PathVariable("idpdd") Long idPdd, @PathVariable("version") String version,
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
                }, NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_RECURSOS_POR_NIVEL_Y_SECTOR,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para cargar todos sectores seguridad
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/cargar-todos-sectores-seguridad")
    @ResponseBody
    public RespuestaApiDTO<SectorSeguridadDTO> cargarTodosSectoresSeguridad() {
        RespuestaApiDTO<SectorSeguridadDTO> res;
        res = sector.get(NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_CARGAR_TODOS_SECTORES_SEGURIDAD, new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
        }, NHSPDDConstantes.TIPO_CORE);

        return res;

    }

    /**
     * Implementación del metodo para limpiar reportes recursos por sector nivel
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reportesrecursosporsectornivelcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
