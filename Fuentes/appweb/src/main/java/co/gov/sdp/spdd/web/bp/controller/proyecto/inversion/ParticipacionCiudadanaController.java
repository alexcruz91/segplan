package co.gov.sdp.spdd.web.bp.controller.proyecto.inversion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpAporteCiudadanoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvAporteDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvIniciativaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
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
 * Clase que permite controlar las peticiones que se necesiten para la Participacion ciudadana
 * @author eleal@sumset.com
 * @version 1.0 06/06/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ParticipacionCiudadanaController {

    @Autowired
    MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<BpAporteCiudadanoDTO> aporteRest;

    @Autowired
    private MetodosRest<BpProyInvIniciativaDTO> iniciativaProyRest;

    @Autowired
    private MetodosRest<BpProyInvAporteDTO> proyInvAporteRest;

    @Autowired
    MetodosRest<BpProyectoInversionDTO> proyectoRest;

    @Autowired
    BpUtil bpUtil;

    /**
     * Implementación del metodo para obtener niveles de participacion por su identificador
     * @param idPdd     Long que representa el identificador correspondiente
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-niveles-participacion/{id}")
    @ResponseBody
    public GenericoDTO obtenerPddNivelesPorPdd(@PathVariable("id") Long idPdd) {

        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_TODOS_PDD_NIVEL + idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar aporte
     * @param bpAporteCiudadanoDTO      objeto BpAporteCiudadanoDTO
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto aporteRest con la información correspondiente
     */
    @PostMapping("/registrar-aporte")
    @ResponseBody
    public BpAporteCiudadanoDTO registrarAporteCiudadano(BpAporteCiudadanoDTO bpAporteCiudadanoDTO,
                                                         @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        aporteRest.agregarUsuario(usuarioSesion);
        if (bpAporteCiudadanoDTO.getIdAporte() == null) {
            try {
                parametro = mapper.writeValueAsString(bpAporteCiudadanoDTO);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                                bpAporteCiudadanoDTO.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_FATAL, ProyectoInversionController.class);
            }
            return aporteRest.post(parametro, new ParameterizedTypeReference<BpAporteCiudadanoDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_APORTE_CIUDADANO, NHSPDDConstantes.TIPO_CORE);
        } else {
            return aporteRest.put(bpAporteCiudadanoDTO, BpAporteCiudadanoDTO.class,
                    NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_APORTE_CIUDADANO,
                    NHSPDDConstantes.TIPO_CORE);
        }
    }

    /**
     * Implementación del metodo para obtener aporte por identificador del proyecto de inversión
     * @param idProyInv     Long que representa el identificador del proyecto de inversión
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerAportesPorIdProyInv/{id}")
    @ResponseBody
    public GenericoDTO obtenerAportesPorIdProyInv(@PathVariable("id") Long idProyInv) {
        BpAporteCiudadanoDTO peticion = new BpAporteCiudadanoDTO();
        peticion.setIdProyInversion(idProyInv);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProyectoInversionController.class);
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_APORTE_POR_ID_PROYECTO_INVERSION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener aporte por su identificador
     * @param idAporte      Long que representa el identificador del aporte
     * @return objeto aporteRest con la información correspondiente
     */
    @GetMapping("/obtenerAportePorId/{id}")
    @ResponseBody
    public BpAporteCiudadanoDTO obtenerAportePorId(@PathVariable("id") Long idAporte) {

        return aporteRest.get("/bpproyinv/obtener_bp_aporte_ciudadano_por_id/" + idAporte,
                new ParameterizedTypeReference<BpAporteCiudadanoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar aporte por su identificador
     * @param idAporte          Long que representa el identificador del aporte
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto aporteRest con la información correspondiente
     */
    @GetMapping("/eliminar-aporte/{id}")
    @ResponseBody
    public BpAporteCiudadanoDTO eliminarAporte(@PathVariable("id") Long idAporte,
                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {
        aporteRest.agregarUsuario(usuarioSesion);
        return aporteRest.delete("/bpproyinv/eliminar_bp_proy_inv_aporte/" + idAporte,
                new ParameterizedTypeReference<BpAporteCiudadanoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para agregar iniciativas
     * @param bpProyInvIniciativaDTO        objeto BpProyInvIniciativaDTO
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que
     *                                      esta realizando la consulta
     * @return objeto iniciativaProyRest con la información correspondiente
     */
    @PostMapping("/agregar-iniciativas")
    @ResponseBody
    public BpProyInvIniciativaDTO agregarIniciativasProyInv(BpProyInvIniciativaDTO bpProyInvIniciativaDTO,
                                                            @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(bpProyInvIniciativaDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            bpProyInvIniciativaDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProyectoInversionController.class);
        }
        iniciativaProyRest.agregarUsuario(usuarioSesion);
        return iniciativaProyRest.post(parametro, new ParameterizedTypeReference<BpProyInvIniciativaDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_VARIOS_BP_INICIATIVA_CIUDADANA_VIABLES_CON_BP_PROYECTO_INVERSION,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener iniciativas asociadas por identificador del proyecto de inversión
     * @param idProyInv     Long que representa el identificador del proyecto de inversión
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerIniciativasAsociadas/{id}")
    @ResponseBody
    public GenericoDTO obtenerIniciativasAsociadas(@PathVariable("id") Long idProyInv) {
        return listaGenerico.get(
                "/bpproyinv/obtener_todos_bp_iniativa_ciudadana_con_relacion_con_proyecto_inversion/" + idProyInv,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener Aportes de Ciudadanos Cargados
     * por archivos asociado a proyecto por identificador del proyecto
     * @param idProyecto        Long que representa el identificador del proyecto
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerAportesCiudadanosCargadosPorArchivosAsociadoAProyecto/{idProyecto}")
    @ResponseBody
    public GenericoDTO obtenerTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(
            @PathVariable("idProyecto") Long idProyecto) {
        return listaGenerico.get(
                "/bpproyinv/obtener_todos_bp_aporte_ciudadano_con_relacion_con_proyecto_inversion/" + idProyecto,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para agregar varios bp aportes ciudadados cargados arc
     * @param bpProyInvAporteDTO        objeto BpProyInvAporteDTO
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto proyInvAporteRest con la información correspondiente
     */
    @PostMapping("/agregar-variosBpAportesCiudadados-cargados-Arc")
    @ResponseBody
    public BpProyInvAporteDTO agregarVariosBpAportesCiudadanosCargadosPorArchivoConBpProyectoInversion(
            BpProyInvAporteDTO bpProyInvAporteDTO, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        BpProyectoInversionDTO proyectoDto = proyectoRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + bpProyInvAporteDTO.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        proyectoDto.setAporteCiudadano(1L);
        proyectoRest.agregarUsuario(usuarioSesion);
        proyectoRest.put(proyectoDto, BpProyectoInversionDTO.class,
                "/bpproyinv/modificar_bp_proyecto_inversion", NHSPDDConstantes.TIPO_CORE);
        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(bpProyInvAporteDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            bpProyInvAporteDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProyectoInversionController.class);
        }

        return proyInvAporteRest.post(parametro, new ParameterizedTypeReference<BpProyInvAporteDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_VARIOS_BP_APORTE_CIUDADANO_CARGADOS_POR_ARCHIVO_CON_BP_PROYECTO_INVERSION,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para eliminar todos los aportes de ciudadanos
     * por identificación del proyecto de inversión
     * @param idProyInv         Long que representa el identificador del proyecto de inversión
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto proyInvAporteRest con la información correspondiente
     */
    @GetMapping("/eliminar_todos_aportes_ciudadanos/{id}")
    @ResponseBody
    public BpProyInvAporteDTO eliminarTodosAporte(@PathVariable("id") Long idProyInv,
                                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {
        proyInvAporteRest.agregarUsuario(usuarioSesion);
        return proyInvAporteRest.delete("/bpproyinv/eliminar_todos_aporte_ciudadano/" + idProyInv,
                new ParameterizedTypeReference<BpProyInvAporteDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar todas las iniciativas ciudadanas
     * por identificación del proyecto de inversión
     * @param idProyInv         Long que representa el identificador del proyecto de inversión
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto iniciativaProyRest con la información correspondiente
     */
    @GetMapping("/eliminar_todos_iniciativas_ciudadanas/{id}")
    @ResponseBody
    public BpProyInvIniciativaDTO eliminarTodosIniciativaCiudada(@PathVariable("id") Long idProyInv,
                                                                 @ModelAttribute("usuarioSesion") String usuarioSesion) {
        iniciativaProyRest.agregarUsuario(usuarioSesion);
        return iniciativaProyRest.delete("/bpproyinv/eliminar_todos_iniciativa_ciudadana/" + idProyInv,
                new ParameterizedTypeReference<BpProyInvIniciativaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar bp proyecto de inversión de aportes ciudadanos
     * @param peticion          objeto BpProyectoInversionDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto proyectoRest con la información correspondiente
     */
    @PostMapping("/modificar-bp-proyInv-aportes-ciudadanos")
    @ResponseBody
    public BpProyectoInversionDTO modificarBpProyInversionAportes(BpProyectoInversionDTO peticion,
                                                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {
        BpProyectoInversionDTO proyectoDto = proyectoRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + peticion.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        proyectoDto.setAporteCiudadano(peticion.getAporteCiudadano());
        if (proyectoDto.getPestana() != null && proyectoDto.getPestana().contains("3")) {
            String replace = bpUtil.modificarPestania(proyectoDto.getPestana(), "3");
            proyectoDto.setPestana(replace);
        }

        proyectoRest.agregarUsuario(usuarioSesion);
        return proyectoRest.put(proyectoDto, BpProyectoInversionDTO.class, "/bpproyinv/modificar_bp_proyecto_inversion",
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar aportes cargados por archivo por la identificación del proyecto
     * @param idProyecto        Long que representa el identificador del proyecto
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto proyInvAporteRest con la información correspondiente
     */
    @GetMapping("/eliminarAportesCargadosPorArchivo/{idProyecto}")
    @ResponseBody
    public BpProyInvAporteDTO eliminarAportesCargadosPorArchivo(@PathVariable("idProyecto") Long idProyecto,
                                                                @ModelAttribute("usuarioSesion") String usuarioSesion) {
        proyInvAporteRest.agregarUsuario(usuarioSesion);
        return proyInvAporteRest.delete(
                "/bpproyinv/eliminar_todos_bpproyinvaporte_cargados_por_archivo_por_idproyinversion/" + idProyecto,
                new ParameterizedTypeReference<BpProyInvAporteDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para eliminar aportes cargados por pantalla por la identificación del proyecto
     * @param idProyecto        Long que representa el identificador del proyecto
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto proyInvAporteRest con la información correspondiente
     */
    @GetMapping("/eliminarAportesCargadosPorPantalla/{idProyecto}")
    @ResponseBody
    public BpProyInvAporteDTO eliminarAportesCargadosPorPantalla(@PathVariable("idProyecto") Long idProyecto,
                                                                 @ModelAttribute("usuarioSesion") String usuarioSesion) {
        proyInvAporteRest.agregarUsuario(usuarioSesion);
        return proyInvAporteRest.delete(
                "/bpproyinv/eliminar_todos_bpproyinvaporte_cargados_por_pantalla_por_idproyinversion/" + idProyecto,
                new ParameterizedTypeReference<BpProyInvAporteDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar aportes de ciudadanos para formulacion pdd
     * por la identificación del proyecto
     * @param idProyecto        Long que representa la identifiación del proyecto
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarAportesCiudadanosParaFormulacionPDD/{idProyecto}")
    @ResponseBody
    public GenericoDTO consultarAportesCiudadanosParaPDD(@PathVariable("idProyecto") Long idProyecto) {
        return listaGenerico.get(
                "/bpproyinv/obtener_todos_bp_aporte_ciudadano_cargado_por_archivo/" + idProyecto,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar la participación ciudadana
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/participacionciudadanacontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
