package co.gov.sdp.spdd.core.reports;

import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.config.Properties;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import com.sun.jersey.core.util.Base64;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRCsvExporter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.export.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.PostConstruct;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Clase encargada de manejar la condiguracion de JasperReports
 *
 * @author Santiago Cardozo Q
 * @version 1.0 26/08/2020
 */
@Component
public class ReportsComponent {

    /**
     * Inyeccion de la clase de propiedades
     */
    @Autowired
    private Properties properties;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private ISessionFacadePA iSessionFacadePA;

    private static final String PARAMETRO_HISTORICO = "PLAN_APERTURA_ANTERIOR";
    private static final String CONST_PARAMETROS = "Parametros";
    private static final String CONST_ERROR_REPORT = "Error Generando El Reporte ->";
    private static final String CONST_COOKIE = "Cookie";
    private static final String CONST_JSE = "JSESSIONID=";
    private static final String CONST_SUB = "SUBREPORT_DIR";

    @PostConstruct
    public void init() throws SpddExceptions {
        // Limpia las solicitudes que quedaron pendientes previo al ultimo despliegue
        iSessionFacadePA.actualizarEstadosCleanReporteBackground();
    }

    /**
     * Metodo que usa las configuraciones necesarias de JasperReports para mostrar
     * un reporte de pdf
     *
     * @param rutaReporte   el nombre de la plantilla a buscar
     * @param conexionBD    indica si la conexion se obtiene del sistema
     * @param parameters    los parametros que llegan al reporte
     * @param nombreReporte el nombre con el que quedara el reporte
     * @param esRutaGeneral indica si es ruta general
     * @param subReporte    contiene el sub reporte
     * @return un objeto de tipo RespuestaReporteDTO que contiene una respuesta de
     * exito o fracaso
     * @throws SQLException excepcion base de datos
     */
    public RespuestaReporteDTO createPdfReportBytes(
            final Map<String, Object> parameters, String rutaReporte,
            String nombreReporte, boolean conexionBD, boolean subReporte, boolean esRutaGeneral)
            throws SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            JasperPrint jasperPrint = fillReportAuthenticated(parameters, rutaReporte,
                    conexionBD, subReporte, esRutaGeneral);
            byte[] bytes = JasperExportManager.exportReportToPdf(jasperPrint);
            byte[] encoded = Base64.encode(bytes);
            String encodedString = new String(encoded);
            respuesta.setNombrePlantilla(nombreReporte);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));

            return respuesta;
        } catch (JRException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setMensajeRespuesta(CONST_ERROR_REPORT + e);
            respuesta.setReporteEnBytes(null);
            return respuesta;
        }
    }

    /**
     * Metodo que usa las configuraciones necesarias de JasperReports para mostrar
     * un reporte de pdf con subreportes
     *
     * @param parameters    los parametros que llegan al reporte
     * @param rutaReporte   el nombre de la plantilla a buscar
     * @param nombreReporte el nombre con el que quedara el reporte
     * @param conexionBD    si la conexion se obtiene del sistema
     * @param subreports    lista subreportes asociados a generar
     * @return un objeto de tipo RespuestaReporteDTO que contiene una respuesta de
     * exito o fracaso
     * @throws IOException  excepcion para el OutputStream
     * @throws SQLException excepcion base de datos
     */
    public RespuestaReporteDTO createPdfReportBytesV2WithSubreports(final Map<String, Object> parameters,
                                                                    String rutaReporte,
                                                                    String nombreReporte, boolean conexionBD, final List<String> subreports)
            throws IOException, SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            JasperPrint jasperPrint = fillReportAuthenticatedV2WithSubreports(parameters, rutaReporte,
                    conexionBD, subreports);
            byte[] bytes;
            List<JRPrintPage> pages = jasperPrint.getPages();
            if (CollectionUtils.isEmpty(pages)) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                return respuesta;
            } else {
                generareOutputReport(parameters, nombreReporte, respuesta, jasperPrint);
                return respuesta;
            }
        } catch (JRException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setMensajeRespuesta(CONST_ERROR_REPORT + e);
            respuesta.setReporteEnBytes(null);
            return respuesta;
        }
    }

    /**
     * Metodo que usa las configuraciones necesarias de JasperReports para mostrar
     * un reporte de pdf con subreportes y generarlo en segundo plano
     *
     * @param parameters    los parametros que llegan al reporte
     * @param rutaReporte   el nombre de la plantilla a buscar
     * @param nombreReporte el nombre con el que quedara el reporte
     * @param conexionBD    si la conexion se obtiene del sistema
     * @param subreports    lista subreportes asociados a generar
     * @return un objeto de tipo RespuestaReporteDTO que contiene una respuesta de
     * exito o fracaso
     * @throws IOException  excepcion para el OutputStream
     * @throws SQLException excepcion base de datos
     */
    @Async() // Usa el executor configurado
    public CompletableFuture<RespuestaReporteDTO> createPdfReportBytesV2WithSubreportsAsync(
            final Map<String, Object> parameters, String rutaReporte,
            String nombreReporte, boolean conexionBD, final List<String> subreports)
            throws IOException, SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            JasperPrint jasperPrint = fillReportAuthenticatedV2WithSubreports(parameters, rutaReporte,
                    conexionBD, subreports);
            byte[] bytes;
            List<JRPrintPage> pages = jasperPrint.getPages();
            if (CollectionUtils.isEmpty(pages)) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                return CompletableFuture.completedFuture(respuesta);
            } else {
                generareOutputReport(parameters, nombreReporte, respuesta, jasperPrint);
                return CompletableFuture.completedFuture(respuesta);
            }
        } catch (JRException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setMensajeRespuesta(CONST_ERROR_REPORT + e);
            respuesta.setReporteEnBytes(null);
            return CompletableFuture.completedFuture(respuesta);
        }
    }

    /**
     * Genera la exportación del reporte de acuerdo al tipo de archivo solicitado
     *
     * @param parameters    Lista de parametros donde se encuentra el tipo de archivo solicitado
     * @param nombreReporte Nombre del reporte exportado
     * @param respuesta     DTO de respuesta
     * @param jasperPrint   Jasper compilado
     * @throws JRException excepcion jasper
     * @throws IOException excepcion para el OutputStream
     */
    private void generareOutputReport(
            Map<String, Object> parameters, String nombreReporte, RespuestaReporteDTO respuesta,
            JasperPrint jasperPrint) throws JRException, IOException {
        byte[] bytes;
        if (!parameters.containsKey(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT)
                || parameters.get(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT)
                .equals(NHSPDDConstantes.PARAMETER_REPORT_PDF)) {
            bytes = JasperExportManager.exportReportToPdf(jasperPrint);
        } else if (parameters.get(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT)
                .equals(NHSPDDConstantes.PARAMETER_REPORT_EXCEL)) {
            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
            configuration.setOnePagePerSheet(false);
            configuration.setIgnoreGraphics(false);
            configuration.setWrapText(true);
            configuration.setFontSizeFixEnabled(true);
            configuration.setRemoveEmptySpaceBetweenRows(true);
            try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
                JRXlsxExporter exporter = new JRXlsxExporter();
                exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(byteArrayOutputStream));
                exporter.setConfiguration(configuration);
                exporter.exportReport();
                bytes = byteArrayOutputStream.toByteArray();
            }
        } else {
            try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
                JRCsvExporter exporter = new JRCsvExporter();
                exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                exporter.setExporterOutput(new SimpleWriterExporterOutput(byteArrayOutputStream));
                SimpleCsvMetadataExporterConfiguration configuration = new SimpleCsvMetadataExporterConfiguration();
                configuration.setWriteBOM(true);
                exporter.setConfiguration(configuration);
                exporter.exportReport();
                bytes = byteArrayOutputStream.toByteArray();
            }
        }

        byte[] encoded = Base64.encode(bytes);
        String encodedString = new String(encoded);
        respuesta.setNombreReporte(nombreReporte);
        respuesta.setNombrePlantilla(nombreReporte);
        respuesta.setReporteEnBytes(encodedString);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMensajeRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
    }

    /**
     * Metodo que usa las configuraciones necesarias de JasperReports para mostrar
     * un reporte de pdf
     *
     * @param parameters    los parametros que llegan al reporte
     * @param conexionBD    indica si la conexion se obtiene de segplan
     * @param nombreReporte el nombre con el que quedara el reporte
     * @param subReporte    indica si tiene subreporte
     * @param folderName    nombre de la carpeta donde se ubica el reporte
     * @param reportName    nombre del reporte en jasper
     * @return un objeto de tipo RespuestaReporteDTO que contiene una respuesta de
     * exito o fracaso
     * @throws SQLException excepcion base de datos
     */
    public RespuestaReporteDTO createPdfReportBytesLocale(final Map<String, Object> parameters,
                                                          String nombreReporte, boolean conexionBD, boolean subReporte, String reportName, String folderName)
            throws SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            JasperPrint jasperPrint = fillReportLocale(parameters, folderName, reportName,
                    conexionBD, subReporte);
            byte[] bytes = JasperExportManager.exportReportToPdf(jasperPrint);
            byte[] encoded = Base64.encode(bytes);
            String encodedString = new String(encoded);
            respuesta.setNombrePlantilla(nombreReporte);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            return respuesta;
        } catch (JRException e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setMensajeRespuesta(CONST_ERROR_REPORT + e);
            respuesta.setReporteEnBytes(null);
            return respuesta;
        }
    }

    /**
     * Metodo que usa las configuraciones necesarias de JasperReports para mostrar
     * un Subreporte de pdf
     *
     * @param parameters     los parametros que llegan al reporte
     * @param rutaReporte    ruta donde se aloja el reporte
     * @param rutaSubreporte ruta donde se aloja el subreporte
     * @param nombreReporte  el nombre con el que quedara el reporte
     * @param conexionBD     indica si la conexion se obtiene de segplan
     * @return un objeto de tipo RespuestaReporteDTO que contiene una respuesta de
     * exito o fracaso
     * @throws SQLException excepcion base de datos
     */
    public RespuestaReporteDTO createPdfReportBytesSubreport(final Map<String, Object> parameters, String rutaReporte,
                                                             String rutaSubreporte, String nombreReporte, boolean conexionBD)
            throws SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            JasperPrint jasperPrint = fillReportAuthenticatedSubreport(parameters, rutaReporte,
                    rutaSubreporte, conexionBD);
            byte[] bytes = JasperExportManager.exportReportToPdf(jasperPrint);
            byte[] encoded = Base64.encode(bytes);
            String encodedString = new String(encoded);
            respuesta.setNombrePlantilla(nombreReporte);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            return respuesta;
        } catch (JRException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setMensajeRespuesta(CONST_ERROR_REPORT + e);
            respuesta.setReporteEnBytes(null);
            return respuesta;
        }
    }

    /**
     * Metodo que usa las configuraciones necesarias de JasperReports para mostrar
     * un reporte de Xlsx
     *
     * @param parameters    los parametros que llegan al reporte
     * @param rutaReporte   el nombre de la plantilla a buscar
     * @param nombreReporte el nombre con el que quedara el reporte
     * @param subReporte    indica si tiene subreporte
     * @param conexionBD    indica si la conexion se obtiene del sistema
     * @return un objeto de tipo RespuestaReporteDTO que contiene una respuesta de
     * exito o fracaso
     * @throws IOException  excepcion para el OutputStream
     * @throws SQLException excepcion base de datos
     */
    public RespuestaReporteDTO createXlsxReportBytes(final Map<String, Object> parameters, String rutaReporte,
                                                     String nombreReporte, boolean conexionBD, boolean subReporte)
            throws IOException, SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        byte[] rawBytes;
        try {
            JasperPrint jasperPrint = fillReportAuthenticated(parameters, rutaReporte,
                    conexionBD, subReporte, false);
            JRXlsxExporter exporter = new JRXlsxExporter();
            try (ByteArrayOutputStream xlsxReport = new ByteArrayOutputStream()) {
                exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(xlsxReport));
                exporter.exportReport();
                rawBytes = xlsxReport.toByteArray();
            }
            byte[] encoded = Base64.encode(rawBytes);
            String encodedString = new String(encoded);
            respuesta.setNombrePlantilla(nombreReporte);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            return respuesta;
        } catch (JRException e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setMensajeRespuesta(CONST_ERROR_REPORT + e);
            respuesta.setReporteEnBytes(null);
            return respuesta;
        }
    }

    /**
     * Metodo que usa las configuraciones necesarias de JasperReports para mostrar
     * un reporte de Xlsx
     *
     * @param parameters    los parametros que llegan al reporte
     * @param rutaReporte   el nombre de la plantilla a buscar
     * @param nombreReporte el nombre con el que quedara el reporte
     * @param subReporte    indica si tiene subreporte
     * @param conexionBD    indica si la conexion se obtiene del sistema
     * @return un objeto de tipo RespuestaReporteDTO que contiene una respuesta de
     * exito o fracaso
     * @throws IOException  excepcion para el OutputStream
     * @throws SQLException excepcion base de datos
     */
    public RespuestaReporteDTO createTxtReportBytes(final Map<String, Object> parameters, String rutaReporte,
                                                    String nombreReporte, boolean conexionBD, boolean subReporte)
            throws IOException, SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        byte[] rawBytes;
        try {
            JasperPrint jasperPrint = fillReportAuthenticated(parameters, rutaReporte,
                    conexionBD, subReporte, false);
            JRTextExporter exporter = new JRTextExporter();
            try (ByteArrayOutputStream txtReport = new ByteArrayOutputStream()) {
                exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                exporter.setExporterOutput(new SimpleWriterExporterOutput(txtReport));
                exporter.exportReport();
                rawBytes = txtReport.toByteArray();
            }
            byte[] encoded = Base64.encode(rawBytes);
            String encodedString = new String(encoded);
            respuesta.setNombrePlantilla(nombreReporte);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            return respuesta;
        } catch (JRException e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setMensajeRespuesta(CONST_ERROR_REPORT + e);
            respuesta.setReporteEnBytes(null);
            return respuesta;
        }
    }

    /**
     * Metodo que permite llenar el reporte una vez se autentica
     *
     * @param parameters    los parametros necesarios
     * @param rutaReporte   la ruta del servidor
     * @param conexionBD    la conexion a la BD
     * @param subReporte    indica si tiene subreporte
     * @param esRutaGeneral indica si es ruta general
     * @return jasper print
     * @throws JRException  excepcion jasper
     * @throws SQLException excepcion base de datos
     */
    private JasperPrint fillReportAuthenticated(
            Map<String, Object> parameters, String rutaReporte, boolean conexionBD, boolean subReporte,
            boolean esRutaGeneral)
            throws JRException, SQLException {
        DataSource dataSource = this.conexionBD();
        Connection conexion = null;
        if (dataSource != null) {
            conexion = dataSource.getConnection();
        }
        try {
            JasperPrint jasperPrint;
            String sessionId = SeverAuthenticationComponent.loginRequest(properties.getUsernameJasperServer(),
                    properties.getPasswordJasperServer(), properties.getUrlConnectJasperServer());
            URL url;
            if (parameters.containsKey(PARAMETRO_HISTORICO)) {
                url = new URL(properties.getUrlConsumeJasperServerHistorico() + rutaReporte);
            } else if (esRutaGeneral) {
                url = new URL(properties.getUrlConsumeGeneralJasperServer() + rutaReporte);
            } else {
                url = new URL(properties.getUrlConsumeJasperServer() + rutaReporte);
            }
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestProperty(CONST_COOKIE, CONST_JSE + sessionId);
            conn.setDoOutput(true);
            conn.setRequestMethod("GET");
            conn.connect();
            InputStream file = conn.getInputStream();
            spddLogger.mensajeLogger(CONST_PARAMETROS + parameters, NHSPDDConstantes.SEVERIDAD_INFO,
                    ReportsComponent.class);
            JasperDesign jasperDesign = JRXmlLoader.load(file);
            JasperReport jasperReport = JasperCompileManager.compileReport(jasperDesign);
            getResources(parameters, subReporte);
            if (conexionBD) {
                jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conexion);
            } else {
                jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, new JREmptyDataSource());
            }
            return jasperPrint;
        } catch (Exception e) {
            throw new JRException(e);
        } finally {
            if (conexion != null) {
                conexion.close();
            }
        }
    }

    /**
     * Método que permite llenar el reporte autenticado en jasper server con la
     * posibilidad de obtener los subreportes asociados
     *
     * @param parameters  . valor del parámetro
     * @param rutaReporte . valor del parámetro
     * @param conexionBD  . valor del parámetro
     * @param subreports  . valor del parámetro
     * @return jasper print
     * @throws JRException  excepcion jasper
     * @throws SQLException excepcion base de datos
     * @throws IOException  excepcion stream
     */
    private JasperPrint fillReportAuthenticatedV2WithSubreports(Map<String, Object> parameters, String rutaReporte,
                                                                boolean conexionBD,
                                                                List<String> subreports)
            throws JRException, SQLException, IOException {
        DataSource dataSource = this.conexionBD();
        Connection conexion = null;
        if (dataSource != null) {
            conexion = dataSource.getConnection();
        }
        try {
            spddLogger.mensajeLogger("Ruta reporte: " + rutaReporte, NHSPDDConstantes.SEVERIDAD_INFO,
                    ReportsComponent.class);
            JasperPrint jasperPrint = new JasperPrint();
            String sessionId = SeverAuthenticationComponent.loginRequest(properties.getUsernameJasperServer(),
                    properties.getPasswordJasperServer(), properties.getUrlConnectJasperServer());
            URL url;

            if (parameters.containsKey(NHSPDDConstantes.PARAMETER_REPORT_PA)) {
                url = new URL(properties.getUrlConsumeJasperSeverPA() + rutaReporte);
            } else if (parameters.containsKey(PARAMETRO_HISTORICO)) {
                url = new URL(properties.getUrlConsumeJasperServerHistorico() + rutaReporte);
            } else {
                url = new URL(properties.getUrlConsumeJasperServer() + rutaReporte);
            }

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestProperty(CONST_COOKIE, CONST_JSE + sessionId);
            conn.setDoOutput(true);
            conn.setRequestMethod("GET");
            conn.connect();

            if (subreports != null && !subreports.isEmpty()) {
                for (int i = 0; i < subreports.size(); i++) {
                    sessionId = SeverAuthenticationComponent.loginRequest(properties.getUsernameJasperServer(),
                            properties.getPasswordJasperServer(), properties.getUrlConnectJasperServer());
                    URL url2 = new URL(properties.getUrlConsumeJasperServer() + subreports.get(i));
                    if (parameters.containsKey(PARAMETRO_HISTORICO)) {
                        url2 = new URL(properties.getUrlConsumeJasperServerHistorico() + subreports.get(i));
                    }
                    else if (parameters.containsKey(NHSPDDConstantes.SUB_REPORTS_JASPER_SERVE_PA)) {
                        url2 = new URL(properties.getUrlConsumeJasperSeverPA() + subreports.get(i));
                    }
                    HttpURLConnection conn2 = (HttpURLConnection) url2.openConnection();
                    conn2.setRequestProperty(CONST_COOKIE, CONST_JSE + sessionId);
                    conn2.setDoOutput(true);
                    conn2.setRequestMethod("GET");
                    conn2.connect();
                    InputStream file2 = conn2.getInputStream();
                    JasperDesign jasperDesign2 = JRXmlLoader.load(file2);
                    JasperReport jasperReport2 = JasperCompileManager.compileReport(jasperDesign2);
                    parameters.put("SUB_TEMPLATE" + i, jasperReport2);
                }
            }

            InputStream file = conn.getInputStream();
            spddLogger.mensajeLogger(CONST_PARAMETROS + parameters, NHSPDDConstantes.SEVERIDAD_INFO,
                    ReportsComponent.class);
            JasperDesign jasperDesign = JRXmlLoader.load(file);
            JasperReport jasperReport = JasperCompileManager.compileReport(jasperDesign);
            if (conexionBD) {
                jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conexion);
            } else {
                jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, new JREmptyDataSource());
            }
            return jasperPrint;
        } catch (Exception e) {
            throw new JRException(e);
        } finally {
            if (conexion != null) {
                conexion.close();
            }
        }
    }

    /**
     * Indica la autenticacion del informe
     *
     * @param parameters     Map parametros necesarios
     * @param rutaReporte    String que contiene el la ruta del reporte
     * @param rutaSubreporte String que contiene el la ruta del subreporte
     * @param conexionBD     boolean que indica si se establecion con exito la
     *                       conexion a la bd
     * @return un objeto de tipo JasperPrint que contiene la conexion establecida
     * @throws JRException  excepción de consumo de jasperserver
     * @throws SQLException excepción al intentar realizar consultas en base de
     *                      datos
     */
    private JasperPrint fillReportAuthenticatedSubreport(Map<String, Object> parameters, String rutaReporte,
                                                         String rutaSubreporte, boolean conexionBD)
            throws JRException, SQLException {
        DataSource dataSource = this.conexionBD();
        Connection conexion = null;
        if (dataSource != null) {
            conexion = dataSource.getConnection();
        }
        try {
            JasperPrint jasperPrint;
            String sessionId = SeverAuthenticationComponent.loginRequest(properties.getUsernameJasperServer(),
                    properties.getPasswordJasperServer(), properties.getUrlConnectJasperServer());
            URL url = new URL(properties.getUrlConsumeJasperServer() + rutaReporte);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestProperty(CONST_COOKIE, CONST_JSE + sessionId);
            conn.setDoOutput(true);
            conn.setRequestMethod("GET");
            conn.connect();
            InputStream file = conn.getInputStream();
            spddLogger.mensajeLogger(CONST_PARAMETROS + parameters, NHSPDDConstantes.SEVERIDAD_INFO,
                    ReportsComponent.class);
            JasperDesign jasperDesign = JRXmlLoader.load(file);
            JasperReport jasperReport = JasperCompileManager.compileReport(jasperDesign);
            parameters.put(CONST_SUB, properties.getUrlConsumeJasperServer() + rutaSubreporte);
            if (conexionBD) {
                jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conexion);
            } else {
                jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, new JREmptyDataSource());
            }
            return jasperPrint;
        } catch (Exception e) {
            throw new JRException(e);
        } finally {
            if (conexion != null) {
                conexion.close();
            }
        }
    }

    /**
     * permite llenar el informe local
     *
     * @param parameters Map parametros necesarios
     * @param folderName String que contiene el nombre del folder
     * @param reportName String que contiene le nombre del reporte
     * @param conexionBD boolean que indica si se establecion con exito la conexion
     *                   a la bd
     * @param subReporte boolean que indica si contiene subreporte o no
     * @return un objeto de tipo JasperPrint que contiene la conexion establecida
     * @throws JRException  excepción de consumo de jasperserver
     * @throws SQLException excepción al intentar realizar consultas en base de
     *                      datos
     */
    private JasperPrint fillReportLocale(Map<String, Object> parameters, String folderName, String reportName,
                                         boolean conexionBD, boolean subReporte)
            throws JRException, SQLException {
        DataSource dataSource = this.conexionBD();
        Connection conexion = null;
        if (dataSource != null) {
            conexion = dataSource.getConnection();
        }
        try {
            JasperPrint jasperPrint;
            InputStream file = ReportsComponent.class
                   .getResourceAsStream("/recursosI/" + folderName + "/" + reportName + ".jrxml");
            JasperDesign jasperDesign = JRXmlLoader.load(file);
            JasperReport jasperReport = JasperCompileManager.compileReport(jasperDesign);
            getResourcesLocale(parameters, subReporte, folderName);
            spddLogger.mensajeLogger(CONST_PARAMETROS + parameters, NHSPDDConstantes.SEVERIDAD_INFO,
                    ReportsComponent.class);
            if (conexionBD) {
                jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conexion);
            } else {
                jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, new JREmptyDataSource());
            }
            return jasperPrint;
        } catch (Exception e) {
            throw new JRException(e);
        } finally {
            if (conexion != null) {
                conexion.close();
            }
        }
    }

    /**
     * Metodo que permite obtener el subreporte de una ruta alterna
     *
     * @param parameters los parametros
     * @param subReporte indica si es subreporte
     */
    private void getResources(Map<String, Object> parameters, boolean subReporte) {
        URL rutaRecursos = ReportsComponent.class.getClassLoader().getResource("/recursosI");
        if (rutaRecursos != null) {
            if (subReporte) {
                parameters.put(CONST_SUB, rutaRecursos.toString());
            }
            parameters.put("PATH_IMAGE", rutaRecursos.toString());
        }
    }

    /**
     * Obtener los recursos locales
     *
     * @param parameters Map que contiene los parametros
     * @param subReporte boolean que infica si contiene subreporte
     * @param folderName nombre del folder
     */
    private void getResourcesLocale(Map<String, Object> parameters, boolean subReporte, String folderName) {
        URL rutaRecursos = ReportsComponent.class.getClassLoader().getResource("/recursosI/" + folderName);
        if (subReporte) {
            parameters.put(CONST_SUB, rutaRecursos.toString());
        }
    }

    /**
     * Metodo que permite traer la conexion de la BD definida en el servidor
     *
     * @return datasource encontrado
     */
    public DataSource conexionBD() {
        Context ctx;
        try {
            ctx = new InitialContext();
            DataSource ds;
            ds = (DataSource) ctx.lookup(properties.getJdni());
            return ds;
        } catch (NamingException e) {
            e.printStackTrace();
            return null;
        }
    }
}
