package co.gov.sdp.spdd.web.ip.controller.armonizacion.presupuestal;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PddArmonizacionProyDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddEntArmonizacionDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.administracion.usuario.AdministracionUsuariosController;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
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
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para armonizacion presupuestal
 * @author eleal@sumset.com
 * @version 1.0 22/07/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "rolDetalle", "pddDTO",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ArmonizacionPresupuestalController {

    @Value("${ROL_AFS}")
    private String rolAdminAfs;

    @Value("${ROL_JEFE}")
    private String rolJefePlan;

    @Value("${ROL_OPERADOR}")
    private String rolOperador;

    @Value("${CODIGO_INTERNO}")
    private String codInterno;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddDTO> restPdd;

    @Autowired
    private MetodosRest<PddArmonizacionProyDTO> restPddArmonizacionProy;

    @Autowired
    private MetodosRest<PddEntArmonizacionDTO> restPddEntArmonizacion;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> restEntidadesSeguridad;

    @Autowired
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    /**
     * Implementación del metodo para ver armonizacion presupuestal
     * @param model         modelo necesario para la consulta
     * @param pddDTO        objeto PddDTO
     * @return redireccion a la ruta getVerArmonizacionPresupestal
     */
    @PostMapping("/ver-armonizacion-presupuestal")
    public String verArmonizacionPresupuestal(Model model, PddDTO pddDTO) {

        model.addAttribute("pddDTO", pddDTO);
        return "redirect:/getVerArmonizacionPresupestal";

    }

    /**
     * Implementación del metodo para obtener armonizacion presupuestal
     * @param pddDTO                    Objeto PddDTO
     * @param rolDetalle                lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param model                     modelo necesario para la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param codigoEntidadUsuario      String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return vista ip/armonizacion-presupuestal/ver-armonizacion-presupuestal.html
     */
    @GetMapping("/getVerArmonizacionPresupestal")
    public String armonizacionPresupuestalVer(@ModelAttribute("pddDTO") PddDTO pddDTO,
                                              @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle, Model model,
                                              @ModelAttribute("usuarioSesion") String usuarioSesion,
                                              @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                              RedirectAttributes redirectAttributes) {

        ReglaNegocioLsDTO clasificacionAL = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO estadoPDDVigente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        PddDTO pddEntrante = restPdd.get(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_ENTRANTE,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        PddDTO pddSaliente = restPdd.get(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_SALIENTE,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        // ROLES
        Boolean esAdminAFS = false;

        for (RolDetalle item : rolDetalle) {
            if (item.getAuthority().contains(rolAdminAfs)) {
                esAdminAFS = true;
            }
        }

        RespuestaApiDTO<EntidadSeguridadDTO> todasLasEntidades = restEntidadesSeguridad.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_TODOS, new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                }, NHSPDDConstantes.TIPO_SEGURIDAD);

        model.addAttribute("todasLasEntidadesSeguridad", todasLasEntidades.getObjetos());
        // ROLES...

        if (Boolean.TRUE.equals(esAdminAFS)) {

            GenericoDTO entidades = listaGenerico.get(
                    NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_DE_ENTIDADES_CLASIFICADAS_QUE_NO_SEAN_ALCALDIA_LOCAL,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            model.addAttribute("todasLasEntidades", entidades.getLstObjectsDTO());
        } else {
            String parametro = "";
            UsuariosDTO usuario = new UsuariosDTO();
            EntidadDTO enti;
            usuario.setNombreUsuario(usuarioSesion);
            try {
                parametro = mapper.writeValueAsString(usuario);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                                usuario.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_FATAL, AdministracionUsuariosController.class);
            }
            GenericoDTO listaEntidades = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_ASIGNADOS,
                    NHSPDDConstantes.TIPO_CORE);
            TypeReference<List<UsuarioEntidadDTO>> typeListUsuarioEntidadDTO = new TypeReference<List<UsuarioEntidadDTO>>() {
            };
            List<UsuarioEntidadDTO> entidadesUsuarioAux = mapper.convertValue(listaEntidades.getLstObjectsDTO(),
                    typeListUsuarioEntidadDTO);
            List<UsuarioEntidadDTO> entidadesUsuario = mapper.convertValue(listaEntidades.getLstObjectsDTO(),
                    typeListUsuarioEntidadDTO);
            String entidadesUsuarioString = "";
            String concatena = "";
            if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
                enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codInterno,
                        new ParameterizedTypeReference<EntidadDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
            } else {
                enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                        new ParameterizedTypeReference<EntidadDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
            }

            for (UsuarioEntidadDTO usuarioEntidadDTO : entidadesUsuarioAux) {
                if (!usuarioEntidadDTO.getCodigoEntidad().equals(enti.getCodigoEntidad())) {
                    if (!usuarioEntidadDTO.getIdLsClasificacionEntidad().equals(clasificacionAL.getValor())) {

                        entidadesUsuarioString = String.format("%s%s%s", entidadesUsuarioString, concatena,
                                usuarioEntidadDTO.getCodigoEntidad());
                        concatena = ";";
                    } else {
                        entidadesUsuario.remove(usuarioEntidadDTO);
                    }
                } else {
                    entidadesUsuario.remove(usuarioEntidadDTO);
                }
            }
            UsuarioEntidadDTO entidadUsuario = new UsuarioEntidadDTO();
            entidadUsuario.setCodigoEntidad(enti.getCodigoEntidad());
            entidadUsuario.setNombreEntidad(enti.getNombreEntidad());
            entidadUsuario.setIdLsClasificacionEntidad(enti.getIdLsClasificacion());
            if (!enti.getIdLsClasificacion().equals(clasificacionAL.getValor())) {
                entidadesUsuario.add(entidadUsuario);
            }

            if (enti.getIdLsClasificacion() != null && enti.getIdLsClasificacion().equals(clasificacionAL.getValor())
                    && entidadesUsuario.isEmpty()) {
                redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS,
                        NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);

                return NHSPDDConstantes.REDIRECT_HOME;
            }
            entidadesUsuario.sort(Comparator.comparing(UsuarioEntidadDTO::getCodigoEntidad));
            listaEntidades.setLstObjectsDTO(new ArrayList<>(entidadesUsuario));

            model.addAttribute("todasLasEntidades", listaEntidades.getLstObjectsDTO());
        }

        if (pddDTO.getIdLsEstadoPlan().equals(estadoPDDVigente.getValor())) {
            model.addAttribute("consultarInfoArmonizacion", false);
        }
        if (!pddDTO.getIdLsEstadoPlan().equals(estadoPDDVigente.getValor())) {
            model.addAttribute("consultarInfoArmonizacion", true);
        }

        PddEntArmonizacionDTO pddFinalizar = restPddEntArmonizacion.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTNER_MONIZACION_ID_PLAN_DESARROLLO + pddDTO.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<PddEntArmonizacionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoPDDFinalizado = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FINALIZADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ParametroGeneralDTO parametroAnioVigente = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                        + NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("pddDTO", pddDTO);
        model.addAttribute("pddEntrante", pddEntrante);
        model.addAttribute("pddSaliente", pddSaliente);
        model.addAttribute("esAdminAFS", esAdminAFS);
        model.addAttribute("pddDTOPantallaAnterior", pddDTO);
        model.addAttribute("pddFinalizar", pddFinalizar);
        model.addAttribute("idLsEstadoPddFinalizado", estadoPDDFinalizado.getValor());
        model.addAttribute("anioVigente", parametroAnioVigente.getArgumento());

        return "ip/armonizacion-presupuestal/ver-armonizacion-presupuestal.html";
    }

    /**
     * Implementación del metodo para obtener armonizacion entidad
     * @param peticion      objeto PddEntArmonizacionDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtenerArmonizacionEntidad")
    @ResponseBody
    public GenericoDTO obtenerArmonizacionEntidad(PddEntArmonizacionDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_REGISTRAR_ARMONIZACION_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener saldo libre afectacion entidad
     * @param peticion      PddEntArmonizacionDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtenerSaldoLibreAfectacionEntidad")
    @ResponseBody
    public GenericoDTO obtenerSaldoLibreAfectacionEntidad(PddEntArmonizacionDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_DISTRIBUCION_SALDO_LIBRE_AFECTACION_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar editar pdd armonizacion proyecto
     * @param peticion      objeto PddArmonizacionProyDTO
     * @return objeto restPddArmonizacionProy con la información correspondiente
     */
    @PostMapping("/registrarEditarPddArmonizacionProy")
    @ResponseBody
    public PddArmonizacionProyDTO registrarEditarPddArmonizacionProy(PddArmonizacionProyDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        if (peticion.getIdArmonizaProy() == null) {
            return restPddArmonizacionProy.post(parametro, new ParameterizedTypeReference<PddArmonizacionProyDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_ARMONIZACION_PROY,
                    NHSPDDConstantes.TIPO_CORE);
        }
        return restPddArmonizacionProy.put(peticion, PddArmonizacionProyDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_EDITAR_PDD_ARMONIZACION_PROY,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para modificar continuidad y justificacion pdd armonizacion proyecto
     * @param peticion      objeto PddArmonizacionProyDTO
     * @return objeto restPddArmonizacionProy con la información correspondiente
     */
    @PostMapping("/AgregarEditarContinuidadJustificacionPddArmonizacionProy")
    @ResponseBody
    public PddArmonizacionProyDTO modificarContinuidadYJustificacionPddArmonizacionProy(
            PddArmonizacionProyDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return restPddArmonizacionProy.post(parametro,
                new ParameterizedTypeReference<PddArmonizacionProyDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_JUSTIFICACION_Y_CONTINUIDAD_PDD_ARMONIZACION_PROY,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar armonizacion presupuestal
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param token                         String que contiene el token de Sesion para la Seguridad de la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/consultar-armonizacion-presupuestal")
    public String consultarArmonizacionPresupuestal(Model model,
                                                    @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                                    @ModelAttribute("usuarioSesion") String usuarioSesion,
                                                    @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                                    @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                                    @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, RedirectAttributes redirectAttributes,
                                                    @ModelAttribute("tokenSesionSeguridad") String token, HttpServletRequest request) {

        GenericoDTO estadoPDD = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("estadosPDD", estadoPDD.getLstObjectsDTO());
        listaGenerico.agregarToken(token);

        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {
                model.addAttribute("estadosPDD", estadoPDD.getLstObjectsDTO());
                return "ip/armonizacion-presupuestal/consultar-armonizacion-presupuestal.html";
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);

        return NHSPDDConstantes.REDIRECT_HOME;
    }

    /**
     * Implementación del metodo para obtener proyectos para agregacion armonizacion
     * @param peticion      objeto PddEntArmonizacionDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtenerProyectosParaAgregacionArmonizacion")
    @ResponseBody
    public GenericoDTO obtenerTodosBpProyectoInversionParaAgregacionArmonizacion(PddEntArmonizacionDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PROYECTOS_DEL_BANCO_PARA_AGREGACION_ARMONIZACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para finalizar proceso armonizacion
     * @param peticion      objeto PddEntArmonizacionDTO con la información correspondiente
     * @return objeto restPddEntArmonizacion con la información correspondiente
     */
    @PostMapping("/finalizarProcesoArmonizacion")
    @ResponseBody
    public PddEntArmonizacionDTO finalizarProcesoArmonizacion(PddEntArmonizacionDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return restPddEntArmonizacion.post(parametro, new ParameterizedTypeReference<PddEntArmonizacionDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_FINALIZAR_PROCESO_ARMONIZACION, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para abrir proceso armonizacion entidad
     * @param peticion      objeto PddEntArmonizacionDTO
     * @return objeto restPddEntArmonizacion con la información correspondiente
     */
    @PostMapping("/abrirProcesoArmonizacionEntidad")
    @ResponseBody
    public PddEntArmonizacionDTO abrirProcesoArmonizacionEntidad(PddEntArmonizacionDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return restPddEntArmonizacion.post(parametro,
                new ParameterizedTypeReference<PddEntArmonizacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ABRIR_PROCESO_ARMONIZACION_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para cerrar proceso armonizacion entidad
     * @param peticion      objeto PddEntArmonizacionDTO
     * @return objeto restPddEntArmonizacion con la información correspondiente
     */
    @PostMapping("/cerrarProcesoArmonizacionEntidad")
    @ResponseBody
    public PddEntArmonizacionDTO cerrarProcesoArmonizacionEntidad(PddEntArmonizacionDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return restPddEntArmonizacion.post(parametro,
                new ParameterizedTypeReference<PddEntArmonizacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_CERRAR_PROCESO_ARMONIZACION_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar pdd armonizacion proyecto
     * @param peticion      objeto PddArmonizacionProyDTO
     * @return objeto restPddArmonizacionProy con la información correspondiente
     */
    @PostMapping("/eliminarPddArmonizacionProy")
    @ResponseBody
    public PddArmonizacionProyDTO eliminarPddArmonizacionProy(PddArmonizacionProyDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return restPddArmonizacionProy.post(parametro,
                new ParameterizedTypeReference<PddArmonizacionProyDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_ARMONIZACION_PROY,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener informacion armonizacion para consulta
     * @param peticion      objeto PddEntArmonizacionDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtenerInformacionArmonizacionParaConsulta")
    @ResponseBody
    public GenericoDTO obtenerInformacionArmonizacionParaConsulta(PddEntArmonizacionDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_ARMONIZACION_ENTIDAD_PARA_CONSULTA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar armonizacion por entidad
     * @param codigoEntidad                 String que contiene el codigo de Entidad del Usuario
     *                                      para realizar la consulta
     * @param idPlanDesarrolloSaliente      Long que contiene el identificador del plan de desarrollo saliente
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/conusltarArmonizacionPorEntidad/{codigoEntidad}/{idPlanDesarrolloSaliente}")
    @ResponseBody
    public GenericoDTO consultarArmonizacionPorEntidad(@PathVariable("codigoEntidad") String codigoEntidad,
                                                       @PathVariable("idPlanDesarrolloSaliente") Long idPlanDesarrolloSaliente) {
        return listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTNER_MONIZACION_CODIGO_ENTIDAD + codigoEntidad
                        + "/" + idPlanDesarrolloSaliente,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar componentes inversion de flujo
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/componentesinversionflujo controllercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
