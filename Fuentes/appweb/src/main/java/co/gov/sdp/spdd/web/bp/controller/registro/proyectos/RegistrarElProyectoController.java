package co.gov.sdp.spdd.web.bp.controller.registro.proyectos;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPoliticaPublicaDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.archivos.planos.ArchivosPlanosController;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que permite controlar las peticiones que se necesiten para registrar el proyecto
 * @author Daniel Trujillo
 * @version 1.0 18/08/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle", "proyecto",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class RegistrarElProyectoController {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    MetodosRest<BpProyectoInversionDTO> proyectoRest;

    /**
     * Implementación del metodo para obtener todos los pdd de politica publica filtrado rp por su identificador
     * @param idPdd     Long que contiene el identificador correspondiente
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_todos_pdd_politica_publica_filtrado_rp/{id}")
    @ResponseBody
    public GenericoDTO obtenerBpProyectoInversionPorIdProyInv(@PathVariable("id") Long idPdd) {

        String parametro = "";
        PddPoliticaPublicaDTO pddPoliticaPublicaDTO = new PddPoliticaPublicaDTO();

        pddPoliticaPublicaDTO.setIdPlanDesarrollo(idPdd);

        try {
            parametro = mapper.writeValueAsString(pddPoliticaPublicaDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            pddPoliticaPublicaDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PDD_POLITICA_PUBLICA_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar ficha eb inicial y final por codigo de proyecto,
     * identificador del plan y por codigo de entidad
     * @param codigo            Long que contiene el código del proyecto
     * @param id                Long que contiene el identificador del plan
     * @param codigoEntidad     String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarFichaEbiInicialYFinal/{codigoProyecto}/{idPlan}/{codigoEntidad}")
    @ResponseBody
    public GenericoDTO consultarFichaEbiInicialYFinal(@PathVariable("codigoProyecto") Long codigo,
                                                      @PathVariable("idPlan") Long id, @PathVariable("codigoEntidad") String codigoEntidad) {

        BpProyectoInversionDTO proyecto = new BpProyectoInversionDTO();
        proyecto.setIdPlanDesarrolloDistrital(id);
        proyecto.setCodigoProyecto(codigo);
        proyecto.setCodigoEntidad(codigoEntidad);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(proyecto);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, proyecto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, RegistrarElProyectoController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_FICHAS_EBI_INICIAL_FINAL_POR_CODIGO_PROYINV,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar el proyecto de inversión
     * @param peticion      objeto BpProyectoInversionDTO
     * @param usuario       String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto proyectoRest con la información correspondiente
     */
    @PostMapping("/registraPI")
    @ResponseBody
    public BpProyectoInversionDTO registrarPI(BpProyectoInversionDTO peticion,
                                              @ModelAttribute("usuarioSesion") String usuario) {
        BpProyectoInversionDTO proyectoDto = proyectoRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + peticion.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        proyectoDto.setEsRegistro(1L);
        proyectoDto.setUsuarioRegistro(usuario);
        proyectoDto.setIdLsEstado(peticion.getIdLsEstado());
        proyectoDto.setVersion(proyectoDto.getVersion() + 1L);
        if (proyectoDto.getPestana() != null && proyectoDto.getPestana().contains("15")) {
            String auxiliar = proyectoDto.getPestana().replace("15", "");
            proyectoDto.setPestana(auxiliar);
        }
        proyectoRest.agregarUsuario(usuario);
        return proyectoRest.put(proyectoDto, BpProyectoInversionDTO.class, "/bpproyinv/modificar_bp_proyecto_inversion",
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para la solicitud de ajuste
     * @param peticion          objeto BpProyectoInversionDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto proyectoRest con la información correspondiente
     */
    @PostMapping("/solicitudAjuste")
    @ResponseBody
    public BpProyectoInversionDTO solicitudAjuste(BpProyectoInversionDTO peticion,
                                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {
        BpProyectoInversionDTO proyectoDto = proyectoRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + peticion.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        proyectoDto.setMensaje(peticion.getMensaje());
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(proyectoDto);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            proyectoDto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, RegistrarElProyectoController.class);
        }
        proyectoRest.agregarUsuario(usuarioSesion);
        return proyectoRest.post(parametro, new ParameterizedTypeReference<BpProyectoInversionDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_SOLICITUD_AJUSTE_CAP_9, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar el proyecto
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/registrarelproyectocontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
