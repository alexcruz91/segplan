package co.gov.sdp.spdd.web.ip.controller.componentes.estructura.pdd;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.ArbolCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorEntidadDTO;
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

/**
 * Clase que maneja los metodos y las peticiones necesarias para el balanceo
 * @author Bryan Muñoz
 * @version 1.0 28/04/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pddDTO", "tipoPdd",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class BalanceoController {

    @Autowired
    private MetodosRest<ArbolCompromisoDTO> arbolRest;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<RespuestaDTO> respuestaRest;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Implementación del metodo para obtener balanceo pdd
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param model                         modelo necesario para la consulta
     * @param pddDTO                        objeto PddDTO
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return vista ip/componentes-estructura-pdd/balanceo/ver-balanceo-pdd.html
     */
    @PostMapping("/obtener-balanceo-pdd")
    public String obtenerBalanceoPDD(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                     @ModelAttribute("usuarioSesion") String usuarioSesion,
                                     @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                     @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                     @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, Model model, PddDTO pddDTO, RedirectAttributes redirectAttributes) {

        ArbolCompromisoDTO arbol = arbolRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_COMPONENTES_DESBALANCEADOS_ID_PLAN_DESARROLLO + pddDTO.getIdPlanDesarrollo(), new ParameterizedTypeReference<ArbolCompromisoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("pddDTO", pddDTO);
        model.addAttribute("arbol", arbol.getMapObjetos());
        return "ip/componentes-estructura-pdd/balanceo/ver-balanceo-pdd.html";
    }

    /**
     * Implementación del metodo para ver balanceo pdd
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @return vista ip/componentes-estructura-pdd/balanceo/ver-balanceo-pdd.html
     */
    @GetMapping("/ver-balanceo-pdd")
    public String verBalanceoPDD(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                 @ModelAttribute("usuarioSesion") String usuarioSesion,
                                 @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                 @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                 @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion) {

        return "ip/componentes-estructura-pdd/balanceo/ver-balanceo-pdd.html";
    }

    /**
     * Implementación del metodo para consultar entidad mp
     * @param id        Long que contiene el identificador correspondiente
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-entidad-mp/{id}")
    @ResponseBody
    public GenericoDTO consultarEntidadPorIndicadorMetaProducto(@PathVariable("id") Long id) {
        PddMpIndicadorEntidadDTO pddMpEntidadDTO = new PddMpIndicadorEntidadDTO();
        pddMpEntidadDTO.setTamanioPagina(Integer.MAX_VALUE);
        pddMpEntidadDTO.setPagina(0);
        pddMpEntidadDTO.setIdMetaProdInd(id);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddMpEntidadDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pddMpEntidadDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_ENTIDADES, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar indicador mr
     * @param id        Long que contiene el identificador correspondiente
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-indicador-mr/{id}")
    @ResponseBody
    public GenericoDTO consultarIndicadorMetaProducto(@PathVariable("id") Long id) {
        PddMpIndicadorDTO pddMpIndicadorDTO = new PddMpIndicadorDTO();
        pddMpIndicadorDTO.setPagina(0);
        pddMpIndicadorDTO.setTamanioPagina(Integer.MAX_VALUE);
        pddMpIndicadorDTO.setIdMetaProducto(id);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddMpIndicadorDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pddMpIndicadorDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_INDICADOR, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar pdd nivel
     * @param id        Long que contiene el identificador correspondiente
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-pdd-nivel/{id}")
    @ResponseBody
    public GenericoDTO consultarPddNiveles(@PathVariable("id") Long id) {
        PddNivelAtributoDTO pddNivelAtributoDTO = new PddNivelAtributoDTO();
        pddNivelAtributoDTO.setIdPddNivel(id);
        pddNivelAtributoDTO.setPagina(0);
        pddNivelAtributoDTO.setTamanioPagina(Integer.MAX_VALUE);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddNivelAtributoDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pddNivelAtributoDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_POR_ID_NIVEL, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar balanceo pdd
     * @param idPdd     Long que contiene el identificador pdd
     * @return objeto respuestaRest con la información correspondiente
     */
    @GetMapping("/consultarBalanceoPdd/{idPdd}")
    @ResponseBody
    public RespuestaDTO consultarBalanceoPdd(@PathVariable("idPdd") Long idPdd) {
        return respuestaRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_VALIDAR_BALANCEO + idPdd, new ParameterizedTypeReference<RespuestaDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar balanceo
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/balanceocontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
