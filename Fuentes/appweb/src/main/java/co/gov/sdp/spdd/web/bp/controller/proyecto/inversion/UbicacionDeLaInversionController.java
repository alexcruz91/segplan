package co.gov.sdp.spdd.web.bp.controller.proyecto.inversion;

import co.gov.sdp.nhspdd.common.dto.ConfiguracionNotificacionDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.GestionArchivoUcmDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.util.BpUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que permite controlar las peticiones que se necesiten para la ubicacion de la inversion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class UbicacionDeLaInversionController {

    @Autowired
    private MetodosRest<BpProyectoInversionDTO> restBpProyectoInversion;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<GestionArchivoUcmDTO> listaGestionArchivoUcmDTO;

    @Autowired
    private MetodosRest<RespuestaDTO> listaRespuesta;

    @Autowired
    BpUtil bpUtil;

    @Autowired
    private ObjectMapper mapper;

    /**
     * Implementación del metodo para completar pestaña de ubicacion de inversion
     * por identificador del proyecto de inversión
     *
     * @param idProyInv     Long que representa el identificador del proyecto de inversión
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restBpProyectoInversion con la información correspondiente
     */
    @GetMapping("/completarPestaniaUbicacionInversion/{idProyecto}")
    @ResponseBody
    public BpProyectoInversionDTO editarEnfoqueGeneroProyInv(@PathVariable("idProyecto") Long idProyInv,
                                                             @ModelAttribute("usuarioSesion") String usuarioSesion) {

        BpProyectoInversionDTO proyectoDto = restBpProyectoInversion.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + idProyInv,
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        String auxiliar = "";

        if (proyectoDto.getPestana() != null && proyectoDto.getPestana().contains("10")) {
            auxiliar = bpUtil.modificarPestania(proyectoDto.getPestana(), "10");
            proyectoDto.setPestana(auxiliar);

        }

        restBpProyectoInversion.agregarUsuario(usuarioSesion);
        return restBpProyectoInversion.put(proyectoDto, BpProyectoInversionDTO.class,
                "/bpproyinv/modificar_bp_proyecto_inversion", NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo que tiene ubicaciones asociadas por codlimit
     *
     * @param codLimit Long que representa el codLimit
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/tieneUbicacionesAsociadasACodLimit/{codLimit}")
    @ResponseBody
    public GenericoDTO tieneUbicacionesAsociadasACodLimit(@PathVariable("codLimit") Long codLimit) {
        return listaGenerico.get("/bpproyinv/tiene_asociaciones_codlimit_pa/" + codLimit,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo que consulta la ficha ebi en UCM por proyecto de inversion
     *
     * @param idProyInversion Long que representa el id proyecto inversion
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-documento-ucm-idroyecto-inversion/{idProyInversion}")
    @ResponseBody
    public ResponseEntity<byte[]> consultarDocumentoUCMPorIdProyInversion(@PathVariable("idProyInversion") Long idProyInversion) {
        GestionArchivoUcmDTO respuesta = listaGestionArchivoUcmDTO.get("/bpproyinv/publico/consultar-documento-ucm-idroyecto-inversion/" + idProyInversion,
                new ParameterizedTypeReference<GestionArchivoUcmDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        // Here you have to set the actual filename of your pdf
        String filename = "Ficha_Ebi_"+idProyInversion+".pdf";
        headers.setContentDispositionFormData(filename, filename);
        headers.setCacheControl("must-revalidate, post-check=0, pre-check=0");
        return new ResponseEntity<>(respuesta.getContenFile(), headers, HttpStatus.OK);
    }

    /**
     * Implementación del metodo que notifica a los usuarios con rol admin si el geoproceso fue ejecutado exitosamente
     * o con error
     *
     * @param peticion DTO con los datos necesarios para consumir el servicio
     * @return objeto RespuestaDTO con la respuesta del servicio
     */
    @PostMapping("/notificar-estado-geoproceso")
    @ResponseBody
    public RespuestaDTO notificarEstadoGeoproceso(@RequestBody ConfiguracionNotificacionDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return listaRespuesta.post(parametro, new ParameterizedTypeReference<RespuestaDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_PUBLICO_NOTIFICAR_ESTADO_GEOPROCESO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar ubicación de inversion
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/ubicacioninversioncleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
