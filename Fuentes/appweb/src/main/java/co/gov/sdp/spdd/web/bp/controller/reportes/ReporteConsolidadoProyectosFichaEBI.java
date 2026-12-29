package co.gov.sdp.spdd.web.bp.controller.reportes;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.RolDetalle;
import co.gov.sdp.nhspdd.common.dto.UsuarioEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import java.util.List;

/**
 * Clase que permite controlar las peticiones que se necesiten para el Reporte de Consolidado de proyectos de ficha
 * @author eleal@sumset.com
 * @version 1.0 04/09/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReporteConsolidadoProyectosFichaEBI {


    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidadRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Value("${ROL_AFS}")
    private String rolAdminAfs;

    /**
     * Implementación del metodo para reporte consolidado fichasEBI bp
     * @param model             modelo necesario para la consulta
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param entidad           String que contiene la entidad
     * @param rolDetalle        lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @return vista bp/reporte/reporte-ficha-ebi.html
     */
    @GetMapping("/reporte-consolidado-fichasEBI-bp")
    public String consultarEntidadesPorUsuario(Model model, @ModelAttribute("usuarioSesion") String usuarioSesion,
                                               @ModelAttribute("codigoEntidadUsuario") String entidad,
                                               @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {
        GenericoDTO listaEntidades;
        UsuarioEntidadDTO usuario = new UsuarioEntidadDTO();
        usuario.setCodigoUsuarioBusqueda(usuarioSesion);

        listaEntidades = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_TODOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        GenericoDTO estadosPI = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PROYECTO_INVERSION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        GenericoDTO sectoresAL = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_SECTORES,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO pddTodos = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PRESUPUESTO_GET_OBTENER_PDD_TODOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        model.addAttribute("pddTodos", pddTodos.getLstObjectsDTO());
        model.addAttribute("sectoresAL", sectoresAL.getLstObjectsDTO());
        model.addAttribute("estadosPI", estadosPI.getLstObjectsDTO());
        model.addAttribute("entidades", listaEntidades.getLstObjectsDTO());

        return "bp/reporte/reporte-ficha-ebi.html";

    }

    /**
     * Implementación del metodo para reporte consolidado fichasEBI bp y obtener entidades
     * por sectores estructura pdd pestana cuatro por código sel sector
     * @param codigoSector      String que contiene la información del código del sector
     * @return objeto enti con la información correspondiente
     */
    @GetMapping("/reporte-consolidado-fichasEBI-bp-obtener-entidades-por-sectores-estructura-pdd-pestana-cuatro/{id}")
    @ResponseBody
    public List<EntidadSeguridadDTO> obtenerEntidadesPorSectores(@PathVariable("id") String codigoSector) {

        RespuestaApiDTO<EntidadSeguridadDTO> enti = entidadRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_POR_SECTOR + codigoSector,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                }, NHSPDDConstantes.TIPO_SEGURIDAD);
        return enti.getObjetos();
    }

    /**
     * Implementación del metodo para obtener entidades por sector usuario
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param argumentoSector       String que contiene el argumento del sector
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_entidades_por_sector_usuario/{ArgumentoSector}")
    @ResponseBody
    public GenericoDTO obtenerEntidadesPorUsuarioYSector(@ModelAttribute("usuarioSesion") String usuarioSesion, @PathVariable("ArgumentoSector") String argumentoSector) {

        return listaGenerico.get("/administracion/obtener_entidades_por_sector_usuario/" + usuarioSesion + "/" + argumentoSector,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


    }

    /**
     * Implementación del metodo para obtener sectores por argumento de entidades
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param argumentoEntidades        String que contiene el argumento de entidades
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_sectores_por_entidades/{ArgumentoEntidades}")
    @ResponseBody
    public GenericoDTO obtenerSectoresPorUsuarioYEntdidad(@ModelAttribute("usuarioSesion") String usuarioSesion, @PathVariable("ArgumentoEntidades") String argumentoEntidades) {

        return listaGenerico.get("/administracion/obtener_sectores_por_entidades/" + usuarioSesion + "/" + argumentoEntidades,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


    }

    /**
     * Implementación del metodo para limpiar reporte consolidado proyecto ficha
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reporteconsolidadoproyectofichaebicontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
