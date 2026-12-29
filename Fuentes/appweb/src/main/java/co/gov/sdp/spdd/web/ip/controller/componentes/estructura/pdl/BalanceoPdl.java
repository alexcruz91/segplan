package co.gov.sdp.spdd.web.ip.controller.componentes.estructura.pdl;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.ArbolCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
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

/**
 * Clase que maneja los metodos y las peticiones necesarias para el balanceo Pdl
 * @author eleal@sumset.com
 * @version 1.0 14/09/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pddDTO", "tipoPdd", "pdl",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class BalanceoPdl {


    @Autowired
    private MetodosRest<ArbolCompromisoDTO> arbolRest;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<RespuestaDTO> respuestaRest;

    @Autowired
    private MetodosRest<PdlDTO> pdlRest;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Implementación del metodo para obtener balanceo Pdl
     * @param pdl           objeto PdlDTO
     * @param model         modelo necesario para la consulta
     * @param redirect      objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return redirección a la ruta ver-medicion-pdl
     */
    @PostMapping("/obtenerBalanceoPdl")
    public String obtenerBalanceoPdl(PdlDTO pdl, Model model, RedirectAttributes redirect) {
        model.addAttribute("pdl", pdl);
        return "redirect:/ver-medicion-pdl";

    }

    /**
     * Implementación del metodo para ver medicion pdl
     * @param pdl       objeto PdlDTO
     * @param model     modelo necesario para la consulta
     * @return vista ip/componentes-estructura-pdl/balanceo/ver-balanceo-pdl.html
     */
    @GetMapping("/ver-medicion-pdl")
    public String verBalanceoPdl(@ModelAttribute("pdl") PdlDTO pdl, Model model) {
        ArbolCompromisoDTO arbol = arbolRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_COMPONENTES_DESBALANCEADOS_ID_PLAN_LOCAL + pdl.getIdPlanLocal(), new ParameterizedTypeReference<ArbolCompromisoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
        PdlDTO pdlDTO = pdlRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL + pdl.getIdPlanLocal(),
                new ParameterizedTypeReference<PdlDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("pdl", pdlDTO);
        model.addAttribute("arbol", arbol.getMapObjetos());
        return "ip/componentes-estructura-pdl/balanceo/ver-balanceo-pdl.html";
    }

    /**
     * Implementación del metodo para obtener hijos Pdl
     * @param idNivel       Long que contiene el identificador del nivel
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerHijosPdl/{id}")
    @ResponseBody
    public GenericoDTO obtenerHijosPdl(@PathVariable("id") Long idNivel) {
        PdlNivelAtributoDTO peticion = new PdlNivelAtributoDTO();
        peticion.setIdPdlNivel(idNivel);
        peticion.setPagina(0);
        peticion.setTamanioPagina(Integer.MAX_VALUE);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NIVEL_ATRIBUTO_FILTRADO, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener Pdl nivel atributo
     * @param pdlNivelAtributo      Long que contiene el identificador del pdl nivel atributo
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerPdlNivelAtributo/{id}")
    @ResponseBody
    public GenericoDTO obtenerPdlNivelAtributo(@PathVariable("id") Long pdlNivelAtributo) {
        PdlNivelAtributoDTO peticion = new PdlNivelAtributoDTO();
        peticion.setIdAtributoPadre(pdlNivelAtributo);
        peticion.setPagina(0);
        peticion.setTamanioPagina(Integer.MAX_VALUE);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NIVEL_ATRIBUTO_FILTRADO, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para ver balanceo pdl
     * @param idPdl     Long que contiene el identificador Pdl
     * @return objeto respuestaRest con la información correspondiente
     */
    @GetMapping("/verBalanceoPdl/{idPdl}")
    @ResponseBody
    public RespuestaDTO verBalanceoPdl(@PathVariable("idPdl") Long idPdl) {
        return respuestaRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_VALIDAR_BALANCEO_PDL + idPdl, new ParameterizedTypeReference<RespuestaDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar balanceo pdl
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/balanceopdlcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
