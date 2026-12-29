package co.gov.sdp.spdd.web.ip.controller.reportes;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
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
 * Clase que maneja los metodos y las peticiones necesarias para reporte metas
 * plan de desarrollo local y sus indicadores
 * @author eleal@sumset.com
 * @version 1.0 21/06/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReporteMetasPlanDeDesarrolloLocalySusIndicadores {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    MetodosRest<RespuestaReporteDTO> respuestaResporteRest;

    /**
     * Implementación del metodo para obtener todos pdd
     * @param peticion      objeto PdlDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener-todos-los-pdl-reportes-ip")
    @ResponseBody
    public GenericoDTO obtenerTodosPdd(PdlDTO peticion) {
        peticion.setPagina(0);
        peticion.setTamanioPagina(Integer.MAX_VALUE);

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_POR_FILTRO_PDL, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener reporte resultado recursos global
     * @param idPdd         Long que contiene el identificador del pdd
     * @param tipoDoc       Long que contiene el tipo doc
     * @return objeto respuestaResporteRest con la información correspondiente
     */
    @GetMapping("/reporte-metas-plan-desarrollo-local-sus-indicadores/{idPdd}/{tipodoc}")
    @ResponseBody
    public RespuestaReporteDTO obtenerReporteResultadoRecursosGlobal(@PathVariable("idPdd") Long idPdd,
                                                                     @PathVariable("tipodoc") Long tipoDoc) {
        return respuestaResporteRest.get(
                "/ipreporte/generar_reporte_pdl_meta_producto_indicadores_por_id_pdl/" + idPdd + "/" + tipoDoc,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar reporte metas plan de desarrollo local y sus indicadores
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reportemetasplandedesarrollolocalysusindicadorescontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
