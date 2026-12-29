package co.gov.sdp.spdd.core.pa.controller.pareport;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReportesParamsDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.report.FiltroProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.controller.ipreport.IPReporteController;
import co.gov.sdp.spdd.core.pa.icontroller.pareport.IPAReporteController;
import co.gov.sdp.spdd.core.pa.iservice.pareport.IPAReportService;
import net.sf.jasperreports.engine.JRException;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementacion del controlador de los informes de PA
 *
 * @author Juan Camilo Perilla
 * @author Juan David Arango
 * @version 1.0 22/01/2021
 */
@RestController
public class PAReporteController implements IPAReporteController {

    @Autowired
    IPAReportService ipaReporteService;

    @Autowired
    SPDDLogger spddLogger;

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_GENERAR_REPORTE_ACTIVIDADES_DEL_PROYECTO_SIN_UBICACION_INVERSION)
    @ResponseBody
    public RespuestaReporteDTO generarReporteActividadesSinUbicacion(@RequestBody Map<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = ipaReporteService.generarReporteActividadesSinUbicacion(
                    parametros.get("codigoProyecto").toString(),
                    parametros.get("nombreProyecto").toString(),
                    parametros.get("entidadLocalidad").toString(),
                    parametros.get("planDesarrollo").toString(),
                    parametros.get("version").toString(),
                    parametros.get("vigencia").toString(),
                    Long.parseLong(parametros.get("idProyecto").toString()));
        } catch (JRException e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_JRE,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (IOException e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_IO,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SQLException e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_SQL,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_PROY_INV_POLITICAS_PUB_ASOCIADAS)
    @ResponseBody
    public RespuestaReporteDTO generarReporteProyectoInversionPoliticasPublicasAsociadas(
            @RequestBody Map<String, Object> parametros)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = ipaReporteService.generarReporteActividadesSinUbicacion(
                    parametros.get("codigoProyecto").toString(),
                    parametros.get("nombreProyecto").toString(),
                    parametros.get("entidadLocalidad").toString(),
                    parametros.get("planDesarrollo").toString(),
                    parametros.get("version").toString(),
                    parametros.get("vigencia").toString(),
                    Long.parseLong(parametros.get("idProyecto").toString()));
        } catch (JRException e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_JRE,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (IOException e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_IO,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SQLException e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_SQL,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_INCONSISTENCIAS)
    @ResponseBody
    public RespuestaReporteDTO servicioGeneralGeneracionDeReportes(@RequestBody PaInconsistenciaDTO peticion)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {

            respuesta = ipaReporteService.servicioGeneralGeneracionDeReportes(peticion);

        } catch (JRException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_JRE,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (IOException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_IO,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SQLException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_SQL,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SpddExceptions e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_POAI_SUB_REPORTS)
    @ResponseBody
    public RespuestaReporteDTO servicioGeneralReportesPoaiSubReportes(@RequestBody PaPoaiReportDTO peticion)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            HashMap<String, Object> parameters = new HashMap<>();
            List<String> subreportes = peticion.getSubreportes();
            parameters.put(NHSPDDConstantes.SUB_REPORTS_JASPER_SERVE_PA, true);
            parameters.put("ID_PROYECTO", peticion.getIdProyecto());
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, peticion.getPdd());
            parameters.put("ANIO", peticion.getAnio());
            parameters.put("ID_ENTIDAD", peticion.getEntidad());
            parameters.put("ID_DPTO", peticion.getDepartamento());
            parameters.put("ID_MUNICIPIO", peticion.getMunicipio());
            parameters.put("COD_LOCALIDAD", peticion.getLocalidad());
            parameters.put("UPZ", peticion.getUpz());
            parameters.put("UPR", peticion.getUpr());
            parameters.put("ID_SECTOR", peticion.getIdSector());
            parameters.put("NIVEL1", peticion.getNivel1());
            parameters.put("NIVEL2", peticion.getNivel2());
            parameters.put("NIVEL3", peticion.getNivel3());
            parameters.put("LOCALIZACION", peticion.getLocalizacion());
            parameters.put("ID_UBICACION", peticion.getIdUbicacion());
            parameters.put("&output=", peticion.getTypeDocument());
            parameters.put("output", peticion.getTypeDocument());
            parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
            String ruta = peticion.getNombreRepo();
            String nombre = peticion.getNombrePlantilla();
            respuesta = ipaReporteService.servicioGeneralReportesPoaiSubReportes(parameters, ruta, nombre, subreportes, false);

        } catch (JRException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_FATAL, getClass());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_JRE,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (IOException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_FATAL, getClass());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_IO,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SQLException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_FATAL, getClass());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_SQL,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SpddExceptions e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_FATAL, getClass());
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_CT_SUB_REPORTS)
    @ResponseBody
    public RespuestaReporteDTO servicioGeneralReportesCtSubReportes(@RequestBody PaCtReportDTO peticion)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            HashMap<String, Object> parameters = new HashMap<>();
            List<String> subreportes = new ArrayList<>();
            if (peticion.getIsHistoric()) {
                subreportes.add("/reports/Reportes_POAI/SR_CT_GraficaAnioMens_HIS_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_GraficaConsolidadoProyecto_HIS_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_ActividadesCTHis_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_HIS_1_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_HIS_2_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_HIS_3_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_HIS_4_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_HIS_5_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_HIS_6_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_HIS_7_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_HIS_8_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_HIS_9_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_HIS_10_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_HIS_11_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_HIS_12_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_HIS_12_Num_files/main_jrxml");
            } else {
                subreportes.add("/reports/Reportes_POAI/SR_CT_GraficaAnioMens_VA_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_GraficaConsolidadoProyecto_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_ActividadesCT_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_1_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_2_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_3_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_4_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_5_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_6_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_7_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_8_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_9_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_10_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_11_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_12_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/SR_CT_Magnitudes_12_Num_files/main_jrxml");
            }

            parameters.put(NHSPDDConstantes.SUB_REPORTS_JASPER_SERVE_PA, true);
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, peticion.getPdd());
            parameters.put("ANIO", peticion.getAnio());
            parameters.put("VERSION", peticion.getIdVersion());
            parameters.put("VALIDACION", peticion.getIdValidacion());
            parameters.put("PLANIFICACION", peticion.getIdPlanificacion());
            parameters.put("ID_ENTIDAD", peticion.getIdEntidad());
            parameters.put("NIVEL1", peticion.getIdNivel1());
            parameters.put("NIVEL2", peticion.getIdNivel2());
            parameters.put("NIVEL3", peticion.getIdNivel3());
            parameters.put("ID_PROCESO", peticion.getIdProceso());
            if (peticion.getIdProyecto() != null) {
                parameters.put("ID_PROYECTO", peticion.getIdProyecto());
            }
            parameters.put("&output=", peticion.getTypeDocument());
            parameters.put("output", peticion.getTypeDocument());
            parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
            parameters.put(NHSPDDConstantes.PARAM_BACKGROUND_REPORT_USER, peticion.getUsuarioSolicitud());
            parameters.put(NHSPDDConstantes.PARAM_BACKGROUND_REPORT_IS_ADMIN, peticion.isEsAdminAFS());
            parameters.put(NHSPDDConstantes.PARAM_BACKGROUND_FILTERS, peticion.getFiltrosUtilizados());
            // Asincrono si tiene mas de 2 entidades a generar reporte
            boolean async = (StringUtils.isNotEmpty(peticion.getIdEntidad()) && (peticion.getIdEntidad().split(",").length > 2
                    || peticion.getIdEntidad().length() < 4))
                    ||(peticion.getNombrePlantilla().contains("CT_InformeDetallado") && peticion.getIdProyecto()==null);
            String ruta = peticion.getUbicacionRepo();
            String nombre = peticion.getNombrePlantilla();
            respuesta = ipaReporteService.servicioGeneralReportesPoaiSubReportes(parameters, ruta, nombre, subreportes, async);

        } catch (JRException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_JRE,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (IOException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_IO,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SQLException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_SQL,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SpddExceptions e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_CG_SUB_REPORTS)
    @ResponseBody
    public RespuestaReporteDTO servicioGeneralReportesCgSubReportes(@RequestBody PaCgReportDTO peticion)
            throws JRException, IOException, SQLException, SpddExceptions {
        spddLogger.mensajeLogger("Ruta reporte: " + peticion.getUbicacionRepo(), NHSPDDConstantes.SEVERIDAD_INFO,
                getClass());
        HashMap<String, Object> parameters = new HashMap<>();
        List<String> subreportes = new ArrayList<>();

        if (peticion.getIsHistoric()) {

            subreportes.add("/reports/Reportes_POAI/Indicadores_CompGestion_files/main_jrxml");
            subreportes.add("/reports/Reportes_POAI/SR_HojaCalculos_files/main_jrxml");
            subreportes.add("/reports/Reportes_POAI/SR_MagnitudesIndicadores_files/main_jrxml");
            subreportes.add("/reports/Reportes_POAI/Logo_RangoAvance_files/main_jrxml");
            subreportes.add("/reports/Reportes_POAI/Logo_RangoAvance_Transcurrido_files/main_jrxml");
            subreportes.add("/reports/Reportes_POAI/Logo_RangoAvance_PDD_files/main_jrxml");

        } else {
            subreportes.add("/reports/Reportes_POAI/Indicadores_CompGestion_VA_files/main_jrxml");
            subreportes.add("/reports/Reportes_POAI/SR_HojaCalculos_files/main_jrxml");
            subreportes.add("/reports/Reportes_POAI/SR_MagnitudesIndicadores_VA_files/main_jrxml");
            subreportes.add("/reports/Reportes_POAI/Logo_RangoAvance_files/main_jrxml");
            subreportes.add("/reports/Reportes_POAI/Logo_RangoAvance_Transcurrido_files/main_jrxml");
            subreportes.add("/reports/Reportes_POAI/Logo_RangoAvance_PDD_files/main_jrxml");
        }

        parameters.put(NHSPDDConstantes.SUB_REPORTS_JASPER_SERVE_PA, true);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, peticion.getPdd());
        if (peticion.getAnio() != null && peticion.getAnio().length() == 4) {
            parameters.put("ANIO", peticion.getAnio());
        }
        // Obtiene subreporte de calculos PA principales
        obtenerSubreporteCG(peticion, parameters, subreportes);
        parameters.put("VERSION", peticion.getIdVersion());
        parameters.put("VALIDACION", peticion.getIdValidacion());
        parameters.put("PLANIFICACION", peticion.getIdPlanificacion());
        parameters.put("CODIGO_ENTIDAD", peticion.getIdEntidad());
        parameters.put("NIVEL1", peticion.getIdNivel1());
        parameters.put("NIVEL2", peticion.getIdNivel2());
        parameters.put("CODIGO_SECTOR", peticion.getIdSector());
        parameters.put("ID_LINEA_INVERSION", peticion.getIdLineaInversion());
        parameters.put("ID_PROYECTO", peticion.getIdProyecto());
        parameters.put("&output=", peticion.getTypeDocument());
        parameters.put("output", peticion.getTypeDocument());
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.PARAM_BACKGROUND_REPORT_USER, peticion.getUsuarioSolicitud());
        parameters.put(NHSPDDConstantes.PARAM_BACKGROUND_REPORT_IS_ADMIN, peticion.isEsAdminAFS());
        parameters.put(NHSPDDConstantes.PARAM_BACKGROUND_FILTERS, peticion.getFiltrosUtilizados());
        String ruta = peticion.getUbicacionRepo();
        String nombre = peticion.getNombrePlantilla();
        // Asincrono si tiene mas de 2 entidades a generar reporte
        boolean async = (StringUtils.isNotEmpty(peticion.getIdSector()) && peticion.getIdSector().equals("0"))
                || (StringUtils.isNotEmpty(peticion.getIdEntidad()) && (peticion.getIdEntidad().split(",").length > 2
                || peticion.getIdEntidad().length() < 4));
        return ipaReporteService.servicioGeneralReportesPoaiSubReportes(parameters, ruta, nombre, subreportes, async);
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_CI_SUB_REPORTS)
    @ResponseBody
    public RespuestaReporteDTO servicioGeneralReportesCiSubReportes(@RequestBody PaCgReportDTO peticion)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            HashMap<String, Object> parameters = new HashMap<>();
            List<String> subreportes = new ArrayList<>();
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, peticion.getPdd());
            if (peticion.getAnio() != null && peticion.getAnio().length() == 4) {
                parameters.put("ANIO", peticion.getAnio());
            }
            // Obtención de subreportes para CI
            obtenerSubreporteCI(peticion, parameters, subreportes);
            parameters.put("VERSION", peticion.getIdVersion());
            parameters.put("VALIDACION", peticion.getIdValidacion());
            parameters.put("PLANIFICACION", peticion.getIdPlanificacion());
            parameters.put("CODIGO_ENTIDAD", peticion.getIdEntidad());
            parameters.put("NIVEL1", peticion.getIdNivel1());
            parameters.put("NIVEL2", peticion.getIdNivel2());
            parameters.put("CODIGO_SECTOR", peticion.getIdSector());
            parameters.put("ID_PROYECTO", peticion.getIdProyecto());
            parameters.put("&output=", peticion.getTypeDocument());
            parameters.put("output", peticion.getTypeDocument());
            parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
            parameters.put(NHSPDDConstantes.SUB_REPORTS_JASPER_SERVE_PA, true);
            parameters.put(NHSPDDConstantes.PARAM_BACKGROUND_REPORT_USER, peticion.getUsuarioSolicitud());
            parameters.put(NHSPDDConstantes.PARAM_BACKGROUND_REPORT_IS_ADMIN, peticion.isEsAdminAFS());
            parameters.put(NHSPDDConstantes.PARAM_BACKGROUND_FILTERS, peticion.getFiltrosUtilizados());
            String ruta = peticion.getUbicacionRepo();
            String nombre = peticion.getNombrePlantilla();
            // Asincrono si tiene mas de 2 entidades a generar reporte
            boolean async = (StringUtils.isNotEmpty(peticion.getIdSector()) && peticion.getIdSector().equals("0"))
                    || (StringUtils.isNotEmpty(peticion.getIdEntidad()) && ((peticion.getIdEntidad().split(",").length > 2
                    || (peticion.getIdEntidad().split(";").length > 2)
                    || peticion.getIdEntidad().length() < 4)));
            respuesta = ipaReporteService.servicioGeneralReportesPoaiSubReportes(parameters, ruta, nombre, subreportes, async);

        } catch (JRException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_JRE,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (IOException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_IO,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SQLException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_SQL,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SpddExceptions e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    /**
     * Obtiene el subreporte adecuado conforme al tipo de reporte y filtros
     *
     * @param peticion    DTO con solicitud de generacion de reporte
     * @param parameters  parametros del reporte a evaluar
     * @param subreportes List destino
     */
    private void obtenerSubreporteCG(
            PaCgReportDTO peticion, HashMap<String, Object> parameters, List<String> subreportes) {
        if (peticion.getIsHistoric()) {
            if (parameters.containsKey("ANIO")) {
                subreportes.add("/reports/Reportes_POAI/Subreporte_PA_Por_Vigencia_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/Subreporte_PA_Por_Vigencia_Meta_files/main_jrxml");
            } else {
                subreportes.add("/reports/Reportes_POAI/Subreporte_PA_Todas_Vigencias_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/Subreporte_PA_Todas_Vigencias_Meta_files/main_jrxml");
            }
        } else {
            if (parameters.containsKey("ANIO")) {
                subreportes.add("/reports/Reportes_POAI/Subreporte_PA_Por_Vigencia_VA_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/Subreporte_PA_Por_Vigencia_Meta_VA_files/main_jrxml");
            } else {
                subreportes.add("/reports/Reportes_POAI/Subreporte_PA_Todas_Vigencias_VA_files/main_jrxml");
                subreportes.add("/reports/Reportes_POAI/Subreporte_PA_Todas_Vigencias_Meta_VA_files/main_jrxml");
            }
        }
    }

    /**
     * Obtiene el subreporte adecuado conforme al tipo de reporte y filtros
     *
     * @param peticion    DTO con solicitud de generacion de reporte
     * @param parameters  parametros del reporte a evaluar
     * @param subreportes List destino
     */
    private void obtenerSubreporteCI(
            PaCgReportDTO peticion, HashMap<String, Object> parameters, List<String> subreportes) {
        if (peticion.getIsHistoric()) {
            if (parameters.containsKey("ANIO")) {
                if (peticion.getUbicacionRepo().contains("Componente_de_Inversion_por_Estructura_del_Plan_de_Desarrollo")) {
                    subreportes.add("/reports/Reportes_POAI/Subreporte_PA_Por_Vigencia_files/main_jrxml");
                } else {
                    subreportes.add("/reports/Reportes_POAI/Subreporte_PA_Por_Vigencia_Reservas_files/main_jrxml");
                }
            } else {
                subreportes.add("/reports/Reportes_POAI/Subreporte_PA_Todas_Vigencias_files/main_jrxml");
            }
        } else {
            if (parameters.containsKey("ANIO")) {
                if (peticion.getUbicacionRepo().contains("Componente_de_Inversion_por_Estructura_del_Plan_de_Desarrollo")) {
                    subreportes.add("/reports/Reportes_POAI/Subreporte_PA_Por_Vigencia_VA_files/main_jrxml");
                } else {
                    subreportes.add("/reports/Reportes_POAI/Subreporte_PA_Por_Vigencia_Reservas_VA_files/main_jrxml");
                }
            } else {
                subreportes.add("/reports/Reportes_POAI/Subreporte_PA_Todas_Vigencias_VA_files/main_jrxml");
            }
        }
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_IA_SUB_REPORTS)
    @ResponseBody
    public RespuestaReporteDTO servicioGeneralReportesIaSubReportes(@RequestBody PaIaReportDTO peticion)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            HashMap<String, Object> parameters = new HashMap<>();
            List<String> subreportes = new ArrayList<>();

            parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, peticion.getPdd());
            parameters.put("ANIO", peticion.getAnio());
            parameters.put("VERSION", peticion.getIdVersion());
            parameters.put("PLANIFICACION", peticion.getIdPlanificacion());
            parameters.put("ENTIDAD", peticion.getIdEntidad());
            parameters.put("PROYECTO", peticion.getIdProyecto());
            parameters.put("TIPO", peticion.getIdTipo());
            parameters.put("&output=", peticion.getTypeDocument());
            parameters.put("output", peticion.getTypeDocument());
            parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);

            String ruta = peticion.getUbicacionRepo();
            String nombre = peticion.getNombrePlantilla();

            respuesta = ipaReporteService.servicioGeneralReportesPoaiSubReportes(parameters, ruta, nombre, subreportes, false);

        } catch (JRException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_JRE,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (IOException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_IO,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SQLException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_SQL,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SpddExceptions e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_CRP_SUB_REPORTS)
    @ResponseBody
    public RespuestaReporteDTO servicioGeneralReportesCrpSubReportes(@RequestBody PaCrpReportDTO peticion)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            HashMap<String, Object> parameters = new HashMap<>();
            List<String> subreportes = new ArrayList<>();

            parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, peticion.getPdd());
            parameters.put("ALCALDIA", peticion.getIdAlcaldia());
            parameters.put("PROYECTO", peticion.getIdProyecto());
            parameters.put("&output=", peticion.getTypeDocument());
            parameters.put("output", peticion.getTypeDocument());
            parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);

            String ruta = peticion.getUbicacionRepo();
            String nombre = peticion.getNombrePlantilla();

            respuesta = ipaReporteService.servicioGeneralReportesPoaiSubReportes(parameters, ruta, nombre, subreportes, false);

        } catch (JRException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_JRE,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (IOException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_IO,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SQLException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_SQL,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SpddExceptions e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_UI_SUB_REPORTS)
    @ResponseBody
    public RespuestaReporteDTO servicioGeneralReportesUiSubReportes(@RequestBody PaUiReportDTO peticion)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            HashMap<String, Object> parameters = new HashMap<>();
            List<String> subreportes = new ArrayList<>();

            parameters.put("PDD", peticion.getPdd());
            parameters.put("VERSION", peticion.getVersion());
            parameters.put("ID_LS_PROCESO", peticion.getIdLsProceso());
            parameters.put("URL", peticion.getUrlMapa());
            parameters.put("ANIO", peticion.getAnio());
            parameters.put("PLANIFICACION", peticion.getIdPlanificacion());
            parameters.put("FECHA", peticion.getFecha());
            parameters.put("VALIDACION", peticion.getIdValidacion());
            parameters.put("ID_PROYECTO", "0");
            parameters.put("ID_PA_UBICACION", peticion.getIdPaUbicacion());
            parameters.put("LOCALIDAD", peticion.getLocalidad());

            parameters.put("&output=", peticion.getTypeDocument());
            parameters.put("output", peticion.getTypeDocument());
            parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);

            String ruta = peticion.getUbicacionRepo();
            String nombre = peticion.getNombrePlantilla();
            parameters.put(NHSPDDConstantes.PARAM_BACKGROUND_REPORT_USER, peticion.getUsuarioSolicitud());
            parameters.put(NHSPDDConstantes.PARAM_BACKGROUND_REPORT_IS_ADMIN, peticion.isEsAdminAFS());
            parameters.put(NHSPDDConstantes.PARAM_BACKGROUND_FILTERS, peticion.getFiltrosUtilizados());
            // Asincrono si tiene mas de 2 entidades a generar reporte
            boolean async = (StringUtils.isNotEmpty(peticion.getIdEntidad()) && (peticion.getIdEntidad().split(",").length > 2
                    || peticion.getIdEntidad().length() < 4));

            respuesta = ipaReporteService.servicioGeneralReportesPoaiSubReportes(parameters, ruta, nombre, subreportes, async);

        } catch (JRException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_JRE,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (IOException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_IO,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SQLException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_SQL,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SpddExceptions e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_PA)
    @ResponseBody
    public RespuestaReporteDTO servicioGenericoReportesPA(@RequestBody RespuestaReporteDTO reporteDTO)
            throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {

            respuesta = ipaReporteService.servicioGenericoReportesPA(reporteDTO);

        } catch (JRException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_JRE,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (IOException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_IO,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SQLException e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_SQL,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        } catch (SpddExceptions e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_ALL_PA_SELECT_PDD)
    public GenericoDTO getPaAllSelectPdd() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaAllSelectPdd();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    /**
     * Metodo general para obtener las fechas de corte y pasarlas como parametro
     *
     * @param idPlanificacion planificación para obtener fecha corte
     * @return un objeto de tipo PaAfsPlanificacionDTO que contiene fecha corte
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_OBTENER_FECHA_CORTE_REPORTES_PA)
    @Override
    public PaAfsPlanificacionDTO obtenerPlanificacionPorId(@PathVariable("idPlanificacion") Long idPlanificacion)
            throws SpddExceptions {
        return ipaReporteService.obtenerPlanificacionPorId(idPlanificacion);
    }

    /**
     * Metodo general para obtener las fechas de corte y pasarlas como parametro
     *
     * @param idPlanificacion planificación para obtener fecha corte
     * @return un objeto de tipo PaAfsPlanificacionDTO que contiene fecha corte
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_OBTENER_FECHA_CORTE_APERTURA_PA)
    @Override
    public PaAfsPlanAperturaDTO obtenerFechaCorteReporteApertura(@PathVariable("idPlanificacion") Long idPlanificacion)
            throws SpddExceptions {
        return ipaReporteService.obtenerFechaCorteReporteApertura(idPlanificacion);
    }

    /**
     * Metodo general para obtener las fechas de corte y pasarlas como parametro
     *
     * @param idPlanificacion planificación para obtener fecha corte
     * @return un objeto de tipo PaAfsPlanValidacionDTO que contiene fecha corte
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_OBTENER_FECHA_CORTE_VALIDACION_PA)
    @Override
    public PaAfsPlanValidacionDTO obtenerFechaCorteReporteValidacion(
            @PathVariable("idPlanificacion") Long idPlanificacion) throws SpddExceptions {
        return ipaReporteService.obtenerFechaCorteReporteValidacion(idPlanificacion);
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_VERSION)
    public GenericoDTO getPaSelectVersion() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaSelectVersion();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_ENTIDAD)
    @Override
    public GenericoDTO getPaSelectEntidad(@PathVariable("idArgumento") Long idArgumento,
                                          @PathVariable("idPlanificacion") Long idPlanificacion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaSelectEntidad(idArgumento, idPlanificacion);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_PLANIFICACION_VIGENTE_POAI)
    @Override
    public GenericoDTO obtenerListaPlanificacionesVigentesPOAI(
            @PathVariable("codigoEntidad") String codigoEntidad, @PathVariable("anio") Long anio) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.obtenerListaPlanificacionesVigentesPOAI(codigoEntidad, anio);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_ENTIDAD_ULTIMA_VERSION)
    @Override
    public GenericoDTO getPaSelectEntidadUltimaVersion(@PathVariable("idArgumento") Long idArgumento) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaSelectEntidadUltimaVersion(idArgumento);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_GENERAR_REPORTE_PROYECTO_RECURSOS_SIN_PROGRAMAR)
    public RespuestaReporteDTO generarReporteProyectoRecursosSinProgramar(
            @RequestBody HashMap<String, Object> parametros) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = ipaReporteService.generarReporteProyectoRecursosSinProgramar(parametros);
        } catch (JRException | IOException | SQLException e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_IO,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_GENERAR_REPORTE_ACTIVIDADES_VIGENTES_SIN_PROGRAMAR)
    public RespuestaReporteDTO generarReporteAtividadesVigentesSinProgramacion(
            @RequestBody HashMap<String, Object> parametros) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = ipaReporteService.generarReporteAtividadesVigentesSinProgramacion(parametros);
        } catch (JRException | IOException | SQLException e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_IO,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_GENERAR_REPORTE_GRUPO_ETARIO_SIN_PROGRAMACION)
    public RespuestaReporteDTO generarReporteGrupoEtarioSinProgramacion(HashMap<String, Object> parametros) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = ipaReporteService.generarReporteGrupoEtarioSinProgramacion(parametros);
        } catch (JRException | IOException | SQLException e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_IO,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    // *********************Junior Bonilla - Savne SAS - Reportes PA CRP CI
    // *********************
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_LOCATIONS_ID)
    @Override
    public GenericoDTO consultarPaUiIdUbicacion_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.consultarPaUiIdUbicacion_Sv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_LOCATIONS_TYPE_CODES)
    @Override
    public GenericoDTO consultarPaUiCodUbicacion_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            String[] arrayIds = param.split(",");
            List<Long> ubicacionesId = new ArrayList<>();
            for (String ubicacion : arrayIds)
                ubicacionesId.add(Long.valueOf(ubicacion));
            respuesta = ipaReporteService.consultarPaUiCodUbicacion_Sv(ubicacionesId);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }
    // *********************Junior Bonilla - Savne SAS - Reportes PA CRP CI
    // *********************

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CRP_SELECT_PDD)
    @Override
    public GenericoDTO getCRPSelectPdd_Ct() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getCrpSelectPddSv();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CRP_SELECT_ENTIDAD)
    @Override
    public GenericoDTO getPACRPSelectEntidad_Ct() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPACRPSelectEntidadSv();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CRP_VALIDATE_PDD_PARAMS)
    @Override
    public GenericoDTO getPACRPGetParameters_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPACRPGetParametersSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CRP_SELECT_PROJECT)
    @Override
    public GenericoDTO getPACRPSelectProject_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPACRPSelectProjectSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    // ********************* Junior Bonilla - Savne SAS - Reportes PA POAI CI
    // *********************

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_ANIO)
    @Override
    public GenericoDTO getPAPOAISelectAnio_Ct(@RequestBody String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPAPOAISelectAnioSv(pdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_ENTIDAD)
    @Override
    public GenericoDTO getPaPOAISelectEntidad_Ct() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaPOAISelectEntidadSv();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_LOCALIDAD)
    @Override
    public GenericoDTO getPaPOAISelectLocalidad_Ct() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaPOAISelectLocalidadSv();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_VALIDATE_ENTIDAD)
    @Override
    public GenericoDTO getPaPOAISelectValidarEntidad_Ct(@RequestBody String entidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaPOAISelectValidarEntidadSv(entidad);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_UPZ)
    @Override
    public GenericoDTO getPaPOAISelectUpz_Ct(@RequestBody String localidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaPOAISelectUpzSv(localidad);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_UPR)
    @Override
    public GenericoDTO getPaPOAISelectUpr_Ct(@RequestBody String localidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaPOAISelectUprSv(localidad);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_DEPARTAMENTO)
    @Override
    public GenericoDTO getPaPOAISelectDepartamento_Ct() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaPOAISelectDepartamentoSv();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_MUNICIPIO)
    @Override
    public GenericoDTO getPaPOAISelectMunicipio_Ct(@RequestBody String departamento) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaPOAISelectMunicipioSv(departamento);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_UBICACIONES_ID)
    @Override
    public GenericoDTO getPaPOAISelectUbicaciones_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaPOAISelectUbicacionesSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_PROYECTO)
    @Override
    public GenericoDTO getPaPOAISelectProyecto_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaPOAISelectProyectoSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_SECTOR)
    @Override
    public GenericoDTO getPaPOAISelectSector_Ct() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaPOAISelectSectorSv();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_ENTIDAD_SEC)
    @Override
    public GenericoDTO getPaPOAISelectEntidadSec_Ct(@RequestBody String sector) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaPOAISelectEntidadSecSv(sector);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_NIVEL1)
    @Override
    public GenericoDTO getPaPOAISelectNivel1_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaPOAISelectNivel1Sv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_NIVEL2)
    @Override
    public GenericoDTO getPaPOAISelectNivel2_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaPOAISelectNivel2Sv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }
    // *********************Junior Bonilla - Savne SAS - Reportes PA IA
    // *********************

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_VERSION)
    @Override
    public GenericoDTO getPaIaSelectVersion_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaIaSelectVersionSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_FECHA)
    @Override
    public GenericoDTO getPaIaSelectFecha_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaIaSelectFechaSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_ENTIDAD)
    @Override
    public GenericoDTO getPaIaSelectEntidad_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaIaSelectEntidadSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_PROYECTO)
    @Override
    public GenericoDTO getPaIaSelectProyecto_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaIaSelectProyectoSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_TIPO)
    @Override
    public GenericoDTO getPaIaSelectTipo_Ct() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaIaSelectTipoSv();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_DATE_BY_PLAN)
    @Override
    public GenericoDTO getPaIaDateByPlan_Ct(@RequestBody String plan) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaIaDateByPlanSv(plan);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }
    // *********************Junior Bonilla - Savne SAS - Reportes PA Componente de
    // gestion *********************

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_VERSION)
    @Override
    public GenericoDTO getPaCgSelectVersion_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCgSelectVersionSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_FECHA)
    @Override
    public GenericoDTO getPaCgSelectFecha_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCgSelectFechaSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_ENTIDAD)
    @Override
    public GenericoDTO getPaCgSelectEntidad_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCgSelectEntidadSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_NIVEL1)
    @Override
    public GenericoDTO getPaCgSelectNivel1_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCgSelectNivel1Sv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_NIVEL2)
    @Override
    public GenericoDTO getPaCgSelectNivel2_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCgSelectNivel2Sv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_SECTOR)
    @Override
    public GenericoDTO getPaCgSelectSector_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCgSelectSectorSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_ALCALDIA)
    @Override
    public GenericoDTO getPaCgSelectAlcaldia_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCgSelectAlcaldiaSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_LINEA_INVERSION)
    @Override
    public GenericoDTO getPaCgSelectLineaInversion_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCgSelectLineaInversionSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_EQUIPAMIENTO)
    @Override
    public GenericoDTO getPaUiSelectEquipamiento_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUiSelectEquipamientoSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_VALID_ESTATE_PLANIFICACION)
    @Override
    public GenericoDTO getPaCgSelectValidatePLanificaion_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCgSelectValidatePLanificaionSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }
    // *********************Reportes PA CT*********************

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CT_SELECT_PROYECTO)
    @Override
    public GenericoDTO getPaCtSelectProyecto_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCtSelectProyectoSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CT_SELECT_NIVEL1)
    @Override
    public GenericoDTO getPaCtSelectNivel1_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCtSelectNivel1Sv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CT_SELECT_NIVEL2)
    @Override
    public GenericoDTO getPaCtSelectNivel2_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCtSelectNivel2Sv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CT_SELECT_NIVEL3)
    @Override
    public GenericoDTO getPaCtSelectNivel3_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCtSelectNivel3Sv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_CT_SELECT_PDD_NIVELES)
    @Override
    public GenericoDTO getPaCtSelectnivelsPdd_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCtSelectnivelsPddSv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    // *********************Fernando Manjarres Reportes PA Corpodesarrollo CI
    // *********************
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_PDD)
    @Override
    public GenericoDTO getPaCiSelectPdd_Ct(@RequestBody String reporte) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCiSelectPddSv(reporte);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_ANIO)
    @Override
    public GenericoDTO getPaCiSelectAnio_Ct(@RequestBody String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCiSelectAnioSv(pdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_VERSION)
    @Override
    public GenericoDTO getPaCiSelectVersion_Ct(@RequestBody String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCiSelectVersionSv(pdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_FECHA)
    @Override
    public GenericoDTO getPaCiSelectFecha_Ct(@RequestBody String para) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCiSelectFechaSv(para);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_ENTIDAD)
    @Override
    public GenericoDTO getPaCiSelectEntidad_Ct(@RequestBody String para) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCiSelectEntidadSv(para);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_SECTOR)
    @Override
    public GenericoDTO getPaCiSelectSector_Ct(@RequestBody String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCiSelectSectorSv(pdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_NIVEL1)
    @Override
    public GenericoDTO getPaCiSelectNivel1_Ct(@RequestBody String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCiSelectNivel1Sv(pdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_NIVEL2)
    @Override
    public GenericoDTO getPaCiSelectNivel2_Ct(@RequestBody String nivel1) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaCiSelectNivel2Sv(nivel1);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }
    // *********************Junior Bonilla - Savne SAS - Reportes PA Ubicacion de
    // inversion*********************

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_ENTIDAD)
    @Override
    public GenericoDTO getPaUISelectEntidad_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUISelectEntidad_Sv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_PROYECTO)
    @Override
    public GenericoDTO getPaUISelectProyectos_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUISelectProyecto_Sv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_METAS)
    @Override
    public GenericoDTO getPaUISelectMetas_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUISelectMetas_Sv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_NIVEL3)
    @Override
    public GenericoDTO getPaUISelectNivel3_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUISelectNivel3_Sv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_NIVEL4)
    @Override
    public GenericoDTO getPaUISelectNivel4_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUISelectNivel4_Sv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_NIVEL5)
    @Override
    public GenericoDTO getPaUISelectNivel5_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUISelectNivel5_Sv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_NIVEL6)
    @Override
    public GenericoDTO getPaUISelectNivel6_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUISelectNivel6_Sv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_NIVEL7)
    @Override
    public GenericoDTO getPaUISelectNivel7_Ct(@RequestBody String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUISelectNivel7_Sv(param);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    // *********************Fernando Manjarres Reportes PA Corpodesarrollo UI
    // *********************
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_TEMAT)
    @Override
    public GenericoDTO getPaUiSelectTemaT_Ct(@RequestBody String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUiSelectTemaTSv(pdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_POLITICA)
    @Override
    public GenericoDTO getPaUiSelectPolitica_Ct(@RequestBody String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUiSelectPoliticaSv(pdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_PROYECTO)
    @Override
    public GenericoDTO getPaUiSelectProyecto_Ct(@RequestBody String para) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUiSelectProyectoSv(para);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_ETARIO)
    @Override
    public GenericoDTO getPaUiSelectEtario_Ct(@RequestBody String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUiSelectEtarioSv(pdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_CONDICIONES)
    @Override
    public GenericoDTO getPaUiSelectCondiciones_Ct(@RequestBody String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUiSelectCondicionesSv(pdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_LOCALIZACION)
    @Override
    public GenericoDTO getPaUiSelectLocalizacion_Ct(@RequestBody String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUiSelectLocalizacionSv(pdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_LOCALIDAD)
    @Override
    public GenericoDTO getPaUiSelectLocalidad_Ct(@RequestBody String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUiSelectLocalidadSv(pdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_UPZ)
    @Override
    public GenericoDTO getPaUiSelectUPZ_Ct(@RequestBody String localidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUiSelectUPZSv(localidad);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_UPR)
    @Override
    public GenericoDTO getPaUiSelectUPR_Ct(@RequestBody String localidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUiSelectUPRSv(localidad);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_DEPARTAMENTO)
    @Override
    public GenericoDTO getPaUiSelectDepartamento_Ct(@RequestBody String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUiSelectDepartamentoSv(pdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_MUNICIPIO)
    @Override
    public GenericoDTO getPaUiSelectMunicipio_Ct(@RequestBody String depa) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUiSelectMunicipioSv(depa);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_NIVEL)
    @Override
    public GenericoDTO getPaUiSelectNivel_Ct(@RequestBody String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUiSelectNivelSv(pdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_NIVELV)
    @Override
    public GenericoDTO getPaUiSelectNivelV_Ct(@RequestBody String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUiSelectNivelVSv(pdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_METAP)
    @Override
    public GenericoDTO getPaUiSelectMetaP_Ct(@RequestBody String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.getPaUiSelectMetaPSv(pdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CONSULTAR_PROYECTO_INVERSION_REPORTES_PA)
    @Override
    public GenericoDTO consultarProyectosInversion(@RequestBody FiltroProyectoInversionDTO filtroProyectoInversionDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.consultarProyectosInversion(filtroProyectoInversionDTO.getCodigoEntidad(),
                    filtroProyectoInversionDTO.getIdPLanDesarrollo());
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CONSULTAR_UBI_DETALLE_DEPARTAMENTOS)
    @Override
    public GenericoDTO obtenerUbiDetalleDepartamentos() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.obtenerUbiDetalleDepartamentos();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CONSULTAR_UBI_DETALLE_CIUDADES)
    @Override
    public GenericoDTO obtenerUbiDetalleCiudades(@PathVariable("codDepartamento") String codDepartamento)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.obtenerUbiDetalleCiudades(codDepartamento);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CONSULTAR_POLITICA_PUBLICA_PLAN_DESARROLLO)
    @Override
    public GenericoDTO obtenerPoliticaPublicaPorPlandeDesarrollo(
            @PathVariable("idPlanDesarrollo") Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.obtenerPoliticaPublicaPorPlandeDesarrollo(idPlanDesarrollo);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    /**
     * Metodo que permite obtener Todas Upz Vista Ubicacion
     *
     * @param nombreLoc String que contiene el nombre de la localidad
     * @return un objeto de tipo GenericoDTO que contiene la informacion
     */
    @GetMapping(NHSPDDConstantes.CONSULTAR_UPZ_VISTA_UBICACION)
    @Override
    public GenericoDTO obtenerTodasUpzVistaUbicacion(@PathVariable("nombreLoc") String nombreLoc) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.obtenerTodasUpzVistaUbicacion(nombreLoc);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CONSULTAR_UPR_VISTA_UBICACION)
    @Override
    public GenericoDTO obtenerTodasUprVistaUbicacion(@PathVariable("nombreLoc") String nombreLoc)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.obtenerTodasUprVistaUbicacion(nombreLoc);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CONSULTAR_ENTIDADES_SECTOR)
    @Override
    public GenericoDTO obtenerEntidadesPorSector(@PathVariable("version") Long version,
                                                 @PathVariable("idPlanificacion") Long idPlanificacion, @PathVariable("codSector") String codSector)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.obtenerEntidadesPorSector(version, codSector, idPlanificacion);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CONSULTAR_ENTIDADES_SECTOR_ULTIMA_VERSION)
    @Override
    public GenericoDTO obtenerEntidadesPorSectorUltimaVersion(@PathVariable("version") Long version,
                                                              @PathVariable("codSector") String codSector) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.obtenerEntidadesPorSectorUltimaVersion(version, codSector);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CONSULTAR_LOCALIDADES_EVW)
    @Override
    public GenericoDTO obtenerLocalidadeaEVW() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.obtenerLocalidadeaEVW();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.OBTENER_CONDICION_POBLACIONAL_POR_ID_POBLACION)
    @Override
    public GenericoDTO obtenerCondicionesPoblacionPorIdPoblacion(@RequestBody ReportesParamsDTO reportesParamsDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.obtenerCondicionesPoblacionPorIdPoblacion(reportesParamsDTO);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.OBTENER_ARGUMENTO_CONDICION_POBLACIONAL_POR_ID_POBLACION)
    @Override
    public GenericoDTO obtenerArgumentoCondicionesPoblacionPorIdPoblacion(
            @RequestBody ReportesParamsDTO reportesParamsDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.obtenerArgumentoCondicionesPoblacionPorIdPoblacion(reportesParamsDTO);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.OBTENER_PROYECTOS_HISTORICOS_UBICACION_DE_LA_INVERSION)
    @Override
    public GenericoDTO obtenerProyectosHistoricosUbicacionDeLaInversion(
            @RequestBody ReportesParamsDTO reportesParamsDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.obtenerProyectosHistoricosUbicacionDeLaInversion(reportesParamsDTO);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_OBTENER_PROYECTOS_HISTORICOS_POAI)
    @Override
    public GenericoDTO obtenerProyectosHistoricosPoai(@RequestBody ReportesParamsDTO reportesParamsDTO) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.obtenerProyectosHistoricosPoai(reportesParamsDTO);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_OBTENER_PROYECTOS_VA_POAI)
    @Override
    public GenericoDTO obtenerProyectosVaPoai(@RequestBody ReportesParamsDTO reportesParamsDTO) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.obtenerProyectosVaPoai(reportesParamsDTO);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_OBTENER_PROYECTOS_HISTORICOS_IA_SEGUIMIENTO)
    @Override
    public GenericoDTO obtenerProyectosHistoricosIaSeguimiento(@RequestBody ReportesParamsDTO reportesParamsDTO) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.obtenerProyectosHistoricosIaSeguimiento(reportesParamsDTO);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_OBTENER_PROYECTOS_HISTORICOS_IA_APERTURA)
    @Override
    public GenericoDTO obtenerProyectosHistoricosIaApertura(@RequestBody ReportesParamsDTO reportesParamsDTO) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipaReporteService.obtenerProyectosHistoricosIaApertura(reportesParamsDTO);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES,
                            null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

}
