package co.gov.sdp.spdd.web.ip.controller.reportes;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para reporte programa ejecucion pot
 * @author eleal@sumset.com
 * @version 1.0 13/09/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReporteProgramaEjecucionPotController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Implementación del metodo para obtener todos los pot
     * @param peticion      objeto PotDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener-todos-los-pot-reportes-ip")
    @ResponseBody
    public GenericoDTO obtenerTodosPot(PotDTO peticion) {
        peticion.setPagina(0);
        peticion.setTamanioPagina(Integer.MAX_VALUE);

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IP_POT_OBTENER_TODOS,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar reporte programa ejecucion pot
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reporteprogramaejecucionpotcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
