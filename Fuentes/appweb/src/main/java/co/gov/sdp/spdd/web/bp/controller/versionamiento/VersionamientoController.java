package co.gov.sdp.spdd.web.bp.controller.versionamiento;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.web.util.EntidadesPAUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import co.gov.sdp.spdd.web.util.PermisosUsuarioUtil;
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

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.List;

/**
 * Clase que permite controlar las peticiones que se necesiten para el versionamiento
 *
 * @author Bryan Muñoz
 * @version 1.0 06/04/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion", "nombreUsuarioSesion", "proyecto", NHSPDDConstantes.ATTRIBUTE_MODEL_ROL_DETALLE, "proyecto",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class VersionamientoController {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidadRest;

    @Autowired
    private MetodosRest<BpProyectoInversionDTO> listaProyecto;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    MetodosRest<ReglaNegocioLsDTO> reglaRest;

    @Value("${ROL_JEFE}")
    private String rolJefe;

    @Value("${ENTIDAD_SDP}")
    private String entidadSDP;

    @Value("${ROL_OPERADOR}")
    private String rolOperador;

    @Value("${CODIGO_INTERNO}")
    private String codigoEntidadUsuarioInterno;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private PermisosUsuarioUtil permisosUsuarioUtil;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    /**
     * Implementación del metodo que permite re diregir a la pantalla versionamiento
     *
     * @param model                  modelo necesario para la consulta
     * @param tokenSesionSeguridad   String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion          String que contiene informacion sobre el usuario que esta
     *                               realizando la consulta
     * @param codigoEntidadUsuario   String que contiene el codigo de Entidad del Usuario para
     *                               realizar la consulta
     * @param respuestaAutenticacion objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion    String que contiene el nombre del Usuario que esta realizando la consulta
     * @param rolDetalle             lista RolDetalle Listado de roles con Detalle
     *                               para realizar la consulta
     * @param request                Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes     objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/consultar-versionamiento")
    public String consultarVersionamiento(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad, @ModelAttribute("usuarioSesion") String usuarioSesion, @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario, @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion, @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, @ModelAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_ROL_DETALLE) List<RolDetalle> rolDetalle, HttpServletRequest request, RedirectAttributes redirectAttributes) {


        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null && request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {
                EntidadDTO valiacionEntidadAPotVigente;

                if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
                    valiacionEntidadAPotVigente = listaEntidad.get("/bpproyinv/validar_asociacion_de_entidad_con_pot_vigente/" + codigoEntidadUsuarioInterno, new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
                } else {

                    EntidadDTO enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario, new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

                    valiacionEntidadAPotVigente = listaEntidad.get("/bpproyinv/validar_asociacion_de_entidad_con_pot_vigente/" + enti.getCodigoEntidad(), new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
                }


                RespuestaApiDTO<EntidadSeguridadDTO> entidad;
                if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
                    entidad = entidadRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD + entidadSDP, new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    }, NHSPDDConstantes.TIPO_SEGURIDAD);
                } else {
                    entidad = entidadRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD + codigoEntidadUsuario, new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    }, NHSPDDConstantes.TIPO_SEGURIDAD);
                }
                model.addAttribute("entidadUsuario", entidad.getObjetos().get(0).getCodigoDistrital());
                model.addAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_ROL_JEFE, rolJefe);
                model.addAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_ROL_DETALLE, rolDetalle);
                model.addAttribute("entidadTieneAlMenosUnProyectoAsociadoAPotVigente", valiacionEntidadAPotVigente.getTieneAlMenosUnProyectoAsociadoAPotVigente());

                return "bp/versionamiento/versionamiento-proyecto-consulta-general";

            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;

    }

    /**
     * Implementación del metodo que permite obtener todos los PI dependiendo la entidad del usuario
     *
     * @param codigoEntidad        String que contiene el codigo de Entidad para realizar la consulta
     * @param codigoEntidadUsuario String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @param usuarioSesion        String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param rolDetalle           Lista de roles del usuario logueado
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar_todos_bp_proyecto_inversion_por_actualizado/{codigoEntidad}")
    @ResponseBody
    public GenericoDTO obtenerTodosBpProyectoInversionInscritos(
            @PathVariable("codigoEntidad") String codigoEntidad,
            @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
            @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_ROL_DETALLE) List<RolDetalle> rolDetalle) {

        ReglaNegocioLsDTO bpProyInvInscrito = reglaNegocioRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO, new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO bpProyInvRegistrado = reglaNegocioRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO, new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);


        BpProyectoInversionDTO proyecto = new BpProyectoInversionDTO();
        boolean esOperador = rolDetalle.stream().anyMatch(k->k.getAuthority().contains(rolOperador));
        proyecto.setEsOperador(esOperador);
        proyecto.setCodigoEntidad(codigoEntidad);
        proyecto.setIdLsEstadoConcatenado(String.format("%s%s%s", bpProyInvInscrito.getValor().toString(), NHSPDDConstantes.CARACTER_PUNTOYCOMA, bpProyInvRegistrado.getValor().toString()));
        proyecto.setActualizado(2L);
        proyecto.setTipoOrden("DESC");
        proyecto.setColumnaOrdenar("version");

        EntidadDTO entidad;
        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            entidad = null;
        } else {
            entidad = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario, new ParameterizedTypeReference<EntidadDTO>() {
            }, NHSPDDConstantes.TIPO_CORE);
            String entidadesConcatenadas = entidadesPAUtil.obtenerEntidadesConcatenadasBP(usuarioSesion);
            proyecto.setEntidadesConcatenadas(entidadesConcatenadas);
        }
        proyecto.setEntidadDelegar(entidad);
        proyecto.setUsuarioRegistro(usuarioSesion);

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(proyecto);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION_PARA_CAPITULO11_VERSIONAMIENTO, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo que permite enviar a la pantalla principal en el caso de que sea
     *
     * @param model    modelo necesario para la consulta
     * @param proyecto objeto BpProyectoInversionDTO
     * @return redireción a la ruta consultar-versionamiento-proyecto
     */
    @PostMapping("/consultar-proyecto-versionamiento")
    public String consultarProyectoVersionamiento(Model model, BpProyectoInversionDTO proyecto) {
        BpProyectoInversionDTO proyectoDto = listaProyecto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + proyecto.getIdProyInversion(), new ParameterizedTypeReference<BpProyectoInversionDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute(NHSPDDConstantes.ATTRIBUTE_MODAL_PROYECTO, proyectoDto);
        return "redirect:/consultar-versionamiento-proyecto";
    }

    /**
     * Implementación del metodo que retorna la pantalla para consultar
     *
     * @param proyecto             objeto BpProyectoInversionDTO
     * @param model                modelo necesario para la consulta
     * @param rolDetalle           lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param codigoEntidadUsuario String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @return vista bp/versionamiento/versionamiento-proyecto.html
     */
    @GetMapping("/consultar-versionamiento-proyecto")
    public String consultarProyectoVersionamiento(@ModelAttribute("proyecto") BpProyectoInversionDTO proyecto, Model model, @ModelAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_ROL_DETALLE) List<RolDetalle> rolDetalle, @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario) {
        EntidadDTO enti;
        ParametroGeneralDTO entidad1 = parametroRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE + NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP, new ParameterizedTypeReference<ParametroGeneralDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + entidad1.getArgumento(), new ParameterizedTypeReference<EntidadDTO>() {
            }, NHSPDDConstantes.TIPO_CORE);
        } else {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario, new ParameterizedTypeReference<EntidadDTO>() {
            }, NHSPDDConstantes.TIPO_CORE);
        }

        GenericoDTO lineaInversionLocal = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_LINEAS_INVERSION_LOCAL, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsClasificacion = reglaNegocioRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL, new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("listLineaLocal", lineaInversionLocal.getLstObjectsDTO());
        model.addAttribute(NHSPDDConstantes.ATTRIBUTE_MODAL_PROYECTO, proyecto);
        model.addAttribute("editar", "2");
        model.addAttribute("entidad", enti);
        model.addAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_ROL_JEFE, rolJefe);
        model.addAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_ROL_DETALLE, rolDetalle);
        model.addAttribute("idLsClasificacionAl", idLsClasificacion.getValor());
        return "bp/versionamiento/versionamiento-proyecto.html";
    }

    /**
     * Implementación del metodo que permite modificar
     *
     * @param model    modelo necesario para la consulta
     * @param proyecto objeto BpProyectoInversionDTO
     * @return redirección a la ruta editar-versionamiento-proyecto
     */
    @PostMapping("/modificar-proyecto-versionamiento")
    public String modificarProyectoVersionamiento(Model model, BpProyectoInversionDTO proyecto) {
        BpProyectoInversionDTO proyectoDto = listaProyecto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + proyecto.getIdProyInversion(), new ParameterizedTypeReference<BpProyectoInversionDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute(NHSPDDConstantes.ATTRIBUTE_MODAL_PROYECTO, proyectoDto);
        return "redirect:/editar-versionamiento-proyecto";

    }

    /**
     * Implementación del metodo que permite modificar el versionamiento de un proyecto
     *
     * @param proyecto             objeto BpProyectoInversionDTO
     * @param model                modelo necesario para la consulta
     * @param rolDetalle           lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param codigoEntidadUsuario String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @param redirectAttributes   objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion        String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return Un String con la informacion solicitada
     */
    @GetMapping("/editar-versionamiento-proyecto")
    public String modificarVersionamientoProyecto(@ModelAttribute("proyecto") BpProyectoInversionDTO proyecto, Model model, @ModelAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_ROL_DETALLE) List<RolDetalle> rolDetalle, @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario, RedirectAttributes redirectAttributes, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesConcatModificarDatosPorUsuario(usuarioSesion);
        if (codigoEntidadModificarDatos == null || codigoEntidadModificarDatos.isEmpty()) {
            redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_NO_TIENE_PERMISOS_MODIFICAR_DATOS, PaqueteMensajeEnum.MENSAJES, null));
            return NHSPDDConstantes.REDIRECT_HOME;
        } else if (!Arrays.asList(codigoEntidadModificarDatos.split(";")).contains(proyecto.getCodigoEntidad())) {
            redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_NO_TIENE_PERMISOS_MODIFICAR_DATOS_ENTIDAD, PaqueteMensajeEnum.MENSAJES, null));
            return NHSPDDConstantes.REDIRECT_HOME;
        }
        EntidadDTO enti;
        ParametroGeneralDTO entidad1 = parametroRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE + NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP, new ParameterizedTypeReference<ParametroGeneralDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            model.addAttribute("SDP", "1");
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + entidad1.getArgumento(), new ParameterizedTypeReference<EntidadDTO>() {
            }, NHSPDDConstantes.TIPO_CORE);
        } else {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario, new ParameterizedTypeReference<EntidadDTO>() {
            }, NHSPDDConstantes.TIPO_CORE);
        }
        ReglaNegocioLsDTO adscrita = reglaRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_ENTIDAD_ADSCRITA, new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
        int esAdscrita = 0;
        if (enti.getIdLsAsociacion().equals(adscrita.getValor())) {
            esAdscrita = 1;
        }
        model.addAttribute("esAdscrita", esAdscrita);
        GenericoDTO lineaInversionLocal = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_LINEAS_INVERSION_LOCAL, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("listLineaLocal", lineaInversionLocal.getLstObjectsDTO());
        model.addAttribute("entidad", enti);
        model.addAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_ROL_JEFE, rolJefe);
        model.addAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_ROL_DETALLE, rolDetalle);
        model.addAttribute(NHSPDDConstantes.ATTRIBUTE_MODAL_PROYECTO, proyecto);
        model.addAttribute("editar", "1");

        return "bp/versionamiento/versionamiento-proyecto.html";

    }

    /**
     * Implementación del metodo que permite aprobar la version de ficha ebi
     *
     * @param idProyInv     String que contiene la información del proyecto de inversión
     * @param codigo        Long que contiene el codigo del proyecto
     * @param id            Long que contiene el identificador del plan
     * @param codigoEntidad String que contiene el codigo de Entidad  para realizar la consulta
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaProyecto con la información correspondiente
     */
    @GetMapping("/aprobarVersionFichaEbi/{id}/{codigoProyecto}/{idPlan}/{codigoEntidad}")
    @ResponseBody
    public BpProyectoInversionDTO aprobarVersionProyecto(@PathVariable("id") String idProyInv, @PathVariable("codigoProyecto") Long codigo, @PathVariable("idPlan") Long id, @PathVariable("codigoEntidad") String codigoEntidad, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        listaProyecto.agregarUsuario(usuarioSesion);
        return listaProyecto.get("/bpproyinv/aprobar_version_bpproyectoinversion/" + idProyInv + "/" + codigo + "/" + id + "/" + codigoEntidad, new ParameterizedTypeReference<BpProyectoInversionDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo que permite enviar una notificacion de solicitar ajuste a los rol
     * operación para solicitarle ajustes de la ficha EBI
     *
     * @param peticion      objeto BpProyectoInversionDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaProyecto con la información correspondiente
     */
    @PostMapping("/solicitarAjusteProyectoAOperador")
    @ResponseBody
    public BpProyectoInversionDTO solicitarAjuste(BpProyectoInversionDTO peticion, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }

        listaProyecto.agregarUsuario(usuarioSesion);
        return listaProyecto.post(parametro, new ParameterizedTypeReference<BpProyectoInversionDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_SOLITAR_AJUSTE_VERSION_BPPROYECTOINVERSION, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para validar asociacion de proyecto de inversion con pot no vigente
     *
     * @param idProyectoInversion String que contiene la información del proyecto de inversión
     * @return objeto listaProyecto con la información correspondiente
     */
    @GetMapping("/validar_asociacion_de_proy_inv_con_pot_no_vigente/{idProyectoInversion}")
    @ResponseBody
    public BpProyectoInversionDTO validarAsociacionDeProyInvConPotNoVigente(@PathVariable("idProyectoInversion") String idProyectoInversion) {

        return listaProyecto.get("/bpproyinv/validar_asociacion_de_proy_inv_con_pot_no_vigente/" + idProyectoInversion, new ParameterizedTypeReference<BpProyectoInversionDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar el versionamiento
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/versionamientocleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
