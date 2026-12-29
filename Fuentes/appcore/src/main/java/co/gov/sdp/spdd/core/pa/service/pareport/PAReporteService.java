package co.gov.sdp.spdd.core.pa.service.pareport;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPoliticaPublicaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.bp.iservice.bpreporte.IBPReporteConsultarService;
import co.gov.sdp.spdd.core.iservice.administracion.IEntidadAdministracionConsultar;
import co.gov.sdp.spdd.core.pa.iservice.pareport.IPAReportService;
import co.gov.sdp.spdd.core.reports.ReportsComponent;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyectoInversionServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IUbiDetalleDepartamenPgRepo;
import co.gov.sdp.spdd.data.mapper.BpProyectoInversionMapper;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.job.ComponentGeneratePDF;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.sf.jasperreports.engine.JRException;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * Implementacion del servicio encargado de manejar la logica para la generacion
 * de reportes de PA
 *
 * @author Juan David Arango
 * @author Juan Camilo Perilla
 * @version 1.0 22/01/2021
 */
@Service
public class PAReporteService extends TipoReferenciaConversion implements IPAReportService {

    @Autowired
    private ReportsComponent reportsComponent;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    IBPReporteConsultarService bpReporteConsultarService;

    @Autowired
    HttpServletRequest request;

    @Autowired
    IBpProyectoInversionServiceRepo proyectoInversionServiceRepo;

    @Autowired
    BpProyectoInversionMapper bpProyectoInversionMapper;

    @Autowired
    IUbiDetalleDepartamenPgRepo ubiDetalleDepartamenPgRepoI;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    IEntidadAdministracionConsultar iEntidadAdministracionConsultar;

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ComponentGeneratePDF componentGeneratePDF;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Value("${rutaDocumentoUCM}")
    private String rutaReportes;

    @Value("${ROL_AFS}")
    private String rolAFS;

    @Value("${ROL_JEFE}")
    private String rolJefe;

    @Value("${ROL_OPERADOR}")
    private String rolOperador;

    @Value("${ROL_GERENCIAN2}")
    private String rolGerenciaN2;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Value("${ROL_COORDINADOR_FORMULACION}")
    private String rolCoordinador;

    // RQ 219-2026
    @Value("${ROL_FORMULA_PD}")
    private String rolFormulaPD;

    @Value("${ROL_CERTIFICADOR_POT}")
    private String rolCertificadorPot;

    @Value("${ROL_CONSULTA}")
    private String rolConsulta;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    private static final String CONST_PCODIGO_ENTIDAD = "P_CODIGO_ENTIDAD";
    private static final String CONST_PLAN_APERTURA_ANT = "PLAN_APERTURA_ANTERIOR";

    private static final String CONST_PVIGENCIA = "P_VIGENCIA";

    private static final String CONST_PID_PROYECTO = "P_ID_PROYECO";
    private static final String CONST_PLOGO_ALCALDIA = "P_LOGO_ALCALDIA";

    private static final String CONST_REPORT_IP = "ReportesIP";

    private static final String CONST_PLAN_DESARROLLO = "PLAN_DE_DESARROLLO";
    private static final String CONST_ID_PLAN_DESARROLLO = "ID_PLAN_DESARROLLO";

    private static final String CONST_ENTIDAD_LOCALIDAD = "ENTIDAD_LOCALIDAD";
    private static final String CONST_VIGENCIA = "VIGENCIA";
    private static final String CONST_VERSION = "VERSION";

    private static final String CONST_CODIGO_PROY = "CODIGO_PROY";
    private static final String CONST_NOMBRE_PROY = "NOMBRE_PROY";
    private static final String CONST_ID_PROY = "ID_PROY";
    private static final String CONST_ID_PD = "ID_PD";

    private static final String CONST_CODIGO_ENTIDAD = "CODIGO_ENTIDAD";
    private static final String CONST_ID_PROY_INVERSION = "ID_PROY_INVERSION";
    private static final String CONST_CONSECUTIVO_INCS = "CONSECUTIVO_INCONSISTENCIA";
    private static final String CONST_ID_PLAN_DE_DESARROLLO = "ID_PLAN_DE_DESARROLLO";

    private static final String CONST_PROYECTO_RECURSOS = "Proyecto con recursos";
    private static final String CONST_PLANIFICACION = "PLANIFICACION";

    @Override
    public RespuestaReporteDTO servicioGeneralGeneracionDeReportes(PaInconsistenciaDTO peticion)
            throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();

        if (peticion.getMomento() == 5) {
            return servicioParaGeneracionDeReportesPOAI(peticion);
        }

        if (peticion.getMomento() == 6) {
            return servicioParaGeneracionDeReportesSeguimiento(peticion);
        }

        switch (peticion.getModulo()) {
            case NHSPDDConstantes.UBICACION_DE_LA_INVERSION_PA_INCONSISTENCIA:
                respuesta = servicioParaGeneracionDeReportesUbicacionDeLaInversion(peticion);
                break;

            case NHSPDDConstantes.INDICADORES_PA_INCONSISTENCIA:
                respuesta = servicioParaGeneracionDeReportesIndicadores(peticion);
                break;

            case NHSPDDConstantes.CRONOGRAMA_DE_TAREAS_PA_INCONSISTENCIA:
                respuesta = servicioParaGeneracionDeReportesCronogramaDeTareas(peticion);
                break;

            default:
                break;
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO servicioGenericoReportesPA(RespuestaReporteDTO reporteDTO)
            throws JRException, IOException, SQLException, SpddExceptions {
        reporteDTO.getParametros().put(CONST_PLOGO_ALCALDIA, ReportsComponent.class.getClassLoader()
                .getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());
        if (reporteDTO.getParametros().containsKey(NHSPDDConstantes.PARAMETER_REPORT_IP)) {
            return reportsComponent.createPdfReportBytesV2WithSubreports(reporteDTO.getParametros(),
                    reporteDTO.getRutaReporte(), reporteDTO.getNombreReporte(), reporteDTO.isConexionBD(),
                    reporteDTO.getSubreportes());
        }
        List<String> subreporte = new ArrayList<>();
        if (reporteDTO.getRutaReporte().contains(CONST_REPORT_IP)) {
            subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_SUB_REPORTE_LOGO_RANGO_AVANCE);
            subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_SUB_REPORTE_RANGO_PONDERACION);
            subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_SUB_REPORTE_OBSERVACIONES_SGR);
        } else if (reporteDTO.getParametros().containsKey(NHSPDDConstantes.PARAMETER_REPORT_PA)) {
            // Si son reportes PA ubicacion
            reporteDTO.getParametros().put(NHSPDDConstantes.SUB_REPORTS_JASPER_SERVE_PA, true);
            if (reporteDTO.getRutaReporte().contains("_POBLAC_")) {
                // Si son reportes de poblacion
                if (!reporteDTO.getRutaReporte().contains("REPORTES_VERSION_ACTUAL")
                        && !reporteDTO.getRutaReporte().contains("FxA")) {
                    subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_SUB_REPORTE_PA_UI_TODAS_VIGENCIAS_POB_HIS);
                } else if (!reporteDTO.getRutaReporte().contains("REPORTES_VERSION_ACTUAL")
                        && reporteDTO.getRutaReporte().contains("FxA")) {
                    subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_SUB_REPORTE_PA_UI_POR_VIGENCIA_POB_HIS);
                } else if (reporteDTO.getRutaReporte().contains("REPORTES_VERSION_ACTUAL")
                        && !reporteDTO.getRutaReporte().contains("FxA")) {
                    subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_SUB_REPORTE_PA_UI_TODAS_VIGENCIAS_POB);
                } else if (reporteDTO.getRutaReporte().contains("REPORTES_VERSION_ACTUAL")
                        && reporteDTO.getRutaReporte().contains("FxA")) {
                    subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_SUB_REPORTE_PA_UI_POR_VIGENCIA_POB);
                }
            } else {
                if (!reporteDTO.getRutaReporte().contains("REPORTES_VERSION_ACTUAL")
                        && !reporteDTO.getRutaReporte().contains("FxA")) {
                    subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_SUB_REPORTE_PA_UI_TODAS_VIGENCIAS_HIS);
                } else if (!reporteDTO.getRutaReporte().contains("REPORTES_VERSION_ACTUAL")
                        && reporteDTO.getRutaReporte().contains("FxA")) {
                    subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_SUB_REPORTE_PA_UI_POR_VIGENCIA_HIS);
                } else if (reporteDTO.getRutaReporte().contains("REPORTES_VERSION_ACTUAL")
                        && !reporteDTO.getRutaReporte().contains("FxA")) {
                    subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_SUB_REPORTE_PA_UI_TODAS_VIGENCIAS);
                } else if (reporteDTO.getRutaReporte().contains("REPORTES_VERSION_ACTUAL")
                        && reporteDTO.getRutaReporte().contains("FxA")) {
                    subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_SUB_REPORTE_PA_UI_POR_VIGENCIA);
                }
            }
        }

        boolean async = false;
        if (reporteDTO.getParametros().

                containsKey(NHSPDDConstantes.PARAMETER_REPORT_PA)
                && (boolean) reporteDTO.getParametros().

                get(NHSPDDConstantes.PARAMETER_REPORT_PA)) {
            if (reporteDTO.getParametros().containsKey(NHSPDDConstantes.CORE_CONTROLER_CODIGO_ENTIDAD_REPORT)) {
                String entidades = reporteDTO.getParametros().get(NHSPDDConstantes.CORE_CONTROLER_CODIGO_ENTIDAD_REPORT).toString();
                async = entidades.split(";").length > 2;
            } else if (reporteDTO.getParametros().containsKey("POLITICA_PUBLICA")) {
                String politicas = reporteDTO.getParametros().get("POLITICA_PUBLICA").toString();
                async = politicas.split(",").length > 2;
            }
        }
        if (!async) {
            return reportsComponent.createPdfReportBytesV2WithSubreports(reporteDTO.getParametros(),
                    reporteDTO.getRutaReporte(), reporteDTO.getNombreReporte(), reporteDTO.isConexionBD(), subreporte);
        }

        // Logica cuando el reporte es asincrono
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String usuarioDestinatario = reporteDTO.getUsuarioSolicitud();
        String filtrosUtilizados = reporteDTO.getFiltrosUtilizados();
        boolean existeSolicitudEnProceso = sessionFacadePA.existeSolicitudEnProcesoReporteBackground(usuarioDestinatario, filtrosUtilizados);
        if (existeSolicitudEnProceso) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REPORTE_BACKGROUND_EN_PROCESO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            return respuesta;
        }

        // Guarda la solicitud realizada para reporte en segundo plano
        ReportesBackgroundDTO reporteSolicitud = sessionFacadePA.guardarSolicitudReporteBackground(
                usuarioDestinatario, filtrosUtilizados);
        CompletableFuture<RespuestaReporteDTO> futureResponse = reportsComponent
                .createPdfReportBytesV2WithSubreportsAsync(reporteDTO.getParametros(),
                        reporteDTO.getRutaReporte(), reporteDTO.getNombrePlantilla(), reporteDTO.isConexionBD(), subreporte);

        // Genera buzon de notificacion cuando se genera el reporte
        futureResponse.whenComplete((resultado, ex) ->

        {
            if (ex == null) {
                if (resultado.getReporteEnBytes() != null) {
                    postGeneracionReporteBackground(
                            reporteDTO.getParametros(), usuarioDestinatario, reporteSolicitud, resultado);
                } else {
                    postGeneracionReporteBackgroundSinBytes(
                            usuarioDestinatario, reporteSolicitud, resultado);
                }
            } else {
                resultado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                resultado.setMensajeRespuesta("Error en la ejecución asíncrona: " + ex.getMessage());
            }
        });
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMensajeRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_BACKGROUND,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        return respuesta;
    }

    /**
     * Proceso despues de generar el reporte en segundo plano
     *
     * @param parametros          parametros del reporte para conocer extension
     * @param usuarioDestinatario usuario que realiza la solicitud, null si es AFS
     * @param reporteSolicitud    Registro en BD de reportes_background a actualizar estado y fecha de respuesta
     * @param resultado           resultado de generacion del reporte
     */
    private void postGeneracionReporteBackground(
            HashMap<String, Object> parametros, String usuarioDestinatario,
            ReportesBackgroundDTO reporteSolicitud, RespuestaReporteDTO resultado) {
        try {
            // Actualiza la solicitud realizada para reporte en segundo plano a estado 2 - Generado
            reporteSolicitud.setState((short) 2);
            reporteSolicitud.setDatetimeResponse(new Date());
            sessionFacadePA.actualizarSolicitudReporteBackground(reporteSolicitud);
            String extension;
            if (!parametros.containsKey(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT)
                    || parametros.get(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT)
                    .equals(NHSPDDConstantes.PARAMETER_REPORT_PDF)) {
                extension = ".pdf";
            } else if (parametros.get(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT)
                    .equals(NHSPDDConstantes.PARAMETER_REPORT_EXCEL)) {
                extension = ".xlsx";
            } else {
                extension = ".csv";
            }
            String rutaFolderPrivada = rutaReportes + System.currentTimeMillis();
            String nombreReporte = resultado.getNombreReporte() == null ? resultado.getNombrePlantilla() : resultado.getNombreReporte();
            String nombreArchivo = nombreReporte + extension;
            componentGeneratePDF.makeTemporalFolder(rutaFolderPrivada);
            String rutaReporte = rutaFolderPrivada + "/" + nombreArchivo;
            componentGeneratePDF.makeTemporalFile(rutaReporte, resultado.getReporteEnBytes());

            // RQ 219-2026
            // Todos los roles deberían tener la posibilidad de generar Reportes en 2do plano
            //String roles = rolAFS + "," + rolJefe + "," + rolOperador + "," + rolGerenciaN2 + "," + rolProfesional + "," + rolCoordinador;
            String roles = rolAFS + "," + rolJefe + "," + rolOperador + "," + rolGerenciaN2 + "," + rolProfesional + "," + rolCoordinador + "," + rolFormulaPD + "," + rolCertificadorPot + "," + rolConsulta;
            if (usuarioDestinatario == null) {
                roles = rolAFS;
            }

            appCoreUtil.generarAlertasAutomaticasReporteBackground(
                    usuarioDestinatario, roles, NHSPDDConstantes.OPERACION_NOTIFICAR_GENERACION_REPORTE_BACKGROUND,
                    NHSPDDConstantes.MODULO_PA, null, rutaReporte, nombreArchivo);
        } catch (SpddExceptions | JsonProcessingException e) {
            resultado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            resultado.setMensajeRespuesta("Error en el envio de notificacion para la ejecución asíncrona: " + e.getMessage());
        }
    }

    /**
     * Proceso despues de generar el reporte en segundo plano sin bytes
     *
     * @param usuarioDestinatario usuario que realiza la solicitud, null si es AFS
     * @param reporteSolicitud    Registro en BD de reportes_background a actualizar estado y fecha de respuesta
     * @param resultado           resultado de generacion del reporte
     */
    private void postGeneracionReporteBackgroundSinBytes(
            String usuarioDestinatario,
            ReportesBackgroundDTO reporteSolicitud, RespuestaReporteDTO resultado) {
        try {
            // Actualiza la solicitud realizada para reporte en segundo plano a estado 4 - Error o vacio
            reporteSolicitud.setState((short) 4);
            reporteSolicitud.setDatetimeResponse(new Date());
            sessionFacadePA.actualizarSolicitudReporteBackground(reporteSolicitud);

            // RQ 219-2026
            // Todos los roles deberían tener la posibilidad de generar Reportes en 2do plano
            //String roles = rolAFS + "," + rolJefe + "," + rolOperador + "," + rolGerenciaN2 + "," + rolProfesional + "," + rolCoordinador;
            String roles = rolAFS + "," + rolJefe + "," + rolOperador + "," + rolGerenciaN2 + "," + rolProfesional + "," + rolCoordinador + "," + rolFormulaPD + "," + rolCertificadorPot + "," + rolConsulta;
            if (usuarioDestinatario == null) {
                roles = rolAFS;
            }

            appCoreUtil.generarAlertasAutomaticasReporteBackground(
                    usuarioDestinatario, roles, NHSPDDConstantes.OPERACION_NOTIFICAR_GENERACION_REPORTE_BACKGROUND,
                    NHSPDDConstantes.MODULO_PA, "El reporte está vacio o con error", null, null);
        } catch (SpddExceptions | JsonProcessingException e) {
            resultado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            resultado.setMensajeRespuesta("Error en el envio de notificacion para la ejecución asíncrona: " + e.getMessage());
        }
    }

    /**
     * servicio Para Generacion De Reportes Ubicacion De La Inversion
     *
     * @param peticion objeto de tipo PaInconsistenciaDTO que contiene la
     *                 informacion para filtrar la consulta
     * @return objeto de tipo RespuestaReporteDTO que contiene el reporte filtrado
     * @throws JRException    excepción de consumo de jasperserver
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws SQLException   excepción al intentar realizar consultas en base de
     *                        datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    private RespuestaReporteDTO servicioParaGeneracionDeReportesUbicacionDeLaInversion(PaInconsistenciaDTO peticion)
            throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_PCODIGO_ENTIDAD, peticion.getCodigoEntidad());
        if (peticion.getIdPlanAperturaAnterior() != null && peticion.getIdPlanAperturaAnterior() != 0L) {
            parametros.put(CONST_PLAN_APERTURA_ANT, peticion.getIdPlanAperturaAnterior());
        }
        switch (peticion.getDescripcion()) {
            // Reportes CUS 044
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_PCRSPEPDA:
                parametros.put(CONST_PVIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PID_PROYECTO, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 1, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_ADPSUDLI:
                parametros.put(CONST_PLAN_DESARROLLO, peticion.getNombrePlanDesarrollo());
                parametros.put(CONST_ENTIDAD_LOCALIDAD, peticion.getNombreEntidadLocalidad());
                parametros.put(CONST_VIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_VERSION, setNombreTipoProceso(peticion.getMomento()));
                parametros.put(CONST_CODIGO_PROY, peticion.getCodigoProyectoInversion().toString());
                parametros.put(CONST_NOMBRE_PROY, peticion.getNombreProyectoInversion());
                parametros.put(CONST_ID_PROY, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 3, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_AVEBDPSPEPDA:
                parametros.put("NOMBRE_ENTIDAD", peticion.getNombreEntidadLocalidad());
                parametros.put("ID_ENTIDAD", peticion.getCodigoEntidad());
                if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
                    PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
                    parametros.put(CONST_ID_PLAN_DESARROLLO, pdl.getIdPlanDesarrollo().toString());
                } else {
                    parametros.put(CONST_ID_PLAN_DESARROLLO, peticion.getIdPlanDesarrollo().toString());
                }
                parametros.put(CONST_VIGENCIA, peticion.getVigencia());
                parametros.put("CODIGO_REPORTE", peticion.getConsecutivo().toString());
                parametros.put(CONST_ID_PROY, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 4, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_UDLIPSADM:
                parametros.put(CONST_PVIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PID_PROYECTO, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 8, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_UDLICADMQNCETDA:
                parametros.put(CONST_PVIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PID_PROYECTO, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 9, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_UDLISADR:
                parametros.put(CONST_PVIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PID_PROYECTO, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 10, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_UDICADRCSNCCEP:
                parametros.put(CONST_PVIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PID_PROYECTO, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 11, parametros);
                break;

            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_UDLICADMYSR:
                parametros.put(CONST_PVIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PID_PROYECTO, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 12, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_UDLICADRYSM:
                parametros.put(CONST_PVIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PID_PROYECTO, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 13, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_UDLICPDQNHSP:
                parametros.put(CONST_PVIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PID_PROYECTO, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 14, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_PDMDPNCCNDPEFEBI:
                parametros.put(CONST_PVIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PID_PROYECTO, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 15, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_UDLICPDCANCATS:
                parametros.put(CONST_PVIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PID_PROYECTO, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 16, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_PCAAPOTEFEBISNUDLIA:
                respuesta = bpReporteConsultarService.obtenerReporteCUS4417(peticion.getIdProyInversion(),
                        peticion.getVigencia().toString(), peticion.getCodigoEntidad(),
                        peticion.getIdPlanAperturaAnterior());
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_PDICPPEBDPSPEPDAA:
                parametros.put(CONST_PLAN_DESARROLLO, peticion.getNombrePlanDesarrollo());
                parametros.put(CONST_ENTIDAD_LOCALIDAD, peticion.getNombreEntidadLocalidad());
                parametros.put(CONST_VIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_VERSION, setNombreTipoProceso(peticion.getMomento()));
                parametros.put(CONST_CODIGO_PROY, peticion.getCodigoProyectoInversion().toString());
                parametros.put(CONST_NOMBRE_PROY, peticion.getNombreProyectoInversion());
                parametros.put(CONST_ID_PROY, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 18, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_OGDELMADPDI:
                parametros.put(CONST_PVIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PID_PROYECTO, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 22, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_PDICGEDEBDPSPEPDA:
                if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
                    PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
                    parametros.put(CONST_ID_PLAN_DESARROLLO, pdl.getIdPlanDesarrollo().toString());
                } else {
                    parametros.put(CONST_ID_PLAN_DESARROLLO, peticion.getIdPlanDesarrollo().toString());
                }
                parametros.put("NOMBRE_PLAN", peticion.getNombrePlanDesarrollo());
                parametros.put(CONST_CODIGO_ENTIDAD, peticion.getCodigoEntidad());
                parametros.put("NOMBRE_ENTIDAD", peticion.getNombreEntidadLocalidad());
                parametros.put(CONST_VIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_VERSION, setNombreTipoProceso(peticion.getMomento()));
                parametros.put("CODIGO_REPORTE", peticion.getConsecutivo().toString());
                parametros.put(CONST_ID_PROY, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 23, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_PDICGSCSDEBDPSPEPDA:
                parametros.put(CONST_PLAN_DESARROLLO, peticion.getNombrePlanDesarrollo());
                parametros.put(CONST_ENTIDAD_LOCALIDAD, peticion.getNombreEntidadLocalidad());
                parametros.put(CONST_VIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_VERSION, setNombreTipoProceso(peticion.getMomento()));
                parametros.put(CONST_CODIGO_PROY, peticion.getCodigoProyectoInversion().toString());
                parametros.put(CONST_CODIGO_ENTIDAD, peticion.getCodigoEntidad());
                parametros.put(CONST_NOMBRE_PROY, peticion.getNombreProyectoInversion());
                parametros.put(CONST_ID_PROY, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 24, parametros);
                break;
            default:
                break;
        }

        switch (peticion.getDescripcion()) {
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_VDFFDFEBIDALPEEPDA:
                parametros.put(CONST_PVIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PID_PROYECTO, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 25, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_ETDRAELADPEDAFFDLFEBI:
                parametros.put(CONST_PVIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PID_PROYECTO, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 27, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_PCSDPEIA100:
                parametros.put(CONST_PLAN_DESARROLLO, peticion.getNombrePlanDesarrollo());
                parametros.put(CONST_ENTIDAD_LOCALIDAD, peticion.getNombreEntidadLocalidad());
                parametros.put(CONST_VIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_VERSION, setNombreTipoProceso(peticion.getMomento()));
                parametros.put(CONST_CODIGO_ENTIDAD, peticion.getCodigoEntidad());
                if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
                    PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
                    parametros.put(CONST_ID_PD, pdl.getIdPlanDesarrollo().toString());
                } else {
                    parametros.put(CONST_ID_PD, peticion.getIdPlanDesarrollo().toString());
                }
                parametros.put(CONST_ID_PROY, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 28, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_PCPDACSEIA100:
                parametros.put(CONST_PLAN_DESARROLLO, peticion.getNombrePlanDesarrollo());
                parametros.put(CONST_ENTIDAD_LOCALIDAD, peticion.getNombreEntidadLocalidad());
                parametros.put(CONST_VIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_VERSION, setNombreTipoProceso(peticion.getMomento()));
                parametros.put(CONST_CODIGO_PROY, peticion.getCodigoProyectoInversion().toString());
                parametros.put(CONST_NOMBRE_PROY, peticion.getNombreProyectoInversion());
                parametros.put(CONST_ID_PROY, peticion.getIdProyInversion().toString());
                respuesta = generarReporteCUS044(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 29, parametros);
                break;

            case NHSPDDConstantes.ALERTA_PA_REPORTE_1_CUS136:
                respuesta = generarReporte1CUS136(peticion.getNombreEntidadLocalidad(),
                        peticion.getNombrePlanDesarrollo(),
                        setNombreTipoProceso(peticion.getMomento()),
                        peticion.getVigencia().toString(),
                        peticion.getCodigoProyectoInversion().toString(),
                        peticion.getNombreProyectoInversion(),
                        peticion.getIdProyInversion(),
                        peticion.getConsecutivo().toString(),
                        peticion.getCodigoEntidad());

                break;

            case NHSPDDConstantes.INCONSISTENCIA_PA_REPORTE_2_CUS136:
                respuesta = generarReporte2CUS136(peticion.getNombreEntidadLocalidad(),
                        peticion.getNombrePlanDesarrollo(),
                        setNombreTipoProceso(peticion.getMomento()),
                        peticion.getVigencia().toString(),
                        peticion.getCodigoProyectoInversion().toString(),
                        peticion.getNombreProyectoInversion(),
                        peticion.getIdProyInversion(),
                        peticion.getConsecutivo().toString(),
                        peticion.getCodigoEntidad());
                break;

            case NHSPDDConstantes.INCONSISTENCIA_PA_REPORTE_3_CUS136:
                respuesta = generarReporte3CUS136(peticion.getNombreEntidadLocalidad(),
                        peticion.getNombrePlanDesarrollo(),
                        setNombreTipoProceso(peticion.getMomento()),
                        peticion.getVigencia().toString(),
                        peticion.getCodigoProyectoInversion().toString(),
                        peticion.getNombreProyectoInversion(),
                        peticion.getIdProyInversion(),
                        peticion.getConsecutivo().toString(),
                        peticion.getCodigoEntidad());
                break;

            case NHSPDDConstantes.INCONSISTENCIA_PA_REPORTE_4_CUS136:
                respuesta = generarReporte4CUS136(peticion.getNombreEntidadLocalidad(),
                        peticion.getNombrePlanDesarrollo(),
                        setNombreTipoProceso(peticion.getMomento()),
                        peticion.getVigencia().toString(),
                        peticion.getCodigoProyectoInversion().toString(),
                        peticion.getNombreProyectoInversion(),
                        peticion.getIdProyInversion(),
                        peticion.getConsecutivo().toString(),
                        peticion.getCodigoEntidad());
                break;

            case NHSPDDConstantes.INCONSISTENCIA_PA_REPORTE_5_CUS136:
                respuesta = generarReporte5CUS136(peticion.getNombreEntidadLocalidad(),
                        peticion.getNombrePlanDesarrollo(),
                        setNombreTipoProceso(peticion.getMomento()),
                        peticion.getVigencia().toString(),
                        peticion.getCodigoProyectoInversion().toString(),
                        peticion.getNombreProyectoInversion(),
                        peticion.getIdProyInversion(),
                        peticion.getCodigoEntidad());
                break;

            case NHSPDDConstantes.INCONSISTENCIA_PA_REPORTE_6_CUS136:
                respuesta = generarReporte6CUS136(peticion.getNombreEntidadLocalidad(),
                        peticion.getNombrePlanDesarrollo(),
                        setNombreTipoProceso(peticion.getMomento()),
                        peticion.getVigencia().toString(),
                        peticion.getCodigoProyectoInversion().toString(),
                        peticion.getNombreProyectoInversion(),
                        peticion.getIdProyInversion(),
                        peticion.getCodigoEntidad());
                break;

            case NHSPDDConstantes.INCONSISTENCIA_PA_REPORTE_7_CUS136:
                respuesta = generarReporte7CUS136(peticion.getNombreEntidadLocalidad(),
                        peticion.getNombrePlanDesarrollo(),
                        setNombreTipoProceso(peticion.getMomento()),
                        peticion.getVigencia().toString(),
                        peticion.getCodigoProyectoInversion().toString(),
                        peticion.getNombreProyectoInversion(),
                        peticion.getIdProyInversion(),
                        peticion.getCodigoEntidad());
                break;

            case NHSPDDConstantes.INCONSISTENCIA_PA_REPORTE_8_CUS136:
                respuesta = generarReporte8CUS136(peticion.getNombreEntidadLocalidad(),
                        peticion.getNombrePlanDesarrollo(),
                        setNombreTipoProceso(peticion.getMomento()),
                        peticion.getVigencia().toString(),
                        peticion.getCodigoProyectoInversion().toString(),
                        peticion.getNombreProyectoInversion(),
                        peticion.getIdProyInversion(),
                        peticion.getCodigoEntidad());
                break;

            case NHSPDDConstantes.INCONSISTENCIA_PA_REPORTE_9_CUS136:
                respuesta = generarReporte9CUS136(peticion.getNombreEntidadLocalidad(),
                        peticion.getNombrePlanDesarrollo(),
                        setNombreTipoProceso(peticion.getMomento()),
                        peticion.getVigencia().toString(),
                        peticion.getCodigoProyectoInversion().toString(),
                        peticion.getNombreProyectoInversion(),
                        peticion.getIdProyInversion(),
                        peticion.getCodigoEntidad());
                break;

            case NHSPDDConstantes.ALERTA_PA_REPORTE_1_CUS137:
                respuesta = generarReporte1CUS137(peticion.getNombreEntidadLocalidad(),
                        peticion.getNombrePlanDesarrollo(),
                        setNombreTipoProceso(peticion.getMomento()),
                        peticion.getVigencia().toString(),
                        peticion.getCodigoProyectoInversion().toString(),
                        peticion.getNombreProyectoInversion(),
                        peticion.getIdProyInversion(),
                        peticion.getCodigoEntidad());
                break;

            case NHSPDDConstantes.ALERTA_PA_REPORTE_2_CUS137:
                respuesta = generarReporte2CUS137(peticion.getNombreEntidadLocalidad(),
                        peticion.getNombrePlanDesarrollo(),
                        setNombreTipoProceso(peticion.getMomento()),
                        peticion.getVigencia().toString(),
                        peticion.getCodigoProyectoInversion().toString(),
                        peticion.getNombreProyectoInversion(),
                        peticion.getIdProyInversion(),
                        peticion.getCodigoEntidad());
                break;

            case NHSPDDConstantes.ALERTA_PA_REPORTE_3_CUS137:
                respuesta = generarReporte3CUS137(peticion.getNombreEntidadLocalidad(),
                        peticion.getNombrePlanDesarrollo(),
                        setNombreTipoProceso(peticion.getMomento()),
                        peticion.getVigencia().toString(),
                        peticion.getCodigoProyectoInversion().toString(),
                        peticion.getNombreProyectoInversion(),
                        peticion.getIdProyInversion(),
                        peticion.getCodigoEntidad());
                break;

            case NHSPDDConstantes.ALERTA_PA_REPORTE_4_CUS137:
                respuesta = generarReporte4CUS137(peticion.getNombreEntidadLocalidad(),
                        peticion.getNombrePlanDesarrollo(),
                        setNombreTipoProceso(peticion.getMomento()),
                        peticion.getVigencia().toString(),
                        peticion.getCodigoProyectoInversion().toString(),
                        peticion.getNombreProyectoInversion(),
                        peticion.getIdProyInversion(),
                        peticion.getCodigoEntidad());
                break;

            case NHSPDDConstantes.ALERTA_PA_REPORTE_5_CUS137:
                respuesta = generarReporte5CUS137(peticion.getNombreEntidadLocalidad(),
                        peticion.getNombrePlanDesarrollo(),
                        setNombreTipoProceso(peticion.getMomento()),
                        peticion.getVigencia().toString(),
                        peticion.getCodigoProyectoInversion().toString(),
                        peticion.getNombreProyectoInversion(),
                        peticion.getIdProyInversion(),
                        peticion.getCodigoEntidad());
                break;
            default:
                break;
        }

        return respuesta;
    }

    /**
     * servicio Para Generacion De Reportes Indicadores
     *
     * @param peticion objeto de tipo PaInconsistenciaDTO que contiene la
     *                 informacion para filtrar la consulta
     * @return objeto de tipo RespuestaReporteDTO que contiene el reporte filtrado
     * @throws JRException    excepción de consumo de jasperserver
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws SQLException   excepción al intentar realizar consultas en base de
     *                        datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    private RespuestaReporteDTO servicioParaGeneracionDeReportesIndicadores(PaInconsistenciaDTO peticion)
            throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_PCODIGO_ENTIDAD, peticion.getCodigoEntidad());
        if (peticion.getIdPlanAperturaAnterior() != null && peticion.getIdPlanAperturaAnterior() != 0L) {
            parametros.put(CONST_PLAN_APERTURA_ANT, peticion.getIdPlanAperturaAnterior());
        }
        switch (peticion.getDescripcion()) {
            // Reportes CUS 045
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_IADIDPQMHSPPLE:
                parametros.put(CONST_PVIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PCODIGO_ENTIDAD, peticion.getCodigoEntidad());
                if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
                    PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
                    parametros.put(CONST_ID_PD, pdl.getIdPlanDesarrollo().toString());
                } else {
                    parametros.put(CONST_ID_PD, peticion.getIdPlanDesarrollo().toString());
                }
                respuesta = generarReporteCUS045(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 1, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_ADINCCETDA:
                parametros.put(CONST_PVIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PCODIGO_ENTIDAD, peticion.getCodigoEntidad());
                if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
                    PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
                    parametros.put(CONST_ID_PD, pdl.getIdPlanDesarrollo().toString());
                } else {
                    parametros.put(CONST_ID_PD, peticion.getIdPlanDesarrollo().toString());
                }
                respuesta = generarReporteCUS045(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 2, parametros);
                break;
            default:
                break;

        }

        return respuesta;
    }

    /**
     * Servicio Para Generacion De Reportes Cronograma De Tareas
     *
     * @param peticion objeto de tipo PaInconsistenciaDTO que contiene la
     *                 informacion para filtrar la consulta
     * @return objeto de tipo RespuestaReporteDTO que contiene el reporte filtrado
     * @throws JRException    excepción de consumo de jasperserver
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws SQLException   excepción al intentar realizar consultas en base de
     *                        datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    private RespuestaReporteDTO servicioParaGeneracionDeReportesCronogramaDeTareas(PaInconsistenciaDTO peticion)
            throws JRException, IOException, SQLException, SpddExceptions {

        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_PCODIGO_ENTIDAD, peticion.getCodigoEntidad());
        if (peticion.getIdPlanAperturaAnterior() != null && peticion.getIdPlanAperturaAnterior() != 0L) {
            parametros.put(CONST_PLAN_APERTURA_ANT, peticion.getIdPlanAperturaAnterior());
        }
        switch (peticion.getDescripcion()) {
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_1_CUS046:
                parametros.put(CONST_VIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PCODIGO_ENTIDAD, peticion.getCodigoEntidad());
                parametros.put(CONST_PID_PROYECTO, peticion.getIdProyInversion().toString());
                if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
                    PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
                    parametros.put(CONST_ID_PD, pdl.getIdPlanDesarrollo().toString());
                } else {
                    parametros.put(CONST_ID_PD, peticion.getIdPlanDesarrollo().toString());
                }
                respuesta = generarReporteCUS046(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 1, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_2_CUS046:
                parametros.put(CONST_PLAN_DESARROLLO, peticion.getNombrePlanDesarrollo());
                parametros.put(CONST_ENTIDAD_LOCALIDAD, peticion.getNombreEntidadLocalidad());
                parametros.put(CONST_VIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_VERSION, setNombreTipoProceso(peticion.getMomento()));
                parametros.put(CONST_CODIGO_PROY, peticion.getCodigoProyectoInversion().toString());
                parametros.put(CONST_NOMBRE_PROY, peticion.getNombreProyectoInversion());
                parametros.put(CONST_ID_PROY, peticion.getIdProyInversion().toString());
                if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
                    PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
                    parametros.put(CONST_ID_PD, pdl.getIdPlanDesarrollo().toString());
                } else {
                    parametros.put(CONST_ID_PD, peticion.getIdPlanDesarrollo().toString());
                }
                parametros.put(CONST_CONSECUTIVO_INCS, peticion.getConsecutivo().toString());
                respuesta = generarReporteCUS046(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 2, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_3_CUS046:
                parametros.put(CONST_PLAN_DESARROLLO, peticion.getNombrePlanDesarrollo());
                parametros.put(CONST_ENTIDAD_LOCALIDAD, peticion.getNombreEntidadLocalidad());
                parametros.put(CONST_VIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_PVIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_VERSION, setNombreTipoProceso(peticion.getMomento()));
                parametros.put(CONST_CODIGO_PROY, peticion.getCodigoProyectoInversion().toString());
                parametros.put(CONST_NOMBRE_PROY, peticion.getNombreProyectoInversion());
                if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
                    PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
                    parametros.put(CONST_ID_PD, pdl.getIdPlanDesarrollo().toString());
                } else {
                    parametros.put(CONST_ID_PD, peticion.getIdPlanDesarrollo().toString());
                }
                parametros.put(CONST_ID_PROY, peticion.getIdProyInversion().toString());
                parametros.put(CONST_CONSECUTIVO_INCS, peticion.getConsecutivo().toString());
                respuesta = generarReporteCUS046(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 3, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_4_CUS046:
                parametros.put(CONST_PLAN_DESARROLLO, peticion.getNombrePlanDesarrollo());
                parametros.put(CONST_ENTIDAD_LOCALIDAD, peticion.getNombreEntidadLocalidad());
                parametros.put(CONST_VIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_VERSION, setNombreTipoProceso(peticion.getMomento()));
                parametros.put(CONST_CODIGO_PROY, peticion.getCodigoProyectoInversion().toString());
                parametros.put(CONST_NOMBRE_PROY, peticion.getNombreProyectoInversion());
                if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
                    PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
                    parametros.put(CONST_ID_PD, pdl.getIdPlanDesarrollo().toString());
                } else {
                    parametros.put(CONST_ID_PD, peticion.getIdPlanDesarrollo().toString());
                }
                parametros.put(CONST_ID_PROY, peticion.getIdProyInversion().toString());
                parametros.put(CONST_CONSECUTIVO_INCS, peticion.getConsecutivo().toString());
                respuesta = generarReporteCUS046(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 4, parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_6_CUS046:
                parametros.put(CONST_PLAN_DESARROLLO, peticion.getNombrePlanDesarrollo());
                parametros.put(CONST_ENTIDAD_LOCALIDAD, peticion.getNombreEntidadLocalidad());
                parametros.put(CONST_VIGENCIA, peticion.getVigencia().toString());
                parametros.put(CONST_VERSION, setNombreTipoProceso(peticion.getMomento()));
                parametros.put(CONST_CODIGO_PROY, peticion.getCodigoProyectoInversion().toString());
                parametros.put(CONST_NOMBRE_PROY, peticion.getNombreProyectoInversion());
                if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
                    PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
                    parametros.put(CONST_ID_PD, pdl.getIdPlanDesarrollo().toString());
                } else {
                    parametros.put(CONST_ID_PD, peticion.getIdPlanDesarrollo().toString());
                }
                parametros.put(CONST_ID_PROY, peticion.getIdProyInversion().toString());
                parametros.put(CONST_CONSECUTIVO_INCS, peticion.getConsecutivo().toString());
                respuesta = generarReporteCUS046(peticion.getVigencia().toString(),
                        peticion.getNombreProyectoInversion(), peticion.getIdProyInversion(), 6, parametros);
                break;
            default:
                break;

        }

        return respuesta;
    }

    /**
     * Método que obtiene el reporte correspondiente a POAI
     *
     * @param peticion datos de la inconsistencia
     * @return reporte o excepción
     * @throws JRException    excepción de consumo de jasperserver
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws SQLException   excepción al intentar realizar consultas en base de
     *                        datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    private RespuestaReporteDTO servicioParaGeneracionDeReportesPOAI(PaInconsistenciaDTO peticion)
            throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        HashMap<String, Object> datosReporte = new HashMap<>();
        List<String> listaCodigosEntidad = new ArrayList<>();
        String[] codigosEntidad = peticion.getCodigoEntidad().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
        for (String codigoEntidad : codigosEntidad) {
            if (StringUtils.isNotEmpty(codigoEntidad)) {
                listaCodigosEntidad.add(codigoEntidad);
            }
        }

        PddDTO pdd;

        if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
            PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
            pdd = sessionFacadeAFS.consultarPddPorId(pdl.getIdPlanDesarrollo());
        } else {
            pdd = sessionFacadeAFS.consultarPddPorId(peticion.getIdPlanDesarrollo());
        }

        datosReporte.put(CONST_PCODIGO_ENTIDAD, listaCodigosEntidad);
        datosReporte.put(CONST_PLOGO_ALCALDIA, ReportsComponent.class.getClassLoader()
                .getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());
        datosReporte.put(CONST_ID_PROY_INVERSION, peticion.getIdProyInversion());
        datosReporte.put(CONST_ID_PLAN_DE_DESARROLLO, pdd.getIdPlanDesarrollo());
        datosReporte.put(CONST_PLAN_DESARROLLO, pdd.getNombrePlan());
        datosReporte.put(CONST_VIGENCIA, peticion.getVigencia().toString());

        switch (peticion.getDescripcion()) {

            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_1_CUS082:
                respuesta = generarReporte1CUS82(pdd.getNombrePlan(), peticion.getVigencia().toString(),
                        listaCodigosEntidad, peticion.getIdProyInversion(), pdd.getIdPlanDesarrollo());
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_2_CUS082:
                respuesta = generarReporteDosCus82(datosReporte);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_3_CUS082:
                respuesta = generarReporte3Cus82(datosReporte);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_4_CUS082:
                respuesta = generarReporteCuatroCus82(datosReporte);
                break;
            default:
                break;

        }

        return respuesta;
    }

    /**
     * Método que obtiene el reporte correspondiente a sEGUIMIENTO
     *
     * @param peticion datos de la inconsistencia
     * @return reporte o excepción
     * @throws JRException    excepción de consumo de jasperserver
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws SQLException   excepción al intentar realizar consultas en base de
     *                        datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    private RespuestaReporteDTO servicioParaGeneracionDeReportesSeguimiento(PaInconsistenciaDTO peticion)
            throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        HashMap<String, Object> parametros = new HashMap<>();
        PddDTO pdd;
        if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
            PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
            pdd = sessionFacadeAFS.consultarPddPorId(pdl.getIdPlanDesarrollo());
        } else {
            pdd = sessionFacadeAFS.consultarPddPorId(peticion.getIdPlanDesarrollo());
        }
        parametros.put(CONST_PLOGO_ALCALDIA, ReportsComponent.class.getClassLoader()
                .getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());
        parametros.put(CONST_ENTIDAD_LOCALIDAD, peticion.getNombreEntidadLocalidad());
        parametros.put(CONST_PLAN_DESARROLLO, pdd.getNombrePlan());
        parametros.put(CONST_VERSION, "Seguimiento");
        parametros.put(CONST_VIGENCIA, peticion.getVigencia());
        if (peticion.getIdProyInversion() != 0) {
            parametros.put(CONST_ID_PROY_INVERSION, peticion.getIdProyInversion());
        }
        if (peticion.getIdPlanAperturaAnterior() != null && peticion.getIdPlanAperturaAnterior() != 0L) {
            parametros.put(CONST_PLAN_APERTURA_ANT, peticion.getIdPlanAperturaAnterior());
        }
        parametros.put(CONST_PCODIGO_ENTIDAD, peticion.getCodigoEntidad());
        parametros.put(CONST_ID_PLAN_DE_DESARROLLO, pdd.getIdPlanDesarrollo());

        ReglaNegocioLsDTO planAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(peticion.getTipoPlanAccion());

        switch (peticion.getDescripcion().trim()) {
            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_1_CUS136:
                respuesta = generarReporteSeg1CUS136(parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_2_CUS136:
                respuesta = generarReporteSeg2CUS136(parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_3_CUS136:
                respuesta = generarReporteSeg3CUS136(parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_4_CUS136:
                respuesta = generarReporteSeg4CUS136(parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_5_CUS136:
                respuesta = generarReporteSeg5CUS136(parametros);
                break;
            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_6_CUS136:
                respuesta = generarReporteSeg6CUS136(parametros);
                break;

            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_7_CUS136:
                respuesta = generarReporteSeg7CUS136(parametros);
                break;

            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_8_CUS136:
                respuesta = generarReporteSeg8CUS136(parametros);
                break;

            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_9_CUS136:
                respuesta = generarReporteSeg9CUS136(parametros);
                break;

            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_10_CUS136:
                respuesta = generarReporteSeg10CUS136(parametros);
                break;

            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_1_CUS137:
                respuesta = generarReporteSeg1CUS137(parametros);
                break;

            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_2_CUS137:
                respuesta = generarReporteSeg2CUS137(parametros);
                break;

            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_3_CUS137:
                respuesta = generarReporteSeg3CUS137(parametros);
                break;

            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_4_CUS137:
                respuesta = generarReporteSeg4CUS137(parametros);
                break;

            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_1_CUS138:
                respuesta = generarReporteSeg1CUS138(parametros,
                        obtenerPlanificacionValida(peticion.getCodigoEntidad(), pdd.getIdPlanDesarrollo()),
                        peticion.getEsPdl() != null && peticion.getEsPdl());
                break;

            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_2_CUS138:
                respuesta = generarReporteSeg2CUS138(parametros);
                break;

            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_3_CUS138:
                respuesta = generarReporteSeg3CUS138(parametros);
                break;

            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_4_CUS138:
                respuesta = generarReporteSeg4CUS138(parametros);
                break;

            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_1_CUS139:
                parametros.put("TIPO_PLAN", planAccion.getValor());
                respuesta = generarReporteSeg1CUS139(parametros);
                break;

            case NHSPDDConstantes.INCONSISTENCIAS_PA_SEG_REPORTE_2_CUS139:
                parametros.put("TIPO_PLAN", planAccion.getValor());
                parametros.put("ID_PLANIFICACION",
                        obtenerPlanificacionValida(peticion.getCodigoEntidad(), pdd.getIdPlanDesarrollo()));
                respuesta = generarReporteSeg2CUS139(parametros);
                break;
            default:
                break;

        }

        return respuesta;
    }

    /**
     * Metodo que permite obtener Planificacion Valida
     *
     * @param codigoEntidad    String que contiene el codigo de Entidad para filtrar
     *                         la consulta
     * @param idPlanDesarrollo Long que contiene el id del Plan de Desarrollo para
     *                         filtrar la consulta
     * @return Long que contiene la planificacion valida
     * @throws SpddExceptions excepcion general de Segplan
     */
    private Long obtenerPlanificacionValida(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions {
        PaAfsPlanificacionDTO paAfsPlanificacionDTO = new PaAfsPlanificacionDTO();
        ReglaNegocioLsDTO tipoPlanAccion = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
        paAfsPlanificacionDTO.setIdLsProceso(tipoPlanAccion.getValor());
        paAfsPlanificacionDTO.setIdPlanDesarrollo(idPlanDesarrollo);
        if (codigoEntidad != null) {
            GenericoDTO genericoDTO = sessionFacadePA.consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
            if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
                for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                    PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                    boolean entidadEncontrada = false;
                    PaAfsPlanValidacionDTO paAfsPlanValidacionDTO = sessionFacadePA
                            .obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(
                                    planificacionDTO.getIdPlanificacion(), codigoEntidad);
                    if (paAfsPlanValidacionDTO.getIdPlanificacion() != null) {
                        entidadEncontrada = true;
                    }
                    if (entidadEncontrada) {
                        ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                        DateTimeFormatter formatter = DateTimeFormatter
                                .ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);

                        ZonedDateTime fechaInicio = null;
                        ZonedDateTime fechaFin = null;

                        // validacion de acuerdo al usuario
                        fechaInicio = ZonedDateTime.parse(
                                planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(),
                                formatter.withZone(zonaHoraria));
                        if (planificacionDTO.getFechaFinN2() != null && planificacionDTO.getHoraFinN2() != null) {
                            fechaFin = ZonedDateTime.parse(
                                    planificacionDTO.getFechaFinN2() + " " + planificacionDTO.getHoraFinN2(),
                                    formatter.withZone(zonaHoraria));
                        } else {
                            fechaFin = ZonedDateTime.parse(
                                    planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(),
                                    formatter.withZone(zonaHoraria));
                        }
                        ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);

                        if (fechaInicio.isBefore(zonedDateTime) && fechaFin.isAfter(zonedDateTime)) {
                            return planificacionDTO.getIdPlanificacion();
                        }
                    }
                }
            }
        }
        return 0L;
    }

    /**
     * Metodo que permite setear el nombre de un tipo de proceso
     *
     * @param tipoProceso Long que contiene el tipo de proceso
     * @return String que contiene el tipo de proceso seteado
     * @throws SpddExceptions excepcion general de Segplan
     */
    private String setNombreTipoProceso(Long tipoProceso) throws SpddExceptions {
        String resultado = "";
        if (tipoProceso.equals(0L)) {
            ReglaNegocioLsDTO reglaNegocioTipoProgramacion = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
            resultado = reglaNegocioTipoProgramacion.getResultado();
        } else if (tipoProceso.equals(1L)) {
            ReglaNegocioLsDTO reglaNegocioTipoReprogramacion = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION);
            resultado = reglaNegocioTipoReprogramacion.getResultado();
        } else if (tipoProceso.equals(2L)) {
            ReglaNegocioLsDTO reglaNegocioTipoActualizacion = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION);
            resultado = reglaNegocioTipoActualizacion.getResultado();
        } else if (tipoProceso.equals(3L)) {
            ReglaNegocioLsDTO reglaNegocioTipoSeguimiento = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
            resultado = reglaNegocioTipoSeguimiento.getResultado();
        }

        return resultado;
    }

    @Override
    public RespuestaReporteDTO generarReporteActividadesSinUbicacion(String codigoProyecto, String nombreProyecto,
                                                                     String entidadLocalidad, String planDesarrollo, String version, String vigencia, Long idProyecto)
            throws JRException, IOException, SQLException {

        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_ACTIVIDADES_PROYECTO_SIN_UBICACION;
        String nombreReporte = "Actividades del Proyecto sin Ubicaci\u00F3n de la Inversi\u00F3n";
        HashMap<String, Object> parametros = new HashMap<>();

        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReportePoliticasSinProgramacionEnPA(String codigoProyecto, String nombreProyecto,
                                                                          String entidadLocalidad, String planDesarrollo, String version, String vigencia, Long idProyecto)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_POLITICAS_SIN_PROGRAMACION;
        String nombreReporte = "Proyecto de Inversión con pol\u00EDticas p\u00FAblicas asociadas en Banco de proyectos sin programaci\u00F3n en Plan de Acci\u00F3n asociaci\u00F3n";
        HashMap<String, Object> parametros = new HashMap<>();

        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteActividadesConPonderacionMenorA100(String codigoProyecto,
                                                                                String nombreProyecto,
                                                                                String entidadLocalidad, String planDesarrollo, String version, String vigencia, Long idProyecto)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_ACTIVIDADES_PONDERACION_MENOR_A_100;
        String nombreReporte = "Proyectos con ponderaci\u00F3n de actividades cuya sumatoria es inferior al 100%";
        HashMap<String, Object> parametros = new HashMap<>();

        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte24CUS044(String codigoProyecto, String nombreProyecto,
                                                      String entidadLocalidad, String planDesarrollo, String version, String vigencia, Long idProyecto,
                                                      String codigoEntidad)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS044_REPORTE_24;
        String nombreReporte = "Proyecto de Inversión con grupos/situaciones/condiciones/sectores definidos en Banco de Proyectos sin Programación en Plan de Acción";
        HashMap<String, Object> parametros = new HashMap<>();

        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_PCODIGO_ENTIDAD, codigoEntidad);
        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteProyectosConPonderacionMenorA100(String entidadLocalidad,
                                                                              String planDesarrollo,
                                                                              String version, String vigencia, Long idPD, String codigoEntidad)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_PROYECTOS_PONDERACION_MENOR_A_100;
        String nombreReporte = "Proyectos cuya sumatoria de ponderaciones es inferior al 100%";
        HashMap<String, Object> parametros = new HashMap<>();

        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PD, idPD);
        parametros.put(CONST_CODIGO_ENTIDAD, codigoEntidad);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte1CUS046(String entidadLocalidad, String planDesarrollo,
                                                     String version, String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                                     String consecutivoInconsistencia)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS046_REPORTE_1;
        String nombreReporte = "Proyectos con tareas de ultimo nivel de desagregación sin ponderación";
        HashMap<String, Object> parametros = new HashMap<>();

        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_CONSECUTIVO_INCS, consecutivoInconsistencia);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte2CUS046(String entidadLocalidad, String planDesarrollo,
                                                     String version, String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                                     String consecutivoInconsistencia)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS046_REPORTE_2;
        String nombreReporte = "Proyectos con descripcion de tareas “No desagregados” cuya ponderación vertical de todas las tareas es diferente al 100%";

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_CONSECUTIVO_INCS, consecutivoInconsistencia);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte3CUS046(String entidadLocalidad, String planDesarrollo,
                                                     String version, String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                                     String consecutivoInconsistencia)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS046_REPORTE_3;
        String nombreReporte = "Proyectos con descripcion de tareas “No desagregados” que no han sido programados en la opcion “periodicidad” en la vigencia del plan";

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_CONSECUTIVO_INCS, consecutivoInconsistencia);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte4CUS046(String entidadLocalidad, String planDesarrollo,
                                                     String version, String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                                     String consecutivoInconsistencia)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS046_REPORTE_4;
        String nombreReporte = "Proyectos con descripcion de tareas “No desagregados”  y que en la opcion “periodiciodad”  tienen sumatoria diferente al 100%";

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_CONSECUTIVO_INCS, consecutivoInconsistencia);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte6CUS046(String entidadLocalidad, String planDesarrollo,
                                                     String version, String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                                     String consecutivoInconsistencia)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS046_REPORTE_6;
        String nombreReporte = "Actividades del proyecto de inversión que no tienen tarea del cronograma asociada";

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_CONSECUTIVO_INCS, consecutivoInconsistencia);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteCUS044(String vigencia, String nombreProyecto, Long idProyecto,
                                                    Integer numeroReporte, HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = getRutaProyecto(numeroReporte);
        String nombreReporte = CONST_PROYECTO_RECURSOS;
        spddLogger.mensajeLogger("--REPORTE CUS044 --" + numeroReporte, NHSPDDConstantes.SEVERIDAD_INFO,
                PAReporteService.class);
        parametros.put(CONST_PLOGO_ALCALDIA, ReportsComponent.class.getClassLoader()
                .getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteCUS045(String vigencia, String nombreProyecto, Long idProyecto,
                                                    Integer numeroReporte, HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = getRutaProyecto45(numeroReporte);
        String nombreReporte = CONST_PROYECTO_RECURSOS;
        spddLogger.mensajeLogger("--REPORTE CUS045 --" + numeroReporte, NHSPDDConstantes.SEVERIDAD_INFO,
                PAReporteService.class);
        parametros.put(CONST_PLOGO_ALCALDIA, ReportsComponent.class.getClassLoader()
                .getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    /**
     * Funcion utilizada para mediante de un switch case solicitar el tipo de
     * reporte necesario
     *
     * @param numeroReporte Integer que contiene el numero del reporte
     * @return String que contiene la respuesta esperada
     */
    private String getRutaProyecto45(Integer numeroReporte) {
        String respuesta = "";
        switch (numeroReporte) {
            case 1:
                respuesta = "/ReportsPA/ReportesCUS45/ReporteProgramacionInversion1_files/main_jrxml";
                break;
            case 2:
                respuesta = "/ReportsPA/ReportesCUS45/ReporteProgramacionInversion2_files/main_jrxml";
                break;
            default:
                break;

        }
        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteCUS046(String vigencia, String nombreProyecto, Long idProyecto,
                                                    Integer numeroReporte, HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = getRutaProyecto46(numeroReporte);
        String nombreReporte = CONST_PROYECTO_RECURSOS;
        spddLogger.mensajeLogger("--REPORTE CUS046--" + numeroReporte, NHSPDDConstantes.SEVERIDAD_INFO,
                PAReporteService.class);
        parametros.put(CONST_PLOGO_ALCALDIA, ReportsComponent.class.getClassLoader()
                .getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    /**
     * Funcion utilizada para mediante de un switch case solicitar el tipo de
     * reporte necesario
     *
     * @param numeroReporte Integer que contiene le numero del reporte
     * @return String que contiene la ruta del reporte esperada
     */
    private String getRutaProyecto46(Integer numeroReporte) {
        String respuesta = "";
        switch (numeroReporte) {
            case 1:
                respuesta = "/ReportsPA/ReportesCUS46/ReporteCronogramaInversion1_files/main_jrxml";
                break;
            case 2:
                respuesta = "/ReportsPA/ReportesCUS46/ReporteCronogramaInversion2_files/main_jrxml";
                break;
            case 3:
                respuesta = "/ReportsPA/ReportesCUS46/ReporteCronogramaInversion3_files/main_jrxml";
                break;
            case 4:
                respuesta = "/ReportsPA/ReportesCUS46/ReporteCronogramaInversion4_files/main_jrxml";
                break;
            case 6:
                respuesta = "/ReportsPA/ReportesCUS46/ReporteCronogramaInversion6_files/main_jrxml";
                break;
            default:
                break;

        }
        return respuesta;
    }

    /**
     * Funcion utilizada para mediante de un switch case solicitar el tipo de
     * reporte necesario
     *
     * @param numeroReporte Integer que contiene el numero del reporte
     * @return String que contien la ruta del reporte
     */
    private String getRutaProyecto(Integer numeroReporte) {
        String respuesta = "";
        switch (numeroReporte) {
            case 1:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion1_files/main_jrxml";
                break;
            case 3:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion3_files/main_jrxml";
                break;
            case 4:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion4_files/main_jrxml";
                break;
            case 8:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion8_files/main_jrxml";
                break;
            case 9:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion9_files/main_jrxml";
                break;
            case 10:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion10_files/main_jrxml";
                break;
            case 11:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion11_files/main_jrxml";
                break;
            case 12:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion12_files/main_jrxml";
                break;
            case 13:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion13_files/main_jrxml";
                break;
            case 14:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion14_files/main_jrxml";
                break;
            case 15:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion15_files/main_jrxml";
                break;
            case 16:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion16_files/main_jrxml";
                break;
            case 17:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion17_files/main_jrxml";
                break;
            case 18:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion18_files/main_jrxml";
                break;
            case 22:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion22_files/main_jrxml";
                break;
            case 23:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion23_files/main_jrxml";
                break;
            case 24:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion24_files/main_jrxml";
                break;
            case 25:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion25_files/main_jrxml";
                break;
            case 27:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion27_files/main_jrxml";
                break;
            case 28:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion28_files/main_jrxml";
                break;
            case 29:
                respuesta = "/ReportsPA/ReportesCUS44/ReporteInversion29_files/main_jrxml";
                break;
            default:
                break;
        }
        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte1CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                                     String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                                     String consecutivoInconsistencia, String codigoEntidad) throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_1;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_1;

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_PCODIGO_ENTIDAD, codigoEntidad);
        parametros.put(CONST_CONSECUTIVO_INCS, consecutivoInconsistencia);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte2CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                                     String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                                     String consecutivoInconsistencia, String codigoEntidad) throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_2;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_2;

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_PCODIGO_ENTIDAD, codigoEntidad);
        parametros.put(CONST_CONSECUTIVO_INCS, consecutivoInconsistencia);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte3CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                                     String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                                     String consecutivoInconsistencia, String codigoEntidad) throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_3;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_3;

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_PCODIGO_ENTIDAD, codigoEntidad);
        parametros.put(CONST_CONSECUTIVO_INCS, consecutivoInconsistencia);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte4CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                                     String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                                     String consecutivoInconsistencia, String codigoEntidad) throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_4;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_4;

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_PCODIGO_ENTIDAD, codigoEntidad);
        parametros.put(CONST_CONSECUTIVO_INCS, consecutivoInconsistencia);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte5CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                                     String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_5;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_5;

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_PCODIGO_ENTIDAD, codigoEntidad);
        parametros.put(CONST_ID_PROY, idProyecto);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte6CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                                     String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_6;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_6;

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_PCODIGO_ENTIDAD, codigoEntidad);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte7CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                                     String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_7;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_7;

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_PCODIGO_ENTIDAD, codigoEntidad);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte8CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                                     String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_8;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_8;

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_PCODIGO_ENTIDAD, codigoEntidad);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte9CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                                     String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_9;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_9;

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_PCODIGO_ENTIDAD, codigoEntidad);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte1CUS82(
            String planDesarrollo, String vigencia, List<String> codigoEntidad, Long idProyInversion,
            Long idPlanDesarrollo)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS082_REPORTE_1;
        String nombreReporte = NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_1_CUS082;

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_PLOGO_ALCALDIA, ReportsComponent.class.getClassLoader()
                .getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_PCODIGO_ENTIDAD, codigoEntidad);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY_INVERSION, idProyInversion);
        parametros.put(CONST_ID_PLAN_DE_DESARROLLO, idPlanDesarrollo);

        List<String> subreporte = new ArrayList<>();
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS082_REPORTE_1_SUBREPORT1);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    /**
     * Metodo que permite generar Reporte Grupo Etario Sin Programacion
     *
     * @param parametros HashMap que contiene la informacion necesaria para generar
     *                   el reporte
     * @return objeto de tipo RespuestaReporteDTO que contiene la informacion del
     * reporte filtrado
     * @throws JRException  excepción de consumo de jasperserver
     * @throws IOException  excepción al intentar leer o escribir en un archivo
     * @throws SQLException excepción al intentar realizar consultas en base de
     *                      datos
     */
    public RespuestaReporteDTO generarReporteGrupoEtarioSinProgramacion(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_GRUPO_ETARIO_SIN_PROGRAMACION;
        String nombreReporte = "Proyecto de Inversión con grupo etario definido";
        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte1CUS137(String entidadLocalidad, String planDesarrollo, String version,
                                                     String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_1;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_1;

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_PCODIGO_ENTIDAD, codigoEntidad);
        parametros.put(CONST_ID_PROY, idProyecto);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteProyectoRecursosSinProgramar(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_PROYECTO_RECURSOS_SIN_PROGRAMAR;
        String nombreReporte = "Proyecto con recursos, sin programar en plan de acción";
        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte2CUS137(String entidadLocalidad, String planDesarrollo, String version,
                                                     String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_2;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_2;

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_PCODIGO_ENTIDAD, codigoEntidad);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteAtividadesVigentesSinProgramacion(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_ATIVIDADES_VIGENTES_SIN_PROGRAMACION;
        String nombreReporte = NHSPDDConstantes.CORE_CONTROLER_PETICION_ACTIVIDADES_VIGENTES_BP;
        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);
        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO getPaAllSelectPdd() throws SpddExceptions {
        return sessionFacadePA.getPaAllSelectPdd();
    }

    @Override
    public PaAfsPlanificacionDTO obtenerPlanificacionPorId(Long idPlanificacion) throws SpddExceptions {
        return sessionFacadePA.consultarTodosPlanificacionPorIdPlanificacion(idPlanificacion);
    }

    @Override
    public PaAfsPlanAperturaDTO obtenerFechaCorteReporteApertura(Long idPlanificacion) throws SpddExceptions {
        return sessionFacadePA.obtenerPaAfsPlanAperturaPorId(idPlanificacion);
    }

    @Override
    public PaAfsPlanValidacionDTO obtenerFechaCorteReporteValidacion(Long idPlanificacion) throws SpddExceptions {
        return sessionFacadePA.obtenerPaAfsPlanValidacionPorId(idPlanificacion);
    }

    @Override
    public GenericoDTO getPaSelectVersion() throws SpddExceptions {
        return sessionFacadePA.getPaSelectVersion();
    }

    @Override
    public GenericoDTO getPaSelectEntidad(Long idArgumento, Long idPlanificacion) throws SpddExceptions {
        ParametroGeneralDTO parametroEntidadSDP = sessionFacadeAFS
                .consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP);
        GenericoDTO respuesta = sessionFacadePA.getPaSelectEntidad(idArgumento, idPlanificacion);
        ReglaNegocioLsDTO reglaNegocioPlanificacionSeguimiento = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
        if (idArgumento.equals(reglaNegocioPlanificacionSeguimiento.getValor())) {
            List<PaAfsPlanValidacionDTO> planValidacionLista = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                    typeReferenceListPaAfsPlanValidacionDTO);
            for (PaAfsPlanValidacionDTO planValidacionDTO : planValidacionLista) {
                String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                entidad.agregarToken(token.substring(6));

                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API
                                + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                + planValidacionDTO.getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });

                if (!entidades.getObjetos().isEmpty()) {
                    if (parametroEntidadSDP.getArgumento().equals(entidades.getObjetos().get(0).getCodigoDistrital())) {
                        planValidacionDTO.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                    } else {
                        planValidacionDTO.setNombreEntidad(entidades.getObjetos().get(0).getCodigoEntidad());
                    }

                }
            }
            respuesta.setLstObjectsDTO(new ArrayList<>(planValidacionLista));
        } else {
            List<PaAfsPlanAperturaDTO> planAperturaDTOList = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                    typeReferenceListPaAfsPlanAperturaDTO);
            for (PaAfsPlanAperturaDTO paAfsPlanAperturaDTO : planAperturaDTOList) {
                String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                entidad.agregarToken(token.substring(6));

                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API
                                + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                + paAfsPlanAperturaDTO.getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });

                if (!entidades.getObjetos().isEmpty()) {
                    if (parametroEntidadSDP.getArgumento().equals(entidades.getObjetos().get(0).getCodigoDistrital())) {
                        paAfsPlanAperturaDTO.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                    } else {
                        paAfsPlanAperturaDTO.setNombreEntidad(entidades.getObjetos().get(0).getCodigoEntidad());
                    }
                }
            }
            respuesta.setLstObjectsDTO(new ArrayList<>(planAperturaDTOList));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO getPaSelectEntidadUltimaVersion(Long idArgumento) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        ParametroGeneralDTO parametroEntidadSDP = sessionFacadeAFS
                .consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP);
        if (idArgumento == -1L) {
            respuesta = sessionFacadeAFS.listarTodasLasEntidadesDesc();
            List<EntidadDTO> listaEntidades = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                    typeReferenceListEntidadDTO);
            String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
            entidad.agregarToken(token.substring(6));
            for (EntidadDTO entidadDTO : listaEntidades) {
                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API
                                + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                + entidadDTO.getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });
                if (!entidades.getObjetos().isEmpty()) {
                    if (parametroEntidadSDP.getArgumento().equals(entidades.getObjetos().get(0).getCodigoDistrital())) {
                        entidadDTO.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                    } else {
                        entidadDTO.setNombreEntidad(entidades.getObjetos().get(0).getCodigoEntidad());
                    }
                }

            }
            respuesta.setLstObjectsDTO(new ArrayList<>(listaEntidades));
        }
        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg1CUS138(HashMap<String, Object> parametros, Long idPlanificacion,
                                                        boolean esPdl) throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = "";
        if (esPdl) {
            rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_1_ALCALDIA;
        } else {
            rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_1;
        }
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_1;

        List<String> subreporte = new ArrayList<>();

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO servicioGeneralReportesPoaiSubReportes(HashMap<String, Object> parametros,
                                                                      String rutaPlantilla, String nombreReporte, List<String> subreporte, boolean async)
            throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();

        parametros.put(CONST_PLOGO_ALCALDIA, ReportsComponent.class.getClassLoader()
                .getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());
        parametros.put("LOGO_CHECK_TRUE", ReportsComponent.class.getClassLoader()
                .getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO_CHECK_TRUE).toString());
        parametros.put("LOGO_CHECK_FALSE", ReportsComponent.class.getClassLoader()
                .getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO_CHECK_FALSE).toString());

        if (async) {
            String usuarioDestinatario = parametros.get(NHSPDDConstantes.PARAM_BACKGROUND_REPORT_USER).toString();
            String filtrosUtilizados = parametros.get(NHSPDDConstantes.PARAM_BACKGROUND_FILTERS).toString();
            boolean esAdmin = (boolean) parametros.get(NHSPDDConstantes.PARAM_BACKGROUND_REPORT_IS_ADMIN);
            if (esAdmin) {
                usuarioDestinatario = null;
            }
            boolean existeSolicitudEnProceso = sessionFacadePA.existeSolicitudEnProcesoReporteBackground(usuarioDestinatario, filtrosUtilizados);
            if (existeSolicitudEnProceso) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMensajeRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REPORTE_BACKGROUND_EN_PROCESO,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                return respuesta;
            }
            // Guarda la solicitud realizada para reporte en segundo plano
            ReportesBackgroundDTO reporteSolicitud = sessionFacadePA.guardarSolicitudReporteBackground(
                    usuarioDestinatario, filtrosUtilizados);
            CompletableFuture<RespuestaReporteDTO> futureResponse = reportsComponent
                    .createPdfReportBytesV2WithSubreportsAsync(parametros, rutaPlantilla, nombreReporte, true, subreporte);

            // Genera buzon de notificacion cuando se genera el reporte
            final String finalUsuarioDestinatario = usuarioDestinatario;
            futureResponse.whenComplete((resultado, ex) -> {
                if (ex == null) {
                    if (resultado.getReporteEnBytes() != null) {
                        postGeneracionReporteBackground(
                                parametros, finalUsuarioDestinatario, reporteSolicitud, resultado);
                    } else {
                        postGeneracionReporteBackgroundSinBytes(
                                finalUsuarioDestinatario, reporteSolicitud, resultado);
                    }
                } else {
                    resultado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                    resultado.setMensajeRespuesta("Error en la ejecución asíncrona: " + ex.getMessage());
                }
            });
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_BACKGROUND,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        } else {
            respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                    true, subreporte);
            if (respuesta.getReporteEnBytes() == null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMensajeRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            }
        }
        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg2CUS138(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_2;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_2;

        List<String> subreporte = new ArrayList<>();

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg3CUS138(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_3;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_3;

        List<String> subreporte = new ArrayList<>();

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg4CUS138(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_4;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_4;

        List<String> subreporte = new ArrayList<>();
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_4_SUBREPORT1);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg1CUS139(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0139_REPORTE_1;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0139_REPORTE_1;

        List<String> subreporte = new ArrayList<>();
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0139_REPORTE_1_SUBREPORT2);
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0139_REPORTE_1_SUBREPORT1);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg2CUS139(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0139_REPORTE_2;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0139_REPORTE_2;

        List<String> subreporte = new ArrayList<>();
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0139_REPORTE_2_SUBREPORT3);
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0139_REPORTE_2_SUBREPORT4);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteConsolidadoAbrirCerrar(PaAfsPlanAperturaDTO peticion)
            throws SpddExceptions, JRException, SQLException, IOException {
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_CONSOLIDADO_ESTADO_APERTURA_CIERRE;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_CONSOLIDADO_ESTADO_APERTURA_CIERRE;

        String tipoUsuario = request.getHeader(NHSPDDConstantes.USUARIO_SESSION);

        PaAfsPlanAperturaDTO apertura = sessionFacadePA.obtenerPaAfsPlanAperturaPorId(peticion.getIdApertura());

        String fechaReporte;
        HashMap<String, Object> parametros = new HashMap<>();

        if (tipoUsuario.equals("local")) {
            parametros.put("PDD", peticion.getIdPlanDesarrollo());
            PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
            peticion.setIdPlanDesarrollo(pdlDTO.getIdPlanDesarrollo());
            fechaReporte = "Local: " + apertura.getFechaFormatReportes();
            ReglaNegocioLsDTO reglaPlanDistrital = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_DISTRITAL);
            GenericoDTO genericoPlan = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(
                    apertura.getIdPlanDesarrollo(), reglaPlanDistrital.getValor(), apertura.getIdLsProceso(),
                    apertura.getVigencia());
            List<PaAfsPlanificacionDTO> lista = objectMapper.convertValue(genericoPlan.getLstObjectsDTO(),
                    typeReferenceListPaAfsPlanificacionDTO);
            if (lista != null && !lista.isEmpty()) {
                fechaReporte += " - Distrital: " + lista.get(0).getFechaReporte();
            }
        } else {
            PdlDTO planLocal = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
            if (planLocal != null) {
                parametros.put("PDD", planLocal.getIdPlanDesarrollo());
            } else {
                parametros.put("PDD", peticion.getIdPlanDesarrollo());
            }
            fechaReporte = "Distrital: " + apertura.getFechaFormatReportes();
            ReglaNegocioLsDTO reglaPlanLocal = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL);
            GenericoDTO genericoPlan = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(
                    apertura.getIdPlanDesarrollo(), reglaPlanLocal.getValor(), apertura.getIdLsProceso(),
                    apertura.getVigencia());
            List<PaAfsPlanificacionDTO> lista = objectMapper.convertValue(genericoPlan.getLstObjectsDTO(),
                    typeReferenceListPaAfsPlanificacionDTO);
            if (lista != null && !lista.isEmpty()) {
                fechaReporte += " - Local: " + lista.get(0).getFechaReporte();
            }
        }
        ReglaNegocioLsDTO reglaNegocioProceso = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(peticion.getTipoPlanAccion());
        parametros.put("ANIO", Long.valueOf(peticion.getFecha()));
        parametros.put("FECHA_REPORTE", fechaReporte);
        parametros.put("output", "PDF");
        if (peticion.getEsAdmin() == 0) {
            parametros.put("ENTIDAD", peticion.getCodigoEntidad());
        } else {
            parametros.put("ENTIDAD", "0");
        }
        parametros.put(CONST_VERSION, reglaNegocioProceso.getValor());

        if (peticion.getEsAdmin() == 1) {
            parametros.put(CONST_PLANIFICACION, 0L);
        } else {
            if (peticion.getIdApertura() == null) {
                parametros.put(CONST_PLANIFICACION, peticion.getIdPlanificacion());
            } else {
                PaAfsPlanAperturaDTO planAperturaDTO = sessionFacadePA
                        .obtenerPaAfsPlanAperturaPorId(peticion.getIdApertura());
                parametros.put(CONST_PLANIFICACION, planAperturaDTO.getIdPlanificacion());
            }
        }

        parametros.put(CONST_PLOGO_ALCALDIA, ReportsComponent.class.getClassLoader()
                .getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());

        RespuestaReporteDTO respuesta = reportsComponent.createPdfReportBytes(
                parametros, rutaPlantilla, nombreReporte, true, false, true);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarProyectosInversion(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions {
        List<BpProyectoInversionDTO> proyectoInversionDTOList = bpProyectoInversionMapper
                .bpProyectosInversionEntitiesToDTO(proyectoInversionServiceRepo
                        .obtenerUltimaVersionProyectoInversionPorCodigoEntidadIdPdd(codigoEntidad, idPlanDesarrollo));
        proyectoInversionDTOList.sort(Comparator.comparingInt(a -> a.getCodigoProyecto().intValue()));
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(proyectoInversionDTOList));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerUbiDetalleDepartamentos() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<Object[]> departamentosLst = ubiDetalleDepartamenPgRepoI.obtenerUbiDetalleDepartamentos();
        List<UbiDetalleDepartamenDTO> departamenDTOList = new ArrayList<>();
        if (departamentosLst != null && !departamentosLst.isEmpty()) {
            for (Object[] departamento : departamentosLst) {
                UbiDetalleDepartamenDTO ubiDetalleDepartamenDTO = new UbiDetalleDepartamenDTO();
                ubiDetalleDepartamenDTO.setCodDepartamento((String) departamento[0]);
                ubiDetalleDepartamenDTO.setNomDepartamento((String) departamento[1]);
                departamenDTOList.add(ubiDetalleDepartamenDTO);
            }
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(departamenDTOList));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerUbiDetalleCiudades(String codDepartamento) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<Object[]> ciudadesLst = ubiDetalleDepartamenPgRepoI.obtenerUbiDetalleCiudades(codDepartamento);
        List<UbiDetalleDepartamenDTO> departamenDTOList = new ArrayList<>();
        if (ciudadesLst != null && !ciudadesLst.isEmpty()) {
            for (Object[] departamento : ciudadesLst) {
                UbiDetalleDepartamenDTO ubiDetalleDepartamenDTO = new UbiDetalleDepartamenDTO();
                ubiDetalleDepartamenDTO.setCodDepartamento(codDepartamento);
                ubiDetalleDepartamenDTO.setCodMunicipio((String) departamento[0]);
                ubiDetalleDepartamenDTO.setNomMunicipio((String) departamento[1]);
                departamenDTOList.add(ubiDetalleDepartamenDTO);
            }
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(departamenDTOList));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPoliticaPublicaPorPlandeDesarrollo(long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddPoliticaPublicaDTO> politicaPublicaDTOList = sessionFacadeIP
                .consultarPoliticaPublicaPorPlanDesarrollo(idPlanDesarrollo);
        respuesta.setLstObjectsDTO(new ArrayList<>(politicaPublicaDTOList));

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte3CUS137(String entidadLocalidad, String planDesarrollo, String version,
                                                     String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_3;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_3;

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_PCODIGO_ENTIDAD, codigoEntidad);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    /**
     * Metodo que permite generar Reporte 3 Cus 82
     *
     * @param parametros HashMap que contiene el listado de los campos para el
     *                   reporte
     * @return objeto de tipo RespuestaReporteDTO que contiene el reporte requerido
     * @throws IOException  excepción al intentar leer o escribir en un archivo
     * @throws SQLException excepción al intentar realizar consultas en base de
     *                      datos
     */
    private RespuestaReporteDTO generarReporte3Cus82(HashMap<String, Object> parametros)
            throws IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS082_REPORTE_3;
        String nombreReporte = "Total distribuido en proyectos es diferente a cuota";

        List<String> subreportes = new ArrayList<>();
        subreportes.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS082_REPORTE_3_SUBREPORT1);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreportes);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    /**
     * Metodo que permite generar Reporte Dos Cus 82
     *
     * @param parametros HashMap que contiene el listado de los campos para el
     *                   reporte
     * @return objeto de tipo RespuestaReporteDTO que contiene el reporte requerido
     * @throws IOException  excepción al intentar leer o escribir en un archivo
     * @throws SQLException excepción al intentar realizar consultas en base de
     *                      datos
     */
    private RespuestaReporteDTO generarReporteDosCus82(HashMap<String, Object> parametros)
            throws IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS082_REPORTE_2;
        String nombreReporte = "La información del Plan de acción es diferente a la que tiene el POAI.";

        List<String> subreportes = new ArrayList<>();
        subreportes.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS082_REPORTE_2_SUBREPORT1);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreportes);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    /**
     * Metodo que permite generar Reporte Cuatro Cus82
     *
     * @param parametros HashMap que contiene el listado de los campos para el
     *                   reporte
     * @return objeto de tipo RespuestaReporteDTO que contiene el reporte requerido
     * @throws IOException  excepción al intentar leer o escribir en un archivo
     * @throws SQLException excepción al intentar realizar consultas en base de
     *                      datos
     */
    private RespuestaReporteDTO generarReporteCuatroCus82(HashMap<String, Object> parametros)
            throws IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS082_REPORTE_4;
        String nombreReporte = "Existen proyectos cuya asignación presupuestal no es múltiplo de mil";

        List<String> subreportes = new ArrayList<>();
        subreportes.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS082_REPORTE_4_SUBREPORT1);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreportes);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte4CUS137(String entidadLocalidad, String planDesarrollo, String version,
                                                     String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_4;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_4;

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_PCODIGO_ENTIDAD, codigoEntidad);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporte5CUS137(String entidadLocalidad, String planDesarrollo, String version,
                                                     String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_5;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_5;

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_CODIGO_PROY, codigoProyecto);
        parametros.put(CONST_NOMBRE_PROY, nombreProyecto);
        parametros.put(CONST_ENTIDAD_LOCALIDAD, entidadLocalidad);
        parametros.put(CONST_PLAN_DESARROLLO, planDesarrollo);
        parametros.put(CONST_VERSION, version);
        parametros.put(CONST_VIGENCIA, vigencia);
        parametros.put(CONST_ID_PROY, idProyecto);
        parametros.put(CONST_PCODIGO_ENTIDAD, codigoEntidad);

        respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    // *********************Fernando Manjarres Reportes PA
// Corpodesarrollo*********************
    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Override
    public GenericoDTO getPaCiSelectPddSv(String reporte) throws SpddExceptions {
        return sessionFacadePA.getPaCiSelectPdd_Ss(reporte);
    }

    @Override
    public GenericoDTO getPaCiSelectAnioSv(String pdd) throws SpddExceptions {
        return sessionFacadePA.getPaCiSelectAnio_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaCiSelectVersionSv(String pdd) throws SpddExceptions {
        return sessionFacadePA.getPaCiSelectVersion_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaCiSelectFechaSv(String para) throws SpddExceptions {
        return sessionFacadePA.getPaCiSelectFecha_Ss(para);
    }

    @Override
    public GenericoDTO getPaCiSelectEntidadSv(String para) throws SpddExceptions {
        return sessionFacadePA.getPaCiSelectEntidad_Ss(para);
    }

    @Override
    public GenericoDTO getPaCiSelectSectorSv(String pdd) throws SpddExceptions {
        return sessionFacadePA.getPaCiSelectSector_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaCiSelectNivel1Sv(String pdd) throws SpddExceptions {
        return sessionFacadePA.getPaCiSelectNivel1_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaCiSelectNivel2Sv(String nivel1) throws SpddExceptions {
        return sessionFacadePA.getPaCiSelectNivel2_Ss(nivel1);
    }

    @Override
    public GenericoDTO consultarPaUiIdUbicacion_Sv(String param) throws SpddExceptions {
        return sessionFacadePA.consultarPaUiIdUbicacion(param);
    }

    @Override
    public GenericoDTO consultarPaUiCodUbicacion_Sv(List<Long> idUbicacion) throws SpddExceptions {
        return sessionFacadePA.consultarPaUiCodUbicacion(idUbicacion);
    }

    // ********************* Junior Bonilla - Savne SAS - Reportes PA
// CRP*********************
    @Override
    public GenericoDTO getCrpSelectPddSv() throws SpddExceptions {
        return sessionFacadePA.getCRPSelectPdd_Ss();
    }

    @Override
    public GenericoDTO getPACRPSelectEntidadSv() throws SpddExceptions {
        return sessionFacadePA.getPACRPSelectEntidad_Ss();
    }

    @Override
    public GenericoDTO getPACRPGetParametersSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPACRPGetParameters_Ss(param);
    }

    @Override
    public GenericoDTO getPACRPSelectProjectSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPACRPSelectProject_Ss(param);
    }

    // ********************* Junior Bonilla - Savne SAS - Reportes PA
// POAI*********************
    @Override
    public GenericoDTO getPAPOAISelectAnioSv(String pdd) throws SpddExceptions {
        return sessionFacadePA.getPAPOAISelectAnio_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaPOAISelectEntidadSv() throws SpddExceptions {
        return sessionFacadePA.getPaPOAISelectEntidad_Ss();
    }

    @Override
    public GenericoDTO getPaPOAISelectValidarEntidadSv(String entidad) throws SpddExceptions {
        return sessionFacadePA.getPaPOAISelectValidarEntidad_Ss(entidad);
    }

    @Override
    public GenericoDTO getPaPOAISelectLocalidadSv() throws SpddExceptions {
        return sessionFacadePA.getPaPOAISelectLocalidad_Ss();
    }

    @Override
    public GenericoDTO getPaPOAISelectUpzSv(String localidad) throws SpddExceptions {
        return sessionFacadePA.getPaPOAISelectUpz_Ss(localidad);
    }

    @Override
    public GenericoDTO getPaPOAISelectUprSv(String localidad) throws SpddExceptions {
        return sessionFacadePA.getPaPOAISelectUpr_Ss(localidad);
    }

    @Override
    public GenericoDTO getPaPOAISelectDepartamentoSv() throws SpddExceptions {
        return sessionFacadePA.getPaPOAISelectDepartamento_Ss();
    }

    @Override
    public GenericoDTO getPaPOAISelectMunicipioSv(String departamento) throws SpddExceptions {
        return sessionFacadePA.getPaPOAISelectMunicipio_Ss(departamento);
    }

    @Override
    public GenericoDTO getPaPOAISelectUbicacionesSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaPOAISelectUbicaciones_Ss(param);
    }

    @Override
    public GenericoDTO getPaPOAISelectProyectoSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaPOAISelectProyecto_Ss(param);
    }

    @Override
    public GenericoDTO getPaPOAISelectSectorSv() throws SpddExceptions {
        return sessionFacadePA.getPaPOAISelectSector_Ss();
    }

    @Override
    public GenericoDTO getPaPOAISelectEntidadSecSv(String sector) throws SpddExceptions {
        return sessionFacadePA.getPaPOAISelectEntidadSec_Ss(sector);
    }

    @Override
    public GenericoDTO getPaPOAISelectNivel1Sv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaPOAISelectNivel1_Ss(param);
    }

    @Override
    public GenericoDTO getPaPOAISelectNivel2Sv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaPOAISelectNivel2_Ss(param);
    }

    // ********************* Junior Bonilla - Savne SAS - Reportes PA
// IA*********************
    @Override
    public GenericoDTO getPaIaSelectVersionSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaIaSelectVersion_Ss(param);
    }

    @Override
    public GenericoDTO getPaIaSelectFechaSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaIaSelectFecha_Ss(param);
    }

    @Override
    public GenericoDTO getPaIaSelectEntidadSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaIaSelectEntidad_Ss(param);
    }

    @Override
    public GenericoDTO getPaIaSelectProyectoSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaIaSelectProyecto_Ss(param);
    }

    @Override
    public GenericoDTO getPaIaSelectTipoSv() throws SpddExceptions {
        return sessionFacadePA.getPaIaSelectTipo_Ss();
    }

    @Override
    public GenericoDTO getPaIaDateByPlanSv(String plan) throws SpddExceptions {
        return sessionFacadePA.getPaIaDateByPlan_Ss(plan);
    }
// ********************* Junior Bonilla - Savne SAS - Reportes PA
// CG*********************

    @Override
    public GenericoDTO getPaCgSelectVersionSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaCgSelectVersion_Ss(param);
    }

    @Override
    public GenericoDTO getPaCgSelectFechaSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaCgSelectFecha_Ss(param);
    }

    @Override
    public GenericoDTO getPaCgSelectEntidadSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaCgSelectEntidad_Ss(param);
    }

    @Override
    public GenericoDTO getPaCgSelectNivel1Sv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaCgSelectNivel1_Ss(param);
    }

    @Override
    public GenericoDTO getPaCgSelectNivel2Sv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaCgSelectNivel2_Ss(param);
    }

    @Override
    public GenericoDTO getPaCgSelectSectorSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaCgSelectSector_Ss(param);
    }

    @Override
    public GenericoDTO getPaCgSelectAlcaldiaSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaCgSelectAlcaldia_Ss(param);
    }

    @Override
    public GenericoDTO getPaCgSelectLineaInversionSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaCgSelectLineaInversion_Ss(param);
    }

    @Override
    public GenericoDTO getPaUiSelectEquipamientoSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaUiSelectEquipamiento_Ss(param);
    }

    @Override
    public GenericoDTO getPaCgSelectValidatePLanificaionSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaCgSelectValidatePLanificaion_Ss(param);
    }

// ********************* Junior Bonilla - Savne SAS - Reportes PA
// CT*********************

    @Override
    public GenericoDTO getPaCtSelectProyectoSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaCtSelectProyecto_Ss(param);
    }

    @Override
    public GenericoDTO getPaCtSelectNivel1Sv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaCtSelectNivel1_Ss(param);
    }

    @Override
    public GenericoDTO getPaCtSelectNivel2Sv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaCtSelectNivel2_Ss(param);
    }

    @Override
    public GenericoDTO getPaCtSelectNivel3Sv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaCtSelectNivel3_Ss(param);
    }

    @Override
    public GenericoDTO getPaCtSelectnivelsPddSv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaCtSelectnivelsPdd_Ss(param);
    }

// *********************Junior Bonilla - Savne SAS - Reportes PA Ubicacion de
// inversion*********************

    @Override
    public GenericoDTO getPaUISelectEntidad_Sv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaUISelectEntidad_Ss(param);
    }

    @Override
    public GenericoDTO getPaUISelectProyecto_Sv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaUISelectProyecto_Ss(param);
    }

    @Override
    public GenericoDTO getPaUISelectMetas_Sv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaUISelectMetas_Ss(param);
    }

    @Override
    public GenericoDTO getPaUISelectNivel3_Sv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaUISelectNivel3_Ss(param);
    }

    @Override
    public GenericoDTO getPaUISelectNivel4_Sv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaUISelectNivel4_Ss(param);
    }

    @Override
    public GenericoDTO getPaUISelectNivel5_Sv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaUISelectNivel5_Ss(param);
    }

    @Override
    public GenericoDTO getPaUISelectNivel6_Sv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaUISelectNivel6_Ss(param);
    }

    @Override
    public GenericoDTO getPaUISelectNivel7_Sv(String param) throws SpddExceptions {
        return sessionFacadePA.getPaUISelectNivel7_Ss(param);
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg1CUS136(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_1;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_1;

        List<String> subreporte = new ArrayList<>();
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_1_SUBREPORT10);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg2CUS136(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_2;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_2;

        List<String> subreporte = new ArrayList<>();
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_2_SUBREPORT1);
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_2_SUBREPORT2);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg3CUS136(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_3;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_3;

        List<String> subreporte = new ArrayList<>();
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_3_SUBREPORT3);
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_3_SUBREPORT4);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg4CUS136(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_4;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_4;

        List<String> subreporte = new ArrayList<>();
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_4_SUBREPORT5);
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_4_SUBREPORT6);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg5CUS136(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_5;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_5;

        List<String> subreporte = new ArrayList<>();

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg6CUS136(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_6;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_6;

        List<String> subreporte = new ArrayList<>();

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg7CUS136(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_7;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_7;

        List<String> subreporte = new ArrayList<>();
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_7_SUBREPORT7);
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_7_SUBREPORT12);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg8CUS136(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_8;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_8;

        List<String> subreporte = new ArrayList<>();
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_8_SUBREPORT11);
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_8_SUBREPORT8);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg9CUS136(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_9;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_9;

        List<String> subreporte = new ArrayList<>();
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_9_SUBREPORT9);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg10CUS136(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_10;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_10;

        List<String> subreporte = new ArrayList<>();
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_10_SUBREPORT10);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg1CUS137(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_1;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_1;

        List<String> subreporte = new ArrayList<>();
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_1_SUBREPORT1);
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_1_SUBREPORT2);
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_1_SUBREPORT3);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg2CUS137(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_2;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_2;

        List<String> subreporte = new ArrayList<>();
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_2_SUBREPORT4);
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_2_SUBREPORT5);
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_2_SUBREPORT6);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg3CUS137(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_3;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_3;

        List<String> subreporte = new ArrayList<>();
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_3_SUBREPORT7);
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_3_SUBREPORT8);
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_3_SUBREPORT9);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteSeg4CUS137(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_4;
        String nombreReporte = NHSPDDConstantes.NOMBRE_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_4;

        List<String> subreporte = new ArrayList<>();
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_4_SUBREPORT10);
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_4_SUBREPORT11);
        subreporte.add(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_4_SUBREPORT12);

        respuesta = reportsComponent.createPdfReportBytesV2WithSubreports(parametros, rutaPlantilla, nombreReporte,
                true, subreporte);

        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    // *********************Fernando Manjarres Reportes PA Corpodesarrollo
// UI*********************
    @Override
    public GenericoDTO getPaUiSelectTemaTSv(String pdd) throws SpddExceptions {
        return sessionFacadePA.getPaUiSelectTemaT_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectPoliticaSv(String pdd) throws SpddExceptions {
        return sessionFacadePA.getPaUiSelectPolitica_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectProyectoSv(String para) throws SpddExceptions {
        return sessionFacadePA.getPaUiSelectProyecto_Ss(para);
    }

    @Override
    public GenericoDTO getPaUiSelectEtarioSv(String pdd) throws SpddExceptions {
        return sessionFacadePA.getPaUiSelectEtario_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectCondicionesSv(String pdd) throws SpddExceptions {
        return sessionFacadePA.getPaUiSelectCondiciones_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectLocalizacionSv(String pdd) throws SpddExceptions {
        return sessionFacadePA.getPaUiSelectLocalizacion_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectLocalidadSv(String pdd) throws SpddExceptions {
        return sessionFacadePA.getPaUiSelectLocalidad_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectUPZSv(String localidad) throws SpddExceptions {
        return sessionFacadePA.getPaUiSelectUPZ_Ss(localidad);
    }

    @Override
    public GenericoDTO getPaUiSelectUPRSv(String localidad) throws SpddExceptions {
        return sessionFacadePA.getPaUiSelectUPR_Ss(localidad);
    }

    @Override
    public GenericoDTO getPaUiSelectDepartamentoSv(String pdd) throws SpddExceptions {
        return sessionFacadePA.getPaUiSelectDepartamento_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectMunicipioSv(String depa) throws SpddExceptions {
        return sessionFacadePA.getPaUiSelectMunicipio_Ss(depa);
    }

    @Override
    public GenericoDTO getPaUiSelectNivelSv(String pdd) throws SpddExceptions {
        return sessionFacadePA.getPaUiSelectNivel_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectNivelVSv(String pdd) throws SpddExceptions {
        return sessionFacadePA.getPaUiSelectNivelV_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectMetaPSv(String pdd) throws SpddExceptions {
        return sessionFacadePA.getPaUiSelectMetaP_Ss(pdd);
    }

    /**
     * Metodo que permite obtener Todas Upz Vista Ubicacion
     *
     * @param nombreLoc String que contiene el nombre de la localidad
     * @return un objeto de tipo GenericoDTO que contiene la informacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Override
    public GenericoDTO obtenerTodasUpzVistaUbicacion(String nombreLoc) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<String> upzLst = sessionFacadePA.obtenerTodasUpzVistaUbicacion(nombreLoc);
        respuesta.setLstObjectsDTO(new ArrayList<>(upzLst));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodasUprVistaUbicacion(String nombreLoc) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<String> upzLst = sessionFacadePA.obtenerTodasUprVistaUbicacion(nombreLoc);
        respuesta.setLstObjectsDTO(new ArrayList<>(upzLst));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerEntidadesPorSector(Long version, String codigoSector, Long idPlanificacion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP);
        if (codigoSector.equals("0")) {
            respuesta = getPaSelectEntidad(version, idPlanificacion);
        } else {
            if (version == -1L) {
                respuesta = iEntidadAdministracionConsultar.consultarTodosEntidadesPorSector(codigoSector);
            } else {
                List<EntidadDTO> entidades = new ArrayList<>();
                List<String> listaCodEntidades = new ArrayList<>();
                GenericoDTO entidadesSeg = iEntidadAdministracionConsultar
                        .consultarTodosEntidadesPorSector(codigoSector);
                GenericoDTO selectEntidad = getPaSelectEntidad(version, idPlanificacion);

                if (selectEntidad.getLstObjectsDTO() != null && !selectEntidad.getLstObjectsDTO().isEmpty()) {
                    ReglaNegocioLsDTO reglaNegocioPlanificacionSeguimiento = sessionFacadeAFS
                            .consultarReglaNegocioLsPorLlave(
                                    NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
                    for (Object entidadSegPlan : selectEntidad.getLstObjectsDTO()) {
                        if (version.equals(reglaNegocioPlanificacionSeguimiento.getValor())) {
                            PaAfsPlanValidacionDTO paAfsPlanValidacionDTO = (PaAfsPlanValidacionDTO) entidadSegPlan;
                            listaCodEntidades.add(paAfsPlanValidacionDTO.getCodigoEntidad());
                        } else {
                            PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = (PaAfsPlanAperturaDTO) entidadSegPlan;
                            listaCodEntidades.add(paAfsPlanAperturaDTO.getCodigoEntidad());
                        }
                    }
                }

                if (entidadesSeg != null && entidadesSeg.getLstObjectsDTO() != null
                        && !entidadesSeg.getLstObjectsDTO().isEmpty() && !listaCodEntidades.isEmpty()) {
                    for (Object entidadObj : entidadesSeg.getLstObjectsDTO()) {
                        EntidadDTO entidadDTO = (EntidadDTO) entidadObj;
                        if (listaCodEntidades.contains(entidadDTO.getCodigoEntidad())) {
                            entidades.add(entidadDTO);
                        }
                    }

                    respuesta.setLstObjectsDTO(new ArrayList<>(entidades));
                }
            }
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerEntidadesPorSectorUltimaVersion(Long version, String codigoSector) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (version == -1L) {
            respuesta = iEntidadAdministracionConsultar.consultarTodosEntidadesPorSector(codigoSector);
        }
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerLocalidadeaEVW() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(sessionFacadePA.consultarLocalidadesEVW()));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerCondicionesPoblacionPorIdPoblacion(ReportesParamsDTO reportesParamsDTO)
            throws SpddExceptions {
        String[] poblaciones = reportesParamsDTO.getIdPoblacion().split(";");
        String[] idProyectos = reportesParamsDTO.getProyectoConcat().split(";");
        String[] entidadesList;
        List<Long> idProyInversion = new ArrayList<>();
        if (idProyectos[0].equals("0")) {
            String idEntidad = reportesParamsDTO.getCodigoEntidad();
            if (idEntidad.equals("-2")) {
                // Consumir ws de todas las entidades distritales y obtener ese valor en la
                // variable entidadesList
                GenericoDTO entidadDistrital = null;
                entidadDistrital = getEntidadesDistritales();

                if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                    List<EntidadDTO> entidades = objectMapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                            typeReferenceListEntidadDTO);
                    entidadesList = new String[entidades.size()];
                    entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                            .toArray(entidadesList);
                } else {
                    entidadesList = new String[0];
                }

            } else if (idEntidad.equals("-1")) {
                GenericoDTO alcaldiasEntidades = null;
                alcaldiasEntidades = getEntidadesAlcaldias();

                if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                    List<EntidadDTO> entidades = objectMapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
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
            for (String entidad : entidadesList) {
                List<BpProyectoInversionDTO> proyectoInversionDTOList = bpProyectoInversionMapper
                        .bpProyectosInversionEntitiesToDTO(
                                proyectoInversionServiceRepo.obtenerUltimaVersionProyectoInversionPorCodigoEntidadIdPdd(
                                        entidad, reportesParamsDTO.getIdPdd()));
                idProyInversion.addAll(proyectoInversionDTOList.stream()
                        .mapToLong(BpProyectoInversionDTO::getIdProyInversion).boxed().collect(Collectors.toList()));
            }
        } else {
            for (String idProyectoss : idProyectos) {
                idProyInversion.add(new Long(idProyectoss));
            }
        }
        List<Long> idPoblaciones = new ArrayList<>();
        for (String poblacion : poblaciones) {
            idPoblaciones.add(new Long(poblacion));
        }

        return sessionFacadeBP.obtenerTodosCondicionPoblacionalPorIdLsEtarioYProyectos(idPoblaciones, idProyInversion);
    }

    @Override
    public GenericoDTO obtenerArgumentoCondicionesPoblacionPorIdPoblacion(ReportesParamsDTO reportesParamsDTO)
            throws SpddExceptions {
        String[] poblaciones = reportesParamsDTO.getIdPoblacion().split(";");
        String[] idProyectos = reportesParamsDTO.getProyectoConcat().split(";");
        String[] entidadesList;
        List<Long> idProyInversion = new ArrayList<>();
        if (idProyectos[0].equals("0")) {
            String idEntidad = reportesParamsDTO.getCodigoEntidad();
            if (idEntidad.equals("-2")) {
                // Consumir ws de todas las entidades distritales y obtener ese valor en la
                // variable entidadesList
                GenericoDTO entidadDistrital = null;
                entidadDistrital = getEntidadesDistritales();

                if (entidadDistrital.getLstObjectsDTO() != null && !entidadDistrital.getLstObjectsDTO().isEmpty()) {
                    List<EntidadDTO> entidades = objectMapper.convertValue(entidadDistrital.getLstObjectsDTO(),
                            typeReferenceListEntidadDTO);
                    entidadesList = new String[entidades.size()];
                    entidades.stream().map(EntidadDTO::getCodigoEntidad).collect(Collectors.toList())
                            .toArray(entidadesList);
                } else {
                    entidadesList = new String[0];
                }

            } else if (idEntidad.equals("-1")) {
                GenericoDTO alcaldiasEntidades = null;
                alcaldiasEntidades = getEntidadesAlcaldias();

                if (alcaldiasEntidades.getLstObjectsDTO() != null && !alcaldiasEntidades.getLstObjectsDTO().isEmpty()) {
                    List<EntidadDTO> entidades = objectMapper.convertValue(alcaldiasEntidades.getLstObjectsDTO(),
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
            for (String entidad : entidadesList) {
                List<BpProyectoInversionDTO> proyectoInversionDTOList = bpProyectoInversionMapper
                        .bpProyectosInversionEntitiesToDTO(
                                proyectoInversionServiceRepo.obtenerUltimaVersionProyectoInversionPorCodigoEntidadIdPdd(
                                        entidad, reportesParamsDTO.getIdPdd()));
                idProyInversion.addAll(proyectoInversionDTOList.stream()
                        .mapToLong(BpProyectoInversionDTO::getIdProyInversion).boxed().collect(Collectors.toList()));
            }
        } else {
            for (String idProyectoss : idProyectos) {
                idProyInversion.add(new Long(idProyectoss));
            }
        }
        List<Long> idPoblaciones = new ArrayList<>();
        for (String poblacion : poblaciones) {
            idPoblaciones.add(new Long(poblacion));
        }

        return sessionFacadeBP.obtenerTodosArgumentoCondicionPoblacionalPorIdLsEtarioYProyectos(idPoblaciones,
                idProyInversion);
    }

    @Override
    public GenericoDTO obtenerProyectosHistoricosUbicacionDeLaInversion(ReportesParamsDTO reportesParamsDTO)
            throws SpddExceptions {
        List<Long> idProyectos;
        if (StringUtils.isNotEmpty(reportesParamsDTO.getProyectoConcat())) {
            idProyectos = Arrays.stream(reportesParamsDTO.getProyectoConcat().split(";")).map(Long::valueOf)
                    .collect(Collectors.toList());
        } else {
            idProyectos = new ArrayList<>();
        }
        String codigoEntidad = reportesParamsDTO.getCodigoEntidad();
        Long idPlanDesarrollo = reportesParamsDTO.getIdPdd();
        List<Long> idPlanesApertura = new ArrayList<>();
        List<Long> idPlanesValidacion = new ArrayList<>();
        if (reportesParamsDTO.getPlanApertura() != null && !reportesParamsDTO.getPlanApertura().isEmpty()) {
            idPlanesApertura = Arrays.stream(reportesParamsDTO.getPlanApertura().replace(",", ";").split(";"))
                    .map(Long::valueOf).collect(Collectors.toList());
        }
        if (reportesParamsDTO.getPlanValidacion() != null && !reportesParamsDTO.getPlanValidacion().isEmpty()) {
            idPlanesValidacion = Arrays.stream(reportesParamsDTO.getPlanValidacion().replace(",", ";").split(";"))
                    .map(Long::valueOf).collect(Collectors.toList());
        }
        List<Long> codigosProyecto = sessionFacadeBP.obtenerCodigosPorIdProyectos(idProyectos, codigoEntidad,
                idPlanDesarrollo);
        List<Long> idProyectosHistoricos = sessionFacadeBP.obtenerIdsProyectosHistoricosPorCodigoYPddYEntidadYFasePA(
                codigosProyecto, idPlanDesarrollo, codigoEntidad, idPlanesApertura, idPlanesValidacion);
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(idProyectosHistoricos));
        return respuesta;

    }

    @Override
    public GenericoDTO obtenerProyectosHistoricosPoai(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions {
        List<Long> idProyectos;
        Long anio = reportesParamsDTO.getYear();
        ReglaNegocioLsDTO reglaPoai = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI);
        if (reportesParamsDTO.getIdProyecto().equals("0")) {
            Long idPlanDesarrollo = reportesParamsDTO.getIdPdd();
            String codigoEntidad = reportesParamsDTO.getCodigoEntidad();
            if (codigoEntidad.equals("-1")) {
                ReglaNegocioLsDTO reglaLocalidades = sessionFacadeAFS
                        .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL);
                idProyectos = sessionFacadePA.obtenerProyectosHistoricosPorTipoPlanYProcesoYAnioYPlanDesarrollo(
                        reglaLocalidades.getValor(), reglaPoai.getValor(), anio, idPlanDesarrollo);
            } else if (codigoEntidad.equals("-2")) {
                ReglaNegocioLsDTO reglaEntidades = sessionFacadeAFS
                        .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_DISTRITAL);
                idProyectos = sessionFacadePA.obtenerProyectosHistoricosPorTipoPlanYProcesoYAnioYPlanDesarrollo(
                        reglaEntidades.getValor(), reglaPoai.getValor(), anio, idPlanDesarrollo);
            } else {
                List<String> codigosEntidad = Arrays.asList(codigoEntidad.split(","));
                idProyectos = sessionFacadePA.obtenerProyectosHistoricosPorProcesoYAnioYPlanDesarrolloYEntidad(
                        reglaPoai.getValor(), anio, idPlanDesarrollo, codigosEntidad);
            }
        } else {
            List<Long> proyectos = Arrays.stream(reportesParamsDTO.getIdProyecto().split(",")).map(Long::valueOf)
                    .collect(Collectors.toList());
            idProyectos = sessionFacadePA.obtenerProyectosHistoricosPorProcesoYAnioYProyecto(reglaPoai.getValor(), anio,
                    proyectos);
        }
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(idProyectos));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerListaPlanificacionesVigentesPOAI(String codigoEntidad, Long anio) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanAperturaDTO> planesAperturaVigentes = sessionFacadePA
                .obtenerPaAfsPlanAperturaVigentePorCodigoEntidadVigenciaYProceso(
                        codigoEntidad, NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI, anio);
        respuesta.setLstObjectsDTO(new ArrayList<>(planesAperturaVigentes));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerProyectosVaPoai(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions {
        List<Long> idProyectos;
        Long anio = reportesParamsDTO.getYear();
        if (reportesParamsDTO.getIdProyecto().equals("0")) {
            Long idPlanDesarrollo = reportesParamsDTO.getIdPdd();
            List<String> codigosEntidad = Arrays.asList(reportesParamsDTO.getCodigoEntidad().split(","));
            idProyectos = sessionFacadePA.obtenerProyectosVaPoaiPorAnioYPlanDesarrolloYEntidad(anio, idPlanDesarrollo,
                    codigosEntidad);
        } else {
            List<Long> proyectos = Arrays.stream(reportesParamsDTO.getIdProyecto().split(",")).map(Long::valueOf)
                    .collect(Collectors.toList());
            idProyectos = sessionFacadePA.obtenerProyectosVaPoaiPorAnioYProyecto(anio, proyectos);
        }
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(idProyectos));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerProyectosHistoricosIaSeguimiento(ReportesParamsDTO reportesParamsDTO)
            throws SpddExceptions {
        List<Long> idProyectos;
        Long idPlanificacion = reportesParamsDTO.getIdPlanificacion();
        if (reportesParamsDTO.getIdProyecto().equals("0")) {
            String codigoEntidad = reportesParamsDTO.getCodigoEntidad();
            if (codigoEntidad.equals("-2")) {
                idProyectos = sessionFacadePA
                        .obtenerProyectosHistoricosSeguimientoTodasEntidadesPorPlanificacion(idPlanificacion);
            } else {
                List<String> codigosEntidad = Arrays.asList(codigoEntidad.split(","));
                idProyectos = sessionFacadePA
                        .obtenerProyectosHistoricosSeguimientoPorPlanificacionYEntidad(idPlanificacion, codigosEntidad);
            }
        } else {
            List<Long> proyectos = Arrays.stream(reportesParamsDTO.getIdProyecto().split(",")).map(Long::valueOf)
                    .collect(Collectors.toList());
            idProyectos = sessionFacadePA
                    .obtenerProyectosHistoricosSeguimientoPorPlanificacionYProyecto(idPlanificacion, proyectos);
        }
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(idProyectos));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerProyectosHistoricosIaApertura(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions {
        List<Long> idProyectos;
        Long idPlanificacion = reportesParamsDTO.getIdPlanificacion();
        if (reportesParamsDTO.getIdProyecto().equals("0")) {
            String codigoEntidad = reportesParamsDTO.getCodigoEntidad();
            if (codigoEntidad.equals("-2")) {
                idProyectos = sessionFacadePA
                        .obtenerProyectosHistoricosAperturaTodasEntidadesPorPlanificacion(idPlanificacion);
            } else {
                List<String> codigosEntidad = Arrays.asList(codigoEntidad.split(","));
                idProyectos = sessionFacadePA
                        .obtenerProyectosHistoricosAperturaPorPlanificacionYEntidad(idPlanificacion, codigosEntidad);
            }
        } else {
            List<Long> proyectos = Arrays.stream(reportesParamsDTO.getIdProyecto().split(",")).map(Long::valueOf)
                    .collect(Collectors.toList());
            idProyectos = sessionFacadePA.obtenerProyectosHistoricosAperturaPorPlanificacionYProyecto(idPlanificacion,
                    proyectos);
        }
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(idProyectos));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos los registros de entidades clasificadas
     * que no pertenescan a alcaldia local
     *
     * @return un genericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    private GenericoDTO getEntidadesDistritales() throws SpddExceptions {
        ReglaNegocioLsDTO reglaLsClasificacionAlcaldiaLocal = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
        GenericoDTO respuesta = sessionFacadeAFS
                .obtenerTodasEntidadDiferentesAIdLsClasificacion(reglaLsClasificacionAlcaldiaLocal.getValor());
        List<EntidadDTO> listaEntidades = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                typeReferenceListEntidadDTO);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        for (EntidadDTO entidadDTO : listaEntidades) {
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API
                            + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + entidadDTO.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            if (!entidades.getObjetos().isEmpty() && entidades.getObjetos().get(0).getCodigoDistrital() != null
                    && !entidades.getObjetos().get(0).getNombre().equals("")) {
                entidadDTO.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
            }

        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaEntidades));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos los registros de alcaldias
     *
     * @return un genericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    private GenericoDTO getEntidadesAlcaldias() throws SpddExceptions {
        ReglaNegocioLsDTO reglaLsClasificacionAlcaldiaLocal = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
        return sessionFacadeAFS
                .obtenerTodasEntidadIgualesAIdLsClasificacion(reglaLsClasificacionAlcaldiaLocal.getValor());
    }
}
