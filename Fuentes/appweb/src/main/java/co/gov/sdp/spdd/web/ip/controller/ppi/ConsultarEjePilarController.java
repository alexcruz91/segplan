package co.gov.sdp.spdd.web.ip.controller.ppi;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddNivelAtribEntPpiDTO;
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
 * Clase que maneja los metodos y las peticiones necesarias para la consultar eje pilar
 * @author eleal@sumset.com
 * @version 1.0 19/08/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pddDTO",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ConsultarEjePilarController {
    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<RespuestaDTO> respuestaDto;

    /**
     * Método que permite listar todo el primer nivel relacionado a un plan de desarrollo
     * @param idPdd     Long que contiene el identificador Pdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-primer-nivel-por-pdd/{id}")
    @ResponseBody
    public GenericoDTO consultarTodoNivel1PorIdPdd(@PathVariable("id") Long idPdd) {
        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_NIVEL_PRESUPUESTAL_PPI + idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar nivel atributo 2 a n
     * @param nivelAtributo     objeto PddNivelAtribEntPpiDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-nivel-atributo-2-a-n")
    @ResponseBody
    public GenericoDTO consultarTodosLosNivelesAtributosPorIdNivelOCodigoEntidadDe2aN(
            PddNivelAtribEntPpiDTO nivelAtributo) {
        if (nivelAtributo.getCodigoEntidad().equals("")) {
            nivelAtributo.setCodigoEntidad(null);
        }

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(nivelAtributo);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_PDDNIVELATRIBUTO_DE_2_A_N_POR_IDPDDNIVEL_O_CODIGOENTIDAD,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar meta productos presupuestados
     * @param pddMpEntidad      objeto PddMpEntidadDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-meta-productos-presupuestados")
    @ResponseBody
    public GenericoDTO onsultarTodosPddMetaProductoPresupuestado(
            PddMpEntidadDTO pddMpEntidad) {

        if (pddMpEntidad.getCodigoEntidad().equals("")) {
            pddMpEntidad.setCodigoEntidad(null);
        }

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(pddMpEntidad);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PRESUPUESTO_DE_PDDMETAPRODUCTO,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar presupuesto nivel atributo 2 a n
     * @param nivelAtributo     objeto PddNivelAtribEntPpiDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-presupuesto-nivel-atributo-2-a-n")
    @ResponseBody
    public GenericoDTO consultarPresupuestoDeNivelAtrib2aN(
            PddNivelAtribEntPpiDTO nivelAtributo) {

        if (nivelAtributo.getCodigoEntidad().equals("")) {
            nivelAtributo.setCodigoEntidad(null);
        }

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(nivelAtributo);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PRESUPUESTO_DE_NIVELATRIBUTO_DE_2_A_N,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar todos pdd nivel por identificador pdd
     * @param idPdd     Long que contiene el identificador correspondiente
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-todos-pdd-nivel-por-id-pdd/{id}")
    @ResponseBody
    public GenericoDTO consultarTodosPddNivelPorIdPlanDesarrolloDistrital(@PathVariable("id") Long idPdd) {
        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_TODOS_PDD_NIVEL + idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para validar niveles atributo sin presupuesto
     * @param nivelAtributo     objeto PddNivelAtribEntPpiDTO
     * @return objeto respuestaDto con la información correspondiente
     */
    @GetMapping("/validar-niveles-atributo-sin-presupuesto")
    @ResponseBody
    public RespuestaDTO validarPddNivelesAtributosSinPresupuesto(PddNivelAtribEntPpiDTO nivelAtributo) {
        if (nivelAtributo.getCodigoEntidad().equals("")) {
            nivelAtributo.setCodigoEntidad(null);
        }

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(nivelAtributo);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return respuestaDto.post(parametro, new ParameterizedTypeReference<RespuestaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_VALIDAR_PDDNIVELATRIBUTO_SIN_PRESUPUESTO, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar consultar eje pilar
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/consultarejepilarcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
