package co.gov.sdp.spdd.web.pa.controller.programacion.ubicacion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvActividadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.pa.controller.programacion.cronograma.tareas.ProgramacionCronogramaTareasController;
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
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para programacion ubicacion
 * @author Nicolas Zuluaga
 * @version 1.0 06/08/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle", "passwordUsuarioLogueado",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ProgramacionUbicacionController {

    @Autowired
    MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    private MetodosRest<PaActividadAsociadaDTO> entidadRest;

    @Autowired
    private MetodosRest<BpProyInvActividadDTO> bpProyInvActividadDTORest;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private MetodosRest<FiltroPaDTO> filtroRest;

    @Autowired
    private MetodosRest<PaActUbicacionDTO> paActUbiRest;

    @Autowired
    private MetodosRest<PaProyInvAsociadoDTO> paProyInvAsociadoRest;

    @Autowired
    private MetodosRest<RespuestaDTO> respuestaRest;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionRest;

    @Autowired
    private MetodosRest<PaAfsPlanAperturaDTO> paAfsPlanAperturaMetodosRest;

    @Value("${CODIGO_INTERNO}")
    private String codInterno;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Value("${ROL_AFS}")
    private String rolAdmin;

    @Value("${URL_VISOR_PA}")
    private String urlVisorPA;

    @Value("${URL_IR_VISOR}")
    private String urlIrVisorPA;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private PermisosUsuarioUtil permisosUsuarioUtil;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    /**
     * Implementación del metodo para consultar actividades por filtro
     * @param peticion objeto PaActividadAsociadaDTO con la informacion solicitada
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/consultarActividadesPorFiltro")
    @ResponseBody
    public GenericoDTO consultarActividadesPorFiltro(PaActividadAsociadaDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_ACTIVIDAD_ASOCIADO_POR_FILTRO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar actividades por filtro ubicacion inversion
     * @param peticion      objeto PaActividadAsociadaDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/consultarActividadesPorFiltroUbicacionInversion")
    @ResponseBody
    public GenericoDTO consultarActividadesPorFiltroUbicacionInversion(PaActividadAsociadaDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_ACTIVIDAD_ASOCIADO_POR_FILTRO_UBICACION_INVERSION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para programacion ubicacion
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param password                      String que contiene la información de la password
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle
     *                                      para realizar la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios
     *                                      para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/programacion-ubicacion")
    public String consultarCierreVersiones(Model model,
                                           @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                           @ModelAttribute("usuarioSesion") String usuarioSesion, @ModelAttribute("passwordUsuarioLogueado") String password,
                                           @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                           @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                           @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle, HttpServletRequest request,
                                           RedirectAttributes redirectAttributes) {

        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {
                model.addAttribute("token", tokenSesionSeguridad);
                model.addAttribute("usuario", usuarioSesion);
                model.addAttribute("visor", urlVisorPA);
                model.addAttribute("irVisor", urlIrVisorPA);
                boolean esAdmin = false;
                boolean esProfesional = false;
                for (RolDetalle rolDetalle2 : rolDetalle) {
                    if (rolDetalle2.getAuthority().contains(rolProfesional)) {
                        esProfesional = true;
                    }
                    if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                        esAdmin = true;
                    }
                }
                ParametroGeneralDTO anioVigente = parametroRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                                + NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE,
                        new ParameterizedTypeReference<ParametroGeneralDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("anioVigente", anioVigente.getArgumento());
                model.addAttribute("esProfesional", esProfesional);
                model.addAttribute("esAdmin", esAdmin);
                GenericoDTO categoriasEquipamento = listaGenerico.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_CATEGORIA,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("categoriasEquipamento", categoriasEquipamento.getLstObjectsDTO());

                GenericoDTO gruposEtarios = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_GRUPOS_ETARIOS,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("listaGruposEtarios", gruposEtarios.getLstObjectsDTO());

                GenericoDTO listaSectores = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_SECTORES,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                model.addAttribute(NHSPDDConstantes.ATTRIBUTE_CAMPO_SECTOR_AGREGAR_EQUIPAMIENTO_TAB_EQUIPAMIENTO, listaSectores.getLstObjectsDTO());

                ReglaNegocioLsDTO tipoAnualizacionActividad = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                + NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_SUMA,
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                model.addAttribute(NHSPDDConstantes.ATTRIBUTE_CAMPO_SECTOR_AGREGAR_EQUIPAMIENTO_TAB_EQUIPAMIENTO, listaSectores.getLstObjectsDTO());

                ReglaNegocioLsDTO tipoPoblacion = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                + NHSPDDConstantes.REGLA_LS_PA_POBLACION_INDIRECTA,
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {

                        }, NHSPDDConstantes.TIPO_CORE);
                ReglaNegocioLsDTO entregaProducto = reglaNegocioRest
                        .get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                + "TIPO_PROGRAMACION_PA_ENTREGA_PRODUCTO", new ParameterizedTypeReference<ReglaNegocioLsDTO>() {

                        }, NHSPDDConstantes.TIPO_CORE);
                ReglaNegocioLsDTO ejecucionReservas = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                + "TIPO_PROGRAMACION_PA_EJECUCION_RESERVA",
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

                ReglaNegocioLsDTO tipologiaSuma = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PA_ACT_UBI_ETARIO_ANUAL_SUMA",
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                ReglaNegocioLsDTO tipologiaCreciente = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "MP_ENT_ANUAL_CRECI",
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                ReglaNegocioLsDTO tipologiaDecreciente = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "MP_ENT_ANUAL_DECRE",
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                ReglaNegocioLsDTO tipoProgramacionVigenciaPosterior = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                + NHSPDDConstantes.REGLA_LS_PA_PROGRAMADO_POSTERIOR,
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                model.addAttribute("tipologiaSuma", tipologiaSuma.getValor());
                model.addAttribute("tipologiaCreciente", tipologiaCreciente.getValor());
                model.addAttribute("tipologiaDecreciente", tipologiaDecreciente.getValor());
                model.addAttribute("tipoProgramacionVigenciaPosterior", tipoProgramacionVigenciaPosterior.getValor());

                ReglaNegocioLsDTO gestionRecursos = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                + NHSPDDConstantes.REGLA_LS_PA_GESTION_RECURSOS,
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                ReglaNegocioLsDTO gestionProductos = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                + NHSPDDConstantes.REGLA_LS_PA_GESTION_PRODUCTOS,
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                model.addAttribute("ejecucionReservas", ejecucionReservas.getValor());
                model.addAttribute("entregaProducto", entregaProducto.getValor());
                model.addAttribute("relgaEjecucion", estadoEjecucion.getValor());
                model.addAttribute("tipoAnualizacionActividad", tipoAnualizacionActividad.getValor());
                model.addAttribute("reglaPoblacion", tipoPoblacion.getValor());
                model.addAttribute("reglaProgramacion", tipoProgramacion.getValor());

                model.addAttribute(NHSPDDConstantes.ATTRIBUTE_CAMPO_SECTOR_AGREGAR_EQUIPAMIENTO_TAB_EQUIPAMIENTO, listaSectores.getLstObjectsDTO());

                model.addAttribute("reglaRecursos", gestionRecursos.getValor());
                model.addAttribute("reglaProductos", gestionProductos.getValor());

                model.addAttribute("tipoAnualizacionSuma", gestionProductos.getValor());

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

                List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
                model.addAttribute("entidades", listaUsuarioEntidadDTO);

                model.addAttribute("clasificacion", enti.getIdLsClasificacion());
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

                boolean tienePermisosRegistrarTransversales = false;
                for (int j = 0; j < respuestaAutenticacion.getListaPermisos().size(); j++) {
                    if (respuestaAutenticacion.getListaPermisos().get(j).getNombre() != null &&
                            respuestaAutenticacion.getListaPermisos().get(j).getNombre().equals(NHSPDDConstantes.PERMISO_REGISTRAR_TRANSVERSALES_PA)) {
                        tienePermisosRegistrarTransversales = true;
                        break;
                    }
                }
                model.addAttribute("tienePermisosRegistrarTransversales", tienePermisosRegistrarTransversales);

                return "pa/programacion/programacion-ubicacion/seleccionar-proyecto.html";
            }
        }

        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;


    }

    /**
     * Implementación del metodo para obtener todos ppds
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-todos-ppds")
    @ResponseBody
    public GenericoDTO obtenerPdds() {
        PddDTO pdd = new PddDTO();
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pdd);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_PA, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener tipos de anualizacion
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-tipos-de-anualizacion")
    @ResponseBody
    public GenericoDTO obtenerTiposDeAnualizacion() {
        return listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPO_ANUALIZACION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener tipos de programacion
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-tipos-de-programacion")
    @ResponseBody
    public GenericoDTO obtenerTiposDeProgramacion() {
        return listaGenerico.get(
                "/administracion_lista_simple/obtener_argumento/TipoProgramacion",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener tipos de poblacion
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-tipos-de-poblacion")
    @ResponseBody
    public GenericoDTO obtenerTiposDePoblacion() {
        return listaGenerico.get("/administracion_lista_simple/obtener_argumento/Poblacion",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener actividades por proyecto de inversion
     * @param idProyInv     Long que contiene el identificador del proyecto de inversion
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-actividades-por-proyecto-de-inversion/{id}")
    @ResponseBody
    public GenericoDTO obtenerActividadesPorProyectosDeInversion(@PathVariable("id") Long idProyInv) {
        return listaGenerico.get(
                "/paprogramacion/consultar_todos_bp_proy_inv_actividad_por_id_proy_inversion/" + idProyInv,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener actividades por proyecto de inversion asociadas pa
     * @param idProyInv     Long que contiene el identificador del proyecto de inversion
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-actividades-por-proyecto-de-inversion-asociadas-pa/{id}")
    @ResponseBody
    public GenericoDTO obtenerActividadesPorProyectosDeInversionAsociadasPA(@PathVariable("id") Long idProyInv) {
        return listaGenerico.get(
                "/paprogramacion/consultar_todos_bp_proy_inv_actividad_por_id_proy_inversion_asociadas_pa/" + idProyInv,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener bp proyecto de inversion actividad por identificador
     * @param idActividad       Long que contiene el identificador de la actividad
     * @return objeto bpProyInvActividadDTORest con la información correspondiente
     */
    @GetMapping("/obtener-bp-proy-inv-actividad-por-id/{id}")
    @ResponseBody
    public BpProyInvActividadDTO obtenerBpProyInvActividadPorId(@PathVariable("id") Long idActividad) {

        return bpProyInvActividadDTORest.get(
                "/paprogramacion/obtener_bp_proy_inv_actividad_por_id/" + idActividad,
                new ParameterizedTypeReference<BpProyInvActividadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para guardar pa actividad asociada
     * @param actividad         objeto PaActividadAsociadaDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto entidadRest con la información correspondiente
     */
    @PostMapping("/guardar-pa-actividad-asociada")
    @ResponseBody
    public PaActividadAsociadaDTO guardarPaActividadAsociada(PaActividadAsociadaDTO actividad,
                                                             @ModelAttribute("usuarioSesion") String usuarioSesion) {

        actividad.setAsociadaReprogramacion(false);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(actividad);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, actividad.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionUbicacionEquipamiento.class);
        }
        entidadRest.agregarUsuario(usuarioSesion);
        return entidadRest.post(parametro, new ParameterizedTypeReference<PaActividadAsociadaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PROGRAMACION_REGISTRAR_PA_ACTIVDAD_ASOCIADA, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para guardar pa actividad asociada reprog
     * @param actividad         objeto PaActividadAsociadaDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto entidadRest con la información correspondiente
     */
    @PostMapping("/guardar-pa-actividad-asociada-reprog")
    @ResponseBody
    public PaActividadAsociadaDTO guardarPaActividadAsociadaReprog(PaActividadAsociadaDTO actividad,
                                                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {

        actividad.setAsociadaReprogramacion(true);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(actividad);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, actividad.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionUbicacionEquipamiento.class);
        }
        entidadRest.agregarUsuario(usuarioSesion);
        return entidadRest.post(parametro, new ParameterizedTypeReference<PaActividadAsociadaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PROGRAMACION_REGISTRAR_PA_ACTIVDAD_ASOCIADA, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener proyecto registrado
     * @param idPlan                        Long que contiene el identificador del plan
     * @param codigoEntidad                 String que contiene el codigo de entidad
     * @param vigencia                      Long que contiene la información de la vigencia
     * @param tipoPlanAccion                String con el tipo de plan de acción
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que
     *                                      esta realizando la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @return objeto generico con la información correspondiente
     */
    @GetMapping("/obtenerProyectoRegistrado/{idPlan}/{codigoEntidad}/{vigencia}/{tipoPlanAccion}")
    @ResponseBody
    public GenericoDTO obtenerProyectoRegistrado(@PathVariable("idPlan") Long idPlan,
                                                 @PathVariable("codigoEntidad") String codigoEntidad,
                                                 @PathVariable("vigencia") Long vigencia,
                                                 @PathVariable("tipoPlanAccion") String tipoPlanAccion,
                                                 @ModelAttribute("usuarioSesion") String usuarioSesion,
                                                 @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion) {
        String parametro = "";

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
        paValidarIngresoDTO.setTipoPlanAccion(tipoPlanAccion);
        paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());
        paValidarIngresoDTO.setCodigoEntidadFiltroPlanificacionValida(codigoEntidad);
        paValidarIngresoDTO.setVigenciaPlanificacionAnterior(vigencia);
        paValidarIngresoDTO.setIdPlanDesarrollo(idPlan);

        String parametro2 = "";
        try {
            parametro2 = mapper.writeValueAsString(paValidarIngresoDTO);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }

        PaAfsPlanificacionDTO planificacionValida = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                NHSPDDConstantes.TIPO_CORE);

        boolean tieneGestionCrudHabilitada = false;
        Long idPlanAperturaAnterior = null;
        Long planificacionActual = 0L;

        if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
            tieneGestionCrudHabilitada = permisosUsuarioUtil.validarTienePlanificacionGestionInformacionHabilitada(planificacionValida, codigoEntidad);
            planificacionActual = planificacionValida.getIdPlanificacion();
        } else {
            PaAfsPlanAperturaDTO planAperturaAnterior = paAfsPlanAperturaMetodosRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_ANTERIOR,
                    NHSPDDConstantes.TIPO_CORE);
            if (planAperturaAnterior != null && planAperturaAnterior.getIdApertura() != null) {
                idPlanAperturaAnterior = planAperturaAnterior.getIdApertura();
            } else {
                idPlanAperturaAnterior = -1L;
            }
        }

        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        proyecto.setCodigoEntidad(codigoEntidad);
        proyecto.setIdPlanDesarrollo(idPlan);
        proyecto.setVigencia(vigencia);
        proyecto.setIdPlanApertura(idPlanAperturaAnterior);

        EntidadDTO entidad = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codigoEntidad,
                new ParameterizedTypeReference<EntidadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        proyecto.setEntidadDelegar(entidad);
        proyecto.setUsuarioFiltroProyectos(usuarioSesion);

        parametro = "";
        try {
            parametro = mapper.writeValueAsString(proyecto);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }
        GenericoDTO generico;
        if(idPlanAperturaAnterior == null){
            generico = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA,
                    NHSPDDConstantes.TIPO_CORE);
        }else{
            generico = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA_HISTORICO,
                    NHSPDDConstantes.TIPO_CORE);
        }

        List<String> codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesModificarDatosPorUsuario(usuarioSesion);
        if (codigoEntidadModificarDatos == null || codigoEntidadModificarDatos.isEmpty()) {
            generico.setTienePermisosModificarDatosEntidad(false);
        } else generico.setTienePermisosModificarDatosEntidad(codigoEntidadModificarDatos.contains(codigoEntidad));

        generico.setTieneGestionCrudHabilitada(tieneGestionCrudHabilitada);
        generico.setIdPlanAperturaAnterior(idPlanAperturaAnterior);
        generico.setPlanificacionActual(planificacionActual);
        return generico;
    }

    /**
     * Implementación del metodo para obtener proyecto registrado poai
     * @param idPlan                        Long que contiene el identificador del plan
     * @param codigoEntidad                 String que contiene el codigo de entidad
     * @param vigencia                      Long que contiene la información de la vigencia
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que
     *                                      esta realizando la consulta
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtenerProyectoRegistradoPoai/{idPlan}/{codigoEntidad}/{vigencia}/{esAlcaldia}")
    @ResponseBody
    public GenericoDTO obtenerProyectoRegistradoPoai(@PathVariable("idPlan") Long idPlan,
                                                     @PathVariable("codigoEntidad") String codigoEntidad,
                                                     @PathVariable("vigencia") Long vigencia,
                                                     @PathVariable("esAlcaldia") Boolean esAlcaldia,
                                                     @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                                     @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";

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
        paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI);
        paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());
        paValidarIngresoDTO.setCodigoEntidadFiltroPlanificacionValida(codigoEntidad);
        vigencia = vigencia.equals(0L) ? null : vigencia;
        paValidarIngresoDTO.setVigenciaPlanificacionAnterior(vigencia);
        if(esAlcaldia){
            paValidarIngresoDTO.setIdPlanLocal(idPlan);
        }else{
            paValidarIngresoDTO.setIdPlanDesarrollo(idPlan);
        }

        String parametro2 = "";
        try {
            parametro2 = mapper.writeValueAsString(paValidarIngresoDTO);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }

        PaAfsPlanificacionDTO planificacionValida = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                NHSPDDConstantes.TIPO_CORE);

        GenericoDTO res2 = new GenericoDTO();

        if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
            res2.setTieneGestionCrudHabilitada(permisosUsuarioUtil.validarTienePlanificacionGestionInformacionHabilitada(planificacionValida, codigoEntidad));
            planificacionValida.setCodigoEntidad(codigoEntidad);
            parametro = "";
            try {
                parametro = mapper.writeValueAsString(planificacionValida);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, planificacionValida.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionCronogramaTareasController.class);
            }
            PaAfsPlanAperturaDTO planAperturaDTO = paAfsPlanAperturaMetodosRest.post(parametro, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_AFS_PLAN_APERTURA_POR_PLANIFICACION_Y_ENTIDAD_SOLAMENTE, NHSPDDConstantes.TIPO_CORE);
            res2.setIdPlanAperturaPOAI(planAperturaDTO.getIdApertura());
            res2.setVigenciaPlanificacionAnterior(planificacionValida.getVigencia());
        } else {
            res2.setIdPlanAperturaPOAI(0L);
            PaAfsPlanAperturaDTO planAperturaAnterior = paAfsPlanAperturaMetodosRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_ANTERIOR,
                    NHSPDDConstantes.TIPO_CORE);
            if (planAperturaAnterior != null && planAperturaAnterior.getIdApertura() != null) {
                res2.setIdPlanAperturaAnterior(planAperturaAnterior.getIdApertura());
                res2.setVigenciaPlanificacionAnterior(planAperturaAnterior.getVigenciaPlanificacion());
            } else {
                res2.setIdPlanAperturaAnterior(-1L);
                res2.setVigenciaPlanificacionAnterior(null);
            }

            paValidarIngresoDTO.setTipoPlanAccion(null); //Para obtener la planificación de PA mas reciente diferente a Seguimiento
            try {
                parametro2 = mapper.writeValueAsString(paValidarIngresoDTO);
            } catch (JsonProcessingException e) {

                e.printStackTrace();
            }
            PaAfsPlanAperturaDTO planAperturaAnteriorPA = paAfsPlanAperturaMetodosRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_ANTERIOR,
                    NHSPDDConstantes.TIPO_CORE);
            if (planAperturaAnteriorPA != null && planAperturaAnteriorPA.getIdApertura() != null) {
                res2.setIdPlanAperturaAnteriorPA(planAperturaAnteriorPA.getIdApertura());
            } else {
                res2.setIdPlanAperturaAnteriorPA(-1L);
            }
        }
        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        proyecto.setCodigoEntidad(codigoEntidad);
        if(esAlcaldia){
            proyecto.setIdPlanLocal(idPlan);
        }else{
            proyecto.setIdPlanDesarrollo(idPlan);
        }
        if(res2.getVigenciaPlanificacionAnterior() != null){
            proyecto.setVigencia(res2.getVigenciaPlanificacionAnterior() - 1L);
        }else{
            proyecto.setVigencia(-1L);
        }
        proyecto.setIdPlanApertura(res2.getIdPlanAperturaAnterior());

        try {
            parametro = mapper.writeValueAsString(proyecto);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }

        GenericoDTO res;
        if(res2.getIdPlanAperturaAnterior() == null) {
            res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_POAI,
                    NHSPDDConstantes.TIPO_CORE);
        }else{
            res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_POAI_HISTORICOS,
                    NHSPDDConstantes.TIPO_CORE);
        }
        List<String> codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesModificarDatosPorUsuario(usuarioSesion);
        if (codigoEntidadModificarDatos == null || codigoEntidadModificarDatos.isEmpty()) {
            res.setTienePermisosModificarDatosEntidad(false);
        } else res.setTienePermisosModificarDatosEntidad(codigoEntidadModificarDatos.contains(codigoEntidad));
        res.setIdPlanAperturaAnterior(res2.getIdPlanAperturaAnterior());
        res.setIdPlanAperturaAnteriorPA(res2.getIdPlanAperturaAnteriorPA());
        res.setTieneGestionCrudHabilitada(res2.isTieneGestionCrudHabilitada());
        res.setIdPlanAperturaPOAI(res2.getIdPlanAperturaPOAI());
        if(res2.getVigenciaPlanificacionAnterior() == null){
            res.setVigenciaPlanificacionAnterior(-1L);
        }else{
            res.setVigenciaPlanificacionAnterior(res2.getVigenciaPlanificacionAnterior());
        }
        return res;
    }

    /**
     * Implementación del metodo para guardar ponderacion
     * @param peticion          objeto PaProyInvAsociadoDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paProyInvAsociadoRest con la información correspondiente
     */
    @PostMapping("/guardarPonderacion")
    @ResponseBody
    public PaProyInvAsociadoDTO guardarProyectoAsociadoPa(PaProyInvAsociadoDTO peticion,
                                                          @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }
        paProyInvAsociadoRest.agregarUsuario(usuarioSesion);
        return paProyInvAsociadoRest.post(parametro, new ParameterizedTypeReference<PaProyInvAsociadoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_MODIFICAR_PAPROYINVASOCIADO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos linea inversion por identificador del proyecto de inversion
     * @param idProyInv     Long que contiene el identificador del proyecto de inversion
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-todos-linea-inversion-por-id-proy-inversion/{id}")
    @ResponseBody
    public GenericoDTO obtenerTodosLineaInversionPorIdProyInversion(@PathVariable("id") Long idProyInv) {

        return listaGenerico.get(
                "/paprogramacion/obtener_todos_bp_linea_inversion_por_id_proy_inversion/" + idProyInv,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener estados plan de accion
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-estados-plan-de-accion")
    @ResponseBody
    public GenericoDTO obtenerEstadoPlanDeAccion() {

        return listaGenerico.get(
                "/administracion_lista_simple/obtener_argumento/EstadosActividadPlanAccion",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener grupo etario por ubicacion
     * @param peticion      objeto PaActUbiEtarioDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener_grupo_etario_por_ubicacion")
    @ResponseBody
    public GenericoDTO obtenerListaGrupoEtarioPorUbicacion(PaActUbiEtarioDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_GRUPO_ETARIO_POR_UBICACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener lista anualizacion poblacion
     * @param peticion      objeto PaActUbiEtarioAnualDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener_lista_anualizacion_poblacion")
    @ResponseBody
    public GenericoDTO obtenerListaAnualizacionPoblacion(PaActUbiEtarioAnualDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_ANUALIZACION_POBLACION_POR_UBICACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener lista indicador pmr producto meta resultado
     * @param idProyInv     Long que contiene el identificador del proyecto de inversion
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-lista-indicador-pmr-producto-meta-resultado/{id}")
    @ResponseBody
    public GenericoDTO obtenerListaIndicadorPMRProductoMetaResultado(@PathVariable("id") Long idProyInv) {

        return listaGenerico.get(
                "/paprogramacion/obtener_todos_indicadores_pmr_por_id_proy_inversion/" + idProyInv,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar pa actividad asociada
     * @param idProyInv                     Long que contiene el identificador del proyecto de inversion
     * @param idPlanAperturaAnterior        Long que contiene el identificador de plan de apertura anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarPaActividadAsociada/{id}/{idPlanAperturaAnterior}")
    @ResponseBody
    public GenericoDTO consultarPaActividadAsociada(
            @PathVariable("id") Long idProyInv, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        return listaGenerico.get(
                "/paprogramacion/consultar_todos_pa_actividad_asociada_por_id_proy_inversion/" + idProyInv + "/" + idPlanAperturaAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar ubicaciones por actividad asociada
     * @param idActAso                      Long que contiene el identificador correspondiente
     * @param idPlanAperturaAnterior        Long que contiene el identificador de plan de apertura anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarUbicacionesPorActividadAsociada/{id}/{idPlanAperturaAnterior}")
    @ResponseBody
    public GenericoDTO consultarUbicacionesPorActividadAsociada(
            @PathVariable("id") Long idActAso, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        return listaGenerico.get("/paprogramacion/consultar_todos_pa_act_ubicacion_por_id_pa_actividad/" + idActAso + "/" + idPlanAperturaAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar asociaciones ubicacion
     * @param idPaUbicacion     Long que contiene el identificador de pa ubicacion
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarAsociacionesUbicacion/{idPaUbicacion}")
    @ResponseBody
    public GenericoDTO consultarAsociacionesUbicacion(
            @PathVariable("idPaUbicacion") Long idPaUbicacion) {
        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLER_PETICION_CONSULTAR_ASOCIACIONES_UBICACION_POR_ID + idPaUbicacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener lista indicadores al por actividad
     * @param idActividad       Long que contiene el identificador de la actividad
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-lista-indicadores-al-por-actividad/{id}")
    @ResponseBody
    public GenericoDTO obtenerListaIndicadoresALPorActividad(@PathVariable("id") Long idActividad) {

        return listaGenerico.get(
                "/paprogramacion/obtener_todos_indicadores_al_por_actividad/" + idActividad,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener anualizaciones vigencia actual por actividad
     * @param idPaActividad     Long que contiene el identificador de pa actividad
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-anualizaciones-vigactual-por-actividad/{idPaActividad}")
    @ResponseBody
    public GenericoDTO obtenerAnualizacionesVigenciaMenorIgualActualPorActividadPA(@PathVariable("idPaActividad") Long idPaActividad) {
        return listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_PAPROGRAMACION_OBTENER_ANUALIZACIONES_VIGENCIA_MENORIGUAL_ACTUAL_POR_ACTIVIDAD
                        + idPaActividad,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para actualizar ficha ebi
     * @param peticion          objeto PaProyInvAsociadoDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paProyInvAsociadoRest con la información correspondiente
     */
    @ResponseBody
    @PostMapping("/actualizarFichaEBI")
    public PaProyInvAsociadoDTO actualizarFichaEBI(PaProyInvAsociadoDTO peticion,
                                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }
        paProyInvAsociadoRest.agregarUsuario(usuarioSesion);
        return paProyInvAsociadoRest.post(parametro, new ParameterizedTypeReference<PaProyInvAsociadoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ACTUALIZAR_VERSION_PAPROYINVASOCIADO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar ubicaciones filtrado
     * @param peticion      objeto PaActUbicacionDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/consultarUbicacionesFiltrado")
    @ResponseBody
    public GenericoDTO consultarUbicacionesFiltrado(PaActUbicacionDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_PA_ACT_UBICACION_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para filtrar actividades
     * @param peticion      objeto FiltroPaDTO
     * @return objeto filtroRest con la información correspondiente
     */
    @PostMapping("/filtrarActividades")
    @ResponseBody
    public FiltroPaDTO filtrarActividades(FiltroPaDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }
        return filtroRest.post(parametro, new ParameterizedTypeReference<FiltroPaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_ACTIVIDADES_FILTRADO, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para copiar ubicaciones
     * @param peticion          objeto PaActUbicacionDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paActUbiRest con la información correspondiente
     */
    @PostMapping("/copiarUbicaciones")
    @ResponseBody
    public PaActUbicacionDTO copiarUbicaciones(PaActUbicacionDTO peticion,
                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }
        paActUbiRest.agregarUsuario(usuarioSesion);
        return paActUbiRest.post(parametro, new ParameterizedTypeReference<PaActUbicacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_COPIAR_UBICACIONES_ACTIVIDAD_ASOCIADA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para copiar asociaciones
     * @param peticion          objeto PaActUbicacionDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paActUbiRest con la información correspondiente
     */
    @PostMapping("/copiarAsociaciones")
    @ResponseBody
    public PaActUbicacionDTO copiarAsociaciones(PaActUbicacionDTO peticion,
                                                @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }
        paActUbiRest.agregarUsuario(usuarioSesion);
        return paActUbiRest.post(parametro, new ParameterizedTypeReference<PaActUbicacionDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_COPIAR_ASOCIACIONES_UBICACIONES, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar actividad asociada
     * @param peticion          objeto PaActividadAsociadaDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto entidadRest con la información correspondiente
     */
    @PostMapping("/eliminarActividadAsociada")
    @ResponseBody
    public PaActividadAsociadaDTO eliminarActividadAsociada(PaActividadAsociadaDTO peticion,
                                                            @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        entidadRest.agregarUsuario(usuarioSesion);
        return entidadRest.post(parametro, new ParameterizedTypeReference<PaActividadAsociadaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_ACTIVIDAD_ASOCIADA, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar equipamientos por sectores
     * @param sectoresConcatenados          String que contiene la información de los sectores concatenados
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     * @throws JsonProcessingException      excepción al momento de que se invalide el JSON enviado
     */
    @GetMapping("/consultarEquipamientos/{sectoresConcatenados}")
    @ResponseBody
    public GenericoDTO consultarEquipamientosPorSectores(
            @PathVariable("sectoresConcatenados") String sectoresConcatenados,
            @ModelAttribute("usuarioSesion") String usuarioSesion) throws JsonProcessingException {

        EquipamientoDTO equipamientoDTO = new EquipamientoDTO();
        equipamientoDTO.setPagina(0);
        equipamientoDTO.setTamanioPagina(Integer.MAX_VALUE);
        equipamientoDTO.setIdLsSector(Long.parseLong(sectoresConcatenados));
        String parametro = "";
        parametro = mapper.writeValueAsString(equipamientoDTO);
        listaGenerico.agregarUsuario(usuarioSesion);
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_GET_OBTENER_EQUIPAMIENTOS_TODOS,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para cantidad temas transversales actividad
     * @param idPaActividad                 Long que contiene el identificador de pa actividad
     * @param idPlanAperturaAnterior        Long que contiene el identificador de plan de apertura anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/cantidadTemasTransversalesActividad/{idPaActividad}/{idPlanAperturaAnterior}")
    @ResponseBody
    public GenericoDTO cantidadTemasTransversalesActividad(
            @PathVariable("idPaActividad") Long idPaActividad, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {

        return listaGenerico.get(
                "/paprogramacion/obtener_temas_transversales_actividad/" + idPaActividad + "/" + idPlanAperturaAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar equipamientos por categoria y sector
     * @param idCategoria                   Long que contiene el identificador de la categoría
     * @param idSector                      Long que contiene el identificador del sector
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     * @throws JsonProcessingException      excepción al momento de que se invalide el JSON enviado
     */
    @GetMapping("/consultarEquipamientosPorCategoriaYSector/{idCategoria}/{idSector}")
    @ResponseBody
    public GenericoDTO consultarEquipamientosPorCategoria(
            @PathVariable("idCategoria") Long idCategoria, @PathVariable("idSector") Long idSector,
            @ModelAttribute("usuarioSesion") String usuarioSesion) throws JsonProcessingException {

        EquipamientoDTO equipamientoDTO = new EquipamientoDTO();
        equipamientoDTO.setPagina(0);
        equipamientoDTO.setTamanioPagina(Integer.MAX_VALUE);
        equipamientoDTO.setIdLsCategoria(idCategoria);
        equipamientoDTO.setIdLsSector(idSector);
        String parametro = "";
        parametro = mapper.writeValueAsString(equipamientoDTO);
        listaGenerico.agregarUsuario(usuarioSesion);
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_GET_OBTENER_EQUIPAMIENTOS_TODOS,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar pa act ubicacion
     * @param peticion                      objeto PaActUbicacionDTO
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @return objeto paActUbiRest con la información correspondiente
     * @throws JsonProcessingException      excepción al momento de que se invalide el JSON enviado
     */
    @PostMapping("/modificarPaActUbicacion")
    @ResponseBody
    public PaActUbicacionDTO modificarPaActUbicacion(PaActUbicacionDTO peticion,
                                                     @ModelAttribute("usuarioSesion") String usuarioSesion) throws JsonProcessingException {
        String parametro = "";
        parametro = mapper.writeValueAsString(peticion);
        listaGenerico.agregarUsuario(usuarioSesion);
        return paActUbiRest.post(parametro, new ParameterizedTypeReference<PaActUbicacionDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_PAUBICACION, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para eliminar ubicacion asociada
     * @param peticion          objeto PaActUbicacionDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto entidadRest con la información correspondiente
     */
    @PostMapping("/eliminarUbicacionAsociada")
    @ResponseBody
    public PaActividadAsociadaDTO eliminarUbicacionAsociada(PaActUbicacionDTO peticion,
                                                            @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        entidadRest.agregarUsuario(usuarioSesion);
        return entidadRest.post(parametro, new ParameterizedTypeReference<PaActividadAsociadaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_UBICACION_ASOCIADA, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para guardar usuario en memoria
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param password                  String que contiene la información de la password
     * @param codigoEntidadUsuario      String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @return objeto respuestaRest con la información correspondiente
     */
    @GetMapping("/guardarUsuarioEnMemoria")
    @ResponseBody
    public RespuestaDTO guardarUsuarioEnMemoria(@ModelAttribute("usuarioSesion") String usuarioSesion,
                                                @ModelAttribute("passwordUsuarioLogueado") String password,
                                                @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario) {
        PaUbicacionUsuarioDTO peticion = new PaUbicacionUsuarioDTO();
        peticion.setUsuario(usuarioSesion);
        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            peticion.setTipoUsuario("I");
        } else {
            peticion.setTipoUsuario("E");
        }
        peticion.setPassword(password);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return respuestaRest.post(parametro, new ParameterizedTypeReference<RespuestaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_UBICACION_GUARDAR_USUARIO_SINGLETON, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar programacion ubicación
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/programacionubicacioncontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
