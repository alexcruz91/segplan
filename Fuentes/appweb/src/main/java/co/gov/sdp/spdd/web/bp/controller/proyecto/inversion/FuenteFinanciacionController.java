package co.gov.sdp.spdd.web.bp.controller.proyecto.inversion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFinanciaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.util.BpUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para las fuentes de financiacion
 * @author eleal@sumset.com
 * @version 1.0 06/06/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle", "proyecto",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class FuenteFinanciacionController {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<BpProyInvFinanciaDTO> fuenteFinancia;

    @Autowired
    private MetodosRest<BpProyectoInversionDTO> listaProyecto;

    @Autowired
    BpUtil bpUtil;

    /**
     * Implementación del metodo para obtener fuentes de financiacion por identificación del proyecto de inversión
     * @param tokenSesionSeguridad      String que contiene el token de Sesion para la Seguridad de la consulta
     * @param idProyInv                 Long que representa al proyecto de inversión
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerFuentesFinanciacion/{id}")
    @ResponseBody
    public GenericoDTO obtenerTodosProyInvFianciaPorIdProyInversion(
            @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad, @PathVariable("id") Long idProyInv) {


        BpProyInvFinanciaDTO bpProyInvFinanciaDTO = new BpProyInvFinanciaDTO();
        bpProyInvFinanciaDTO.setIdProyInversion(idProyInv);

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(bpProyInvFinanciaDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        listaGenerico.agregarToken(tokenSesionSeguridad);
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BP_OBTENER_TODAS_FUENTES_FINANCIACION_PYOYECT, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para registrar Bp proyecto de inversión Financiro
     * @param proyectoInvFinancia       objeto BpProyInvFinanciaDTO
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto fuenteFinancia con la información correspondiente
     */
    @PostMapping("/registrarBpProyInvFinancia")
    @ResponseBody
    public BpProyInvFinanciaDTO registrarBpProyInvFinancia(BpProyInvFinanciaDTO proyectoInvFinancia,
                                                           @ModelAttribute("usuarioSesion") String usuarioSesion) {


        fuenteFinancia.agregarUsuario(usuarioSesion);
        if (proyectoInvFinancia.getIdFuente() == null) {

            String parametro = "";

            try {
                parametro = mapper.writeValueAsString(proyectoInvFinancia);
            } catch (JsonProcessingException e) {

                e.printStackTrace();
            }

            return fuenteFinancia.post(parametro, new ParameterizedTypeReference<BpProyInvFinanciaDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_BP_REGISTRAR_FUENTE_FINANCIACION_PYOYECT, NHSPDDConstantes.TIPO_CORE);
        } else {
            return fuenteFinancia.put(proyectoInvFinancia, BpProyInvFinanciaDTO.class, NHSPDDConstantes.CORE_CONTROLLER_BP_MODIFICAR_FUENTE_FINANCIACION, NHSPDDConstantes.TIPO_CORE);

        }
    }

    /**
     * Implementación del metodo para eliminar Bp proyecto de inversión Financiro por el identificador de la fuente
     * @param idFuente          Long que representa al identificador de la fuente
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto fuenteFinancia con la información correspondiente
     */
    @GetMapping("/eliminarBpProyInvFinancia/{idFuente}")
    @ResponseBody
    public BpProyInvFinanciaDTO eliminarProyInvFinanciaPorId(@PathVariable("idFuente") Long idFuente,
                                                             @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        BpProyInvFinanciaDTO bpProyInvFinanciaDTO = new BpProyInvFinanciaDTO();
        bpProyInvFinanciaDTO.setIdFuente(idFuente);

        try {
            parametro = mapper.writeValueAsString(bpProyInvFinanciaDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        fuenteFinancia.agregarUsuario(usuarioSesion);
        return fuenteFinancia.post(parametro, new ParameterizedTypeReference<BpProyInvFinanciaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_INV_FINANCIA, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para la confirmacion de tab fuentes por el identificador del proyecto de inversión
     * @param idProyInv         Long que representa al identificador del proyecto de inversión
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaProyecto con la información correspondiente
     */
    @GetMapping("/confirmacion_tab_fuentes/{id}")
    @ResponseBody
    public BpProyectoInversionDTO setearTabFuentes(@PathVariable("id") Long idProyInv,
                                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {

        BpProyectoInversionDTO proyectoDto = listaProyecto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + idProyInv,
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        if (proyectoDto.getPestana() != null && proyectoDto.getPestana().contains("7")) {
            String auxiliar = bpUtil.modificarPestania(proyectoDto.getPestana(), "7");
            proyectoDto.setPestana(auxiliar);
        }

        listaProyecto.agregarUsuario(usuarioSesion);
        return listaProyecto.put(proyectoDto, BpProyectoInversionDTO.class,
                "/bpproyinv/modificar_bp_proyecto_inversion", NHSPDDConstantes.TIPO_CORE);


    }

    /**
     * Implementación del metodo para agregar editar fuentes financiacion por el identificador del proyecto de inversión
     * @param idProyInv         Long que representa al identificador del proyecto de inversión
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaProyecto con la información correspondiente
     */
    @GetMapping("/agregarEditarFuentesFinanciacion/{id}")
    @ResponseBody
    public BpProyectoInversionDTO agregarEditarClasificacionIp(@PathVariable("id") Long idProyInv,
                                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {
        BpProyectoInversionDTO proyecto = new BpProyectoInversionDTO();
        proyecto.setIdProyInversion(idProyInv);
        BpProyectoInversionDTO proyectoDto = listaProyecto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + proyecto.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        if (proyectoDto.getPestana() != null && proyectoDto.getPestana().contains("7")) {
            String auxiliar = bpUtil.modificarPestania(proyectoDto.getPestana(), "7");
            proyectoDto.setPestana(auxiliar);
        }
        listaProyecto.agregarUsuario(usuarioSesion);
        return listaProyecto.put(proyectoDto, BpProyectoInversionDTO.class,
                "/bpproyinv/modificar_bp_proyecto_inversion", NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para limpiar fuente de financiación
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/fuentefinanciacioncontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
