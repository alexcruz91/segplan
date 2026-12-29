package co.gov.sdp.spdd.web.bp.controller.proyecto.inversion;

import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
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
 * Clase que permite controlar las peticiones que se necesiten en gerencia o responsable del proyecto
 * @author eleal@sumset.com
 * @version 1.0 18/06/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class GerenciaOResponsableProyectoController {


    @Autowired
    private MetodosRest<BpProyectoInversionDTO> proyectoInversion;

    @Autowired
    private MetodosRest<EntidadSeguridadDTO> entidadSeguridad;


    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;

    @Autowired
    BpUtil bpUtil;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<RespuestaDTO> listaGenerico;

    /**
     * Implementación del metodo para modificar el responsable del proyecto
     * @param peticion      objeto BpProyectoInversionDTO
     * @param usuario       String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto proyectoInversion con la información correspondiente
     */
    @PostMapping("/modificarResponsableDelProyecto")
    @ResponseBody
    public BpProyectoInversionDTO modificarResponsableDelProyecto(BpProyectoInversionDTO peticion, @ModelAttribute("usuarioSesion") String usuario) {

        BpProyectoInversionDTO proyectoDto = proyectoInversion.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + peticion.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        //La bandera es null cuando hago esta peticion en un capitulo diferente al 10BP
        if (peticion.getBanderaActualizacion10BP() == null) {

            proyectoDto.setUsuarioInscripcion(usuario);
            proyectoDto.setIdLsEstado(peticion.getIdLsEstado());
            proyectoDto.setEsRegistro(0L);
            proyectoDto.setVersion(1L);
        }
        if (proyectoDto.getPestana() != null && proyectoDto.getPestana().contains("11")) {
            String auxiliar = bpUtil.modificarPestania(proyectoDto.getPestana(), "11");
            proyectoDto.setPestana(auxiliar);
        }

        proyectoInversion.agregarUsuario(usuario);

        proyectoInversion.put(proyectoDto, BpProyectoInversionDTO.class,
                "/bpproyinv/modificar_bp_proyecto_inversion", NHSPDDConstantes.TIPO_CORE);

        return proyectoInversion.put(peticion, BpProyectoInversionDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_BP_MODIFICAR_RESPONSABLE_PROYECTO_INVERSION,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener proyecto inversion por su identificación
     * @param idProyInv     Long que representa al identificador del proyecto de inversión
     * @return objeto proyectoInversion con la información correspondiente
     */
    @GetMapping("/obtenerProyectoInversionPorId/{id}")
    @ResponseBody
    public BpProyectoInversionDTO obtenerProyectoInversionPorId(@PathVariable("id") Long idProyInv) {

        return proyectoInversion.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + idProyInv,
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener secciones por diligenciar de un proyecto en Actualización
     * @param idProyInv     Long que representa al identificador del proyecto de inversión
     * @return objeto proyectoInversion con la información correspondiente
     */
    @GetMapping("/obtenerSeccionesPendientesActualizacionPorIdProy/{id}")
    @ResponseBody
    public BpProyectoInversionDTO obtenerSeccionesPendientesActualizacionPorIdProy(@PathVariable("id") Long idProyInv) {
        return proyectoInversion.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION_SECCIONES_PENDIENTES + idProyInv,
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener entidad por proyecto de inversion
     * @param idProyInv     Long que representa al identificador del proyecto de inversión
     * @return objeto entidadSeguridad con la información correspondiente
     */
    @GetMapping("/core_controller_bpproyinv_consultar_entidad_por_id_proy_inv_c/{id}")
    @ResponseBody
    public EntidadSeguridadDTO obtenerEntidadPorProyectoDeInversion(@PathVariable("id") Long idProyInv) {

        return entidadSeguridad.get(NHSPDDConstantes.CORE_CONTROLER_PETICION_CONSULTAR_ENTIDAD_ID_PROY_INV + idProyInv,
                new ParameterizedTypeReference<EntidadSeguridadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para agregar archivo ucm por identificador del proyecto y por el momentoUCM
     * @param idProyecto        Long que representa al identificador del proyecto
     * @param momentoUCM        int que representa al moomento UCM
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/agregarArchivoUcm/{idProyecto}/{momentoUCM}")
    @ResponseBody
    public RespuestaDTO enviarArchivoUCM(@PathVariable("idProyecto") Long idProyecto, @PathVariable("momentoUCM") int momentoUCM) {
        BpProyectoInversionDTO proyectoDto = proyectoInversion.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + idProyecto,
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        RespuestaApiDTO<EntidadSeguridadDTO> enti = api.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + proyectoDto.getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
        }, NHSPDDConstantes.TIPO_SEGURIDAD);
        proyectoDto.setMomentoUcm(momentoUCM);
        proyectoDto.setNombreEntidad(enti.getObjetos().get(0).getNombre());
        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(proyectoDto);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, proyectoDto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProyectoInversionController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<RespuestaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ENVIAR_DOCUMENTOS_UCM, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar archivo ucm por identificador del documento y nombre del documento
     * @param idDocumento           Long que representa al identificador del documento
     * @param nombreDocumento       String que representa al nombre del documento
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarArchivoUcm/{idDocumento}/{nombreDocumento}")
    @ResponseBody
    public RespuestaDTO consultarArchivoUCM(@PathVariable("idDocumento") Long idDocumento, @PathVariable("nombreDocumento") String nombreDocumento) {

        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLER_CONSULTAR_DOCUMENTO_UCM + idDocumento + "/" + nombreDocumento,
                new ParameterizedTypeReference<RespuestaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para limpiar gerencia o responsable del proyecto
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/gerenciaoresponsableproyectocontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
