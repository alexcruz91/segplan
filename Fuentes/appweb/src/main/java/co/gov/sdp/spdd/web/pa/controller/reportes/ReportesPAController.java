package co.gov.sdp.spdd.web.pa.controller.reportes;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvEtnicoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoblacionDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTemaTransversalDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.report.FiltroProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.report.ParametrosReporteDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.SectorSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.EntidadesPAUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.client.RestTemplate;

import javax.net.ssl.*;
import java.io.InputStream;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Clase que maneja los metodos y las peticiones necesarias para reportes pa
 *
 * @author eleal@sumset.com
 * @version 1.0 26/01/2021
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class ReportesPAController {

    @Autowired
    private MetodosRest<RespuestaReporteDTO> respuestaReporteRest;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> respuestaPlanificacion;

    @Autowired
    private MetodosRest<PaAfsPlanAperturaDTO> respuestaApertura;

    @Autowired
    private MetodosRest<PaAfsPlanValidacionDTO> respuestaValidacion;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    MetodosRest<RespuestaApiDTO<SectorSeguridadDTO>> respuestaApiDTOMetodosRest;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private MetodosRest<ArgumentoListaSimpleDTO> listaSimpleRest;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenericoRepo;

    @Value("${PA_RepoUI_01_ENTIDAD}")
    private String paRepoUI01Entidad;

    @Value("${PA_RepoUI_01_ENTIDAD_FxA}")
    private String paRepoUI01EntidadYear;

    @Value("${PA_RepoUI_02_LOCALIZACION}")
    private String paRepoUI02Localizacion;

    @Value("${PA_RepoUI_02_LOCALIZACION_FxA}")
    private String paRepoUI02LocalizacionYear;

    @Value("${PA_RepoTTRANS_03_ENTIDAD}")
    private String paRepoTrans03Entidad;

    @Value("${PA_RepoTTRANS_03_ENTIDAD_FxA}")
    private String paRepoTrans03EntidadYear;

    @Value("${PA_RepoTTRANS_03_LOCALIZACION}")
    private String paRepoTrans03Localizacion;

    @Value("${PA_RepoTTRANS_03_LOCALIZACION_FxA}")
    private String paRepoTrans03LocalizacionYear;

    @Value("${PA_RepoPOLITICAS_05_ENTIDAD}")
    private String paRepoPoliticas05Entidad;

    @Value("${PA_RepoPOLITICAS_05_ENTIDAD_FxA}")
    private String paRepoPoliticas05EntidadYear;

    @Value("${PA_RepoPOLITICAS_06_LOCALIZACION}")
    private String paRepoPoliticas06Localizacion;

    @Value("${PA_RepoPOLITICAS_06_LOCALIZACION_FxA}")
    private String paRepoPoliticas06LocalizacionYear;

    @Value("${PA_RepoUI_14_SEGUIMIENTO_POT_ENTIDAD}")
    private String paRepoUI14SeguimientoPotEntidad;

    @Value("${PA_RepoUI_14_SEGUIMIENTO_POT_ENTIDAD_FxA}")
    private String paRepoUI14SeguimientoPotEntidadYear;

    @Value("${PA_RepoUI_07_EQUIP_ENTIDAD}")
    private String paRepoUI07EquipEntidad;

    @Value("${PA_RepoUI_07_EQUIP_ENTIDAD_FxA}")
    private String paRepoUI07EquipEntidadYear;

    @Value("${PA_RepoUI_08_EQUIP_EQUIPAMIENTO}")
    private String paRepoUI08EquipEquipamiento;

    @Value("${PA_RepoUI_08_EQUIP_EQUIPAMIENTO_FxA}")
    private String paRepoUI08EquipEquipamientoYear;

    @Value("${PA_RepoUI_09_POBLAC_ENTIDAD}")
    private String paRepoUI09PoblacEntidad;

    @Value("${PA_RepoUI_09_POBLAC_ENTIDAD_FxA}")
    private String paRepoUI09PoblacEntidadYear;

    @Value("${PA_RepoUI_10_POBLAC_GRUPOETARIO}")
    private String paRepoUI10PoblacGrupoEtario;

    @Value("${PA_RepoUI_10_POBLAC_GRUPOETARIO_FxA}")
    private String paRepoUI10PoblacGrupoEtarioYear;

    @Value("${PA_RepoUI_11_POBLAC_SITUACION}")
    private String paRepoUI11PoblacSituacion;

    @Value("${PA_RepoUI_11_POBLAC_SITUACION_FxA}")
    private String paRepoUI11PoblacSituacionYear;

    // REPORTES ACTUALES
    @Value("${PA_RepoUI_01_ENTIDAD_VERSION_ACTUAL}")
    private String paRepoUI01EntidadVersionActual;

    @Value("${PA_RepoUI_01_ENTIDAD_FxA_VERSION_ACTUAL}")
    private String paRepoUI01EntidadVersionActualYear;

    @Value("${PA_RepoUI_02_LOCALIZACION_VERSION_ACTUAL}")
    private String paRepoUI02LocalizacionVersionActual;

    @Value("${PA_RepoUI_02_LOCALIZACION_FxA_VERSION_ACTUAL}")
    private String paRepoUI02LocalizacionVersionActualYear;

    @Value("${PA_RepoTTRANS_03_ENTIDAD_VERSION_ACTUAL}")
    private String paRepoTrans03EntidadVersionActual;

    @Value("${PA_RepoTTRANS_03_ENTIDAD_FxA_VERSION_ACTUAL}")
    private String paRepoTrans03EntidadVersionActualYear;

    @Value("${PA_RepoTTRANS_03_LOCALIZACION_VERSION_ACTUAL}")
    private String paRepoTrans03LocalizacionVersionActual;

    @Value("${PA_RepoTTRANS_03_LOCALIZACION_FxA_VERSION_ACTUAL}")
    private String paRepoTrans03LocalizacionVersionActualYear;

    @Value("${PA_RepoPOLITICAS_05_ENTIDAD_VERSION_ACTUAL}")
    private String paRepoPoliticas05EntidadVersionActual;

    @Value("${PA_RepoPOLITICAS_05_ENTIDAD_FxA_VERSION_ACTUAL}")
    private String paRepoPoliticas05EntidadVersionActualYear;

    @Value("${PA_RepoPOLITICAS_06_LOCALIZACION_VERSION_ACTUAL}")
    private String paRepoPoliticas06LocalizacionVersionActual;

    @Value("${PA_RepoPOLITICAS_06_LOCALIZACION_FxA_VERSION_ACTUAL}")
    private String paRepoPoliticas06LocalizacionVersionActualYear;
    @Value("${PA_RepoUI_07_EQUIP_ENTIDAD_VERSION_ACTUAL}")
    private String paRepoUI07EquipEntidadVersionActual;

    @Value("${PA_RepoUI_07_EQUIP_ENTIDAD_FxA_VERSION_ACTUAL}")
    private String paRepoUI07EquipEntidadVersionActualYear;

    @Value("${PA_RepoUI_08_EQUIP_EQUIPAMIENTO_VERSION_ACTUAL}")
    private String paRepoUI08EquipEquipamientoVersionActual;

    @Value("${PA_RepoUI_08_EQUIP_EQUIPAMIENTO_FxA_VERSION_ACTUAL}")
    private String paRepoUI08EquipEquipamientoVersionActualYear;

    @Value("${PA_RepoUI_09_POBLAC_ENTIDAD_VERSION_ACTUAL}")
    private String paRepoUI09PoblacEntidadVersionActual;

    @Value("${PA_RepoUI_09_POBLAC_ENTIDAD_FxA_VERSION_ACTUAL}")
    private String paRepoUI09PoblacEntidadVersionActualYear;

    @Value("${PA_RepoUI_10_POBLAC_GRUPOETARIO_VERSION_ACTUAL}")
    private String paRepoUI10PoblacGrupoEtarioVersionActual;

    @Value("${PA_RepoUI_10_POBLAC_GRUPOETARIO_FxA_VERSION_ACTUAL}")
    private String paRepoUI10PoblacGrupoEtarioVersionActualYear;

    @Value("${PA_RepoUI_11_POBLAC_SITUACION_VERSION_ACTUAL}")
    private String paRepoUI11PoblacSituacionVersionActual;

    @Value("${PA_RepoUI_11_POBLAC_SITUACION_FxA_VERSION_ACTUAL}")
    private String paRepoUI11PoblacSituacionVersionActualYear;

    @Value("${PA_RepoUI_14_SEGUIMIENTO_POT_ENTIDAD_VERSION_ACTUAL}")
    private String paRepoUI14SeguimientoPotEntidadVersionActual;

    @Value("${PA_RepoUI_14_SEGUIMIENTO_POT_ENTIDAD_FxA_VERSION_ACTUAL}")
    private String paRepoUI14SeguimientoPotEntidadVersionActualYear;

    @Value("${URL_VISOR_MAP}")
    private String urlVisorMap;

    @Value("${jasper.server.username}")
    private String usernameJasperServer;

    @Value("${jasper.server.password}")
    private String passwordJasperServer;

    @Value("${jasper.server.url}")
    private String urlJasperServer;

    @Value("${PA_POAI_Repo_DISTRIBUCION_POR_SECTOR_ADMINISTRATIVO_Y_ENTIDADES}")
    private String paPOAIRepoDISTRIBUCION_POR_SECTOR_ADMINISTRATIVO_Y_ENTIDADES;

    @Value("${PA_POAI_Repo_DISTRIBUCION_POR_ENTIDADES}")
    private String paPOAIRepoDISTRIBUCION_POR_ENTIDADES;

    @Value("${PA_POAI_Repo_POAI_Proy_PilarProgrProy}")
    private String paPOAIRepoPOAI_Proy_PilarProgrProy;

    @Value("${PA_POAI_Repo_Entidad_Pilar_Progr_Proy}")
    private String paPOAIRepoEntidad_Pilar_Progr_Proy;

    @Value("${PA_POAI_Repo_POAI_ResumenEjecutivo}")
    private String paPOAIRepoPOAI_ResumenEjecutivo;

    @Value("${PA_POAI_Repo_POAI_Localizacion_Geografica}")
    private String paPOAIRepoPOAI_Localizacion_Geografica;

    @Value("${PA_POAI_Repo_POAI_Localidad_Localizacion}")
    private String paPOAIRepoPOAI_Localidad_Localizacion;

    @Value("${PA_POAI_Repo_CONSOLIDADO_POR_ENTIDAD}")
    private String paPOAIRepoCONSOLIDADO_POR_ENTIDAD;

    @Value("${PA_POAI_Repo_CONSOLIDAD_POR_LOCALIDAD}")
    private String paPOAIRepoCONSOLIDAD_POR_LOCALIDAD;

    @Value("${PA_POAI_Repo_DISTRIBUCION_POR_PILAR_EJE_TRANSVERSAL_Y_PROGRAMAS}")
    private String paPOAIRepoDISTRIBUCION_POR_PILAR_EJE_TRANSVERSAL_Y_PROGRAMAS;

    @Value("${PA_POAI_Repo_DISTRIBUCION_POR_PROGRAMA__ENTIDAD_Y_PROYECTO}")
    private String paPOAIRepoDISTRIBUCION_POR_PROGRAMA__ENTIDAD_Y_PROYECTO;

    @Value("${PA_POAI_Repo_DISTRIBUCION_POR_SECTORES_ADMINISTRATIVOS}")
    private String paPOAIRepoDISTRIBUCION_POR_SECTORES_ADMINISTRATIVOS;

    @Value("${PA_IA_Repo_Estado_apertura_cierre}")
    private String PA_IA_Repo_Estado_apertura_cierre;

    @Value("${PA_IA_Repo_Localidades}")
    private String PA_IA_Repo_Localidades;

    @Value("${PA_IA_Repo_Gerencia_InconsistenciasyAlertas}")
    private String PA_IA_Repo_Gerencia_InconsistenciasyAlertas;

    @Value("${PA_IA_Repo_Cierre_no_Bloqueante}")
    private String PA_IA_Repo_Cierre_no_Bloqueante;

    @Value("${PA_IA_Repo_Cierre_no_Bloqueante_His}")
    private String PA_IA_Repo_Cierre_no_Bloqueante_His;

    @Value("${PA_IA_Repo_Cierre_No_Bloqueante_V_Seguimiento}")
    private String PA_IA_Repo_Cierre_No_Bloqueante_V_Seguimiento;

    @Value("${PA_IA_Repo_Cierre_No_Bloqueante_V_Seguimiento_His}")
    private String PA_IA_Repo_Cierre_No_Bloqueante_V_Seguimiento_His;

    @Value("${PA_CRP_Repo_CRP}")
    private String PA_CRP_Repo_CRP;

    @Value("${PA_CRP_Repo_CRP_HIS}")
    private String PA_CRP_Repo_CRP_HIS;

    @Value("${PA_CG_Repo_Componente_de_gestion_e_inversion_por_entidad_Y1}")
    private String PA_CG_Repo_Componente_de_gestion_e_inversion_por_entidad_Y1;

    @Value("${PA_CG_Repo_Componente_de_gestion_e_inversion_por_estructura_del_plan_de_desarrollo_Y1}")
    private String PA_CG_Repo_Componente_de_gestion_e_inversion_por_estructura_del_plan_de_desarrollo_Y1;

    @Value("${PA_CG_Repo_Componente_de_gestion_e_inversion_por_sector_Y1}")
    private String PA_CG_Repo_Componente_de_gestion_e_inversion_por_sector_Y1;

    @Value("${PA_CG_Repo_Componente_de_gestion_por_entidad_Y1}")
    private String PA_CG_Repo_Componente_de_gestion_por_entidad_Y1;

    @Value("${PA_CG_Repo_Componente_de_gestion_por_estructura_del_plan_de_desarrollo_Y1}")
    private String PA_CG_Repo_Componente_de_gestion_por_estructura_del_plan_de_desarrollo_Y1;

    @Value("${PA_CG_Repo_Componente_de_gestion_por_sector_Y1}")
    private String PA_CG_Repo_Componente_de_gestion_por_sector_Y1;

    @Value("${PA_CG_Repo_Componente_gestion_indicadores_por_linea_de_inversion_Y1}")
    private String PA_CG_Repo_Componente_gestion_indicadores_por_linea_de_inversion_Y1;

    @Value("${PA_CG_Repo_Componente_gestion_todas_lineas_de_inversion_Y1}")
    private String PA_CG_Repo_Componente_gestion_todas_lineas_de_inversion_Y1;

    @Value("${PA_CG_Repo_Matriz_Productos_Metas_Resultados_PMR_Y1}")
    private String PA_CG_Repo_Matriz_Productos_Metas_Resultados_PMR_Y1;

    @Value("${PA_CI_Repo_Componente_de_Inversion_por_Estructura_del_Plan_de_Desarrollo_Y1}")
    private String PA_CI_Repo_Componente_de_Inversion_por_Estructura_del_Plan_de_Desarrollo_Y1;

    @Value("${PA_CI_Repo_Reporte_de_Inversion_por_Sector_Gestion_Publica_Y1}")
    private String PA_CI_Repo_Reporte_de_Inversion_por_Sector_Gestion_Publica_Y1;

    @Value("${PA_CI_Repo_Reporte_de_Inversion_por_Entidad_o_Alcaldia_Local_por_vigencia_Y1}")
    private String PA_CI_Repo_Reporte_de_Inversion_por_Entidad_o_Alcaldia_Local_por_vigencia_Y1;

    @Value("${PA_CT_Repo_CT_GraficaConsolidadaAno}")
    private String PA_CT_Repo_CT_GraficaConsolidadaAno;

    @Value("${PA_CT_Repo_CT_GraficaConsolidadoProyecto}")
    private String PA_CT_Repo_CT_GraficaConsolidadoProyecto;

    @Value("${PA_CT_Repo_CT_InformeDetallado}")
    private String PA_CT_Repo_CT_InformeDetallado;

    @Value("${PA_CT_Repo_CT_NumericoPeriodicidad}")
    private String PA_CT_Repo_CT_NumericoPeriodicidad;

    @Value("${PA_CT_Repo_CT_Programacion_Seguimiento}")
    private String PA_CT_Repo_CT_Programacion_Seguimiento;

    @Value("${PA_UI_Repo_Mapa_por_estructura_del_plan_de_desarrollo}")
    private String PA_UI_Repo_Mapa_por_estructura_del_plan_de_desarrollo;

    @Value("${PA_UI_Repo_Mapa_por_entidad_alcaldia_local_y_sus_proyectos_con_equipamientos}")
    private String PA_UI_Repo_Mapa_por_entidad_alcaldia_local_y_sus_proyectos_con_equipamientos;

    @Value("${jasper.server.url.pa}")
    private String urlPAJasperServer;

    @Value("${ROL_AFS}")
    private String rolAdmin;

    // *********************Nombres Repos CI ***********************
    public static final String CONST_REPOCI_01 = "%2Freports%2FReportesPA%2FPA_RepoUI_1";

    private static final String CONST_URL_REPORT = "--URL Reporte --";
    private static final String CONST_VALIDACION = "VALIDACION";
    private static final String CONST_APERTURA = "APERTURA";

    /**
     * Metodo que genera respuesta reporte DTO
     *
     * @param parametrosReporteDTO Objeto con datos enviados por formulario
     * @param tokenSesionSeguridad String que contiene el token de Sesion para la
     *                             Seguridad de la consulta
     * @return Respuesta Post del reporte
     */
    @PostMapping("/reporte_actividades_sin_ubicacion")
    @ResponseBody
    public RespuestaReporteDTO actividadesSinUbicacionInversion(ParametrosReporteDTO parametrosReporteDTO,
                                                                @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad) {
        respuestaReporteRest.agregarToken(tokenSesionSeguridad);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(parametrosReporteDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, ReportesPAController.class);
        }
        return respuestaReporteRest.post(parametro,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_GENERAR_REPORTE_ACTIVIDADES_DEL_PROYECTO_SIN_UBICACION_INVERSION,
                NHSPDDConstantes.TIPO_CORE);
    }

    // *********************Gets Vistas***********************

    /**
     * Metodo que permite consultar la vista Repo PACI
     *
     * @param tokenSesionSeguridad String que contiene el token de Sesion para la
     *                             Seguridad de la consulta
     * @param usuarioSesion        String que contiene informacion sobre el usuario
     *                             que esta
     * @param model                Modelo necesario para la consulta
     * @return pa/reportes/reportes_pa_ci
     */
    @GetMapping("/reportes_pa_ci")
    public String consultarVistaRepoPACI(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                         @ModelAttribute("usuarioSesion") String usuarioSesion, Model model) {
        ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        List<String> entidades = new ArrayList<>();
        if (listaUsuarioEntidadDTO != null && !listaUsuarioEntidadDTO.isEmpty()) {
            entidades = listaUsuarioEntidadDTO.stream().map(UsuarioEntidadDTO::getCodigoEntidad)
                    .collect(Collectors.toList());
        }

        model.addAttribute("entidadesUsuario", entidades);
        model.addAttribute("versionSeguimiento", reglaNegocioSeguimientoVal.getValor());
        return "pa/reportes/reportes_pa_ci";
    }

    /**
     * Metodo que permite consultar la vista Repo PACG
     *
     * @param tokenSesionSeguridad String que contiene el token de Sesion para la
     *                             Seguridad de la consulta
     * @param usuarioSesion        String que contiene informacion sobre el usuario
     *                             que esta
     * @param model                Modelo necesario para la consulta
     * @return ruta pa/reportes/reportes_pa_cg
     */
    @GetMapping("/reportes_pa_cg")
    public String consultarVistaRepoPACG(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                         @ModelAttribute("usuarioSesion") String usuarioSesion, Model model) {
        ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        List<String> entidades = new ArrayList<>();
        if (listaUsuarioEntidadDTO != null && !listaUsuarioEntidadDTO.isEmpty()) {
            entidades = listaUsuarioEntidadDTO.stream().map(UsuarioEntidadDTO::getCodigoEntidad)
                    .collect(Collectors.toList());
        }

        model.addAttribute("entidadesUsuario", entidades);
        model.addAttribute("versionSeguimiento", reglaNegocioSeguimientoVal.getValor());
        return "pa/reportes/reportes_pa_cg";
    }

    /**
     * Metodo que permite consultar la vista Repo PAUI
     *
     * @param tokenSesionSeguridad String que contiene el token de Sesion para la
     *                             Seguridad de la consulta
     * @param usuarioSesion        String que contiene informacion sobre el usuario
     *                             que esta
     * @param model                Modelo necesario para la consulta
     * @return ruta pa/reportes/reportes_pa_ui
     */
    @GetMapping("/reportes_pa_ui")
    public String consultarVistaRepoPAUI(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                         @ModelAttribute("usuarioSesion") String usuarioSesion, Model model) {
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        List<String> entidades = new ArrayList<>();
        if (listaUsuarioEntidadDTO != null && !listaUsuarioEntidadDTO.isEmpty()) {
            entidades = listaUsuarioEntidadDTO.stream().map(UsuarioEntidadDTO::getCodigoEntidad)
                    .collect(Collectors.toList());
        }
        ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("versionSeguimiento", reglaNegocioSeguimientoVal.getValor());
        model.addAttribute("entidadesUsuario", entidades);

        return "pa/reportes/reportes_pa_ui";
    }

    /**
     * Metodo que permite consultar la vista Repo PACT
     *
     * @param tokenSesionSeguridad String que contiene el token de Sesion para la
     *                             Seguridad de la consulta
     * @param usuarioSesion        Usuario logueado
     * @param model                Modelo necesario para la consulta
     * @return ruta pa/reportes/reportes_pa_ct
     */
    @GetMapping("/reportes_pa_ct")
    public String consultarVistaRepoPACT(
            @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
            @ModelAttribute("usuarioSesion") String usuarioSesion, Model model) {
        ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        List<String> entidades = new ArrayList<>();
        if (listaUsuarioEntidadDTO != null && !listaUsuarioEntidadDTO.isEmpty()) {
            entidades = listaUsuarioEntidadDTO.stream().map(UsuarioEntidadDTO::getCodigoEntidad)
                    .collect(Collectors.toList());
        }
        model.addAttribute("versionSeguimiento", reglaNegocioSeguimientoVal.getValor());
        model.addAttribute("entidadesUsuario", entidades);
        return "pa/reportes/reportes_pa_ct";
    }

    /**
     * Metodo que permite consultar la vista Repo PAPOAI
     *
     * @param tokenSesionSeguridad String que contiene el token de Sesion para la
     *                             Seguridad de la consulta
     * @param usuarioSesion        String que contiene informacion sobre el usuario
     *                             que esta
     * @param model                Modelo necesario para la consulta
     * @return ruta pa/reportes/reportes_pa_poai
     */
    @GetMapping("/reportes_pa_poai")
    public String consultarVistaRepoPAPOAI(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                           @ModelAttribute("usuarioSesion") String usuarioSesion, Model model) {
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        List<String> entidades = new ArrayList<>();
        if (listaUsuarioEntidadDTO != null && !listaUsuarioEntidadDTO.isEmpty()) {
            entidades = listaUsuarioEntidadDTO.stream().map(UsuarioEntidadDTO::getCodigoEntidad)
                    .collect(Collectors.toList());
        }

        model.addAttribute("entidadesUsuario", entidades);
        return "pa/reportes/reportes_pa_poai";
    }

    /**
     * Metodo que permite consultar la vista Repo PAAI
     *
     * @param tokenSesionSeguridad String que contiene el token de Sesion para la
     *                             Seguridad de la consulta
     * @param usuarioSesion        String que contiene informacion sobre el usuario
     *                             que esta
     * @param model                Modelo necesario para la consulta
     * @return ruta pa/reportes/reportes_pa_ia
     */
    @GetMapping("/reportes_pa_ia")
    public String consultarVistaRepoPAAI(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                         @ModelAttribute("usuarioSesion") String usuarioSesion, Model model) {
        ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        List<String> entidades = new ArrayList<>();
        if (listaUsuarioEntidadDTO != null && !listaUsuarioEntidadDTO.isEmpty()) {
            entidades = listaUsuarioEntidadDTO.stream().map(UsuarioEntidadDTO::getCodigoEntidad)
                    .collect(Collectors.toList());
        }

        model.addAttribute("entidadesUsuario", entidades);
        model.addAttribute("versionSeguimiento", reglaNegocioSeguimientoVal.getValor());
        return "pa/reportes/reportes_pa_ia";
    }

    /**
     * Metodo que permite consultar la vista Repo PACRP
     *
     * @param tokenSesionSeguridad String que contiene el token de Sesion para la
     *                             Seguridad de la consulta
     * @param usuarioSesion        String que contiene informacion sobre el usuario
     *                             que esta
     * @param model                Modelo necesario para la consulta
     * @return ruta pa/reportes/reportes_pa_crp
     */
    @GetMapping("/reportes_pa_crp")
    public String consultarVistaRepoPACRP(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                          @ModelAttribute("usuarioSesion") String usuarioSesion, Model model) {
        ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        List<String> entidades = new ArrayList<>();
        if (listaUsuarioEntidadDTO != null && !listaUsuarioEntidadDTO.isEmpty()) {
            entidades = listaUsuarioEntidadDTO.stream().map(UsuarioEntidadDTO::getCodigoEntidad)
                    .collect(Collectors.toList());
        }

        model.addAttribute("entidadesUsuario", entidades);
        model.addAttribute("versionSeguimiento", reglaNegocioSeguimientoVal.getValor());
        return "pa/reportes/reportes_pa_crp";
    }

    /**
     * Metodo para traer todos los pdd
     *
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/get_pa_all_select_pdd")
    @ResponseBody
    public GenericoDTO getPaAllSelectPdd() {
        PddDTO pdd = new PddDTO();
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pdd);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        return listaGenericoRepo.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_ALL_PA_SELECT_PDD, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo para traer las versiones
     *
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/get-pa-select-version")
    @ResponseBody
    public GenericoDTO getPaSelectVersion() {
        GenericoDTO genericoDTO = new GenericoDTO();
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(genericoDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        return listaGenericoRepo.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_VERSION, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo para traer las entidades
     *
     * @param tokenSesionSeguridad String que contiene el token de Sesion para la
     *                             Seguridad de la consulta
     * @param idArgumento          Long que contiene el id del Argumento para
     *                             filtrar la consulta
     * @param idPlanificacion      Long que contiene el id de planificacion para
     *                             filtrar la consulta
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/get-pa-select-entidades/{idArgumento}/{idPlanificacion}")
    @ResponseBody
    public GenericoDTO getPaSelectEntidad(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                          @PathVariable("idArgumento") Long idArgumento, @PathVariable("idPlanificacion") Long idPlanificacion) {
        listaGenericoRepo.agregarToken(tokenSesionSeguridad);
        return listaGenericoRepo.get("/pareporte/get-pa-select-entidades/" + idArgumento + "/" + idPlanificacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Realiza consumo de servicio para detectar si una entidad tiene planificacion
     * vigente POAI
     *
     * @param codigoEntidad codigo entidad a filtrar
     * @return generico con lista de resultados obtenidos
     */
    private GenericoDTO obtenerListaPlanificacionesVigentesPOAI(String codigoEntidad, Long anio) {
        return listaGenericoRepo.get("/pareporte/planificaciones_vigentes_poai/" + codigoEntidad + "/" + anio,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo para traer las entidades ultima version
     *
     * @param tokenSesionSeguridad String que contiene el token de Sesion para la
     *                             Seguridad de la consulta
     * @param idArgumento          Long que contiene el id del Argumento para
     *                             filtrar la consulta
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/get-pa-select-entidades_ultima_version/{idArgumento}")
    @ResponseBody
    public GenericoDTO getPaSelectEntidad(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                          @PathVariable("idArgumento") Long idArgumento) {
        listaGenericoRepo.agregarToken(tokenSesionSeguridad);
        return listaGenericoRepo.get("/pareporte/get-pa-select-entidades_ultima_version/" + idArgumento,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que trae el tema transversal
     *
     * @param idPlanDesarrollo Long que contiene el identificador del plan de
     *                         desarrollo
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/get-pa-select-temaTransversal/{idPlanDesarrollo}")
    @ResponseBody
    public GenericoDTO getPaSelectTemaTransversal(@PathVariable("idPlanDesarrollo") Long idPlanDesarrollo) {
        return listaGenericoRepo.get("/pareporte/get-pa-select-temaTransversal/" + idPlanDesarrollo,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que trae las entidades transversal
     *
     * @param idTema          Long que contiene el identificador del tema
     * @param idPlanificacion Long que contiene el id de planificacion para filtrar
     *                        la consulta
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/get-pa-select-entidadTransversal/{idTema}/{idPlanificacion}")
    @ResponseBody
    public GenericoDTO getPaSelectEntidadTransversal(@PathVariable("idTema") Long idTema,
                                                     @PathVariable("idPlanificacion") Long idPlanificacion) {
        return listaGenericoRepo.get("/pareporte/get-pa-select-entidadTransversal/" + idTema + "/" + idPlanificacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que trae las entidades transversal para seguimiento
     *
     * @param idTema          Long que contiene el identificador del tema
     * @param idPlanificacion Long que contiene el id de planificacion para filtrar
     *                        la consulta
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/get-pa-select-entidadTransversal-seg/{idTema}/{idPlanificacion}")
    @ResponseBody
    public GenericoDTO getPaSelectEntidadTransversalSeg(@PathVariable("idTema") Long idTema,
                                                        @PathVariable("idPlanificacion") Long idPlanificacion) {
        return listaGenericoRepo.get(
                "/pareporte/get-pa-select-entidadTransversal-seg/" + idTema + "/" + idPlanificacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que trae el transversal
     *
     * @param idTema Long que contiene el identificador del tema
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/get-pa-select-transversal-idTema/{idTema}")
    @ResponseBody
    public GenericoDTO getPaSelectEntidadIdTema(@PathVariable("idTema") Long idTema) {
        return listaGenericoRepo.get("/pareporte/get-pa-select-transversal-idTema/" + idTema,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que trae los grupos etarios
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene la
     *                          informacion para filtrar la consulta
     * @return una Respuesta con la informacion correspondiente
     */
    @PostMapping("/get-pa-select-grupos-etarios-front")
    @ResponseBody
    public GenericoDTO getPaSelectGruposEtariosFront(ReportesParamsDTO reportesParamsDTO) {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvPoblacionDTO> poblacionDTO = obtenerGruposEtariosFront(reportesParamsDTO.getCodigoEntidad(),
                reportesParamsDTO.getIdProyecto(), reportesParamsDTO.getIdPdd());
        respuesta.setLstObjectsDTO(new ArrayList<>(poblacionDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener los grupos Etarios Front
     *
     * @param idEntidad       String que contiene la información de la entidad
     * @param idProyInversion String que contiene el identificador del proyecto de
     *                        inversion
     * @param idPdd           Long que contiene el identificador de pdd
     * @return una lista con idsPoblacion
     */
    public List<BpProyInvPoblacionDTO> obtenerGruposEtariosFront(String idEntidad, String idProyInversion, Long idPdd) {
        TypeReference<List<BpProyInvPoblacionDTO>> typeReferenceLstProyPoblacion = new TypeReference<List<BpProyInvPoblacionDTO>>() {
        };
        TypeReference<List<BpProyectoInversionDTO>> typeReferenceListBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        if (!idProyInversion.equals("0")) {
            GenericoDTO genericoGrEtario = listaGenericoRepo.get(
                    "/pareporte/get-pa-select-grupoEtario/" + idProyInversion,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            return mapper.convertValue(genericoGrEtario.getLstObjectsDTO(), typeReferenceLstProyPoblacion);
        } else {
            TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
            };
            String[] entidadesList;
            if (idEntidad.equals("-2")) {
                // Consumir ws de todas las entidades distritales y obtener ese valor en la
                // variable entidadesList
                GenericoDTO entidadDistrital = getEntidadesDistritales();

                if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                    List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                            typeReferenceListEntidadDTO);
                    entidadesList = new String[entidades.size()];
                    entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                            .toArray(entidadesList);
                } else {
                    entidadesList = new String[0];
                }

            } else if (idEntidad.equals("-1")) {
                GenericoDTO alcaldiasEntidades = getEntidadesAlcaldias();

                if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                    List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                            typeReferenceListEntidadDTO);
                    entidadesList = new String[entidades.size()];
                    entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                            .toArray(entidadesList);
                } else {
                    entidadesList = new String[0];
                }
                // Consumir ws de todas las alcaldias y obtener ese valor en la variable
                // entidadesList

            } else {
                entidadesList = idEntidad.split(";");
            }
            FiltroProyectoInversionDTO request = new FiltroProyectoInversionDTO();
            List<BpProyInvPoblacionDTO> idsPoblacion = new ArrayList<>();
            for (String entidad : entidadesList) {
                request.setCodigoEntidad(entidad);
                request.setIdPLanDesarrollo(idPdd);
                String parametro = "";
                try {
                    parametro = mapper.writeValueAsString(request);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.CONSULTAR_PROYECTO_INVERSION_REPORTES_PA, NHSPDDConstantes.TIPO_CORE);
                List<Long> idsProyectos = mapper
                        .convertValue(genericoproyectos.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO)
                        .stream()
                        .mapToLong(BpProyectoInversionDTO::getIdProyInversion).boxed().collect(Collectors.toList());

                for (Long idProyInversionFor : idsProyectos) {
                    // Consultar grupos etarios
                    GenericoDTO genericoGrEtario = listaGenericoRepo.get(
                            "/pareporte/get-pa-select-grupoEtario/" + idProyInversionFor,
                            new ParameterizedTypeReference<GenericoDTO>() {
                            }, NHSPDDConstantes.TIPO_CORE);

                    idsPoblacion.addAll(new ArrayList<>(
                            mapper.convertValue(genericoGrEtario.getLstObjectsDTO(), typeReferenceLstProyPoblacion)));
                }

            }
            idsPoblacion = new ArrayList<>(idsPoblacion.stream()
                    .collect(Collectors.toConcurrentMap(BpProyInvPoblacionDTO::getIdLsEtario, Function.identity(),
                            (p, q) -> p))
                    .values());
            return idsPoblacion;
        }

    }

    /**
     * Metodo que trae los grupo etario
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto
     *                            de inversion
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/get-pa-select-grupoEtario/{idProyectoInversion}")
    @ResponseBody
    public GenericoDTO getPaSelectGrupoEtario(@PathVariable("idProyectoInversion") Long idProyectoInversion) {
        return listaGenericoRepo.get("/pareporte/get-pa-select-grupoEtario/" + idProyectoInversion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que tare los grupo etario por id ls Etario
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto
     *                            de inversion
     * @param idLsEtario          Long que representa el identificador del argumento
     *                            de lista simple de grupo etario
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/get-pa-select-grupoEtario-idlsetario/{idProyectoInversion}/{idLsEtario}")
    @ResponseBody
    public GenericoDTO getPaSelectGrupoEtarioIdlsetario(@PathVariable("idProyectoInversion") Long idProyectoInversion,
                                                        @PathVariable("idLsEtario") Long idLsEtario) {
        return listaGenericoRepo.get(
                "/pareporte/get-pa-select-grupoEtario-idlsetario/" + idProyectoInversion + "/" + idLsEtario,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que trae el equipamiento por id plan de desarrollo
     *
     * @param idPlanDesarrollo Long que contiene el identificador del plan de
     *                         desarrollo
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/get-pa-select-equipamientoIdPlanDesarrollo/{idPlanDesarrollo}")
    @ResponseBody
    public GenericoDTO getPaSelectEquipamientoPlanDesarrollo(@PathVariable("idPlanDesarrollo") Long idPlanDesarrollo) {
        return listaGenericoRepo.get("/pareporte/get-pa-select-equipamientoIdPlanDesarrollo/" + idPlanDesarrollo,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que trae las entidades equipamiento planificacion
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene la
     *                          informacion para filtrar la consulta
     * @return una lista con la informacion correspondiente
     */
    @PostMapping("/get-pa-select-entidadEquipamientoPlanificacion")
    @ResponseBody
    public GenericoDTO getPaSelectEntidadPorEquipamientoPlanificacion(ReportesParamsDTO reportesParamsDTO) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(reportesParamsDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        return listaGenericoRepo.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_ENTIDAD_EQUIPAMIENTO_PLANIFICACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que trae las entidades equipamiento
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene la
     *                          informacion para filtrar la consulta
     * @return una lista con la informacion correspondiente
     */
    @PostMapping("/get-pa-select-entidadIdEquipamiento")
    @ResponseBody
    public GenericoDTO getPaSelectEntidadPorIdEquipamiento(ReportesParamsDTO reportesParamsDTO) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(reportesParamsDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        return listaGenericoRepo.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_ENTIDAD_ID_EQUIPAMIENTO, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene las versiones/validaciones, por idPlanificaicon, codigo entidad
     *
     * @param idArgumento     Id regla para filtrar
     * @param idPlanificacion Planificacion para filtrar
     * @param codigoEntidad   String que contiene el codigo de Entidad para realizar
     *                        la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getVersionReporte(String idArgumento, String idPlanificacion, String codigoEntidad) {
        return listaGenericoRepo.get(
                "/pareporte/get-pa-version-reportes/" + idArgumento + "/" + idPlanificacion + "/" + codigoEntidad,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene las versiones/validaciones, por idPlanificaicon
     *
     * @param idArgumento     id regla para filtrar
     * @param idPlanificacion planificacion para filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getVersionReportePlanificacion(String idArgumento, String idPlanificacion) {
        return listaGenericoRepo.get(
                "/pareporte/get-pa-version-reportes-idPlanificacion/" + idArgumento + "/" + idPlanificacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene las la lista simple para cambio pie de pagina
     *
     * @param version id referente a la version seleccionada en el filtro
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public ArgumentoListaSimpleDTO getObtenerListaSimplePorId(Long version) {
        return listaSimpleRest.get("/pareporte/argumento_lista_simple/obtener_por_id/" + version,
                new ParameterizedTypeReference<ArgumentoListaSimpleDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene las planificaciones-entidad
     *
     * @param codigoEntidad    String que contiene el codigo de Entidad del Usuario
     *                         para realizar la consulta
     * @param idPlanDesarrollo Long con el identificador del plan de desarrollo
     * @param vigencia         Long que contiene la información de la vigencia
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getVplanificacionEntidadCodigoPlanVigencia(String codigoEntidad, Long idPlanDesarrollo,
                                                                  Long vigencia) {
        return listaGenericoRepo.get(
                "/pareporte/get-pa-vplanificacion-entidad/" + codigoEntidad + "/" + idPlanDesarrollo + "/" + vigencia,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene las versiones/validaciones, ejecución realizada para años anteriores
     * por entidad, plan de desarrollo y vigencia
     *
     * @param codigoEntidad    codigo de entidad para filtrar
     * @param idPlanDesarrollo plan de desarrollo para filtrar
     * @param vigencia         vigencia para filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getVTipoValidacionPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo,
                                                              Long vigencia) {
        return listaGenericoRepo.get(
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_V_TIPO_VALIDACION_CODIGO_PLAN_VIGENCIA_SV + codigoEntidad
                        + "/" + idPlanDesarrollo + "/" + vigencia,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene las versiones/validaciones, ejecución realizada para años anteriores
     * por entidad y plan de desarrollo
     *
     * @param codigoEntidad    codigo de entidad para filtrar
     * @param idPlanDesarrollo plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getVTipoValidacionPorCodigoEntidadPDD(String codigoEntidad, Long idPlanDesarrollo) {
        return listaGenericoRepo.get(
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_V_TIPO_VALIDACION_CODIGO_PLAN_VIGENCIA_PDD_ENTIDAD_SV
                        + codigoEntidad + "/" + idPlanDesarrollo,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene las panificacion version validacion
     *
     * @param codigoEntidad    String que contiene el codigo de Entidad del Usuario
     *                         para realizar la consulta
     * @param idPlanDesarrollo Long que contiene el identificador del plan de
     *                         desarrollo
     * @param idLsProceso      Long contiene el idLsProceso para filtrar la consulta
     * @param vigencia         Long que contiene la información de la vigencia
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getVplanificacionVersionValidacion(String codigoEntidad, Long idPlanDesarrollo, Long idLsProceso,
                                                          Long vigencia) {
        return listaGenericoRepo.get(
                "/pareporte/get-pa-vplanificacion-version-validacion/" + codigoEntidad + "/" + idPlanDesarrollo + "/"
                        + idLsProceso + "/" + vigencia,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene las versiones/validaciones, ejecución realizada para años anteriores
     *
     * @param codigoEntidad    codigo de entidad para filtrar
     * @param idPlanDesarrollo plan de desarrollo para filtrar
     * @param idPlanificacion  planificacion para filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getVplanificacionVersionValidacionEntidadPdd(String codigoEntidad, Long idPlanDesarrollo,
                                                                    Long idPlanificacion) {
        return listaGenericoRepo.get(
                "/pareporte/get-pa-vplanificacion-version-validacion-entidad-pdd/" + codigoEntidad + "/"
                        + idPlanDesarrollo + "/" + idPlanificacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene las versiones/validaciones, ejecución realizada para años anteriores
     * a la reprogramación
     *
     * @param codigoEntidad    codigo de entidad para filtrar
     * @param idPlanDesarrollo plan de desarrollo para filtrar
     * @param idPlanificacion  planificacion para filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getVplanificacionVersionValidacionEntidadPddReprogramacion(String codigoEntidad,
                                                                                  Long idPlanDesarrollo, Long idPlanificacion) {
        return listaGenericoRepo.get(
                "/pareporte/get-pa-vplanificacion-version-validacion-reporgramacion-entidad-pdd/" + codigoEntidad + "/"
                        + idPlanDesarrollo + "/" + idPlanificacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene las planificaciones version validacion diferentes de seguimiento
     *
     * @param codigoEntidad    String que contiene el codigo de Entidad del Usuario
     *                         para realizar la consulta
     * @param idPlanDesarrollo Long con el identificador del plan de desarrollo
     * @param idLsProceso      Long contiene el idLsProceso para filtrar la consulta
     * @param vigencia         Long que contiene la información de la vigencia
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getVplanificacionVersionValidacionDiferenteSeguimiento(String codigoEntidad,
                                                                              Long idPlanDesarrollo, Long idLsProceso, Long vigencia) {
        return listaGenericoRepo.get(
                "/pareporte/get-pa-vplanificacion-version-validacion-seguimiento/" + codigoEntidad + "/"
                        + idPlanDesarrollo + "/" + idLsProceso + "/" + vigencia,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene las versiones/validaciones APERTURA de la vista
     * V_PLANIFICACION_ENTIDAD
     *
     * @param vPlanificacionesEntidadDTO objeto de tipo VPlanificacionesEntidadDTO
     *                                   que contiene la informacion necesaria para
     *                                   filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getVplanificacionAperturaVigencia(VPlanificacionesEntidadDTO vPlanificacionesEntidadDTO) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(vPlanificacionesEntidadDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        return listaGenericoRepo.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_V_PLANIFICAION_APERTURA, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene las VPlanificacion apertura por Entidad PDD Anio
     *
     * @param vPlanificacionesEntidadDTO objeto de tipo VPlanificacionesEntidadDTO
     *                                   que contiene la informacion necesaria para
     *                                   filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getVPlanificacionAperturaPorEntidadPDDAnio(
            VPlanificacionesEntidadDTO vPlanificacionesEntidadDTO) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(vPlanificacionesEntidadDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        return listaGenericoRepo.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_VALIDACION_CODIGO_PLAN_VIGENCIA_SV,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene las Vplanificacion Entidad Codigo Plan
     *
     * @param codigoEntidad    String que contiene el codigo de Entidad del Usuario
     *                         para realizar la consulta
     * @param idPlanDesarrollo Long que contiene el identificador del plan de
     *                         desarrollo
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getVplanificacionEntidadCodigoPlan(String codigoEntidad, Long idPlanDesarrollo) {
        return listaGenericoRepo.get(
                "/pareporte/get-pa-vplanificacion-entidad-plan/" + codigoEntidad + "/" + idPlanDesarrollo,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene Entidades Distritales
     *
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getEntidadesDistritales() {
        return listaGenericoRepo.get(
                NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_DE_ENTIDADES_CLASIFICADAS_QUE_NO_SEAN_ALCALDIA_LOCAL,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene Entidades Alcaldias
     *
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getEntidadesAlcaldias() {
        return listaGenericoRepo.get(
                NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_ENTIDADES_ALCALDIAS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene Entidades Distritales por Equipamiento
     *
     * @param parametrosReporteDTO Objeto con datos enviados por formulario
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getEntidadesDistritalesPorEquipamiento(ReportesParamsDTO parametrosReporteDTO) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(parametrosReporteDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        return listaGenericoRepo.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODAS_ENTIDADES_DISTRITALES_POR_EQUIPAMIENTO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene Entidades Alcaldias por Equipamiento
     *
     * @param parametrosReporteDTO Objeto con datos enviados por formulario
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getEntidadesAlcaldiasPorEquipamiento(ReportesParamsDTO parametrosReporteDTO) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(parametrosReporteDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        return listaGenericoRepo.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_ENTIDADES_ALCALDIAS_EQUIPAMIENTO,
                NHSPDDConstantes.TIPO_CORE);
    }

    // Entidades Distritales y Alcaldias para Tema Transversal

    /**
     * Obtiene Entidades Distritales para Tema Transversal
     *
     * @param temaTransversal Lista de temas transversales
     * @param idPdd           Long que representa el identificador correspondiente
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getEntidadesDistritalesTemaTransversal(List<Long> temaTransversal, Long idPdd) {
        GenericoDTO genericoDTO = new GenericoDTO();
        genericoDTO.setLstObjectsDTO(new ArrayList<>(temaTransversal));
        genericoDTO.setIdPlanDesarrollo(idPdd);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(genericoDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        return listaGenericoRepo.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_DE_ENTIDADES_DISTRITALES_TRANSVERSALES,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene Entidades Alcaldias para Tema Transversal
     *
     * @param temaTransversal Lista de temas transversales
     * @param idPdd           Long que representa el identificador correspondiente
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getEntidadesAlcaldiasTemaTransversal(List<Long> temaTransversal, Long idPdd) {
        GenericoDTO genericoDTO = new GenericoDTO();
        genericoDTO.setLstObjectsDTO(new ArrayList<>(temaTransversal));
        genericoDTO.setIdPlanDesarrollo(idPdd);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(genericoDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        return listaGenericoRepo.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_DE_ALCALDIAS_DISTRITALES_TRANSVERSALES,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtiene Todas las Entidades para Tema Transversal
     *
     * @param temaTransversal Lista de temas transversales
     * @param idPdd           Long que representa el identificador correspondiente
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getTodasEntidadesTemaTransversal(List<Long> temaTransversal, Long idPdd) {
        GenericoDTO genericoDTO = new GenericoDTO();
        genericoDTO.setLstObjectsDTO(new ArrayList<>(temaTransversal));
        genericoDTO.setIdPlanDesarrollo(idPdd);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(genericoDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        return listaGenericoRepo.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_ENTIDADES_TRANSVERSALES,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtener todas entidades tema transversal
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene la
     *                          informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    @PostMapping("/obtener_todas_entidades_tema_transversal")
    @ResponseBody
    public GenericoDTO getEntidadesTodasTemaTransversal(ReportesParamsDTO reportesParamsDTO) {
        return getTodasEntidadesTemaTransversal(Arrays.stream(reportesParamsDTO.getIdTemaTransversal().split(","))
                .map(s -> Long.parseLong(s.trim())).collect(Collectors.toList()), reportesParamsDTO.getIdPdd());
    }

    /**
     * Query que obtiene todas las entidades por una respectiva asociación y sector
     * - TODAS LAS ALCALDIAS
     *
     * @param sector Sector a consultar
     * @return lista de entidades encontradas
     */
    public GenericoDTO getEntidadAlcaldiasPorClasificacionSector(@PathVariable("sector") String sector) {
        return listaGenericoRepo.get("/pareporte/get-entidad-clasificacion-sector/" + sector,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Query que obtiene todas las entidades por una respectiva asociación y sector
     * - TODAS LAS DISTRITALES
     *
     * @param sector Sector a consultar
     * @return lista de entidades encontradas
     */
    public GenericoDTO getEntidadDistritalesPorClasificacionSector(@PathVariable("sector") String sector) {
        return listaGenericoRepo.get("/pareporte/get-entidad-clasificacion-sector-distritales/" + sector,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que permite obtener todas las entidades por medio de la politica
     * publica y el pdd
     *
     * @param politicaPublica Lista de politicas publicas a consultar
     * @param idPdd           Lista de politicas publicas a consultar
     * @return una lista de entidades
     */
    public GenericoDTO getTodasEntidadesPorPoliticaPublicaIdPdd(List<Long> politicaPublica, Long idPdd) {
        GenericoDTO genericoDTO = new GenericoDTO();
        genericoDTO.setLstObjectsDTO(new ArrayList<>(politicaPublica));
        genericoDTO.setIdPlanDesarrollo(idPdd);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(genericoDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        return listaGenericoRepo.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_ENTIDADES_POR_POLITICA_PUBLICA_ID_PDD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo general para la exportación de reportes
     *
     * @param reporteDTO parametros necesarios para el reporte
     * @return un objeto de tipo RespuestaReporteDTO que contiene una respuesta de
     * exito o fracaso
     */
    public RespuestaReporteDTO genericoReportesPA(RespuestaReporteDTO reporteDTO) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(reporteDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        return respuestaReporteRest.post(parametro, new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_PA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo general para obtener las fechas de corte y pasarlas como parametro
     *
     * @param idPlanificacion planificación para obtener fecha corte
     * @return un objeto de tipo PaAfsPlanificacionDTO que contiene fecha corte
     */
    public PaAfsPlanificacionDTO obtenerFechaCorteReportes(@PathVariable("idPlanificacion") Long idPlanificacion) {
        return respuestaPlanificacion.get(
                NHSPDDConstantes.PETICION_PA_REPORTE_OBTENER_FECHA_CORTE_REPORTES_PA + idPlanificacion,
                new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo general para obtener las fechas de corte de plan apertura
     *
     * @param idPlanificacion planificación para obtener fecha corte
     * @return un objeto de tipo PaAfsPlanAperturaDTO que contiene fecha corte
     */
    public PaAfsPlanAperturaDTO obtenerFechaCorteReporteApertura(
            @PathVariable("idPlanificacion") Long idPlanificacion) {
        return respuestaApertura.get(
                NHSPDDConstantes.PETICION_PA_REPORTE_OBTENER_FECHA_CORTE_APERTURA_PA + idPlanificacion,
                new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo general para obtener las fechas de corte de plan validacion
     *
     * @param idPlanificacion planificación para obtener fecha corte
     * @return un objeto de tipo PaAfsPlanAperturaDTO que contiene fecha corte
     */
    public PaAfsPlanValidacionDTO obtenerFechaCorteReporteValidacion(
            @PathVariable("idPlanificacion") Long idPlanificacion) {
        return respuestaValidacion.get(
                NHSPDDConstantes.PETICION_PA_REPORTE_OBTENER_FECHA_CORTE_VALIDACION_PA + idPlanificacion,
                new ParameterizedTypeReference<PaAfsPlanValidacionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtener reportes ubicacion inversion
     *
     * @param parametrosReporteDTO Objeto con datos enviados por formulario
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws ParseException excepcion conversion de fechas
     */
    @PostMapping("/obtener_reportes_ubicacion_inversion")
    @ResponseBody
    public RespuestaReporteDTO actividadesSinUbicacionInversion(
            @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
            ReportesParamsDTO parametrosReporteDTO)
            throws ParseException {
        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
                break;
            }
        }
        String usuarioSolicitud = null;
        if (!esAdmin) {
            usuarioSolicitud = usuarioSesion;
        }
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";
        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        String version = String.valueOf(parametrosReporteDTO.getVersion());
        String fechaReporte = String.valueOf(parametrosReporteDTO.getFechaReporte());
        String idEntidad = parametrosReporteDTO.getCodigoEntidad();
        String valorReporte = parametrosReporteDTO.getSelectReporte();
        String filtrosUtilizados = "UIENT_" + idPdd + "_" + parametrosReporteDTO.getYear() + "_" + version
                + "_" + fechaReporte + "_" + idEntidad + "_" + parametrosReporteDTO.getIdProyecto() + "_"
                + parametrosReporteDTO.getLocalizacion() + "_" + parametrosReporteDTO.getLocalidad() + "_"
                + parametrosReporteDTO.getDepartamento() + "_" + parametrosReporteDTO.getMunicipio();
        StringBuilder planApertura = new StringBuilder();

        StringBuilder validacion = new StringBuilder();

        String[] entidadesList;

        TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };

        if (idEntidad.equals("-2")) {
            // Consumir ws de todas las entidades distritales y obtener ese valor en la
            // variable entidadesList
            GenericoDTO entidadDistrital = getEntidadesDistritales();
            if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }

        } else if (idEntidad.equals("-1")) {
            GenericoDTO alcaldiasEntidades = getEntidadesAlcaldias();
            if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }
            // Consumir ws de todas las alcaldias y obtener ese valor en la variable
            // entidadesList

        } else {
            entidadesList = idEntidad.split(";");
        }

        TypeReference<List<VPlanificacionesEntidadDTO>> typeReferenceVplanDto = new TypeReference<List<VPlanificacionesEntidadDTO>>() {
        };
        String concatenadorApertura = "";
        String concatenadorValidacion2 = "";

        boolean planificacionVigente = false;

        ReglaNegocioLsDTO reglaNegocioSeguimiento = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioActualizacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        // Si es diferente a Ultima Versión Oficial
        if (!version.equals("-1")) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoApertura = getVersionReporte(version, fechaReporte, entidad);

                if (genericoApertura.getLstObjectsDTO() != null && !genericoApertura.getLstObjectsDTO().isEmpty()) {
                    if (!Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                        TypeReference<List<PaAfsPlanAperturaDTO>> typeListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                        };
                        List<PaAfsPlanAperturaDTO> planAperturaDTOList = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanAperturaDTO);
                        planApertura.append(concatenadorApertura).append(planAperturaDTOList.get(0).getIdApertura());
                        if (!planificacionVigente) {
                            planificacionVigente = planAperturaDTOList.get(0).getEstado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO);
                        }
                        concatenadorApertura = ",";
                        if (!Long.valueOf(version).equals(reglaNegocioActualizacion.getValor())) {
                            VPlanificacionesEntidadDTO objPlanEntidad = new VPlanificacionesEntidadDTO();
                            objPlanEntidad.setCodigoEntidad(planAperturaDTOList.get(0).getCodigoEntidad());
                            objPlanEntidad.setIdPlanDesarrollo(planAperturaDTOList.get(0).getIdPlanDesarrollo());
                            objPlanEntidad.setFecha(planAperturaDTOList.get(0).getFechaCierre());
                            objPlanEntidad.setVigencia(planAperturaDTOList.get(0).getVigencia());
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion2 = ",";
                                }
                            }
                        } else {
                            GenericoDTO versionProRepro = getVplanificacionVersionValidacion(entidad,
                                    Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                    planAperturaDTOList.get(0).getVigenciaPlanificacion());
                            List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                    .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                            for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                concatenadorValidacion2 = ",";
                            }
                        }
                    } else {
                        TypeReference<List<PaAfsPlanValidacionDTO>> typeListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
                        };
                        List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTOS = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanValidacionDTO);
                        validacion.append(concatenadorValidacion2)
                                .append(paAfsPlanValidacionDTOS.get(0).getIdValidacion());
                        if (!planificacionVigente) {
                            planificacionVigente = paAfsPlanValidacionDTOS.get(0).getValidado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO);
                        }
                        concatenadorValidacion2 = ",";
                        GenericoDTO versionProRepro = getVplanificacionVersionValidacionDiferenteSeguimiento(entidad,
                                Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                paAfsPlanValidacionDTOS.get(0).getVigenciaPlanificacion());
                        List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                        for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                            planApertura.append(concatenadorApertura).append(objValidacion.getIdValidacion());
                            concatenadorApertura = ",";
                        }
                    }
                }
            }
        }
        SimpleDateFormat formatoFechaCorte = new SimpleDateFormat("dd/MM/yyyy");
        Date fechaCorteUltima = null;
        String fechaCorte = null;
        // Ultima Versión Oficial y año diferente a all
        String concatenadorValidacion = "";
        if (version.equals("-1") && parametrosReporteDTO.getYear() != 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlanVigencia(entidad, Long.valueOf(idPdd),
                        parametrosReporteDTO.getYear());

                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            PaAfsPlanValidacionDTO fechaCorteValidacion = obtenerFechaCorteReporteValidacion(
                                    objPlanEntidad.getIdValidacion());
                            if (fechaCorteUltima != null && formatoFechaCorte
                                    .parse(fechaCorteValidacion.getFechaPlanificacionFormatReportes())
                                    .after(fechaCorteUltima)) {
                                fechaCorteUltima = formatoFechaCorte
                                        .parse(fechaCorteValidacion.getFechaPlanificacionFormatReportes());
                                fechaCorte = fechaCorteValidacion.getFechaPlanificacionFormatReportes();
                            } else if (fechaCorteUltima == null) {
                                fechaCorteUltima = formatoFechaCorte
                                        .parse(fechaCorteValidacion.getFechaPlanificacionFormatReportes());
                                fechaCorte = fechaCorteValidacion.getFechaPlanificacionFormatReportes();
                            }
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            PaAfsPlanAperturaDTO fechaCorteApertura = obtenerFechaCorteReporteApertura(
                                    objPlanEntidad.getIdValidacion());
                            if (fechaCorteUltima != null && formatoFechaCorte
                                    .parse(fechaCorteApertura.getFechaFormatReportes()).after(fechaCorteUltima)) {
                                fechaCorteUltima = formatoFechaCorte.parse(fechaCorteApertura.getFechaFormatReportes());
                                fechaCorte = fechaCorteApertura.getFechaFormatReportes();
                            } else if (fechaCorteUltima == null) {
                                fechaCorteUltima = formatoFechaCorte.parse(fechaCorteApertura.getFechaFormatReportes());
                                fechaCorte = fechaCorteApertura.getFechaFormatReportes();
                            }
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }
        // Ultima Versión Oficial y año igual a all
        if (version.equals("-1") && parametrosReporteDTO.getYear() == 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlan(entidad, Long.valueOf(idPdd));

                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            PaAfsPlanValidacionDTO fechaCorteValidacion = obtenerFechaCorteReporteValidacion(
                                    objPlanEntidad.getIdValidacion());
                            if (fechaCorteUltima != null && formatoFechaCorte
                                    .parse(fechaCorteValidacion.getFechaPlanificacionFormatReportes())
                                    .after(fechaCorteUltima)) {
                                fechaCorteUltima = formatoFechaCorte
                                        .parse(fechaCorteValidacion.getFechaPlanificacionFormatReportes());
                                fechaCorte = fechaCorteValidacion.getFechaPlanificacionFormatReportes();
                            } else if (fechaCorteUltima == null) {
                                fechaCorteUltima = formatoFechaCorte
                                        .parse(fechaCorteValidacion.getFechaPlanificacionFormatReportes());
                                fechaCorte = fechaCorteValidacion.getFechaPlanificacionFormatReportes();
                            }

                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            PaAfsPlanAperturaDTO fechaCorteApertura = obtenerFechaCorteReporteApertura(
                                    objPlanEntidad.getIdValidacion());
                            if (fechaCorteUltima != null && formatoFechaCorte
                                    .parse(fechaCorteApertura.getFechaFormatReportes()).after(fechaCorteUltima)) {
                                fechaCorteUltima = formatoFechaCorte.parse(fechaCorteApertura.getFechaFormatReportes());
                                fechaCorte = fechaCorteApertura.getFechaFormatReportes();
                            } else if (fechaCorteUltima == null) {
                                fechaCorteUltima = formatoFechaCorte.parse(fechaCorteApertura.getFechaFormatReportes());
                                fechaCorte = fechaCorteApertura.getFechaFormatReportes();
                            }
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }

        if (StringUtils.isEmpty(validacion.toString())) {
            validacion.append("-1");
        }

        if (StringUtils.isEmpty(planApertura.toString())) {
            planApertura.append("-1");
        }

        // Filtro por proyecto
        StringBuilder proyectosInversionConcatenados = new StringBuilder();
        if (!parametrosReporteDTO.getIdProyecto().equals("0")) {
            proyectosInversionConcatenados.append(parametrosReporteDTO.getIdProyecto());
        } else {
            FiltroProyectoInversionDTO request = new FiltroProyectoInversionDTO();
            String parametro = "";
            TypeReference<List<BpProyectoInversionDTO>> typeReferenceListBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
            };
            concatenadorApertura = "";
            for (String entidad : entidadesList) {
                request.setCodigoEntidad(entidad);
                request.setIdPLanDesarrollo(parametrosReporteDTO.getIdPdd());
                try {
                    parametro = mapper.writeValueAsString(request);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.CONSULTAR_PROYECTO_INVERSION_REPORTES_PA, NHSPDDConstantes.TIPO_CORE);
                List<Long> idsProyectos = mapper
                        .convertValue(genericoproyectos.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO)
                        .stream()
                        .mapToLong(BpProyectoInversionDTO::getIdProyInversion).boxed().collect(Collectors.toList());
                for (Long idProyInversion : idsProyectos) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                    concatenadorApertura = ",";
                }

            }
        }

        // Se valida que existe el proyecto de validación o de apertura
        if ((!validacion.toString().equals("-1") || !planApertura.toString().equals("-1")) && !planificacionVigente) {
            StringBuilder proyectosAux = proyectosInversionConcatenados;
            proyectosInversionConcatenados = new StringBuilder();
            ReportesParamsDTO request = new ReportesParamsDTO();
            String parametro = "";
            TypeReference<List<Long>> typeReferenceListIdProyectoInversion = new TypeReference<List<Long>>() {
            };
            concatenadorApertura = "";
            for (String entidad : entidadesList) {
                request.setCodigoEntidad(entidad);
                request.setIdPdd(parametrosReporteDTO.getIdPdd());
                if (Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                    request.setPlanValidacion(validacion.toString());
                } else {
                    request.setPlanApertura(planApertura.toString());
                }
                request.setProyectoConcat(proyectosAux.toString().replace(",", ";"));
                try {
                    parametro = mapper.writeValueAsString(request);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.OBTENER_PROYECTOS_HISTORICOS_UBICACION_DE_LA_INVERSION,
                        NHSPDDConstantes.TIPO_CORE);
                List<Long> idsProyectos = mapper.convertValue(genericoproyectos.getLstObjectsDTO(),
                        typeReferenceListIdProyectoInversion);
                for (Long idProyInversion : idsProyectos) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                    concatenadorApertura = ",";
                }

            }
        }

        // Obtener fecha de corte
        if (!version.equals("-1")) {
            PaAfsPlanificacionDTO fechaCorteReporte = obtenerFechaCorteReportes(parametrosReporteDTO.getFechaReporte());
            fechaCorte = fechaCorteReporte.getFechaReporte();
        }

        Integer localizacion = null;
        String localidad = parametrosReporteDTO.getLocalidad();
        String departamento = StringUtils.isEmpty(parametrosReporteDTO.getDepartamento()) ? ""
                : parametrosReporteDTO.getDepartamento().split(";")[1];
        String municipio = parametrosReporteDTO.getMunicipio().equals("0")
                || parametrosReporteDTO.getMunicipio().isEmpty() ? ""
                : parametrosReporteDTO.getMunicipio().split(";")[1];
        // Filtro de localidades
        if (parametrosReporteDTO.getLocalizacion().equalsIgnoreCase("distrital")) {
            localizacion = 0;
        } else if (parametrosReporteDTO.getLocalizacion().equalsIgnoreCase("especial")) {
            localizacion = -1;
        }
        // Llenar Parametros procedimiento SP_REPOUI_01_ENTIDAD y
        // SP_REPOUI_02_LOCALIZACION
        parametrosReporteDTO.setPlanApertura(planApertura.toString());
        parametrosReporteDTO.setPlanValidacion(validacion.toString());
        parametrosReporteDTO.setProyectoConcat(proyectosInversionConcatenados.toString());
        parametrosReporteDTO.setLocalidadPro(localidad);
        parametrosReporteDTO.setLocalizacionPro(localizacion);
        parametrosReporteDTO.setDepartamentoPro(departamento);
        parametrosReporteDTO.setMunicipioPro(municipio);
        ArgumentoListaSimpleDTO listaSimple = getObtenerListaSimplePorId(Long.valueOf(version));
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Long.valueOf(idPdd));
        if (!planificacionVigente) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_VERSION_REPORT, planApertura.toString());
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_VALIDACION_REPORT, validacion.toString());
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_CODIGO_ENTIDAD_REPORT, idEntidad);
        String proyectosConcatenados = proyectosInversionConcatenados.toString();
        if (proyectosConcatenados.split(",").length == 1) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_PROY_INVERSION_REPORT,
                    proyectosConcatenados);
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_TIPO_DOC_REPORT, parametrosReporteDTO.getTipoDoc());
        if (fechaCorte != null) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, fechaCorte);
        } else {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, "Última Versión Oficial");
        }
        if (!parametrosReporteDTO.getYear().equals(1L)) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_YEAR_REPORT, parametrosReporteDTO.getYear());
        }
        if (!version.equals("-1")) {
            if (!listaSimple.getResultado().isEmpty()) {
                parameters.put(NHSPDDConstantes.CORE_CONTROLER_PIE_PAGINA_REPORT, listaSimple.getResultado());
            }
        } else {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_PIE_PAGINA_REPORT,
                    NHSPDDConstantes.CORE_CONTROLER_ULTIMA_VERSION);
        }

        if (localizacion != null) {
            parameters.put("LOCALIZACION", Long.valueOf(String.valueOf(localizacion)));
        }
        if (StringUtils.isNotEmpty(departamento)) {
            parameters.put("DEPARTAMENTO", departamento);
        }
        if (StringUtils.isNotEmpty(municipio)) {
            parameters.put("MUNICIPIO", municipio);
        }
        if (StringUtils.isNotEmpty(localidad)) {
            parameters.put("LOCALIDAD", localidad);
        }

        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        // Obligatorio para el consumo de reportes PA
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        respuestaReporteDTO.setParametros(parameters);
        String rutaReporte;
        if (valorReporte.equals("1")) {
            if (!planificacionVigente) {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoUI01Entidad;
                } else {
                    rutaReporte = this.paRepoUI01EntidadYear;
                }
            } else {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoUI01EntidadVersionActual;
                } else {
                    rutaReporte = this.paRepoUI01EntidadVersionActualYear;
                }
            }
        } else {
            if (!planificacionVigente) {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoUI02Localizacion;
                } else {
                    rutaReporte = this.paRepoUI02LocalizacionYear;
                }
            } else {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoUI02LocalizacionVersionActual;
                } else {
                    rutaReporte = this.paRepoUI02LocalizacionVersionActualYear;
                }
            }
        }
        if (valorReporte.equals("1")) {
            respuestaReporteDTO.setNombrePlantilla("01_ENTIDAD");
        } else {
            respuestaReporteDTO.setNombrePlantilla("02_LOCALIZACION");
        }

        respuestaReporteDTO.setRutaReporte(rutaReporte);
        spddLogger.mensajeLogger(CONST_URL_REPORT + rutaReporte, NHSPDDConstantes.SEVERIDAD_INFO,
                ReportesPAController.class);
        respuestaReporteDTO.setConexionBD(true);
        respuestaReporteDTO.setUsuarioSolicitud(usuarioSolicitud);
        respuestaReporteDTO.setFiltrosUtilizados(filtrosUtilizados);
        respuestaReporteDTO.setEsAdminAFS(esAdmin);
        RespuestaReporteDTO report = genericoReportesPA(respuestaReporteDTO);
        respuestaReporteDTO.setMensajeRespuesta(report.getMensajeRespuesta());
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }

    /**
     * genera reporte mapa por entidad y equipamiento del modulo de ubicacion de
     * inversion
     *
     * @param parametrosReporteDTO objeto con datos enviados por formulario
     * @return Base64 con reporte solicitado
     */
    @PostMapping("/obtener_reportes_alcaldia_equipamiento")
    @ResponseBody
    public RespuestaReporteDTO gen_ui_report_mapa_entidad_equipamiento(
            @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
            ReportesParamsDTO parametrosReporteDTO) throws JSONException {
        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
                break;
            }
        }
        String usuarioSolicitud = usuarioSesion;
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String[] reporte_validacion = parametrosReporteDTO.getSelectReporte().split("_");
        String typeDocument = "";
        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        String localidad = parametrosReporteDTO.getLocalidad() == null
                || parametrosReporteDTO.getLocalidad().isEmpty() ? "0" : parametrosReporteDTO.getLocalidad();
        String departamento = parametrosReporteDTO.getDepartamento().equals("null") ? "0"
                : parametrosReporteDTO.getDepartamento().split(";")[1];
        String municipio = parametrosReporteDTO.getMunicipio().equals("null") ? "0"
                : parametrosReporteDTO.getMunicipio().split(";")[1];
        String upr = parametrosReporteDTO.getUpr().isEmpty() ? "0" : parametrosReporteDTO.getUpr();
        String upz = parametrosReporteDTO.getUpz().isEmpty() ? "0" : parametrosReporteDTO.getUpz();
        String version = String.valueOf(parametrosReporteDTO.getVersion());
        String fechaReporte = String.valueOf(parametrosReporteDTO.getFechaReporte());
        String idEntidad = parametrosReporteDTO.getCodigoEntidad();
        String valorReporte = reporte_validacion[0];
        String id_poyecto = parametrosReporteDTO.getIdProyecto();
        String id_equipamiento = parametrosReporteDTO.getEquipamiento();
        StringBuilder planApertura = new StringBuilder();
        String validacion_plan = reporte_validacion[1];
        String fecha_text = reporte_validacion[2];
        String historico = "no";
        String nombreRepo = this.PA_UI_Repo_Mapa_por_entidad_alcaldia_local_y_sus_proyectos_con_equipamientos
                .replace("_files/main_jrxml", "");
        String report_name = "Mapa_por_entidad_alcaldia_local_y_sus_proyectos_con_equipamientos_VA";

        String filtrosUtilizados = "UIALEQ_" + idPdd + "_" + parametrosReporteDTO.getYear() + "_" + version
                + "_" + fechaReporte + "_" + idEntidad + "_" + parametrosReporteDTO.getIdProyecto() + "_"
                + parametrosReporteDTO.getLocalizacion() + "_" + localidad + "_"
                + departamento + "_" + municipio + "_" + upz + "_" + upr + "_" + id_equipamiento;

        ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        if (Long.valueOf(version).equals(reglaNegocioSeguimientoVal.getValor())) {
            if (!validacion_plan.equals("0")) {
                nombreRepo = nombreRepo.substring(0, nombreRepo.length() - 3);
                report_name = report_name.substring(0, report_name.length() - 3);
                historico = "si";
            }
        } else if (version.equals("-1")) {
            nombreRepo = nombreRepo.substring(0, nombreRepo.length() - 3);
            report_name = report_name.substring(0, report_name.length() - 3);
            historico = "si";
        } else {
            if (!validacion_plan.equals("1")) {
                nombreRepo = nombreRepo.substring(0, nombreRepo.length() - 3);
                report_name = report_name.substring(0, report_name.length() - 3);
                historico = "si";
            }
        }

        StringBuilder validacion = new StringBuilder();
        nombreRepo += "_files/main_jrxml";

        String[] entidadesList;

        TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };

        if (idEntidad.equals("-2")) {
            // Consumir ws de todas las entidades distritales y obtener ese valor en la
            // variable entidadesList
            GenericoDTO entidadDistrital = getEntidadesDistritales();
            if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }

        } else if (idEntidad.equals("-1")) {
            GenericoDTO alcaldiasEntidades = getEntidadesAlcaldias();
            if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }
            // Consumir ws de todas las alcaldias y obtener ese valor en la variable
            // entidadesList

        } else {
            entidadesList = idEntidad.split(";");
        }

        TypeReference<List<VPlanificacionesEntidadDTO>> typeReferenceVplanDto = new TypeReference<List<VPlanificacionesEntidadDTO>>() {
        };
        String concatenadorApertura = "";
        String concatenadorValidacion2 = "";

        boolean planificacionVigente = false;

        ReglaNegocioLsDTO reglaNegocioSeguimiento = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioActualizacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        // Si es diferente a Ultima Versión Oficial
        if (!version.equals("-1")) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoApertura = getVersionReporte(version, fechaReporte, entidad);

                if (genericoApertura.getLstObjectsDTO() != null && !genericoApertura.getLstObjectsDTO().isEmpty()) {
                    if (!Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                        TypeReference<List<PaAfsPlanAperturaDTO>> typeListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                        };
                        List<PaAfsPlanAperturaDTO> planAperturaDTOList = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanAperturaDTO);
                        planApertura.append(concatenadorApertura)
                                .append(planAperturaDTOList.get(0).getIdApertura());
                        if (!planificacionVigente) {
                            planificacionVigente = planAperturaDTOList.get(0).getEstado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO);
                        }
                        concatenadorApertura = ",";
                        if (!Long.valueOf(version).equals(reglaNegocioActualizacion.getValor())) {
                            VPlanificacionesEntidadDTO objPlanEntidad = new VPlanificacionesEntidadDTO();
                            objPlanEntidad.setCodigoEntidad(planAperturaDTOList.get(0).getCodigoEntidad());
                            objPlanEntidad.setIdPlanDesarrollo(planAperturaDTOList.get(0).getIdPlanDesarrollo());
                            objPlanEntidad.setFecha(planAperturaDTOList.get(0).getFechaCierre());
                            objPlanEntidad.setVigencia(planAperturaDTOList.get(0).getVigencia());
                            objPlanEntidad.setTipo("VALIDACION");
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper.convertValue(
                                        genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion2)
                                            .append(objValidacion.getIdValidacion());
                                    concatenadorValidacion2 = ",";
                                }
                            }
                        } else {
                            GenericoDTO versionProRepro = getVplanificacionVersionValidacion(entidad,
                                    Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                    planAperturaDTOList.get(0).getVigenciaPlanificacion());
                            List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                    .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                            for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                concatenadorValidacion2 = ",";
                            }
                        }
                    } else {
                        TypeReference<List<PaAfsPlanValidacionDTO>> typeListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
                        };
                        List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTOS = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanValidacionDTO);
                        validacion.append(concatenadorValidacion2)
                                .append(paAfsPlanValidacionDTOS.get(0).getIdValidacion());
                        if (!planificacionVigente) {
                            planificacionVigente = paAfsPlanValidacionDTOS.get(0).getValidado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO);
                        }
                        concatenadorValidacion2 = ",";
                        GenericoDTO versionProRepro = getVplanificacionVersionValidacionDiferenteSeguimiento(
                                entidad, Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                paAfsPlanValidacionDTOS.get(0).getVigenciaPlanificacion());
                        List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                        for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                            planApertura.append(concatenadorApertura).append(objValidacion.getIdValidacion());
                            concatenadorApertura = ",";
                        }
                    }
                }
            }
        }

        // Ultima Versión Oficial y año diferente a todos
        String concatenadorValidacion = "";
        if (version.equals("-1") && parametrosReporteDTO.getYear() != 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlanVigencia(entidad,
                        Long.valueOf(idPdd), parametrosReporteDTO.getYear());

                if (genericoVistaPlan.getLstObjectsDTO() != null
                        && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals("VALIDACION")) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo("APERTURA");
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper.convertValue(
                                        genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo("VALIDACION");
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper.convertValue(
                                        genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion)
                                            .append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                        break;
                    }
                }
            }
        }

        // Ultima Versión Oficial y año igual a todos
        if (version.equals("-1") && parametrosReporteDTO.getYear() == 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlan(entidad, Long.valueOf(idPdd));

                if (genericoVistaPlan.getLstObjectsDTO() != null
                        && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals("VALIDACION")) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo("APERTURA");
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper.convertValue(
                                        genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo("VALIDACION");
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper.convertValue(
                                        genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion)
                                            .append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                        break;
                    }
                }
            }
        }

        if (StringUtils.isEmpty(validacion.toString())) {
            validacion.append("-1");
        }

        if (StringUtils.isEmpty(planApertura.toString())) {
            planApertura.append("-1");
        }
        StringBuilder idUbicaciones = new StringBuilder();

        String planAperturaStr = planApertura.toString().replace("-", "_");
        String validacionStr = validacion.toString().replace("-", "_");
        String valoresFiltro;
        if (historico.equals("si")) {
            valoresFiltro = valorReporte + '-' + historico + '-' + idPdd + '-' + id_poyecto + '-' + id_equipamiento
                    + '-' + planAperturaStr + '-' + validacionStr + '-' + departamento + '/' + municipio + '-' + upr
                    + '-' + upz + '-' + localidad;
        } else {
            valoresFiltro = valorReporte + '-' + historico + '-' + idPdd + '-' + idEntidad + '-' + id_poyecto + '-'
                    + id_equipamiento + '-' + departamento + '/' + municipio + '-' + upr + '-' + upz + '-'
                    + localidad;
        }
        GenericoDTO ubicacionIds = getPaUILocationsId(valoresFiltro);
        for (Object ubicacion : ubicacionIds.getLstObjectsDTO()) {
            idUbicaciones.append(ubicacion.toString()).append(',');
        }

        String idUbicacionesStr;
        if (StringUtils.isEmpty(idUbicaciones.toString())) {
            idUbicacionesStr = idUbicaciones.append("-1").toString();
        } else {
            idUbicacionesStr = idUbicaciones.substring(0, idUbicaciones.toString().length() - 1);
        }
        GenericoDTO ids = getPaUILocationsTypesCode(idUbicacionesStr);
        JSONObject json = new JSONObject();
        List<Integer> idsContatenadosPL = new ArrayList<>();
        List<Integer> idsContatenadosPG = new ArrayList<>();
        List<Integer> idsContatenadosPT = new ArrayList<>();
        for (int i = 0; i < ids.getLstObjectsDTO().size(); i++) {
            String[] arrayUbicaciones = ids.getLstObjectsDTO().get(i).toString().replace("[", "").replace("]", "")
                    .split(",");
            if (arrayUbicaciones[2].trim().equals("pl"))
                idsContatenadosPL.add(Integer.parseInt(arrayUbicaciones[1].trim()));
            if (arrayUbicaciones[2].trim().equals("pg"))
                idsContatenadosPG.add(Integer.parseInt(arrayUbicaciones[1].trim()));
            if (arrayUbicaciones[2].trim().equals("pt"))
                idsContatenadosPT.add(Integer.parseInt(arrayUbicaciones[1].trim()));
        }
        json.put("pl", idsContatenadosPL);
        json.put("pg", idsContatenadosPG);
        json.put("pt", idsContatenadosPT);

        String plConcat = idsContatenadosPL.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));

        String pgConcat = idsContatenadosPG.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));

        String ptConcat = idsContatenadosPT.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));

        spddLogger.mensajeLogger("Ids Ubicaciones Reporte Mapa", NHSPDDConstantes.SEVERIDAD_INFO, getClass());
        spddLogger.mensajeLogger("plConcat: " + plConcat, NHSPDDConstantes.SEVERIDAD_INFO, getClass());
        spddLogger.mensajeLogger("pgConcat: " + pgConcat, NHSPDDConstantes.SEVERIDAD_INFO, getClass());
        spddLogger.mensajeLogger("ptConcat: " + ptConcat, NHSPDDConstantes.SEVERIDAD_INFO, getClass());

        disableSslVerification();
        HttpHeaders headers = new HttpHeaders();
        headers.add(NHSPDDConstantes.HEADER_CONTENT_TYPE, "application/json; charset=utf-8");
        headers.add(NHSPDDConstantes.HEADER_ACCEPT, "*/*");
        org.springframework.http.HttpEntity<String> requestEntity = new org.springframework.http.HttpEntity<>(
                json.toString(), headers);
        RestTemplate rest = new RestTemplate();
        ResponseEntity<String> respuestas = rest.exchange(this.urlVisorMap, HttpMethod.POST, requestEntity,
                new ParameterizedTypeReference<String>() {
                });
        String json_string = respuestas.getBody();
        JSONArray temp1 = new JSONArray("[" + json_string + "]");
        int statusCodemap = respuestas.getStatusCode().value();
        if (statusCodemap != 200) {
            spddLogger.mensajeLogger("Failed with HTTP error code : fallo el mapa" + statusCodemap,
                    NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        JSONObject rec = temp1.getJSONObject(0);
        String urlMapa = rec.getString("value");
        // Now pull back the response object

        // Filtro por proyecto
        StringBuilder proyectosInversionConcatenados = new StringBuilder();
        if (!parametrosReporteDTO.getIdProyecto().equals("0")) {
            proyectosInversionConcatenados.append(parametrosReporteDTO.getIdProyecto());
        } else {
            FiltroProyectoInversionDTO request = new FiltroProyectoInversionDTO();
            String parametro = "";
            TypeReference<List<BpProyectoInversionDTO>> typeReferenceListBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
            };
            concatenadorApertura = "";
            for (String entidad : entidadesList) {
                request.setCodigoEntidad(entidad);
                request.setIdPLanDesarrollo(parametrosReporteDTO.getIdPdd());
                try {
                    parametro = mapper.writeValueAsString(request);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.CONSULTAR_PROYECTO_INVERSION_REPORTES_PA, NHSPDDConstantes.TIPO_CORE);
                List<Long> idsProyectos = mapper
                        .convertValue(genericoproyectos.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO)
                        .stream()
                        .mapToLong(BpProyectoInversionDTO::getIdProyInversion).boxed().collect(Collectors.toList());
                for (Long idProyInversion : idsProyectos) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                    concatenadorApertura = ",";
                }

            }
        }

        // REPORTE HISTORICO
        // Mapa_por_entidad_alcaldia_local_y_sus_proyectos_con_equipamientos_VA
        // Se valida que existe el proyecto de validación o de apertura
        if ((!validacion.toString().equals("-1") || !planApertura.toString().equals("-1"))
                && !planificacionVigente) {
            StringBuilder proyectosAux = proyectosInversionConcatenados;
            proyectosInversionConcatenados = new StringBuilder();
            ReportesParamsDTO request = new ReportesParamsDTO();
            String parametro = "";
            TypeReference<List<Long>> typeReferenceListIdProyectoInversion = new TypeReference<List<Long>>() {
            };
            concatenadorApertura = "";
            for (String entidad : entidadesList) {
                request.setCodigoEntidad(entidad);
                request.setIdPdd(parametrosReporteDTO.getIdPdd());
                if (Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                    request.setPlanValidacion(validacion.toString());
                } else {
                    request.setPlanApertura(planApertura.toString());
                }
                request.setProyectoConcat(proyectosAux.toString().replace(",", ";"));
                try {
                    parametro = mapper.writeValueAsString(request);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.OBTENER_PROYECTOS_HISTORICOS_UBICACION_DE_LA_INVERSION,
                        NHSPDDConstantes.TIPO_CORE);
                List<Long> idsProyectos = mapper.convertValue(genericoproyectos.getLstObjectsDTO(),
                        typeReferenceListIdProyectoInversion);
                for (Long idProyInversion : idsProyectos) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                    concatenadorApertura = ",";
                }

            }
        }
        try {

            PaUiReportDTO parametrosDTO = new PaUiReportDTO();

            switch (parametrosReporteDTO.getTipoDoc()) {
                case "0":
                    typeDocument = "PDF";
                    break;
                case "1":
                    typeDocument = "EXCEL";
                    break;
                case "2":
                    typeDocument = "csv";
                    break;
            }
            parametrosDTO.setPdd(idPdd);
            parametrosDTO.setLocalidad(localidad);
            parametrosDTO.setVersion(planApertura.toString());
            parametrosDTO.setIdLsProceso(version);
            parametrosDTO.setUrlMapa(urlMapa);
            parametrosDTO.setAnio(String.valueOf(parametrosReporteDTO.getYear()));
            parametrosDTO.setIdPlanificacion(fechaReporte);
            parametrosDTO.setFecha(fecha_text);
            parametrosDTO.setIdValidacion(validacion.toString());
            parametrosDTO.setIdProyecto(proyectosInversionConcatenados.toString());
            parametrosDTO.setIdPaUbicacion(idUbicacionesStr);
            parametrosDTO.setUbicacionRepo(nombreRepo);
            parametrosDTO.setNombrePlantilla(report_name);
            parametrosDTO.setTypeDocument(typeDocument);
            parametrosDTO.setUsuarioSolicitud(usuarioSolicitud);
            parametrosDTO.setFiltrosUtilizados(filtrosUtilizados);
            parametrosDTO.setEsAdminAFS(esAdmin);
            parametrosDTO.setIdEntidad(idEntidad);
            String parametro = mapper.writeValueAsString(parametrosDTO);
            respuesta = respuestaReporteRest.post(parametro, new ParameterizedTypeReference<RespuestaReporteDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_UI_SUB_REPORTS,
                    NHSPDDConstantes.TIPO_CORE);
            spddLogger.mensajeLogger(CONST_URL_REPORT + nombreRepo, NHSPDDConstantes.SEVERIDAD_INFO,
                    ReportesPAController.class);
        } catch (Exception e) {
            spddLogger.mensajeLogger("Error: " + e, NHSPDDConstantes.SEVERIDAD_ERROR, ReportesPAController.class);
        }

        return respuesta;
    }

    /**
     * Implementación del metodo para deshabilitar la verificación SSL
     */
    private void disableSslVerification() {
        try {
            // Create a trust manager that does not validate certificate chains
            TrustManager[] trustAllCerts = new TrustManager[]{new X509TrustManager() {
                public X509Certificate[] getAcceptedIssuers() {
                    return null;
                }

                public void checkClientTrusted(X509Certificate[] certs, String authType) {
                }

                public void checkServerTrusted(X509Certificate[] certs, String authType) {
                }
            }};

            // Install the all-trusting trust manager
            SSLContext sc = SSLContext.getInstance("SSL");
            sc.init(null, trustAllCerts, new java.security.SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());

            // Create all-trusting host name verifier
            HostnameVerifier allHostsValid = (hostname, session) -> true;

            // Install the all-trusting host verifier
            HttpsURLConnection.setDefaultHostnameVerifier(allHostsValid);
        } catch (NoSuchAlgorithmException | KeyManagementException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
    }

    /**
     * genera reporte mapa por entidad y equipamiento del modulo de ubicacion de
     * inversion
     *
     * @param parametros  de uso general para enviar multiples valores separados por
     *                    - , puede contener pdd, version, planificacion, entidad,
     *                    anio, nivel 1,nivel 2,nivel 3 y proyecto
     * @param tipoarchivo tipo de archivo seleccionado por el usuario
     * @return Base64 con reporte solicitado
     */
    @PostMapping("/obtener_reportes_plan_desarrollo/{tipoarchivo}/{parametros}")
    @ResponseBody
    public RespuestaReporteDTO gen_ui_report_mapa_plan_desarrollo(
            @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
            @PathVariable("tipoarchivo") String tipoarchivo,
            @PathVariable("parametros") String parametros) throws JSONException, JsonProcessingException {
        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
                break;
            }
        }
        String usuarioSolicitud = usuarioSesion;
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String[] sp_parametro = parametros.split("-");
        String typeDocument = "";
        String idPdd = sp_parametro[0];
        Long anio = Long.parseLong(sp_parametro[1]);
        String version = sp_parametro[2].replace("_", "-");
        String nivel1 = sp_parametro[3];
        String nivel2 = sp_parametro[4];
        String nivel3 = sp_parametro[5];
        String nivel4 = sp_parametro[6];
        String nivel5 = sp_parametro[7];
        String nivel6 = sp_parametro[8];
        String nivel7 = sp_parametro[9];
        String id_meta = sp_parametro[10];
        String idEntidad = sp_parametro[11].replace("_", ";");
        String validacion_plan = sp_parametro[12];
        String fecha_text = sp_parametro[13].replace("_", "/");
        String fechaReporte = sp_parametro[14];

        StringBuilder planApertura = new StringBuilder();
        String nombreRepo = this.PA_UI_Repo_Mapa_por_estructura_del_plan_de_desarrollo.replace("_files/main_jrxml",
                "");
        String report_name = "PA_UI_Repo_Mapa_por_estructura_del_plan_de_desarrollo_VA";
        String historico = "no";

        ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        if (Long.valueOf(version).equals(reglaNegocioSeguimientoVal.getValor())) {
            if (!validacion_plan.equals("0")) {
                nombreRepo = nombreRepo.substring(0, nombreRepo.length() - 3);
                report_name = report_name.substring(0, report_name.length() - 3);
                historico = "si";
            }
        } else if (version.equals("-1")) {
            nombreRepo = nombreRepo.substring(0, nombreRepo.length() - 3);
            report_name = report_name.substring(0, report_name.length() - 3);
            historico = "si";
        } else {
            if (!validacion_plan.equals("1")) {
                nombreRepo = nombreRepo.substring(0, nombreRepo.length() - 3);
                report_name = report_name.substring(0, report_name.length() - 3);
                historico = "si";
            }
        }
        nombreRepo += "_files/main_jrxml";
        StringBuilder validacion = new StringBuilder();

        String[] entidadesList;

        TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };
        if (idEntidad.equals("-2")) {
            // Consumir ws de todas las entidades distritales y obtener ese valor en la
            // variable entidadesList
            GenericoDTO entidadDistrital = getEntidadesDistritales();
            if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }

        } else if (idEntidad.equals("-1")) {
            GenericoDTO alcaldiasEntidades = getEntidadesAlcaldias();
            if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }
            // Consumir ws de todas las alcaldias y obtener ese valor en la variable
            // entidadesList

        } else {
            entidadesList = idEntidad.split(";");
        }
        TypeReference<List<VPlanificacionesEntidadDTO>> typeReferenceVplanDto = new TypeReference<List<VPlanificacionesEntidadDTO>>() {
        };
        String concatenadorApertura = "";
        String concatenadorValidacion2 = "";

        boolean planificacionVigente = false;

        // Si es diferente a Ultima Versión Oficial
        if (!version.equals("-1")) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoApertura = getVersionReporte(version, fechaReporte, entidad);

                ReglaNegocioLsDTO reglaNegocioSeguimiento = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                ReglaNegocioLsDTO reglaNegocioActualizacion = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION,
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                if (genericoApertura.getLstObjectsDTO() != null && !genericoApertura.getLstObjectsDTO().isEmpty()) {
                    if (!Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                        TypeReference<List<PaAfsPlanAperturaDTO>> typeListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                        };
                        List<PaAfsPlanAperturaDTO> planAperturaDTOList = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanAperturaDTO);
                        planApertura.append(concatenadorApertura)
                                .append(planAperturaDTOList.get(0).getIdApertura());
                        if (!planificacionVigente) {
                            planificacionVigente = planAperturaDTOList.get(0).getEstado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO);
                        }
                        concatenadorApertura = ",";
                        if (!Long.valueOf(version).equals(reglaNegocioActualizacion.getValor())) {
                            VPlanificacionesEntidadDTO objPlanEntidad = new VPlanificacionesEntidadDTO();
                            objPlanEntidad.setCodigoEntidad(planAperturaDTOList.get(0).getCodigoEntidad());
                            objPlanEntidad.setIdPlanDesarrollo(planAperturaDTOList.get(0).getIdPlanDesarrollo());
                            objPlanEntidad.setFecha(planAperturaDTOList.get(0).getFechaCierre());
                            objPlanEntidad.setVigencia(planAperturaDTOList.get(0).getVigencia());
                            objPlanEntidad.setTipo("VALIDACION");
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper.convertValue(
                                        genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion2)
                                            .append(objValidacion.getIdValidacion());
                                    concatenadorValidacion2 = ",";
                                }
                            }
                        } else {
                            GenericoDTO versionProRepro = getVplanificacionVersionValidacion(entidad,
                                    Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                    planAperturaDTOList.get(0).getVigenciaPlanificacion());
                            List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                    .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                            for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                concatenadorValidacion2 = ",";
                            }
                        }
                    } else {
                        TypeReference<List<PaAfsPlanValidacionDTO>> typeListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
                        };
                        List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTOS = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanValidacionDTO);
                        validacion.append(concatenadorValidacion2)
                                .append(paAfsPlanValidacionDTOS.get(0).getIdValidacion());
                        if (!planificacionVigente) {
                            planificacionVigente = paAfsPlanValidacionDTOS.get(0).getValidado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO);
                        }
                        concatenadorValidacion2 = ",";
                        GenericoDTO versionProRepro = getVplanificacionVersionValidacionDiferenteSeguimiento(
                                entidad, Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                paAfsPlanValidacionDTOS.get(0).getVigenciaPlanificacion());
                        List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                        for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                            planApertura.append(concatenadorApertura).append(objValidacion.getIdValidacion());
                            concatenadorApertura = ",";
                        }
                    }
                }
            }
        }

        // Ultima Versión Oficial y año diferente a todos
        String concatenadorValidacion = "";
        if (version.equals("-1") && anio != 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlanVigencia(entidad,
                        Long.valueOf(idPdd), anio);

                if (genericoVistaPlan.getLstObjectsDTO() != null
                        && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals("VALIDACION")) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo("APERTURA");
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper.convertValue(
                                        genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo("VALIDACION");
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper.convertValue(
                                        genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion)
                                            .append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                        break;
                    }
                }
            }
        }

        // Ultima Versión Oficial y año igual a todos
        if (version.equals("-1") && anio == 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlan(entidad, Long.valueOf(idPdd));

                if (genericoVistaPlan.getLstObjectsDTO() != null
                        && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals("VALIDACION")) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo("APERTURA");
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper.convertValue(
                                        genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo("VALIDACION");
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper.convertValue(
                                        genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion)
                                            .append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                        break;
                    }
                }
            }
        }

        if (StringUtils.isEmpty(validacion.toString())) {
            validacion.append("-1");
        }

        if (StringUtils.isEmpty(planApertura.toString())) {
            planApertura.append("-1");
        }
        StringBuilder idUbicaciones = new StringBuilder();
        String aperturastr = planApertura.toString().replace("-", "_");
        String validacionStr = validacion.toString().replace("-", "_");
        String valoresUbicacion;
        if (historico.equals("si")) {
            valoresUbicacion = "16-" + historico + "-" + idPdd + "-" + id_meta + "-" + nivel1 + "-" + nivel2 + "-"
                    + nivel3 + "-" + nivel4 + "-" + nivel5 + "-" + nivel6 + "-" + nivel7 + "-" + aperturastr + "-"
                    + validacionStr;
        } else {
            valoresUbicacion = "16-" + historico + "-" + idPdd + "-" + id_meta + "-" + nivel1 + "-" + nivel2 + "-"
                    + nivel3 + "-" + nivel4 + "-" + nivel5 + "-" + nivel6 + "-" + nivel7;
        }
        GenericoDTO ubicacionIds = getPaUILocationsId(valoresUbicacion);
        for (Object ubicacion : ubicacionIds.getLstObjectsDTO()) {
            idUbicaciones.append(ubicacion.toString()).append(',');
        }

        String idUbicacionesStr;
        if (StringUtils.isEmpty(idUbicaciones.toString())) {
            idUbicacionesStr = idUbicaciones.append("-1").toString();
        } else {
            idUbicacionesStr = idUbicaciones.substring(0, idUbicaciones.toString().length() - 1);
        }
        GenericoDTO ids = getPaUILocationsTypesCode(idUbicacionesStr);
        JSONObject json = new JSONObject();
        List<Integer> idsContatenadosPL = new ArrayList<>();
        List<Integer> idsContatenadosPG = new ArrayList<>();
        List<Integer> idsContatenadosPT = new ArrayList<>();
        for (int i = 0; i < ids.getLstObjectsDTO().size(); i++) {
            String[] arrayUbicaciones = ids.getLstObjectsDTO().get(i).toString().replace("[", "").replace("]", "")
                    .split(",");
            int valorUbicacion = Integer.parseInt(arrayUbicaciones[1].trim());
            if (arrayUbicaciones[2].trim().equals("pl") && !idsContatenadosPL.contains(valorUbicacion))
                idsContatenadosPL.add(valorUbicacion);
            if (arrayUbicaciones[2].trim().equals("pg") && !idsContatenadosPG.contains(valorUbicacion))
                idsContatenadosPG.add(valorUbicacion);
            if (arrayUbicaciones[2].trim().equals("pt") && !idsContatenadosPT.contains(valorUbicacion))
                idsContatenadosPT.add(valorUbicacion);
        }
        json.put("pl", idsContatenadosPL);
        json.put("pg", idsContatenadosPG);
        json.put("pt", idsContatenadosPT);

        String plConcat = idsContatenadosPL.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));

        String pgConcat = idsContatenadosPG.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));

        String ptConcat = idsContatenadosPT.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));

        spddLogger.mensajeLogger("Ids Ubicaciones Reporte Mapa", NHSPDDConstantes.SEVERIDAD_INFO, getClass());
        spddLogger.mensajeLogger("plConcat: " + plConcat, NHSPDDConstantes.SEVERIDAD_INFO, getClass());
        spddLogger.mensajeLogger("pgConcat: " + pgConcat, NHSPDDConstantes.SEVERIDAD_INFO, getClass());
        spddLogger.mensajeLogger("ptConcat: " + ptConcat, NHSPDDConstantes.SEVERIDAD_INFO, getClass());

        disableSslVerification();
        HttpHeaders headers = new HttpHeaders();
        headers.add(NHSPDDConstantes.HEADER_CONTENT_TYPE, "application/json; charset=utf-8");
        headers.add(NHSPDDConstantes.HEADER_ACCEPT, "*/*");
        org.springframework.http.HttpEntity<String> requestEntity = new org.springframework.http.HttpEntity<>(
                json.toString(), headers);
        RestTemplate rest = new RestTemplate();
        ResponseEntity<String> respuestas = rest.exchange(this.urlVisorMap, HttpMethod.POST, requestEntity,
                new ParameterizedTypeReference<String>() {
                });
        String json_string = respuestas.getBody();
        JSONArray temp1 = new JSONArray("[" + json_string + "]");
        int statusCodemap = respuestas.getStatusCode().value();
        if (statusCodemap != 200) {
            spddLogger.mensajeLogger("Failed with HTTP error code : fallo el mapa" + statusCodemap,
                    NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }

        String urlMapa = "";
        if (!temp1.isNull(0)) {
            JSONObject rec = temp1.getJSONObject(0);
            ;
            urlMapa = rec.getString("value");
        }

        PaUiReportDTO parametrosDTO = new PaUiReportDTO();

        switch (tipoarchivo) {
            case "0":
                typeDocument = "PDF";
                break;
            case "1":
                typeDocument = "EXCEL";
                break;
            case "2":
                typeDocument = "csv";
                break;
        }
        parametrosDTO.setPdd(idPdd);
        parametrosDTO.setVersion(planApertura.toString());
        parametrosDTO.setIdLsProceso(version);
        parametrosDTO.setUrlMapa(urlMapa);
        parametrosDTO.setAnio(String.valueOf(anio));
        parametrosDTO.setIdPlanificacion(fechaReporte);
        parametrosDTO.setFecha(fecha_text);
        parametrosDTO.setIdValidacion(validacion.toString());
        parametrosDTO.setIdPaUbicacion(idUbicacionesStr);
        parametrosDTO.setUbicacionRepo(nombreRepo);
        parametrosDTO.setNombrePlantilla(report_name);
        parametrosDTO.setTypeDocument(typeDocument);
        parametrosDTO.setUsuarioSolicitud(usuarioSolicitud);
        parametrosDTO.setIdEntidad(idEntidad);
        parametrosDTO.setFiltrosUtilizados("UI_PDD_" + parametros);
        parametrosDTO.setEsAdminAFS(esAdmin);
        String parametro = mapper.writeValueAsString(parametrosDTO);
        respuesta = respuestaReporteRest.post(parametro, new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_UI_SUB_REPORTS,
                NHSPDDConstantes.TIPO_CORE);
        spddLogger.mensajeLogger(CONST_URL_REPORT + nombreRepo, NHSPDDConstantes.SEVERIDAD_INFO,
                ReportesPAController.class);

        return respuesta;
    }

    /**
     * metodo que obtiene reportes del modulo de componente de gestion
     *
     * @param tipoarchivo   tipo de formato para descargar el reporte
     * @param reporte       identificador del reporte para descargar
     * @param usuarioSesion Usuario logueado
     * @param parametros    de uso general para enviar multiples valores separados
     *                      por - , puede contener pdd, version, planificacion,
     *                      entidad, anio, nivel 1,nivel 2,nivel 3 y linea de
     *                      inversion
     * @return base64 con informacion del reporte solicitado
     */
    @PostMapping("/gen_pa_cg_report/{tipoarchivo}/{reporte}/{parametros}")
    @ResponseBody
    public RespuestaReporteDTO generarPaCgReport(
            @PathVariable("tipoarchivo") String tipoarchivo,
            @PathVariable("reporte") Integer reporte, @PathVariable("parametros") String parametros,
            @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) throws JsonProcessingException {
        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
                break;
            }
        }
        String[] reportes = new String[10];

        reportes[1] = this.PA_CG_Repo_Componente_de_gestion_e_inversion_por_entidad_Y1;
        reportes[2] = this.PA_CG_Repo_Componente_de_gestion_e_inversion_por_estructura_del_plan_de_desarrollo_Y1;
        reportes[3] = this.PA_CG_Repo_Componente_de_gestion_e_inversion_por_sector_Y1;
        reportes[4] = this.PA_CG_Repo_Componente_de_gestion_por_entidad_Y1;
        reportes[5] = this.PA_CG_Repo_Componente_de_gestion_por_estructura_del_plan_de_desarrollo_Y1;
        reportes[6] = this.PA_CG_Repo_Componente_de_gestion_por_sector_Y1;
        reportes[7] = this.PA_CG_Repo_Componente_gestion_todas_lineas_de_inversion_Y1;
        reportes[8] = this.PA_CG_Repo_Componente_gestion_indicadores_por_linea_de_inversion_Y1;
        reportes[9] = this.PA_CG_Repo_Matriz_Productos_Metas_Resultados_PMR_Y1;

        String[] spParametro = parametros.split("-");

        String idPdd = "";
        String version = "";
        String fechaReporte = "";
        String idEntidad = "0";
        long anio = 0;
        String typeDocument = "";
        String nivel1 = "";
        String nivel2 = "";
        String sector = "";
        String lineaInversion = "";
        String validacionPlan = "";
        String reportName = reportes[reporte].replace("_Y1_files/main_jrxml", "");
        boolean is_historic = false;
        if (reporte == 1 || reporte == 4) {
            idPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            anio = Long.parseLong(spParametro[1]);
            version = spParametro[2].equals("null") ? "" : spParametro[2].replace("_", "-");
            idEntidad = spParametro[3].equals("null") ? "" : spParametro[3];
            validacionPlan = spParametro[4];
            if (!version.equals("-1")) {
                fechaReporte = spParametro[5].equals("null") ? "" : spParametro[5];
            }
        }

        if (reporte == 2 || reporte == 5) {
            idPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            anio = Long.parseLong(spParametro[1]);
            version = spParametro[2].equals("null") ? "" : spParametro[2].replace("_", "-");
            nivel1 = spParametro[3].equals("null") ? "" : spParametro[3];
            nivel2 = spParametro[4].equals("null") ? "" : spParametro[4];
            idEntidad = spParametro[5].equals("null") ? "" : spParametro[5];
            validacionPlan = spParametro[6];
            if (!version.equals("-1")) {
                fechaReporte = spParametro[7].equals("null") ? "" : spParametro[7];
            }
        }

        if (reporte == 3 || reporte == 6) {
            idPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            anio = Long.parseLong(spParametro[1]);
            version = spParametro[2].equals("null") ? "" : spParametro[2].replace("_", "-");
            sector = spParametro[3].equals("null") ? "" : spParametro[3];
            idEntidad = spParametro[4].equals("null") ? "" : spParametro[4];
            validacionPlan = spParametro[5];
            if (!version.equals("-1")) {
                fechaReporte = spParametro[6].equals("null") ? "" : spParametro[6];
            }
        }

        if (reporte == 7 || reporte == 8) {
            idPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            anio = Long.parseLong(spParametro[1]);
            version = spParametro[2].equals("null") ? "" : spParametro[2].replace("_", "-");
            idEntidad = spParametro[3].equals("null") ? "" : spParametro[3];
            lineaInversion = spParametro[4].equals("null") ? "" : spParametro[4];
            validacionPlan = spParametro[5];
            if (!version.equals("-1")) {
                fechaReporte = spParametro[6].equals("null") ? "" : spParametro[6];
            }
        }

        if (reporte == 9) {
            idPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            anio = Long.parseLong(spParametro[1]);
            version = spParametro[2].equals("null") ? "" : spParametro[2].replace("_", "-");
            idEntidad = spParametro[3].equals("null") ? "" : spParametro[3];
            validacionPlan = spParametro[4];
            if (!version.equals("-1")) {
                fechaReporte = spParametro[5].equals("null") ? "" : spParametro[5];
            }
        }
        ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        if (Long.valueOf(version).equals(reglaNegocioSeguimientoVal.getValor())) {
            if (!validacionPlan.equals("0")) {
                reportName += "_His";
                is_historic = true;
            }
        } else if (version.equals("_1")) {
            reportName += "_His";
            is_historic = true;
        } else {
            if (!validacionPlan.equals("1")) {
                reportName += "_His";
                is_historic = true;
            }
        }
        if (anio != 0) {
            reportName += "_Y1";
        } else {
            reportName += "_Y5";
        }
        String nombreRepo = reportName.replace("/reports/Reportes_POAI/Reportes_PA_Componente_de_Gestion/", "");
        reportName += "_files/main_jrxml";
        StringBuilder planApertura = new StringBuilder();
        StringBuilder validacion = new StringBuilder();
        String[] entidadesList;

        TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        List<String> entidadesUsuario = new ArrayList<>();
        if (listaUsuarioEntidadDTO != null && !listaUsuarioEntidadDTO.isEmpty()) {
            entidadesUsuario = listaUsuarioEntidadDTO.stream().map(UsuarioEntidadDTO::getCodigoEntidad)
                    .collect(Collectors.toList());
        }
        idEntidad = idEntidad.replace("_", "-");
        if (idEntidad.equals("-2")) {
            // Consumir ws de todas las entidades distritales y obtener ese valor en la
            // variable entidadesList
            GenericoDTO entidadDistrital = getEntidadesDistritales();
            if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }
        } else if (idEntidad.equals("-1")) {
            GenericoDTO alcaldiasEntidades = getEntidadesAlcaldias();
            if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }
            // Consumir ws de todas las alcaldias y obtener ese valor en la variable
            // entidadesList

        } else {
            idEntidad = idEntidad.replace("-", "_");
            entidadesList = idEntidad.split("_");
        }
        if (entidadesList.length > 0) {
            String[] entidades_temporales = new String[entidadesList.length];
            for (int i = 0; i < entidadesList.length; i++) {
                if (entidadesUsuario.contains(entidadesList[i]))
                    entidades_temporales[i] = entidadesList[i];
            }
            entidadesList = entidades_temporales;
        }
        idEntidad = idEntidad.replace("_", ",");
        TypeReference<List<VPlanificacionesEntidadDTO>> typeReferenceVplanDto = new TypeReference<List<VPlanificacionesEntidadDTO>>() {
        };
        String concatenadorApertura = "";
        String concatenadorValidacion2 = "";
        ReglaNegocioLsDTO reglaNegocioSeguimiento = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioActualizacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioReprogramacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        // Si es diferente a Ultima Versión Oficial
        if (!version.equals("-1") && is_historic) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoApertura = getVersionReporte(version, fechaReporte, entidad);

                if (genericoApertura.getLstObjectsDTO() != null && !genericoApertura.getLstObjectsDTO().isEmpty()) {
                    if (!Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                        TypeReference<List<PaAfsPlanAperturaDTO>> typeListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                        };
                        List<PaAfsPlanAperturaDTO> planAperturaDTOList = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanAperturaDTO);
                        planApertura.append(concatenadorApertura).append(planAperturaDTOList.get(0).getIdApertura());
                        concatenadorApertura = ",";
                        if (!Long.valueOf(version).equals(reglaNegocioActualizacion.getValor())
                                && !Long.valueOf(version).equals(reglaNegocioReprogramacion.getValor())) {
                            VPlanificacionesEntidadDTO objPlanEntidad = new VPlanificacionesEntidadDTO();
                            objPlanEntidad.setCodigoEntidad(planAperturaDTOList.get(0).getCodigoEntidad());
                            objPlanEntidad.setIdPlanDesarrollo(planAperturaDTOList.get(0).getIdPlanDesarrollo());
                            objPlanEntidad.setFecha(planAperturaDTOList.get(0).getFechaCierre());
                            objPlanEntidad.setVigencia(planAperturaDTOList.get(0).getVigencia());
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion2 = ",";
                                }
                            }
                        } else if (Long.valueOf(version).equals(reglaNegocioReprogramacion.getValor())) {
                            GenericoDTO versionProRepro = getVplanificacionVersionValidacionEntidadPddReprogramacion(
                                    entidad, Long.valueOf(idPdd), planAperturaDTOList.get(0).getIdPlanificacion());
                            List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                    .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                            for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                concatenadorValidacion2 = ",";
                            }
                        } else {
                            GenericoDTO versionProRepro = getVplanificacionVersionValidacionEntidadPdd(entidad,
                                    Long.valueOf(idPdd), planAperturaDTOList.get(0).getIdPlanificacion());
                            List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                    .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                            for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                concatenadorValidacion2 = ",";
                            }
                        }
                    } else {
                        TypeReference<List<PaAfsPlanValidacionDTO>> typeListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
                        };
                        List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTOS = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanValidacionDTO);

                        // Se toma el mayor IdValidación por vigencia y se concatena para pasar al reporte.
                        if (paAfsPlanValidacionDTOS != null && !paAfsPlanValidacionDTOS.isEmpty()) {
                            // Map para guardar el mayor idValidacion por cada vigencia
                            Map<Long, PaAfsPlanValidacionDTO> maxPorVigencia = new HashMap<>();

                            for (PaAfsPlanValidacionDTO dto : paAfsPlanValidacionDTOS) {
                                Long vigencia = dto.getVigenciaPlanificacion();
                                PaAfsPlanValidacionDTO existente = maxPorVigencia.get(vigencia);

                                if (existente == null || dto.getIdValidacion() > existente.getIdValidacion()) {
                                    maxPorVigencia.put(vigencia, dto);
                                }
                            }

                            // Concatenar los idValidacion en la variable validacion
                            for (PaAfsPlanValidacionDTO dto : maxPorVigencia.values()) {
                                validacion.append(concatenadorValidacion2)
                                        .append(dto.getIdValidacion());
                                concatenadorValidacion2 = ",";
                            }

                        }

                       /*   validacion.append(concatenadorValidacion2)
                                .append(paAfsPlanValidacionDTOS.get(0).getIdValidacion());
                            concatenadorValidacion2 = ","; */

                         GenericoDTO versionProRepro = getVplanificacionVersionValidacion(entidad, Long.valueOf(idPdd),
                                reglaNegocioActualizacion.getValor(),
                                paAfsPlanValidacionDTOS.get(0).getVigenciaPlanificacion());

                        List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                        for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                            planApertura.append(concatenadorApertura).append(objValidacion.getIdValidacion());
                            concatenadorApertura = ",";
                        }
                    }
                }
            }
        }
        // Ultima Versión Oficial y año diferente a all
        String concatenadorValidacion = "";
        if (version.equals("-1") && anio != 0 && is_historic) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlanVigencia(entidad, Long.valueOf(idPdd),
                        anio);

                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }
        // Ultima Versión Oficial y año igual a all
        if (version.equals("-1") && anio == 0 && is_historic) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVTipoValidacionPorCodigoEntidadPDD(entidad, Long.valueOf(idPdd));
                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                        }
                    }
                }
            }
        }

        if (StringUtils.isEmpty(validacion.toString())) {
            validacion.append("-1");
        }

        if (StringUtils.isEmpty(planApertura.toString())) {
            planApertura.append("-1");
        }

        StringBuilder proyectosInversionConcatenados = new StringBuilder();
        if (!reportName.contains("_His")) {
            FiltroProyectoInversionDTO request = new FiltroProyectoInversionDTO();
            TypeReference<List<BpProyectoInversionDTO>> typeReferenceListBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
            };
            ReportesParamsDTO requestHistorico = new ReportesParamsDTO();
            TypeReference<List<Long>> typeReferenceListIdProyectoInversion = new TypeReference<List<Long>>() {
            };
            concatenadorApertura = "";
            for (String entidad : entidadesList) {
                StringBuilder proyectosEntidad = new StringBuilder();
                String concatenadorProyectos = "";
                request.setCodigoEntidad(entidad);
                request.setIdPLanDesarrollo(Long.parseLong(idPdd));
                String parametro = mapper.writeValueAsString(request);
                GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.CONSULTAR_PROYECTO_INVERSION_REPORTES_PA, NHSPDDConstantes.TIPO_CORE);
                List<Long> idsProyectos = mapper
                        .convertValue(genericoproyectos.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO)
                        .stream()
                        .mapToLong(BpProyectoInversionDTO::getIdProyInversion).boxed().collect(Collectors.toList());
                for (Long idProyInversion : idsProyectos) {
                    proyectosEntidad.append(concatenadorProyectos).append(idProyInversion);
                    concatenadorProyectos = ",";
                }
                // Se consulta el id del los proyectos por version de plan de apertura
                if (!validacion.toString().equals("-1") || !planApertura.toString().equals("-1")) {
                    requestHistorico.setCodigoEntidad(entidad);
                    requestHistorico.setIdPdd(Long.parseLong(idPdd));
                    if (Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                        requestHistorico.setPlanValidacion(validacion.toString());
                    } else {
                        requestHistorico.setPlanApertura(planApertura.toString());
                    }
                    requestHistorico.setProyectoConcat(proyectosEntidad.toString().replace(",", ";"));
                    try {
                        parametro = mapper.writeValueAsString(requestHistorico);
                    } catch (JsonProcessingException e) {
                        spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                    }
                    genericoproyectos = listaGenericoRepo.post(parametro,
                            new ParameterizedTypeReference<GenericoDTO>() {
                            }, NHSPDDConstantes.OBTENER_PROYECTOS_HISTORICOS_UBICACION_DE_LA_INVERSION,
                            NHSPDDConstantes.TIPO_CORE);
                    idsProyectos = mapper.convertValue(genericoproyectos.getLstObjectsDTO(),
                            typeReferenceListIdProyectoInversion);
                    for (Long idProyInversion : idsProyectos) {
                        proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                        concatenadorApertura = ",";
                    }
                } else {
                    if (StringUtils.isNotEmpty(proyectosEntidad.toString())) {
                        proyectosInversionConcatenados.append(concatenadorApertura).append(proyectosEntidad);
                        if (!proyectosEntidad.toString().isEmpty()) {
                            concatenadorApertura = ",";
                        }
                    }
                }
            }
        }

        switch (tipoarchivo) {
            case "0":
                typeDocument = "PDF";
                break;
            case "1":
                typeDocument = "EXCEL";
                break;
            case "2":
                typeDocument = "csv";
                break;
            default:
                break;
        }

        PaCgReportDTO parametrosDTO = new PaCgReportDTO();
        parametrosDTO.setPdd(idPdd);
        parametrosDTO.setAnio(String.valueOf(anio));
        parametrosDTO.setIdVersion(planApertura.toString());
        parametrosDTO.setIdValidacion(validacion.toString());
        parametrosDTO.setIdPlanificacion(fechaReporte);
        parametrosDTO.setIdEntidad(idEntidad);
        parametrosDTO.setIdNivel1(nivel1);
        parametrosDTO.setIdNivel2(nivel2);
        parametrosDTO.setIdSector(sector);
        parametrosDTO.setIdLineaInversion(lineaInversion);
        parametrosDTO.setIdProyecto(proyectosInversionConcatenados.toString());

        parametrosDTO.setIsHistoric(is_historic);
        parametrosDTO.setUbicacionRepo(reportName);
        parametrosDTO.setNombrePlantilla(nombreRepo);
        parametrosDTO.setTypeDocument(typeDocument);
        parametrosDTO.setUsuarioSolicitud(usuarioSesion);
        parametrosDTO.setEsAdminAFS(esAdmin);
        parametrosDTO.setFiltrosUtilizados("CG_" + parametros);

        String parametro = mapper.writeValueAsString(parametrosDTO);

        RespuestaReporteDTO respuesta = respuestaReporteRest.post(parametro,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_CG_SUB_REPORTS,
                NHSPDDConstantes.TIPO_CORE);
        spddLogger.mensajeLogger(CONST_URL_REPORT + nombreRepo, NHSPDDConstantes.SEVERIDAD_INFO,
                ReportesPAController.class);
        return respuesta;
    }

    /**
     * Obtiener reportes seguimietno pot
     *
     * @param parametrosReporteDTO Objeto con datos enviados por formulario
     * @return Base64 con reporte solicitado
     */
    @PostMapping("/obtener_reportes_seguimiento_pot")
    @ResponseBody
    public RespuestaReporteDTO obtenerReportesSeguimientoPOT(
            @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
            ReportesParamsDTO parametrosReporteDTO) {
        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
                break;
            }
        }
        String usuarioSolicitud = null;
        if (!esAdmin) {
            usuarioSolicitud = usuarioSesion;
        }
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";
        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        String version = String.valueOf(parametrosReporteDTO.getVersion());
        String fechaReporte = String.valueOf(parametrosReporteDTO.getFechaReporte());
        String idEntidad = parametrosReporteDTO.getCodigoEntidad();

        String filtrosUtilizados = "UISEGPOT_" + idPdd + "_" + parametrosReporteDTO.getYear() + "_" + version
                + "_" + fechaReporte + "_" + idEntidad + "_" + parametrosReporteDTO.getIdProyecto();

        StringBuilder planApertura = new StringBuilder();

        StringBuilder validacion = new StringBuilder();

        String[] entidadesList;

        TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };

        if (idEntidad.equals("-2")) {
            // Consumir ws de todas las entidades distritales y obtener ese valor en la
            // variable entidadesList
            GenericoDTO entidadDistrital = getEntidadesDistritales();
            if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }

        } else if (idEntidad.equals("-1")) {
            GenericoDTO alcaldiasEntidades = getEntidadesAlcaldias();
            if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }
            // Consumir ws de todas las alcaldias y obtener ese valor en la variable
            // entidadesList

        } else {
            entidadesList = idEntidad.split(";");
        }

        TypeReference<List<VPlanificacionesEntidadDTO>> typeReferenceVplanDto = new TypeReference<List<VPlanificacionesEntidadDTO>>() {
        };
        String concatenadorApertura = "";
        String concatenadorValidacion2 = "";

        boolean planificacionVigente = false;

        ReglaNegocioLsDTO reglaNegocioSeguimiento = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioActualizacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        // Si es diferente a Ultima Versión Oficial
        if (!version.equals("-1")) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoApertura = getVersionReporte(version, fechaReporte, entidad);

                if (genericoApertura.getLstObjectsDTO() != null && !genericoApertura.getLstObjectsDTO().isEmpty()) {
                    if (!Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                        TypeReference<List<PaAfsPlanAperturaDTO>> typeListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                        };
                        List<PaAfsPlanAperturaDTO> planAperturaDTOList = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanAperturaDTO);
                        planApertura.append(concatenadorApertura).append(planAperturaDTOList.get(0).getIdApertura());
                        if (!planificacionVigente) {
                            planificacionVigente = planAperturaDTOList.get(0).getEstado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO);
                        }
                        concatenadorApertura = ",";
                        if (!Long.valueOf(version).equals(reglaNegocioActualizacion.getValor())) {
                            VPlanificacionesEntidadDTO objPlanEntidad = new VPlanificacionesEntidadDTO();
                            objPlanEntidad.setCodigoEntidad(planAperturaDTOList.get(0).getCodigoEntidad());
                            objPlanEntidad.setIdPlanDesarrollo(planAperturaDTOList.get(0).getIdPlanDesarrollo());
                            objPlanEntidad.setFecha(planAperturaDTOList.get(0).getFechaCierre());
                            objPlanEntidad.setVigencia(planAperturaDTOList.get(0).getVigencia());
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion2 = ",";
                                }
                            }
                        } else {
                            GenericoDTO versionProRepro = getVplanificacionVersionValidacion(entidad,
                                    Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                    planAperturaDTOList.get(0).getVigenciaPlanificacion());
                            List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                    .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                            for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                concatenadorValidacion2 = ",";
                            }
                        }
                    } else {
                        TypeReference<List<PaAfsPlanValidacionDTO>> typeListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
                        };
                        List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTOS = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanValidacionDTO);
                        validacion.append(concatenadorValidacion2)
                                .append(paAfsPlanValidacionDTOS.get(0).getIdValidacion());
                        if (!planificacionVigente) {
                            planificacionVigente = paAfsPlanValidacionDTOS.get(0).getValidado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO);
                        }
                        concatenadorValidacion2 = ",";
                        GenericoDTO versionProRepro = getVplanificacionVersionValidacion(entidad, Long.valueOf(idPdd),
                                reglaNegocioActualizacion.getValor(),
                                paAfsPlanValidacionDTOS.get(0).getVigenciaPlanificacion());
                        List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                        for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                            planApertura.append(concatenadorApertura).append(objValidacion.getIdValidacion());
                            concatenadorApertura = ",";
                        }
                    }
                }
            }
        }

        // Ultima Versión Oficial y año diferente a all
        String concatenadorValidacion = "";
        if (version.equals("-1") && parametrosReporteDTO.getYear() != 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlanVigencia(entidad, Long.valueOf(idPdd),
                        parametrosReporteDTO.getYear());

                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }

        // Ultima Versión Oficial y año igual a all
        if (version.equals("-1") && parametrosReporteDTO.getYear() == 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlan(entidad, Long.valueOf(idPdd));

                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }

        if (StringUtils.isEmpty(validacion.toString())) {
            validacion.append("-1");
        }

        if (StringUtils.isEmpty(planApertura.toString())) {
            planApertura.append("-1");
        }

        // Filtro por proyecto
        StringBuilder proyectosInversionConcatenados = new StringBuilder();
        if (!parametrosReporteDTO.getIdProyecto().equals("0")) {
            proyectosInversionConcatenados.append(parametrosReporteDTO.getIdProyecto());
        } else {
            FiltroProyectoInversionDTO request = new FiltroProyectoInversionDTO();
            String parametro = "";
            TypeReference<List<BpProyectoInversionDTO>> typeReferenceListBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
            };
            concatenadorApertura = "";
            for (String entidad : entidadesList) {
                request.setCodigoEntidad(entidad);
                request.setIdPLanDesarrollo(parametrosReporteDTO.getIdPdd());
                try {
                    parametro = mapper.writeValueAsString(request);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.CONSULTAR_PROYECTO_INVERSION_REPORTES_PA, NHSPDDConstantes.TIPO_CORE);
                List<Long> idsProyectos = mapper
                        .convertValue(genericoproyectos.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO)
                        .stream()
                        .mapToLong(BpProyectoInversionDTO::getIdProyInversion).boxed().collect(Collectors.toList());
                for (Long idProyInversion : idsProyectos) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                    concatenadorApertura = ",";
                }

            }
        }

        // TODO:
        // REPORTE HISTORICO 14_SEGUIMIENTO_POT_ENTIDAD
        // Se valida que existe el proyecto de validación o de apertura
        if ((!validacion.toString().equals("-1") || !planApertura.toString().equals("-1")) && !planificacionVigente) {
            StringBuilder proyectosAux = proyectosInversionConcatenados;
            proyectosInversionConcatenados = new StringBuilder();
            ReportesParamsDTO request = new ReportesParamsDTO();
            String parametro = "";
            TypeReference<List<Long>> typeReferenceListIdProyectoInversion = new TypeReference<List<Long>>() {
            };
            concatenadorApertura = "";
            for (String entidad : entidadesList) {
                request.setCodigoEntidad(entidad);
                request.setIdPdd(parametrosReporteDTO.getIdPdd());
                if (Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                    request.setPlanValidacion(validacion.toString());
                } else {
                    request.setPlanApertura(planApertura.toString());
                }
                request.setProyectoConcat(proyectosAux.toString().replace(",", ";"));
                try {
                    parametro = mapper.writeValueAsString(request);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.OBTENER_PROYECTOS_HISTORICOS_UBICACION_DE_LA_INVERSION,
                        NHSPDDConstantes.TIPO_CORE);
                List<Long> idsProyectos = mapper.convertValue(genericoproyectos.getLstObjectsDTO(),
                        typeReferenceListIdProyectoInversion);
                for (Long idProyInversion : idsProyectos) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                    concatenadorApertura = ",";
                }

            }
        }

        // Llenar Parametros procedimiento SP_REPOUI_14_SEGUIMIENTO_POT_ENTIDAD
        parametrosReporteDTO.setPlanApertura(planApertura.toString());
        parametrosReporteDTO.setPlanValidacion(validacion.toString());
        parametrosReporteDTO.setProyectoConcat(proyectosInversionConcatenados.toString());

        ArgumentoListaSimpleDTO listaSimple = getObtenerListaSimplePorId(Long.valueOf(version));
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Long.valueOf(idPdd));
        if (!planificacionVigente) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_VERSION_REPORT, planApertura.toString());
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_VALIDACION_REPORT, validacion.toString());
        }

        parameters.put(NHSPDDConstantes.CORE_CONTROLER_CODIGO_ENTIDAD_REPORT, idEntidad);

        parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_PROY_INVERSION_REPORT,
                proyectosInversionConcatenados.toString());

        parameters.put(NHSPDDConstantes.CORE_CONTROLER_TIPO_DOC_REPORT, parametrosReporteDTO.getTipoDoc());

        if (!parametrosReporteDTO.getYear().equals(1L)) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_YEAR_REPORT, parametrosReporteDTO.getYear());
        }
        if (!version.equals("-1")) {
            if (!listaSimple.getResultado().isEmpty()) {
                parameters.put(NHSPDDConstantes.CORE_CONTROLER_PIE_PAGINA_REPORT, listaSimple.getResultado());
            }
        } else {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_PIE_PAGINA_REPORT,
                    NHSPDDConstantes.CORE_CONTROLER_ULTIMA_VERSION);
        }

        if (parametrosReporteDTO.getFechaReporte() != null) {
            // Obtener fecha de corte
            PaAfsPlanificacionDTO fechaCorteReporte = obtenerFechaCorteReportes(parametrosReporteDTO.getFechaReporte());
            if (fechaCorteReporte.getFechaReporte() != null) {
                parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, fechaCorteReporte.getFechaReporte());
            }
        } else {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, "Última Versión Oficial");
        }
        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        // Obligatorio para el consumo de reportes PA
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        respuestaReporteDTO.setParametros(parameters);
        String rutaReporte;
        if (!planificacionVigente) {
            if (parametrosReporteDTO.getYear().equals(1L)) {
                rutaReporte = this.paRepoUI14SeguimientoPotEntidad;
            } else {
                rutaReporte = this.paRepoUI14SeguimientoPotEntidadYear;
            }
        } else {
            if (parametrosReporteDTO.getYear().equals(1L)) {
                rutaReporte = this.paRepoUI14SeguimientoPotEntidadVersionActual;
            } else {
                rutaReporte = this.paRepoUI14SeguimientoPotEntidadVersionActualYear;
            }
        }
        respuestaReporteDTO.setNombrePlantilla("14_SEGUIMIENTO_POT_ENTIDAD");

        respuestaReporteDTO.setRutaReporte(rutaReporte);
        spddLogger.mensajeLogger(CONST_URL_REPORT + rutaReporte, NHSPDDConstantes.SEVERIDAD_INFO,
                ReportesPAController.class);
        respuestaReporteDTO.setConexionBD(true);
        respuestaReporteDTO.setUsuarioSolicitud(usuarioSolicitud);
        respuestaReporteDTO.setFiltrosUtilizados(filtrosUtilizados);
        respuestaReporteDTO.setEsAdminAFS(esAdmin);
        RespuestaReporteDTO report = genericoReportesPA(respuestaReporteDTO);
        respuestaReporteDTO.setMensajeRespuesta(report.getMensajeRespuesta());
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }

    /**
     * Obtiener reportes Temas transversales
     *
     * @param parametrosReporteDTO Objeto con datos enviados por formulario
     * @return Base64 con reporte solicitado
     */
    @PostMapping("/obtener_reportes_temas_transversales")
    @ResponseBody
    public RespuestaReporteDTO generacionReporteTemaTransversal(
            @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
            ReportesParamsDTO parametrosReporteDTO) {
        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
                break;
            }
        }
        String usuarioSolicitud = null;
        if (!esAdmin) {
            usuarioSolicitud = usuarioSesion;
        }
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";
        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        String version = String.valueOf(parametrosReporteDTO.getVersion());
        String fechaReporte = String.valueOf(parametrosReporteDTO.getFechaReporte());
        String idEntidad = parametrosReporteDTO.getCodigoEntidad();
        StringBuilder idTema = new StringBuilder(parametrosReporteDTO.getIdTemaTransversal());
        String valorReporte = parametrosReporteDTO.getSelectReporte();

        String filtrosUtilizados = "UITT_" + idPdd + "_" + parametrosReporteDTO.getYear() + "_" + version
                + "_" + fechaReporte + "_" + idEntidad + "_" + idTema;

        StringBuilder planApertura = new StringBuilder();

        TypeReference<List<PddTemaTransversalDTO>> typeReferenceListPddTemaTransversalDTO = new TypeReference<List<PddTemaTransversalDTO>>() {
        };

        if (StringUtils.isEmpty(idTema.toString())) { // Si no existe filtro de temas transversales
            idTema = new StringBuilder();
            GenericoDTO genericoTemas = listaGenericoRepo.get("/pareporte/get-pa-select-temaTransversal/" + idPdd,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            List<PddTemaTransversalDTO> listaTemas = mapper.convertValue(genericoTemas.getLstObjectsDTO(),
                    typeReferenceListPddTemaTransversalDTO);
            String concatenador = "";
            for (PddTemaTransversalDTO tema : listaTemas) {
                idTema.append(concatenador).append(tema.getIdTema());
                concatenador = ",";
            }
        }

        StringBuilder validacion = new StringBuilder();

        String[] entidadesList;

        TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };

        if (idEntidad.equals("-2")) {
            // Consumir ws de todas las entidades distritales y obtener ese valor en la
            // variable entidadesList
            GenericoDTO entidadDistrital = getEntidadesDistritalesTemaTransversal(
                    Arrays.stream(idTema.toString().split(",")).map(s -> Long.parseLong(s.trim()))
                            .collect(Collectors.toList()),
                    Long.parseLong(idPdd));
            if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }

        } else if (idEntidad.equals("-1")) {
            // Consumir ws de todas las alcaldias y obtener ese valor en la variable
            // entidadesList
            GenericoDTO alcaldiasEntidades = getEntidadesAlcaldiasTemaTransversal(
                    Arrays.stream(idTema.toString().split(",")).map(s -> Long.parseLong(s.trim()))
                            .collect(Collectors.toList()),
                    Long.parseLong(idPdd));
            if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }

        } else if (idEntidad.contains(";")) { // Si seleccionó todas
            GenericoDTO alcaldiasEntidades = getTodasEntidadesTemaTransversal(
                    Arrays.stream(idTema.toString().split(",")).map(s -> Long.parseLong(s.trim()))
                            .collect(Collectors.toList()),
                    Long.parseLong(idPdd));
            if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = entidades.stream().map(EntidadDTO::getCodigoEntidad)
                        .filter(k -> Arrays.asList(idEntidad.split(";")).contains(k)).toArray(String[]::new);
            } else {
                entidadesList = new String[0];
            }
        } else {
            entidadesList = idEntidad.split(";");
        }

        TypeReference<List<VPlanificacionesEntidadDTO>> typeReferenceVplanDto = new TypeReference<List<VPlanificacionesEntidadDTO>>() {
        };
        String concatenadorApertura = "";
        String concatenadorValidacion2 = "";
        boolean planificacionVigente = false;
        // Si es diferente a Ultima Versión Oficial
        if (!version.equals("-1")) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoApertura = getVersionReporte(version, fechaReporte, entidad);

                ReglaNegocioLsDTO reglaNegocioSeguimiento = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                ReglaNegocioLsDTO reglaNegocioActualizacion = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                                + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION,
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                if (genericoApertura.getLstObjectsDTO() != null && !genericoApertura.getLstObjectsDTO().isEmpty()) {
                    if (!Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                        TypeReference<List<PaAfsPlanAperturaDTO>> typeListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                        };
                        List<PaAfsPlanAperturaDTO> planAperturaDTOList = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanAperturaDTO);
                        planApertura.append(concatenadorApertura).append(planAperturaDTOList.get(0).getIdApertura());
                        if (!planificacionVigente) {
                            planificacionVigente = planAperturaDTOList.get(0).getEstado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO);
                        }
                        concatenadorApertura = ",";
                        if (!Long.valueOf(version).equals(reglaNegocioActualizacion.getValor())) {
                            VPlanificacionesEntidadDTO objPlanEntidad = new VPlanificacionesEntidadDTO();
                            objPlanEntidad.setCodigoEntidad(planAperturaDTOList.get(0).getCodigoEntidad());
                            objPlanEntidad.setIdPlanDesarrollo(planAperturaDTOList.get(0).getIdPlanDesarrollo());
                            objPlanEntidad.setFecha(planAperturaDTOList.get(0).getFechaCierre());
                            objPlanEntidad.setVigencia(planAperturaDTOList.get(0).getVigencia());
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion2 = ",";
                                }
                            }
                        } else {
                            GenericoDTO versionProRepro = getVplanificacionVersionValidacion(entidad,
                                    Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                    planAperturaDTOList.get(0).getVigenciaPlanificacion());
                            List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                    .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                            for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                concatenadorValidacion2 = ",";
                            }
                        }
                    } else {
                        TypeReference<List<PaAfsPlanValidacionDTO>> typeListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
                        };
                        List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTOS = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanValidacionDTO);
                        validacion.append(concatenadorValidacion2)
                                .append(paAfsPlanValidacionDTOS.get(0).getIdValidacion());
                        if (!planificacionVigente) {
                            planificacionVigente = paAfsPlanValidacionDTOS.get(0).getValidado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO);
                        }
                        concatenadorValidacion2 = ",";
                        GenericoDTO versionProRepro = getVplanificacionVersionValidacionDiferenteSeguimiento(entidad,
                                Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                paAfsPlanValidacionDTOS.get(0).getVigenciaPlanificacion());
                        List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                        for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                            planApertura.append(concatenadorApertura).append(objValidacion.getIdValidacion());
                            concatenadorApertura = ",";
                        }
                    }
                }
            }
        }

        // Ultima Versión Oficial y año diferente a all
        String concatenadorValidacion = "";
        if (version.equals("-1") && parametrosReporteDTO.getYear() != 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlanVigencia(entidad, Long.valueOf(idPdd),
                        parametrosReporteDTO.getYear());

                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }
        // Ultima Versión Oficial y año igual a all
        if (version.equals("-1") && parametrosReporteDTO.getYear() == 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlan(entidad, Long.valueOf(idPdd));

                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }

        if (StringUtils.isEmpty(validacion.toString())) {
            validacion.append("-1");
        }

        if (StringUtils.isEmpty(planApertura.toString())) {
            planApertura.append("-1");
        }

        // Llenar Parametros procedimiento SP_REPOTTRANS_03_ENTIDAD
        parametrosReporteDTO.setPlanApertura(planApertura.toString());
        parametrosReporteDTO.setPlanValidacion(validacion.toString());
        parametrosReporteDTO.setIdTemaTransversal(idTema.toString());

        ArgumentoListaSimpleDTO listaSimple = getObtenerListaSimplePorId(Long.valueOf(version));
        HashMap<String, Object> parameters = new HashMap<>();

        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Long.valueOf(idPdd));
        parameters.put("TEMA", idTema.toString());
        if (!planificacionVigente) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_VERSION_REPORT, planApertura.toString());
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_VALIDACION_REPORT, validacion.toString());
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_CODIGO_ENTIDAD_REPORT, idEntidad);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_TIPO_DOC_REPORT, parametrosReporteDTO.getTipoDoc());
        if (!parametrosReporteDTO.getYear().equals(1L)) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_YEAR_REPORT, parametrosReporteDTO.getYear());
        }
        if (!version.equals("-1")) {
            if (!listaSimple.getResultado().isEmpty()) {
                parameters.put(NHSPDDConstantes.CORE_CONTROLER_PIE_PAGINA_REPORT, listaSimple.getResultado());
            }
        } else {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_PIE_PAGINA_REPORT,
                    NHSPDDConstantes.CORE_CONTROLER_ULTIMA_VERSION);
        }
        if (parametrosReporteDTO.getFechaReporte() != null) {
            // Obtener fecha de corte
            PaAfsPlanificacionDTO fechaCorteReporte = obtenerFechaCorteReportes(parametrosReporteDTO.getFechaReporte());
            if (fechaCorteReporte.getFechaReporte() != null) {
                parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, fechaCorteReporte.getFechaReporte());
            }
        } else {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, "Última Versión Oficial");
        }
        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        // Obligatorio para el consumo de reportes PA
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.PARAMETER_TIPO_PROCESO, parametrosReporteDTO.getVersion());
        respuestaReporteDTO.setParametros(parameters);
        String rutaReporte;
        if (valorReporte.equals("3")) {
            if (!planificacionVigente) {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoTrans03Entidad;
                } else {
                    rutaReporte = this.paRepoTrans03EntidadYear;
                }
            } else {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoTrans03EntidadVersionActual;
                } else {
                    rutaReporte = this.paRepoTrans03EntidadVersionActualYear;
                }
            }

        } else {
            if (!planificacionVigente) {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoTrans03Localizacion;
                } else {
                    rutaReporte = this.paRepoTrans03LocalizacionYear;
                }
            } else {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoTrans03LocalizacionVersionActual;
                } else {
                    rutaReporte = this.paRepoTrans03LocalizacionVersionActualYear;
                }
            }

        }
        if (valorReporte.equals("3")) {
            respuestaReporteDTO.setNombrePlantilla("TRANS_03_ENTIDAD");
        } else {
            respuestaReporteDTO.setNombrePlantilla("TRANS_03_LOCALIZACION");
        }

        respuestaReporteDTO.setRutaReporte(rutaReporte);
        spddLogger.mensajeLogger(CONST_URL_REPORT + rutaReporte, NHSPDDConstantes.SEVERIDAD_INFO,
                ReportesPAController.class);
        respuestaReporteDTO.setConexionBD(true);
        respuestaReporteDTO.setUsuarioSolicitud(usuarioSolicitud);
        respuestaReporteDTO.setFiltrosUtilizados(filtrosUtilizados);
        respuestaReporteDTO.setEsAdminAFS(esAdmin);
        RespuestaReporteDTO report = genericoReportesPA(respuestaReporteDTO);
        respuestaReporteDTO.setMensajeRespuesta(report.getMensajeRespuesta());
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }

    /**
     * Obtiener reportes politica publica
     *
     * @param parametrosReporteDTO Objeto con datos enviados por formulario
     * @param usuarioSesion        Usuario logueado
     * @return Base64 con reporte solicitado
     */
    @PostMapping("/obtener_reportes_politica_publica")
    @ResponseBody
    public RespuestaReporteDTO generacionReportePoliticaPublica(
            @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
            ReportesParamsDTO parametrosReporteDTO) {
        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
                break;
            }
        }
        String usuarioSolicitud = null;
        if (!esAdmin) {
            usuarioSolicitud = usuarioSesion;
        }
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";
        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        String politicaPublica = parametrosReporteDTO.getIdPoliticaPublica();
        String version = String.valueOf(parametrosReporteDTO.getVersion());
        String fechaReporte = String.valueOf(parametrosReporteDTO.getFechaReporte());

        String filtrosUtilizados = "UIPP_" + idPdd + "_" + parametrosReporteDTO.getYear() + "_" + version
                + "_" + fechaReporte + "_" + politicaPublica;

        StringBuilder planApertura = new StringBuilder();
        StringBuilder validacion = new StringBuilder();

        String[] entidadesList;

        TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };

        // Consumir ws de todas las entidades por politicas y idPdd
        GenericoDTO entidadDistrital = getTodasEntidadesPorPoliticaPublicaIdPdd(Arrays
                        .stream(politicaPublica.split(",")).map(s -> Long.parseLong(s.trim())).collect(Collectors.toList()),
                Long.parseLong(idPdd));
        List<String> entidadesUsuario = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion).stream()
                .map(UsuarioEntidadDTO::getCodigoEntidad).collect(Collectors.toList());
        if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
            List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                    typeReferenceListEntidadDTO);
            entidadesList = new String[entidadesUsuario.size()];
            entidades.stream().map(EntidadDTO::getCodigoEntidad).filter(entidadesUsuario::contains)
                    .collect(Collectors.toList()).toArray(entidadesList);
        } else {
            entidadesList = new String[0];
        }

        TypeReference<List<VPlanificacionesEntidadDTO>> typeReferenceVplanDto = new TypeReference<List<VPlanificacionesEntidadDTO>>() {
        };
        String concatenadorApertura = "";
        String concatenadorValidacion2 = "";

        ReglaNegocioLsDTO reglaNegocioSeguimiento = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioActualizacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        boolean planificacionVigente = false;
        // Si es diferente a Ultima Versión Oficial
        if (!version.equals("-1")) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoApertura = getVersionReporte(version, fechaReporte, entidad);

                if (genericoApertura.getLstObjectsDTO() != null && !genericoApertura.getLstObjectsDTO().isEmpty()) {
                    if (!Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                        TypeReference<List<PaAfsPlanAperturaDTO>> typeListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                        };
                        List<PaAfsPlanAperturaDTO> planAperturaDTOList = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanAperturaDTO);
                        planApertura.append(concatenadorApertura).append(planAperturaDTOList.get(0).getIdApertura());
                        if (!planificacionVigente) {
                            planificacionVigente = planAperturaDTOList.get(0).getEstado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO);
                        }
                        concatenadorApertura = ",";
                        if (!Long.valueOf(version).equals(reglaNegocioActualizacion.getValor())) {
                            VPlanificacionesEntidadDTO objPlanEntidad = new VPlanificacionesEntidadDTO();
                            objPlanEntidad.setCodigoEntidad(planAperturaDTOList.get(0).getCodigoEntidad());
                            objPlanEntidad.setIdPlanDesarrollo(planAperturaDTOList.get(0).getIdPlanDesarrollo());
                            objPlanEntidad.setFecha(planAperturaDTOList.get(0).getFechaCierre());
                            objPlanEntidad.setVigencia(planAperturaDTOList.get(0).getVigencia());
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion2 = ",";
                                }
                            }
                        } else {
                            GenericoDTO versionProRepro = getVplanificacionVersionValidacion(entidad,
                                    Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                    planAperturaDTOList.get(0).getVigenciaPlanificacion());
                            List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                    .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                            for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                concatenadorValidacion2 = ",";
                            }
                        }
                    } else {
                        TypeReference<List<PaAfsPlanValidacionDTO>> typeListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
                        };
                        List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTOS = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanValidacionDTO);
                        validacion.append(concatenadorValidacion2)
                                .append(paAfsPlanValidacionDTOS.get(0).getIdValidacion());
                        if (!planificacionVigente) {
                            planificacionVigente = paAfsPlanValidacionDTOS.get(0).getValidado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO);
                        }
                        concatenadorValidacion2 = ",";
                        GenericoDTO versionProRepro = getVplanificacionVersionValidacionDiferenteSeguimiento(entidad,
                                Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                paAfsPlanValidacionDTOS.get(0).getVigenciaPlanificacion());
                        List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                        for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                            planApertura.append(concatenadorApertura).append(objValidacion.getIdValidacion());
                            concatenadorApertura = ",";
                        }
                    }
                }
            }
        }

        // Ultima Versión Oficial y año diferente a all
        String concatenadorValidacion = "";
        if (version.equals("-1") && parametrosReporteDTO.getYear() != 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlanVigencia(entidad, Long.valueOf(idPdd),
                        parametrosReporteDTO.getYear());

                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }

        // Ultima Versión Oficial y año igual a all
        if (version.equals("-1") && parametrosReporteDTO.getYear() == 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlan(entidad, Long.valueOf(idPdd));

                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }

        if (StringUtils.isEmpty(validacion.toString())) {
            validacion.append("-1");
        }

        if (StringUtils.isEmpty(planApertura.toString())) {
            planApertura.append("-1");
        }

        String entidades = "";

        // Llenar Parametros procedimiento SP_REPOPOLITICAS_06_LOCALIZACION
        parametrosReporteDTO.setPlanApertura(planApertura.toString());
        parametrosReporteDTO.setPlanValidacion(validacion.toString());
        parametrosReporteDTO.setPoliticaPro(politicaPublica);

        ArgumentoListaSimpleDTO listaSimple = getObtenerListaSimplePorId(Long.valueOf(version));
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Long.valueOf(idPdd));

        String rutaReporte;

        if (!planificacionVigente) {
            if (parametrosReporteDTO.getYear().equals(1L)) {
                rutaReporte = this.paRepoPoliticas06Localizacion;
            } else {
                rutaReporte = this.paRepoPoliticas06LocalizacionYear;
            }
        } else {
            // Validacion de estidades version actual
            GenericoDTO genericoApertura = getVersionReportePlanificacion(version, fechaReporte);

            if (genericoApertura.getLstObjectsDTO() != null && !genericoApertura.getLstObjectsDTO().isEmpty()) {
                if (!Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                    TypeReference<List<PaAfsPlanAperturaDTO>> typeListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                    };
                    List<PaAfsPlanAperturaDTO> planAperturaDTOList = mapper
                            .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanAperturaDTO);
                    entidades = planAperturaDTOList.stream().map(PaAfsPlanAperturaDTO::getCodigoEntidad)
                            .collect(Collectors.joining(";"));
                } else {
                    TypeReference<List<PaAfsPlanValidacionDTO>> typeListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
                    };
                    List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTOS = mapper
                            .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanValidacionDTO);
                    entidades = paAfsPlanValidacionDTOS.stream().map(PaAfsPlanValidacionDTO::getCodigoEntidad)
                            .collect(Collectors.joining(";"));
                }
            }
            if (parametrosReporteDTO.getYear().equals(1L)) {
                rutaReporte = this.paRepoPoliticas06LocalizacionVersionActual;
            } else {
                rutaReporte = this.paRepoPoliticas06LocalizacionVersionActualYear;
            }
        }

        if (!planificacionVigente) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_VERSION_REPORT, planApertura.toString());
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_VALIDACION_REPORT, validacion.toString());
        }
        if (!Objects.equals(entidades, "")) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_CODIGO_ENTIDAD_REPORT, entidades);
        }
        parameters.put("POLITICA_PUBLICA", politicaPublica);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_TIPO_DOC_REPORT, parametrosReporteDTO.getTipoDoc());
        if (!parametrosReporteDTO.getYear().equals(1L)) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_YEAR_REPORT, parametrosReporteDTO.getYear());
        }
        if (!version.equals("-1")) {
            if (!listaSimple.getResultado().isEmpty()) {
                parameters.put(NHSPDDConstantes.CORE_CONTROLER_PIE_PAGINA_REPORT, listaSimple.getResultado());
            }
        } else {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_PIE_PAGINA_REPORT,
                    NHSPDDConstantes.CORE_CONTROLER_ULTIMA_VERSION);
        }
        if (parametrosReporteDTO.getFechaReporte() != null) {
            // Obtener fecha de corte
            PaAfsPlanificacionDTO fechaCorteReporte = obtenerFechaCorteReportes(parametrosReporteDTO.getFechaReporte());
            if (fechaCorteReporte.getFechaReporte() != null) {
                parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, fechaCorteReporte.getFechaReporte());
            }
        } else {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, "Última Versión Oficial");
        }
        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        // Obligatorio para el consumo de reportes PA
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        respuestaReporteDTO.setParametros(parameters);

        respuestaReporteDTO.setNombrePlantilla("POLITICAS_06_LOCALIZACION");

        respuestaReporteDTO.setRutaReporte(rutaReporte);
        spddLogger.mensajeLogger(CONST_URL_REPORT + rutaReporte, NHSPDDConstantes.SEVERIDAD_INFO,
                ReportesPAController.class);
        respuestaReporteDTO.setConexionBD(true);
        respuestaReporteDTO.setUsuarioSolicitud(usuarioSolicitud);
        respuestaReporteDTO.setFiltrosUtilizados(filtrosUtilizados);
        respuestaReporteDTO.setEsAdminAFS(esAdmin);
        RespuestaReporteDTO report = genericoReportesPA(respuestaReporteDTO);
        respuestaReporteDTO.setMensajeRespuesta(report.getMensajeRespuesta());
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }

    /**
     * Obtiener reportes Politica publica por entidad
     *
     * @param parametrosReporteDTO Objeto con datos enviados por formulario
     * @return Base64 con reporte solicitado
     */
    @PostMapping("/obtener_reportes_politica_publica_por_entidad")
    @ResponseBody
    public RespuestaReporteDTO generacionReportePoliticaPublicaPorEntidad(
            @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
            ReportesParamsDTO parametrosReporteDTO) {
        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
                break;
            }
        }
        String usuarioSolicitud = null;
        if (!esAdmin) {
            usuarioSolicitud = usuarioSesion;
        }
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";
        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        String version = String.valueOf(parametrosReporteDTO.getVersion());
        String fechaReporte = String.valueOf(parametrosReporteDTO.getFechaReporte());
        String sector = parametrosReporteDTO.getIdSector();
        String idEntidad = parametrosReporteDTO.getCodigoEntidad();

        String filtrosUtilizados = "UIPPENT_" + idPdd + "_" + parametrosReporteDTO.getYear() + "_" + version
                + "_" + fechaReporte + "_" + sector + "_" + idEntidad + "_" + parametrosReporteDTO.getIdProyecto();

        StringBuilder planApertura = new StringBuilder();

        StringBuilder validacion = new StringBuilder();

        String[] entidadesList;

        TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };
        if (sector.equals("0") && idEntidad.equals("-2")) {
            // Consumir ws de todas las entidades distritales y obtener ese valor en la
            // variable entidadesList
            GenericoDTO entidadDistrital = getEntidadesDistritales();
            if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }
        } else if (sector.equals("0") && idEntidad.equals("-1")) {
            GenericoDTO alcaldiasEntidades = getEntidadesAlcaldias();
            if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }
            // Consumir ws de todas las alcaldias y obtener ese valor en la variable
            // entidadesList
        } else if (idEntidad.equals("-2")) {
            // Consumir ws de todas las entidades distritales por sector y obtener ese valor
            // en la variable entidadesList
            GenericoDTO entidadDistrital = getEntidadDistritalesPorClasificacionSector(sector);
            if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }

        } else if (idEntidad.equals("-1")) {
            GenericoDTO alcaldiasEntidades = getEntidadAlcaldiasPorClasificacionSector(sector);
            if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }
            // Consumir ws de todas las alcaldias por sector y obtener ese valor en la
            // variable entidadesList

        } else {
            entidadesList = idEntidad.split(";");
        }

        TypeReference<List<VPlanificacionesEntidadDTO>> typeReferenceVplanDto = new TypeReference<List<VPlanificacionesEntidadDTO>>() {
        };
        String concatenadorApertura = "";
        String concatenadorValidacion2 = "";
        boolean planificacionVigente = false;
        ReglaNegocioLsDTO reglaNegocioSeguimiento = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioActualizacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        // Si es diferente a Ultima Versión Oficial
        if (!version.equals("-1")) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoApertura = getVersionReporte(version, fechaReporte, entidad);

                if (genericoApertura.getLstObjectsDTO() != null && !genericoApertura.getLstObjectsDTO().isEmpty()) {
                    if (!Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                        TypeReference<List<PaAfsPlanAperturaDTO>> typeListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                        };
                        List<PaAfsPlanAperturaDTO> planAperturaDTOList = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanAperturaDTO);
                        planApertura.append(concatenadorApertura).append(planAperturaDTOList.get(0).getIdApertura());
                        if (!planificacionVigente) {
                            planificacionVigente = planAperturaDTOList.get(0).getEstado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO);
                        }
                        concatenadorApertura = ",";
                        if (!Long.valueOf(version).equals(reglaNegocioActualizacion.getValor())) {
                            VPlanificacionesEntidadDTO objPlanEntidad = new VPlanificacionesEntidadDTO();
                            objPlanEntidad.setCodigoEntidad(planAperturaDTOList.get(0).getCodigoEntidad());
                            objPlanEntidad.setIdPlanDesarrollo(planAperturaDTOList.get(0).getIdPlanDesarrollo());
                            objPlanEntidad.setFecha(planAperturaDTOList.get(0).getFechaCierre());
                            objPlanEntidad.setVigencia(planAperturaDTOList.get(0).getVigencia());
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion2 = ",";
                                }
                            }
                        } else {
                            GenericoDTO versionProRepro = getVplanificacionVersionValidacion(entidad,
                                    Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                    planAperturaDTOList.get(0).getVigenciaPlanificacion());
                            List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                    .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                            for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                concatenadorValidacion2 = ",";
                            }
                        }
                    } else {
                        TypeReference<List<PaAfsPlanValidacionDTO>> typeListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
                        };
                        List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTOS = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanValidacionDTO);
                        validacion.append(concatenadorValidacion2)
                                .append(paAfsPlanValidacionDTOS.get(0).getIdValidacion());
                        if (!planificacionVigente) {
                            planificacionVigente = paAfsPlanValidacionDTOS.get(0).getValidado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO);
                        }
                        concatenadorValidacion2 = ",";
                        GenericoDTO versionProRepro = getVplanificacionVersionValidacionDiferenteSeguimiento(entidad,
                                Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                paAfsPlanValidacionDTOS.get(0).getVigenciaPlanificacion());
                        List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                        for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                            planApertura.append(concatenadorApertura).append(objValidacion.getIdValidacion());
                            concatenadorApertura = ",";
                        }
                    }
                }
            }
        }

        // Ultima Versión Oficial y año diferente a all
        String concatenadorValidacion = "";
        if (version.equals("-1") && parametrosReporteDTO.getYear() != 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlanVigencia(entidad, Long.valueOf(idPdd),
                        parametrosReporteDTO.getYear());

                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }

        // Ultima Versión Oficial y año igual a all
        if (version.equals("-1") && parametrosReporteDTO.getYear() == 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlan(entidad, Long.valueOf(idPdd));

                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }

        if (StringUtils.isEmpty(validacion.toString())) {
            validacion.append("-1");
        }

        if (StringUtils.isEmpty(planApertura.toString())) {
            planApertura.append("-1");
        }

        // Filtro por proyecto
        StringBuilder proyectosInversionConcatenados = new StringBuilder();
        if (!parametrosReporteDTO.getIdProyecto().equals("0")) {
            proyectosInversionConcatenados.append(parametrosReporteDTO.getIdProyecto());
        } else {
            FiltroProyectoInversionDTO request = new FiltroProyectoInversionDTO();
            String parametro = "";
            TypeReference<List<BpProyectoInversionDTO>> typeReferenceListBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
            };
            concatenadorApertura = "";
            for (String entidad : entidadesList) {
                request.setCodigoEntidad(entidad);
                request.setIdPLanDesarrollo(parametrosReporteDTO.getIdPdd());
                try {
                    parametro = mapper.writeValueAsString(request);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.CONSULTAR_PROYECTO_INVERSION_REPORTES_PA, NHSPDDConstantes.TIPO_CORE);
                List<Long> idsProyectos = mapper
                        .convertValue(genericoproyectos.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO)
                        .stream()
                        .mapToLong(BpProyectoInversionDTO::getIdProyInversion).boxed().collect(Collectors.toList());
                for (Long idProyInversion : idsProyectos) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                    concatenadorApertura = ",";
                }

            }
        }

        // TODO:
        // REPORTE HISTORICO 05_POLITICAS_ENTIDAD
        // Se valida que existe el proyecto de validación o de apertura
        if ((!validacion.toString().equals("-1") || !planApertura.toString().equals("-1")) && !planificacionVigente) {
            StringBuilder proyectosAux = proyectosInversionConcatenados;
            proyectosInversionConcatenados = new StringBuilder();
            ReportesParamsDTO request = new ReportesParamsDTO();
            String parametro = "";
            TypeReference<List<Long>> typeReferenceListIdProyectoInversion = new TypeReference<List<Long>>() {
            };
            concatenadorApertura = "";
            for (String entidad : entidadesList) {
                request.setCodigoEntidad(entidad);
                request.setIdPdd(parametrosReporteDTO.getIdPdd());
                if (Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                    request.setPlanValidacion(validacion.toString());
                } else {
                    request.setPlanApertura(planApertura.toString());
                }
                request.setProyectoConcat(proyectosAux.toString().replace(",", ";")); // PENDIENTE!!!
                try {
                    parametro = mapper.writeValueAsString(request);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.OBTENER_PROYECTOS_HISTORICOS_UBICACION_DE_LA_INVERSION,
                        NHSPDDConstantes.TIPO_CORE);
                List<Long> idsProyectos = mapper.convertValue(genericoproyectos.getLstObjectsDTO(),
                        typeReferenceListIdProyectoInversion);
                for (Long idProyInversion : idsProyectos) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                    concatenadorApertura = ",";
                }

            }
        }

        if (StringUtils.isEmpty(proyectosInversionConcatenados.toString())) {
            proyectosInversionConcatenados.append("-1");
        }

        // Llenar Parametros procedimiento SP_REPOPOLITICAS_05_ENTIDAD
        parametrosReporteDTO.setPlanApertura(planApertura.toString());
        parametrosReporteDTO.setPlanValidacion(validacion.toString());
        parametrosReporteDTO.setProyectoConcat(proyectosInversionConcatenados.toString());
        ArgumentoListaSimpleDTO listaSimple = getObtenerListaSimplePorId(Long.valueOf(version));
        HashMap<String, Object> parameters = new HashMap<>();

        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Long.valueOf(idPdd));
        if (!planificacionVigente) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_VERSION_REPORT, planApertura.toString());
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_VALIDACION_REPORT, validacion.toString());
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_CODIGO_ENTIDAD_REPORT, idEntidad);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_PROY_INVERSION_REPORT,
                proyectosInversionConcatenados.toString());
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_TIPO_DOC_REPORT, parametrosReporteDTO.getTipoDoc());
        if (!parametrosReporteDTO.getYear().equals(1L)) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_YEAR_REPORT, parametrosReporteDTO.getYear());
        }
        if (!version.equals("-1")) {
            if (!listaSimple.getResultado().isEmpty()) {
                parameters.put(NHSPDDConstantes.CORE_CONTROLER_PIE_PAGINA_REPORT, listaSimple.getResultado());
            }
        } else {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_PIE_PAGINA_REPORT,
                    NHSPDDConstantes.CORE_CONTROLER_ULTIMA_VERSION);
        }
        if (parametrosReporteDTO.getFechaReporte() != null) {
            // Obtener fecha de corte
            PaAfsPlanificacionDTO fechaCorteReporte = obtenerFechaCorteReportes(parametrosReporteDTO.getFechaReporte());
            if (fechaCorteReporte.getFechaReporte() != null) {
                parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, fechaCorteReporte.getFechaReporte());
            }
        } else {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, "Última Versión Oficial");
        }
        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);

        String rutaReporte;
        if (!planificacionVigente) {
            if (parametrosReporteDTO.getYear().equals(1L)) {
                rutaReporte = this.paRepoPoliticas05Entidad;
            } else {
                rutaReporte = this.paRepoPoliticas05EntidadYear;
            }
        } else {
            if (parametrosReporteDTO.getYear().equals(1L)) {
                rutaReporte = this.paRepoPoliticas05EntidadVersionActual;
            } else {
                rutaReporte = this.paRepoPoliticas05EntidadVersionActualYear;
            }
        }

        // Obligatorio para el consumo de reportes PA
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        respuestaReporteDTO.setParametros(parameters);

        respuestaReporteDTO.setNombrePlantilla("05_POLITICAS_ENTIDAD");

        respuestaReporteDTO.setRutaReporte(rutaReporte);
        spddLogger.mensajeLogger(CONST_URL_REPORT + rutaReporte, NHSPDDConstantes.SEVERIDAD_INFO,
                ReportesPAController.class);
        respuestaReporteDTO.setConexionBD(true);
        respuestaReporteDTO.setUsuarioSolicitud(usuarioSolicitud);
        respuestaReporteDTO.setFiltrosUtilizados(filtrosUtilizados);
        respuestaReporteDTO.setEsAdminAFS(esAdmin);
        RespuestaReporteDTO report = genericoReportesPA(respuestaReporteDTO);
        respuestaReporteDTO.setMensajeRespuesta(report.getMensajeRespuesta());
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());
        return respuestaReporteDTO;
    }

    /**
     * Obtiener reportes equipamiento
     *
     * @param parametrosReporteDTO Objeto con datos enviados por formulario
     * @return Base64 con reporte solicitado
     */
    @PostMapping("/obtener_reportes_equipamiento")
    @ResponseBody
    public RespuestaReporteDTO generarReporteEquipamiento(
            @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
            ReportesParamsDTO parametrosReporteDTO) {
        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
                break;
            }
        }
        String usuarioSolicitud = null;
        if (!esAdmin) {
            usuarioSolicitud = usuarioSesion;
        }
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";
        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        String version = String.valueOf(parametrosReporteDTO.getVersion());
        String fechaReporte = String.valueOf(parametrosReporteDTO.getFechaReporte());
        String idEntidad = parametrosReporteDTO.getCodigoEntidad();
        String equipamiento = parametrosReporteDTO.getEquipamiento();
        String valorReporte = parametrosReporteDTO.getSelectReporte();

        String filtrosUtilizados = "UIEQ_" + idPdd + "_" + parametrosReporteDTO.getYear() + "_" + version
                + "_" + fechaReporte + "_" + idEntidad + "_" + parametrosReporteDTO.getIdProyecto() + "_"
                + equipamiento;

        StringBuilder planApertura = new StringBuilder();

        StringBuilder validacion = new StringBuilder();

        String[] entidadesList;

        TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };

        if (idEntidad.equals("-2")) {
            // Consumir ws de todas las entidades distritales y obtener ese valor en la
            // variable entidadesList
            GenericoDTO entidadDistrital;
            if (valorReporte.equals("7")) {
                entidadDistrital = getEntidadesDistritales();
            } else {
                entidadDistrital = getEntidadesDistritalesPorEquipamiento(parametrosReporteDTO);
            }
            if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }

        } else if (idEntidad.equals("-1")) {
            GenericoDTO alcaldiasEntidades;
            if (valorReporte.equals("7")) {
                alcaldiasEntidades = getEntidadesAlcaldias();
            } else {
                alcaldiasEntidades = getEntidadesAlcaldiasPorEquipamiento(parametrosReporteDTO);
            }
            if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }
            // Consumir ws de todas las alcaldias y obtener ese valor en la variable
            // entidadesList

        } else {
            entidadesList = idEntidad.split(";");
        }

        TypeReference<List<VPlanificacionesEntidadDTO>> typeReferenceVplanDto = new TypeReference<List<VPlanificacionesEntidadDTO>>() {
        };
        String concatenadorApertura = "";
        String concatenadorValidacion2 = "";
        boolean planificacionVigente = false;
        ReglaNegocioLsDTO reglaNegocioSeguimiento = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioActualizacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        // Si es diferente a Ultima Versión Oficial
        if (!version.equals("-1")) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoApertura = getVersionReporte(version, fechaReporte, entidad);

                if (genericoApertura.getLstObjectsDTO() != null && !genericoApertura.getLstObjectsDTO().isEmpty()) {
                    if (!Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                        TypeReference<List<PaAfsPlanAperturaDTO>> typeListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                        };
                        List<PaAfsPlanAperturaDTO> planAperturaDTOList = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanAperturaDTO);
                        planApertura.append(concatenadorApertura).append(planAperturaDTOList.get(0).getIdApertura());
                        if (!planificacionVigente) {
                            planificacionVigente = planAperturaDTOList.get(0).getEstado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO);
                        }
                        concatenadorApertura = ",";
                        if (!Long.valueOf(version).equals(reglaNegocioActualizacion.getValor())) {
                            VPlanificacionesEntidadDTO objPlanEntidad = new VPlanificacionesEntidadDTO();
                            objPlanEntidad.setCodigoEntidad(planAperturaDTOList.get(0).getCodigoEntidad());
                            objPlanEntidad.setIdPlanDesarrollo(planAperturaDTOList.get(0).getIdPlanDesarrollo());
                            objPlanEntidad.setFecha(planAperturaDTOList.get(0).getFechaCierre());
                            objPlanEntidad.setVigencia(planAperturaDTOList.get(0).getVigencia());
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion2 = ",";
                                }
                            }
                        } else {
                            GenericoDTO versionProRepro = getVplanificacionVersionValidacion(entidad,
                                    Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                    planAperturaDTOList.get(0).getVigenciaPlanificacion());
                            List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                    .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                            for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                concatenadorValidacion2 = ",";
                            }
                        }
                    } else {
                        TypeReference<List<PaAfsPlanValidacionDTO>> typeListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
                        };
                        List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTOS = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanValidacionDTO);
                        validacion.append(concatenadorValidacion2)
                                .append(paAfsPlanValidacionDTOS.get(0).getIdValidacion());
                        if (!planificacionVigente) {
                            planificacionVigente = paAfsPlanValidacionDTOS.get(0).getValidado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO);
                        }
                        concatenadorValidacion2 = ",";
                        GenericoDTO versionProRepro = getVplanificacionVersionValidacionDiferenteSeguimiento(entidad,
                                Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                paAfsPlanValidacionDTOS.get(0).getVigenciaPlanificacion());
                        List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                        for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                            planApertura.append(concatenadorApertura).append(objValidacion.getIdValidacion());
                            concatenadorApertura = ",";
                        }
                    }
                }
            }
        }

        // Ultima Versión Oficial y año diferente a all
        String concatenadorValidacion = "";
        if (version.equals("-1") && parametrosReporteDTO.getYear() != 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlanVigencia(entidad, Long.valueOf(idPdd),
                        parametrosReporteDTO.getYear());

                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }

        // Ultima Versión Oficial y año igual a all
        if (version.equals("-1") && parametrosReporteDTO.getYear() == 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlan(entidad, Long.valueOf(idPdd));

                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }

        if (StringUtils.isEmpty(validacion.toString())) {
            validacion.append("-1");
        }

        if (StringUtils.isEmpty(planApertura.toString())) {
            planApertura.append("-1");
        }

        // Filtro por proyecto
        StringBuilder proyectosInversionConcatenados = new StringBuilder();
        if (!parametrosReporteDTO.getIdProyecto().equals("0")) {
            proyectosInversionConcatenados.append(parametrosReporteDTO.getIdProyecto());
        } else {
            FiltroProyectoInversionDTO request = new FiltroProyectoInversionDTO();
            String parametro = "";
            TypeReference<List<BpProyectoInversionDTO>> typeReferenceListBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
            };
            concatenadorApertura = "";
            for (String entidad : entidadesList) {
                request.setCodigoEntidad(entidad);
                request.setIdPLanDesarrollo(parametrosReporteDTO.getIdPdd());
                try {
                    parametro = mapper.writeValueAsString(request);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.CONSULTAR_PROYECTO_INVERSION_REPORTES_PA, NHSPDDConstantes.TIPO_CORE);
                List<Long> idsProyectos = mapper
                        .convertValue(genericoproyectos.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO)
                        .stream()
                        .mapToLong(BpProyectoInversionDTO::getIdProyInversion).boxed().collect(Collectors.toList());
                for (Long idProyInversion : idsProyectos) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                    concatenadorApertura = ",";
                }

            }
        }

        // TODO:
        // REPORTE HISTORICO 07_EQUIPAMIENTO_ENTIDAD, 08_EQUIPAMIENTO
        // Se valida que existe el proyecto de validación o de apertura
        if ((!validacion.toString().equals("-1") || !planApertura.toString().equals("-1")) && !planificacionVigente) {
            StringBuilder proyectosAux = proyectosInversionConcatenados;
            proyectosInversionConcatenados = new StringBuilder();
            ReportesParamsDTO request = new ReportesParamsDTO();
            String parametro = "";
            TypeReference<List<Long>> typeReferenceListIdProyectoInversion = new TypeReference<List<Long>>() {
            };
            concatenadorApertura = "";
            for (String entidad : entidadesList) {
                request.setCodigoEntidad(entidad);
                request.setIdPdd(parametrosReporteDTO.getIdPdd());
                if (Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                    request.setPlanValidacion(validacion.toString());
                } else {
                    request.setPlanApertura(planApertura.toString());
                }
                request.setProyectoConcat(proyectosAux.toString().replace(",", ";")); // PENDIENTE!!!
                try {
                    parametro = mapper.writeValueAsString(request);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.OBTENER_PROYECTOS_HISTORICOS_UBICACION_DE_LA_INVERSION,
                        NHSPDDConstantes.TIPO_CORE);
                List<Long> idsProyectos = mapper.convertValue(genericoproyectos.getLstObjectsDTO(),
                        typeReferenceListIdProyectoInversion);
                for (Long idProyInversion : idsProyectos) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                    concatenadorApertura = ",";
                }

            }
        }

        String equipo = equipamiento.replace(";", ",");
        // Llenar Parametros procedimiento SP_REPO_07_EQUIP_ENTIDAD -
        // SP_REPO_08_EQUIP_EQUIPAMENTO
        parametrosReporteDTO.setPlanApertura(planApertura.toString());
        parametrosReporteDTO.setPlanValidacion(validacion.toString());
        parametrosReporteDTO.setProyectoConcat(proyectosInversionConcatenados.toString());
        parametrosReporteDTO.setEquipoPro(equipo);

        ArgumentoListaSimpleDTO listaSimple = getObtenerListaSimplePorId(Long.valueOf(version));
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Long.valueOf(idPdd));

        if (!planificacionVigente) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_VERSION_REPORT, planApertura.toString());
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_VALIDACION_REPORT, validacion.toString());
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_CODIGO_ENTIDAD_REPORT, idEntidad);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_PROY_INVERSION_REPORT,
                proyectosInversionConcatenados.toString());
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_TIPO_DOC_REPORT, parametrosReporteDTO.getTipoDoc());
        if (!parametrosReporteDTO.getYear().equals(1L)) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_YEAR_REPORT, parametrosReporteDTO.getYear());
        }
        if (!version.equals("-1")) {
            if (!listaSimple.getResultado().isEmpty()) {
                parameters.put(NHSPDDConstantes.CORE_CONTROLER_PIE_PAGINA_REPORT, listaSimple.getResultado());
            }
        } else {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_PIE_PAGINA_REPORT,
                    NHSPDDConstantes.CORE_CONTROLER_ULTIMA_VERSION);
        }
        if (parametrosReporteDTO.getFechaReporte() != null) {
            // Obtener fecha de corte
            PaAfsPlanificacionDTO fechaCorteReporte = obtenerFechaCorteReportes(parametrosReporteDTO.getFechaReporte());
            if (fechaCorteReporte.getFechaReporte() != null) {
                parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, fechaCorteReporte.getFechaReporte());
            }
        } else {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, "Última Versión Oficial");
        }

        parameters.put("ID_EQUIPAMENTO", equipo);
        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        // Obligatorio para el consumo de reportes PA
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        respuestaReporteDTO.setParametros(parameters);
        String rutaReporte;
        if (valorReporte.equals("7")) {
            if (!planificacionVigente) {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoUI07EquipEntidad;
                } else {
                    rutaReporte = this.paRepoUI07EquipEntidadYear;
                }
            } else {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoUI07EquipEntidadVersionActual;
                } else {
                    rutaReporte = this.paRepoUI07EquipEntidadVersionActualYear;
                }
            }
        } else {
            if (!planificacionVigente) {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoUI08EquipEquipamiento;
                } else {
                    rutaReporte = this.paRepoUI08EquipEquipamientoYear;
                }
            } else {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoUI08EquipEquipamientoVersionActual;
                } else {
                    rutaReporte = this.paRepoUI08EquipEquipamientoVersionActualYear;
                }
            }
        }
        if (valorReporte.equals("7")) {
            respuestaReporteDTO.setNombrePlantilla("07_EQUIPAMIENTO_ENTIDAD");
        } else {
            respuestaReporteDTO.setNombrePlantilla("08_EQUIPAMIENTO");
        }

        respuestaReporteDTO.setRutaReporte(rutaReporte);
        spddLogger.mensajeLogger(CONST_URL_REPORT + rutaReporte, NHSPDDConstantes.SEVERIDAD_INFO,
                ReportesPAController.class);
        respuestaReporteDTO.setConexionBD(true);
        respuestaReporteDTO.setUsuarioSolicitud(usuarioSolicitud);
        respuestaReporteDTO.setFiltrosUtilizados(filtrosUtilizados);
        respuestaReporteDTO.setEsAdminAFS(esAdmin);
        RespuestaReporteDTO report = genericoReportesPA(respuestaReporteDTO);
        respuestaReporteDTO.setMensajeRespuesta(report.getMensajeRespuesta());
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }

    /**
     * Obtiener reportes poblacion
     *
     * @param parametrosReporteDTO Objeto con datos enviados por formulario
     * @return Base64 con reporte solicitado
     */
    @PostMapping("/obtener_reportes_poblacion")
    @ResponseBody
    public RespuestaReporteDTO generarReportePoblacion(
            @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
            ReportesParamsDTO parametrosReporteDTO) {
        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
                break;
            }
        }
        String usuarioSolicitud = null;
        if (!esAdmin) {
            usuarioSolicitud = usuarioSesion;
        }
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";
        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        String version = String.valueOf(parametrosReporteDTO.getVersion());
        String fechaReporte = String.valueOf(parametrosReporteDTO.getFechaReporte());
        String idEntidad = parametrosReporteDTO.getCodigoEntidad();
        String valorReporte = parametrosReporteDTO.getSelectReporte();
        String idPoblacion = parametrosReporteDTO.getIdPoblacion();
        String[] poblacionPart = idPoblacion.split(";");
        String[] returnPob = new String[0];
        for (String aux : poblacionPart) {
            returnPob = aux.split(",");
        }

        String filtrosUtilizados = "UIPOB" + valorReporte + "_" + idPdd + "_" + parametrosReporteDTO.getYear() + "_" + version
                + "_" + fechaReporte + "_" + idEntidad + "_" + parametrosReporteDTO.getIdProyecto() + "_"
                + idPoblacion + "_" + parametrosReporteDTO.getCondicionPoblacional() + "_"
                + parametrosReporteDTO.getLocalidad() + "_" + parametrosReporteDTO.getUpz() + "_"
                + parametrosReporteDTO.getUpz();

        StringBuilder planApertura = new StringBuilder();

        StringBuilder validacion = new StringBuilder();

        String[] entidadesList;

        TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };

        if (idEntidad.equals("-2")) {
            // Consumir ws de todas las entidades distritales y obtener ese valor en la
            // variable entidadesList
            GenericoDTO entidadDistrital = getEntidadesDistritales();

            if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }

        } else if (idEntidad.equals("-1")) {
            GenericoDTO alcaldiasEntidades = getEntidadesAlcaldias();

            if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }
            // Consumir ws de todas las alcaldias y obtener ese valor en la variable
            // entidadesList

        } else {
            entidadesList = idEntidad.split(";");
        }

        TypeReference<List<VPlanificacionesEntidadDTO>> typeReferenceVplanDto = new TypeReference<List<VPlanificacionesEntidadDTO>>() {
        };
        String concatenadorApertura = "";
        String concatenadorValidacion2 = "";
        boolean planificacionVigente = false;
        ReglaNegocioLsDTO reglaNegocioSeguimiento = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioActualizacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        // Si es diferente a Ultima Versión Oficial
        if (!version.equals("-1")) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoApertura = getVersionReporte(version, fechaReporte, entidad);

                if (genericoApertura.getLstObjectsDTO() != null && !genericoApertura.getLstObjectsDTO().isEmpty()) {
                    if (!Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                        TypeReference<List<PaAfsPlanAperturaDTO>> typeListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                        };
                        List<PaAfsPlanAperturaDTO> planAperturaDTOList = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanAperturaDTO);
                        planApertura.append(concatenadorApertura).append(planAperturaDTOList.get(0).getIdApertura());
                        if (!planificacionVigente) {
                            planificacionVigente = planAperturaDTOList.get(0).getEstado()
                                    .equals(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO);
                        }
                        concatenadorApertura = ",";
                        if (!Long.valueOf(version).equals(reglaNegocioActualizacion.getValor())) {
                            VPlanificacionesEntidadDTO objPlanEntidad = new VPlanificacionesEntidadDTO();
                            objPlanEntidad.setCodigoEntidad(planAperturaDTOList.get(0).getCodigoEntidad());
                            objPlanEntidad.setIdPlanDesarrollo(planAperturaDTOList.get(0).getIdPlanDesarrollo());
                            objPlanEntidad.setFecha(planAperturaDTOList.get(0).getFechaCierre());
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion2 = ",";
                                }
                            }
                        } else {
                            GenericoDTO versionProRepro = getVplanificacionVersionValidacion(entidad,
                                    Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                    planAperturaDTOList.get(0).getVigenciaPlanificacion());
                            List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                    .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                            for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                concatenadorValidacion2 = ",";
                            }
                        }
                    } else {
                        TypeReference<List<PaAfsPlanValidacionDTO>> typeListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
                        };
                        List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTOS = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanValidacionDTO);
                        for (PaAfsPlanValidacionDTO planValidacionDTO : paAfsPlanValidacionDTOS) {
                            validacion.append(concatenadorValidacion2).append(planValidacionDTO.getIdValidacion());
                            if (!planificacionVigente) {
                                planificacionVigente = planValidacionDTO.getValidado()
                                        .equals(NHSPDDConstantes.PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO);
                            }
                            concatenadorValidacion2 = ",";
                        }
                        GenericoDTO versionProRepro = getVplanificacionVersionValidacionDiferenteSeguimiento(entidad,
                                Long.valueOf(idPdd), reglaNegocioSeguimiento.getValor(),
                                paAfsPlanValidacionDTOS.get(0).getVigenciaPlanificacion());
                        List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                        for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                            planApertura.append(concatenadorApertura).append(objValidacion.getIdValidacion());
                            concatenadorApertura = ",";
                        }
                    }
                }
            }
        }

        // Ultima Versión Oficial y año diferente a all
        String concatenadorValidacion = "";
        if (version.equals("-1") && parametrosReporteDTO.getYear() != 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlanVigencia(entidad, Long.valueOf(idPdd),
                        parametrosReporteDTO.getYear());

                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }

        // Ultima Versión Oficial y año igual a all
        if (version.equals("-1") && parametrosReporteDTO.getYear() == 1L) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlan(entidad, Long.valueOf(idPdd));

                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }

        if (StringUtils.isEmpty(validacion.toString())) {
            validacion.append("-1");
        }

        if (StringUtils.isEmpty(planApertura.toString())) {
            planApertura.append("-1");
        }

        // Filtro por proyecto
        StringBuilder proyectosInversionConcatenados = new StringBuilder();
        StringBuilder poblacionConcatenados = new StringBuilder();
        String concatenador = "";
        if (!parametrosReporteDTO.getIdProyecto().equals("0")) {
            proyectosInversionConcatenados.append(parametrosReporteDTO.getIdProyecto());
        } else {
            FiltroProyectoInversionDTO request = new FiltroProyectoInversionDTO();
            String parametro = "";
            TypeReference<List<BpProyectoInversionDTO>> typeReferenceListBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
            };
            concatenadorApertura = "";
            for (String entidad : entidadesList) {
                request.setCodigoEntidad(entidad);
                request.setIdPLanDesarrollo(parametrosReporteDTO.getIdPdd());
                try {
                    parametro = mapper.writeValueAsString(request);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.CONSULTAR_PROYECTO_INVERSION_REPORTES_PA, NHSPDDConstantes.TIPO_CORE);
                List<Long> idsProyectos = mapper
                        .convertValue(genericoproyectos.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO)
                        .stream()
                        .mapToLong(BpProyectoInversionDTO::getIdProyInversion).boxed().collect(Collectors.toList());

                for (Long idProyInversion : idsProyectos) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                    concatenadorApertura = ",";
                }

            }
        }

        if ((!validacion.toString().equals("-1") || !planApertura.toString().equals("-1")) && !planificacionVigente) {
            String proyectosAux = proyectosInversionConcatenados.toString();
            proyectosInversionConcatenados = new StringBuilder();
            ReportesParamsDTO request = new ReportesParamsDTO();
            String parametro = "";
            TypeReference<List<Long>> typeReferenceListIdProyectoInversion = new TypeReference<List<Long>>() {
            };
            concatenadorApertura = "";
            for (String entidad : entidadesList) {
                request.setCodigoEntidad(entidad);
                request.setIdPdd(parametrosReporteDTO.getIdPdd());
                if (Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                    request.setPlanValidacion(validacion.toString());
                } else {
                    request.setPlanApertura(planApertura.toString());
                }
                request.setProyectoConcat(proyectosAux.replace(",", ";"));
                try {
                    parametro = mapper.writeValueAsString(request);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.OBTENER_PROYECTOS_HISTORICOS_UBICACION_DE_LA_INVERSION,
                        NHSPDDConstantes.TIPO_CORE);
                List<Long> idsProyectos2 = mapper.convertValue(genericoproyectos.getLstObjectsDTO(),
                        typeReferenceListIdProyectoInversion);
                for (Long idProyInversion : idsProyectos2) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                    concatenadorApertura = ",";
                }

            }
        }
        List<Long> idProyectosInversion;
        if (StringUtils.isNotEmpty(proyectosInversionConcatenados.toString())) {
            idProyectosInversion = Arrays.stream(proyectosInversionConcatenados.toString().split(","))
                    .map(Long::valueOf).collect(Collectors.toList());
        } else {
            idProyectosInversion = new ArrayList<>();
        }
        TypeReference<List<BpProyInvPoblacionDTO>> typeReferenceLstProyPoblacion = new TypeReference<List<BpProyInvPoblacionDTO>>() {
        };
        for (Long idProyInversion : idProyectosInversion) {

            // Consultar grupos etarios
            GenericoDTO genericoGrEtario = listaGenericoRepo.get(
                    "/pareporte/get-pa-select-grupoEtario/" + idProyInversion,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            List<BpProyInvPoblacionDTO> poblaciones = mapper.convertValue(genericoGrEtario.getLstObjectsDTO(),
                    typeReferenceLstProyPoblacion);

            String[] poblacionesSeleccionadas = idPoblacion.split(";");
            List<Long> idsLsEtariosSeleccionadas = new ArrayList<>();
            for (String poblacionSeleccionada : poblacionesSeleccionadas) {
                idsLsEtariosSeleccionadas.add(Long.parseLong(poblacionSeleccionada.split(",")[1]));
            }
            for (BpProyInvPoblacionDTO poblacion : poblaciones) {
                if (idsLsEtariosSeleccionadas.contains(poblacion.getIdLsEtario())) {
                    poblacionConcatenados.append(concatenador).append(poblacion.getIdPoblacion());
                    concatenador = ";";
                }
            }
        }

        StringBuilder gruposEtariosConcat = new StringBuilder();
        // Grupo etario diferente a todos y proyecto igual a todos
        if (!idPoblacion.contains(";") && parametrosReporteDTO.getIdProyecto().equals("0")) {
            String concatenadorEtario = "";
            for (Long idProyInversion : idProyectosInversion) {
                // Consultar grupos etarios por idLsEtario
                GenericoDTO genericoGrEtario = listaGenericoRepo.get(
                        "/pareporte/get-pa-select-grupoEtario-idlsetario/" + idProyInversion + "/" + returnPob[1],
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                List<Long> idsPoblacion = mapper
                        .convertValue(genericoGrEtario.getLstObjectsDTO(), typeReferenceLstProyPoblacion).stream()
                        .mapToLong(BpProyInvPoblacionDTO::getIdPoblacion).boxed().collect(Collectors.toList());
                for (Long idPob : idsPoblacion) {
                    gruposEtariosConcat.append(concatenadorEtario).append(idPob);
                    concatenadorEtario = ";";
                }
            }
        }
        // validacion condiciones poblacionales
        StringBuilder etnicoConcatenado = new StringBuilder();
        TypeReference<List<BpProyInvEtnicoDTO>> typeReferenceEtnico = new TypeReference<List<BpProyInvEtnicoDTO>>() {
        };
        if (!idPoblacion.contains(";")) {
            poblacionConcatenados.append(";").append(returnPob[0]);
            concatenador = "";
            ReportesParamsDTO reportesParamsDTO = new ReportesParamsDTO();
            reportesParamsDTO.setIdPoblacion(returnPob[0].replace(",", ";"));
            if (StringUtils.isNotEmpty(proyectosInversionConcatenados.toString())) {
                reportesParamsDTO.setProyectoConcat(proyectosInversionConcatenados.toString().replace(",", ";"));
            } else {
                reportesParamsDTO.setProyectoConcat("-1");
            }
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(reportesParamsDTO);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
            }
            GenericoDTO condiciones = listaGenericoRepo.post(parametro,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.OBTENER_CONDICION_POBLACIONAL_POR_ID_POBLACION, NHSPDDConstantes.TIPO_CORE);

            List<Long> idArgumentoEtnicos = mapper.convertValue(condiciones.getLstObjectsDTO(), typeReferenceEtnico)
                    .stream().mapToLong(BpProyInvEtnicoDTO::getIdLsEtnico).boxed().collect(Collectors.toList());
            for (Long idEtn : idArgumentoEtnicos) {
                etnicoConcatenado.append(concatenador).append(idEtn);
                concatenador = ";";
            }
        } else {
            if (parametrosReporteDTO.getCondicionPoblacional() != null) {
                if (!parametrosReporteDTO.getCondicionPoblacional().equals("0")) {
                    etnicoConcatenado.append(parametrosReporteDTO.getCondicionPoblacional());
                } else {
                    concatenador = "";
                    String[] poblacionesId;
                    if (!poblacionConcatenados.toString().isEmpty()) {
                        poblacionesId = poblacionConcatenados.toString().split(";");
                    } else {
                        poblacionesId = parametrosReporteDTO.getIdPoblacion().split(";");
                    }
                    for (String poblacion : poblacionesId) {
                        ReportesParamsDTO reportesParamsDTO = new ReportesParamsDTO();
                        reportesParamsDTO.setIdPoblacion(poblacion.replace(",", ";"));
                        if (StringUtils.isNotEmpty(proyectosInversionConcatenados.toString())) {
                            reportesParamsDTO
                                    .setProyectoConcat(proyectosInversionConcatenados.toString().replace(",", ";"));
                        } else {
                            reportesParamsDTO.setProyectoConcat("-1");
                        }
                        String parametro = "";
                        try {
                            parametro = mapper.writeValueAsString(reportesParamsDTO);
                        } catch (JsonProcessingException e) {
                            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                        }
                        GenericoDTO condiciones = listaGenericoRepo.post(parametro,
                                new ParameterizedTypeReference<GenericoDTO>() {
                                }, NHSPDDConstantes.OBTENER_CONDICION_POBLACIONAL_POR_ID_POBLACION,
                                NHSPDDConstantes.TIPO_CORE);

                        List<Long> idArgumentoEtnicos = mapper
                                .convertValue(condiciones.getLstObjectsDTO(), typeReferenceEtnico).stream()
                                .mapToLong(BpProyInvEtnicoDTO::getIdLsEtnico).boxed().collect(Collectors.toList());
                        for (Long idEtn : idArgumentoEtnicos) {
                            etnicoConcatenado.append(concatenador).append(idEtn);
                            concatenador = ";";
                        }

                    }
                }
            }

        }

        // Llenar Parametros procedimiento SP_REPO_POBLACION
        parametrosReporteDTO.setPlanApertura(planApertura.toString());
        parametrosReporteDTO.setPlanValidacion(validacion.toString());
        if (parametrosReporteDTO.getCondicionPoblacional().equals("0")) {
            parametrosReporteDTO.setCondicionPro(etnicoConcatenado.toString().replace(";", ","));
        } else {
            parametrosReporteDTO.setCondicionPro(parametrosReporteDTO.getCondicionPoblacional());
        }
        parametrosReporteDTO.setProyectoConcat(proyectosInversionConcatenados.toString());

        ArgumentoListaSimpleDTO listaSimple = getObtenerListaSimplePorId(Long.valueOf(version));
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Long.valueOf(idPdd));

        if (!planificacionVigente) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_VERSION_REPORT, planApertura.toString());
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_VALIDACION_REPORT, validacion.toString());
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_CODIGO_ENTIDAD_REPORT, idEntidad);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_PROY_INVERSION_REPORT,
                proyectosInversionConcatenados.toString());
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_TIPO_DOC_REPORT, parametrosReporteDTO.getTipoDoc());

        if (!parametrosReporteDTO.getYear().equals(1L)) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_YEAR_REPORT, parametrosReporteDTO.getYear());
        }
        if (!version.equals("-1")) {
            if (!listaSimple.getResultado().isEmpty()) {
                parameters.put(NHSPDDConstantes.CORE_CONTROLER_PIE_PAGINA_REPORT, listaSimple.getResultado());
            }
        } else {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_PIE_PAGINA_REPORT,
                    NHSPDDConstantes.CORE_CONTROLER_ULTIMA_VERSION);
        }
        if (parametrosReporteDTO.getFechaReporte() != null) {
            // Obtener fecha de corte
            PaAfsPlanificacionDTO fechaCorteReporte = obtenerFechaCorteReportes(parametrosReporteDTO.getFechaReporte());
            if (fechaCorteReporte.getFechaReporte() != null) {
                parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, fechaCorteReporte.getFechaReporte());
            }
        } else {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, "Última Versión Oficial");
        }

        if (!idPoblacion.contains(";") && parametrosReporteDTO.getIdProyecto().equals("0")) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_POBLACION, gruposEtariosConcat.toString().replace(";", ","));
        } else if (idPoblacion.contains(";") && parametrosReporteDTO.getIdProyecto().equals("0")) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_POBLACION,
                    poblacionConcatenados.toString().replace(";", ","));
        } else if (idPoblacion.contains(";") && !parametrosReporteDTO.getIdProyecto().equals("0")) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_POBLACION,
                    poblacionConcatenados.toString().replace(";", ","));
        } else {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_POBLACION,
                    poblacionConcatenados.toString().replace(";", ","));
        }

        if (valorReporte.equals("11")) {
            if (!parametrosReporteDTO.getCondicionPoblacional().isEmpty()
                    && !parametrosReporteDTO.getCondicionPoblacional().equals("0")) {
                parameters.put("CONDICIONPOB", parametrosReporteDTO.getCondicionPoblacional());
            }
            if ((parametrosReporteDTO.getCondicionPoblacional().equals("0")
                    || StringUtils.isEmpty(parametrosReporteDTO.getCondicionPoblacional()))
                    && StringUtils.isNotEmpty(etnicoConcatenado.toString())) {
                parameters.put("CONDICIONPOB", etnicoConcatenado.toString().replace(";", ","));
            }
        }
        if (parametrosReporteDTO.getLocalidad() != null && !parametrosReporteDTO.getLocalidad().equals("-1")) {
            parameters.put("PLOCALIDAD", parametrosReporteDTO.getLocalidad());
        } else {
            parameters.put("PLOCALIDAD", null);
        }
        if (parametrosReporteDTO.getUpr() != null && !parametrosReporteDTO.getUpr().isEmpty()) {
            parameters.put("UPR", parametrosReporteDTO.getUpr());
        }
        if (parametrosReporteDTO.getUpz() != null && !parametrosReporteDTO.getUpz().isEmpty()) {
            parameters.put("UPZ", parametrosReporteDTO.getUpz());
        }
        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);

        // Obligatorio para el consumo de reportes PA
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        respuestaReporteDTO.setParametros(parameters);
        String rutaReporte;
        if (valorReporte.equals("9")) {
            if (!planificacionVigente) {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoUI09PoblacEntidad;
                } else {
                    rutaReporte = this.paRepoUI09PoblacEntidadYear;
                }
            } else {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoUI09PoblacEntidadVersionActual;
                } else {
                    rutaReporte = this.paRepoUI09PoblacEntidadVersionActualYear;
                }
            }
        } else if (valorReporte.equals("10")) {
            if (!planificacionVigente) {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoUI10PoblacGrupoEtario;
                } else {
                    rutaReporte = this.paRepoUI10PoblacGrupoEtarioYear;
                }
            } else {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoUI10PoblacGrupoEtarioVersionActual;
                } else {
                    rutaReporte = this.paRepoUI10PoblacGrupoEtarioVersionActualYear;
                }
            }
        } else {
            if (!planificacionVigente) {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoUI11PoblacSituacion;
                } else {
                    rutaReporte = this.paRepoUI11PoblacSituacionYear;
                }
            } else {
                if (parametrosReporteDTO.getYear().equals(1L)) {
                    rutaReporte = this.paRepoUI11PoblacSituacionVersionActual;
                } else {
                    rutaReporte = this.paRepoUI11PoblacSituacionVersionActualYear;
                }
            }
        }

        switch (valorReporte) {
            case "9":
                respuestaReporteDTO.setNombrePlantilla("09_POBLAC_ENTIDAD");
                break;
            case "10":
                respuestaReporteDTO.setNombrePlantilla("10_POBLAC_GRUPOETARIO");
                break;
            case "11":
                respuestaReporteDTO.setNombrePlantilla("11_POBLAC_SITUACION");
                break;
            default:
                break;
        }

        respuestaReporteDTO.setRutaReporte(rutaReporte);
        spddLogger.mensajeLogger(CONST_URL_REPORT + rutaReporte, NHSPDDConstantes.SEVERIDAD_INFO,
                ReportesPAController.class);
        respuestaReporteDTO.setConexionBD(true);
        respuestaReporteDTO.setUsuarioSolicitud(usuarioSolicitud);
        respuestaReporteDTO.setFiltrosUtilizados(filtrosUtilizados);
        respuestaReporteDTO.setEsAdminAFS(esAdmin);
        RespuestaReporteDTO report = genericoReportesPA(respuestaReporteDTO);
        respuestaReporteDTO.setMensajeRespuesta(report.getMensajeRespuesta());
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }

    /**
     * Metodo que obtiene lista de ubicaciones por departamento y municipio
     *
     * @param depa String que representa el departamento
     * @param muni String que representa el municipio
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_poai_select_ubicaciones/{depa}/{muni}")
    @ResponseBody
    public GenericoDTO getPaPOAISelectUbicacionId(@PathVariable("depa") String depa,
                                                  @PathVariable("muni") String muni) {
        return listaGenericoRepo.post(depa + "-" + muni, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_UBICACIONES_ID,
                NHSPDDConstantes.TIPO_CORE);
    }

    // ************** GENERACION DE REPORTES **************//

    /**
     * Obtener reportes ubicacion de la inversion
     *
     * @param idPdd        String que contiene el identificador de pdd
     * @param version      String que contiene la versión
     * @param fechaReporte String que contiene la fecha del reporte es necesaria
     *                     para fltrar la consulta
     * @param idEntidad    String que contiene la información de la entidad
     * @param tipoDoc      String que contiene el identificador del tipo doc
     * @param valorReporte String que contiene el valor del reporte
     * @return Base64 con reporte solicitado
     */
    @GetMapping("/obtener_reportes_ubicacion_inversion/{idPdd}/{version}/{fechaReporte}/{idEntidad}/{tipoDoc}/{valorReporte}")
    @ResponseBody
    public RespuestaReporteDTO generarReportesUbicacion(@PathVariable("idPdd") String idPdd,
                                                        @PathVariable("version") String version,
                                                        @PathVariable("fechaReporte") String fechaReporte, @PathVariable("idEntidad") String idEntidad,
                                                        @PathVariable("tipoDoc") String tipoDoc,
                                                        @PathVariable("valorReporte") String valorReporte) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try (CloseableHttpClient httpClient = HttpClientBuilder.create().build()) {
            String typeDocument = "";
            idPdd = idPdd.equals("0") ? "" : idPdd;
            version = version.equals("0") ? "" : version;
            fechaReporte = fechaReporte.equals("0") ? "" : fechaReporte;
            idEntidad = idEntidad.equals("0") ? "" : idEntidad;
            valorReporte = valorReporte.equals("0") ? "" : valorReporte;

            String validacion = "-1";

            GenericoDTO genericoApertura = getVersionReporte(version, fechaReporte, idEntidad);

            ReglaNegocioLsDTO reglaNegocioSeguimiento = reglaNegocioRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                            + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            if (genericoApertura.getLstObjectsDTO() != null && !genericoApertura.getLstObjectsDTO().isEmpty()) {
                if (!Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                    TypeReference<List<PaAfsPlanAperturaDTO>> typeListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                    };
                    List<PaAfsPlanAperturaDTO> planAperturaDTOList = mapper
                            .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanAperturaDTO);
                    version = String.valueOf(planAperturaDTOList.get(0).getIdApertura());
                } else {
                    version = "-1";
                    TypeReference<List<PaAfsPlanValidacionDTO>> typeListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
                    };
                    List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTOS = mapper
                            .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanValidacionDTO);
                    validacion = String.valueOf(paAfsPlanValidacionDTOS.get(0).getIdValidacion());
                }
            } else {
                version = "-1";
            }

            StringBuilder urlReporte = new StringBuilder(this.urlPAJasperServer);
            if (valorReporte.equals("1")) {
                urlReporte.append(this.paRepoUI01Entidad);
            } else {
                urlReporte.append(this.paRepoUI02Localizacion);
            }
            switch (tipoDoc) {
                case "0":
                    typeDocument = "pdf";
                    break;
                case "1":
                    typeDocument = "xlsx";
                    break;
                case "2":
                    typeDocument = "csv";
                    break;
                default:
                    break;
            }
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT_IP).append(idPdd);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_VERSION_REPORT_IP).append(version);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_CODIGO_ENTIDAD_REPORT_IP).append(idEntidad);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_VALIDACION_REPORT_IP).append(validacion);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT).append(typeDocument);
            spddLogger.mensajeLogger(CONST_URL_REPORT + urlReporte, NHSPDDConstantes.SEVERIDAD_INFO,
                    ReportesPAController.class);
            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            // verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                spddLogger.mensajeLogger(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode,
                        NHSPDDConstantes.SEVERIDAD_ERROR, ReportesPAController.class);
            }
            // Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);
            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            if (valorReporte.equals("1")) {
                respuesta.setNombrePlantilla("01_ENTIDAD");
            } else {
                respuesta.setNombrePlantilla("02_LOCALIZACION");
            }
        } catch (Exception e) {
            spddLogger.mensajeLogger(e.getMessage() + e, NHSPDDConstantes.SEVERIDAD_ERROR, ReportesPAController.class);
        }
        return respuesta;
    }

    // ********************* Junior Bonilla - Savne SAS - Reportes PA CRP
    // CI*********************

    /**
     * Metodo que obtiene lista de ids de ubicaciones
     *
     * @param param paramentro de uso general que contiene varios valores separados
     *              por -, incluye idPlanDesarrollo, idMeta,idProyecto, nivel1,
     *              nivel2, nivel3, nivel4, nivel5, nivel6,nivel7 y equipamiento
     * @return un objeto de tipo GenericoDTO
     */
    public GenericoDTO getPaUILocationsId(String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_LOCATIONS_ID,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene parametros para validacion de historico, actual por plan
     * de desarrollo
     *
     * @param param String de uso general para enviar multiples valores separados
     *              por - tiene plan de desarrollo y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_crp_get_params_pdd/{param}")
    @ResponseBody
    public GenericoDTO getPACRPGetParameters(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CRP_VALIDATE_PDD_PARAMS,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de ids de ubicaciones con tipos y codigos
     *
     * @param param paramentro de uso general que contiene varios valores separados
     *              por -, incluye idPlanDesarrollo, idMeta,idProyecto, nivel1,
     *              nivel2, nivel3, nivel4, nivel5, nivel6,nivel7 y equipamiento
     * @return un objeto de tipo GenericoDTO
     */
    public GenericoDTO getPaUILocationsTypesCode(String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_LOCATIONS_TYPE_CODES,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de todos los planes de desarrollo
     *
     * @return un objeto de tipo GenericoDTO
     */
    @GetMapping("/get_pa_crp_select_pdd")
    @ResponseBody
    public GenericoDTO getPaCRPSelectPdd() {
        return listaGenericoRepo.post("", new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CRP_SELECT_PDD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de entidades alcaldias
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_crp_select_entidad")
    @ResponseBody
    public GenericoDTO getPaCRPSelectEntidad() {
        return listaGenericoRepo.post("", new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CRP_SELECT_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de proyectos por entidad
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              aunque actualmente solo se recibe el codigo de entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_crp_select_project/{param}")
    @ResponseBody
    public GenericoDTO getPaCRPSelectProject(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CRP_SELECT_PROJECT,
                NHSPDDConstantes.TIPO_CORE);
    }

    // ********************* Junior Bonilla - Savne SAS - Reportes PA
    // POAI*********************

    /**
     * Metodo que permite obtener el año de vigencia
     *
     * @return un objeto de tipo ParametroGeneralDTO con informacion correspondiente
     */
    @GetMapping("/get_pa_anio_vigencia")
    @ResponseBody
    public ParametroGeneralDTO getPaAnioVigencia() {
        return parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                        + NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de anios por plan de desarrollo
     *
     * @param pdd plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_poai_select_anio/{pdd}")
    @ResponseBody
    public GenericoDTO getPaPOAISelectAnio(@PathVariable("pdd") String pdd) {
        return listaGenericoRepo.post(pdd, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_ANIO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene validacion de entidades si es alcaldia o no
     *
     * @param entidad entidad para validar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_poai_select_valid_entity/{entidad}")
    @ResponseBody
    public GenericoDTO getPaPOAISelectValidateEntity(@PathVariable("entidad") String entidad) {
        return listaGenericoRepo.post(entidad, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_VALIDATE_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de entidades
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_poai_select_entidad")
    @ResponseBody
    public GenericoDTO getPaPOAISelectEntidad() {
        return listaGenericoRepo.post("", new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de localidades
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_poai_select_localidad")
    @ResponseBody
    public GenericoDTO getPaPOAISelectLocalidad() {
        return listaGenericoRepo.post("", new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_LOCALIDAD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de ubicaciones UPZ por localidad
     *
     * @param localidad localidad para filtrar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_poai_select_upz/{localidad}")
    @ResponseBody
    public GenericoDTO getPaPOAISelectUpz(@PathVariable("localidad") String localidad) {
        return listaGenericoRepo.post(localidad, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_UPZ,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de ubicaciones UPR por localidad
     *
     * @param localidad localidad para filtrar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_poai_select_upr/{localidad}")
    @ResponseBody
    public GenericoDTO getPaPOAISelectUpr(@PathVariable("localidad") String localidad) {
        return listaGenericoRepo.post(localidad, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_UPR,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de departamentos
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_poai_select_departamento")
    @ResponseBody
    public GenericoDTO getPaPOAISelectDepartamento() {
        return listaGenericoRepo.post("", new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_DEPARTAMENTO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de municipios por departamento
     *
     * @param depa departamento para filtrar los municipios
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_poai_select_municipio/{depa}")
    @ResponseBody
    public GenericoDTO getPaPOAISelectMunicipio(@PathVariable("depa") String depa) {
        return listaGenericoRepo.post(depa, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_MUNICIPIO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de Proyectos dependiendo de anio de vigencia,
     * id_entidad, anio y plan de desarrollo
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene id_entidad, anio, plan de desarrollo y anio de vigencia
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_poai_select_project/{param}")
    @ResponseBody
    public GenericoDTO getPaPOAISelectProject(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_PROYECTO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de sectores
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_poai_select_sector")
    @ResponseBody
    public GenericoDTO getPaPOAISelectSector() {
        return listaGenericoRepo.post("", new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_SECTOR,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de entidades por sector
     *
     * @param sector sector para filtrar las entidades
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_poai_select_entidad_sec/{sector}")
    @ResponseBody
    public GenericoDTO getPaPOAISelectEntidadSec(@PathVariable("sector") String sector) {
        return listaGenericoRepo.post(sector, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_ENTIDAD_SEC,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de nombres de los niveles del plan de desarrollo de
     * cod_nivel 1
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_poai_select_nivel1/{param}")
    @ResponseBody
    public GenericoDTO getPaPOAISelectNivel1(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_NIVEL1,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de nombres de los niveles del plan de desarrollo de
     * cod_nivel 2
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_poai_select_nivel2/{param}")
    @ResponseBody
    public GenericoDTO getPaPOAISelectNivel2(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_NIVEL2,
                NHSPDDConstantes.TIPO_CORE);
    }

    // ********************* IA Gets Parametros**********************

    /**
     * Metodo que obtiene lista de versiones para el modulo de reportes
     * inconsistencias y alertas
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene plan de desarrollo y anio
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_ia_select_version/{param}")
    @ResponseBody
    public GenericoDTO getPaIaSelectVersion(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_VERSION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de planificaciones para el modulo de reportes
     * inconsistencias y alertas
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene reporte, plan de desarrollo y anio
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_ia_select_fecha/{param}")
    @ResponseBody
    public GenericoDTO getPaIaSelectFecha(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_FECHA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de entidades para el modulo de reportes
     * inconsistencias y alertas
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene reporte, plan de desarrollo, anio, version y
     *              planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_ia_select_entidad/{param}")
    @ResponseBody
    public GenericoDTO getPaIaSelectEntidad(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de proyectos para el modulo de reportes
     * inconsistencias y alertas
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene reporte, plan de desarrollo, anio, version,
     *              planificacion y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_ia_select_proyecto/{param}")
    @ResponseBody
    public GenericoDTO getPaIaSelectProyecto(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_PROYECTO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de tipos de proyecto para el modulo de reportes
     * inconsistencias y alertas
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_ia_select_tipo")
    @ResponseBody
    public GenericoDTO getPaIaSelectTipo() {
        return listaGenericoRepo.post("", new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_TIPO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de fechas por plan de desarrollo para el modulo de
     * reportes inconsistencias y alertas
     *
     * @param plan de uso general para enviar multiples valores separados por -
     *             contiene plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_ia_select_date_plan/{plan}")
    @ResponseBody
    public GenericoDTO getPaIaSelectDateByPlan(@PathVariable("plan") String plan) {
        return listaGenericoRepo.post(plan, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_DATE_BY_PLAN,
                NHSPDDConstantes.TIPO_CORE);
    }

    // ********************* Junior Bonilla - Savne SAS - Reportes PA
    // CG*********************

    /**
     * Metodo que obtiene lista Proceso que se realiza a las planificaciones del
     * modulo de reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, plan de desarrollo y anio
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_cg_select_version/{param}")
    @ResponseBody
    public GenericoDTO getPaCgSelectVersion(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_VERSION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de Fechas de reporte de proceso del modulo de
     * reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, plan de desarrollo, anio y version
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_cg_select_fecha/{param}")
    @ResponseBody
    public GenericoDTO getPaCgSelectFecha(@PathVariable("param") String param) {
        ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioActualizacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        param = param + '-' + reglaNegocioSeguimientoVal.getValor().toString() + '-'
                + reglaNegocioActualizacion.getValor().toString();
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_FECHA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de entidades del modulo de reportes Componente de
     * gestion
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, plan de desarrollo, anio y version
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_cg_select_entidad/{param}")
    @ResponseBody
    public GenericoDTO getPaCgSelectEntidad(@PathVariable("param") String param) {
        ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        param = reglaNegocioSeguimientoVal.getValor().toString() + '-' + param;
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de Nombres de los niveles del plan de desarrollo del
     * modulo de reportes Componente de gestion nivel 1
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, plan de desarrollo, anio, version y
     *              planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_cg_select_nivel1/{param}")
    @ResponseBody
    public GenericoDTO getPaCgSelectNivel1(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_NIVEL1,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de Nombres de los niveles del plan de desarrollo del
     * modulo de reportes Componente de gestion nivel 2
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, plan de desarrollo, anio, version,
     *              planificacion y nivel 1
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_cg_select_nivel2/{param}")
    @ResponseBody
    public GenericoDTO getPaCgSelectNivel2(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_NIVEL2,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de Sectores de clasificación de las entidades del
     * modulo de reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, plan de desarrollo, anio, version,
     *              planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_cg_select_sector/{param}")
    @ResponseBody
    public GenericoDTO getPaCgSelectSector(@PathVariable("param") String param) {
        ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        param = reglaNegocioSeguimientoVal.getValor().toString() + '-' + param;
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_SECTOR,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de entidades alcaldias del modulo de reportes
     * Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, plan de desarrollo, anio, version,
     *              planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_cg_select_alcaldia/{param}")
    @ResponseBody
    public GenericoDTO getPaCgSelectAlcaldia(@PathVariable("param") String param) {
        ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioActualizacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        param = reglaNegocioSeguimientoVal.getValor().toString() + '-' + reglaNegocioActualizacion.getValor().toString()
                + '-' + param;
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_ALCALDIA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de lineas de inversion del modulo de reportes
     * Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, plan de desarrollo, anio, version, alcaldia
     *              y planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_cg_select_linea_inversion/{param}")
    @ResponseBody
    public GenericoDTO getPaCgSelectLineaInversion(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_LINEA_INVERSION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene los equipamientos
     *
     * @param param String que contiene el parametro para la consulta
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_ui_select_equipamiento/{param}")
    @ResponseBody
    public GenericoDTO getPaUISelectEquipamiento(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_EQUIPAMIENTO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene estado de planificacion del modulo de reportes Componente
     * de gestion
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el version, planificacion y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_cg_select_valid_planificacion/{param}")
    @ResponseBody
    public GenericoDTO getPaCgSelectValidPlanificacion(@PathVariable("param") String param) {
        ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        param = param + '-' + reglaNegocioSeguimientoVal.getValor().toString();
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_VALID_ESTATE_PLANIFICACION,
                NHSPDDConstantes.TIPO_CORE);
    }
    // ********************* Junior Bonilla - Savne SAS - Reportes PA
    // CT*********************

    /**
     * Metodo que obtiene lista de Proyectos de inversión del modulo de reportes
     * cronograma de tareas
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, plan de desarrollo, anio y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_ct_select_proyecto/{param}")
    @ResponseBody
    public GenericoDTO getPaCtSelectProyecto(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CT_SELECT_PROYECTO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del
     * modulo de reportes cronograma de tareas nivel 1
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, plan de desarrollo, anio y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_ct_select_nivel1/{param}")
    @ResponseBody
    public GenericoDTO getPaCtSelectNivel1(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CT_SELECT_NIVEL1,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del
     * modulo de reportes cronograma de tareas nivel 2
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, plan de desarrollo, y nivel 1
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_ct_select_nivel2/{param}")
    @ResponseBody
    public GenericoDTO getPaCtSelectNivel2(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CT_SELECT_NIVEL2,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del
     * modulo de reportes cronograma de tareas nivel 3
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, plan de desarrollo, nivel 1 y nivel 2
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_ct_select_nivel3/{param}")
    @ResponseBody
    public GenericoDTO getPaCtSelectNivel3(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CT_SELECT_NIVEL3,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene cantidad de niveles de un plan de desarrollo de nivel 3
     * del modulo de reportes cronograma de tareas
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte y plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     */
    @GetMapping("/get_pa_ct_select_pdd_niveles/{param}")
    @ResponseBody
    public GenericoDTO getPaCtSelectPddNiveles(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CT_SELECT_PDD_NIVELES,
                NHSPDDConstantes.TIPO_CORE);
    }

    // ********************* Junior Bonilla - Savne SAS - Reportes PA
    // UI*********************

    /**
     * Metodo que obtiene lista entidades del plan de desarrollo del modulo de
     * reportes ubicacion de inversion
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_entidad/{param}")
    @ResponseBody
    public GenericoDTO getPaUISelectEntidad(@PathVariable("param") String param) {
        param = param.replaceAll("_", "/");
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista proyectos del plan de desarrollo del modulo de
     * reportes ubicacion de inversion
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_proyectos/{param}")
    @ResponseBody
    public GenericoDTO getPaUISelectProyecto(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_PROYECTO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista Metas del plan de desarrollo del modulo de reportes
     * ubicacion de inversion
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_metas/{param}")
    @ResponseBody
    public GenericoDTO getPaUISelectMetas(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_METAS,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del
     * modulo de reportes ubicacion de inversion nivel 3
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, plan de desarrollo, nivel 1 y nivel 2
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_nivel3/{param}")
    @ResponseBody
    public GenericoDTO getPaUISelectNivel3(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_NIVEL3,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del
     * modulo de reportes ubicacion de inversion nivel 4
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, nivel 3
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_nivel4/{param}")
    @ResponseBody
    public GenericoDTO getPaUISelectNivel4(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_NIVEL4,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del
     * modulo de reportes ubicacion de inversion nivel 5
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, nivel 4
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_nivel5/{param}")
    @ResponseBody
    public GenericoDTO getPaUISelectNivel5(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_NIVEL5,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del
     * modulo de reportes ubicacion de inversion nivel 6
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, nivel 5
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_nivel6/{param}")
    @ResponseBody
    public GenericoDTO getPaUISelectNivel6(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_NIVEL6,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del
     * modulo de reportes ubicacion de inversion nivel 7
     *
     * @param param de uso general para enviar multiples valores separados por -
     *              contiene el reporte, nivel 6
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_nivel7/{param}")
    @ResponseBody
    public GenericoDTO getPaUISelectNivel7(@PathVariable("param") String param) {
        return listaGenericoRepo.post(param, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_NIVEL7,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene los pdd
     *
     * @param reporte identificador del reporte para descargar
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ci_select_pdd/{reporte}")
    @ResponseBody
    public GenericoDTO getPaCiSelectPdd(@PathVariable("reporte") String reporte) {
        return listaGenericoRepo.post(reporte, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_PDD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene el año
     *
     * @param pdd String que contiene el plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ci_select_anio/{pdd}")
    @ResponseBody
    public GenericoDTO getPaCiSelectAnio(@PathVariable("pdd") String pdd) {
        return listaGenericoRepo.post(pdd, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_ANIO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene la version
     *
     * @param pdd String que contiene el plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ci_select_version/{pdd}")
    @ResponseBody
    public GenericoDTO getPaCiSelectVersion(@PathVariable("pdd") String pdd) {
        return listaGenericoRepo.post(pdd, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_VERSION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene la fecha
     *
     * @param para String que contiene el parametro para la consulta
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ci_select_fecha/{para}")
    @ResponseBody
    public GenericoDTO getPaCiSelectFecha(@PathVariable("para") String para) {
        return listaGenericoRepo.post(para, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_FECHA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene la entidad
     *
     * @param para String que contiene el parametro para la consulta
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ci_select_entidad/{para}")
    @ResponseBody
    public GenericoDTO getPaCiSelectEntidad(@PathVariable("para") String para) {
        return listaGenericoRepo.post(para, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene el sector
     *
     * @param pdd String que contiene el plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ci_select_sector/{pdd}")
    @ResponseBody
    public GenericoDTO getPaCiSelectSector(@PathVariable("pdd") String pdd) {
        return listaGenericoRepo.post(pdd, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_SECTOR,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene el nivel 1
     *
     * @param pdd String que contiene el plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ci_select_nivel1/{pdd}")
    @ResponseBody
    public GenericoDTO getPaCiSelectNivel1(@PathVariable("pdd") String pdd) {
        return listaGenericoRepo.post(pdd, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_NIVEL1,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene el nivel 2
     *
     * @param nivel1 String que contiene el nivel 1
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ci_select_nivel2/{nivel1}")
    @ResponseBody
    public GenericoDTO getPaCiSelectNivel2(@PathVariable("nivel1") String nivel1) {
        return listaGenericoRepo.post(nivel1, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_NIVEL2,
                NHSPDDConstantes.TIPO_CORE);
    }

    // ********************* UI Gets Parametros**********************

    /**
     * Metodo que obtiene el tema
     *
     * @param pdd String que contiene el plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_temat/{pdd}")
    @ResponseBody
    public GenericoDTO getPaUiSelectTemaT(@PathVariable("pdd") String pdd) {
        return listaGenericoRepo.post(pdd, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_TEMAT,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene la politica
     *
     * @param pdd String que contiene el plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_politica/{pdd}")
    @ResponseBody
    public GenericoDTO getPaUiSelectPolitica(@PathVariable("pdd") String pdd) {
        return listaGenericoRepo.post(pdd, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_POLITICA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene el proyecto
     *
     * @param para String que contiene el parametro para la consulta
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_proyecto/{para}")
    @ResponseBody
    public GenericoDTO getPaUiSelectProyecto(@PathVariable("para") String para) {
        return listaGenericoRepo.post(para, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_PROYECTO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene el etario
     *
     * @param pdd String que contiene el plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_etario/{pdd}")
    @ResponseBody
    public GenericoDTO getPaUiSelectEtario(@PathVariable("pdd") String pdd) {
        return listaGenericoRepo.post(pdd, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_ETARIO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene las condiciones
     *
     * @param pdd String que contiene el plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_condiciones/{pdd}")
    @ResponseBody
    public GenericoDTO getPaUiSelectCondiciones(@PathVariable("pdd") String pdd) {
        return listaGenericoRepo.post(pdd, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_CONDICIONES,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene la localizacion
     *
     * @param pdd String que contiene el plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_localizacion/{pdd}")
    @ResponseBody
    public GenericoDTO getPaUiSelectLocalizacion(@PathVariable("pdd") String pdd) {
        return listaGenericoRepo.post(pdd, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_LOCALIZACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene la localidad
     *
     * @param pdd String que contiene el plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_localidad/{pdd}")
    @ResponseBody
    public GenericoDTO getPaUiSelectLocalidad(@PathVariable("pdd") String pdd) {
        return listaGenericoRepo.post(pdd, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_LOCALIDAD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene la UPZ
     *
     * @param localidad String que contiene la localidad para filtrar la consulta
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_upz/{localidad}")
    @ResponseBody
    public GenericoDTO getPaUiSelectUPZ(@PathVariable("localidad") String localidad) {
        return listaGenericoRepo.post(localidad, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_UPZ,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene la UPR
     *
     * @param localidad String que contiene la localidad para filtrar la consulta
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_upr/{localidad}")
    @ResponseBody
    public GenericoDTO getPaUiSelectUPR(@PathVariable("localidad") String localidad) {
        return listaGenericoRepo.post(localidad, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_UPR,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene el departamento
     *
     * @param pdd String que contiene el plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_departamento/{pdd}")
    @ResponseBody
    public GenericoDTO getPaUiSelectDepartamento(@PathVariable("pdd") String pdd) {
        return listaGenericoRepo.post(pdd, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_DEPARTAMENTO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene el municipio
     *
     * @param depa String que contiene el departamento
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_municipio/{depa}")
    @ResponseBody
    public GenericoDTO getPaUiSelectMunicipio(@PathVariable("depa") String depa) {
        return listaGenericoRepo.post(depa, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_MUNICIPIO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene el nivel
     *
     * @param pdd String que contiene el plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_nivel/{pdd}")
    @ResponseBody
    public GenericoDTO getPaUiSelectNivel(@PathVariable("pdd") String pdd) {
        return listaGenericoRepo.post(pdd, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_NIVEL,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene el nivelV
     *
     * @param pdd String que contiene el plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_nivelv/{pdd}")
    @ResponseBody
    public GenericoDTO getPaUiSelectNivelV(@PathVariable("pdd") String pdd) {
        return listaGenericoRepo.post(pdd, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_NIVELV,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que obtiene el Meta producto
     *
     * @param pdd String que contiene el plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     */
    @GetMapping("/get_pa_ui_select_metap/{pdd}")
    @ResponseBody
    public GenericoDTO getPaUiSelectMetaP(@PathVariable("pdd") String pdd) {
        return listaGenericoRepo.post(pdd, new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_METAP,
                NHSPDDConstantes.TIPO_CORE);
    }

    // ********************* CI Gets Reportes*********************

    /**
     * Genera reporte Politicas Publicas
     *
     * @param tipo          String que contiene el tipo para filtrar la consulta
     * @param selectPdd     String que contiene el plan de desarrollo
     * @param selectAnio    String que contiene el anio
     * @param selectVersion String que contiene la version
     * @param selectFecha   String que contiene la fecha
     * @param selectEntidad String que contiene la entidad
     * @return Base64 con reporte solicitado
     */
    @GetMapping("/gen_PA_RepoCI_01/{tipo}/{select_pdd}/{select_anio}/{select_version}/{select_fecha}/{select_entidad}")
    @ResponseBody
    public RespuestaReporteDTO generarReportePoliticaPublicaNew(@PathVariable("tipo") Integer tipo,
                                                                @PathVariable("select_pdd") String selectPdd, @PathVariable("select_anio") String selectAnio,
                                                                @PathVariable("select_version") String selectVersion, @PathVariable("select_fecha") String selectFecha,
                                                                @PathVariable("select_entidad") String selectEntidad) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try (CloseableHttpClient httpClient = HttpClientBuilder.create().build()) {
            String output = "";
            String nombreRepo = CONST_REPOCI_01;
            if (!selectAnio.equals("0")) {
                selectAnio = "";
                nombreRepo = nombreRepo + "_FxA";
            }
            selectVersion = selectVersion.equals("0") ? "" : selectVersion;
            selectFecha = selectFecha.equals("0") ? "" : selectFecha;
            selectEntidad = selectEntidad.equals("0") ? "" : selectEntidad;

            StringBuilder urlReporte = new StringBuilder(this.urlJasperServer);
            urlReporte.append(nombreRepo);
            switch (tipo) {
                case 0:
                    output = "pdf";
                    break;
                case 1:
                    output = "xlsx";
                    urlReporte.append("_CSV");
                    break;
                case 2:
                    output = "csv";
                    urlReporte.append("_CSV");
                    break;
                default:
                    break;
            }
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT_IP).append(selectPdd);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_ANIO_REPORT).append(selectAnio);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_VERSION_REPORT_IP).append(selectVersion);
            urlReporte.append("&FECHA=").append(selectFecha);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_ENTIDAD_REPORT).append(selectEntidad);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT).append(output);

            spddLogger.mensajeLogger(CONST_URL_REPORT + urlReporte, NHSPDDConstantes.SEVERIDAD_INFO,
                    ReportesPAController.class);

            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            // verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                spddLogger.mensajeLogger(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode,
                        NHSPDDConstantes.SEVERIDAD_ERROR, ReportesPAController.class);
            }
            // Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);
            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setNombrePlantilla("Estructura_PDD_Política_Pública");
        } catch (Exception e) {
            spddLogger.mensajeLogger(e.getMessage() + e, NHSPDDConstantes.SEVERIDAD_ERROR, ReportesPAController.class);
        }
        return respuesta;
    }

    // ********************* UI Gets Reportes*********************

    /**
     * Genera reporte Pa Repo UI1
     *
     * @param tipoarchivo String que contiene el tipo de archivo seleccionado por el
     *                    usuario
     * @param reporte     Int que identificada del reporte para descargar
     * @param parametros  String con los parametros necesarios para ejecutar la
     *                    consulta
     * @return Base64 con reporte solicitado
     */
    @GetMapping("/gen_PA_ReportesUI/{tipoarchivo}/{reporte}/{parametros}")
    @ResponseBody
    public RespuestaReporteDTO generarReportePARepoUI1(@PathVariable("tipoarchivo") String tipoarchivo,
                                                       @PathVariable("reporte") Integer reporte, @PathVariable("parametros") String parametros) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try (CloseableHttpClient httpClient = HttpClientBuilder.create().build()) {
            String nombreRepo = "%2Freports%2FReportesPA%2FPA_RepoUI_" + reporte + "%2FPA_RepoUI_" + reporte;
            String selectPdd = "";
            String selectAnio = "";
            String selectVersion = "";
            String selectFecha = "";
            String selectEntidad = "";
            String selectProyecto = "";
            String selectLocalizacion = "";
            String selectLocalidad = "";
            String selectDepartamento = "";
            String selectMunicipio = "";
            String repoNombre = "";
            String[] spParametro = parametros.split("-");
            if (reporte == 1) {
                repoNombre = "Reporte UI x Entidad-AL y estructura del plan";
                selectPdd = spParametro[0].equals("0") ? "" : spParametro[0];
                selectAnio = spParametro[1].equals("0") ? "" : spParametro[1];
                selectVersion = spParametro[2].equals("0") ? "" : spParametro[2];
                selectFecha = spParametro[3].equals("0") ? "" : spParametro[3];
                selectEntidad = spParametro[4].equals("0") ? "" : spParametro[4];
                selectProyecto = spParametro[5].equals("0") ? "" : spParametro[5];
                selectLocalizacion = spParametro[6].equals("0") ? "" : spParametro[6];
                selectLocalidad = spParametro[7].equals("0") ? "" : spParametro[7];
                selectDepartamento = spParametro[8].equals("0") ? "" : spParametro[8];
                selectMunicipio = spParametro[9].equals("0") ? "" : spParametro[9];
                if (selectVersion.equals("PA_AFS_PLANIFICACION_SEGUIMIENTO")) {
                    nombreRepo = nombreRepo + "_SEG";
                } else {
                    nombreRepo = nombreRepo + "_PRO";
                }
                if (spParametro[1].equals("0")) {
                    nombreRepo = nombreRepo + "_ALL";
                } else {
                    nombreRepo = nombreRepo + "_ONE";
                }
                if (selectLocalizacion.equals("Regional")) {
                    nombreRepo = nombreRepo + "_DEP";
                } else {
                    nombreRepo = nombreRepo + "_LOC";
                }
            }

            if (tipoarchivo.equals("pdf")) {
                nombreRepo = nombreRepo + "_PDF";
            } else {
                nombreRepo = nombreRepo + "_CSV";
            }

            StringBuilder urlReporte = new StringBuilder(this.urlJasperServer);
            urlReporte.append(nombreRepo);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT_IP).append(selectPdd);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_ANIO_REPORT).append(selectAnio);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_VERSION_REPORT_IP).append(selectVersion);
            urlReporte.append("&FECHA=").append(selectFecha);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_ENTIDAD_REPORT).append(selectEntidad);
            urlReporte.append("&PROY=").append(selectProyecto);
            urlReporte.append("&NIVELG=").append(selectLocalizacion);
            urlReporte.append("&LOCAL=").append(selectLocalidad);
            urlReporte.append("&DEP=").append(selectDepartamento);
            urlReporte.append("&MUN=").append(selectMunicipio);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT).append(tipoarchivo);

            spddLogger.mensajeLogger(CONST_URL_REPORT + urlReporte, NHSPDDConstantes.SEVERIDAD_INFO,
                    ReportesPAController.class);

            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            // verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                spddLogger.mensajeLogger(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode,
                        NHSPDDConstantes.SEVERIDAD_ERROR, ReportesPAController.class);
            }
            // Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);
            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setNombrePlantilla(repoNombre);
        } catch (Exception e) {
            spddLogger.mensajeLogger(e.getMessage() + e, NHSPDDConstantes.SEVERIDAD_ERROR, ReportesPAController.class);
        }
        return respuesta;
    }

    /**
     * Obtener los proyectos de inversion
     *
     * @param codigoEntidad    String que contiene el codigo de Entidad
     * @param idPlanDesarrollo Long que contiene el identificador del plan de
     *                         desarrollo
     * @param vigencia         String que contiene la vigencia para filtrar la
     *                         consulta
     * @param version          String que contiene la versión
     * @param fechaReporte     String que contiene la fecha del reporte es necesaria
     *                         para filtrar la consulta
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/pareportes/obtenerProyectosInversion/{codEntidad}/{idPdd}/{vigencia}/{version}/{fechaReporte}")
    @ResponseBody
    public GenericoDTO obtenerProyectosInversion(@PathVariable("codEntidad") String codigoEntidad,
                                                 @PathVariable("idPdd") Long idPlanDesarrollo, @PathVariable("vigencia") String vigencia,
                                                 @PathVariable("version") String version, @PathVariable("fechaReporte") String fechaReporte) {
        String parametro = "";
        PaProyInvAsociadoDTO request = new PaProyInvAsociadoDTO();
        if (vigencia.equals("1")) {
            String vigenciaObtenida = obtenerVigenciaPorVersion(version, vigencia, idPlanDesarrollo, codigoEntidad,
                    fechaReporte);
            if (!vigenciaObtenida.isEmpty()) {
                request.setVigencia(Long.valueOf(vigenciaObtenida));
            }
        } else {
            request.setVigencia(Long.valueOf(vigencia));
        }
        request.setCodigoEntidad(codigoEntidad);
        request.setIdPlanDesarrollo(idPlanDesarrollo);
        try {
            parametro = mapper.writeValueAsString(request);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        return listaGenericoRepo.post(parametro,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtener vigencias por version
     *
     * @param version      String que contien la version del plan de desarrollo
     * @param vigencia     String que contiene la vigencia para filtrar la consulta
     * @param idPdd        Long que contiene el identificador de pdd
     * @param idEntidad    String que contiene la información de la entidad
     * @param fechaReporte String que contiene la fecha del reporte es necesaria
     *                     para fltrar la consulta
     * @return un string con la vigencia obtenida
     */
    public String obtenerVigenciaPorVersion(String version, String vigencia, Long idPdd, String idEntidad,
                                            String fechaReporte) {
        String vigenciaObtenida = "";
        String[] entidadesList;
        boolean planificacionVigente = false;

        TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };

        if (idEntidad.equals("-2")) {
            // Consumir ws de todas las entidades distritales y obtener ese valor en la
            // variable entidadesList
            GenericoDTO entidadDistrital = getEntidadesDistritales();
            if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }

        } else if (idEntidad.equals("-1")) {
            GenericoDTO alcaldiasEntidades = getEntidadesAlcaldias();
            if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }
            // Consumir ws de todas las alcaldias y obtener ese valor en la variable
            // entidadesList

        } else {
            entidadesList = idEntidad.split(";");
        }
        TypeReference<List<VPlanificacionesEntidadDTO>> typeReferenceVplanDto = new TypeReference<List<VPlanificacionesEntidadDTO>>() {
        };

        // ultima version oficial y vigencia igual a todos
        if (version.equals("-1") && vigencia.equals("1")) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVplanificacionEntidadCodigoPlan(entidad, idPdd);

                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            PaAfsPlanValidacionDTO vigenciaValidacion = obtenerFechaCorteReporteValidacion(
                                    objPlanEntidad.getIdValidacion());
                            vigenciaObtenida = String.valueOf(vigenciaValidacion.getVigenciaPlanificacion());
                        } else {
                            PaAfsPlanAperturaDTO vigenciaApertura = obtenerFechaCorteReporteApertura(
                                    objPlanEntidad.getIdValidacion());
                            vigenciaObtenida = String.valueOf(vigenciaApertura.getVigenciaPlanificacion());
                        }
                    }
                }
            }
        }
        // Si es diferente a Ultima Versión Oficial y vigencia igual a todos
        if (!version.equals("-1") && vigencia.equals("1")) {
            GenericoDTO genericoApertura = getVersionReporte(version, fechaReporte, idEntidad);

            ReglaNegocioLsDTO reglaNegocioSeguimiento = reglaNegocioRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                            + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            if (genericoApertura.getLstObjectsDTO() != null && !genericoApertura.getLstObjectsDTO().isEmpty()) {
                if (!Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                    TypeReference<List<PaAfsPlanAperturaDTO>> typeListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                    };
                    List<PaAfsPlanAperturaDTO> planAperturaDTOList = mapper
                            .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanAperturaDTO);
                    if (!planificacionVigente) {
                        vigenciaObtenida = String.valueOf(planAperturaDTOList.get(0).getVigenciaPlanificacion());
                    }
                } else {
                    TypeReference<List<PaAfsPlanValidacionDTO>> typeListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
                    };
                    List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTOS = mapper
                            .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanValidacionDTO);
                    if (!planificacionVigente) {
                        vigenciaObtenida = String.valueOf(paAfsPlanValidacionDTOS.get(0).getVigenciaPlanificacion());
                    }
                }
            }
        }

        return vigenciaObtenida;
    }

    /**
     * Obtener localidades Reportes Pa
     *
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/obtenerLocalidadesReportesPa")
    @ResponseBody
    public GenericoDTO obtenerLocalidades() {
        return listaGenericoRepo.get(NHSPDDConstantes.CONSULTAR_LOCALIDADES_EVW,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtener departamentos
     *
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/pareportes/obtenerDepartamentos")
    @ResponseBody
    public GenericoDTO obtenerDepartamentosUbiDetalle() {
        return listaGenericoRepo.get(NHSPDDConstantes.CONSULTAR_UBI_DETALLE_DEPARTAMENTOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtener ciudades
     *
     * @param codDepartamento String que contiene el codigo del departamento para
     *                        filtrar la consulta
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/pareportes/obtenerCiudades/{codDepartamento}")
    @ResponseBody
    public GenericoDTO obtenerCiudadesUbiDetalle(@PathVariable("codDepartamento") String codDepartamento) {
        return listaGenericoRepo.get("/pareportes/obtenerUbiDetalleCiudades/" + codDepartamento,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtener Politicas Publicas por Plan de desarrollo
     *
     * @param idPlanDesarrollo Long que contiene el identificador del plan de
     *                         desarrollo
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/pareportes/obtenerPoliticaPublicaPorPlanDesarrollo/{idPlanDesarrollo}")
    @ResponseBody
    public GenericoDTO obtenerPoliticaPublicaPorPlanDesarrollo(
            @PathVariable("idPlanDesarrollo") Long idPlanDesarrollo) {
        return listaGenericoRepo.get("/pareportes/obtenerPoliticaPublicaPorPlanDesarrollo/" + idPlanDesarrollo,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtener todos los sectores seguridad
     *
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/pareportes/obtenerTodosSectoresSeguridad")
    @ResponseBody
    public RespuestaApiDTO<SectorSeguridadDTO> obtenerSectoresSeguridad() {
        return respuestaApiDTOMetodosRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_CARGAR_TODOS_SECTORES_SEGURIDAD,
                new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtener todas las UPZ
     *
     * @param nombreLoc String que contiene el nombre de la localidad
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/pareportes/obtenerTodosUpz/{nombreLoc}")
    @ResponseBody
    public GenericoDTO obtenerTodasUpz(@PathVariable("nombreLoc") String nombreLoc) {
        return listaGenericoRepo.get(NHSPDDConstantes.PETICION_CONSULTAR_UPZ_VISTA_UBICACION + "/" + nombreLoc,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtener todas las UPR
     *
     * @param nombreLoc String que contiene el nombre de la localidad
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/pareportes/obtenerTodosUpr/{nombreLoc}")
    @ResponseBody
    public GenericoDTO obtenerTodasUpr(@PathVariable("nombreLoc") String nombreLoc) {
        return listaGenericoRepo.get(NHSPDDConstantes.PETICION_CONSULTAR_UPR_VISTA_UBICACION + "/" + nombreLoc,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtener las entidades Sector
     *
     * @param version         Long que contiene la versión
     * @param idPlanificacion Long que contiene el id de planificacion para filtrar
     *                        la consulta
     * @param codSector       String que contiene el codigo del sector para filtrar
     *                        la consulta
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/pareportes/obtenerEntidadesSector/{version}/{idPlanificacion}/{codSector}")
    @ResponseBody
    public GenericoDTO obtenerEntidadesPorSector(@PathVariable("version") Long version,
                                                 @PathVariable("idPlanificacion") Long idPlanificacion, @PathVariable("codSector") String codSector) {
        return listaGenericoRepo.get(
                "/pareportes/obtenerEntidadesPorSector/" + version + "/" + idPlanificacion + "/" + codSector,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtener entiodades por sector ultima version
     *
     * @param version   Long que contiene la versión
     * @param codSector String que contiene el codigo del sector para filtrar la
     *                  consulta
     * @return una lista con la informacion correspondiente
     */
    @GetMapping("/pareportes/obtenerEntidadesPorSectorUltimaVersion/{version}/{codSector}")
    @ResponseBody
    public GenericoDTO obtenerEntidadesPorSectorUltimaVersion(@PathVariable("version") Long version,
                                                              @PathVariable("codSector") String codSector) {
        return listaGenericoRepo.get("/pareportes/obtenerEntidadesPorSectorUltimaVersion/" + version + "/" + codSector,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Obtener condicion Poblacion
     *
     * @param reportesParamsDTO String que representa el identificador de la
     *                          población
     * @return una lista con la informacion correspondiente
     */
    @PostMapping("/pareportes/obtenerCondicionPoblacion")
    @ResponseBody
    public GenericoDTO obtenerCondicionesPoblacionales(ReportesParamsDTO reportesParamsDTO) {
        reportesParamsDTO.setIdPoblacion(reportesParamsDTO.getIdPoblacion().replace(",", ";"));
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(reportesParamsDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        return listaGenericoRepo.post(parametro,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.OBTENER_ARGUMENTO_CONDICION_POBLACIONAL_POR_ID_POBLACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * metodo que obtiene reportes del modulo de POAI
     *
     * @param tipoarchivo   tipo de formato para descargar el reporte
     * @param reporte       identificador del reporte para descargar
     * @param anioVigencia  anio de vigencia
     * @param usuarioSesion Usuario logueado
     * @param parametros    de uso general para enviar multiples valores separados
     *                      por - , puede contener pdd, version, planificacion,
     *                      entidad, anio, nivel 1,nivel 2,nivel 3, sector, upz, upr
     *                      y proyecto
     * @return base64 con informacion del reporte solicitado
     */
    @PostMapping("/gen_poai_report/{tipoarchivo}/{reporte}/{anio_vigencia}/{parametros}")
    @ResponseBody
    public RespuestaReporteDTO generarPoaiReporte(@PathVariable("tipoarchivo") String tipoarchivo,
                                                  @PathVariable("reporte") Integer reporte, @PathVariable("anio_vigencia") String anioVigencia,
                                                  @PathVariable("parametros") String parametros, @ModelAttribute("usuarioSesion") String usuarioSesion)
            throws JsonProcessingException {
        String[] reportes = new String[13];

        reportes[1] = this.paPOAIRepoPOAI_Localizacion_Geografica;
        reportes[2] = this.paPOAIRepoCONSOLIDADO_POR_ENTIDAD;
        reportes[3] = this.paPOAIRepoCONSOLIDAD_POR_LOCALIDAD;
        reportes[4] = this.paPOAIRepoDISTRIBUCION_POR_PILAR_EJE_TRANSVERSAL_Y_PROGRAMAS;
        reportes[5] = this.paPOAIRepoDISTRIBUCION_POR_PROGRAMA__ENTIDAD_Y_PROYECTO;
        reportes[6] = this.paPOAIRepoDISTRIBUCION_POR_SECTORES_ADMINISTRATIVOS;
        reportes[7] = this.paPOAIRepoDISTRIBUCION_POR_SECTOR_ADMINISTRATIVO_Y_ENTIDADES;
        reportes[8] = this.paPOAIRepoDISTRIBUCION_POR_ENTIDADES;
        reportes[9] = this.paPOAIRepoPOAI_Proy_PilarProgrProy;
        reportes[10] = this.paPOAIRepoEntidad_Pilar_Progr_Proy;
        reportes[11] = this.paPOAIRepoPOAI_ResumenEjecutivo;
        reportes[12] = this.paPOAIRepoPOAI_Localidad_Localizacion;

        String typeDocument = "";
        String nombreRepo = reportes[reporte].replace("_files/main_jrxml", "");
        String selectPdd = "";
        String selectAnio = "";
        String selectEntidad = "";
        String selectDepartamento = "0";
        String selectMunicipio = "0";
        String selectLocalidad = "0";
        String selectUpz = "";
        String selectUpr = "";
        String idProyecto = "0";
        String localizacion = "0";
        String ubicaciones_id = "-1";

        String idSector = "0";
        String nivel1 = "0";
        String nivel2 = "0";
        String nivel3 = "0";
        boolean isHistoric = false;
        String nombrePlantilla = reportes[reporte].replace("/reports/Reportes_POAI/", "").replace("_files/main_jrxml",
                "");
        String[] spParametro = parametros.split("-");

        if (reporte == 1 || reporte == 12) {
            selectPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            selectAnio = spParametro[1].equals("null") ? "" : spParametro[1];
            selectEntidad = spParametro[2].equals("null") ? "" : spParametro[2].replace("_", "-");
            selectDepartamento = spParametro[3].equals("null") ? "0" : spParametro[3].replace("_", "-");
            selectMunicipio = spParametro[4].equals("null") ? "0" : spParametro[4];
            selectLocalidad = spParametro[5].equals("null") ? "0" : spParametro[5];
            selectUpz = spParametro[6].equals("null") ? "" : spParametro[6];
            selectUpr = spParametro[7].equals("null") ? "" : spParametro[7];
            localizacion = spParametro[8].equals("null") ? "0" : spParametro[8].equals("3") ? "-1" : spParametro[8];
            ubicaciones_id = spParametro[9].equals("null") ? "-1" : spParametro[9].replace("_", ",");

        } else if (reporte == 2 || reporte == 3) {
            selectPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            selectAnio = spParametro[1].equals("null") ? "" : spParametro[1];
            selectEntidad = spParametro[2].equals("null") ? "" : spParametro[2].replace("_", "-");
        } else if (reporte > 3 && reporte < 11) {
            selectPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            selectAnio = spParametro[1].equals("null") ? "" : spParametro[1];
            selectEntidad = spParametro[2].equals("null") ? "" : spParametro[2].replace("_", "-");
            idProyecto = spParametro[3].equals("null") ? "0" : spParametro[3];
            idSector = spParametro[4].equals("null") ? "0" : spParametro[4];
            nivel1 = spParametro[5].equals("null") ? "0" : spParametro[5];
            nivel2 = spParametro[6].equals("null") ? "0" : spParametro[6];
            nivel3 = spParametro[7].equals("null") ? "0" : spParametro[7];
        } else if (reporte == 11) {
            selectPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            selectAnio = spParametro[1].equals("null") ? "" : spParametro[1];
            selectEntidad = spParametro[2].equals("null") ? "" : spParametro[2].replace("_", "-");
            idProyecto = spParametro[3].equals("null") ? "" : spParametro[3];
        }

        if (reporte == 2) {
            String validacionEntidad = spParametro[3];
            if (validacionEntidad.equals("1")) {
                nombreRepo = this.paPOAIRepoCONSOLIDAD_POR_LOCALIDAD.replace("_files/main_jrxml", "");
                nombrePlantilla = "CONSOLIDAD_POR_LOCALIDAD";
            } else {
                nombreRepo = this.paPOAIRepoCONSOLIDADO_POR_ENTIDAD.replace("_files/main_jrxml", "");
                nombrePlantilla = "CONSOLIDADO_POR_ENTIDAD";
            }
        }

        String[] entidadesList;

        TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };
        if (selectEntidad.equals("-2")) {
            // Consumir ws de todas las entidades distritales y obtener ese valor en la
            // variable entidadesList
            GenericoDTO entidadDistrital = getEntidadesDistritales();
            if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }

        } else if (selectEntidad.equals("-1")) {
            GenericoDTO alcaldiasEntidades = getEntidadesAlcaldias();
            if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }
            // Consumir ws de todas las alcaldias y obtener ese valor en la variable
            // entidadesList

        }
        else{
            if(!(selectEntidad.equals("-3") || selectEntidad.equals("-4"))) {
                selectEntidad = selectEntidad.replace("-", "_");
            }
            entidadesList = selectEntidad.split("_");
        }
        if(!(selectEntidad.equals("-3") || selectEntidad.equals("-4"))) {
            selectEntidad = String.join(",", entidadesList);
        }

        int compareYear = Integer.parseInt(selectAnio);

        boolean planificacionVigente = false;
        if(!(selectEntidad.equals("-3") || selectEntidad.equals("-4"))) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoPlanVigente = obtenerListaPlanificacionesVigentesPOAI(entidad,
                        Long.parseLong(selectAnio));
                if (!planificacionVigente) {
                    planificacionVigente = !CollectionUtils.isEmpty(genericoPlanVigente.getLstObjectsDTO());
                }
            }
        }
        if(reporte == 12){
            planificacionVigente = true;
        }

        // Entidad especifica
        StringBuilder proyectosInversionConcatenados = new StringBuilder();
        /*if (false) {
            nombreRepo = nombreRepo + "_HIS_files/main_jrxml";
            nombrePlantilla = nombrePlantilla + "_HIS";
            isHistoric = true;
            // Se obtienen los ids de los proyectos
            if (reporte > 3) {
                ReportesParamsDTO requestHistorico = new ReportesParamsDTO();
                requestHistorico.setCodigoEntidad(selectEntidad);
                requestHistorico.setIdPdd(Long.parseLong(selectPdd));
                requestHistorico.setIdProyecto(idProyecto);
                requestHistorico.setYear(Long.parseLong(selectAnio));
                String parametro = "";
                try {
                    parametro = mapper.writeValueAsString(requestHistorico);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                TypeReference<List<Long>> typeReferenceListIdProyectoInversion = new TypeReference<List<Long>>() {
                };
                GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_OBTENER_PROYECTOS_HISTORICOS_POAI,
                        NHSPDDConstantes.TIPO_CORE);
                List<Long> idsProyectos = mapper.convertValue(genericoproyectos.getLstObjectsDTO(),
                        typeReferenceListIdProyectoInversion);
                String concatenadorApertura = "";
                for (Long idProyInversion : idsProyectos) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                    concatenadorApertura = ",";
                }
                idProyecto = proyectosInversionConcatenados.toString();
            }
        } else {*/
            nombreRepo = nombreRepo + "_files/main_jrxml";
            ReportesParamsDTO request = new ReportesParamsDTO();
            request.setCodigoEntidad(selectEntidad);
            request.setIdPdd(Long.parseLong(selectPdd));
            request.setIdProyecto(idProyecto);
            request.setYear(Long.parseLong(selectAnio));
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(request);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
            }
            TypeReference<List<Long>> typeReferenceListIdProyectoInversion = new TypeReference<List<Long>>() {
            };
            GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_OBTENER_PROYECTOS_VA_POAI,
                    NHSPDDConstantes.TIPO_CORE);
            List<Long> idsProyectos = mapper.convertValue(genericoproyectos.getLstObjectsDTO(),
                    typeReferenceListIdProyectoInversion);
            String concatenadorApertura = "";
            for (Long idProyInversion : idsProyectos) {
                proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                concatenadorApertura = ",";
            }
            idProyecto = proyectosInversionConcatenados.toString();
        //}

        switch (tipoarchivo) {
            case "0":
                typeDocument = "PDF";
                break;
            case "1":
                typeDocument = "EXCEL";
                break;
            case "2":
                typeDocument = "csv";
                break;
            default:
                break;
        }
        Integer anio = Integer.parseInt(selectAnio);
        PaPoaiReportDTO parametrosDTO = new PaPoaiReportDTO();
        parametrosDTO.setIdProyecto(idProyecto);
        parametrosDTO.setPdd(selectPdd);
        parametrosDTO.setAnio(String.valueOf(anio));
        parametrosDTO.setEntidad(selectEntidad);
        parametrosDTO.setDepartamento(selectDepartamento);
        parametrosDTO.setMunicipio(selectMunicipio);
        parametrosDTO.setLocalidad(selectLocalidad);
        parametrosDTO.setUpz(selectUpz);
        parametrosDTO.setUpr(selectUpr);
        parametrosDTO.setIdSector(idSector);
        parametrosDTO.setNivel1(nivel1);
        parametrosDTO.setNivel2(nivel2);
        parametrosDTO.setNivel3(nivel3);
        parametrosDTO.setLocalizacion(localizacion);
        parametrosDTO.setIdUbicacion(ubicaciones_id);
        parametrosDTO.setIsHistoric(isHistoric);
        parametrosDTO.setNombreRepo(nombreRepo);
        parametrosDTO.setNombrePlantilla(nombrePlantilla);
        parametrosDTO.setTypeDocument(typeDocument);
        if (reporte == 11) {
            List<String> subreportes = new ArrayList<>();
            if (isHistoric) {
                subreportes.add("/reports/Reportes_POAI/Subreporte_POAIRE_ActividadesProyecto_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/Subreporte_POAIRE_LocalizacionProyecto_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/Subreporte_POAIRE_VigenciasAnteriores_files/main_jrxml ");
            } else {
                subreportes.add("/reports/Reportes_POAI/SR_ActividadesProyecto_VA_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_Localizacion_Proyecto_VA_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_VigenciasAnteriores_VA.jrxml_files/main_jrxml");
            }
            parametrosDTO.setSubreportes(subreportes);
        }
        else if (reporte == 12) {
            List<String> subreportes = new ArrayList<>();
            subreportes.add("/reports/Reportes_POAI/POAI_Localidades_Localizaciones/POAI_Localidades_files/main_jrxml");
            subreportes.add("/reports/Reportes_POAI/POAI_Localidades_Localizaciones/POAI_Localizaciones_files/main_jrxml");
            parametrosDTO.setSubreportes(subreportes);
        }
        parametro = mapper.writeValueAsString(parametrosDTO);
        RespuestaReporteDTO respuesta = respuestaReporteRest.post(parametro,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_POAI_SUB_REPORTS,
                NHSPDDConstantes.TIPO_CORE);
        spddLogger.mensajeLogger(CONST_URL_REPORT + nombreRepo, NHSPDDConstantes.SEVERIDAD_INFO,
                ReportesPAController.class);
        return respuesta;
    }

    /**
     * metodo que obtiene reporte del modulo de CRP AL
     *
     * @param pdd            plan de desarrollo para filtrar informacion
     * @param alcaldia       entidad alcaldia para filtrar informacion
     * @param proyecto       proyecto para filtrar informacion
     * @param validaion_plan Validacion del plan
     * @param version        version de la entidad
     * @param tipoDoc        tipo de formato para descargar el reporte
     * @param planificacion  Planificacion a filtrar
     * @return base64 con informacion del reporte solicitado
     */
    @PostMapping("/gen_pa_crp_report/{pdd}/{alcaldia}/{proyecto}/{validaion_plan}/{version}/{tipo_doc}/{planificacion}")
    @ResponseBody
    public RespuestaReporteDTO generaraPaCrpReport(@PathVariable("pdd") String pdd,
                                                   @PathVariable("alcaldia") String alcaldia, @PathVariable("proyecto") String proyecto,
                                                   @PathVariable("validaion_plan") String validaion_plan, @PathVariable("version") String version,
                                                   @PathVariable("tipo_doc") String tipoDoc, @PathVariable("planificacion") String planificacion)
            throws JsonProcessingException {
        String typeDocument = "";
        String nombreRepo = this.PA_CRP_Repo_CRP.replace("_files/main_jrxml", "");
        String nombreDoc = this.PA_CRP_Repo_CRP.replace("/reports/Reportes_POAI/", "").replace("_files/main_jrxml", "");

        ReglaNegocioLsDTO reglaNegocioSeguimiento = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        boolean historico = false;
        if (Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
            if (!validaion_plan.equals("0")) {
                nombreRepo = this.PA_CRP_Repo_CRP_HIS;
                nombreDoc += "_HIS";
                historico = true;
            }
        } else if (version.equals("_1")) {
            nombreRepo = this.PA_CRP_Repo_CRP_HIS;
            nombreDoc += "_HIS";
            historico = true;
        } else {
            if (!validaion_plan.equals("1")) {
                nombreRepo = this.PA_CRP_Repo_CRP_HIS;
                nombreDoc += "_HIS";
                historico = true;
            }
        }

        if (historico) {
            StringBuilder proyectosInversionConcatenados = new StringBuilder();
            ReportesParamsDTO requestHistorico = new ReportesParamsDTO();
            requestHistorico.setCodigoEntidad(alcaldia.equals("0") ? "-2" : alcaldia);
            requestHistorico.setIdProyecto(proyecto);
            requestHistorico.setIdPlanificacion(Long.valueOf(planificacion));
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(requestHistorico);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
            }
            TypeReference<List<Long>> typeReferenceListIdProyectoInversion = new TypeReference<List<Long>>() {
            };
            GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_OBTENER_PROYECTOS_HISTORICOS_IA_SEGUIMIENTO,
                    NHSPDDConstantes.TIPO_CORE);
            List<Long> idsProyectos = mapper.convertValue(genericoproyectos.getLstObjectsDTO(),
                    typeReferenceListIdProyectoInversion);
            String concatenadorApertura = "";
            for (Long idProyInversion : idsProyectos) {
                proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                concatenadorApertura = ",";
            }
            proyecto = proyectosInversionConcatenados.toString();
        } else{
            nombreRepo = nombreRepo + "_files/main_jrxml";
        }

        PaCrpReportDTO parametrosDTO = new PaCrpReportDTO();
        switch (tipoDoc) {
            case "0":
                typeDocument = "PDF";
                break;
            case "1":
                typeDocument = "EXCEL";
                break;
            case "2":
                typeDocument = "csv";
                break;
            default:
                break;
        }
        parametrosDTO.setPdd(pdd);
        parametrosDTO.setIdAlcaldia(alcaldia);
        parametrosDTO.setIdProyecto(proyecto);
        parametrosDTO.setUbicacionRepo(nombreRepo);
        parametrosDTO.setNombrePlantilla(nombreDoc);
        parametrosDTO.setTypeDocument(typeDocument);

        String parametro = mapper.writeValueAsString(parametrosDTO);
        RespuestaReporteDTO respuesta = respuestaReporteRest.post(parametro,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_CRP_SUB_REPORTS,
                NHSPDDConstantes.TIPO_CORE);
        spddLogger.mensajeLogger(CONST_URL_REPORT + nombreRepo, NHSPDDConstantes.SEVERIDAD_INFO,
                ReportesPAController.class);

        return respuesta;
    }

    /**
     * metodo que obtiene reportes del modulo de Inconsistencias y alertas
     *
     * @param tipoarchivo   tipo de formato para descargar el reporte
     * @param reporte       identificador del reporte para descargar
     * @param parametros    de uso general para enviar multiples valores separados
     *                      por - , puede contener pdd, version, planificacion,
     *                      entidad, anio, proyecto y tipo
     * @param usuarioSesion Usuario logueado
     * @return base64 con informacion del reporte solicitado
     * @throws JsonProcessingException excepcion procesamiento json
     */
    @PostMapping("/gen_pa_ia_report/{tipoarchivo}/{reporte}/{parametros}")
    @ResponseBody
    public RespuestaReporteDTO generarPaIaReport(
            @PathVariable("tipoarchivo") String tipoarchivo, @PathVariable("reporte") Integer reporte,
            @PathVariable("parametros") String parametros,
            @ModelAttribute("usuarioSesion") String usuarioSesion) throws JsonProcessingException {
        String[] reportes = new String[8];
        reportes[1] = this.PA_IA_Repo_Estado_apertura_cierre;
        reportes[2] = this.PA_IA_Repo_Localidades;
        reportes[3] = this.PA_IA_Repo_Gerencia_InconsistenciasyAlertas;
        reportes[4] = this.PA_IA_Repo_Cierre_no_Bloqueante;
        reportes[5] = this.PA_IA_Repo_Cierre_no_Bloqueante_His;
        reportes[6] = this.PA_IA_Repo_Cierre_No_Bloqueante_V_Seguimiento;
        reportes[7] = this.PA_IA_Repo_Cierre_No_Bloqueante_V_Seguimiento_His;

        String typeDocument = "";
        String nombreRepo = reportes[reporte].replace("_files/main_jrxml", "");
        String selectPdd = "";
        String selectAnio = "";
        String selectVersion = "";
        String selectPlanificacion = "";
        String selectEntidad = "";
        String selectProyecto = "";
        String selectTipo = "";
        String nombreDoc = reportes[reporte].replace("/reports/Reportes_POAI/", "").replace("_files/main_jrxml", "");

        String[] spParametro = parametros.split("-");
        if (reporte == 1) {
            selectPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            selectAnio = spParametro[1].equals("null") ? "" : spParametro[1];
            selectVersion = spParametro[2].equals("null") ? "" : spParametro[2];
            selectPlanificacion = spParametro[3].equals("null") ? "" : spParametro[3];
            selectEntidad = spParametro[4].equals("null") ? "" : spParametro[4].replace("_", "-");

        } else if (reporte == 2) {
            selectPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            selectAnio = spParametro[1].equals("null") ? "" : spParametro[1];
            selectPlanificacion = spParametro[2].equals("null") ? "" : spParametro[2];
            selectEntidad = spParametro[3].equals("null") ? "" : spParametro[3].replace("_", "-");
        } else if (reporte == 3) {
            selectPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            selectAnio = spParametro[1].equals("null") ? "" : spParametro[1];
            selectPlanificacion = spParametro[2].equals("null") ? "" : spParametro[2];
        } else if (reporte == 4) {
            selectPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            selectAnio = spParametro[1].equals("null") ? "" : spParametro[1];
            selectVersion = spParametro[2].equals("null") ? "" : spParametro[2];
            selectPlanificacion = spParametro[3].equals("null") ? "" : spParametro[3];
            selectEntidad = spParametro[4].equals("null") ? "" : spParametro[4].replace("_", "-");
            selectProyecto = spParametro[5].equals("null") ? "" : spParametro[5];
            selectTipo = spParametro[6].equals("null") ? "" : spParametro[6];
            String validacionPlan = spParametro[7];

            ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                            + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            StringBuilder proyectosInversionConcatenados = new StringBuilder();
            ReportesParamsDTO requestHistorico = new ReportesParamsDTO();
            TypeReference<List<Long>> typeReferenceListIdProyectoInversion = new TypeReference<List<Long>>() {
            };
            boolean historico = false;
            if (Long.valueOf(selectVersion).equals(reglaNegocioSeguimientoVal.getValor())) {
                nombreRepo = this.PA_IA_Repo_Cierre_No_Bloqueante_V_Seguimiento.replace("_files/main_jrxml", "");
                nombreDoc = "Cierre_No_Bloqueante_V_Seguimiento";
                if (!validacionPlan.equals("0")) {
                    nombreRepo = this.PA_IA_Repo_Cierre_No_Bloqueante_V_Seguimiento_His.replace("_files/main_jrxml", "");
                    nombreDoc = nombreRepo.replace("/reports/Reportes_POAI/", "").replace("_files/main_jrxml", "");
                    requestHistorico.setCodigoEntidad(selectEntidad);
                    requestHistorico.setIdProyecto(selectProyecto);
                    requestHistorico.setIdPlanificacion(Long.parseLong(selectPlanificacion));
                    String parametro = "";
                    try {
                        parametro = mapper.writeValueAsString(requestHistorico);
                    } catch (JsonProcessingException e) {
                        spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                    }
                    GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                            new ParameterizedTypeReference<GenericoDTO>() {
                            },
                            NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_OBTENER_PROYECTOS_HISTORICOS_IA_SEGUIMIENTO,
                            NHSPDDConstantes.TIPO_CORE);
                    List<Long> idsProyectos = mapper.convertValue(genericoproyectos.getLstObjectsDTO(),
                            typeReferenceListIdProyectoInversion);
                    String concatenadorApertura = "";
                    for (Long idProyInversion : idsProyectos) {
                        proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                        concatenadorApertura = ",";
                    }
                    selectProyecto = proyectosInversionConcatenados.toString();
                }
            } else if (selectVersion.equals("_1")) {
                nombreRepo = nombreRepo + "_His";
                nombreDoc = nombreDoc + "_His";
                historico = true;
            } else {
                if (!validacionPlan.equals("1")) {
                    nombreRepo = nombreRepo + "_His";
                    nombreDoc = nombreDoc + "_His";
                    historico = true;
                }
            }
            if (historico) {
                requestHistorico.setCodigoEntidad(selectEntidad);
                requestHistorico.setIdProyecto(selectProyecto);
                requestHistorico.setIdPlanificacion(Long.parseLong(selectPlanificacion));
                String parametro = "";
                try {
                    parametro = mapper.writeValueAsString(requestHistorico);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        },
                        NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_OBTENER_PROYECTOS_HISTORICOS_IA_APERTURA,
                        NHSPDDConstantes.TIPO_CORE);
                List<Long> idsProyectos = mapper.convertValue(genericoproyectos.getLstObjectsDTO(),
                        typeReferenceListIdProyectoInversion);
                String concatenadorApertura = "";
                for (Long idProyInversion : idsProyectos) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                    concatenadorApertura = ",";
                }
                selectProyecto = proyectosInversionConcatenados.toString();
            }
        }

        nombreRepo = nombreRepo + "_files/main_jrxml";
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        List<String> entidadesUsuario = new ArrayList<>();
        if (listaUsuarioEntidadDTO != null && !listaUsuarioEntidadDTO.isEmpty()) {
            entidadesUsuario = listaUsuarioEntidadDTO.stream().map(UsuarioEntidadDTO::getCodigoEntidad)
                    .collect(Collectors.toList());
        }
        String[] entidadesList;

        TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };
        if (selectEntidad.equals("-2")) {
            // Consumir ws de todas las entidades distritales y obtener ese valor en la
            // variable entidadesList
            GenericoDTO entidadDistrital = getEntidadesDistritales();
            if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }

        } else if (selectEntidad.equals("-1")) {
            GenericoDTO alcaldiasEntidades = getEntidadesAlcaldias();
            if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }
            // Consumir ws de todas las alcaldias y obtener ese valor en la variable
            // entidadesList

        } else {
            selectEntidad = selectEntidad.replace("-", "_");
            entidadesList = selectEntidad.split("_");
        }
        if (entidadesList.length > 0) {
            String[] entidades_temporales = new String[entidadesList.length];
            for (int i = 0; i < entidadesList.length; i++) {
                if (entidadesUsuario.contains(entidadesList[i]))
                    entidades_temporales[i] = entidadesList[i];
            }
            entidadesList = entidades_temporales;
        }
        selectEntidad = String.join(",", entidadesList); // a,b
        switch (tipoarchivo) {
            case "0":
                typeDocument = "PDF";
                break;
            case "1":
                typeDocument = "EXCEL";
                break;
            case "2":
                typeDocument = "csv";
                break;
            default:
                break;
        }
        PaIaReportDTO parametrosDTO = new PaIaReportDTO();
        parametrosDTO.setPdd(selectPdd);
        parametrosDTO.setAnio(selectAnio);
        parametrosDTO.setIdVersion(selectVersion);
        parametrosDTO.setIdPlanificacion(selectPlanificacion);
        parametrosDTO.setIdEntidad(selectEntidad);
        parametrosDTO.setIdProyecto(selectProyecto);
        parametrosDTO.setIdTipo(selectTipo);
        parametrosDTO.setUbicacionRepo(nombreRepo);
        parametrosDTO.setNombrePlantilla(nombreDoc);
        parametrosDTO.setTypeDocument(typeDocument);
        String parametro = mapper.writeValueAsString(parametrosDTO);
        RespuestaReporteDTO respuesta = respuestaReporteRest.post(parametro,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_IA_SUB_REPORTS,
                NHSPDDConstantes.TIPO_CORE);
        spddLogger.mensajeLogger(CONST_URL_REPORT + nombreRepo, NHSPDDConstantes.SEVERIDAD_INFO,
                ReportesPAController.class);

        return respuesta;
    }

    /**
     * metodo que obtiene reportes del modulo de componente de inversion
     *
     * @param tipoarchivo   tipo de formato para descargar el reporte
     * @param reporte       identificador del reporte para descargar
     * @param parametros    de uso general para enviar multiples valores separados
     *                      por - , puede contener pdd, version, planificacion,
     *                      entidad, anio, nivel 1,nivel 2,nivel 3 y proyecto
     * @param usuarioSesion Usuario logueado
     * @return base64 con informacion del reporte solicitado
     */
    @PostMapping("/gen_pa_ci_report/{tipoarchivo}/{reporte}/{parametros}")
    @ResponseBody
    public RespuestaReporteDTO generarPaCiReport(
            @PathVariable("tipoarchivo") String tipoarchivo,
            @PathVariable("reporte") Integer reporte, @PathVariable("parametros") String parametros,
            @ModelAttribute("usuarioSesion") String usuarioSesion,
            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) throws JsonProcessingException {
        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
                break;
            }
        }
        String[] reportes = new String[10];
        reportes[1] = this.PA_CI_Repo_Reporte_de_Inversion_por_Entidad_o_Alcaldia_Local_por_vigencia_Y1;
        reportes[2] = this.PA_CI_Repo_Componente_de_Inversion_por_Estructura_del_Plan_de_Desarrollo_Y1;
        reportes[3] = this.PA_CI_Repo_Reporte_de_Inversion_por_Sector_Gestion_Publica_Y1;
        String[] spParametro = parametros.split("-");

        String idPdd = "";
        String version = "";
        String fechaReporte = "";
        String idEntidad = "0";
        long anio = 0;
        String typeDocument = "";
        String nivel1 = "";
        String nivel2 = "";
        String sector = "";
        String validacionPlan = "";
        String reportName = reportes[reporte].replace("_Y1_files/main_jrxml", "");
        if (reporte == 1) {
            idPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            anio = Long.parseLong(spParametro[1]);
            version = spParametro[2].equals("null") ? "" : spParametro[2].replace("_", "-");
            idEntidad = spParametro[3].equals("null") ? "" : spParametro[3];
            validacionPlan = spParametro[4];
            if (!version.equals("-1")) {
                fechaReporte = spParametro[5].equals("null") ? "" : spParametro[5];
            }
        }

        if (reporte == 2) {
            idPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            anio = Long.parseLong(spParametro[1]);
            version = spParametro[2].equals("null") ? "" : spParametro[2].replace("_", "-");
            nivel1 = spParametro[3].equals("null") ? "" : spParametro[3];
            nivel2 = spParametro[4].equals("null") ? "" : spParametro[4];
            idEntidad = spParametro[5].equals("null") ? "" : spParametro[5];
            validacionPlan = spParametro[6];
            if (!version.equals("-1")) {
                fechaReporte = spParametro[7].equals("null") ? "" : spParametro[7];
            }
        }

        if (reporte == 3) {
            idPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            anio = Long.parseLong(spParametro[1]);
            version = spParametro[2].equals("null") ? "" : spParametro[2].replace("_", "-");
            sector = spParametro[3].equals("null") ? "" : spParametro[3];
            idEntidad = spParametro[4].equals("null") ? "" : spParametro[4];
            validacionPlan = spParametro[5];
            if (!version.equals("-1")) {
                fechaReporte = spParametro[6].equals("null") ? "" : spParametro[6];
            }
        }

        ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        if (Long.valueOf(version).equals(reglaNegocioSeguimientoVal.getValor())) {
            if (!validacionPlan.equals("0")) {
                reportName += "_His";
            }
        } else if (version.equals("_1")) {
            reportName += "_His";
        } else {
            if (!validacionPlan.equals("1")) {
                reportName += "_His";
            }
        }
        if (anio != 0) {
            reportName += "_Y1";
        } else {
            reportName += "_Y5";
        }
        String nombreRepo = reportName.replace("/reports/Reportes_POAI/Reportes_PA_Componente_de_Inversion/", "");
        if (nombreRepo.contains("Reporte_de_Inversion_por_Sector_Gestion_Publica")) {
            nombreRepo = nombreRepo.replace("_Gestion_Publica_", "_");
        }
        reportName += "_files/main_jrxml";
        StringBuilder planApertura = new StringBuilder();
        StringBuilder validacion = new StringBuilder();
        String[] entidadesList;

        TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        List<String> entidadesUsuario = new ArrayList<>();
        if (listaUsuarioEntidadDTO != null && !listaUsuarioEntidadDTO.isEmpty()) {
            entidadesUsuario = listaUsuarioEntidadDTO.stream().map(UsuarioEntidadDTO::getCodigoEntidad)
                    .collect(Collectors.toList());
        }
        idEntidad = idEntidad.replace("_", "-");
        if (idEntidad.equals("-2")) {
            // Consumir ws de todas las entidades distritales y obtener ese valor en la
            // variable entidadesList
            GenericoDTO entidadDistrital = getEntidadesDistritales();
            if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }

        } else if (idEntidad.equals("-1")) {
            GenericoDTO alcaldiasEntidades = getEntidadesAlcaldias();
            if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }
            // Consumir ws de todas las alcaldias y obtener ese valor en la variable
            // entidadesList

        } else {
            idEntidad = idEntidad.replace("-", "_");
            entidadesList = idEntidad.split("_");
        }
        if (entidadesList.length > 0) {
            String[] entidades_temporales = new String[entidadesList.length];
            for (int i = 0; i < entidadesList.length; i++) {
                if (entidadesUsuario.contains(entidadesList[i]))
                    entidades_temporales[i] = entidadesList[i];
            }
            entidadesList = entidades_temporales;
        }
        idEntidad = idEntidad.replace("_", ";");
        TypeReference<List<VPlanificacionesEntidadDTO>> typeReferenceVplanDto = new TypeReference<List<VPlanificacionesEntidadDTO>>() {
        };
        String concatenadorApertura = "";
        String concatenadorValidacion2 = "";
        ReglaNegocioLsDTO reglaNegocioSeguimiento = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioActualizacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioReprogramacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        // Si es diferente a Ultima Versión Oficial
        if (!version.equals("-1")) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoApertura = getVersionReporte(version, fechaReporte, entidad);

                if (genericoApertura.getLstObjectsDTO() != null && !genericoApertura.getLstObjectsDTO().isEmpty()
                        && reportName.contains("_His")) {
                    if (!Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                        TypeReference<List<PaAfsPlanAperturaDTO>> typeListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                        };
                        List<PaAfsPlanAperturaDTO> planAperturaDTOList = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanAperturaDTO);
                        planApertura.append(concatenadorApertura).append(planAperturaDTOList.get(0).getIdApertura());
                        concatenadorApertura = ",";
                        if (!Long.valueOf(version).equals(reglaNegocioActualizacion.getValor())
                                && !Long.valueOf(version).equals(reglaNegocioReprogramacion.getValor())) {
                            VPlanificacionesEntidadDTO objPlanEntidad = new VPlanificacionesEntidadDTO();
                            objPlanEntidad.setCodigoEntidad(planAperturaDTOList.get(0).getCodigoEntidad());
                            objPlanEntidad.setIdPlanDesarrollo(planAperturaDTOList.get(0).getIdPlanDesarrollo());
                            objPlanEntidad.setFecha(planAperturaDTOList.get(0).getFechaCierre());
                            objPlanEntidad.setVigencia(planAperturaDTOList.get(0).getVigencia());
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion2 = ",";
                                }
                            }
                        } else if (Long.valueOf(version).equals(reglaNegocioReprogramacion.getValor())) {
                            GenericoDTO versionProRepro = getVplanificacionVersionValidacionEntidadPddReprogramacion(
                                    entidad, Long.valueOf(idPdd), planAperturaDTOList.get(0).getIdPlanificacion());
                            List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                    .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                            for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                concatenadorValidacion2 = ",";
                            }
                        } else {
                            GenericoDTO versionProRepro = getVplanificacionVersionValidacionEntidadPdd(entidad,
                                    Long.valueOf(idPdd), planAperturaDTOList.get(0).getIdPlanificacion());
                            List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                    .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                            for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                concatenadorValidacion2 = ",";
                            }
                        }
                    } else {
                        TypeReference<List<PaAfsPlanValidacionDTO>> typeListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
                        };
                        List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTOS = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanValidacionDTO);
                        validacion.append(concatenadorValidacion2)
                                .append(paAfsPlanValidacionDTOS.get(0).getIdValidacion());
                        concatenadorValidacion2 = ",";
                        GenericoDTO versionProRepro = getVplanificacionVersionValidacion(entidad, Long.valueOf(idPdd),
                                reglaNegocioActualizacion.getValor(),
                                paAfsPlanValidacionDTOS.get(0).getVigenciaPlanificacion());
                        List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                        for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                            planApertura.append(concatenadorApertura).append(objValidacion.getIdValidacion());
                            concatenadorApertura = ",";
                        }
                    }
                }
            }
        }

        // Ultima Versión Oficial y año diferente a all
        String concatenadorValidacion = "";
        if (version.equals("-1") && anio != 0) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVTipoValidacionPorCodigoPlanVersion(entidad, Long.valueOf(idPdd),
                        anio);
                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVPlanificacionAperturaPorEntidadPDDAnio(
                                    objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVPlanificacionAperturaPorEntidadPDDAnio(
                                    objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }

        // Ultima Versión Oficial y año igual a all
        if (version.equals("-1") && anio == 0) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVTipoValidacionPorCodigoEntidadPDD(entidad, Long.valueOf(idPdd));
                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    boolean yaApertura = false;
                    boolean yaValidacion = false;
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION) && !yaValidacion) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            yaValidacion = true;
                        } else if (!yaApertura) {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            yaApertura = true;
                        }
                    }
                }
            }
        }

        if (StringUtils.isEmpty(validacion.toString())) {
            validacion.append("-1");
        }

        if (StringUtils.isEmpty(planApertura.toString())) {
            planApertura.append("-1");
        }

        StringBuilder proyectosInversionConcatenados = new StringBuilder();
        FiltroProyectoInversionDTO request = new FiltroProyectoInversionDTO();
        String parametro;
        TypeReference<List<BpProyectoInversionDTO>> typeReferenceListBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        ReportesParamsDTO requestHistorico = new ReportesParamsDTO();
        TypeReference<List<Long>> typeReferenceListIdProyectoInversion = new TypeReference<List<Long>>() {
        };
        concatenadorApertura = "";
        for (String entidad : entidadesList) {
            StringBuilder proyectosEntidad = new StringBuilder();
            String concatenadorProyectos = "";
            request.setCodigoEntidad(entidad);
            request.setIdPLanDesarrollo(Long.parseLong(idPdd));
            parametro = mapper.writeValueAsString(request);
            GenericoDTO genericoproyectos = listaGenericoRepo.post(parametro,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CONSULTAR_PROYECTO_INVERSION_REPORTES_PA, NHSPDDConstantes.TIPO_CORE);
            List<Long> idsProyectos = mapper
                    .convertValue(genericoproyectos.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO)
                    .stream()
                    .mapToLong(BpProyectoInversionDTO::getIdProyInversion).boxed().collect(Collectors.toList());
            for (Long idProyInversion : idsProyectos) {
                proyectosEntidad.append(concatenadorProyectos).append(idProyInversion);
                concatenadorProyectos = ",";
            }
            // Se consulta el id del los proyectos por version de plan de apertura
            if (reportName.contains("_His") && !validacion.toString().equals("-1")
                    || !planApertura.toString().equals("-1")) {
                requestHistorico.setCodigoEntidad(entidad);
                requestHistorico.setIdPdd(Long.parseLong(idPdd));
                if (Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                    requestHistorico.setPlanValidacion(validacion.toString());
                } else {
                    requestHistorico.setPlanApertura(planApertura.toString());
                }
                requestHistorico.setProyectoConcat(proyectosEntidad.toString().replace(",", ";"));
                try {
                    parametro = mapper.writeValueAsString(requestHistorico);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.OBTENER_PROYECTOS_HISTORICOS_UBICACION_DE_LA_INVERSION,
                        NHSPDDConstantes.TIPO_CORE);
                idsProyectos = mapper.convertValue(genericoproyectos.getLstObjectsDTO(),
                        typeReferenceListIdProyectoInversion);
                for (Long idProyInversion : idsProyectos) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                    concatenadorApertura = ",";
                }
            } else {
                if (StringUtils.isNotEmpty(proyectosEntidad.toString())) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(proyectosEntidad);
                    if (!proyectosEntidad.toString().isEmpty()) {
                        concatenadorApertura = ",";
                    }
                }
            }
        }

        switch (tipoarchivo) {
            case "0":
                typeDocument = "PDF";
                break;
            case "1":
                typeDocument = "EXCEL";
                break;
            case "2":
                typeDocument = "csv";
                break;
            default:
                break;
        }

        PaCgReportDTO parametrosDTO = new PaCgReportDTO();
        parametrosDTO.setPdd(idPdd);
        parametrosDTO.setAnio(String.valueOf(anio));
        parametrosDTO.setIdVersion(planApertura.toString());
        parametrosDTO.setIdValidacion(validacion.toString());
        parametrosDTO.setIdPlanificacion(fechaReporte);
        parametrosDTO.setIdEntidad(idEntidad);
        parametrosDTO.setIdNivel1(nivel1);
        parametrosDTO.setIdNivel2(nivel2);
        parametrosDTO.setIdSector(sector);
        parametrosDTO.setIdProyecto(proyectosInversionConcatenados.toString());

        parametrosDTO.setUbicacionRepo(reportName);
        parametrosDTO.setNombrePlantilla(nombreRepo);
        parametrosDTO.setTypeDocument(typeDocument);
        parametrosDTO.setUsuarioSolicitud(usuarioSesion);
        parametrosDTO.setEsAdminAFS(esAdmin);
        parametrosDTO.setFiltrosUtilizados("CI_" + parametros);
        parametrosDTO.setIsHistoric(reportName.contains("_His"));
        parametro = mapper.writeValueAsString(parametrosDTO);
        RespuestaReporteDTO respuesta = respuestaReporteRest.post(parametro,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_CI_SUB_REPORTS,
                NHSPDDConstantes.TIPO_CORE);
        spddLogger.mensajeLogger(CONST_URL_REPORT + nombreRepo, NHSPDDConstantes.SEVERIDAD_INFO,
                ReportesPAController.class);

        return respuesta;
    }

    /**
     * metodo que obtiene reportes del modulo de cronograma de tareas
     *
     * @param tipoarchivo   tipo de formato para descargar el reporte
     * @param reporte       identificador del reporte para descargar
     * @param parametros    de uso general para enviar multiples valores separados
     *                      por - , puede contener pdd, version, planificacion,
     *                      entidad, anio, nivel 1,nivel 2,nivel 3 y proyecto
     * @param usuarioSesion Usuario logueado
     * @return base64 con informacion del reporte solicitado
     */
    @PostMapping("/gen_pa_ct_report/{tipoarchivo}/{reporte}/{parametros}")
    @ResponseBody
    public RespuestaReporteDTO generarPaCtReport(@PathVariable("tipoarchivo") String tipoarchivo,
                                                 @PathVariable("reporte") Integer reporte, @PathVariable("parametros") String parametros,
                                                 @ModelAttribute("usuarioSesion") String usuarioSesion, @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) throws JsonProcessingException {
        boolean esAdmin = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
                break;
            }
        }
        String[] reportes = new String[10];
        reportes[1] = this.PA_CT_Repo_CT_InformeDetallado;
        reportes[2] = this.PA_CT_Repo_CT_GraficaConsolidadaAno;
        reportes[3] = this.PA_CT_Repo_CT_NumericoPeriodicidad;
        reportes[4] = this.PA_CT_Repo_CT_Programacion_Seguimiento;
        reportes[5] = this.PA_CT_Repo_CT_GraficaConsolidadoProyecto;

        String[] spParametro = parametros.split("-");

        String idPdd = "";
        String version = "";
        String fechaReporte = "";
        String idEntidad = "0";
        long anio = 0;
        String typeDocument = "";
        String nivel1 = "";
        String nivel2 = "";
        String nivel3 = "0";
        String proyecto = "";
        String validacionPlan = "";
        String reportName = reportes[reporte].replace("_files/main_jrxml", "");
        String nombreDoc = reportes[reporte].replace("/reports/Reportes_POAI/Reportes_PA_Cronograma_Tareas/", "")
                .replace("_files/main_jrxml", "");
        boolean isHistoric = false;
        if (reporte == 1 || reporte == 3 || reporte == 4) {
            idPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            anio = Long.parseLong(spParametro[1]);
            version = spParametro[2].equals("null") ? "" : spParametro[2].replace("_", "-");
            fechaReporte = spParametro[3].equals("null") ? "" : spParametro[3];
            nivel1 = spParametro[4].equals("null") ? "" : spParametro[4];
            nivel2 = spParametro[5].equals("null") ? "" : spParametro[5];
            nivel3 = spParametro[6].equals("null") ? "0" : spParametro[6];
            idEntidad = spParametro[7].equals("null") ? "" : spParametro[7];
            proyecto = spParametro[8].equals("null") ? "" : spParametro[8];
            validacionPlan = spParametro[9];
        }

        if (reporte == 2 || reporte == 5) {
            idPdd = spParametro[0].equals("null") ? "" : spParametro[0];
            anio = Long.parseLong(spParametro[1]);
            version = spParametro[2].equals("null") ? "" : spParametro[2].replace("_", "-");
            fechaReporte = spParametro[3].equals("null") ? "" : spParametro[3];
            idEntidad = spParametro[4].equals("null") ? "" : spParametro[4];
            proyecto = spParametro[5].equals("null") ? "" : spParametro[5];
            validacionPlan = spParametro[6];
        }

        ReglaNegocioLsDTO reglaNegocioSeguimientoVal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        if (Long.valueOf(version).equals(reglaNegocioSeguimientoVal.getValor())) {
            if (!validacionPlan.equals("0")) {
                reportName = reportName + "_HIS";
                nombreDoc = nombreDoc + "_HIS";
                isHistoric = true;
            }
        } else if (version.equals("_1")) {
            reportName = reportName + "_HIS";
            nombreDoc = nombreDoc + "_HIS";
            isHistoric = true;
        } else {
            if (!validacionPlan.equals("1")) {
                reportName = reportName + "_HIS";
                nombreDoc = nombreDoc + "_HIS";
                isHistoric = true;
            }
        }

        StringBuilder planApertura = new StringBuilder();
        StringBuilder validacion = new StringBuilder();
        String[] entidadesList;
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        List<String> entidadesUsuario = new ArrayList<>();
        if (listaUsuarioEntidadDTO != null && !listaUsuarioEntidadDTO.isEmpty()) {
            entidadesUsuario = listaUsuarioEntidadDTO.stream().map(UsuarioEntidadDTO::getCodigoEntidad)
                    .collect(Collectors.toList());
        }
        TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };
        idEntidad = idEntidad.replace("_", "-");
        if (idEntidad.equals("-2")) {
            // Consumir ws de todas las entidades distritales y obtener ese valor en la
            // variable entidadesList
            GenericoDTO entidadDistrital = getEntidadesDistritales();
            if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }

        } else if (idEntidad.equals("-1")) {
            GenericoDTO alcaldiasEntidades = getEntidadesAlcaldias();
            if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                List<EntidadDTO> entidades = mapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
                        typeReferenceListEntidadDTO);
                entidadesList = new String[entidades.size()];
                entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                        .toArray(entidadesList);
            } else {
                entidadesList = new String[0];
            }
            // Consumir ws de todas las alcaldias y obtener ese valor en la variable
            // entidadesList

        } else {
            idEntidad = idEntidad.replace("-", "_");
            entidadesList = idEntidad.split("_");
        }
        if (entidadesList.length > 0) {
            String[] entidades_temporales = new String[entidadesList.length];
            for (int i = 0; i < entidadesList.length; i++) {
                if (entidadesUsuario.contains(entidadesList[i]))
                    entidades_temporales[i] = entidadesList[i];
            }
            entidadesList = entidades_temporales;
        }
        idEntidad = idEntidad.replace("_", ",");
        TypeReference<List<VPlanificacionesEntidadDTO>> typeReferenceVplanDto = new TypeReference<List<VPlanificacionesEntidadDTO>>() {
        };
        String concatenadorApertura = "";
        String concatenadorValidacion2 = "";
        ReglaNegocioLsDTO reglaNegocioSeguimiento = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioActualizacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO reglaNegocioReprogramacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        // Si es diferente a Ultima Versión Oficial
        if (!version.equals("-1")) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoApertura = getVersionReporte(version, fechaReporte, entidad);

                if (genericoApertura.getLstObjectsDTO() != null && !genericoApertura.getLstObjectsDTO().isEmpty()
                        && isHistoric) {
                    if (!Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                        TypeReference<List<PaAfsPlanAperturaDTO>> typeListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                        };
                        List<PaAfsPlanAperturaDTO> planAperturaDTOList = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanAperturaDTO);
                        planApertura.append(concatenadorApertura).append(planAperturaDTOList.get(0).getIdApertura());
                        concatenadorApertura = ",";
                        if (!Long.valueOf(version).equals(reglaNegocioActualizacion.getValor())
                                && !Long.valueOf(version).equals(reglaNegocioReprogramacion.getValor())) {
                            VPlanificacionesEntidadDTO objPlanEntidad = new VPlanificacionesEntidadDTO();
                            objPlanEntidad.setCodigoEntidad(planAperturaDTOList.get(0).getCodigoEntidad());
                            objPlanEntidad.setIdPlanDesarrollo(planAperturaDTOList.get(0).getIdPlanDesarrollo());
                            objPlanEntidad.setFecha(planAperturaDTOList.get(0).getFechaCierre());
                            objPlanEntidad.setVigencia(planAperturaDTOList.get(0).getVigencia());
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVplanificacionAperturaVigencia(objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion2 = ",";
                                }
                            }
                        } else if (Long.valueOf(version).equals(reglaNegocioReprogramacion.getValor())) {
                            GenericoDTO versionProRepro = getVplanificacionVersionValidacionEntidadPddReprogramacion(
                                    entidad, Long.valueOf(idPdd), planAperturaDTOList.get(0).getIdPlanificacion());
                            List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                    .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                            for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                concatenadorValidacion2 = ",";
                            }
                        } else {
                            GenericoDTO versionProRepro = getVplanificacionVersionValidacionEntidadPdd(entidad,
                                    Long.valueOf(idPdd), planAperturaDTOList.get(0).getIdPlanificacion());
                            List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                    .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                            for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                validacion.append(concatenadorValidacion2).append(objValidacion.getIdValidacion());
                                concatenadorValidacion2 = ",";
                            }
                        }
                    } else {
                        TypeReference<List<PaAfsPlanValidacionDTO>> typeListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
                        };
                        List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTOS = mapper
                                .convertValue(genericoApertura.getLstObjectsDTO(), typeListPaAfsPlanValidacionDTO);
                        validacion.append(concatenadorValidacion2)
                                .append(paAfsPlanValidacionDTOS.get(0).getIdValidacion());
                        concatenadorValidacion2 = ",";
                        GenericoDTO versionProRepro = getVplanificacionVersionValidacion(entidad, Long.valueOf(idPdd),
                                reglaNegocioActualizacion.getValor(),
                                paAfsPlanValidacionDTOS.get(0).getVigenciaPlanificacion());
                        List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                .convertValue(versionProRepro.getLstObjectsDTO(), typeReferenceVplanDto);
                        for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                            planApertura.append(concatenadorApertura).append(objValidacion.getIdValidacion());
                            concatenadorApertura = ",";
                        }
                    }
                }
            }
        }

        // Ultima Versión Oficial y año diferente a all
        String concatenadorValidacion = "";
        if (version.equals("-1")) {
            for (String entidad : entidadesList) {
                GenericoDTO genericoVistaPlan = getVTipoValidacionPorCodigoPlanVersion(entidad, Long.valueOf(idPdd),
                        anio);
                if (genericoVistaPlan.getLstObjectsDTO() != null && !genericoVistaPlan.getLstObjectsDTO().isEmpty()) {
                    List<VPlanificacionesEntidadDTO> planificacionesEntidadDTO = mapper
                            .convertValue(genericoVistaPlan.getLstObjectsDTO(), typeReferenceVplanDto);
                    for (VPlanificacionesEntidadDTO objPlanEntidad : planificacionesEntidadDTO) {
                        if (objPlanEntidad.getTipo().equals(CONST_VALIDACION)) {
                            validacion.append(concatenadorValidacion).append(objPlanEntidad.getIdValidacion());
                            concatenadorValidacion = ",";
                            objPlanEntidad.setTipo(CONST_APERTURA);
                            GenericoDTO genericoUltimaApertura = getVPlanificacionAperturaPorEntidadPDDAnio(
                                    objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objApertura : planificacionesAperturaDTO) {
                                    planApertura.append(concatenadorApertura).append(objApertura.getIdValidacion());
                                    concatenadorApertura = ",";
                                }
                            }
                        } else {
                            planApertura.append(concatenadorApertura).append(objPlanEntidad.getIdValidacion());
                            concatenadorApertura = ",";
                            objPlanEntidad.setTipo(CONST_VALIDACION);
                            GenericoDTO genericoUltimaApertura = getVPlanificacionAperturaPorEntidadPDDAnio(
                                    objPlanEntidad);
                            if (genericoUltimaApertura.getLstObjectsDTO() != null
                                    && !genericoUltimaApertura.getLstObjectsDTO().isEmpty()) {
                                List<VPlanificacionesEntidadDTO> planificacionesAperturaDTO = mapper
                                        .convertValue(genericoUltimaApertura.getLstObjectsDTO(), typeReferenceVplanDto);
                                for (VPlanificacionesEntidadDTO objValidacion : planificacionesAperturaDTO) {
                                    validacion.append(concatenadorValidacion).append(objValidacion.getIdValidacion());
                                    concatenadorValidacion = ",";
                                }
                            }
                        }
                    }
                }
            }
        }
        if (StringUtils.isEmpty(validacion.toString())) {
            validacion.append("-1");
        }

        if (StringUtils.isEmpty(planApertura.toString())) {
            planApertura.append("-1");
        }
        StringBuilder proyectosInversionConcatenados = new StringBuilder();

        FiltroProyectoInversionDTO request = new FiltroProyectoInversionDTO();
        String parametro = "";
        TypeReference<List<BpProyectoInversionDTO>> typeReferenceListBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        ReportesParamsDTO requestHistorico = new ReportesParamsDTO();
        TypeReference<List<Long>> typeReferenceListIdProyectoInversion = new TypeReference<List<Long>>() {
        };
        concatenadorApertura = "";
        for (String entidad : entidadesList) {
            StringBuilder proyectosEntidad = new StringBuilder();
            String concatenadorProyectos = "";
            GenericoDTO genericoproyectos;
            List<Long> idsProyectos;
            if (!proyecto.equals("0")) {
                proyectosEntidad.append(proyecto);
            } else {
                request.setCodigoEntidad(entidad);
                request.setIdPLanDesarrollo(Long.parseLong(idPdd));
                parametro = mapper.writeValueAsString(request);
                genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.CONSULTAR_PROYECTO_INVERSION_REPORTES_PA, NHSPDDConstantes.TIPO_CORE);
                idsProyectos = mapper
                        .convertValue(genericoproyectos.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO)
                        .stream()
                        .mapToLong(BpProyectoInversionDTO::getIdProyInversion).boxed().collect(Collectors.toList());
                for (Long idProyInversion : idsProyectos) {
                    proyectosEntidad.append(concatenadorProyectos).append(idProyInversion);
                    concatenadorProyectos = ",";
                }
            }
            // Se consulta el id del los proyectos por version de plan de apertura
            if (!validacion.toString().equals("-1") || !planApertura.toString().equals("-1")) {
                requestHistorico.setCodigoEntidad(entidad);
                requestHistorico.setIdPdd(Long.parseLong(idPdd));
                if (Long.valueOf(version).equals(reglaNegocioSeguimiento.getValor())) {
                    requestHistorico.setPlanValidacion(validacion.toString());
                } else {
                    requestHistorico.setPlanApertura(planApertura.toString());
                }
                requestHistorico.setProyectoConcat(proyectosEntidad.toString().replace(",", ";"));
                try {
                    parametro = mapper.writeValueAsString(requestHistorico);
                } catch (JsonProcessingException e) {
                    spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                }
                genericoproyectos = listaGenericoRepo.post(parametro,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.OBTENER_PROYECTOS_HISTORICOS_UBICACION_DE_LA_INVERSION,
                        NHSPDDConstantes.TIPO_CORE);
                idsProyectos = mapper.convertValue(genericoproyectos.getLstObjectsDTO(),
                        typeReferenceListIdProyectoInversion);
                for (Long idProyInversion : idsProyectos) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(idProyInversion);
                    concatenadorApertura = ",";
                }
            } else {
                if (StringUtils.isNotEmpty(proyectosEntidad.toString())) {
                    proyectosInversionConcatenados.append(concatenadorApertura).append(proyectosEntidad);
                    if (!proyectosEntidad.toString().isEmpty()) {
                        concatenadorApertura = ",";
                    }
                }
            }
        }

        reportName += "_files/main_jrxml";
        switch (tipoarchivo) {
            case "0":
                typeDocument = "PDF";
                break;
            case "1":
                typeDocument = "EXCEL";
                break;
            case "2":
                typeDocument = "csv";
                break;
            default:
                break;
        }
        String proyectosConcatenados = proyectosInversionConcatenados.toString();
        PaCtReportDTO parametrosDTO = new PaCtReportDTO();
        parametrosDTO.setPdd(idPdd);
        parametrosDTO.setAnio(String.valueOf(anio));
        parametrosDTO.setIdVersion(planApertura.toString());
        parametrosDTO.setIdValidacion(validacion.toString());
        parametrosDTO.setIdPlanificacion(fechaReporte);
        parametrosDTO.setIdEntidad(idEntidad);
        parametrosDTO.setIdNivel1(nivel1);
        parametrosDTO.setIdNivel2(nivel2);
        parametrosDTO.setIdNivel3(nivel3);
        parametrosDTO.setIdProceso(version);
        if (proyectosConcatenados.split(",").length == 1) {
            parametrosDTO.setIdProyecto(proyectosConcatenados);
        }
        parametrosDTO.setUbicacionRepo(reportName);
        parametrosDTO.setNombrePlantilla(nombreDoc);
        parametrosDTO.setTypeDocument(typeDocument);
        parametrosDTO.setIsHistoric(isHistoric);
        parametrosDTO.setUsuarioSolicitud(usuarioSesion);
        parametrosDTO.setEsAdminAFS(esAdmin);
        parametrosDTO.setFiltrosUtilizados("CT_" + parametros);
        parametro = mapper.writeValueAsString(parametrosDTO);
        RespuestaReporteDTO respuesta = respuestaReporteRest.post(parametro,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_CT_SUB_REPORTS,
                NHSPDDConstantes.TIPO_CORE);
        spddLogger.mensajeLogger(CONST_URL_REPORT + reportName, NHSPDDConstantes.SEVERIDAD_INFO,
                ReportesPAController.class);
        return respuesta;
    }

    /**
     * Implementación del metodo para limpiar actualizacion abrir y cerrar
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/reportespacontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
