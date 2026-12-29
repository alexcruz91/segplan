package co.gov.sdp.spdd.web.bp.controller.iniciativa.ciudadana;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.EntidadesPAUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import co.gov.sdp.spdd.web.util.PermisosUsuarioUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang.StringUtils;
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
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para la iniciativa ciudadana
 * @author Jose Alvaro Rodriguez
 * @version 1.0 05/03/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class IniciativaCiudadanaController {

    @Autowired
    private ObjectMapper mapper;

    @Value("${ROL_JEFE}")
    private String rolJefe;

    @Value("${ENTIDAD_SDP}")
    private String entidadSDP;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<BpIniciativaCiudadanaDTO> iniciativaRest;

    @Autowired
    private MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidadRest;

    @Autowired
    private MetodosRest<RespuestaApiDTO<HistorialSectorialDTO>> listaHistorial;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private MetodosRest<ConsecutivoDTO> consecutivoRest;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private PermisosUsuarioUtil permisosUsuarioUtil;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    /**
     * Implementación del metodo para consultar iniciativas ciudadanas
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle para realizar
     *                                      la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param model                         modelo necesario para la consulta
     * @return objeto NHSPDDConstantes.REDIRECT_HOME con la información correspondiente
     */
    @GetMapping("/consultar-iniciativa-ciudadana")
    public String verIniciativa(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                @ModelAttribute("usuarioSesion") String usuarioSesion,
                                @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion,
                                @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle, HttpServletRequest request,
                                RedirectAttributes redirectAttributes, Model model) {
        EntidadDTO enti;

        BpIniciativaCiudadanaDTO iniciativa = new BpIniciativaCiudadanaDTO();
        iniciativa.setPagina(0);
        iniciativa.setTamanioPagina(Integer.MAX_VALUE);
        model.addAttribute("rolJefe", rolJefe);
        model.addAttribute("rolDetalle", rolDetalle);
        Long esProfesional = 0L;
        for (int i = 0; i < rolDetalle.size(); i++) {
            if (rolDetalle.get(i).getAuthority().contains(rolProfesional)) {
                esProfesional = 1L;
                model.addAttribute("esProfesional", 1);
            }
        }

        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION) && esProfesional != 1L) {
            iniciativa.setEntidadesConcatenadas("-1");
            model.addAttribute("entidadesConcatenadas", "-1");
        } else if (!codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            if (enti.getStringClasificacion().equals("AL")) {
                String entidadesConcatenadas = entidadesPAUtil.obtenerEntidadesConcatenadasBP(usuarioSesion);
                iniciativa.setEntidadesConcatenadas(entidadesConcatenadas);
                model.addAttribute("entidadesConcatenadas", entidadesConcatenadas);
                iniciativa.setCodigoEntidad(enti.getCodigoEntidad());
            } else {
                redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
                return NHSPDDConstantes.REDIRECT_HOME;
            }

        }


        try {
            mapper.writeValueAsString(iniciativa);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }
        model.addAttribute("iniciativas", new ArrayList<>());
        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {
                return "bp/iniciativas-ciudadanas/consultar-iniciativa-ciudadana.html";

            }
        }

        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;

    }

    /**
     * Implementación del metodo para consultar iniciativas ciudadanas de entidades concatenadas
     * @param draw                      int que sirve para ejecutar la consulta
     * @param start                     int que indica el numero de registro donde va a retornar la consulta
     * @param length                    int cantidad de registos a retornar
     * @param req                       peticion http del cliente
     * @param entidadesConcatenadas     String que contiene información de entidades concatenadas
     * @return una respuesta HTTP con la informacion de la lista de iniciativas ciudadanas
     */
    @PostMapping("/consultarIniciativasCiudadanas/{entidadesConcatenadas}")
    public ResponseEntity<DataTable<BpIniciativaCiudadanaDTO>> consultarIniciativasCiudadanasPorFiltros(@RequestParam("draw") int draw,
                                                                                                        @RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req,
                                                                                                        @PathVariable("entidadesConcatenadas") String entidadesConcatenadas) {
        BpIniciativaCiudadanaDTO iniciativa = new BpIniciativaCiudadanaDTO();
        iniciativa.setEntidadesConcatenadas(entidadesConcatenadas);

        String sSearchEntidad = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String sSearchCodigoIn = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String sSearchNombrePDD = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String sSearchFechaCodigo = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        String sSearchNumeroRadicado = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_6);
        String sSearchFechaRadicado = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_7);
        String sSearchSector = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_8);
        String sSearchLineaInversion = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_9);
        String sSearchEstado = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_10);
        String sSearchPiConcatenados = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_11);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);
        if (StringUtils.isNotEmpty(sSearchEntidad)) {
            iniciativa.setNombreEntidad(sSearchEntidad);
        }
        if (StringUtils.isNotEmpty(sSearchCodigoIn) && sSearchCodigoIn.matches("\\d*")) {
            iniciativa.setCodigoIn(Long.valueOf(sSearchCodigoIn));
        }
        if (StringUtils.isNotEmpty(sSearchNombrePDD)) {
            iniciativa.setNombrePlanDesarrollo(sSearchNombrePDD);
        }
        if (StringUtils.isNotEmpty(sSearchFechaCodigo)) {
            iniciativa.setFechaCodigo(sSearchFechaCodigo);
        }
        if (StringUtils.isNotEmpty(sSearchNumeroRadicado) && sSearchCodigoIn.matches("\\d*")) {
            iniciativa.setNumeroRad(Long.valueOf(sSearchNumeroRadicado));
        }
        if (StringUtils.isNotEmpty(sSearchFechaRadicado)) {
            iniciativa.setFechaRad(sSearchFechaRadicado);
        }
        if (StringUtils.isNotEmpty(sSearchSector)) {
            iniciativa.setNombreSector(sSearchSector);
        }
        if (StringUtils.isNotEmpty(sSearchLineaInversion)) {
            iniciativa.setNombreLineaInversion(sSearchLineaInversion);
        }
        if (StringUtils.isNotEmpty(sSearchEstado)) {
            iniciativa.setNombreEstado(sSearchEstado);
        }
        if (StringUtils.isNotEmpty(sSearchPiConcatenados)) {
            iniciativa.setCodigosPiConcatenados(sSearchPiConcatenados);
        }

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            iniciativa.setTamanioPagina(length);
            iniciativa.setPagina(0);
        } else {
            iniciativa.setTamanioPagina(length);
            iniciativa.setPagina(pageNo - 1);
        }

        iniciativa.setColumnaOrdenar(name);
        iniciativa.setTipoOrden(sortDir);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(iniciativa);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BP_INCIATIVA_CIUDADANA_OBTENER_TODOS, NHSPDDConstantes.TIPO_CORE);

        length = res.getTotal().intValue();
        if (length == 0) {
            length = 1;
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);

        TypeReference<List<BpIniciativaCiudadanaDTO>> typeReferenceListaBpIniciativaCiudadanaDTO = new TypeReference<List<BpIniciativaCiudadanaDTO>>() {
        };

        Page<BpIniciativaCiudadanaDTO> responseData = new PageImpl<>(mapper.convertValue(res.getLstObjectsDTO(), typeReferenceListaBpIniciativaCiudadanaDTO), pageRequest, res.getTotal());

        DataTable<BpIniciativaCiudadanaDTO> dataTable = new DataTable<>();

        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);
    }

    /**
     * Implementación del metodo para crear iniciativa
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param model                         modelo necesario para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/crear-iniciativa")
    public String crearIniciativa(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                  @ModelAttribute("usuarioSesion") String usuarioSesion,
                                  @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                  @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                  @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
                                  RedirectAttributes redirectAttributes,
                                  Model model) {
        RespuestaApiDTO<EntidadSeguridadDTO> entidad;
        LineaDeInversionDTO linea = new LineaDeInversionDTO();
        linea.setPagina(0);
        linea.setTamanioPagina(Integer.MAX_VALUE);
        String parametro2 = "";
        try {
            parametro2 = mapper.writeValueAsString(linea);
        } catch (JsonProcessingException e1) {

            e1.printStackTrace();
        }

        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            entidad = entidadRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD + entidadSDP,
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    }, NHSPDDConstantes.TIPO_SEGURIDAD);
            listaHistorial.get(NHSPDDConstantes.CORE_CONTROLER_HISTORIAL_SECTORIAL_CONSULTAR_CODIGO_ENTIDAD + entidadSDP,
                    new ParameterizedTypeReference<RespuestaApiDTO<HistorialSectorialDTO>>() {
                    }, NHSPDDConstantes.TIPO_SEGURIDAD);
        } else {
            String codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadModificarDatosPorUsuario(usuarioSesion);
            if (codigoEntidadModificarDatos != null && !codigoEntidadModificarDatos.isEmpty()) {
                entidad = entidadRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + codigoEntidadModificarDatos,
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        }, NHSPDDConstantes.TIPO_SEGURIDAD);
                listaHistorial.get(
                        NHSPDDConstantes.CORE_CONTROLER_HISTORIAL_SECTORIAL_CONSULTAR_CODIGO_ENTIDAD
                                + entidad.getObjetos().get(0).getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<HistorialSectorialDTO>>() {
                        }, NHSPDDConstantes.TIPO_SEGURIDAD);
            } else {
                redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_NO_TIENE_PERMISOS_MODIFICAR_DATOS, PaqueteMensajeEnum.MENSAJES, null));
                return NHSPDDConstantes.REDIRECT_HOME;
            }
        }
        listaGenerico.agregarUsuario(usuarioSesion);
        PddDTO pddDTO = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO listaLineas = listaGenerico.post(parametro2, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_TODOS_LINEA_INVERSION,
                NHSPDDConstantes.TIPO_CORE);
        GenericoDTO listaTerritorializacion = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ID_LOCALIDAD
                        + entidad.getObjetos().get(0).getCodigoDistrital(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO condiciones = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_CONDICION_POBLACIONAL,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO gruposEtarios = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_GRUPOS_ETARIOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO origen = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLER_PETICION_OBTENER_ARGUMENTO_ORIGEN,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO estado = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_INICIATIVA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        if(Integer.parseInt(entidad.getObjetos().get(0).getCodigoDistrital())>100){
            redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
            return NHSPDDConstantes.REDIRECT_HOME;
        }
        ConsecutivoDTO consecutivoDTO = new ConsecutivoDTO();
        consecutivoDTO.setCodigoEntidad(entidad.getObjetos().get(0).getCodigoDistrital());
        consecutivoDTO.setIdPlanDesarrollo(pddDTO.getIdPlanDesarrollo());
        consecutivoDTO.setNombre("Iniciativa Ciudadana");

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(consecutivoDTO);
        } catch (JsonProcessingException e) {

            e.printStackTrace();
        }
        ConsecutivoDTO respuesta = consecutivoRest.post(parametro, new ParameterizedTypeReference<ConsecutivoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_OBTENER_CONSECUTIVO_POR_PLAN,
                NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO grupoEtarioSinDefinir = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "GRUPO_ETARIO_SIN_DEFINIR",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoIniciativaNoVia = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "BP_INICIATIVA_ESTA_NO_VIABLE",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        ReglaNegocioLsDTO estadoIniciativaVia = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "BP_INICIATIVA_ESTA_VIABLE",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        model.addAttribute("idLsVia", estadoIniciativaVia.getValor());
        model.addAttribute("idLsNoVia", estadoIniciativaNoVia.getValor());
        model.addAttribute("idLsGrupoSinDefinir", grupoEtarioSinDefinir.getValor());
        model.addAttribute("condiciones", condiciones.getLstObjectsDTO());
        model.addAttribute("gruposEtarios", gruposEtarios.getLstObjectsDTO());
        model.addAttribute("origen", origen.getLstObjectsDTO());
        model.addAttribute("estado", estado.getLstObjectsDTO());
        model.addAttribute("listaTerritorios", listaTerritorializacion.getLstObjectsDTO());
        model.addAttribute("listaLineas", listaLineas.getLstObjectsDTO());
        model.addAttribute("entidad", entidad.getObjetos().get(0));
        model.addAttribute("pddDTO", pddDTO);
        model.addAttribute("consecutivo", respuesta);
        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {
                return "bp/iniciativas-ciudadanas/crear-iniciativa-ciudadana.html";

            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;
    }


    /**
     * Implementación del metodo para consulta detallada iniciativa
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param model                         modelo necesario para la consulta
     * @return vista bp/iniciativas-ciudadanas/consulta-detallada-iniciativa.html
     */
    @GetMapping("/consulta-detallada-iniciativa")
    public String consultaDetalladaIniciativa(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                              @ModelAttribute("usuarioSesion") String usuarioSesion,
                                              @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                              @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                              @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion,

                                              Model model) {

        return "bp/iniciativas-ciudadanas/consulta-detallada-iniciativa.html";
    }

    /**
     * Implementación del metodo para registrar iniciativa
     * @param bpIniciativaCiudadanaDTO      objeto BpIniciativaCiudadanaDTO
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @return objeto BpIniciativaCiudadanaDTO con la información correspondiente
     */
    @PostMapping("/registar-iniciativa")
    @ResponseBody
    public BpIniciativaCiudadanaDTO registrarIniciativa(BpIniciativaCiudadanaDTO bpIniciativaCiudadanaDTO,
                                                        RedirectAttributes redirectAttributes, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        iniciativaRest.agregarUsuario(usuarioSesion);
        if(bpIniciativaCiudadanaDTO.getIdLcLineaInv()==-1){
            bpIniciativaCiudadanaDTO.setIdLcLineaInv(0L);
        }
        if (bpIniciativaCiudadanaDTO.getIdIniciativa() == null) {

            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(bpIniciativaCiudadanaDTO);
            } catch (Exception e) {
                spddLogger.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, IniciativaCiudadanaController.class);
            }
            BpIniciativaCiudadanaDTO respuesta = iniciativaRest.post(parametro,
                    new ParameterizedTypeReference<BpIniciativaCiudadanaDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_BP_INICIATIVA_CIUDADANA_REGISTRAR, NHSPDDConstantes.TIPO_CORE);
            redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, respuesta.getMsgRespuesta());
            return respuesta;
        } else {

            BpIniciativaCiudadanaDTO respuesta = iniciativaRest.put(bpIniciativaCiudadanaDTO,
                    BpIniciativaCiudadanaDTO.class, NHSPDDConstantes.CORE_CONTROLLER_BP_INICIATIVA_CIUDADANA_MODIFICAR,
                    NHSPDDConstantes.TIPO_CORE);
            redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, respuesta.getMsgRespuesta());
            return respuesta;
        }
    }

    /**
     * Implementación del metodo para modificar iniciativa
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param bpIniciativaCiudadanaDTO      objeto BpIniciativaCiudadanaDTO
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return vista bp/iniciativas-ciudadanas/crear-iniciativa-ciudadana.html
     */
    @PostMapping("/modificar-iniciativa")
    public String modificarIniciativa(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                      @ModelAttribute("usuarioSesion") String usuarioSesion,
                                      @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                      @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                      @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion,
                                      BpIniciativaCiudadanaDTO bpIniciativaCiudadanaDTO, RedirectAttributes redirectAttributes) {

        BpIniciativaCiudadanaDTO componente = iniciativaRest.get(
                "/iniciativa_ciudadana/obtener/" + bpIniciativaCiudadanaDTO.getIdIniciativa(),
                new ParameterizedTypeReference<BpIniciativaCiudadanaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        RespuestaApiDTO<EntidadSeguridadDTO> entidad;
        LineaDeInversionDTO linea = new LineaDeInversionDTO();
        linea.setPagina(0);
        linea.setTamanioPagina(Integer.MAX_VALUE);
        String parametro2 = "";
        try {
            parametro2 = mapper.writeValueAsString(linea);
        } catch (JsonProcessingException e1) {

            e1.printStackTrace();
        }
        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            entidad = entidadRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD + entidadSDP,
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    }, NHSPDDConstantes.TIPO_SEGURIDAD);
            listaHistorial.get(NHSPDDConstantes.CORE_CONTROLER_HISTORIAL_SECTORIAL_CONSULTAR_CODIGO_ENTIDAD + entidadSDP,
                    new ParameterizedTypeReference<RespuestaApiDTO<HistorialSectorialDTO>>() {
                    }, NHSPDDConstantes.TIPO_SEGURIDAD);
        } else {
            String codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadModificarDatosPorUsuario(usuarioSesion);
            if (codigoEntidadModificarDatos != null && !codigoEntidadModificarDatos.isEmpty()) {
                if (!bpIniciativaCiudadanaDTO.getCodigoEntidad().equals(codigoEntidadModificarDatos)) {
                    redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_NO_TIENE_PERMISOS_MODIFICAR_DATOS_ENTIDAD, PaqueteMensajeEnum.MENSAJES, null));
                    return NHSPDDConstantes.REDIRECT_HOME;
                }
                entidad = entidadRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + codigoEntidadModificarDatos,
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        }, NHSPDDConstantes.TIPO_SEGURIDAD);
                listaHistorial.get(
                        NHSPDDConstantes.CORE_CONTROLER_HISTORIAL_SECTORIAL_CONSULTAR_CODIGO_ENTIDAD
                                + entidad.getObjetos().get(0).getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<HistorialSectorialDTO>>() {
                        }, NHSPDDConstantes.TIPO_SEGURIDAD);
            } else {
                redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_NO_TIENE_PERMISOS_MODIFICAR_DATOS, PaqueteMensajeEnum.MENSAJES, null));
                return NHSPDDConstantes.REDIRECT_HOME;
            }
        }
        PddDTO pddDTO = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        listaGenerico.agregarUsuario(usuarioSesion);
        GenericoDTO listaLineas = listaGenerico.post(parametro2, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_TODOS_LINEA_INVERSION,
                NHSPDDConstantes.TIPO_CORE);
        GenericoDTO listaTerritorializacion = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ID_LOCALIDAD
                        + entidad.getObjetos().get(0).getCodigoDistrital(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO condiciones = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_CONDICION_POBLACIONAL,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO gruposEtarios = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_GRUPOS_ETARIOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO origen = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLER_PETICION_OBTENER_ARGUMENTO_ORIGEN,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO estado = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_INICIATIVA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("condiciones", condiciones.getLstObjectsDTO());
        model.addAttribute("gruposEtarios", gruposEtarios.getLstObjectsDTO());
        model.addAttribute("origen", origen.getLstObjectsDTO());
        model.addAttribute("estado", estado.getLstObjectsDTO());
        model.addAttribute("listaTerritorios", listaTerritorializacion.getLstObjectsDTO());
        model.addAttribute("listaLineas", listaLineas.getLstObjectsDTO());
        model.addAttribute("entidad", entidad.getObjetos().get(0));
        model.addAttribute("pddDTO", pddDTO);
        model.addAttribute("editar", 1);
        model.addAttribute("iniciativaDTO", componente);
        return "bp/iniciativas-ciudadanas/crear-iniciativa-ciudadana.html";
    }

    /**
     * Implementación del metodo para eliminar iniciativa
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param bpIniciativaCiudadanaDTO      objeto BpIniciativaCiudadanaDTO
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return redirección a la ruta consultar-iniciativa-ciudadana
     */
    @PostMapping("/eliminar-iniciativa")
    public String eliminarIniciativa(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                     @ModelAttribute("usuarioSesion") String usuarioSesion,
                                     @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                     @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                     @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion,
                                     BpIniciativaCiudadanaDTO bpIniciativaCiudadanaDTO, RedirectAttributes redirectAttributes) {

        String codigoEntidadModificarDatos = permisosUsuarioUtil.consultarEntidadModificarDatosPorUsuario(usuarioSesion);
        if (codigoEntidadModificarDatos == null || codigoEntidadModificarDatos.isEmpty()) {
            redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_NO_TIENE_PERMISOS_MODIFICAR_DATOS, PaqueteMensajeEnum.MENSAJES, null));
            return NHSPDDConstantes.REDIRECT_HOME;
        } else if (!bpIniciativaCiudadanaDTO.getCodigoEntidad().equals(codigoEntidadModificarDatos)) {
            redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_NO_TIENE_PERMISOS_MODIFICAR_DATOS_ENTIDAD, PaqueteMensajeEnum.MENSAJES, null));
            return NHSPDDConstantes.REDIRECT_HOME;
        }

        iniciativaRest.agregarUsuario(usuarioSesion);
        BpIniciativaCiudadanaDTO respuesta = iniciativaRest.delete(
                "/iniciativa_ciudadana/eliminar/" + bpIniciativaCiudadanaDTO.getIdIniciativa(),
                new ParameterizedTypeReference<BpIniciativaCiudadanaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, respuesta.getMsgRespuesta());
        return "redirect:/consultar-iniciativa-ciudadana";
    }

    /**
     * Implementación del metodo para ver consulta detallada iniciativa
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param bpIniciativaCiudadanaDTO      objeto BpIniciativaCiudadanaDTO
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @return vista bp/iniciativas-ciudadanas/consulta-detallada-iniciativa.html
     */
    @PostMapping("/ver-consultar-detallada-iniciativa")
    public String verConsultaDetalladaIniciativa(Model model,
                                                 @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                                 @ModelAttribute("usuarioSesion") String usuarioSesion,
                                                 @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                                 @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                                 @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion,
                                                 BpIniciativaCiudadanaDTO bpIniciativaCiudadanaDTO, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        BpIniciativaCiudadanaDTO componente = iniciativaRest.get(
                "/iniciativa_ciudadana/obtener/" + bpIniciativaCiudadanaDTO.getIdIniciativa(),
                new ParameterizedTypeReference<BpIniciativaCiudadanaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO proyectosAsociados = listaGenerico
                .get(NHSPDDConstantes.CORE_CONTROLER_PETICION_OBTENER_TODOS_BP_INICIATIVA_POR_ID
                        + componente.getIdIniciativa(), new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("iniciativaDTO", componente);
        model.addAttribute("proyectos", proyectosAsociados.getLstObjectsDTO());

        return "bp/iniciativas-ciudadanas/consulta-detallada-iniciativa.html";


    }

    /**
     * Implementación del metodo para consultar proyectos asociados a iniciativa por identificador
     * @param idIniciativa      Long que contiene el identificador de la iniciativa
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarProyectosAsociadosAIniciativa/{id}")
    @ResponseBody
    public GenericoDTO consultarProyectosAsociadosAIniciativa(@PathVariable("id") Long idIniciativa) {
        return listaGenerico
                .get(NHSPDDConstantes.CORE_CONTROLER_PETICION_OBTENER_TODOS_BP_INICIATIVA_POR_ID
                        + idIniciativa, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar iniciativa ciudadana
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/iniciativaciudadanacontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
