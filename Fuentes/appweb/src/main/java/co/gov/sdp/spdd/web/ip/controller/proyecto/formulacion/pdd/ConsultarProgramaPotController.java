package co.gov.sdp.spdd.web.ip.controller.proyecto.formulacion.pdd;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadPotDTO;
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
 * Clase que maneja los metodos y las peticiones necesarias para consultar programa pot
 * @author eleal@sumset.com
 * @version 1.0 31/07/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pddDTO",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ConsultarProgramaPotController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<PddMpEntidadPotDTO> entidadPotRest;

    /**
     * Implementación del metodo para consultar todos los pot obra
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-todos-pot-obra")
    @ResponseBody
    public GenericoDTO consultarTodosPotobta() {
        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_POTOBRA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para guardar mp entidad pot
     * @param mpEntidad         objeto PddMpEntidadPotDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto entidadPotRest con la información correspondiente
     */
    @PostMapping("/guardar-mp-entidad-pot")
    @ResponseBody
    public PddMpEntidadPotDTO guardarPddMpEntidadPot(PddMpEntidadPotDTO mpEntidad,
                                                     @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(mpEntidad);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, mpEntidad.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ConsultarProgramaMpController.class);
        }
        entidadPotRest.agregarUsuario(usuarioSesion);
        if (mpEntidad.getIdMpEntPot() != null) {
            return entidadPotRest.put(mpEntidad, PddMpEntidadPotDTO.class,
                    NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDDMPENTIDADPOT,
                    NHSPDDConstantes.TIPO_CORE);
        }
        return entidadPotRest.post(parametro, new ParameterizedTypeReference<PddMpEntidadPotDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDDMPENTIDADPOT, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar meta producto entidad pot
     * @param idMpEntidad       Long que contiene el identificador correspondiente
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-meta-producto-entidad-pot/{id}")
    @ResponseBody
    public GenericoDTO obtenerMpEntidadPotPorIdMpEntidad(@PathVariable("id") Long idMpEntidad) {
        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_TODOS_PDD_ID_PROYPOT + idMpEntidad,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para eliminar entidad pot
     * @param idMpEntPot        Long que contiene el identificador correspondiente
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto entidadPotRest con la información correspondiente
     */
    @GetMapping("/eliminar-entidad-pot/{id}")
    @ResponseBody
    public PddMpEntidadPotDTO eliminarPot(@PathVariable("id") Long idMpEntPot,
                                          @ModelAttribute("usuarioSesion") String usuarioSesion) {
        entidadPotRest.agregarUsuario(usuarioSesion);
        return entidadPotRest.delete(NHSPDDConstantes.CORE_CONTROLLER_PETICION_ELIMINAR_PDD_ID_MP_ENT_POT + idMpEntPot,
                new ParameterizedTypeReference<PddMpEntidadPotDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar pot por su identificador
     * @param idMpEntPot        Long que contiene el identificador correspondiente
     * @return objeto entidadPotRest con la información correspondiente
     */
    @GetMapping("/consultar-pot-por-id/{id}")
    @ResponseBody
    public PddMpEntidadPotDTO consultarPddMpEntidadPotPorIdMpEntidadPot(@PathVariable("id") Long idMpEntPot) {
        return entidadPotRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDD_MP_ENTIDAD_POT_ID + idMpEntPot,
                new ParameterizedTypeReference<PddMpEntidadPotDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar consultar programa pot
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/consultarprogramapotcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
