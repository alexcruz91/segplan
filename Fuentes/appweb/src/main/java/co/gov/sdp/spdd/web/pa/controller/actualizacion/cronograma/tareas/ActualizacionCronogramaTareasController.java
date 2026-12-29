package co.gov.sdp.spdd.web.pa.controller.actualizacion.cronograma.tareas;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaProgramaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaTareaDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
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

/**
 * Clase que maneja los metodos y las peticiones necesarias para actualizacion cronograma tareas
 * @author Nicolas Zuluaga
 * @version 1.0 05/01/2021
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ActualizacionCronogramaTareasController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private MetodosRest<PaCronogramaTareaDTO> paCronogramaTareaRest;

    @Autowired
    private MetodosRest<PaCronogramaProgramaDTO> paCronogramaProgramaRest;

    @Value("${CODIGO_INTERNO}")
    private String codInterno;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    /**
     * Implementación del metodo para actualizacion cronograma
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @return vista pa/actualizacion/actualizacion-cronograma/actualizacion-cronograma-de-tareas.html
     */
    @GetMapping("/actualizacion-cronograma")
    public String programacionCronogramaTareas(Model model,
                                               @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                               @ModelAttribute("usuarioSesion") String usuarioSesion,
                                               @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                               @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                               @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion) {
        listaGenerico.agregarToken(tokenSesionSeguridad);
        GenericoDTO categoriasEquipamento = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_CATEGORIA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("categoriasEquipamento", categoriasEquipamento.getLstObjectsDTO());

        GenericoDTO listaSectores = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_SECTORES,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute(NHSPDDConstantes.ATTRIBUTE_CAMPO_SECTOR_AGREGAR_EQUIPAMIENTO_TAB_EQUIPAMIENTO, listaSectores.getLstObjectsDTO());

        ReglaNegocioLsDTO tipoPoblacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_POBLACION_INDIRECTA,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO tipoProgramacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_PROGRAMADO_POSTERIOR,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO estadoEjecucion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_ESTADO_EJECUCION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("relgaEjecucion", estadoEjecucion.getValor());
        model.addAttribute("reglaPoblacion", tipoPoblacion.getValor());
        model.addAttribute("reglaProgramacion", tipoProgramacion.getValor());

        GenericoDTO listaTipologiaPoblacion = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPOLOGIA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("listaTopologia", listaTipologiaPoblacion.getLstObjectsDTO());

        EntidadDTO enti;
        ReglaNegocioLsDTO clasificacionAL = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("AL", clasificacionAL.getValor());
        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codInterno,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        } else {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }
        UsuarioEntidadDTO usuario = new UsuarioEntidadDTO();
        usuario.setCodigoUsuarioBusqueda(usuarioSesion);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(usuario);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        GenericoDTO listaEntidades = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOENTIDAD_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("entidades", listaEntidades.getLstObjectsDTO());

        model.addAttribute("clasificacion", enti.getStringClasificacion());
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
        PddDTO pdd = new PddDTO();
        parametro = "";
        try {
            parametro = mapper.writeValueAsString(pdd);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO listaPDD = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_PA, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("listaPDD", listaPDD.getLstObjectsDTO());
        model.addAttribute("listaPdl", res.getLstObjectsDTO());
        return "pa/actualizacion/actualizacion-cronograma/actualizacion-cronograma-de-tareas.html";
    }

    /**
     * Implementación del metodo para limpiar actualizacion cronograma tareas
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/actualizacioncronogramatareascontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
