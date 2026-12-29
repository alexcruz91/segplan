package co.gov.sdp.spdd.web.bp.controller.proyecto.inversion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMRIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.componentes.estructura.pdd.ComponentesController;
import co.gov.sdp.spdd.web.util.EntidadesPAUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import co.gov.sdp.spdd.web.util.PermisosUsuarioUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para la actualización de proyecto de inversión
 * @author eleal@sumset.com
 * @version 1.0 23/07/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})

public class ActualizacionProyectoInversionController {
    @Autowired
    private MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;

    @Value("${ROL_AFS}")
    private String rolAdminAfs;

    @Value("${ROL_OPERADOR}")
    private String rolOperador;

    @Value("${ROL_JEFE}")
    private String rolJefePlan;

    @Value("${CODIGO_INTERNO}")
    private String codInterno;

    @Value("${ROL_CERTIFICADOR_POT}")
    private String rolCertificadorPot;

    @Value("${ROL_PROFESIONAL}")
    private String rolSDP;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    MetodosRest<EntidadDTO> entidadRest;

    public static final String TIPO_CONSULTA = "tipoConsulta";

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<PdlDTO> pdlRest;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private MetodosRest<BpProyectoInversionDTO> restBpProyectoInversion;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private PermisosUsuarioUtil permisosUsuarioUtil;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    private static final String PROYECTO_ATTRIBUTE = "proyecto";
    private static final String APLICA_SECCION_PMR = "aplicaSeccionPmr";

    /**
     * Implementación del metodo para consultar y actualizar proyecto entidad
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle para
     *                                      realizar la consulta
     * @return ruta bp/actualizacion-proyectos/consultar-actualizar-proyecto-entidad
     */
    @GetMapping("/consultar-actualizar-proyecto-entidad")
    public String consultarProyecto(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                    @ModelAttribute("usuarioSesion") String usuarioSesion,
                                    @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                    @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                    @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, RedirectAttributes redirectAttributes,
                                    @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {

        String codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesConcatModificarDatosPorUsuario(usuarioSesion);

        RespuestaApiDTO<EntidadSeguridadDTO> listaEntidades = api.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_TODOS,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                }, NHSPDDConstantes.TIPO_SEGURIDAD);

        boolean isJefePlan = false;
        boolean isCertificadorPOT = false;
        boolean isAdminAfs = false;
        boolean isOperador = false;

        for (RolDetalle item : rolDetalle) {
            if (item.getAuthority().contains(rolJefePlan) || item.getAuthority().contains(rolOperador)) {
                isJefePlan = true;
            }
            if (item.getAuthority().contains(rolAdminAfs)) {
                isAdminAfs = true;
            }
            if (item.getAuthority().contains(rolOperador)) {
                isOperador = true;
            }
            if (item.getAuthority().contains(rolCertificadorPot)) {
                isCertificadorPOT = true;
            }
        }

        model.addAttribute("listaEntidades", listaEntidades);
        model.addAttribute("rolAdmin", rolAdminAfs);
        model.addAttribute("rolDetalle", rolDetalle);
        model.addAttribute("rolJefe", rolJefePlan);
        model.addAttribute("isJefePlan", isJefePlan);
        model.addAttribute("isCertificadorPOT", isCertificadorPOT);
        model.addAttribute("isOperador", isOperador);
        model.addAttribute("isAdminAfs", isAdminAfs);
        model.addAttribute("rolUsuario", respuestaAutenticacion);
        model.addAttribute("codigoEntidadModificarDatos", codigoEntidadModificarDatos);
        return "bp/actualizacion-proyectos/consultar-actualizar-proyecto-entidad";

    }

    /**
     * Implementación del metodo para bloquear proyectos inversion actualización
     * @param id                        String con el identificador del proyecto de inversión actualización
     * @param model                     modelo necesario para la consulta
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return redirección a la ruta consultar-actualizar-proyecto-entidad
     */
    @GetMapping("/bloquear-proyectos-inversion-actualizacion")
    public String bloquearProyectosInversion(@RequestParam("id") String id, Model model,
                                             RedirectAttributes redirectAttributes, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        listaGenerico.agregarUsuario(usuarioSesion);
        GenericoDTO respuestaBloquear = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_BLOQUEAR_PROYECTO_INVERSION_ENTIDAD + id,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        redirectAttributes.addFlashAttribute("respuestaDesbloquear", respuestaBloquear);
        return "redirect:/consultar-actualizar-proyecto-entidad";
    }

    /**
     * Implementación del metodo para desbloquear proyectos inversion actualización
     * @param idProyInv                 String con el identificador del proyecto de inversión
     * @param model                     modelo necesario para la consulta
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return redirección a la ruta consultar-actualizar-proyecto-entidad
     */
    @GetMapping("/desbloquear-proyectos-inversion-actualizacion")
    public String desbloquearProyectosInversion(@RequestParam("id") String idProyInv, Model model,
                                                RedirectAttributes redirectAttributes, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        listaGenerico.agregarUsuario(usuarioSesion);
        GenericoDTO respuestaDesbloquear = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_DESBLOQUEAR_PROYECTO_INVERSION_ENTIDAD + idProyInv,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        redirectAttributes.addFlashAttribute("respuestaDesbloquear", respuestaDesbloquear);
        return "redirect:/consultar-actualizar-proyecto-entidad";

    }

    /**
     * Implementación del metodo para modificar proyecto actualización
     * @param proyectoAux       objeto BpProyectoInversionDTO
     * @param model             modelo necesario para la consulta
     * @return redirección a la ruta editar-proyecto-inversion-actualizacion
     */
    @PostMapping("/modificar-proyecto-actualizacion")
    public String modificarProyectoInversion(BpProyectoInversionDTO proyectoAux, Model model) {

        // peticion

        BpProyectoInversionDTO proyecto = restBpProyectoInversion.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_REALIZAR_VERSIONAMIENTO_BP_PROYECTO_INVERSION + proyectoAux.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute(PROYECTO_ATTRIBUTE, proyecto);

        return "redirect:/editar-proyecto-inversion-actualizacion";

    }

    /**
     * Implementación del metodo para editar proyecto inversion actualización
     * @param proyecto                  objeto BpProyectoInversionDTO
     * @param model                     modelo necesario para la consulta
     * @param entidad                   String que contiene la información de la entidad
     * @param rolDetalle                lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return vista bp/actualizacion-proyectos/actualizar-proyecto-entidad.html
     */
    @GetMapping("/editar-proyecto-inversion-actualizacion")
    public String getProyectoInversion(@ModelAttribute("proyecto") BpProyectoInversionDTO proyecto, Model model,
                                       @ModelAttribute("codigoEntidadUsuario") String entidad,
                                       @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                                       @ModelAttribute("usuarioSesion") String usuarioSesion,
                                       RedirectAttributes redirectAttributes) {
        boolean isAdminAfs = false;
        int esAdmin = 0;
        int esJefePlan = 0;
        boolean isCertificadorPot = false;

        for (RolDetalle item : rolDetalle) {
            if (item.getAuthority().contains(rolAdminAfs)) {
                isAdminAfs = true;
                esAdmin = 1;
            }
            if (item.getAuthority().contains(rolJefePlan)) {
                esJefePlan = 1;
            }
            if(item.getAuthority().contains(rolCertificadorPot)){
                isCertificadorPot = true;
            }
        }
        if (!isAdminAfs) {
            String codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesConcatModificarDatosPorUsuario(usuarioSesion);
            if (codigoEntidadModificarDatos == null || codigoEntidadModificarDatos.isEmpty()) {
                redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_NO_TIENE_PERMISOS_MODIFICAR_DATOS, PaqueteMensajeEnum.MENSAJES, null));
                return NHSPDDConstantes.REDIRECT_HOME;
            } else if (!Arrays.asList(codigoEntidadModificarDatos.split(";")).contains(proyecto.getCodigoEntidad())) {
                redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_NO_TIENE_PERMISOS_MODIFICAR_DATOS_ENTIDAD, PaqueteMensajeEnum.MENSAJES, null));
                return NHSPDDConstantes.REDIRECT_HOME;
            }
        }
        ReglaNegocioLsDTO estadoInscrito = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("estadoInscrito", estadoInscrito);

        ParametroGeneralDTO aplicaPMR = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE + NHSPDDConstantes.APLICA_PRM_ENTIDAD,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_ENTIDAD_CABEZA_SECTOR,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO adscrita = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_ENTIDAD_ADSCRITA,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO dirigidoAdscrita = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_DIRIGIDO_ADSCRITA,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO dirigidoCabeza = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_DIRIGIDO_CABEZA_SECTOR,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO dirigidoEntidad = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_DIRIGIDO_ENTIDAD,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO dirigidoAL = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_DIRIGIDO_ALCALDIA_LOCAL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO dirigidoSDP = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_DIRIGIDO_SDP,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        EntidadDTO enti;

        GenericoDTO estadosProyecto = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PROYECTO_INVERSION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO tipoProyecto = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPO_PROYECTO,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO upl = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_UPL,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO etapaProyecto = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ETAPAS_PROYECTO_INVERSION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO lineaInversionLocal = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_LINEAS_INVERSION_LOCAL,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO fuenteFinanciacion = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_FUENTES_FINANCIACION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO gruposEtarios = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_GRUPOS_ETARIOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO listaSectoresCondiciones = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_CONDICION_POBLACIONAL,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO estadosActividad = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADOS_ACTIVIDAD,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + proyecto.getCodigoEntidad(),
                new ParameterizedTypeReference<EntidadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO localizacion = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_LOCALIZACION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO unidadDeMedida = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_UNIDAD_DE_MEDIDA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO territorios;
        if (enti.getStringClasificacion().equalsIgnoreCase("AL")) {
            territorios = listaGenerico.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ID_LOCALIDAD + enti.getCodigoEntidad(),
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            model.addAttribute(APLICA_SECCION_PMR, "1");
        } else {
            if (aplicaPMR.getArgumento().equals("0")) {
                model.addAttribute(APLICA_SECCION_PMR, "0");
            } else {
                model.addAttribute(APLICA_SECCION_PMR, "1");
            }
            territorios = listaGenerico.get(
                    NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_POR_LOCALIDAD_TERR,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }

        PddDTO pdd = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        LineaDeInversionDTO lineaInversion = new LineaDeInversionDTO();
        lineaInversion.setPagina(0);
        lineaInversion.setTamanioPagina(Integer.MAX_VALUE);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(lineaInversion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            lineaInversion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProyectoInversionController.class);
        }
        listaGenerico.agregarUsuario(usuarioSesion);
        GenericoDTO lineaInve = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_TODOS_LINEA_INVERSION,
                NHSPDDConstantes.TIPO_CORE);

        PddMRIndicadorDTO indicador = new PddMRIndicadorDTO();

        try {
            parametro = mapper.writeValueAsString(indicador);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, indicador.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProyectoInversionController.class);
        }

        GenericoDTO indicadorMR = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_INDICADOR_META_RESULTADO,
                NHSPDDConstantes.TIPO_CORE);
        GenericoDTO niveles = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_TODOS_PDD_NIVEL + pdd.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        PddNivelAtributoDTO pddNivel = new PddNivelAtributoDTO();

        TypeReference<PddNivelDTO> type = new TypeReference<PddNivelDTO>() {
        };
        GenericoDTO atributosNivel3 = new GenericoDTO();
        PddNivelDTO list1 = mapper.convertValue(niveles.getLstObjectsDTO().get(0), type);
        PddNivelDTO list2 = mapper.convertValue(niveles.getLstObjectsDTO().get(1), type);
        if (niveles.getLstObjectsDTO().size() > 2) {
            PddNivelDTO list3 = mapper.convertValue(niveles.getLstObjectsDTO().get(2), type);
            pddNivel.setIdPddNivel(list3.getIdPddNivel());

            parametro = "";
            try {
                parametro = mapper.writeValueAsString(pddNivel);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                        pddNivel.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
            }
            atributosNivel3 = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_POR_ID_NIVEL,
                    NHSPDDConstantes.TIPO_CORE);
        }

        pddNivel.setIdPddNivel(list1.getIdPddNivel());

        parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddNivel);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(

                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pddNivel.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }

        GenericoDTO atributosNivel1 = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_POR_ID_NIVEL,
                NHSPDDConstantes.TIPO_CORE);

        pddNivel.setIdPddNivel(list2.getIdPddNivel());

        parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddNivel);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pddNivel.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }

        GenericoDTO atributosNivel2 = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_POR_ID_NIVEL,
                NHSPDDConstantes.TIPO_CORE);

        BpIniciativaCiudadanaDTO peticion = new BpIniciativaCiudadanaDTO();
        peticion.setCodigoEntidad(enti.getCodigoEntidad());
        peticion.setPagina(0);
        peticion.setTamanioPagina(Integer.MAX_VALUE);
        parametro = "";

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProyectoInversionController.class);
        }

        GenericoDTO iniciativas = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_FILTRO_BP_INICIATIVA_CIUDADANA_VIABLE,
                NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO bpProyInvRegistrado = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO bpProyInvRetirada = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ACTIVIDAD_ESTADO_RETIRADA,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

//		Validacion para mostrar las ultimas 3 pestañas dependiendo del estado del proyecto(inscrito, registrado)

        if (proyecto.getIdLsEstado().equals(bpProyInvRegistrado.getValor())) {
            model.addAttribute("estadoProyectoRegistrado10BP", true);
        }

//		VARIABLES DEL MODEL 8BP
        ReglaNegocioLsDTO idLsClasificacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        Long clasific = enti.getIdLsClasificacion();
        if (clasific.equals(idLsClasificacion.getValor())) {

            PdlDTO pdl = pdlRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL_VIGENTE + proyecto.getCodigoEntidad(),
                    new ParameterizedTypeReference<PdlDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            model.addAttribute("pddVigente", pdl);

        } else {
            model.addAttribute("pddVigente", pdd);
        }

        ReglaNegocioLsDTO estadoRegistrado = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO noAplicaUpl = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_NO_APLICA_UPL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO todasUpl = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_TODAS_UPL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO obrasPotPorEntidad =  listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_OBRASPOT_POR_ENTIDAD + enti.getCodigoEntidad(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        model.addAttribute("idLsClasificacionAl", idLsClasificacion.getValor());
        model.addAttribute("listIndicadorMr", indicadorMR.getLstObjectsDTO());
        model.addAttribute("listLineaInversion", lineaInve.getLstObjectsDTO());
        model.addAttribute("listaEntidadProy", enti);
        model.addAttribute("listTipoProyecto", tipoProyecto.getLstObjectsDTO());
        model.addAttribute("listUpl", upl.getLstObjectsDTO());
        model.addAttribute("noAplicaUpl", noAplicaUpl.getValor());
        model.addAttribute("todasUpl", todasUpl.getValor());
        model.addAttribute("listLineaLocal", lineaInversionLocal.getLstObjectsDTO());
        model.addAttribute("listEtapaProyecto", etapaProyecto.getLstObjectsDTO());
        model.addAttribute("editar", "1");
        model.addAttribute("iniciativas", iniciativas.getLstObjectsDTO());
        model.addAttribute("listfuenteFinanciacion", fuenteFinanciacion.getLstObjectsDTO());
        model.addAttribute("estadosActividad", estadosActividad.getLstObjectsDTO());
        model.addAttribute("localizacion", localizacion.getLstObjectsDTO());
        model.addAttribute("unidades", unidadDeMedida.getLstObjectsDTO());
        model.addAttribute("territorios", territorios.getLstObjectsDTO());
        model.addAttribute("listaGruposEtarios", gruposEtarios.getLstObjectsDTO());
        model.addAttribute("listaSectoresCondiciones", listaSectoresCondiciones.getLstObjectsDTO());
        model.addAttribute("atributosNivel1", atributosNivel1.getLstObjectsDTO());
        model.addAttribute("atributosNivel2", atributosNivel2.getLstObjectsDTO());
        model.addAttribute("atributosNivel3", atributosNivel3.getLstObjectsDTO());
        model.addAttribute("estadosProyecto", estadosProyecto.getLstObjectsDTO());
        model.addAttribute("estadoRegistrado", estadoRegistrado.getValor());
        model.addAttribute("rolAdminAfs", rolDetalle);
        model.addAttribute("rolAdminAfsReal", rolAdminAfs);
        model.addAttribute("rolOperadorReal", rolOperador);
        model.addAttribute("rolJefePlanReal", rolJefePlan);
        model.addAttribute("esAdmin", esAdmin);
        model.addAttribute("entidadTieneObrasPot", !CollectionUtils.isEmpty(obrasPotPorEntidad.getLstObjectsDTO()));
        model.addAttribute(PROYECTO_ATTRIBUTE, proyecto);
        model.addAttribute("actualizacion10BP", true);
        model.addAttribute("adscrita", adscrita);
        model.addAttribute("idLsEstadoActividadRetirada", bpProyInvRetirada.getValor());
        model.addAttribute("fechaActual", new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        model.addAttribute("isCertificadorPOT", isCertificadorPot);

//		VARIABLES DEL MODEL 9BP


        if (entidad.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            model.addAttribute("SDP", "1");
        }

        ReglaNegocioLsDTO idLsTipoPiPrivada = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_BP_TIPO_APP_PRIVADA_PI,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsTipoPiPublico = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_BP_TIPO_APP_PUBLICA_PI,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsTipoPiPublicoPrivado = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_BP_TIPO_APP_PUBLICA_PRIVADA_PI,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsGrupoEtarioNoige = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_BP_NO_IDENTIFICA_GRUPO_ETARIO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsEstadoRegistrado = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        ParametroGeneralDTO anioVigente = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                        + NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ParametroGeneralDTO parametroRequiereViabilidadCabeza = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE + NHSPDDConstantes.PARAMETRO_GENERAL_REQUIERE_VIABILIDAD_CABEZA_SECTOR,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {}, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("requiereViabilidadCabeza",
                parametroRequiereViabilidadCabeza.getArgumento().trim().equalsIgnoreCase("Activo") ? "1" : "0");

        model.addAttribute("anioVigente", anioVigente);
        model.addAttribute("idLsEstadoRegistrado", idLsEstadoRegistrado.getValor());
        model.addAttribute("idLsGrupoEtarioNoige", idLsGrupoEtarioNoige.getValor());
        model.addAttribute("idLsTipoPiPrivada", idLsTipoPiPrivada.getValor());
        model.addAttribute("idLsTipoPiPublico", idLsTipoPiPublico.getValor());
        model.addAttribute("idLsTipoPiPublicoPrivada", idLsTipoPiPublicoPrivado.getValor());
        model.addAttribute("dirigidoAdscrita", dirigidoAdscrita);
        model.addAttribute("dirigidoCabeza", dirigidoCabeza);
        model.addAttribute("dirigidoEntidad", dirigidoEntidad);
        model.addAttribute("dirigidoAL", dirigidoAL);
        model.addAttribute("dirigidoSdp", dirigidoSDP);
        model.addAttribute("listLineaLocal", lineaInversionLocal.getLstObjectsDTO());
        model.addAttribute("entidad", enti);
        model.addAttribute("rolJefe", rolJefePlan);
        model.addAttribute("rolDetalle", rolDetalle);
        model.addAttribute(PROYECTO_ATTRIBUTE, proyecto);
        model.addAttribute("rolCertificadorPot", rolCertificadorPot);
        model.addAttribute("editar", "1");
        model.addAttribute("adscrita", adscrita);
        ReglaNegocioLsDTO cabezaSector = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_ENTIDAD_CABEZA_SECTOR,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        EntidadDTO entiCabeza;
        ParametroGeneralDTO entidad1 = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE + NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        if (entidad.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            entiCabeza = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + entidad1.getArgumento(),
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        } else {
            entiCabeza = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + entidad,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }
        if (esJefePlan == 1 && entiCabeza.getIdLsAsociacion().equals(cabezaSector.getValor())
                && enti.getIdLsAsociacion().equals(adscrita.getValor())) {
            model.addAttribute("esCabeza", "1");

        }
        return "bp/actualizacion-proyectos/actualizar-proyecto-entidad.html";
    }

    /**
     * Implementación del metodo para enviar notificacion actualizacion 10BP por identificador
     * @param idProyectoInversion       Long que representa el identificador
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param tokenSesionSeguridad      String que contiene el token de Sesion para la Seguridad de la consulta
     * @return objeto restBpProyectoInversion con la información correspondiente
     */
    @GetMapping("/enviarNotificacionActualizacion10BP/{id}")
    @ResponseBody
    public BpProyectoInversionDTO enviarNotificacionActualizacion10BP(@PathVariable("id") Long idProyectoInversion,
                                                                      @ModelAttribute("usuarioSesion") String usuarioSesion,
                                                                      @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad) {

        restBpProyectoInversion.agregarToken(tokenSesionSeguridad);
        restBpProyectoInversion.agregarUsuario(usuarioSesion);
        return restBpProyectoInversion.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_BP_PROYECTO_ENVIAR_NOTIFICACION + idProyectoInversion,
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar iniciativa ciudadana
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/actualizacionproyectoinversioncontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
