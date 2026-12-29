package co.gov.sdp.spdd.web.ip.controller.cierre.versiones;

import javax.servlet.http.HttpServletRequest;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl.JustificacionesController;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.MetodosRest;

import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para el cierre de versiones
 * @author Nicolas Zuluaga
 * @version 1.0 06/08/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class CierreVersionesController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<RespuestaDTO> listaRespuesta;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionDTORest;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    MetodosRest<PddDTO> pddRest;

    @Autowired
    MetodosRest<PdlDTO> pdlRest;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    MetodosRest<RespuestaDTO> respuestaRest;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Value("${ROL_AFS}")
    private String rolAfs;

    @Value("${ROL_OPERADOR}")
    private String rolOperador;

    @Value("${ROL_JEFE}")
    private String rolJefe;

    @Autowired
    private ObjectMapper mapper;

    /**
     * Implementación del metodo para consultar cierre versiones
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios
     *                                      para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/consultar-cierre-versiones")
    public String consultarCierreVersiones(Model model,
                                           @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                           @ModelAttribute("usuarioSesion") String usuarioSesion,
                                           @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                           @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                           @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
                                           RedirectAttributes redirectAttributes) {

        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {

            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {

                GenericoDTO estadoPDD = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                ReglaNegocioLsDTO estadoPddBlo = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PDD_ESTADO_BLOQUEADO",
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                model.addAttribute("idLsPddBlo", estadoPddBlo.getValor());
                model.addAttribute("estadosPDD", estadoPDD.getLstObjectsDTO());
                return "ip/cierre-versiones/ver-cierre-versiones.html";
            }

        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;

    }

    /**
     * Implementación del metodo para el cierre versiones
     * @param pdd               objeto PddDTO
     * @param model             modelo necesario para la consulta
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return vista ip/cierre-versiones/cierre-versiones.html
     */
    @GetMapping("/cierre-versiones")
    public String versionamiento(PddDTO pdd, Model model, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        ReglaNegocioLsDTO estadoPddFo = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FORMULACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("pdd", pdd);
        model.addAttribute("codigoUsuario", usuarioSesion);
        model.addAttribute("idLsEstadoFo", estadoPddFo.getValor());

        return "ip/cierre-versiones/cierre-versiones.html";
    }

    /**
     * Implementación del metodo para obtener info pdd cierre versiones (2)
     * @param idPlanDesarrollo      Long con el identificador del plan de desarrollo
     * @param tipoPlanAccion        String que contiene el tipo del plan de acción
     * @param rolDetalle            lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @return objeto pddDTO con la información correspondiente
     */
    @GetMapping("/obtener-info-pdd-cierre-versiones2/{id}/{tipoPlanAccion}")
    @ResponseBody
    public PddDTO obtenerInfoPddCierreVersiones(@PathVariable("id") Long idPlanDesarrollo,
                                                @PathVariable("tipoPlanAccion") String tipoPlanAccion,
                                                @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {

        PaAfsPlanificacionDTO peticion = new PaAfsPlanificacionDTO();
        peticion.setIdPlanDesarrollo(idPlanDesarrollo);
        peticion.setResultadoLsProceso(tipoPlanAccion);

        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolOperador) || rolDetalle2.getAuthority().contains(rolJefe)) {
                peticion.setTipoUsuario(0L);
            } else if (rolDetalle2.getAuthority().contains(rolProfesional)) {
                peticion.setTipoUsuario(1L);
            } else if (rolDetalle2.getAuthority().contains(rolAfs)) {
                peticion.setTipoUsuario(2L);
            }
        }
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        PaAfsPlanificacionDTO planificacionDTO = paAfsPlanificacionDTORest.post(parametro, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_VIGENCIA_POR_ID_PLAN_DESARROLLO, NHSPDDConstantes.TIPO_CORE);

        PddDTO pddDTO = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_PDD_POR_ID + idPlanDesarrollo,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        if(planificacionDTO != null){
            pddDTO.setAnioPlanificacion(planificacionDTO.getVigencia());
        }
        return pddDTO;
    }

    /**
     * Implementación del metodo para obtener info pdd cierre versiones
     * @param idPlanDesarrollo      Long con el identificador del plan de desarrollo
     * @return objeto pddRest con la información correspondiente
     */
    @GetMapping("/obtener-info-pdd-cierre-versiones/{id}")
    @ResponseBody
    public PddDTO obtenerInfoPddCierreVersiones(@PathVariable("id") Long idPlanDesarrollo) {
      return pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_PDD_POR_ID + idPlanDesarrollo,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener info pdl cierre versiones (2)
     * @param idPlanDesarrollo      Long con el identificador del plan de desarrollo
     * @param tipoPlanAccion        String que contiene el tipo del plan de acción
     * @param rolDetalle            lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @return objeto pdlDTO con la información correspondiente
     */
    @GetMapping("/obtener-info-pdl-cierre-versiones2/{id}/{tipoPlanAccion}")
    @ResponseBody
    public PdlDTO obtenerInfoPdlCierreVersiones(@PathVariable("id") Long idPlanDesarrollo,
                                                @PathVariable("tipoPlanAccion") String tipoPlanAccion,
                                                @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {

        PaAfsPlanificacionDTO peticion = new PaAfsPlanificacionDTO();
        peticion.setIdPlanLocal(idPlanDesarrollo);
        peticion.setResultadoLsProceso(tipoPlanAccion);

        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolOperador) || rolDetalle2.getAuthority().contains(rolJefe)) {
                peticion.setTipoUsuario(0L);
            } else if (rolDetalle2.getAuthority().contains(rolProfesional)) {
                peticion.setTipoUsuario(1L);
            } else if (rolDetalle2.getAuthority().contains(rolAfs)) {
                peticion.setTipoUsuario(2L);
            }
        }
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        PaAfsPlanificacionDTO planificacionDTO = paAfsPlanificacionDTORest.post(parametro, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_VIGENCIA_POR_ID_PLAN_DESARROLLO, NHSPDDConstantes.TIPO_CORE);

        PdlDTO pdlDTO = pdlRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL + idPlanDesarrollo,
                new ParameterizedTypeReference<PdlDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        if(planificacionDTO != null) {
            pdlDTO.setAnioPlanificacion(planificacionDTO.getVigencia());
        }
        return pdlDTO;
    }

    /**
     * Implementación del metodo para obtener info pdl cierre versiones
     * @param idPlanDesarrollo      Long con el identificador del plan de desarrollo
     * @return objeto pdlRest con la información correspondiente
     */
    @GetMapping("/obtener-info-pdl-cierre-versiones/{id}")
    @ResponseBody
    public PdlDTO obtenerInfoPdlCierreVersiones(@PathVariable("id") Long idPlanDesarrollo) {
       return pdlRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL + idPlanDesarrollo,
                new ParameterizedTypeReference<PdlDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar bloqueo carga pdd
     * @param idPlanDesarrollo      Long con el identificador del plan de desarrollo
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto pddRest con la información correspondiente
     */
    @GetMapping("/ipplandistrital-modificar-bloqueo-carga-pdd/{id}")
    @ResponseBody
    public PddDTO modificarBloqueoCargaPddCierreVersiones(@PathVariable("id") Long idPlanDesarrollo,
                                                          @ModelAttribute("usuarioSesion") String usuarioSesion) {

        pddRest.agregarUsuario(usuarioSesion);
        return pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MODIFICAR_BLOQUEO_CARGA_PDD + idPlanDesarrollo,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar his v pdd historico
     * @param idPlanDesarrollo      Long con el identificador del plan de desarrollo
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto pddRest con la información correspondiente
     */
    @GetMapping("/ipplandistrital-registrar-his-v-pdd-historico/{id}")
    @ResponseBody
    public PddDTO registrarHisVPddCierreVersiones(@PathVariable("id") Long idPlanDesarrollo,
                                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {

        pddRest.agregarUsuario(usuarioSesion);
        return pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_REGISTRAR_HIS_PDD_HISTORICO + idPlanDesarrollo,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para copiar a plan de accion y cierre de versiones
     * @param idPlanDesarrollo      Long con el identificador del plan de desarrollo
     * @return objeto respuestaRest con la información correspondiente
     */
    @GetMapping("/ipplandistrital-copiar-a-plan-de-accion-cierre-de-versiones/{id}")
    @ResponseBody
    public RespuestaDTO copiarAPlanDeAccion(@PathVariable("id") Long idPlanDesarrollo) {

        return respuestaRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_COPIAR_PLAN_DE_ACCION + idPlanDesarrollo,
                new ParameterizedTypeReference<RespuestaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para validar cierre veriones por el identificador del plan de desarrollo
     * @param idPlanDesarrollo      Long que contiene el identificador del plan de desarrollo
     * @return Integer
     */
    @GetMapping("/validar-cierre-veriones-pdd/{id}")
    @ResponseBody
    public Integer validarCierreVersiones(@PathVariable("id") Long idPlanDesarrollo) {

        // Validaciones del capitulo 7
        GenericoDTO pValidacion = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_VALIDAR_CIERRE_VERSIONES_PDD + idPlanDesarrollo,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        if (pValidacion.getCodigoRespuesta() != 200) {
            return 1;
        }

        // Validaciones de los botones seguir del capitulo 8

        RespuestaDTO validacionBtnSeguirCap8 = listaRespuesta.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_VALIDAR_CAPITULO8_CIERRE_VERSIONES + idPlanDesarrollo,
                new ParameterizedTypeReference<RespuestaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        if (validacionBtnSeguirCap8.getCodigoRespuesta() != 200) {
            return 2;
        }

        return 0;
    }

    /**
     * Implementación del metodo para limpiar analisis politica
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/cierreversionescontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
