
package co.gov.sdp.spdd.web.afs.controller.parametro.consecutivo;

import co.gov.sdp.nhspdd.common.dto.ConsecutivoDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;

/**
 * Clase que maneja los metodos del controlador y maneja las peticiones necesarias para ConsecutivosController
 * @author Raul londono Murillo
 * @version 1.0 07/02/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ConsecutivosController {

    @Autowired
    private MetodosRest<ConsecutivoDTO> restconse;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidadRest;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    ObjectMapper mapper;

    /**
     * Implementación del metodo para consultar consecutivo
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String con información del token session de seguridad
     * @param usuarioSesion                 String con información del usuario de sesión
     * @param codigoEntidadUsuario          String con información del codigo de entidad del usuario
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto
     * @param nombreUsuarioSesion           String con información del nombre del usuario de sesión
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que le corresponda a NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/consultar-consecutivo")
    public String consultarConsecutivo(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                       @ModelAttribute("usuarioSesion") String usuarioSesion,
                                       @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                       @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                       @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
                                       RedirectAttributes redirectAttributes) {


        RespuestaApiDTO<EntidadSeguridadDTO> entidad = entidadRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_TODOS, new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
        }, NHSPDDConstantes.TIPO_SEGURIDAD);


        ConsecutivoDTO consecutivo = new ConsecutivoDTO();
        consecutivo.setPagina(0);
        consecutivo.setTamanioPagina(Integer.MAX_VALUE);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(consecutivo);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                    consecutivo.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ConsecutivosController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_OBTENER_TODOS_CONSECUTIVO,
                NHSPDDConstantes.TIPO_CORE);


        model.addAttribute("entidades", entidad.getObjetos());
        model.addAttribute("listConsecutivo", res.getLstObjectsDTO());

        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {

            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null &&
                    request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {
                return "afs/parametros-consecutivos/consultar-consecutivo";

            }
        }

        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;
    }

    /**
     * Implementación del metodo para editar consecutivo
     * @param con                       objeto ConsecutivoDTO
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos
     *                                  necesarios para la consulta
     * @param usuarioSesion             String con información del usuario de sesión
     * @return redirección a la ruta consultar-consecutivo
     */
    @PostMapping("/editarConsecutivo")
    public String editarConsecutivo(ConsecutivoDTO con, RedirectAttributes redirectAttributes,
                                    @ModelAttribute("usuarioSesion") String usuarioSesion) {

        restconse.agregarUsuario(usuarioSesion);
        ConsecutivoDTO consecutivo = restconse.put(con, ConsecutivoDTO.class,

                NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_MODIFICAR_CONSECUTIVO,
                NHSPDDConstantes.TIPO_CORE);

        redirectAttributes.addFlashAttribute("mensaje", consecutivo.getMsgRespuesta());
        return "redirect:/consultar-consecutivo";
    }

    /**
     * Implementación del metodo para limpiar consecutivos
     * @param sessionStatus     objeto de tipo SessionStatus
     */
	@RequestMapping("/consecutivoscontrollercleanup")
	public void cleanUp(SessionStatus sessionStatus) {
		sessionStatus.setComplete();
	}

}
