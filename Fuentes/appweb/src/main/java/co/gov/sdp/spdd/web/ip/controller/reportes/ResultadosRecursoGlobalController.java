package co.gov.sdp.spdd.web.ip.controller.reportes;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.dto.ip.HisVPddDTO;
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
 * Clase que maneja los metodos y las peticiones necesarias para los resultados recurso global
 * @author Nicolas Zuluaga
 * @version 1.0 10/09/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ResultadosRecursoGlobalController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    MetodosRest<RespuestaReporteDTO> respuestaResporteRest;

    @Autowired
    MetodosRest<PddDTO> respuestaPddDTO;

    @Autowired
    MetodosRest<HisVPddDTO> respuestaHisVPddDTO;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Implementación del metodo para consultar programas de gonierno para reportes
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-programas-de-gonierno-para-reportes")
    @ResponseBody
    public GenericoDTO consultarProgramasDeGobierno() {
        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PRESUPUESTO_GET_OBTENER_PDD_TODOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener reporte resultado recursos global
     * @param idPdd             Long que contiene el identificador pdd
     * @param version           String que contiene la información de la version
     * @param tipoDoc           Long que contiene el identificador del tipo doc
     * @param sector            String que contiene la información del sector
     * @param idAtributo        Long que contiene el identificador del atributo
     * @param codNivel          Long que contiene información del codNivel
     * @return objeto respuestaResporteRest con la información correspondiente
     */
    @GetMapping("/reporte-resultado-recursos-global/{idPdd}/{version}/{tipodoc}/{sector}/{idAtributo}/{codNivel}")
    @ResponseBody
    public RespuestaReporteDTO obtenerReporteResultadoRecursosGlobal(@PathVariable("idPdd") Long idPdd,
                                                                     @PathVariable("version") String version, @PathVariable("tipodoc") Long tipoDoc,
                                                                     @PathVariable("sector") String sector, @PathVariable("idAtributo") Long idAtributo,
                                                                     @PathVariable("codNivel") Long codNivel) {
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

        if (idAtributo == 0) {
            peticion.setIdAtributo(null);
        } else {
            peticion.setIdAtributo(idAtributo);
        }

        if (codNivel == 0) {
            peticion.setCodigoNivel(null);
        } else {
            peticion.setCodigoNivel(codNivel);
        }
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
        }
        return respuestaResporteRest.post(parametro,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_RECURSOS_GLOBAL,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar pdd
     * @param idPdd         Long que contiene el identificador pdd
     * @param version       String que contiene la información de la version
     * @return objeto respuestaPddDTO con la información correspondiente
     */
    @GetMapping("/consultar-pdd/{idPdd}/{version}")
    @ResponseBody
    public PddDTO consultarPddPorIdPddYVersion(@PathVariable("idPdd") Long idPdd,
                                               @PathVariable("version") String version) {
        // Se debe verificar si trae parametros
        return respuestaPddDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_IP_REPORTE_OBTENER_PDD_POR_ID_PDD_Y_VERSION + idPdd + "/" + version,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar niveles pdd
     * @param idPdd     Long que contiene el identificador pdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-niveles-pdd/{idPdd}")
    @ResponseBody
    public GenericoDTO consultarNivelesPddPorIdPdd(@PathVariable("idPdd") Long idPdd) {
        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_TODOS_PDD_NIVEL + idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar HisPdd
     * @param idPdd         Long que contiene el identificador pdd
     * @param version       String que contiene la información de la version
     * @return objeto respuestaHisVPddDTO con la información correspondiente
     */
    @GetMapping("/consultar-HisPdd/{idPdd}/{version}")
    @ResponseBody
    public HisVPddDTO consultarHisPdd(@PathVariable("idPdd") Long idPdd,
                                      @PathVariable("version") String version) {
        return respuestaHisVPddDTO.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_IP_REPORTE_OBTENER_HISV_PDD_POR_ID_PDD_Y_VERSION + idPdd + "/" + version,
                new ParameterizedTypeReference<HisVPddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar niveles Hispdd
     * @param idHisPdd      Long que contiene el identificador de HisPdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-niveles-Hispdd/{idHisPdd}")
    @ResponseBody
    public GenericoDTO consultarNivelesPorIdPddYVersion(@PathVariable("idHisPdd") Long idHisPdd) {
        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_IP_REPORTE_OBTENER_TODOS_HISV_PDD_NIVEL_POR_ID_HISPDD
                + idHisPdd, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para limpiar resultados recurso global
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("resultadosrecursoglobalcleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
