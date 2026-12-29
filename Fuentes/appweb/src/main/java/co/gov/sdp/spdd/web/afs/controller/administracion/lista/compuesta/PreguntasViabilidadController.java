package co.gov.sdp.spdd.web.afs.controller.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.dto.bp.BpPreguntasViabilidadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IPreguntasViabilidadController;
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
 * Clase que tiene los metodos de peticiones de preguntas viabilidad
 * @author eleal@sumset.com
 * @version 1.0 31/07/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion","urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class PreguntasViabilidadController implements IPreguntasViabilidadController {

    private static final String REDIRECT = "redirect:/consultar-pv";

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<BpPreguntasViabilidadDTO> viabilidadRest;

    @GetMapping("/consultar-pv")
    @Override
    public String consultarPreguntasViabilidad(
            Model model,
            @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
            @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
            @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
            @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion,
            HttpServletRequest request) {
        GenericoDTO dirigidoA = listaGenerico.get(
                "/administracion_lista_simple/obtener_argumento/Dirigido",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("dirigido", dirigidoA.getLstObjectsDTO());
        BpPreguntasViabilidadDTO bpPreguntasViabilidadDTO = new BpPreguntasViabilidadDTO();
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(bpPreguntasViabilidadDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }


        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_POST_OBTENER_PREGUNTAS_VIABILIDAD_TODOS,
                NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("listaPreguntas", res.getLstObjectsDTO());
        return "afs/listas/consultar-pv";
    }

    /**
     * Implementación del metodo para agregar preguntas viabilidad
     * @param peticion              objeto de tipo BpPreguntasViabilidadDTO con la información
     * @param redirectAttributes    objeto RedirectAttributes con los atributos necesarios para la consulta
     * @return una redirección a la ruta de la variable REDIRECT
     */
    @PostMapping("/agregarpreguntasViabilidad")
    public String agregarPreguntasViabilidad(BpPreguntasViabilidadDTO peticion, RedirectAttributes redirectAttributes) {
        if (peticion.getIdPreguntaViab() == null) {
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            BpPreguntasViabilidadDTO res = viabilidadRest.post(parametro, new ParameterizedTypeReference<BpPreguntasViabilidadDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_POST_REGISTRAR_PREGUNTAS_VIABILIDAD, NHSPDDConstantes.TIPO_CORE);
            redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, res.getMsgRespuesta());
            return REDIRECT;
        } else {
            BpPreguntasViabilidadDTO res = viabilidadRest.put(peticion, BpPreguntasViabilidadDTO.class, NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_POST_MODIFICAR_PREGUNTAS_VIABILIDAD,
                    NHSPDDConstantes.TIPO_CORE);
            redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, res.getMsgRespuesta());
            return REDIRECT;
        }
    }

    /**
     * Implementación del metodo para limpiar preguntas viabilidad
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/preguntasviabilidadcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
