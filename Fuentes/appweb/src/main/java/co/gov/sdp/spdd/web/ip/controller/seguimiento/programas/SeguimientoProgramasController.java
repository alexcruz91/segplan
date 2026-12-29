package co.gov.sdp.spdd.web.ip.controller.seguimiento.programas;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndSeguimientoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.componentes.estructura.pdd.ComponentesController;
import co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl.JustificacionesController;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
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
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para el seguimiento de programas
 * @author eleal@sumset.com
 * @version 1.0 21/07/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class SeguimientoProgramasController {

    @Autowired
    MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    MetodosRest<PddDTO> pddRest;

    @Autowired
    MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionRest;

    @Autowired
    MetodosRest<RespuestaDTO> listaRespuestaGenerica;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<PddMetaProductoDTO> pddMetaProductoDTORest;

    @Autowired
    private MetodosRest<PddMrIndicadorSegDTO> pddMrIndicadorSegDTORest;

    @Autowired
    private MetodosRest<PddProyectoSgrAvanceDTO> pddProyectoSgrAvanceDTORest;

    @Autowired
    private MetodosRest<PddMetaResultadoSegDTO> pddMetaResultadoSegDTORest;

    @Autowired
    private MetodosRest<PddMetaProductoSegDTO> pddMetaProductoSegDTORest;

    @Autowired
    private MetodosRest<PddMetaResultadoDTO> pddMetaResultadoDTORest;

    @Autowired
    private MetodosRest<PddNivelAtributoDTO> pddNivelAtributoDTORest;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Value("${ROL_AFS}")
    private String rolAdmin;

    @Value("${ROL_GERENCIA}")
    private String rolGerencia;

    /**
     * Implementación del metodo para ver seguimiento de programas
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que
     *                                      esta realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario
     *                                      para realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios
     *                                      para la consulta
     * @param model                         modelo necesario para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/ver-seguimiento-programas")
    public String verSeguimientoProgramas(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                          @ModelAttribute("usuarioSesion") String usuarioSesion,
                                          @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                          @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                          @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
                                          RedirectAttributes redirectAttributes, Model model) {

        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {

                GenericoDTO estadoPDD = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                ReglaNegocioLsDTO estadoPddBlo = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PDD_ESTADO_BLOQUEADO",
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                model.addAttribute("idLsEstadoBlo", estadoPddBlo.getValor());
                model.addAttribute("estadosPDD", estadoPDD.getLstObjectsDTO());

                return "ip/seguimiento-de-programas/consultar-seguimientos-de-programas.html";
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;

    }

    /**
     * Implementación del metodo para obtener seguimiento de programa
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que
     *                                     esta realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario
     *                                      para realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param pddDTO                        objeto PddDTO
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle
     *                                      para realizar la consulta
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios
     *                                      para la consulta
     * @return vista ip/seguimiento-de-programas/ver-seguimiento-de-programa.html
     * @throws JsonProcessingException      excepción al momento de que se invalide el JSON enviado
     */
    @PostMapping("/obtener-seguimiento-de-programa")
    public String obtenerSeguimientoDePrograma(Model model,
                                               @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                               @ModelAttribute("usuarioSesion") String usuarioSesion,
                                               @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                               @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                               @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, PddDTO pddDTO,
                                               @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                                               RedirectAttributes redirectAttributes) throws JsonProcessingException {

        model.addAttribute("pddDTO", pddDTO);

        GenericoDTO listaEstadoSeguimiento = listaGenerico.get(
                "/administracion_lista_simple/obtener_argumento/EstadoSeguimiento",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO numNiveles = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_TODOS_PDD_NIVEL + pddDTO.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoDevuelto = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PA_IND_SEGUIMIENTO_DEVUELTO",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioPlanificacionDistrital = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_DISTRITAL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO validadoRegla = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PA_IND_SEGUIMIENTO_VALIDADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        ReglaNegocioLsDTO reglaNegocioSinEstado = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "IP_SEGUIMIENTO_SIN_ESTADO",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("estadoDevuelto", estadoDevuelto.getValor());

        model.addAttribute("fechaActual", new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        boolean esAdmin = false;
        boolean esGerencia = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
            }
            if (rolDetalle2.getAuthority().contains(rolGerencia)) {
                esGerencia = true;
            }
        }

        if (!numNiveles.getLstObjectsDTO().isEmpty()) {

            PddNivelAtributoDTO pddNivel = new PddNivelAtributoDTO();

            TypeReference<PddNivelDTO> type = new TypeReference<PddNivelDTO>() {
            };
            PddNivelDTO list = mapper.convertValue(numNiveles.getLstObjectsDTO().get(0), type);
            //Obtener el Nivel 2 PDD
            pddNivel.setFiltrarRelacionNivelDos(esGerencia);
            pddNivel.setUsuarioSesion(usuarioSesion);
            pddNivel.setIdPddNivel(list.getIdPddNivel());
            String parametro = mapper.writeValueAsString(pddNivel);

            GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_POR_ID_NIVEL,
                    NHSPDDConstantes.TIPO_CORE);

            GenericoDTO resEstructuraInicial = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODA_ESTRUCTURA_PDD_NIVEL_ATRIBUTO_META_PRODUCTO,
                    NHSPDDConstantes.TIPO_CORE);

            model.addAttribute("numNiveles", numNiveles.getLstObjectsDTO());
            model.addAttribute("estructuraInicial", resEstructuraInicial.getLstObjectsDTO());
            model.addAttribute("ejesDTO", res.getLstObjectsDTO());
            model.addAttribute("tieneDosNiveles", resEstructuraInicial.isBooleanGeneral());
        }
        model.addAttribute("estadoSeguimiento", listaEstadoSeguimiento.getLstObjectsDTO());
        model.addAttribute("reglaNegocioSinEstado", reglaNegocioSinEstado.getValor());
        model.addAttribute("esGerencia", esGerencia);
        model.addAttribute("reglaNegocioPlanificacionDistrital", reglaNegocioPlanificacionDistrital.getValor());
        model.addAttribute("esAdmin", esAdmin);
        model.addAttribute("validadoRegla", validadoRegla.getValor());

        boolean tienePermisoModificarDatos = false;
        if (esAdmin) {
            tienePermisoModificarDatos = true;
        } else if (esGerencia) {

            //se valida ingreso a la opcion por fechas
            GenericoDTO paValidarIngresoDTO = new GenericoDTO();
            paValidarIngresoDTO.setRolusuario(respuestaAutenticacion.getCodigoRol());
            paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);

            PddDTO pddVigente = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                    new ParameterizedTypeReference<PddDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            paValidarIngresoDTO.setIdPlanDesarrollo(pddVigente.getIdPlanDesarrollo());

            String parametro3 = mapper.writeValueAsString(paValidarIngresoDTO);
            GenericoDTO respuestaValidacion = listaGenerico.post(parametro3, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_FECHA_INGRESO_SIN_ENTIDAD,
                    NHSPDDConstantes.TIPO_CORE);

            if (respuestaValidacion.getLstObjectsDTO() != null && !respuestaValidacion.getLstObjectsDTO().isEmpty()) {
                PaAfsPlanificacionDTO planificacionValida = paAfsPlanificacionRest.post(parametro3, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA_SIN_ENTIDAD,
                        NHSPDDConstantes.TIPO_CORE);
                tienePermisoModificarDatos = planificacionValida != null && planificacionValida.getIdPlanificacion() != null;
            }
        }
        model.addAttribute("tienePermisoModificarDatos", tienePermisoModificarDatos);

        return "ip/seguimiento-de-programas/ver-seguimiento-de-programa.html";
    }

    /**
     * Implementación del metodo para obtener meta producto por identificador seguimiento programas
     * @param idMetaProducto        Long que contiene el identificador del meta producto
     * @return objeto pddMetaProductoDTORest con la información correspondiente
     */
    @GetMapping("/obtener-meta-producto-por-id-seguimiento-programas/{id}")
    @ResponseBody
    public PddMetaProductoDTO obtenerMetaProductoPorId(@PathVariable("id") Long idMetaProducto) {
        return pddMetaProductoDTORest.get("/ipplandistrital/obtener_meta_producto_por_id/" + idMetaProducto,
                new ParameterizedTypeReference<PddMetaProductoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener indicadores meta producto por identificador seguimiento programas
     * @param idMetaProducto        Long que contiene el identificador del meta producto
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-indicadores-meta-producto-por-id-seguimiento-programas/{id}")
    @ResponseBody
    public GenericoDTO obtenerIndicadoresMetaProductoPorId(@PathVariable("id") Long idMetaProducto) {
        return listaGenerico.get("/ipplandistrital/obtener_indicadores_meta_producto/" + idMetaProducto,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener avance de entidades seguimiento programas
     * @param idIndMetaProducto     Long que contiene el identificador IndMetaProducto
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-AvanceDeEntidades-seguimiento-programas/{id}")
    @ResponseBody
    public GenericoDTO obtenerAvanceDeEntidades(@PathVariable("id") Long idIndMetaProducto) {
        return listaGenerico.get("/ipplandistrital/obtener_avance_de_entidades/" + idIndMetaProducto,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener avance de entidades seguimiento programas por fecha
     * @param idIndMetaProducto     Long que contiene el identificador IndMetaProducto
     * @param fecha                 String que contiene la información de la fecha
     * @param idPlanificacion       Long que contiene el identificador de la planificación
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-AvanceDeEntidades-seguimiento-programas-por-fecha/{id}/{idPlanificacion}")
    @ResponseBody
    public GenericoDTO obtenerAvanceDeEntidades(
            @PathVariable("id") Long idIndMetaProducto, @PathVariable("idPlanificacion") Long idPlanificacion) {
        return listaGenerico.get("/ipplandistrital/obtener_avance_de_entidades-fecha/" + idIndMetaProducto + "/" + idPlanificacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener seguimiento general de regalias seguimiento programas
     * @param idNivelAtributo       Long que contiene el identificador del nivel bruto
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-seguimiento-general-de-regalias-seguimiento-programas/{id}")
    @ResponseBody
    public GenericoDTO obtenerSeguimientoGeneralDeRegalias(@PathVariable("id") Long idNivelAtributo) {
        return listaGenerico.get("/ipplandistrital/obtener_seguimiento_general_de_regalias/" + idNivelAtributo,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener seguimiento general de regalias seguimiento programas avance
     * @param idProySgr     Long que contiene el identificador correspondiente
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-seguimiento-general-de-regalias-seguimiento-programas-avance/{id}")
    @ResponseBody
    public GenericoDTO obtenerSeguimientoGeneralDeRegaliasAvance(@PathVariable("id") Long idProySgr) {
        return listaGenerico.get("/ipplandistrital/obtener_seguimiento_general_de_regalias_avance/" + idProySgr,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener metas de resultado programas avance
     * @param idMetaResultado       Long que contiene el identificador del meta resultado
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-metas-de-resultado-programas-avance/{id}")
    @ResponseBody
    public GenericoDTO obtenerMetasDeResultado(@PathVariable("id") Long idMetaResultado) {
        return listaGenerico.get("/ipplandistrital/obtener_metas_resultado/" + idMetaResultado,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener indicadores metas de resultado programas avance
     * @param peticion      objeto PddMRIndicadorDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtener-indicadores-metas-de-resultado-programas-avance")
    @ResponseBody
    public GenericoDTO obtenerIndicadoresMetasDeResultado(PddMRIndicadorDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_INDICADORES_META_RESULTADO,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para editar seguimiento indicador meta resultado
     * @param pddMrIndicadorSegDTO      objeto PddMrIndicadorSegDTO
     * @return objeto pddMrIndicadorSegDTORest con la información correspondiente
     */
    @PostMapping("/editar-seguimiento-indicador-meta-resultado")
    @ResponseBody
    public PddMrIndicadorSegDTO editarSeguimientoIndicadorMetaResultado(PddMrIndicadorSegDTO pddMrIndicadorSegDTO) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddMrIndicadorSegDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            pddMrIndicadorSegDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return pddMrIndicadorSegDTORest.post(parametro, new ParameterizedTypeReference<PddMrIndicadorSegDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_SEGUIMIENTO_INDICADOR_META_RESULTADO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para editar avance de entidades
     * @param id        String que contiene el identificador correspondiente
     * @param valor     String que contiene la información del valor
     * @return objeto listaRespuestaGenerica con la información correspondiente
     */
    @GetMapping("/editar-avance-de-entidades/{id}/{valor}")
    @ResponseBody
    public RespuestaDTO editarAvanceDeEntidades(@PathVariable("id") String id, @PathVariable("valor") String valor) {

        PaIndSeguimientoDTO paIndSeguimientoDTO = new PaIndSeguimientoDTO();
        paIndSeguimientoDTO.setIdConcatenados(id);
        paIndSeguimientoDTO.setEstadosConcatenados(valor);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(paIndSeguimientoDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            paIndSeguimientoDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaRespuestaGenerica.post(parametro, new ParameterizedTypeReference<RespuestaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_AVANCE_DE_ENTIDADES, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para guardar pdd proyecto sgr avance seguimiento programas
     * @param pddProyectoSgrAvanceDTO       objeto PddProyectoSgrAvanceDTO
     * @return objeto pddProyectoSgrAvanceDTORest con la información corespondiente
     */
    @PostMapping("/guardar-pdd-proyecto-sgr-avance-seguimiento-programas")
    @ResponseBody
    public PddProyectoSgrAvanceDTO guardarPddProyectoSgrAvance(PddProyectoSgrAvanceDTO pddProyectoSgrAvanceDTO) {

        if (StringUtils.isNotEmpty(pddProyectoSgrAvanceDTO.getAporteString())) {
            String aporteFormat = pddProyectoSgrAvanceDTO.getAporteString().replace(",", ".");
            pddProyectoSgrAvanceDTO.setAporte(new BigDecimal(aporteFormat));
        }
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddProyectoSgrAvanceDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            pddProyectoSgrAvanceDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return pddProyectoSgrAvanceDTORest.post(parametro, new ParameterizedTypeReference<PddProyectoSgrAvanceDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_PROYECTO_SGR_AVANCE,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener pa afs planificacion seguimiento programas
     * @param idPdd     Long que contiene el identificador del pdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-pa-afs-planificacion-seguimiento-programas/{id}")
    @ResponseBody
    public GenericoDTO obtenerPaAfsPlanificacionPorIdPddYIdLsProcesoSeguimientoProgramas(
            @PathVariable("id") Long idPdd) {

        PaAfsPlanificacionDTO paAfsPlanificacionDTO = new PaAfsPlanificacionDTO();
        paAfsPlanificacionDTO.setIdPlanDesarrollo(idPdd);

        ReglaNegocioLsDTO tipoAgregacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PA_AFS_PLANIFICACION_SEGUIMIENTO",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        // Se obtiene el idLsProceso y se setea
        paAfsPlanificacionDTO.setIdLsProceso(tipoAgregacion.getValor());

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(paAfsPlanificacionDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            paAfsPlanificacionDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        final TypeReference<List<PaAfsPlanificacionDTO>> typeReferenceListPaAfsPlanificacionDTO = new TypeReference<List<PaAfsPlanificacionDTO>>() {
        };
        GenericoDTO respuestaGenerico = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PA_AFS_PLANIFICACION_POR_ID_PDD_Y_ID_LS_PROCESO,
                NHSPDDConstantes.TIPO_CORE);
        List<PaAfsPlanificacionDTO> respuesta = mapper.convertValue(respuestaGenerico.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);
        respuesta.sort(Comparator.comparing(PaAfsPlanificacionDTO::getFechaReporteDate, Comparator.reverseOrder()));
        respuestaGenerico.setLstObjectsDTO(new ArrayList<>(respuesta));
        return respuestaGenerico;
    }

    /**
     * Implementación del metodo para guardar pdd metas resultado seg seguimiento programas
     * @param pddMetaResultadoSegDTO        objeto PddMetaResultadoSegDTO
     * @return objeto pddMetaResultadoSegDTORest con la información correspondiente
     */
    @PostMapping("/guardar-pdd-metas-resultado-seg-seguimiento-programas")
    @ResponseBody
    public PddMetaResultadoSegDTO guardarPddMetaResultadoSeg(PddMetaResultadoSegDTO pddMetaResultadoSegDTO) {
        if (StringUtils.isNotEmpty(pddMetaResultadoSegDTO.getAvanceString())) {
            String avanceFormat = pddMetaResultadoSegDTO.getAvanceString().replace(",", ".");
            pddMetaResultadoSegDTO.setAvance(new BigDecimal(avanceFormat));
        }
        if (StringUtils.isNotEmpty(pddMetaResultadoSegDTO.getMagnitudString())) {
            String magnitudFormat = pddMetaResultadoSegDTO.getMagnitudString().replace(",", ".");
            pddMetaResultadoSegDTO.setMagnitud(new BigDecimal(magnitudFormat));
        }
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddMetaResultadoSegDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            pddMetaResultadoSegDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return pddMetaResultadoSegDTORest.post(parametro, new ParameterizedTypeReference<PddMetaResultadoSegDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_METAS_RESULTADO, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para metas producto sin avance todas entidades
     * @param pddMetaResultadoSegDTO        objeto PddMetaResultadoSegDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/metas-producto-sin-avance-todas-entidades")
    @ResponseBody
    public GenericoDTO metasProductoSinAvanceTodasEntidades(PddMetaResultadoSegDTO pddMetaResultadoSegDTO) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddMetaResultadoSegDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            pddMetaResultadoSegDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_METAS_PRODUCTO_SIN_AVANCE_TODAS_ENTIDADES, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para guardar pdd meta producto seg seguimiento programas
     * @param pddMetaProductoSegDTO     objeto PddMetaProductoSegDTO
     * @return objeto pddMetaProductoSegDTORest con la información correspondiente
     */
    @PostMapping("/guardar-pdd-meta-producto-seg-seguimiento-programas")
    @ResponseBody
    public PddMetaProductoSegDTO guardarPddMetaProductoSegSeguimientoProgramas(
            PddMetaProductoSegDTO pddMetaProductoSegDTO) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddMetaProductoSegDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            pddMetaProductoSegDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return pddMetaProductoSegDTORest.post(parametro, new ParameterizedTypeReference<PddMetaProductoSegDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_PRODUCTO_SEG,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener pdd meta producto seg seguimiento programas
     * @param idMetaProducto        Long que contiene el identificador del meta producto
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-pdd-meta-producto-seg-seguimiento-programas/{id}")
    @ResponseBody
    public GenericoDTO obtenerPddMetaProductoSegSeguimientoProgramas(@PathVariable("id") Long idMetaProducto) {
        return listaGenerico.get(
                "/ipplandistrital/obtener_todos_pdd_meta_producto_seg_por_id_meta_producto/" + idMetaProducto,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener pdd mr indicador seg por identificador ind mr seguimiento programas
     * @param idIndMr       Long que contiene el identificador IndMr
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-pdd-mr-indicador-seg-por-id-ind-mr-seguimiento-programas/{id}")
    @ResponseBody
    public GenericoDTO obtenerTodosPddMrIndicadorSegPorIdIndMrSeguimientoProgramas(@PathVariable("id") Long idIndMr) {
        return listaGenerico.get("/ipplandistrital/obtener_todos_pdd_mr_indicador_seg_por_id_ind_mr/" + idIndMr,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener pdd nivel atributo por identificador seguimiento programas
     * @param idAtributo        Long que contiene el identificador del atributo
     * @return objeto pddNivelAtributoDTORest con la información correspondiente
     */
    @GetMapping("/obtener-pdd-nivel-atributo-por-id-seguimiento-programas/{id}")
    @ResponseBody
    public PddNivelAtributoDTO obtenerPddNivelAtributoPorId(@PathVariable("id") Long idAtributo) {
        return pddNivelAtributoDTORest.get("/ipplandistrital/obtener_pdd_nivel_atributo_por_id/" + idAtributo,
                new ParameterizedTypeReference<PddNivelAtributoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener estructura pdd meta resultado
     * @param idMetaResultado       Long que contiene el identificador del meta resultado
     * @return objeto pddMetaResultadoDTORest con la información correspondiente
     */
    @GetMapping("/obtener-estructura-pdd-meta-resultado/{id}")
    @ResponseBody
    public PddMetaResultadoDTO obtenerEstructuraPddMetaResultado(@PathVariable("id") Long idMetaResultado) {
        return pddMetaResultadoDTORest.get("/ipplandistrital/obtener_estructura_pdd_meta_resultado/" + idMetaResultado,
                new ParameterizedTypeReference<PddMetaResultadoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener estructura pdd meta producto
     * @param idMetaProducto        Long que contiene el identificador del meta producto
     * @return objeto pddMetaProductoDTORest con la información correspondiente
     */
    @GetMapping("/obtener-estructura-pdd-meta-producto/{id}")
    @ResponseBody
    public PddMetaProductoDTO obtenerEstructuraPddMetaProducto(@PathVariable("id") Long idMetaProducto) {
        return pddMetaProductoDTORest.get("/ipplandistrital/obtener_estructura_pdd_meta_producto/" + idMetaProducto,
                new ParameterizedTypeReference<PddMetaProductoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos pa ind seguimiento por id ind meta y planificacion
     * @param idIndMeta             Long que contiene el identificador del IndMeta
     * @param idPlanificacion       Long que contiene el identificador de la planificación
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-todos-pa-ind-seguimiento-por-id-ind-meta-y-planificacion/{idIndMeta}/{idPlanificacion}")
    @ResponseBody
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdMetaProducto(@PathVariable("idIndMeta") Long idIndMeta,
                                                                     @PathVariable("idPlanificacion") Long idPlanificacion) {
        return listaGenerico.get(
                "/ipplandistrital/obtener_todos_pa_ind_seguimiento_por_id_ind_meta_planificacion/" + idIndMeta + "/" + idPlanificacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos pdd meta producto por identificador pdd ruta nivel
     * @param idPlanDesarrollo      Long que contiene el identificador del plan de desarrollo
     * @param esGerencia            Boolean que define si es gerencia
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-todos-pdd-meta-producto-por-id-pdd-ruta-nivel/{id}/{esGerencia}")
    @ResponseBody
    public GenericoDTO obtenerTodosPddMetaProductoPorIdPddRutaNivel(@PathVariable("id") Long idPlanDesarrollo,
                                                                    @PathVariable("esGerencia") boolean esGerencia,
                                                                    @ModelAttribute("usuarioSesion") String usuarioSesion) {
        listaGenerico.agregarUsuario(usuarioSesion);
        return listaGenerico.get(
                "/ipplandistrital/obtener_todos_pdd_meta_producto_por_id_pdd_ruta_nivel/" + idPlanDesarrollo + "/" + esGerencia,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar meta resultado seguimiento programas
     * @param idAtributo        Long que contiene el identificador del atributo
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/consultarMetaResultado-seguimiento-programas/{idAtributo}")
    @ResponseBody
    public GenericoDTO consultaMetaResultado(@PathVariable("idAtributo") Long idAtributo) {
        PddMetaResultadoDTO meta = new PddMetaResultadoDTO();
        GenericoDTO res;
        meta.setIdProyEstrategico(idAtributo);
        meta.setPagina(0);
        meta.setTamanioPagina(Integer.MAX_VALUE);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(meta);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, meta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_META_RESULTADO_POR_PROYECTO,
                NHSPDDConstantes.TIPO_CORE);

        return res;
    }

    /**
     * Implementación del metodo para consultar meta productos seguimiento programas
     * @param idMeta        Long que contiene el identificador del meta
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/consultarMetaProductos-seguimiento-programas/{idMetaResultado}")
    @ResponseBody
    public GenericoDTO consultarMetaProductos(@PathVariable("idMetaResultado") Long idMeta) {
        PddMetaProductoDTO producto = new PddMetaProductoDTO();
        GenericoDTO res;
        producto.setIdMetaResultado(idMeta);
        producto.setEsFormulacion(0L);
        producto.setEsPdl(0L);
        producto.setPagina(0);
        producto.setTamanioPagina(Integer.MAX_VALUE);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(producto);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, producto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_POR_MR,
                NHSPDDConstantes.TIPO_CORE);

        return res;
    }

    /**
     * Implementación del metodo para validar programa seguimiento programa
     * @param idAtributo        Long que contiene el identificador del atributo
     * @param idPdd             Long que contiene el identificador del pdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/validar-programa-seguimiento-programa/{id}/{idPdd}")
    @ResponseBody
    public GenericoDTO validarProgramaSeguimientoPrograma(@PathVariable("id") Long idAtributo,
                                                          @PathVariable("idPdd") Long idPdd) {
        PddNivelAtributoDTO lista = new PddNivelAtributoDTO();
        lista.setIdAtributo(idAtributo);
        lista.setIdPlanDesarrollo(idPdd);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(lista);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, lista.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_VALIDAR_PROGRAMA_SEGUIMIENTO_PROGRAMA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para validar meta producto consolidacion seguimiento programa
     * @param idAtributo        Long que contiene el identificador del atributo
     * @param idPdd             Long que contiene el identificador del pdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/validar-meta-producto-consolidacion-seguimiento-programa/{id}/{idPdd}")
    @ResponseBody
    public GenericoDTO validarMetaProductoConsolidacionSeguimientoPrograma(@PathVariable("id") Long idAtributo,
                                                                           @PathVariable("idPdd") Long idPdd) {

        PddNivelAtributoDTO lista = new PddNivelAtributoDTO();
        lista.setIdAtributo(idAtributo);
        lista.setIdPlanDesarrollo(idPdd);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(lista);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, lista.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_VALIDAR_META_PRODUCTO_CONSOLIDACION_SEGUIMIENTO_PROGRAMA,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para validar mp consolidacion por campo seguimiento programa
     * @param idMetaProducto        Long que contiene el identificador del meta producto
     * @param idPdd                 Long que contiene el identificador del pdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/validar-mp-consolidacion-campo-seguimiento-programa/{idMetaProducto}/{idPdd}")
    @ResponseBody
    public GenericoDTO validarMPConsolidacionPorCampoSeguimientoPrograma(@PathVariable("idMetaProducto") Long idMetaProducto,
                                                                         @PathVariable("idPdd") Long idPdd) {

        PddMetaProductoDTO lista = new PddMetaProductoDTO();
        lista.setIdMetaProducto(idMetaProducto);
        lista.setIdPlanDesarrollo(idPdd);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(lista);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, lista.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_VALIDAR_META_PRODUCTO_CONSOLIDACION_CAMPO_SEGUIMIENTO_PROGRAMA,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para validar meta producto entidades seguimiento programa
     * @param idAtributo        Long que contiene el identificador del atributo
     * @param idPdd             Long que contiene el identificador del pdd
     * @return objeto validarMetaProductoSinAvanceEntidadesSeguimientoPrograma con la información correspondiente
     */
    @GetMapping("/validar-meta-producto-entidades-seguimiento-programa/{id}/{idPdd}")
    @ResponseBody
    public GenericoDTO validarMetaProductoEntidadesSeguimientoPrograma(@PathVariable("id") Long idAtributo,
                                                                       @PathVariable("idPdd") Long idPdd) {
        return validarMetaProductoSinAvanceEntidadesSeguimientoPrograma(idAtributo, idPdd);
    }

    /**
     * Implementación del metodo para validar meta producto sin avance entidades seguimiento programa
     * @param idAtributo        Long que contiene el identificador del atributo
     * @param idPdd             Long que contiene el identificador del pdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/validar-mp-sin-avance-entidades-seguimiento-programa/{idPrograma}/{idPdd}")
    @ResponseBody
    public GenericoDTO validarMetaProductoSinAvanceEntidadesSeguimientoPrograma(
            @PathVariable("idPrograma") Long idAtributo, @PathVariable("idPdd") Long idPdd) {
        PddNivelAtributoDTO lista = new PddNivelAtributoDTO();
        lista.setIdAtributo(idAtributo);
        lista.setIdPlanDesarrollo(idPdd);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(lista);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, lista.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_VALIDAR_META_PRODUCTO_ENTIDADES_SEGUIMIENTO_PROGRAMA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para notificar estado devuelto
     * @param buzonNotificacionesDTO        objeto BuzonNotificacionesDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/notificar-estado-devuelto")
    @ResponseBody
    public GenericoDTO notificarEstadoDevuelto(BuzonNotificacionesDTO buzonNotificacionesDTO) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(buzonNotificacionesDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, buzonNotificacionesDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_NOTIFICAR_ESTADO_DEVUELTO_SEGUIMIENTO_PROGRAMA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar seguimiento programas
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/seguimientoprogramascleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
