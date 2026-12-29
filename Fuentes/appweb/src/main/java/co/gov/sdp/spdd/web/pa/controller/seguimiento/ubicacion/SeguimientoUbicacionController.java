package co.gov.sdp.spdd.web.pa.controller.seguimiento.ubicacion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl.JustificacionesController;
import co.gov.sdp.spdd.web.pa.controller.programacion.cronograma.tareas.ProgramacionCronogramaTareasController;
import co.gov.sdp.spdd.web.util.EntidadesPAUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import co.gov.sdp.spdd.web.util.PermisosUsuarioUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para seguimiento ubicacion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 06/01/2021
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class SeguimientoUbicacionController {

    @Autowired
    MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    @Autowired
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private MetodosRest<PaActUbiSegMagDTO> paActUbiSegMagRest;

    @Autowired
    private MetodosRest<PaActUbiSegMagVigDTO> paActUbiSegMagVigRest;

    @Autowired
    private MetodosRest<PaActUbiSegPobDTO> paActUbiSegPobRest;

    @Autowired
    private MetodosRest<PaActUbiSegCondDTO> paActUbiSegCondRest;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionRest;

    @Autowired
    private MetodosRest<PaCrpActividadSegDTO> paCrpActividadSegRest;

    @Autowired
    private MetodosRest<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTORest;

    @Value("${CODIGO_INTERNO}")
    private String codInterno;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Value("${ROL_AFS}")
    private String rolAdmin;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private MetodosRest<PdlDTO> pdlRest;


    @Autowired
    private MetodosRest<PdlDTO> restPdlDTO;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private MetodosRest<ListaSimpleDTO> listaSimpleRest;

    @Autowired
    private PermisosUsuarioUtil permisosUsuarioUtil;

    /**
     * Implementación del metodo para consultar cierre versiones
     *
     * @param model                  modelo necesario para la consulta
     * @param tokenSesionSeguridad   String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion          String que contiene informacion sobre el usuario que esta
     *                               realizando la consulta
     * @param codigoEntidadUsuario   String que contiene el codigo de Entidad del Usuario para
     *                               realizar la consulta
     * @param respuestaAutenticacion objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion    String que contiene el nombre del Usuario que esta realizando la consulta
     * @param rolDetalle             lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param request                Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes     objeto RedirectAttributes que contiene atributos necesarios
     *                               para la consulta
     * @return vista pa/seguimiento/seguimiento-ubicacion/seleccionar-proyecto.html
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @GetMapping("/seguimiento-ubicacion")
    public String consultarCierreVersiones(Model model,
                                           @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                           @ModelAttribute("usuarioSesion") String usuarioSesion,
                                           @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                           @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                           @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion,
                                           @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle, HttpServletRequest request,
                                           RedirectAttributes redirectAttributes) throws JsonProcessingException {

        EntidadDTO enti;
        ReglaNegocioLsDTO clasificacionAL = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codInterno,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        } else {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }

        boolean esAlcaldia = false;
        if (enti.getIdLsClasificacion().equals(clasificacionAL.getValor())) {
            PdlDTO pdl = restPdlDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL_VIGENTE + enti.getCodigoEntidad(),
                    new ParameterizedTypeReference<PdlDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            model.addAttribute("pdl", pdl);
            esAlcaldia = true;
        } else {
            PddDTO listaPDD = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                    new ParameterizedTypeReference<PddDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            model.addAttribute("pdd", listaPDD);
        }

        model.addAttribute("esAlcaldia", esAlcaldia);

        UsuarioEntidadDTO usuario = new UsuarioEntidadDTO();
        usuario.setCodigoUsuarioBusqueda(usuarioSesion);
        String parametro = "";
        parametro = mapper.writeValueAsString(usuario);
        GenericoDTO listaEntidades = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOENTIDAD_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);

        //se valida ingreso a la opcion por fechas
        GenericoDTO paValidarIngresoDTO = new GenericoDTO();
        paValidarIngresoDTO.setRolusuario(respuestaAutenticacion.getCodigoRol());
        paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
        paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());
        PddDTO pddVigente = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        paValidarIngresoDTO.setIdPlanDesarrollo(pddVigente.getIdPlanDesarrollo());

        String parametro2 = "";
        parametro2 = mapper.writeValueAsString(paValidarIngresoDTO);

        GenericoDTO respuestaValidacion = listaGenerico.post(parametro2, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_FECHA_INGRESO,
                NHSPDDConstantes.TIPO_CORE);


        boolean esAdmin = false;
        boolean esProfesional = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
            }
            if (rolDetalle2.getAuthority().contains(rolProfesional)) {
                esProfesional = true;
            }
        }

        if (respuestaValidacion.getLstObjectsDTO() == null || respuestaValidacion.getLstObjectsDTO().isEmpty()) {
            model.addAttribute("messagePermisosNew", "De acuerdo con la planificación del sistema para la opción, no se encuentra dentro del tiempo habilitado para el ingreso de información.");
        } else {
            if (esAdmin) {
                ReglaNegocioLsDTO reglaNegocioPlanDistrital = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_DISTRITAL),
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                ReglaNegocioLsDTO reglaNegocioPlanLocal = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL),
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);


                paValidarIngresoDTO.setTipoPlanificacion(reglaNegocioPlanDistrital.getValor());
                parametro2 = mapper.writeValueAsString(paValidarIngresoDTO);
                PaAfsPlanificacionDTO planificacionValidaDistrital = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                        NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("fechaReporte", planificacionValidaDistrital.getFechaReporte());
                model.addAttribute("fechaReporteDistrital", planificacionValidaDistrital.getFechaReporte());
                model.addAttribute("idPlanificacionDistrital", planificacionValidaDistrital.getIdPlanificacion());


                model.addAttribute("idPlanificacion", planificacionValidaDistrital.getIdPlanificacion());

                paValidarIngresoDTO.setTipoPlanificacion(reglaNegocioPlanLocal.getValor());
                parametro2 = mapper.writeValueAsString(paValidarIngresoDTO);
                PaAfsPlanificacionDTO planificacionValidaLocal = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                        NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("fechaReporteLocal", planificacionValidaLocal.getFechaReporte());
                model.addAttribute("idPlanificacionLocal", planificacionValidaLocal.getIdPlanificacion());
            } else {
                PaAfsPlanificacionDTO planificacionValida = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                        NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("fechaReporte", planificacionValida.getFechaReporte());
                model.addAttribute("fechaReporteDistrital", planificacionValida.getFechaReporte());
                model.addAttribute("idPlanificacion", planificacionValida.getIdPlanificacion());
                model.addAttribute("idPlanificacionDistrital", planificacionValida.getIdPlanificacion());
                model.addAttribute("fechaReporteLocal", "");
                model.addAttribute("idPlanificacionLocal", "");
            }
        }
        model.addAttribute("esAdmin", esAdmin);
        model.addAttribute("esProfesional", esProfesional);
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        model.addAttribute("entidades", listaUsuarioEntidadDTO);

        ReglaNegocioLsDTO tipoProgramacionGestionRecursos = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_GESTION_RECURSOS,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipoProgramacionGestionProductos = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_GESTION_PRODUCTOS,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipoProgramacionEjecucionReservas = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_EJECUCION_RESERVAS,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipoProgramacionEntregaProducto = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_ENTREGA_PRODUCTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipoProgramacionVigenciaPosterior = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_PROGRAMADO_POSTERIOR,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipoProgramacionNormal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_PROGRAMACION_NORMAL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoFinalizadoPorCumplimiento = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_INDICADOR_ESTADO_PA_ACT_FINALIZADO_CUMPLIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ListaSimpleDTO listaSimpleDTO = listaSimpleRest.get(
                "/administracion_lista_simple/obtener_lista_simple_por_nombre/"
                        + NHSPDDConstantes.NOMBRE_LISTA_SIMPLE_SEGUIMIENTO_CONDICIONES,
                new ParameterizedTypeReference<ListaSimpleDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipoAnualizacionSuma = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_SUMA,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipoSeguimientoDosPlanes = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_TIPO_SEGUIMIENTO_DOS_PLANES,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("tipoProgramacionNormal", tipoProgramacionNormal.getValor());
        model.addAttribute("tipoProgramacionEjecucionReservas", tipoProgramacionEjecucionReservas.getValor());
        model.addAttribute("tipoProgramacionEntregaProducto", tipoProgramacionEntregaProducto.getValor());
        model.addAttribute("tipoProgramacionGestionProductos", tipoProgramacionGestionProductos.getValor());
        model.addAttribute("tipoProgramacionGestionRecursos", tipoProgramacionGestionRecursos.getValor());
        model.addAttribute("tipoProgramacionVigenciaPosterior", tipoProgramacionVigenciaPosterior.getValor());
        model.addAttribute("estadoFinalizadoPorCumplimiento", estadoFinalizadoPorCumplimiento.getValor());
        model.addAttribute("listaSimpleCondicion", listaSimpleDTO.getIdListaSimple());
        model.addAttribute("tipoAnualizacionSuma", tipoAnualizacionSuma.getValor());
        model.addAttribute("tipoSeguimientoDosPlanes", tipoSeguimientoDosPlanes.getValor());
        model.addAttribute("AL", clasificacionAL.getValor());
        PdlDTO pdlDTO = new PdlDTO();
        pdlDTO.setTamanioPagina(Integer.MAX_VALUE);
        pdlDTO.setPagina(0);
        parametro = mapper.writeValueAsString(pdlDTO);
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_POR_FILTRO_PDL, NHSPDDConstantes.TIPO_CORE);
        PddDTO pdd = new PddDTO();
        parametro = mapper.writeValueAsString(pdd);
        GenericoDTO listaPDD = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_PA, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("listaPDD", listaPDD.getLstObjectsDTO());
        model.addAttribute("listaPdl", res.getLstObjectsDTO());
        return "pa/seguimiento/seguimiento-ubicacion/seleccionar-proyecto.html";
    }

    /**
     * Implementación del metodo para consultar pdd saliente
     *
     * @param id       Long que contiene el identificador correspondiente
     * @param vigencia String que contiene la información de vigencia
     * @return objeto pddRest con la información correspondiente
     */
    @GetMapping("/consultarPddSaliente/{idPdd}/{vigencia}")
    @ResponseBody
    public PddDTO consultarPddSaliente(@PathVariable("idPdd") Long id, @PathVariable("vigencia") String vigencia) {
        return pddRest.get("/paseguimiento/obtener_plan_desarrollo_saliente_para_pa/" + id + "/" + vigencia,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar pdl saliente
     *
     * @param id       Long que contiene el identificador correspondiente
     * @param vigencia String que contiene la información de vigencia
     * @return objeto pdlRest con la información correspondiente
     */
    @GetMapping("/consultarPdlSaliente/{idPdl}/{vigencia}")
    @ResponseBody
    public PdlDTO consultarPdlSaliente(@PathVariable("idPdl") Long id, @PathVariable("vigencia") String vigencia) {
        return pdlRest.get("/paseguimiento/obtener_plan_desarrollo_local_saliente_para_pa/" + id + "/" + vigencia,
                new ParameterizedTypeReference<PdlDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar proyectos
     *
     * @param id                     Long que contiene el identificador correspondiente
     * @param vigencia               Long que contiene la información de la vigencia
     * @param codigo                 String que contiene la información del código
     * @param esAlcaldia             Bolean que dice si es alcaldía
     * @param respuestaAutenticacion objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param usuarioSesion          String que contiene informacion sobre el usuario que esta
     *                               realizando la consulta
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/consultarProyectosInversionSeguimiento/{idPlan}/{vigencia}/{entidad}/{esAlcaldia}")
    @ResponseBody
    public GenericoDTO consultarProyectos(@PathVariable("idPlan") Long id,
                                          @PathVariable("vigencia") Long vigencia,
                                          @PathVariable("entidad") String codigo,
                                          @PathVariable("esAlcaldia") Boolean esAlcaldia,
                                          @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                          @ModelAttribute("usuarioSesion") String usuarioSesion) {

        PaProyInvAsociadoDTO peticion = new PaProyInvAsociadoDTO();
        peticion.setIdPlanDesarrollo(id);
        peticion.setVigencia(vigencia);
        peticion.setCodigoEntidad(codigo);
        peticion.setEsPdl(esAlcaldia);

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
        paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
        paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());
        paValidarIngresoDTO.setCodigoEntidadFiltroPlanificacionValida(peticion.getCodigoEntidad());
        paValidarIngresoDTO.setVigenciaPlanificacionAnterior(peticion.getVigencia());
        if (esAlcaldia) {
            PdlDTO pdl = pdlRest.get("/ipplandistrital/obtener_pdl/" + peticion.getIdPlanDesarrollo(),
                    new ParameterizedTypeReference<PdlDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            paValidarIngresoDTO.setIdPlanDesarrollo(pdl.getIdPlanDesarrollo());
        } else {
            paValidarIngresoDTO.setIdPlanDesarrollo(id);
        }

        String parametro2 = "";
        try {
            parametro2 = mapper.writeValueAsString(paValidarIngresoDTO);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }

        boolean tieneGestionCrudHabilitada = false;
        Long idPlanAperturaAnterior = null;
        String fechaReportePlanificacion = "";
        Long idPlanificacionActual = null;
        Long tipoSeguimiento = 0L;

        PaAfsPlanificacionDTO planificacionValida = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                NHSPDDConstantes.TIPO_CORE);

        if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
            idPlanificacionActual = planificacionValida.getIdPlanificacion();
            tieneGestionCrudHabilitada = permisosUsuarioUtil.validarTienePlanificacionGestionInformacionHabilitada(planificacionValida, peticion.getCodigoEntidad());
            tipoSeguimiento = planificacionValida.getIdLsTipoSeguimiento();
            fechaReportePlanificacion = planificacionValida.getFechaReporte();
        } else {
            PaAfsPlanValidacionDTO planValidacionAnterior = paAfsPlanValidacionDTORest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanValidacionDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLAN_VALIDACION_ANTERIOR,
                    NHSPDDConstantes.TIPO_CORE);
            if (planValidacionAnterior != null && planValidacionAnterior.getIdValidacion() != null) {
                idPlanAperturaAnterior = planValidacionAnterior.getIdValidacion();
                fechaReportePlanificacion = planValidacionAnterior.getFechaPlanificacion();
            } else {
                idPlanAperturaAnterior = -1L;
            }
        }

        EntidadDTO entidad = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codigo,
                new ParameterizedTypeReference<EntidadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        peticion.setEntidadDelegar(entidad);
        peticion.setUsuarioFiltroProyectos(usuarioSesion);
        peticion.setEsSeguimiento(true);
        peticion.setIdPlanApertura(idPlanAperturaAnterior);
        if (esAlcaldia && idPlanAperturaAnterior != null) {
            PdlDTO pdl = pdlRest.get("/ipplandistrital/obtener_pdl/" + peticion.getIdPlanDesarrollo(),
                    new ParameterizedTypeReference<PdlDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            peticion.setIdPlanDesarrollo(pdl.getIdPlanDesarrollo());
        }
        parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }
        GenericoDTO res;
        if (idPlanAperturaAnterior == null) {
            res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_BPPROYECTOINVERSION_ASOCIADOS_A_PA,
                    NHSPDDConstantes.TIPO_CORE);
        } else {
            res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_BPPROYECTOINVERSION_ASOCIADOS_A_PA_HISTORICO,
                    NHSPDDConstantes.TIPO_CORE);
        }

        List<String> codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesModificarDatosPorUsuario(usuarioSesion);
        if (codigoEntidadModificarDatos == null || codigoEntidadModificarDatos.isEmpty()) {
            res.setTienePermisosModificarDatosEntidad(false);
        } else res.setTienePermisosModificarDatosEntidad(codigoEntidadModificarDatos.contains(codigo));

        res.setTieneGestionCrudHabilitada(tieneGestionCrudHabilitada);
        res.setIdPlanAperturaAnterior(idPlanAperturaAnterior);
        res.setFechaReportePlanificacion(fechaReportePlanificacion);
        res.setPlanificacionActual(idPlanificacionActual);
        res.setTipoSeguimiento(tipoSeguimiento);

        return res;

    }

    /**
     * Implementación del metodo para consultar actividades por filtro ubicacion inversion
     *
     * @param peticion objeto PaActividadAsociadaDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/consultarActividadesPorFiltroUbicacionInversionSeguimiento")
    @ResponseBody
    public GenericoDTO consultarActividadesPorFiltroUbicacionInversion(PaActividadAsociadaDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_ACTIVIDAD_ASOCIADO_POR_FILTRO_UBICACION_INVERSION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar ubicaciones filtrado
     *
     * @param peticion PaActUbicacionDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/consultarUbicacionesFiltradoSeguimiento")
    @ResponseBody
    public GenericoDTO consultarUbicacionesFiltrado(PaActUbicacionDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_CONSULTAR_PA_ACT_UBICACION_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar pa actividad asociada
     *
     * @param idProyInv                Long que contiene el identificador del proyecto de inversion
     * @param idPlanValidacionAnterior Long que contiene el identificador del plan de validacion anterior
     * @param vigencia                 Long que contiene la información de vigencia
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarPaActividadAsociadaSeguimiento/{id}/{idPlanValidacionAnterior}/{vigencia}")
    @ResponseBody
    public GenericoDTO consultarPaActividadAsociada(
            @PathVariable("id") Long idProyInv, @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior,
            @PathVariable("vigencia") Long vigencia) {
        return listaGenerico.get(
                "/paseguimiento/consultar_todos_pa_actividad_asociada_por_id_proy_inversion/" + idProyInv + "/" + idPlanValidacionAnterior + "/" + vigencia,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar ubicaciones por actividad asociada
     *
     * @param idActAso                 Long que contiene el identificador de act aso
     * @param vigencia                 Long que contiene la información de vigencia
     * @param idPlanValidacionAnterior Long que contiene el identificador del plan de validacion anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarUbicacionesPorActividadAsociadaSeguimiento/{id}/{vigencia}/{idPlanValidacionAnterior}")
    @ResponseBody
    public GenericoDTO consultarUbicacionesPorActividadAsociada(
            @PathVariable("id") Long idActAso, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        return listaGenerico.get("/paseguimiento/consultar_todos_pa_act_ubicacion_por_id_pa_actividad/" + idActAso + "/" + vigencia + "/" + idPlanValidacionAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar pdl saliente
     *
     * @param id Long que contiene el identificador correspondiente
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarSeguimientoPorIdTarea/{idTarea}")
    @ResponseBody
    public GenericoDTO consultarPdlSaliente(@PathVariable("idTarea") Long id) {
        return listaGenerico.get("/paseguimiento/core_controller_paseguimiento_obtener_todos_pa_tarea_seg_por_id_tarea/" + id,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar magnitudes ubicacion
     *
     * @param idPaActividad            Long que contiene el identificador de pa actividad
     * @param vigencia                 Long que contiene la información de vigencia
     * @param idUbiSeg                 Long que contiene el identificador de ubi seg
     * @param idPlanificacion          Long que contiene el identificador de la planificacion
     * @param idPlanValidacionAnterior Long que contiene el identificador del plan de validacion anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/paseguimiento/obtener_todos_pa_act_ubi_seg_mag_vig_por_id_ubi_seg_para_alcaldias/{idPaActividad}/{vigencia}/{idUbiSeg}/{idPlanificacion}/{idPlanValidacionAnterior}")
    @ResponseBody
    public GenericoDTO consultarMagnitudesUbicacion(
            @PathVariable("idPaActividad") Long idPaActividad, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idUbiSeg") Long idUbiSeg,
            @PathVariable("idPlanificacion") Long idPlanificacion, @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        return listaGenerico.get("/paseguimiento/obtener_todos_pa_act_ubi_seg_mag_vig_por_id_ubi_seg_para_alcaldias/" + idPaActividad + "/" + vigencia + "/" + idUbiSeg + "/" + idPlanificacion + "/" + idPlanValidacionAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar magnitudes ubicacion por id pa ubicacion
     *
     * @param idPaUbicacion            Long que contiene el identificador de pa ubicacion
     * @param vigencia                 Long que representa la vigencia a filtrar
     * @param idPlanValidacionAnterior Long que contiene el identificador del plan de validacion anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/paseguimiento/obtener_pa_act_ubi_seg_mag_por_id_pa_ubicacion/{idPaUbicacion}/{vigencia}/{idPlanValidacionAnterior}")
    @ResponseBody
    public GenericoDTO consultarMagnitudesUbicacionPorIdPaUbicacion(
            @PathVariable("idPaUbicacion") Long idPaUbicacion, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        return listaGenerico.get("/paseguimiento/obtener_pa_act_ubi_seg_mag_por_id_pa_ubicacion/" + idPaUbicacion + "/" + vigencia + "/" + idPlanValidacionAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener observacion por id pa ubicacion
     *
     * @param idPaUbicacion            Long que contiene el identificador de pa ubicacion
     * @param idPlanValidacionAnterior Long que contiene el identificador del plan de validacion anterior
     * @param idPlanificacion          Id planificacion a filtrar
     * @return objeto paActUbiSegMagRest con la información correspondiente
     */
    @GetMapping("/paseguimiento/obtener_observacion_id_pa_ubicacion/{idPaUbicacion}/{idPlanValidacionAnterior}/{idPlanificacion}")
    @ResponseBody
    public PaActUbiSegMagDTO obtenerObservacionPorIdPaUbicacion(
            @PathVariable("idPaUbicacion") Long idPaUbicacion,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior,
            @PathVariable("idPlanificacion") Long idPlanificacion) {
        return paActUbiSegMagRest.get("/paseguimiento/obtener_observacion_id_pa_ubicacion/" + idPaUbicacion + "/" + idPlanValidacionAnterior + "/" + idPlanificacion,
                new ParameterizedTypeReference<PaActUbiSegMagDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar pa act ubi seg mag por id
     *
     * @param idUbiSeg Long que contiene el identificador de ubi seg
     * @return objeto paActUbiSegMagRest con la información correspondiente
     */
    @GetMapping("paseguimiento/obtener_todos_pa_act_ubi_seg_mag_por_id/{idUbiSeg}")
    @ResponseBody
    public PaActUbiSegMagDTO consultarPaActUbiSegMagPorId(@PathVariable("idUbiSeg") Long idUbiSeg) {
        return paActUbiSegMagRest.get("/paseguimiento/obtener_todos_pa_act_ubi_seg_mag_por_id/" + idUbiSeg,
                new ParameterizedTypeReference<PaActUbiSegMagDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos pa act ubi desagrega anual por id pa ubicacion
     *
     * @param idPaUbicacion Long que contiene el identificador de pa ubicacion
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("paseguimiento/obtener_desagregacion_por_id_pa_ubicacion/{idPaUbicacion}")
    @ResponseBody
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(@PathVariable("idPaUbicacion") Long idPaUbicacion) {
        return listaGenerico.get("/paseguimiento/obtener_desagregacion_por_id_pa_ubicacion/" + idPaUbicacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener poblacion atendida etario ubicacion
     *
     * @param idUbiEtario              Long que contiene el identificador de ubi etario
     * @param vigencia                 Long que contiene la vigencia a filtrar
     * @param idPaUbicacion            Long que contiene el identificador de pa ubicacion
     * @param idPlanValidacionAnterior Long que contiene el identificador del plan de validacion anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-poblacion-atendida-etario-ubicacion/{idUbiEtario}/{vigencia}/{idPaUbicacion}/{idPlanValidacionAnterior}")
    @ResponseBody
    public GenericoDTO obtenerPoblacionAtendidaEtarioUbicacion(
            @PathVariable("idUbiEtario") Long idUbiEtario, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPaUbicacion") Long idPaUbicacion,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        return listaGenerico.get("/paseguimiento/obtener-poblacion-atendida-etario-ubicacion/" + idUbiEtario + "/" + vigencia + "/" + idPaUbicacion + "/" + idPlanValidacionAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar poblacion atendida
     *
     * @param peticion      objeto PaActUbiSegPobDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paActUbiSegPobRest con la información correspondiente
     */
    @PostMapping("/registrarPoblacionAtendida")
    @ResponseBody
    public PaActUbiSegPobDTO registrarPoblacionAtendida(PaActUbiSegPobDTO peticion,
                                                        @ModelAttribute("usuarioSesion") String usuarioSesion) {
        paActUbiSegPobRest.agregarUsuario(usuarioSesion);
        if (StringUtils.isNotEmpty(peticion.getCantidadString())) {
            peticion.setCantidad(Long.parseLong(peticion.getCantidadString().replaceAll("\\.", "")));
        }
        if (peticion.getIdSegPob() == null) {
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {

                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionCronogramaTareasController.class);
            }

            return paActUbiSegPobRest.post(parametro, new ParameterizedTypeReference<PaActUbiSegPobDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_REGISTRAR_PA_ACT_UBI_SEG_POB, NHSPDDConstantes.TIPO_CORE);
        } else {
            return paActUbiSegPobRest.put(peticion, PaActUbiSegPobDTO.class,
                    NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_MODIFICAR_PA_ACT_UBI_SEG_POB,
                    NHSPDDConstantes.TIPO_CORE);
        }
    }

    /**
     * Implementación del metodo para obtener grupo atendido por id seg pob
     *
     * @param idSegPob                 Long que contiene el identificador de seg pob
     * @param idPlanValidacionAnterior Long que contiene el identificador del plan de validacion anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-grupo-atendido-por-id-seg-pob/{idSegPob}/{idPlanValidacionAnterior}")
    @ResponseBody
    public GenericoDTO obtenerGrupoAtendidoPorIdSegPob(
            @PathVariable("idSegPob") Long idSegPob, @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        return listaGenerico.get("/paseguimiento/obtener-grupo-atendido-por-id-seg-pob/" + idSegPob + "/" + idPlanValidacionAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar poblacion atendida
     *
     * @param peticion      PaActUbiSegCondDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paActUbiSegCondRest con la información correspondiente
     */
    @PostMapping("/registrarGrupoAtendido")
    @ResponseBody
    public PaActUbiSegCondDTO registrarPoblacionAtendida(PaActUbiSegCondDTO peticion,
                                                         @ModelAttribute("usuarioSesion") String usuarioSesion) {
        paActUbiSegCondRest.agregarUsuario(usuarioSesion);
        if (peticion.getIdSegCond() == null) {
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionCronogramaTareasController.class);
            }
            return paActUbiSegCondRest.post(parametro, new ParameterizedTypeReference<PaActUbiSegCondDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_GUARDAR_PA_ACT_UBI_SEG_COND, NHSPDDConstantes.TIPO_CORE);
        } else {
            return paActUbiSegCondRest.put(peticion, PaActUbiSegCondDTO.class,
                    NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_MODIFICAR_PA_ACT_UBI_SEG_COND,
                    NHSPDDConstantes.TIPO_CORE);
        }
    }

    /**
     * Implementación del metodo para eliminar grupo atendido
     *
     * @param idSegCond     Long que contiene el identificador de seg cond
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paActUbiSegCondRest con la información correspndiente
     */
    @GetMapping("/eliminar-grupo-atendido/{idSegCond}")
    @ResponseBody
    public PaActUbiSegCondDTO eliminarGrupoAtendido(@PathVariable("idSegCond") Long idSegCond,
                                                    @ModelAttribute("usuarioSesion") String usuarioSesion) {
        paActUbiSegCondRest.agregarUsuario(usuarioSesion);
        return paActUbiSegCondRest.delete("/paseguimiento/eliminar-grupo-atendido/" + idSegCond,
                new ParameterizedTypeReference<PaActUbiSegCondDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos act ubi etario grupo por id ubi etario
     *
     * @param idUbiEtario Long que contiene el identificador de ubi etario
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-todos-act-ubi-etario-grupo-por-id-ubi-etario/{idUbiEtario}")
    @ResponseBody
    public GenericoDTO obtenerTodosActUbiEtarioGrupoPorIdUbiEtario(@PathVariable("idUbiEtario") Long idUbiEtario) {
        return listaGenerico.get("/paseguimiento/obtener-todos-act-ubi-etario-grupo-por-id-ubi-etario/" + idUbiEtario,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para la suma de compromisos ingresados nivel ubicacion de actividad del proyecto
     *
     * @param idPaUbicaciones          String que contiene el identificador del pa ubicaciones
     * @param actividadSeleccionada    String que contiene la información de ña actividad seleccionada
     * @param idProyInversion          Long que contiene el identificador del proyecto de inversion
     * @param idPlanValidacionAnterior Long que contiene el identificador del plan de validacion anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("paseguimiento/suma_compromisos_ingresados_nivel_ubicacion_activ_proy/{idPaUbicaciones}/{actividadSeleccionada}/{idProyInversion}/{idPlanValidacionAnterior}")
    @ResponseBody
    public GenericoDTO sumaCompromisosingresadosNivelUbicacionDeActivDelProy(
            @PathVariable("idPaUbicaciones") String idPaUbicaciones, @PathVariable("actividadSeleccionada") String actividadSeleccionada,
            @PathVariable("idProyInversion") Long idProyInversion, @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        return listaGenerico.get("/paseguimiento/suma_compromisos_ingresados_nivel_ubicacion_activ_proy/" + idPaUbicaciones + "/" + actividadSeleccionada + "/" + idProyInversion + "/" + idPlanValidacionAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar seg magnitud recurso
     *
     * @param peticion      objeto PaActUbiSegMagDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param rolDetalle    Lista de roles del usuario logueado
     * @return objeto paActUbiSegMagRest con la información correspondiente
     */
    @PostMapping("/registrarSegMagnitudRecurso")
    @ResponseBody
    public PaActUbiSegMagDTO registrarSegMagnitudRecurso(
            PaActUbiSegMagDTO peticion, @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {
        peticion.setEsAfs(rolDetalle.stream().anyMatch(k -> k.getAuthority().contains(rolAdmin)));
        paActUbiSegMagRest.agregarUsuario(usuarioSesion);
        if (peticion.getIdUbiSeg() == null) {
            String parametro = "";

            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {

                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionCronogramaTareasController.class);
            }

            return paActUbiSegMagRest.post(parametro, new ParameterizedTypeReference<PaActUbiSegMagDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_GUARDAR_PA_ACT_UBI_SEG_MAG, NHSPDDConstantes.TIPO_CORE);
        } else {
            return paActUbiSegMagRest.put(peticion, PaActUbiSegMagDTO.class,
                    NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_MODIFICAR_PA_ACT_UBI_SEG_MAG,
                    NHSPDDConstantes.TIPO_CORE);
        }
    }

    /**
     * Implementación del metodo para obtener consolidado magnitudes act ent
     *
     * @param peticion objeto PaActUbiSegMagDTO
     * @return objeto paActUbiSegMagRest con la información correspondiente
     */
    @PostMapping("/paseguimiento/obtener_consolidado_de_maginitudes_por_actividad_para_entidades")
    @ResponseBody
    public PaActUbiSegMagDTO obtenerConsolidadoMagnitudesActEnt(PaActUbiSegMagDTO peticion) {

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionCronogramaTareasController.class);
        }

        return paActUbiSegMagRest.post(parametro, new ParameterizedTypeReference<PaActUbiSegMagDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_CONSOLIDADO_MAGNITUDES_POR_ACTIVIDAD_PARA_ENTIDADES, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para cosultar consolidado de recursos por actividad
     *
     * @param peticion objeto PaActUbiSegMagDTO
     * @return objeto paActUbiSegMagVigRest con la información correspondiente
     */
    @PostMapping("/paseguimiento/obtener_consolidado_de_recursos_por_actividad_para_entidades")
    @ResponseBody
    public PaActUbiSegMagVigDTO cosultarConsolidadoDeRecursosPorActividad(PaActUbiSegMagDTO peticion) {

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionCronogramaTareasController.class);
        }

        return paActUbiSegMagVigRest.post(parametro, new ParameterizedTypeReference<PaActUbiSegMagVigDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_CONSOLIDADO_RECURSOS_POR_ACTIVIDAD_PARA_ENTIDADES, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para cosultar consolidado de recursos por proyecto
     *
     * @param peticion objeto PaActUbiSegMagDTO
     * @return objeto paActUbiSegMagVigRest con la información correspondiente
     */
    @PostMapping("/paseguimiento/obtener_consolidado_de_recursos_por_proyecto_para_entidades")
    @ResponseBody
    public PaActUbiSegMagVigDTO cosultarConsolidadoDeRecursosPorProyecto(PaActUbiSegMagDTO peticion) {

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionCronogramaTareasController.class);
        }

        return paActUbiSegMagVigRest.post(parametro, new ParameterizedTypeReference<PaActUbiSegMagVigDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_CONSOLIDADO_RECURSOS_POR_PROYECTO_PARA_ENTIDADES, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener argumento lista simple por filtro
     *
     * @param filtro String que contiene la información del filtro
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("paseguimiento/obtener_arg_ls/{filtro}")
    @ResponseBody
    public GenericoDTO obtenerArgumentoListaSimplePorFiltro(@PathVariable("filtro") String filtro) {
        return listaGenerico.get("/paseguimiento/obtener_arg_ls/" + filtro,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar seguimiento magnitudes por ubicacion y planificacion
     *
     * @param idUbicacion     Long que contiene el identificador de la ubicacion
     * @param idPlanificacion Long que contiene el identificador de la planificación
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("eliminar-seguimiento-magnitudes-por-ubicacion-planificacion/{idUbicacion}/{idPlanificacion}")
    @ResponseBody
    public GenericoDTO eliminarSeguimientoMagnitudesPorUbicacionYPlanificacion(
            @PathVariable("idUbicacion") Long idUbicacion, @PathVariable("idPlanificacion") Long idPlanificacion) {
        return listaGenerico.delete("/paseguimiento/core_eliminar_seguimiento_magrec_ubicacion_planificacion/" + idUbicacion + "/" + idPlanificacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar seguimiento poblacion por ubicacion y planificacion y ubi etario
     *
     * @param idUbicacion     Long que contiene el identificador de la ubicacion
     * @param idPlanificacion Long que contiene el identificador de la planificación
     * @param idUbiEtario     Long que contiene el identificador de ubi etario
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("eliminar-seguimiento-poblacion-por-ubicacion-planificacion-ubietario/{idUbicacion}/{idPlanificacion}/{idUbiEtario}")
    @ResponseBody
    public GenericoDTO eliminarSeguimientoPoblacionPorUbicacionYPlanificacionYUbiEtario(
            @PathVariable("idUbicacion") Long idUbicacion, @PathVariable("idPlanificacion") Long idPlanificacion,
            @PathVariable("idUbiEtario") Long idUbiEtario) {
        return listaGenerico.delete("/paseguimiento/core_eliminar_seguimiento_poblacion_ubicacion_planificacion_ubietario/" + idUbicacion + "/" + idPlanificacion + "/" + idUbiEtario,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos pa act ubi seg mag por id y planificacion
     *
     * @param idUbiSeg        Long que contiene el identificador de ubi seg
     * @param idPlanificacion Long que contiene el identificador de la planificación
     * @return objeto paActUbiSegMagRest con la información correspondiente
     */
    @GetMapping("paseguimiento/obtener_todos_pa_act_ubi_seg_mag_por_id_y_planificacion/{id}/{idPlanificacion}")
    @ResponseBody
    public PaActUbiSegMagDTO consultarPaActUbiSegMagPorIdPaUbicacionYIdPlanificacion(@PathVariable("id") Long idUbiSeg, @PathVariable("idPlanificacion") Long idPlanificacion) {
        return paActUbiSegMagRest.get("/paseguimiento/obtener_todos_pa_act_ubi_seg_mag_por_id_y_planificacion/" + idUbiSeg + "/" + idPlanificacion,
                new ParameterizedTypeReference<PaActUbiSegMagDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos pa act ubi seg mag para alcaldias
     *
     * @param peticion objeto PaActUbiSegMagDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/paseguimiento/obtener_todos_pa_act_ubi_seg_mag_para_alcaldias")
    @ResponseBody
    public GenericoDTO consultarTodosPaActUbiSegMagPorIdPaUbicacionYAnioFinanciacionParaAlcaldias(PaActUbiSegMagDTO peticion) {

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionCronogramaTareasController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_ACT_UBI_SEG_MAG_PARA_ALCALDIAS, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar todos pa act ubi seg mag vig para entidades
     *
     * @param peticion objeto PaActUbiSegMagDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/paseguimiento/obtener_todos_pa_act_ubi_seg_mag_vig_para_entidades")
    @ResponseBody
    public GenericoDTO consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYAnioFinanciacionParaEntidades(PaActUbiSegMagDTO peticion) {

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionCronogramaTareasController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_ACT_UBI_SEG_MAG_VIG_PARA_ENTIDADES, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para actualizar estado de actividad asociada
     *
     * @param idEstado      Long que contiene el identificador del estado
     * @param idPaActividad Long que contiene el identificador de pa actividad
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/paseguimiento/actualizar_estado_actividad_asociada/{idEstado}/{idPaActividad}")
    @ResponseBody
    public GenericoDTO actualizarEstadoActividadAsociada(@PathVariable("idEstado") Long idEstado, @PathVariable("idPaActividad") Long idPaActividad) {
        return listaGenerico.get("/paseguimiento/actualizar_estado_actividad_asociada/" + idEstado + "/" + idPaActividad,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar seguimiento crp
     *
     * @param codigoEntidad            String que contiene el código de entidad
     * @param codigoProyecto           Long que contiene la información del código del proyecto
     * @param idActividad              Long que contiene el identificador de la actividad
     * @param vigencia                 Long que contiene la información de la vigencia
     * @param idPlanValidacionAnterior Long que contiene el identificador del plan de validacion anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/paseguimiento/obtener_seguimiento_crp_alcaldias/{codEntidad}/{codigoProyecto}/{idActividad}/{vigencia}/{idPlanValidacionAnterior}")
    @ResponseBody
    public GenericoDTO consultarSeguimientoCRP(
            @PathVariable("codEntidad") String codigoEntidad, @PathVariable("codigoProyecto") Long codigoProyecto,
            @PathVariable("idActividad") Long idActividad, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {

        return listaGenerico.get("/paseguimiento/core_controller_paseguimiento_obtener_todos_pacrp_por_id_proy_inversion_filtrado/" + codigoEntidad + "/" + codigoProyecto + "/" + idActividad + "/" + vigencia + "/" + idPlanValidacionAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para registrar actividad seguimiento crp
     *
     * @param idCrp       Long que contiene el identificador de crp
     * @param compromisos BigDecimal que contiene la información de los compromisos
     * @param giros       BigDecimal que contiene la información de los giros
     * @param idActividad Long que contiene el identificador de la actividad
     * @param editar      Booelan para editar
     * @param idCrpSeg    Long que contiene el identificador de crp seg
     * @param idProyInv   Long que contiene el identificador del proyecto de inversion
     * @return objeto paCrpActividadSegRest con la información correspondiente
     */
    @GetMapping("/paseguimiento/registrar-crp-actividad-alcaldias/{idCrp}/{compromisos}/{giros}/{idActividad}/{editar}/{idCrpSeg}/{idProyInv}")
    @ResponseBody
    public PaCrpActividadSegDTO registrarActividadSeguimeintoCRP(@PathVariable("idCrp") Long idCrp, @PathVariable("compromisos") BigDecimal compromisos, @PathVariable("giros") BigDecimal giros,
                                                                 @PathVariable("idActividad") Long idActividad, @PathVariable("editar") boolean editar, @PathVariable("idCrpSeg") Long idCrpSeg, @PathVariable("idProyInv") Long idProyInv) {

        String parametro = "";
        PaCrpActividadSegDTO peticion = new PaCrpActividadSegDTO();
        peticion.setIdCrp(idCrp);
        peticion.setCompromisos(compromisos.equals(new BigDecimal(-1)) ? null : compromisos);
        peticion.setGiros(giros.equals(new BigDecimal(-1)) ? null : giros);
        peticion.setIdPaActividad(idActividad);
        peticion.setIdCrpSeg(idCrpSeg);
        peticion.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
        peticion.setIdProyInv(idProyInv);

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionCronogramaTareasController.class);
        }

        if (!editar) {
            return paCrpActividadSegRest.post(parametro, new ParameterizedTypeReference<PaCrpActividadSegDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_GUARDAR_PACRP_ACTIVIDAD_SEG,
                    NHSPDDConstantes.TIPO_CORE);
        } else {
            return paCrpActividadSegRest.post(parametro, new ParameterizedTypeReference<PaCrpActividadSegDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_EDITAR_PACRP_ACTIVIDAD_SEG,
                    NHSPDDConstantes.TIPO_CORE);
        }


    }

    /**
     * Implementación del metodo para obtener grupo etario por id ubicacion seguimiento
     *
     * @param peticion objeto PaActUbiEtarioDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener-grupo-etario-por-ir-ubicacion-seguimiento")
    @ResponseBody
    public GenericoDTO obtenerGrupoEtarioPorIdUbicacion(PaActUbiEtarioDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_GRUPO_ETARIO_POR_UBICACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar seguimiento ubicacion
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/seguimientoubicacioncleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
