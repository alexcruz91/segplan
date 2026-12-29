package co.gov.sdp.spdd.web.pa.controller.reprogramacion.inconsistencias;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaInconsistenciaDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.EntidadesPAUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para reprogramacion inconsitencias
 * @author Adan Quintero
 * @version 1.0 09/06/2021
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReprogramacionInconsitenciasController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PaInconsistenciaDTO> inconsistenciasRest;

    @Autowired
    private MetodosRest<ParametroGeneralDTO> parametroGeneralRest;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Value("${ROL_AFS}")
    private String rolAdmin;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    /**
     * Implementación del metodo para reprogramacion inconsistencias
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle para
     *                                      realizar la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para realizar
     *                                      la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/reprogramacion-inconsistencias")
    public String reprogramacionInconsistencias(Model model,
                                                @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                                @ModelAttribute("usuarioSesion") String usuarioSesion,
                                                @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                                                @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                                @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                                @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
                                                RedirectAttributes redirectAttributes) {


        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {

            String parametro = "";
            PddDTO pdd = new PddDTO();
            parametro = "";
            try {
                parametro = mapper.writeValueAsString(pdd);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            GenericoDTO listaPDD = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_PA, NHSPDDConstantes.TIPO_CORE);


            ParametroGeneralDTO parametroGeneralAnioVigente = parametroGeneralRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                            .concat(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE),
                    new ParameterizedTypeReference<ParametroGeneralDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            UsuarioEntidadDTO usuario = new UsuarioEntidadDTO();
            usuario.setCodigoUsuarioBusqueda(usuarioSesion);
            String parametro2 = "";
            try {
                parametro2 = mapper.writeValueAsString(usuario);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            GenericoDTO listaEntidades = listaGenerico.post(parametro2, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOENTIDAD_FILTRADO,
                    NHSPDDConstantes.TIPO_CORE);

            //se valida ingreso a la opcion por fechas
            GenericoDTO paValidarIngresoDTO = new GenericoDTO();
            paValidarIngresoDTO.setRolusuario(respuestaAutenticacion.getCodigoRol());
            paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION);
            paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());
            PddDTO pddVigenteQuery = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                    new ParameterizedTypeReference<PddDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            paValidarIngresoDTO.setIdPlanDesarrollo(pddVigenteQuery.getIdPlanDesarrollo());

            String parametro3 = "";
            try {
                parametro3 = mapper.writeValueAsString(paValidarIngresoDTO);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            GenericoDTO respuestaValidacion = listaGenerico.post(parametro3, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_FECHA_INGRESO,
                    NHSPDDConstantes.TIPO_CORE);

            if (respuestaValidacion.getLstObjectsDTO() == null || respuestaValidacion.getLstObjectsDTO().isEmpty()) {
                model.addAttribute("messagePermisosNew", "De acuerdo con la planificación del sistema para la opción, no se encuentra dentro del tiempo habilitado para el ingreso de información.");
            }

            PdlDTO pdlDTO = new PdlDTO();
            pdlDTO.setTamanioPagina(Integer.MAX_VALUE);
            pdlDTO.setPagina(0);
            try {
                parametro = mapper.writeValueAsString(pdlDTO);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_POR_FILTRO_PDL, NHSPDDConstantes.TIPO_CORE);

            model.addAttribute("listaPDD", listaPDD.getLstObjectsDTO());
            model.addAttribute("listaPdl", res.getLstObjectsDTO());
            model.addAttribute("anioVigente", parametroGeneralAnioVigente.getArgumento());
            model.addAttribute("listaPermiso", respuestaAutenticacion.getListaPermisos());
            List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
            model.addAttribute("entidadesInconsistencia", listaUsuarioEntidadDTO);
            model.addAttribute("rolUsuario", respuestaAutenticacion.getCodigoRol());

            listaGenerico.agregarToken(tokenSesionSeguridad);
            PddDTO pddVigente = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_SALIENTE, new ParameterizedTypeReference<PddDTO>() {
            }, NHSPDDConstantes.TIPO_CORE);
            PaInconsistenciaDTO peticion = new PaInconsistenciaDTO();
            peticion.setIdPlanDesarrollo(pddVigente.getIdPlanDesarrollo());
            peticion.setVigencia(new Long(parametroGeneralAnioVigente.getArgumento()));
            peticion.setMomento(1L);
            try {
                String parametroIncon = mapper.writeValueAsString(peticion);
                inconsistenciasRest.post(parametroIncon, new ParameterizedTypeReference<PaInconsistenciaDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_INCONSISTENCIAS_REGISTRAR_INCONSISTENCIAS, NHSPDDConstantes.TIPO_CORE);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            boolean esAdmin = false;
            boolean esSdp = false;
            for (RolDetalle rolDetalle2 : rolDetalle) {
                if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                    esAdmin = true;
                }
                if (rolDetalle2.getAuthority().contains(rolProfesional)) {
                    esSdp = true;
                }
            }
            model.addAttribute("esAdmin", esAdmin);
            model.addAttribute("esSdp", esSdp);

            return "pa/reprogramacion/reprogramacion-inconsistencias/reprogramcion-inconsistencias.html";
        }

        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;


    }

    /**
     * Implementación del metodo para limpiar reprogramacion inconsistencias
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reprogramacioninconsistenciascontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
