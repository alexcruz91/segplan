package co.gov.sdp.spdd.web.bp.controller.registro.proyectos;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.util.MetodosRest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que permite controlar las peticiones que se necesiten para las observaciones del proyecto
 * @author Nicolas Zuluaga
 * @version 1.0 06/08/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle", "proyecto",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ObservacionesController {

    @Autowired
    MetodosRest<BpProyectoInversionDTO> proyectoRest;

    /**
     * Implementación del metodo para agregar observaciones al proyecto
     * @param peticion          objeto BpProyectoInversionDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto proyectoRest con la información correspondiente
     */
    @PostMapping("/agregar-observaciones-proy")
    @ResponseBody
    public BpProyectoInversionDTO agregarObservaciones(BpProyectoInversionDTO peticion,
                                                       @ModelAttribute("usuarioSesion") String usuarioSesion) {

        BpProyectoInversionDTO proyectoDto = proyectoRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + peticion.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        proyectoDto.setEsRegistro(1L);
        if (proyectoDto.getPestana() != null && proyectoDto.getPestana().contains("13")) {
            String auxiliar = proyectoDto.getPestana().replace("13", "");
            proyectoDto.setPestana(auxiliar);
        }
        proyectoDto.setObseracionReg(peticion.getObseracionReg());
        proyectoDto.setModuloAsociado("observaciones");


        proyectoRest.agregarUsuario(usuarioSesion);
        return proyectoRest.put(proyectoDto, BpProyectoInversionDTO.class,
                "/bpproyinv/modificar_bp_proyecto_inversion", NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar observaciones
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/observacionescontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
