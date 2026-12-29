package co.gov.sdp.spdd.web.bp.controller.proyecto.inversion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvEtnicoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoblacionDTO;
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

import java.math.BigInteger;

/**
 * Clase que permite controlar las peticiones que se necesiten para la poblacion objetivo
 * @author eleal@sumset.com
 * @version 1.0 06/06/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle", "proyecto",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class PoblacionObjetivoController {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<BpProyInvPoblacionDTO> restGrupoEtario;

    @Autowired
    private MetodosRest<BpProyInvEtnicoDTO> restBpProyInvEtnico;

    @Autowired
    private MetodosRest<BpProyectoInversionDTO> restBpProyectoInversion;

    @Autowired
    BpUtil ppUtil;

    /**
     * Implementación del metodo para obtener poblacion por identificador del proyecto de inversión
     * @param idProyInv     Long que representa el identificador del proyecto de inversión
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerPoblacion/{id}")
    @ResponseBody
    public GenericoDTO obtenerPoblacionPorIdProyectoInversion(@PathVariable("id") Long idProyInv) {

        BpProyInvPoblacionDTO bpProyInvPoblacionDTO = new BpProyInvPoblacionDTO();
        bpProyInvPoblacionDTO.setIdProyInversion(idProyInv);
        bpProyInvPoblacionDTO.setPagina(0);
        bpProyInvPoblacionDTO.setTamanioPagina(null);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(bpProyInvPoblacionDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PROYECTOS_INVERSION_POBLACION_ASOCIADOS_A_PROYECTO_INVERSION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener sectores por identificador de la publación
     * @param idPoblacion       Long que representa el identificador de la población
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerSectores/{id}")
    @ResponseBody
    public GenericoDTO obtenerSectoresPorIdPoblacion(@PathVariable("id") Long idPoblacion) {

        BpProyInvEtnicoDTO bpProyInvEtnicoDTO = new BpProyInvEtnicoDTO();
        bpProyInvEtnicoDTO.setIdPoblacion(idPoblacion);
        bpProyInvEtnicoDTO.setPagina(0);
        bpProyInvEtnicoDTO.setTamanioPagina(null);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(bpProyInvEtnicoDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PROYECTOS_INVERSION_ETNICO_ASOCIADOS_A_PROYECTO_INV_POBLACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar grupos etarios
     * @param idProyInversion       Long que representa el identificador del proyecto de inversión
     * @param peticion              objeto BpProyInvPoblacionDTO
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restGrupoEtario con la información correspondiente
     */
    @PostMapping("/registrarGruposEtarios/{id}")
    @ResponseBody
    public BpProyInvPoblacionDTO registrarGrupoEtario(@PathVariable("id") Long idProyInversion,
                                                      BpProyInvPoblacionDTO peticion, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        restGrupoEtario.agregarUsuario(usuarioSesion);

        if (peticion.getIdPoblacion() == null) {
            // guardar
            peticion.setIdProyInversion(idProyInversion);

            // validacion si es no aplica grupo etario
            if (peticion.getNumero() == null) {
                peticion.setNumero(BigInteger.valueOf(0L));
            }

            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            return restGrupoEtario.post(parametro, new ParameterizedTypeReference<BpProyInvPoblacionDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_VARIOS_PROYECTOS_INVERSION_POBLACION_ASOCIADOS_A_PROYECTO_INVERSION,
                    NHSPDDConstantes.TIPO_CORE);
        }

        // editar

        try {
            mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return restGrupoEtario.put(peticion, BpProyInvPoblacionDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROY_INV_POBLACION, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para registrar sector condicion por identificador de la población
     * @param idPoblacion       Long que representa el identificador de la población
     * @param peticion          objeto BpProyInvEtnicoDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restBpProyInvEtnico con la información correspondiente
     */
    @PostMapping("/registrarSectorCondicion/{id}")
    @ResponseBody
    public BpProyInvEtnicoDTO registrarSectorCondicion(@PathVariable("id") Long idPoblacion,
                                                       BpProyInvEtnicoDTO peticion, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        restBpProyInvEtnico.agregarUsuario(usuarioSesion);
        if (peticion.getIdEtnico() == null) {
            // guardar
            peticion.setIdPoblacion(idPoblacion);
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            return restBpProyInvEtnico.post(parametro, new ParameterizedTypeReference<BpProyInvEtnicoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_PROYECTO_INVERSION_ETNICO_ASOCIADOS_A_PROYECTO_INVERSION,
                    NHSPDDConstantes.TIPO_CORE);
        }

        // editar

        try {
            mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return restBpProyInvEtnico.put(peticion, BpProyInvEtnicoDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROY_INV_ETNICO, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para eliminar grupo etario por su identificador
     * @param peticion          objeto BpProyInvPoblacionDTO
     * @param idPoblacion       Long que representa el identificador de la población
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restGrupoEtario con la información correspondiente
     */
    @PostMapping("/eliminarGrupoEtario/{id}")
    @ResponseBody
    public BpProyInvPoblacionDTO eliminarGrupoEtario(BpProyInvPoblacionDTO peticion,
                                                     @PathVariable("id") Long idPoblacion, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        restGrupoEtario.agregarUsuario(usuarioSesion);
        peticion.setIdPoblacion(idPoblacion);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return restGrupoEtario.post(parametro, new ParameterizedTypeReference<BpProyInvPoblacionDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_INV_POBLACION, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar sector por su identificador
     * @param peticion          objeto BpProyInvEtnicoDTO
     * @param idEtnico          Long que representa el identificador correspondiente
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restBpProyInvEtnico con la información correspondiente
     */
    @PostMapping("/eliminarSector/{id}")
    @ResponseBody
    public BpProyInvEtnicoDTO eliminarSector(BpProyInvEtnicoDTO peticion,
                                             @PathVariable("id") Long idEtnico, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        peticion.setIdEtnico(idEtnico);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        restBpProyInvEtnico.agregarUsuario(usuarioSesion);

        return restBpProyInvEtnico.post(parametro, new ParameterizedTypeReference<BpProyInvEtnicoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_ETNICO, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para editar enfoque del genero de proyecto de inversion
     * por el identificador del proyecto de inversión
     * @param peticion          objeto BpProyectoInversionDTO
     * @param idProyInv         Long que representa el identificador del proyecto de inversión
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restBpProyectoInversion con la información correspondiente
     */
    @PostMapping("/editarEnfoqueGeneroProyectoInversion/{id}")
    @ResponseBody
    public BpProyectoInversionDTO editarEnfoqueGeneroProyInv(BpProyectoInversionDTO peticion,
                                                             @PathVariable("id") Long idProyInv, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        BpProyectoInversionDTO proyectoDto = restBpProyectoInversion.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + peticion.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        String auxiliar = "";
        if (proyectoDto.getPestana() != null && proyectoDto.getPestana().contains("9")) {
            auxiliar = ppUtil.modificarPestania(proyectoDto.getPestana(), "9");
            proyectoDto.setPestana(auxiliar);

        }
        restBpProyectoInversion.agregarUsuario(usuarioSesion);
        proyectoDto.setEnfoqueGenero(peticion.getEnfoqueGenero());
        return restBpProyectoInversion.put(proyectoDto, BpProyectoInversionDTO.class,
                "/bpproyinv/modificar_bp_proyecto_inversion", NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar poblacion objetivo
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/poblacionobjetivocontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
