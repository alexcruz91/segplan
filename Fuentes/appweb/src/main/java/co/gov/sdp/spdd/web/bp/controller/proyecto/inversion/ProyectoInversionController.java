
package co.gov.sdp.spdd.web.bp.controller.proyecto.inversion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMRIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotObraEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.componentes.estructura.pdd.ComponentesController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.EntidadesPAUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import co.gov.sdp.spdd.web.util.PermisosUsuarioUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang.BooleanUtils;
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
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * Clase que permite controlar las peticiones que se necesiten para los proyectos de inversion
 *
 * @author eleal@sumset.com
 * @version 1.0 28/05/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class ProyectoInversionController {

    @Value("${ROL_AFS}")
    private String rolAdminAfs;

    @Value("${ROL_OPERADOR}")
    private String rolOperador;

    @Value("${ROL_JEFE}")
    private String rolJefePlan;

    @Value("${CODIGO_INTERNO}")
    private String codInterno;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Value("${ROL_AFS}")
    private String rolAdmin;

    @Value("${ROL_JEFE}")
    private String rolJefe;

    @Value("${ROL_CERTIFICADOR_POT}")
    private String rolCertificadorPot;

    public static final String TIPO_CONSULTA = "tipoConsulta";
    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private MetodosRest<BpProyectoInversionDTO> listaProyecto;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private MetodosRest<PdlDTO> pdlRest;

    @Autowired
    private MetodosRest<RespuestaDTO> respuestaRest;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    private PermisosUsuarioUtil permisosUsuarioUtil;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    private static final String CONST_COD_ENTIDAD_MOD_DATOS = "codigoEntidadModificarDatos";
    private static final String CONST_PROYECTO = "proyecto";
    private static final String CONST_SECCION_PRM = "aplicaSeccionPmr";
    private static final String CONST_PDD_VIGENTE = "pddVigente";
    private static final String CONST_LIST_TIPO_PROYECYO = "listTipoProyecto";
    private static final String CONST_LIST_LINEA_LOCAL = "listLineaLocal";
    private static final String CONST_LIST_ETAPA_PROYECTO = "listEtapaProyecto";

    /**
     * Implementación del metodo para consultar proyecto entidad por identificación
     *
     * @param parametro              String que representa el identificador correspondiente
     * @param tokenSesionSeguridad   String que contiene el token de Sesion para la Seguridad de la consulta
     * @param request                Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param respuestaAutenticacion objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param rolDetalle             lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param model                  modelo necesario para la consulta
     * @param redirectAttributes     objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que contenta NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/consultar-proyecto-entidad/{id}")
    public String consultarProyecto(@PathVariable("id") String parametro,
                                    @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad, HttpServletRequest request,
                                    @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                    @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle, Model model,
                                    RedirectAttributes redirectAttributes) {

        listaGenerico.getHeaders().add(NHSPDDConstantes.HEADER_AUTHORIZATION, NHSPDDConstantes.TOKEN_PREFIX + tokenSesionSeguridad);
        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {
                switch (parametro) {
                    case "1":
                        redirectAttributes.addFlashAttribute(TIPO_CONSULTA, "1");
                        return "redirect:/tablaConsultaProyecto";
                    case "3":
                        redirectAttributes.addFlashAttribute(TIPO_CONSULTA, "3");
                        return "redirect:/consultar-actualizar-proyecto-entidad";
                    case "4":
                        redirectAttributes.addFlashAttribute(TIPO_CONSULTA, "4");
                        break;
                    default:
                        break;
                }
            }

        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;

    }

    /**
     * Implementación del metodo para la tabla consulta proyecto
     *
     * @param model                modelo necesario para la consulta
     * @param codigoEntidadUsuario String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @param rolDetalle           lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param usuarioSesion        String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return ruta bp/general/consultar-proyecto-entidad
     */
    @GetMapping("/tablaConsultaProyecto")
    public String consultarProyectoVer(Model model, @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                       @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                                       @ModelAttribute("usuarioSesion") String usuarioSesion) {

        int esProfesional = 0;
        int esAdmin = 0;
        for (int i = 0; i < rolDetalle.size(); i++) {
            if (rolDetalle.get(i).getAuthority().contains(rolProfesional)) {
                esProfesional = 1;

            } else if (rolDetalle.get(i).getAuthority().contains(rolAdminAfs)) {
                esAdmin = 1;
            }
        }
        model.addAttribute("esProfesional", esProfesional);
        model.addAttribute("esAdmin", esAdmin);

        ReglaNegocioLsDTO idLsEstadoInscrito = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "BP_PROY_INV_ESTADO_INSCRITO",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsEstadoSinIns = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "BP_PROY_INV_ESTADO_SIN_INSCRIPCION",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("idLsEstadoInscrito", idLsEstadoInscrito.getValor());
        model.addAttribute("idLsEstadoSinIns", idLsEstadoSinIns.getValor());
        String codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesConcatModificarDatosPorUsuario(usuarioSesion);
        model.addAttribute(CONST_COD_ENTIDAD_MOD_DATOS, codigoEntidadModificarDatos);

        return "bp/general/consultar-proyecto-entidad";

    }

    /**
     * Implementación del metodo para listar proyectos por página
     *
     * @param draw                   int que sirve para ejecutar la consulta
     * @param start                  int que sirve para ejecutar la consulta
     * @param length                 int que sirve para ejecutar la consulta
     * @param rolDetalle             Lista de roles del usuario logueado
     * @param pantalla               Modulo en el cual se encuentra ubicado el usuario
     * @param codigoEntidadUsuario   codigo de entidad del usuario
     * @param respuestaAutenticacion respuesta autenticacion a mostrar
     * @param req                    respuesta http del servidor
     * @param usuarioSesion          String con información del usuario que esta realizando la consulta
     * @return una respuesta HTTP con la informacion de la lista de buzon de notificaciónes
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaProyectosPorPagina/{pantalla}")
    public ResponseEntity listarProyectosPaginado(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                                  @RequestParam("length") int length,
                                                  @PathVariable("pantalla") String pantalla,
                                                  HttpServletRequest req,
                                                  @ModelAttribute("usuarioSesion") String usuarioSesion,
                                                  @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                                  @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                                  @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {

        BpProyectoInversionDTO proyectoInversionDTO = new BpProyectoInversionDTO();

        String planDesarrollo = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String sector = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String entidad = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String codigoProyecto = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String nombreProyecto = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        String versionProyecto = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_6);
        String fechaVersion = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_7);
        String estado = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_8);
        String fechaEstado = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_9);
        String tipoProyecto = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_10);
        String etapa = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_11F);

        String parametro = "";

        proyectoInversionDTO.setStringPlanDesarrolloDistrital(planDesarrollo);
        proyectoInversionDTO.setStringSector(sector);
        proyectoInversionDTO.setNombreEntidad(entidad);
        proyectoInversionDTO.setStringCodigoProyecto(codigoProyecto);
        proyectoInversionDTO.setNombreProyecto(nombreProyecto);
        proyectoInversionDTO.setVersion(versionProyecto != null && !versionProyecto.equals("") ? Long.parseLong(versionProyecto) : null);
        proyectoInversionDTO.setFechaVersion(fechaVersion);
        proyectoInversionDTO.setStringLsEstado(estado);
        proyectoInversionDTO.setFechaEstado(fechaEstado);
        proyectoInversionDTO.setStringstipoProy(tipoProyecto);
        proyectoInversionDTO.setStringLsEtapa(etapa);

        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (name.equalsIgnoreCase("stringPlanDesarrolloDistrital")) {
            name = "idPlanDesarrollo";
        } else if (name.equalsIgnoreCase("versionUltimaVersionOficialFichaEbi")) {
            proyectoInversionDTO.setVersionUltimaVersionOficialFichaEbi(proyectoInversionDTO.getVersion());
            proyectoInversionDTO.setVersion(null);
        } else if (name.equalsIgnoreCase("fechaVersionUltimaVersionOficialFichaEbi")) {
            proyectoInversionDTO.setFechaVersionUltimaVersionOficialFichaEbi(proyectoInversionDTO.getFechaVersion());
            proyectoInversionDTO.setFechaVersion(null);
        }

        int pageNo = (start) / length + 1;
        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            proyectoInversionDTO.setTamanioPagina(Integer.MAX_VALUE);
            proyectoInversionDTO.setPagina(0);
        } else {
            proyectoInversionDTO.setTamanioPagina(length);
            proyectoInversionDTO.setPagina(pageNo - 1);
        }

        proyectoInversionDTO.setColumnaOrdenar(name);
        proyectoInversionDTO.setTipoOrden(sortDir);
        proyectoInversionDTO.setPantalla(pantalla);
        proyectoInversionDTO.setUltimaVersion(true);


        ReglaNegocioLsDTO bpProyInvSinInscripcion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_SIN_INSCRIPCION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO bpProyInvInscrito = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO bpProyInvRegistrado = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ParametroGeneralDTO entidad1 = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE + NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO cabezaSector = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_ENTIDAD_CABEZA_SECTOR,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        int esCertificador = BooleanUtils.toInteger(rolDetalle.stream().anyMatch(k->k.getAuthority().contains(rolCertificadorPot)));
        int esJefePlan = BooleanUtils.toInteger(rolDetalle.stream().anyMatch(k->k.getAuthority().contains(rolJefe)));
        boolean esOperador = rolDetalle.stream().anyMatch(k->k.getAuthority().contains(rolOperador));
        proyectoInversionDTO.setEsOperador(esOperador);

        EntidadDTO enti = new EntidadDTO();
        if (!codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }
        proyectoInversionDTO.setCodigoEntidad(null);
        String entidadesConcatenadas = entidadesPAUtil.obtenerEntidadesConcatenadasBP(usuarioSesion);
        proyectoInversionDTO.setEntidadesConcatenadas(entidadesConcatenadas);
        proyectoInversionDTO.setEntidadDelegar(enti);
        proyectoInversionDTO.setUsuarioRegistro(usuarioSesion);

        if (pantalla.equals(NHSPDDConstantes.PANTALLA_CONSULTAR_PROYECTO_INSCRIPCION)) {
            proyectoInversionDTO.setIdLsEstadoConcatenado(String.format("%s%s%s", bpProyInvSinInscripcion.getValor().toString(),
                    NHSPDDConstantes.CARACTER_PUNTOYCOMA, bpProyInvInscrito.getValor().toString()));
            proyectoInversionDTO.setActualizado(0L);
            proyectoInversionDTO.setIdLsEstadoNoAplica(bpProyInvRegistrado.getValor());
        } else if (pantalla.equals(NHSPDDConstantes.PANTALLA_CONSULTAR_PROYECTO_REGISTRO)) {

            proyectoInversionDTO.setIdLsEstadoConcatenado(String.format("%s%s%s", bpProyInvInscrito.getValor().toString(),
                    NHSPDDConstantes.CARACTER_PUNTOYCOMA, bpProyInvRegistrado.getValor().toString()));

            EntidadDTO entiCabeza;
            if (!codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
                entiCabeza = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                        new ParameterizedTypeReference<EntidadDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
            } else {
                entiCabeza = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + entidad1.getArgumento(),
                        new ParameterizedTypeReference<EntidadDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
            }

            if (esCertificador == 1) {
                proyectoInversionDTO.setTieneProyectosPOT(true);
            }

            RespuestaDTO entidadesAdscritas = new RespuestaDTO();
            if (esJefePlan == 1 && entiCabeza.getIdLsAsociacion().equals(cabezaSector.getValor())) {
                entidadesAdscritas = respuestaRest.get(
                        "/administracion/obtener_entidades_adscritas/" + entiCabeza.getIdSector(),
                        new ParameterizedTypeReference<RespuestaDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                proyectoInversionDTO.setEntidadesConcatenadas(proyectoInversionDTO.getEntidadesConcatenadas() + ";" + entidadesAdscritas.getMsgRespuesta());
            }
            proyectoInversionDTO.setActualizado(0L);
        } else if (pantalla.equals(NHSPDDConstantes.PANTALLA_CONSULTAR_PROYECTO_ACTUALIZACION)) {
            proyectoInversionDTO.setIdLsEstadoConcatenado(String.format("%s%s%s", bpProyInvInscrito.getValor().toString(), NHSPDDConstantes.CARACTER_PUNTOYCOMA, bpProyInvRegistrado.getValor().toString()));
        } else if (pantalla.equals(NHSPDDConstantes.PANTALLA_CONSULTAR_PROYECTO_VERSIONAMIENTO)) {
            if (proyectoInversionDTO.getVersion() != null) {
                proyectoInversionDTO.setVersion(proyectoInversionDTO.getVersion() + 1);
            }
            proyectoInversionDTO.setIdLsEstadoConcatenado(String.format("%s%s%s", bpProyInvInscrito.getValor().toString(), NHSPDDConstantes.CARACTER_PUNTOYCOMA, bpProyInvRegistrado.getValor().toString()));
            proyectoInversionDTO.setActualizado(2L);
        }

        try {
            parametro = mapper.writeValueAsString(proyectoInversionDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, proyectoInversionDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProyectoInversionController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION_PAGINADO, NHSPDDConstantes.TIPO_CORE);

        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<BuzonNotificacionesDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<BuzonNotificacionesDTO> dataTable = new DataTable<>();

        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para modificar proyecto inscripcion
     *
     * @param proyecto      objeto BpProyectoInversionDTO
     * @param model         modelo necesario para la consulta
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return redirección a la ruta editar-proyecto-inversion
     */
    @PostMapping("/modificar-proyecto-inscripcion")
    public String modificarProyectoInversion(BpProyectoInversionDTO proyecto, Model model,
                                             @ModelAttribute("usuarioSesion") String usuarioSesion) {
        BpProyectoInversionDTO proyectoDto = listaProyecto.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + proyecto.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        proyectoDto.setTipoAccion(proyecto.getTipoAccion());
        model.addAttribute(CONST_PROYECTO, proyectoDto);
        return "redirect:/editar-proyecto-inversion";

    }

    /**
     * Implementación del metodo para editar proyecto inversion
     *
     * @param proyecto           objeto BpProyectoInversionDTO
     * @param model              modelo necesario para la consulta
     * @param entidad            String que contiene la información de la entidad
     * @param rolDetalle         lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param redirectAttributes objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion      String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return vista bp/inscripcion-proyectos/crear-proyecto-entidad.html
     */
    @GetMapping("/editar-proyecto-inversion")
    public String getProyectoInversion(@ModelAttribute("proyecto") BpProyectoInversionDTO proyecto, Model model,
                                       @ModelAttribute("codigoEntidadUsuario") String entidad,
                                       @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle, RedirectAttributes redirectAttributes,
                                       @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesConcatModificarDatosPorUsuario(usuarioSesion);

        ParametroGeneralDTO aplicaPMR = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE + NHSPDDConstantes.APLICA_PRM_ENTIDAD,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoInscrito = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO,

                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("estadoInscrito", estadoInscrito);
        ReglaNegocioLsDTO tipoApp = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_TIPO_APP_PRIVADA_PI,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("tipoAppPrivada", tipoApp.getValor());
        EntidadDTO enti;

        ReglaNegocioLsDTO idLsClasificacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO estadosProyecto = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PROYECTO_INVERSION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO tipoProyecto = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPO_PROYECTO,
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
        if (enti.getIdLsClasificacion().equals(idLsClasificacion.getValor())) {
            territorios = listaGenerico.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ID_LOCALIDAD + enti.getCodigoEntidad(),
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            model.addAttribute(CONST_SECCION_PRM, "1");
        } else {
            if (aplicaPMR.getArgumento().equals("0")) {
                model.addAttribute(CONST_SECCION_PRM, "0");
            } else {
                model.addAttribute(CONST_SECCION_PRM, "1");
            }
            territorios = listaGenerico.get(
                    NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_POR_LOCALIDAD_TERR,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }

        PddDTO pdd = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_PDD_POR_ID + proyecto.getIdPlanDesarrolloDistrital(),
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

//		VARIABLES DEL MODEL


        if (enti.getIdLsClasificacion().equals(idLsClasificacion.getValor())) {

            PdlDTO pdl = pdlRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL + proyecto.getIdPlanLocal(),
                    new ParameterizedTypeReference<PdlDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            model.addAttribute(CONST_PDD_VIGENTE, pdl);

        } else {
            model.addAttribute(CONST_PDD_VIGENTE, pdd);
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

        ParametroGeneralDTO anioVigente = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                        + NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO upl = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_UPL,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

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

        ReglaNegocioLsDTO idLsEstadoRegistrado = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO obrasPotPorEntidad =  listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_OBRASPOT_POR_ENTIDAD + enti.getCodigoEntidad(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("idLsEstadoRegistrado", idLsEstadoRegistrado.getValor());
        model.addAttribute("anioVigente", anioVigente);
        model.addAttribute("idLsGrupoEtarioNoige", idLsGrupoEtarioNoige.getValor());
        model.addAttribute("idLsTipoPiPrivada", idLsTipoPiPrivada.getValor());
        model.addAttribute("idLsTipoPiPublico", idLsTipoPiPublico.getValor());
        model.addAttribute("idLsTipoPiPublicoPrivada", idLsTipoPiPublicoPrivado.getValor());
        model.addAttribute("listUpl", upl.getLstObjectsDTO());
        model.addAttribute("noAplicaUpl", noAplicaUpl.getValor());
        model.addAttribute("todasUpl", todasUpl.getValor());
        model.addAttribute("idLsClasificacionAl", idLsClasificacion.getValor());
        model.addAttribute("listIndicadorMr", indicadorMR.getLstObjectsDTO());
        model.addAttribute("listLineaInversion", lineaInve.getLstObjectsDTO());
        model.addAttribute("listaEntidadProy", enti);
        model.addAttribute(CONST_LIST_TIPO_PROYECYO, tipoProyecto.getLstObjectsDTO());
        model.addAttribute(CONST_LIST_LINEA_LOCAL, lineaInversionLocal.getLstObjectsDTO());
        model.addAttribute(CONST_LIST_ETAPA_PROYECTO, etapaProyecto.getLstObjectsDTO());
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
        model.addAttribute("entidadTieneObrasPot", !CollectionUtils.isEmpty(obrasPotPorEntidad.getLstObjectsDTO()));
        model.addAttribute(CONST_PROYECTO, proyecto);
        model.addAttribute(CONST_COD_ENTIDAD_MOD_DATOS, codigoEntidadModificarDatos);

        return "bp/inscripcion-proyectos/crear-proyecto-entidad.html";
    }

    /**
     * Implementación del metodo para registrar proyecto
     *
     * @param model modelo necesario para la consulta
     * @return redireción a la ruta crear-proyecto-entidad
     */
    @GetMapping("/registrar-proyecto")
    public String registrarProyectoInversion(Model model) {

        return "redirect:/crear-proyecto-entidad";
    }

    /**
     * Implementación del metodo para crear proyecto de entidad
     *
     * @param entidad            String que contiene la información de la entidad
     * @param model              modelo necesario para la consulta
     * @param rolDetalle         lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param usuarioSesion      String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param redirectAttributes objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return vista bp/inscripcion-proyectos/crear-proyecto-entidad.html
     */
    @GetMapping("/crear-proyecto-entidad")
    public String crearProyecto(@ModelAttribute("codigoEntidadUsuario") String entidad, Model model,
                                @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                                @ModelAttribute("usuarioSesion") String usuarioSesion,
                                RedirectAttributes redirectAttributes) {

        String codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadesConcatModificarDatosPorUsuario(usuarioSesion);

        int esAdmin = 0;
        for (RolDetalle rolDetalle2 : rolDetalle) {

            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = 1;
            }
        }

        model.addAttribute("rolAdminAfs", rolDetalle);
        model.addAttribute("rolAdminAfsReal", rolAdminAfs);
        model.addAttribute("rolOperadorReal", rolOperador);
        model.addAttribute("rolJefePlanReal", rolJefePlan);
        EntidadDTO enti;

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
        GenericoDTO estadosProyecto = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PROYECTO_INVERSION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO tipoProyecto = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPO_PROYECTO,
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

        GenericoDTO gruposEtarios = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_GRUPOS_ETARIOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO listaSectoresCondiciones = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_CONDICION_POBLACIONAL,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO fuenteFinanciacion = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_FUENTES_FINANCIACION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO estadosActividad = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADOS_ACTIVIDAD,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsClasificacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO territorios;

        model.addAttribute("estadosActividad", estadosActividad.getLstObjectsDTO());

        if (entidad.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codInterno,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

        } else {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + entidad,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }

        if (enti.getIdLsClasificacion().equals(idLsClasificacion.getValor())) {
            territorios = listaGenerico.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ID_LOCALIDAD + enti.getCodigoEntidad(),
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            model.addAttribute(CONST_SECCION_PRM, "1");
        } else {
            if (aplicaPMR.getArgumento().equals("0")) {
                model.addAttribute(CONST_SECCION_PRM, "0");
            } else {
                model.addAttribute(CONST_SECCION_PRM, "1");
            }
            territorios = listaGenerico.get(
                    NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_POR_LOCALIDAD_TERR,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }
        PddDTO pddVigente = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        String parametro = "";

        GenericoDTO niveles = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_TODOS_PDD_NIVEL + pddVigente.getIdPlanDesarrollo(),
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

        GenericoDTO localizacion = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_LOCALIZACION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO unidadDeMedida = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_UNIDAD_DE_MEDIDA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        LineaDeInversionDTO lineaInversion = new LineaDeInversionDTO();
        lineaInversion.setPagina(0);
        lineaInversion.setTamanioPagina(Integer.MAX_VALUE);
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

        GenericoDTO indicadorMR = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_INDICADOR_META_RESULTADO,
                NHSPDDConstantes.TIPO_CORE);


        if (enti.getIdLsClasificacion().equals(idLsClasificacion.getValor())) {
            PdlDTO pdl = pdlRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL_VIGENTE + enti.getCodigoEntidad(),
                    new ParameterizedTypeReference<PdlDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            model.addAttribute(CONST_PDD_VIGENTE, pdl);
        } else {
            model.addAttribute(CONST_PDD_VIGENTE, pddVigente);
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

        ParametroGeneralDTO anioVigente = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                        + NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO upl = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_UPL,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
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

        ReglaNegocioLsDTO idLsEstadoRegistrado = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        model.addAttribute("idLsEstadoRegistrado", idLsEstadoRegistrado.getValor());
        model.addAttribute("anioVigente", anioVigente);
        model.addAttribute("idLsGrupoEtarioNoige", idLsGrupoEtarioNoige.getValor());
        model.addAttribute("idLsTipoPiPrivada", idLsTipoPiPrivada.getValor());
        model.addAttribute("idLsTipoPiPublico", idLsTipoPiPublico.getValor());
        model.addAttribute("idLsTipoPiPublicoPrivada", idLsTipoPiPublicoPrivado.getValor());
        model.addAttribute("idLsClasificacionAl", idLsClasificacion.getValor());
        model.addAttribute("listIndicadorMr", indicadorMR.getLstObjectsDTO());
        model.addAttribute("listLineaInversion", lineaInve.getLstObjectsDTO());

        model.addAttribute("listaEntidadProy", enti);
        model.addAttribute(CONST_LIST_TIPO_PROYECYO, tipoProyecto.getLstObjectsDTO());
        model.addAttribute(CONST_LIST_ETAPA_PROYECTO, etapaProyecto.getLstObjectsDTO());
        model.addAttribute(CONST_LIST_LINEA_LOCAL, lineaInversionLocal.getLstObjectsDTO());
        model.addAttribute("listfuenteFinanciacion", fuenteFinanciacion.getLstObjectsDTO());

        model.addAttribute("listaGruposEtarios", gruposEtarios.getLstObjectsDTO());
        model.addAttribute("listaSectoresCondiciones", listaSectoresCondiciones.getLstObjectsDTO());
        model.addAttribute("agregar", "1");
        model.addAttribute("atributosNivel1", atributosNivel1.getLstObjectsDTO());
        model.addAttribute("atributosNivel2", atributosNivel2.getLstObjectsDTO());
        model.addAttribute("atributosNivel3", atributosNivel3.getLstObjectsDTO());
        model.addAttribute("iniciativas", iniciativas.getLstObjectsDTO());
        model.addAttribute("localizacion", localizacion.getLstObjectsDTO());
        model.addAttribute("unidades", unidadDeMedida.getLstObjectsDTO());
        model.addAttribute("territorios", territorios.getLstObjectsDTO());
        model.addAttribute("listUpl", upl.getLstObjectsDTO());
        model.addAttribute("noAplicaUpl", noAplicaUpl.getValor());
        model.addAttribute("todasUpl", todasUpl.getValor());
        model.addAttribute("estadosProyecto", estadosProyecto.getLstObjectsDTO());
        model.addAttribute("estadoRegistrado", estadoRegistrado.getValor());
        model.addAttribute(CONST_COD_ENTIDAD_MOD_DATOS, codigoEntidadModificarDatos);
        model.addAttribute("esAdmin", esAdmin);

        BpProyectoInversionDTO proyectoDto = new BpProyectoInversionDTO();
        model.addAttribute(CONST_PROYECTO, proyectoDto);

        return "bp/inscripcion-proyectos/crear-proyecto-entidad.html";
    }

    /**
     * Implementación del metodo para agregar identificacion de proyecto
     *
     * @param proyecto      objeto BpProyectoInversionDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaProyecto con la información correspondiente
     */
    @PostMapping("/agregarIdentificacionProyecto")
    @ResponseBody
    public BpProyectoInversionDTO agregarIdentificacionProyecto(BpProyectoInversionDTO proyecto,
                                                                @ModelAttribute("usuarioSesion") String usuarioSesion) {
        proyecto.setPestana("2;3;4;5;6;7;8;9;10;11;12;13;14");
        listaProyecto.agregarUsuario(usuarioSesion);
        String nombre = proyecto.getNombreProyecto().trim();
        proyecto.setNombreProyecto(nombre);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(proyecto);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, proyecto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProyectoInversionController.class);
        }
        return listaProyecto.post(parametro, new ParameterizedTypeReference<BpProyectoInversionDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para editar identificacion de proyecto
     *
     * @param proyecto      objeto BpProyectoInversionDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaProyecto con la información correspondiente
     */
    @PostMapping("/editarIdentificacionProyecto")
    @ResponseBody
    public BpProyectoInversionDTO editarIdentificacionProyecto(BpProyectoInversionDTO proyecto,
                                                               @ModelAttribute("usuarioSesion") String usuarioSesion) {

        BpProyectoInversionDTO proyectoDto = listaProyecto.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + proyecto.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        proyectoDto.setNombreProyecto(proyecto.getNombreProyecto());
        proyectoDto.setCodigoBpin(proyecto.getCodigoBpin());
        proyectoDto.setIdsTipoProy(proyecto.getIdsTipoProy());
        proyectoDto.setIdLsEtapa(proyecto.getIdLsEtapa());
        proyectoDto.setNombrePoai(proyecto.getNombrePoai());
        proyectoDto.setIdLsSectorAl(proyecto.getIdLsSectorAl());
        listaProyecto.agregarUsuario(usuarioSesion);
        return listaProyecto.put(proyectoDto, BpProyectoInversionDTO.class,
                "/bpproyinv/modificar_bp_proyecto_inversion", NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para editar identificacion de proyecto 10bp
     *
     * @param proyecto      objeto BpProyectoInversionDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto respuesta con la información correspondiente
     */
    @PostMapping("/editarIdentificacionProyecto10BP")
    @ResponseBody
    public GenericoDTO editarIdentificacionProyecto10BP(BpProyectoInversionDTO proyecto,
                                                        @ModelAttribute("usuarioSesion") String usuarioSesion) {

        GenericoDTO respuesta = new GenericoDTO();
        BpProyectoInversionDTO respuestaAux1;
        BpProyectoInversionDTO respuestaAux2;

        BpProyectoInversionDTO proyectoDtoVersionDeTrabajo = listaProyecto.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + proyecto.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        proyectoDtoVersionDeTrabajo.setNombreProyecto(proyecto.getNombreProyecto());
        proyectoDtoVersionDeTrabajo.setCodigoBpin(proyecto.getCodigoBpin());
        proyectoDtoVersionDeTrabajo.setIdsTipoProy(proyecto.getIdsTipoProy());
        proyectoDtoVersionDeTrabajo.setIdLsEtapa(proyecto.getIdLsEtapa());
        proyectoDtoVersionDeTrabajo.setNombrePoai(proyecto.getNombrePoai());
        proyectoDtoVersionDeTrabajo.setIdLsSectorAl(proyecto.getIdLsSectorAl());

        listaProyecto.agregarUsuario(usuarioSesion);

        // Si se cambio en campo POAI se guarda en la version oficial
        if (Boolean.TRUE.equals(proyecto.getSeModificoElCampoPOAI())) {

            respuestaAux2 = listaProyecto.put(proyectoDtoVersionDeTrabajo, BpProyectoInversionDTO.class,
                    NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION_CAMPO_POAI,
                    NHSPDDConstantes.TIPO_CORE);

            respuesta.getLstObjectsDTO().add(respuestaAux2);
        }
        respuestaAux1 = listaProyecto.put(proyectoDtoVersionDeTrabajo, BpProyectoInversionDTO.class,
                "/bpproyinv/modificar_bp_proyecto_inversion", NHSPDDConstantes.TIPO_CORE);

        respuesta.getLstObjectsDTO().add(respuestaAux1);

        return respuesta;

    }

    /**
     * Implementación del metodo para eliminarProyecto por su identificador
     *
     * @param id                 String que contiene el identificador del proyecto
     * @param redirectAttributes objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion      String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return redirección a la ruta tablaConsultaProyecto
     */
    @GetMapping("eliminarProyecto/{idProyecto}")
    public String eliminarProyecto(@PathVariable("idProyecto") String id, RedirectAttributes redirectAttributes,
                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {
        listaProyecto.agregarUsuario(usuarioSesion);
        BpProyectoInversionDTO proyecto = listaProyecto.delete("/bpproyinv/eliminar_bp_proyecto_inversion/" + id,
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        redirectAttributes.addFlashAttribute("mensajeElimina", proyecto.getMsgRespuesta());

        return "redirect:/tablaConsultaProyecto";
    }

    /**
     * Implementación del metodo para consultar proyecto
     *
     * @param proyecto objeto BpProyectoInversionDTO
     * @param model    modelo necesario para la consulta
     * @return redirección a la ruta consultar-inscripcion-proyecto
     */
    @PostMapping("consultar-proyecto")
    public String consultarProyecto(BpProyectoInversionDTO proyecto, Model model) {
        model.addAttribute(CONST_PROYECTO, proyecto);
        return "redirect:/consultar-inscripcion-proyecto";
    }

    /**
     * Implementación del metodo para consultar inscripcion de proyecto
     *
     * @param proyecto objeto BpProyectoInversionDTO
     * @param model    modelo necesario para la consulta
     * @return ruta bp/inscripcion-proyectos/consulta-proyecto-entidad
     */
    @GetMapping("/consultar-inscripcion-proyecto")
    public String consultarInsProyecto(@ModelAttribute("proyecto") BpProyectoInversionDTO proyecto, Model model) {
        GenericoDTO tipoProyecto = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPO_PROYECTO,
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

        model.addAttribute(CONST_PROYECTO, proyecto);
        model.addAttribute("editar", "1");
        model.addAttribute(CONST_LIST_TIPO_PROYECYO, tipoProyecto.getLstObjectsDTO());
        model.addAttribute(CONST_LIST_LINEA_LOCAL, lineaInversionLocal.getLstObjectsDTO());
        model.addAttribute(CONST_LIST_ETAPA_PROYECTO, etapaProyecto.getLstObjectsDTO());
        return "bp/inscripcion-proyectos/consulta-proyecto-entidad";
    }

    /**
     * Implementación del metodo para asociar-aportes-ciudadanos por identificador
     * del proyecto y por estado de actualizacion
     *
     * @param proyecto                objeto BpProyectoInversionDTO
     * @param id                      String que contiene el identificador del proyecto
     * @param estadoActualizacion10BP Boolean que representa el estado de actualización 10BP
     * @param model                   modelo necesario para la consulta
     * @return redirección a la ruta verAsociarAportesCIudadanos
     */
    @GetMapping("/asociar-aportes-ciudadanos/{idProyecto}/{estadoActualizacion}")
    public String asociarAportesCiudadanos(@ModelAttribute("proyecto") BpProyectoInversionDTO proyecto,
                                           @PathVariable("idProyecto") String id, @PathVariable("estadoActualizacion") Boolean estadoActualizacion10BP,
                                           Model model) {

        model.addAttribute("idProyecto", id);

        BpProyectoInversionDTO proyectoDto = listaProyecto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + id,
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        if (proyecto != null && !"".equals(proyecto.getTipoAccion())) {
            proyectoDto.setTipoAccion(proyecto.getTipoAccion());
        }

        proyectoDto.setBanderaActualizacion10BP(estadoActualizacion10BP);
        model.addAttribute(CONST_PROYECTO, proyectoDto);
        return "redirect:/verAsociarAportesCIudadanos";

    }

    /**
     * Implementación del metodo para ver y asociar aportes ciudadanos
     *
     * @param proyecto objeto BpProyectoInversionDTO
     * @param model    modelo necesario para la consulta
     * @return vista bp/inscripcion-proyectos/asociar-aportes-ciudadanos.html
     */
    @GetMapping("/verAsociarAportesCIudadanos")
    public String verAsociarAportesCiudadanos(@ModelAttribute("proyecto") BpProyectoInversionDTO proyecto,
                                              Model model) {

        Long idProyecto = proyecto.getIdProyInversion();

        GenericoDTO todosAporteCiudadano = listaGenerico.get(
                "/bpproyinv/obtener_todos_bp_aporte_ciudadano_cargado_por_archivo/" + idProyecto,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute(CONST_PROYECTO, proyecto);
        model.addAttribute("idProyecto", idProyecto);
        model.addAttribute("actualizacion10BP", proyecto.getBanderaActualizacion10BP());
        model.addAttribute("listTodosAporteCiudadano", todosAporteCiudadano.getLstObjectsDTO());

        return "bp/inscripcion-proyectos/asociar-aportes-ciudadanos.html";

    }

    /**
     * Implementación del metodo para el versionamiento de proyecto
     *
     * @return vista bp/proyectos-entidad/versionamiento-proyecto.html
     */
    @GetMapping("/versionamiento-proyecto")
    public String versionProyecto() {
        return "bp/proyectos-entidad/versionamiento-proyecto.html";
    }

    /**
     * Implementación del metodo para retornar participacion por su identificador y por actualizacion 10BP
     *
     * @param proyecto          objeto BpProyectoInversionDTO
     * @param id                Long que representa el identificador de la participación
     * @param actualizacion10BP Boolean que representa la actualización 10BP
     * @param model             modelo necesario para la consulta
     * @return redirección a la ruta editar-proyecto-inversion
     */
    @GetMapping("/retornaAParticipacion/{id}/{actualizacion10BP}")
    public String devolverAParticipacion(@ModelAttribute("proyecto") BpProyectoInversionDTO proyecto,
                                         @PathVariable("id") String id, @PathVariable("actualizacion10BP") Boolean actualizacion10BP, Model model) {

        BpProyectoInversionDTO proyectoDto = listaProyecto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + id,
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        proyectoDto.setPestanaParticipacion("1");
        if (proyecto != null && !"".equals(proyecto.getTipoAccion())) {
            proyectoDto.setTipoAccion(proyecto.getTipoAccion());
        }
        model.addAttribute(CONST_PROYECTO, proyectoDto);

        if (Boolean.TRUE.equals(actualizacion10BP)) {
            return "redirect:/editar-proyecto-inversion-actualizacion";

        }

        return "redirect:/editar-proyecto-inversion";

    }

    /**
     * Implementación del metodo para consultar proyecto de inversion de sector
     *
     * @param idPlan Long que representa el identificador del plan
     * @return objeto listaProyecto con la información correspondiente
     */
    @GetMapping("/consultarProyectoInversionSector/{idPlan}")
    @ResponseBody
    public BpProyectoInversionDTO consultarProyectoDeInversionSector(@PathVariable("idPlan") Long idPlan) {

        return listaProyecto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + idPlan,
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para limpiar proyecto de inversion
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/proyectoinversioncontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
