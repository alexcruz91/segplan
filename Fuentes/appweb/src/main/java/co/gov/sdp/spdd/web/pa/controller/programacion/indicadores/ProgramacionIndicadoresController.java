package co.gov.sdp.spdd.web.pa.controller.programacion.indicadores;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorAnualizaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.periodos.seguimiento.PeriodosSeguimientoController;
import co.gov.sdp.spdd.web.ip.controller.componentes.estructura.pdd.ComponentesController;
import co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl.JustificacionesController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.EntidadesPAUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import co.gov.sdp.spdd.web.util.PermisosUsuarioUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para programacion indicadores
 * @author Nicolas Zuluaga
 * @version 1.0 29/09/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ProgramacionIndicadoresController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private MetodosRest<RespuestaDTO> respuestaDTO;

    @Autowired
    private MetodosRest<EntidadDTO> restEntidadDTO;

    @Autowired
    private MetodosRest<PddMrPdlDTO> restPddMrPdlDTO;

    @Autowired
    private MetodosRest<PdlDTO> restPdlDTO;

    @Autowired
    MetodosRest<PaIndicadorAnualizaDTO> restPaIndicadorAnualiza;

    @Autowired
    MetodosRest<PaIndicadorDTO> restPaIndicador;

    @Autowired
    MetodosRest<PddMetaProductoDTO> restPddMetaProductoDTO;

    @Autowired
    MetodosRest<PddMetaResultadoDTO> restPddMetaResultadoDTO;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionRest;

    @Autowired
    private MetodosRest<PaAfsPlanAperturaDTO> paAfsPlanAperturaMetodosRest;

    @Value("${ROL_AFS}")
    private String rolAfs;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesionalSDP;

    @Value("${CODIGO_INTERNO}")
    private String codigoInterno;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private PermisosUsuarioUtil permisosUsuarioUtil;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    /**
     * Implementación del metodo para programacion de indicadores
     * @param model                         modelo necesario para la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/programacion-indicadores")
    public String programacionIndicadores(Model model, @ModelAttribute("usuarioSesion") String usuarioSesion,
                                          @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                          @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                          @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                          @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion,
                                          @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle, HttpServletRequest request,
                                          RedirectAttributes redirectAttributes) {
        listaGenerico.agregarToken(tokenSesionSeguridad);
        model.addAttribute("fechaActualSistema", new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {
                PddDTO pdd = new PddDTO();
                String parametro = "";
                try {
                    parametro = mapper.writeValueAsString(pdd);
                } catch (JsonProcessingException e) {
                    e.printStackTrace();
                }

                GenericoDTO allPDD = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_PA, NHSPDDConstantes.TIPO_CORE);

                UsuarioEntidadDTO usuario = new UsuarioEntidadDTO();
                usuario.setCodigoUsuarioBusqueda(usuarioSesion);
                try {
                    parametro = mapper.writeValueAsString(usuario);
                } catch (JsonProcessingException e) {
                    e.printStackTrace();
                }
                GenericoDTO listaEntidades = listaGenerico.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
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
                model.addAttribute("pddEstadoVigente", pddEstadoVigente.getValor());

                List<UsuarioEntidadDTO> listUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
                model.addAttribute("entidades", listUsuarioEntidadDTO);
                model.addAttribute("allPdds", allPDD.getLstObjectsDTO());
                ReglaNegocioLsDTO tipologiaSuma = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "MP_ENT_ANUAL_SUMA",
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("tipologiaSuma", tipologiaSuma.getValor());
                ReglaNegocioLsDTO tipologiaCreciente = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "MP_ENT_ANUAL_CRECI",
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("tipologiaCreciente", tipologiaCreciente.getValor());
                ReglaNegocioLsDTO tipologiaDecreciente = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "MP_ENT_ANUAL_DECRE",
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("tipologiaDecreciente", tipologiaDecreciente.getValor());
                ReglaNegocioLsDTO tipologiaConstante = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "MP_ENT_ANUAL_CONST",
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("tipologiaConstante", tipologiaConstante.getValor());
                GenericoDTO tipoDeAnualizacion = listaGenerico.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPO_ANUALIZACION,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("tipoDeAnualizacion", tipoDeAnualizacion.getLstObjectsDTO());
                GenericoDTO tipoDeAgregacion = listaGenerico.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_AGREGACION,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("tipoDeAgregacion", tipoDeAgregacion.getLstObjectsDTO());
                GenericoDTO estadosIndicadorPA = listaGenerico.get(
                        "/administracion_lista_simple/obtener_argumento/estadosIndicadorPA",
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                model.addAttribute("estadosIndicadorPA", estadosIndicadorPA.getLstObjectsDTO());
                EntidadDTO enti;
                boolean esAdmin = false;
                for (RolDetalle rolDetalle2 : rolDetalle) {
                    if (rolDetalle2.getAuthority().contains(rolAfs)) {
                        esAdmin = true;
                    }
                }
                model.addAttribute("esAdmin", esAdmin);
                boolean esAFS = false;
                boolean esProfesionalSdp = false;
                for (RolDetalle rolDetalle2 : rolDetalle) {
                    if (rolDetalle2.getAuthority().contains(rolAfs)) {
                        esAFS = true;
                    } else if (rolDetalle2.getAuthority().contains(rolProfesionalSDP)) {
                        esProfesionalSdp = true;
                    }
                }
                model.addAttribute("esAFS", esAFS);
                model.addAttribute("esProfesionalSDP", esProfesionalSdp);

                ReglaNegocioLsDTO clasificacionAL = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
                    enti = restEntidadDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codigoInterno,
                            new ParameterizedTypeReference<EntidadDTO>() {
                            }, NHSPDDConstantes.TIPO_CORE);
                } else {
                    enti = restEntidadDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                            new ParameterizedTypeReference<EntidadDTO>() {
                            }, NHSPDDConstantes.TIPO_CORE);
                }
                if (enti.getIdLsClasificacion().equals(clasificacionAL.getValor())) {

                    PdlDTO pdl = restPdlDTO.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL_VIGENTE + enti.getCodigoEntidad(),
                            new ParameterizedTypeReference<PdlDTO>() {
                            }, NHSPDDConstantes.TIPO_CORE);
                    model.addAttribute("pdl", pdl);

                    return "pa/programacion/programacion-indicadores/programacion-indicadoresAL.html";
                }

                return "pa/programacion/programacion-indicadores/programacion-indicadores.html";
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;

    }

    /**
     * Implementación del metodo para listar indicadores pa programacion
     * @param draw                  int que sirve para ejecutar la consulta
     * @param start                 int que indica el numero de registro donde va a retornar la consulta
     * @param length                int cantidad de registos a retornar
     * @param req                   peticion http del cliente
     * @param idMetaProducto        Long que contiene el identificador meta producto
     * @return una respuesta HTTP con la informacion de la lista de indicadores
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaPaProgramacionIndicadoresByPage/{idMetaProducto}")
    public ResponseEntity listarIndicadoresPaProgramacion(@RequestParam("draw") int draw,
                                                          @RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req,
                                                          @PathVariable("idMetaProducto") Long idMetaProducto) {

        PddMpIndicadorDTO pddMpIndicadorDTO = new PddMpIndicadorDTO();
        pddMpIndicadorDTO.setIdMetaProducto(idMetaProducto);

        String sSearch0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String sSearch1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String sSearch2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String sSearch3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String sSearch4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String sSearch5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        // ---------------------------------------------------------------
        if (!"".equals(sSearch0) && sSearch0.matches("\\d*")) {
            pddMpIndicadorDTO.setIdMetaProdIndFiltro(sSearch0);
        } else {
            pddMpIndicadorDTO.setIdMetaProdIndFiltro(null);
        }
        // ---------------------------------------------------------------
        if (sSearch1.equals("")) {
            pddMpIndicadorDTO.setNombreIndicador(null);
        } else {
            pddMpIndicadorDTO.setNombreIndicador(sSearch1);
        }
        // ---------------------------------------------------------------
        if (sSearch2.equals("")) {
            pddMpIndicadorDTO.setStringLsAgregacionMpIndicaro(null);
        } else {
            pddMpIndicadorDTO.setStringLsAgregacionMpIndicaro(sSearch2);
        }
        // ---------------------------------------------------------------
        if (!sSearch3.equals("")) {
            pddMpIndicadorDTO.setMagnitudString(sSearch3.replace(',', '.'));
        }
        // ---------------------------------------------------------------
        if (sSearch4.equals("")) {
            pddMpIndicadorDTO.setStringTipoAnualizacionMetaProducto(null);
        } else {
            pddMpIndicadorDTO.setStringTipoAnualizacionMetaProducto(sSearch4);
        }
        // ---------------------------------------------------------------
        if (sSearch5.equals("")) {
            pddMpIndicadorDTO.setNombreEstado(sSearch5);
        }
        // ---------------------------------------------------------------
        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            pddMpIndicadorDTO.setTamanioPagina(Integer.MAX_VALUE);
            pddMpIndicadorDTO.setPagina(0);
        } else {
            pddMpIndicadorDTO.setTamanioPagina(length);
            pddMpIndicadorDTO.setPagina(pageNo - 1);
        }

        pddMpIndicadorDTO.setColumnaOrdenar(name);
        pddMpIndicadorDTO.setTipoOrden(sortDir);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddMpIndicadorDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_MP_INDICADOR, NHSPDDConstantes.TIPO_CORE);

        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<PddMpIndicadorDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<PddMpIndicadorDTO> dataTable = new DataTable<>();

        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para consultar niveles plan de desarrollo
     * @param idPdd     Long que contiene el identificador de pdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarNivelesPddPa/{idPdd}")
    @ResponseBody
    public GenericoDTO consultarNivelesPlanDesarrollo(@PathVariable("idPdd") Long idPdd) {
        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_TODOS_PDD_NIVEL + idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener indicador pdd
     * @param peticion                      objeto PaIndicadorDTO
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @return objeto res con la información correspondiente
     */
    @PostMapping("/consultar_mp_indicador")
    @ResponseBody
    public GenericoDTO obtenerIndicadorPDD(PaIndicadorDTO peticion,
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
        paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
        paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());
        paValidarIngresoDTO.setCodigoEntidadFiltroPlanificacionValida(peticion.getCodigoEntidad());
        paValidarIngresoDTO.setVigenciaPlanificacionAnterior(peticion.getVigencia());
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
        Long idPlanAperturaAnterior = null;

        PaAfsPlanificacionDTO planificacionValida = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                NHSPDDConstantes.TIPO_CORE);
        if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
            peticion.setIdPlanAperturaAnterior(0L);
        } else {
            PaAfsPlanAperturaDTO planAperturaAnterior = paAfsPlanAperturaMetodosRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_ANTERIOR,
                    NHSPDDConstantes.TIPO_CORE);
            if (planAperturaAnterior != null && planAperturaAnterior.getIdApertura() != null) {
                idPlanAperturaAnterior = planAperturaAnterior.getIdApertura();
                peticion.setIdPlanAperturaAnterior(idPlanAperturaAnterior);
            } else {
                idPlanAperturaAnterior = -1L;
                peticion.setIdPlanAperturaAnterior(-1L);
            }
        }
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionIndicadoresController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_INDICADOR_POR_ID_PDD_VIGENCIA_Y_CODIGO_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
        List<String> codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesModificarDatosPorUsuario(usuarioSesion);
        if (codigoEntidadModificarDatos == null || codigoEntidadModificarDatos.isEmpty()) {
            res.setTienePermisosModificarDatosEntidad(false);
        } else res.setTienePermisosModificarDatosEntidad(codigoEntidadModificarDatos.contains(peticion.getCodigoEntidad()));

        if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
            res.setTieneGestionCrudHabilitada(permisosUsuarioUtil.validarTienePlanificacionGestionInformacionHabilitada(planificacionValida, peticion.getCodigoEntidad()));
        }

        res.setIdPlanAperturaAnterior(idPlanAperturaAnterior);

        return res;
    }

    /**
     * Implementación del metodo para obtener ejes pilares pdd
     * @param idPdd     Long que contiene el identificador de pdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerEjesPilaresPdd/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerEjesPilaresPdd(@PathVariable("idPdd") Long idPdd) {

        GenericoDTO numNiveles = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_TODOS_PDD_NIVEL + idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        PddNivelAtributoDTO pddNivel = new PddNivelAtributoDTO();

        TypeReference<PddNivelDTO> type = new TypeReference<PddNivelDTO>() {
        };
        PddNivelDTO list = mapper.convertValue(numNiveles.getLstObjectsDTO().get(0), type);

        pddNivel.setIdPddNivel(list.getIdPddNivel());
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddNivel);
        } catch (JsonProcessingException e) {

            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pddNivel.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);

        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_POR_ID_NIVEL,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para guardar indicador anualiza
     * @param peticion          objeto PaIndicadorAnualizaDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/guardar_indicador_anualiza")
    @ResponseBody
    public GenericoDTO guardarPaIndicadorAnualiza(PaIndicadorAnualizaDTO peticion,
                                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            peticion.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionIndicadoresController.class);
        }
        listaGenerico.agregarUsuario(usuarioSesion);
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_GUARDAR_PA_INDICADOR_ANUALIZA, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos pa indicador anualiza por identificador pa indicador
     * @param idPaIndicador                 Long que contiene el identificador de pa indicador
     * @param idPlanAperturaAnterior        Long que contiene el identificador del plan de apertura anterior
     * @param esReprogramacion              Boolean que dice si es reprogramación
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_todos_pa_indicador_anualiza_por_id_pa_indicador/{id}/{idPlanAperturaAnterior}/{esReprogramacion}")
    @ResponseBody
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(
            @PathVariable("id") Long idPaIndicador, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior,
            @PathVariable("esReprogramacion") Boolean esReprogramacion) {
        return listaGenerico.get(
                "/paprogramacion/obtener_todos_pa_indicador_anualiza_por_id_pa_indicador/" + idPaIndicador + "/" + idPlanAperturaAnterior + "/" + esReprogramacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar todos pa indicador anualiza por identificador pa indicador
     * @param idPaIndicador         Long que contiene el identificador de pa indicador
     * @param idPlanDesarrollo      Long que contiene el identificador del plan de desarrollo
     * @param coidogEntidad         String que contiene el código de entidad
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPaIndicadorAnualiza con la información correspondiente
     */
    @GetMapping("/eliminar_todos_pa_indicador_anualiza_por_id_pa_indicador/{id}/{idPlanDesarrollo}/{codEntidad}")
    @ResponseBody
    public PaIndicadorAnualizaDTO eliminarPaIndicadorAnualizaPorIdPaIndicador(@PathVariable("id") Long idPaIndicador, @PathVariable("idPlanDesarrollo") Long idPlanDesarrollo,
                                                                              @PathVariable("codEntidad") String coidogEntidad, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        restPaIndicadorAnualiza.agregarUsuario(usuarioSesion);
        return restPaIndicadorAnualiza.delete(
                "/paprogramacion/eliminar_todos_pa_indicador_anualiza_por_id_pa_indicador/" + idPaIndicador + "/" + idPlanDesarrollo + "/" + coidogEntidad,
                new ParameterizedTypeReference<PaIndicadorAnualizaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener pa indicador por id pa indicador
     * @param idPaIndicador     Long que contiene el identificador de pa indicador
     * @return objeto restPaIndicador con la información correspondiente
     */
    @GetMapping("/obtener_pa_indicador_por_id_pa_indicador/{id}")
    @ResponseBody
    public PaIndicadorDTO obtenerPaIndicadorPorId(@PathVariable("id") Long idPaIndicador) {
        return restPaIndicador.get("/programacion/obtener_pa_indicador_por_id/" + idPaIndicador,
                new ParameterizedTypeReference<PaIndicadorDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para copiar todos pdd mp indicador entidad to pa indicador
     * @param peticion                      objeto PaIndicadorDTO
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @return objeto res con la información correspondiente
     */
    @PostMapping("/copiar_todos_pdd_mp_indicador_entidad_to_pa_indicador")
    @ResponseBody
    public RespuestaDTO copiarTodosPddMpIndicadorEntidadToPaIndicador(
            PaIndicadorDTO peticion, @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion) {
        peticion.setCodigoUsuario(usuarioSesion);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionIndicadoresController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_COPIAR_MPINDICADORENTIDAD_TO_PAINDICADOR,
                NHSPDDConstantes.TIPO_CORE);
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
        paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
        paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());
        paValidarIngresoDTO.setCodigoEntidadFiltroPlanificacionValida(peticion.getCodigoEntidad());
        paValidarIngresoDTO.setVigenciaPlanificacionAnterior(peticion.getVigencia());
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
        Long idPlanAperturaAnterior = null;

        PaAfsPlanificacionDTO planificacionValida = paAfsPlanificacionRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA,
                NHSPDDConstantes.TIPO_CORE);
        if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
            peticion.setIdPlanAperturaAnterior(0L);
        } else {
            PaAfsPlanAperturaDTO planAperturaAnterior = paAfsPlanAperturaMetodosRest.post(parametro2, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_ANTERIOR,
                    NHSPDDConstantes.TIPO_CORE);
            if (planAperturaAnterior != null && planAperturaAnterior.getIdApertura() != null) {
                idPlanAperturaAnterior = planAperturaAnterior.getIdApertura();
                peticion.setIdPlanAperturaAnterior(idPlanAperturaAnterior);
            } else {
                idPlanAperturaAnterior = -1L;
                peticion.setIdPlanAperturaAnterior(-1L);
            }
        }
        try {
            mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionIndicadoresController.class);
        }
        List<String> codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesModificarDatosPorUsuario(usuarioSesion);
        if (codigoEntidadModificarDatos == null || codigoEntidadModificarDatos.isEmpty()) {
            res.setTienePermisosModificarDatosEntidad(false);
        } else res.setTienePermisosModificarDatosEntidad(codigoEntidadModificarDatos.contains(peticion.getCodigoEntidad()));

        if (planificacionValida != null && planificacionValida.getIdPlanificacion() != null) {
            res.setTieneGestionCrudHabilitada(permisosUsuarioUtil.validarTienePlanificacionGestionInformacionHabilitada(planificacionValida, peticion.getCodigoEntidad()));
        }

        res.setIdPlanAperturaAnterior(idPlanAperturaAnterior);
        return res;
    }

    /**
     * Implementación del metodo para modificar pa indicador
     * @param peticion          objeto PaIndicadorDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPaIndicador con la información correspondiente
     */
    @PostMapping("/modificar_pa_indicador")
    @ResponseBody
    public PaIndicadorDTO modificarPaIndicador(PaIndicadorDTO peticion,
                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        restPaIndicador.agregarUsuario(usuarioSesion);
        return restPaIndicador.post(parametro, new ParameterizedTypeReference<PaIndicadorDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_PA_INDICADOR, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener meta producto por identificador pa indicador
     * @param idMetaProducto        Long que contiene el identificador del meta producto
     * @return objeto restPddMetaProductoDTO con la información correspondiente
     */
    @GetMapping("/obtener_meta_producto_por_id_pa_indicador/{id}")
    @ResponseBody
    public PddMetaProductoDTO obtenerMetaProductoPorId(@PathVariable("id") Long idMetaProducto) {
        return restPddMetaProductoDTO.get("/ipplandistrital/obtener_meta_producto_por_id/" + idMetaProducto,
                new ParameterizedTypeReference<PddMetaProductoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener meta resultado por identificador pa indicador
     * @param idMetaResultado       Long que contiene el identificador de meta resultado
     * @return objeto restPddMetaResultadoDTO con la información correspondiente
     */
    @GetMapping("/obtener_meta_resultado_por_id_pa_indicador/{id}")
    @ResponseBody
    public PddMetaResultadoDTO obtenerMetaResultadoPorId(@PathVariable("id") Long idMetaResultado) {
        return restPddMetaResultadoDTO.get("/ipformulacion/consultar_meta_resultado_por_id/" + idMetaResultado,
                new ParameterizedTypeReference<PddMetaResultadoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener estructura por identificador pa indicador
     * @param idProyEstrategico     Long que contiene el identificador del proyecto estrategico
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_estructura_por_id_pa_indicador/{id}")
    @ResponseBody
    public GenericoDTO obtenerEstructuraPorId(@PathVariable("id") Long idProyEstrategico) {
        return listaGenerico.get(
                "/ipplandistrital/obtener_estructura_de_plandesarrollo_por_idproyectoestrategico/" + idProyEstrategico,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener meta resultado pdl por identificador pa indicador
     * @param idMetaResultadoPDL        Long que contiene el identificador de meta resultado pdl
     * @return objeto restPddMrPdlDTO con la información correspondiente
     */
    @GetMapping("/obtener_meta_resultado_pdl_por_id_pa_indicador/{id}")
    @ResponseBody
    public PddMrPdlDTO obtenerMetaResultadoPDLPorId(@PathVariable("id") Long idMetaResultadoPDL) {
        return restPddMrPdlDTO.get("/ipplandistrital/obtener_pddmr_para_pdl_por_id/" + idMetaResultadoPDL,
                new ParameterizedTypeReference<PddMrPdlDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener estructura pdl por identificador pa indicador
     * @param idProyEstrategicoLocal        Long que contiene el identificador del proyecto estrategico local
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_estructura_pdl_por_id_pa_indicador/{id}")
    @ResponseBody
    public GenericoDTO obtenerEstructuraPDLPorId(@PathVariable("id") Long idProyEstrategicoLocal) {
        return listaGenerico
                .get("/ipplandistrital/obtener_estructura_de_plandesarrollolocal_por_idproyectoestrategicolocal/"
                        + idProyEstrategicoLocal, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar todos pa indicador filtrados por campos
     * @param draw                          int que sirve para ejecutar la consulta
     * @param start                         int que indica el numero de registro donde va a retornar la consulta
     * @param length                        int cantidad de registos a retornar
     * @param req                           peticion http del cliente
     * @param idplanlocal                   Long que contiene el identificador del plan local
     * @param vigencia                      Long que contiene la información de la vigencia
     * @param entidad                       String que contiene la información de la entidad
     * @param idPlanAperturaAnterior        Long que contiene el identificador del plan de apertura anterior
     * @return una respuesta HTTP con la informacion de la lista obtenida
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/consultar_todos_pa_indicador_filtrados_por_campos/{id}/{id2}/{id3}/{idPlanAperturaAnterior}")
    public ResponseEntity consultarTodosPaIndicadorFiltradosPorCampos(
            @RequestParam("draw") int draw, @RequestParam("start") int start,
            @RequestParam("length") int length, HttpServletRequest req,
            @PathVariable("id") Long idplanlocal, @PathVariable("id2") Long vigencia,
            @PathVariable("id3") String entidad, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {

        PaIndicadorDTO peticion = new PaIndicadorDTO();

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (search0.equals("")) {
            peticion.setIdMetaProdInd(null);
        } else {
            try {
                peticion.setIdMetaProdInd(Long.valueOf(search0));
            } catch (Exception e) {
                peticion.setIdMetaProdInd(Long.MIN_VALUE);
            }
        }
        if (search1.equals("")) {
            peticion.setNombreIndicador(null);
        } else {
            peticion.setNombreIndicador(search1);
        }
        if (search2.equals("")) {
            peticion.setIdLsTipoAgregacionMpIndicador(null);
        } else {
            peticion.setIdLsTipoAgregacionMpIndicador(Long.valueOf(search2));
        }

        if (!"".equals(search3)) {
            peticion.setMagnitudString(search3);
        }

        if (search4.equals("")) {
            peticion.setIdLsTipoAnualiza(null);
        } else {
            peticion.setIdLsTipoAnualiza(Long.valueOf(search4));
        }
        if (search5.equals("")) {
            peticion.setIdLsEstadoPa(null);
        } else {
            peticion.setIdLsEstadoPa(Long.valueOf(search5));
        }

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            peticion.setTamanioPagina(Integer.MAX_VALUE);
            peticion.setPagina(pageNo - 1);
        } else {
            peticion.setTamanioPagina(length);
            peticion.setPagina(pageNo - 1);
        }

        peticion.setColumnaOrdenar(name);
        peticion.setTipoOrden(sortDir);

        peticion.setIdPlanLocal(idplanlocal);
        peticion.setVigencia(vigencia);
        peticion.setCodigoEntidad(entidad);

        peticion.setIdPlanAperturaAnterior(idPlanAperturaAnterior);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, PeriodosSeguimientoController.class);
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_PAINDICADOR_FILTRADOS_POR_CAMPOS,
                NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<PaIndicadorDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<PaIndicadorDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);
    }

    /**
     * Implementación del metodo para consultar anualizacion al
     * @param peticion      objeto PaIndicadorDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/consultarAnualizacionAl")
    @ResponseBody
    public GenericoDTO consultarAnualizacionesAl(PaIndicadorDTO peticion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_SUMATORIA_DE_MAGNITUDES_DE_INDICADOR_AL_POR_IDPAINDICADOR,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar programacion indicadores
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/programacionindicadorescontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
