package co.gov.sdp.spdd.web.pa.controller.programacion.abrir.cerrar;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.administracion.usuario.AdministracionUsuariosController;
import co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl.JustificacionesController;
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
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para programacion abrir y cerrar
 *
 * @author Nicolas Zuluaga
 * @version 1.0 24/08/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class ProgramacionAbrirYCerrarController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private MetodosRest<PaAfsPlanAperturaDTO> paAfsPlanAperturaRest;

    @Autowired
    private MetodosRest<RespuestaReporteDTO> respuestaReporteMetodosRest;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionRest;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<EntidadDTO> restEntidadDTO;

    @Autowired
    private MetodosRest<PdlDTO> restPdlDTO;

    @Value("${ROL_JEFE}")
    private String jefeDePlaneacion;

    @Value("${ROL_OPERADOR}")
    private String operador;

    @Value("${ROL_PROFESIONAL}")
    private String profesionalSDP;

    @Value("${CODIGO_INTERNO}")
    private String codigoInterno;

    @Value("${ROL_AFS}")
    private String rolAdmin;

    @Autowired
    private PermisosUsuarioUtil permisosUsuarioUtil;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    /**
     * Implementación del metodo para programacion abrir y cerrar
     *
     * @param model                  modelo necesario para la consulta
     * @param tokenSesionSeguridad   String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion          String que contiene informacion sobre el usuario que esta
     *                               realizando la consulta
     * @param codigoEntidadUsuario   String que contiene el codigo de Entidad del Usuario para
     *                               realizar la consulta
     * @param respuestaAutenticacion objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesio     String que contiene el nombre del Usuario que esta realizando la consulta
     * @param request                Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param rolDetalle             lista RolDetalle Listado de roles con Detalle
     *                               para realizar la consulta
     * @param redirectAttributes     objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return vista pa/programacion/programacion-abrir-cerrar/abrir-cerrar-programacion.html
     */
    @GetMapping("/programacion-abrir-cerrar")
    public String consultarCierreVersiones(Model model,
                                           @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                           @ModelAttribute("usuarioSesion") String usuarioSesion,
                                           @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                           @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                           @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesio, HttpServletRequest request,
                                           @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle, RedirectAttributes redirectAttributes) {

        listaGenerico.agregarToken(tokenSesionSeguridad);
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

        //se valida ingreso a la opcion por fechas
        GenericoDTO paValidarIngresoDTO = new GenericoDTO();
        paValidarIngresoDTO.setRolusuario(respuestaAutenticacion.getCodigoRol());
        paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
        paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());
        PddDTO pddVigente = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        paValidarIngresoDTO.setIdPlanDesarrollo(pddVigente.getIdPlanDesarrollo());

        String parametro2 = "";
        try {
            parametro2 = mapper.writeValueAsString(paValidarIngresoDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO respuestaValidacion = listaGenerico.post(parametro2, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_FECHA_INGRESO,
                NHSPDDConstantes.TIPO_CORE);

        if (respuestaValidacion.getLstObjectsDTO() == null || respuestaValidacion.getLstObjectsDTO().isEmpty()) {
            model.addAttribute("messagePermisosNew", "De acuerdo con la planificación del sistema para la opción, no se encuentra dentro del tiempo habilitado para el ingreso de información.");
        }

        ReglaNegocioLsDTO pddEstadoVigente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO pdlEstadoVigente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDL_ESTADO_VIGENTE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO planificacionLocal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO planificacionDistrital = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_DISTRITAL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO entidadAlcaldia = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO planificacionProgramacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PA_AFS_PLANIFICACION_PROGRAMACION",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);


        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
            }
        }
        model.addAttribute("esAdmin", esAdmin);

        model.addAttribute("entidades", listaUsuarioEntidadDTO);
        model.addAttribute("pddEstadoVigente", pddEstadoVigente.getValor());
        model.addAttribute("pdlEstadoVigente", pdlEstadoVigente.getValor());
        model.addAttribute("planificacionLocal", planificacionLocal.getValor());
        model.addAttribute("planificacionDistrital", planificacionDistrital.getValor());
        model.addAttribute("entidadAlcaldia", entidadAlcaldia.getValor());
        model.addAttribute("planificacionProgramacion", planificacionProgramacion.getValor());
        model.addAttribute("rolusuario", respuestaAutenticacion.getCodigoRol());

        Long esJefeDePlaneacion = 0L;
        Long esOperador = 0L;
        int esProfesionalSDP = 0;
        for (int i = 0; i < rolDetalle.size(); i++) {
            if (rolDetalle.get(i).getAuthority().contains(jefeDePlaneacion))
                esJefeDePlaneacion = 1L;
            if (rolDetalle.get(i).getAuthority().contains(operador))
                esOperador = 1L;
            if (rolDetalle.get(i).getAuthority().contains(profesionalSDP))
                esProfesionalSDP = 1;
        }
        model.addAttribute("esJefeDePlaneacion", esJefeDePlaneacion);
        model.addAttribute("esOperador", esOperador);
        model.addAttribute("esProfesionalSDP", esProfesionalSDP);

        ReglaNegocioLsDTO clasificacionAL = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        EntidadDTO enti;
        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            enti = restEntidadDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codigoInterno,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        } else {
            enti = restEntidadDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }
        boolean esAlcaldia = enti.getIdLsClasificacion().equals(clasificacionAL.getValor());
        model.addAttribute("esAlcaldia", esAlcaldia);

        if (esAlcaldia) {
            UsuariosDTO usuarioFiltro = new UsuariosDTO();
            usuarioFiltro.setNombreUsuario(usuarioSesion);
            try {
                parametro = mapper.writeValueAsString(usuarioFiltro);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                                usuario.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_FATAL, AdministracionUsuariosController.class);
            }
            GenericoDTO listaEntidadesAsignadas = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_ASIGNADOS,
                    NHSPDDConstantes.TIPO_CORE);
            TypeReference<List<UsuarioEntidadDTO>> typeListUsuarioEntidadDTO = new TypeReference<List<UsuarioEntidadDTO>>() {
            };
            List<UsuarioEntidadDTO> entidadesUsuario = mapper.convertValue(listaEntidadesAsignadas.getLstObjectsDTO(),
                    typeListUsuarioEntidadDTO);
            List<Object> pdls = new ArrayList<>();
            entidadesUsuario.forEach(entidad -> {
                PdlDTO pdlDTO = new PdlDTO();
                pdlDTO.setPagina(0);
                pdlDTO.setCodigoEntidad(entidad.getCodigoEntidad());
                pdlDTO.setTamanioPagina(Integer.MAX_VALUE);
                String parametro3 = "";
                try {
                    parametro3 = mapper.writeValueAsString(pdlDTO);
                } catch (JsonProcessingException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
                GenericoDTO pdlsgen = listaGenerico.post(parametro3, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_POR_FILTRO_PDL, NHSPDDConstantes.TIPO_CORE);
                pdls.add(pdlsgen.getLstObjectsDTO().get(0));
            });
            model.addAttribute("pdls", pdls);
        }
        return "pa/programacion/programacion-abrir-cerrar/abrir-cerrar-programacion.html";

    }

    /**
     * Implementación del metodo para obtener pa afs plan aperta por identificador pdd vigencia y codigo entidad
     *
     * @param peticion               objeto PaAfsPlanAperturaDTO
     * @param usuarioSesion          String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param respuestaAutenticacion objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return objeto res con la información correspondiente
     */
    @PostMapping("/obtener-pa-afs-plan-aperta-por-id-pdd-vigencia-y-codigo-entidad")
    @ResponseBody
    public PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorIdPddVigenciaYCodigoEntidad(PaAfsPlanAperturaDTO peticion,
                                                                                       @ModelAttribute("usuarioSesion") String usuarioSesion,
                                                                                       @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        PaAfsPlanAperturaDTO res = paAfsPlanAperturaRest.post(parametro, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_AFS_PLAN_APERTURA_POR_ID_PDD_VIGENCIA_Y_CODIGO_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
        List<String> codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesModificarDatosPorUsuario(usuarioSesion);
        if (codigoEntidadModificarDatos == null || codigoEntidadModificarDatos.isEmpty()) {
            res.setTienePermisosModificarDatosEntidad(false);
        } else
            res.setTienePermisosModificarDatosEntidad(codigoEntidadModificarDatos.contains(peticion.getCodigoEntidad()));

        UsuarioEntidadDTO usuario = new UsuarioEntidadDTO();
        usuario.setCodigoUsuarioBusqueda(usuarioSesion);

        try {
            parametro = mapper.writeValueAsString(usuario);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO listaEntidades = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOENTIDAD_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);

        //se valida ingreso a la opcion por fechas
        GenericoDTO paValidarIngresoDTO = new GenericoDTO();
        paValidarIngresoDTO.setRolusuario(respuestaAutenticacion.getCodigoRol());
        paValidarIngresoDTO.setTipoPlanAccion(peticion.getTipoPlanAccion());
        paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());
        paValidarIngresoDTO.setCodigoEntidadFiltroPlanificacionValida(peticion.getCodigoEntidad());
        ReglaNegocioLsDTO tipoPlanLocal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        if (tipoPlanLocal.getValor().equals(peticion.getIdLsTipoPlan()) && !peticion.isEsAdminFiltroAbrirCerrar()) {
            PdlDTO pdl = restPdlDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL + peticion.getIdPlanDesarrollo(),
                    new ParameterizedTypeReference<PdlDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            paValidarIngresoDTO.setIdPlanDesarrollo(pdl.getIdPlanDesarrollo());
        } else {
            paValidarIngresoDTO.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        }

        String parametro2 = "";
        try {
            parametro2 = mapper.writeValueAsString(paValidarIngresoDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    e.getMessage(),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        PaAfsPlanificacionDTO planificacionValida = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA_FECHAS,
                NHSPDDConstantes.TIPO_CORE);

        res.setTieneGestionCrudHabilitada(planificacionValida != null && planificacionValida.getIdPlanificacion() != null);
        if (!res.isTieneGestionCrudHabilitada()) {
            PaAfsPlanAperturaDTO planAperturaAnterior = paAfsPlanAperturaRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_ANTERIOR,
                    NHSPDDConstantes.TIPO_CORE);
            if (planAperturaAnterior != null && planAperturaAnterior.getIdApertura() != null) {
                planAperturaAnterior.setTieneGestionCrudHabilitada(res.isTieneGestionCrudHabilitada());
                planAperturaAnterior.setTienePermisosModificarDatosEntidad(res.isTienePermisosModificarDatosEntidad());
                planAperturaAnterior.setIdPlanAperturaAnterior(planAperturaAnterior.getIdApertura());
                return planAperturaAnterior;
            }
        }

        return res;
    }

    /**
     * Implementación del metodo para abrir y cerrar pa afs plan apertura
     *
     * @param peticion      objeto PaAfsPlanAperturaDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paAfsPlanAperturaRest con la información correspondiente
     */
    @PostMapping("/abrir-cerrar-pa-afs-plan-apertura")
    @ResponseBody
    public PaAfsPlanAperturaDTO abrirCerrarPaAfsPlanApertura(PaAfsPlanAperturaDTO peticion,
                                                             @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        paAfsPlanAperturaRest.agregarUsuario("distrital");
        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        proyecto.setCodigoEntidad(peticion.getCodigoEntidad());
        proyecto.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        proyecto.setVigencia(peticion.getVigencia());

        EntidadDTO entidad = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + peticion.getCodigoEntidad(),
                new ParameterizedTypeReference<EntidadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        proyecto.setEntidadDelegar(entidad);
        proyecto.setUsuarioFiltroProyectos(usuarioSesion);

        try {
            parametro = mapper.writeValueAsString(proyecto);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO generico = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA,
                NHSPDDConstantes.TIPO_CORE);
        peticion.setGenericoProyectosInversion(generico);
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return paAfsPlanAperturaRest.post(parametro, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ABRIR_CERRAR_PA_AFS_PLAN_APERTURA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para abrir y cerrar pa afs plan apertura local
     *
     * @param peticion      objeto PaAfsPlanAperturaDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paAfsPlanAperturaRest con la información correspondiente
     */
    @PostMapping("/abrir-cerrar-pa-afs-plan-apertura-local")
    @ResponseBody
    public PaAfsPlanAperturaDTO abrirCerrarPaAfsPlanAperturaLocal(PaAfsPlanAperturaDTO peticion,
                                                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";

        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        proyecto.setCodigoEntidad(peticion.getCodigoEntidad());
        proyecto.setIdPlanLocal(peticion.getIdPlanDesarrollo());
        proyecto.setVigencia(peticion.getVigencia());

        EntidadDTO entidad = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + peticion.getCodigoEntidad(),
                new ParameterizedTypeReference<EntidadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        proyecto.setEntidadDelegar(entidad);
        proyecto.setUsuarioFiltroProyectos(usuarioSesion);

        try {
            parametro = mapper.writeValueAsString(proyecto);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO generico = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA,
                NHSPDDConstantes.TIPO_CORE);
        peticion.setGenericoProyectosInversion(generico);

        paAfsPlanAperturaRest.agregarUsuario("local");
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return paAfsPlanAperturaRest.post(parametro, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ABRIR_CERRAR_PA_AFS_PLAN_APERTURA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener vigencia abrir y cerrar programacion
     *
     * @param peticion objeto PaAfsPlanAperturaDTO
     * @return objeto paAfsPlanAperturaRest con la información correspondiente
     */
    @PostMapping("/obtener-vigencia-abrir-cerrar-programacion")
    @ResponseBody
    public PaAfsPlanAperturaDTO obtenerVigenciaAbrirCerrarProgramacion(PaAfsPlanAperturaDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return paAfsPlanAperturaRest.post(parametro, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_VIGENCIA_POR_PROCESO, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para generar reporte consolidado local
     *
     * @param peticion      objeto PaAfsPlanAperturaDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto respuestaReporteMetodosRest con la información correspondiente
     */
    @PostMapping("/generar-reporte-consolidado-local")
    @ResponseBody
    public RespuestaReporteDTO generarReporteConsolidadoLocal(PaAfsPlanAperturaDTO peticion,
                                                              @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";

        paAfsPlanAperturaRest.agregarUsuario("local");
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return respuestaReporteMetodosRest.post(parametro, new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_GENERAR_REPORTE_CONSOLIDADO_ABRIR_CERRAR,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para generar reporte consolidado
     *
     * @param peticion               objeto PaAfsPlanAperturaDTO
     * @param respuestaAutenticacion objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param usuarioSesion          String que contiene informacion sobre el usuario que esta
     *                               realizando la consulta
     * @return objeto respuestaReporteMetodosRest con la información correspondiente
     */
    @PostMapping("/generar-reporte-consolidado")
    @ResponseBody
    public RespuestaReporteDTO generarReporteConsolidado(PaAfsPlanAperturaDTO peticion,
                                                         @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                                         @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        paAfsPlanAperturaRest.agregarUsuario("distrital");

        if (peticion.getIdApertura().equals(0L)) {
            //se valida ingreso a la opcion por fechas
            GenericoDTO paValidarIngresoDTO = new GenericoDTO();
            paValidarIngresoDTO.setRolusuario(respuestaAutenticacion.getCodigoRol());
            paValidarIngresoDTO.setTipoPlanAccion(peticion.getTipoPlanAccion());
            paValidarIngresoDTO.setCodigoEntidadFiltroPlanificacionValida(peticion.getCodigoEntidad());
            paValidarIngresoDTO.setVigenciaPlanificacionAnterior(Long.valueOf(peticion.getFecha()));
            PddDTO pddVigente = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                    new ParameterizedTypeReference<PddDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            paValidarIngresoDTO.setIdPlanDesarrollo(pddVigente.getIdPlanDesarrollo());

            String parametro2 = "";
            try {
                parametro2 = mapper.writeValueAsString(paValidarIngresoDTO);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            PaAfsPlanificacionDTO planificacionValida = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                    NHSPDDConstantes.TIPO_CORE);

            peticion.setIdPlanificacion(planificacionValida.getIdPlanificacion());
            peticion.setIdApertura(null);
        }

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return respuestaReporteMetodosRest.post(parametro, new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_GENERAR_REPORTE_CONSOLIDADO_ABRIR_CERRAR,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar programacion abrir y cerrar
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/programacionabrirycerrarcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
