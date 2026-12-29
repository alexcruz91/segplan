package co.gov.sdp.spdd.web.bp.controller.reportes;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.UsuariosDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.administracion.usuario.AdministracionUsuariosController;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que permite controlar las peticiones que se necesiten para el Reporte de iniciativas ciudadanas
 * @author Nicolas Zuluaga
 * @version 1.0 04/09/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReporteIniciativasCiudadanasController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Implementación del metodo para consultar localidades iniciativas ciudadanas
     * @param model             modelo necesario para la consulta
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consulta-localidades-iniciativas-ciudadanas")
    @ResponseBody
    public GenericoDTO consultarLocalidadesIniciativasCiudadanas(Model model,
                                                                 @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        UsuariosDTO usuario = new UsuariosDTO();

        usuario.setNombreUsuario(usuarioSesion);
        try {
            parametro = mapper.writeValueAsString(usuario);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, usuario.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, AdministracionUsuariosController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_OBTENER_ENTIDADES_LOCALIDADES_ASIGNADOS,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consulta origen de iniciativas ciudadanas
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consulta-origen-iniciativas-ciudadanas")
    @ResponseBody
    public GenericoDTO consultarOrigenIniciativas() {

        return listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLER_PETICION_OBTENER_ARGUMENTO_ORIGEN,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consulta viabilidad iniciativas ciudadanas
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consulta-viabilidad-iniciativas-ciudadanas")
    @ResponseBody
    public GenericoDTO consultarViabilidadIniciativas() {

        return listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_INICIATIVA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consulta sectores iniciativas ciudadanas
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consulta-sectores-iniciativas-ciudadanas")
    @ResponseBody
    public GenericoDTO consultarSectoresIniciativas() {

        return listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_SECTORES,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar linea de inversion iniciativas
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consulta-linea-inversion-iniciativas-ciudadanas")
    @ResponseBody
    public GenericoDTO consultarLineaInversionIniciativas() {

        return listaGenerico.get(
                "/administracion_lista_simple/obtener_linea_inversion",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar reportes de iniciativas ciudadanas
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reportesiniciativasciudadanascontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
