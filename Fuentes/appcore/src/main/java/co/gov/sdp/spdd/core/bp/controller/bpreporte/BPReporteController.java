package co.gov.sdp.spdd.core.bp.controller.bpreporte;

import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.dto.report.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.bp.icontroller.bpreporte.IBPReporteController;
import co.gov.sdp.spdd.core.bp.iservice.bpreporte.IBPReporteConsultarService;
import co.gov.sdp.spdd.core.ip.controller.ipreport.IPReporteController;
import net.sf.jasperreports.engine.JRException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Clase controller para exponer los servicios que generan los reportes
 *
 * @author Pedro Pabon
 * @version 1.0 10/08/2022
 */
@RestController
public class BPReporteController implements IBPReporteController {

    /**
     * Servicio de consulta para los reporte
     */
    @Autowired
    IBPReporteConsultarService bpReporteConsultarService;

    /**
     * Inyeccion del logger mediante el atributo spddLogger
     */
    @Autowired
    SPDDLogger spddLogger;

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPREPORTE_REPORTE_PARTICIPACION_CIUDADANA)
    @Override
    public RespuestaReporteDTO reporteParticipacionCiudadana(HttpServletResponse response, @PathVariable("idProyecto") Long idProyecto) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = bpReporteConsultarService
                    .obtenerReporteParticipacionCiudadanaPorID(response, idProyecto);

        } catch (JRException | IOException | SQLException | SpddExceptions e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_JRE,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping("/bpreporte/obtener_reporte_control_cambio/{idProyecto}")
    @Override
    public RespuestaReporteDTO obtenerReporteControlCambio(HttpServletResponse response, @PathVariable("idProyecto") Long idProyecto) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = bpReporteConsultarService
                    .obtenerReporteControlCambio(response, idProyecto);

        } catch (JRException | IOException | SQLException | SpddExceptions e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_JRE,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping("/bpreporte/obtener_reporte_control_cambio_historico/{idProyecto}")
    @Override
    public RespuestaReporteDTO obtenerReporteControlCambioHistorico(HttpServletResponse response, @PathVariable("idProyecto") Long idProyecto) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = bpReporteConsultarService
                    .obtenerReporteControlCambioHistorico(response, idProyecto);

        } catch (JRException | IOException | SQLException | SpddExceptions e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_JRE,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping("/bpreporte/obtener_reporte_iniciativa_ciudadana/{idIniciativa}")
    @Override
    public RespuestaReporteDTO obtenerReporteIniciativaCiudadana(HttpServletResponse response, @PathVariable("idIniciativa") Long idIniciativa) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = bpReporteConsultarService
                    .obtenerReporteIniciativaCiudadana(response, idIniciativa);

        } catch (JRException | IOException | SQLException | SpddExceptions e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_JRE,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }


    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPREPORTE_REPORTE_FICHA_EBI_ESPECIFICO + "/{version}/{aplicaMeta}")
    @Override
    public RespuestaReporteDTO reporteProyectoEspecificoFichaEBI(HttpServletResponse response, @PathVariable("idProyecto") Long idProyInv, @PathVariable("version") String version, @PathVariable("aplicaMeta") Integer aplicaMeta) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = bpReporteConsultarService.obtenerReporteProyectoEspecificoFichaEBI(response, idProyInv, version, aplicaMeta);
        } catch (JRException | IOException | SQLException | SpddExceptions e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_SQL,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping("/bpreporte/core_controller_poai_reporte/{id_entidad}/{anio}/{pdd}")
    @Override
    public RespuestaReporteDTO reportePlanAccionPOAI(HttpServletResponse response, @PathVariable("id_entidad") String identidad, @PathVariable("anio") String anio, @PathVariable("pdd") String pdd) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = bpReporteConsultarService.obtenerReportePlanAccionPOAI(response, identidad, anio, pdd);
        } catch (JRException | IOException | SQLException | SpddExceptions e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_SQL,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);

            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_SQL,
                    "===========> si, si llego hasta aqui <==========="), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }


    @GetMapping("/bpreporte/core_controller_bpreporte_reporte_iniciativa_ciudadana_buscar/{idLocalidad}/{idOrigen}/{idPlanDesarrollo}/{idSector}/{idLineaInversion}/{idViabilidad}")
    @Override
    public ArrayList<IniciativaCiudadanaDTO> reporteIniciativaCiudadanaBuscar(HttpServletResponse response,
                                                                              @PathVariable("idLocalidad") Long idLocalidad,
                                                                              @PathVariable("idOrigen") Long idOrigen,
                                                                              @PathVariable("idPlanDesarrollo") Long idPlanDesarrollo,
                                                                              @PathVariable("idSector") Long idSector,
                                                                              @PathVariable("idLineaInversion") Long idLineaInversion,
                                                                              @PathVariable("idViabilidad") Long idViabilidad) {
        ArrayList<IniciativaCiudadanaDTO> respuesta = new ArrayList<>();
        try {
            respuesta = bpReporteConsultarService.reporteIniciativaCiudadanaBuscar(response, idLocalidad, idOrigen, idPlanDesarrollo, idSector, idLineaInversion, idViabilidad);
        } catch (JRException | IOException | SQLException e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @GetMapping("/bpreporte/obtener_reportes-estado-proyectos/{nombreReporte}/{idSector}/{idEntidad}/{idEstado}/{idNivel1}/{idNivel2}/{idEmpresa}")
    @Override
    public RespuestaReporteDTO obtenerReportesProyectoRegistrado(HttpServletResponse response,
                                                                 @PathVariable("nombreReporte") String nombreReporte,
                                                                 @PathVariable("idSector") String idSector,
                                                                 @PathVariable("idEntidad") String idEntidad,
                                                                 @PathVariable("idEstado") Long idEstado,
                                                                 @PathVariable("idNivel1") Long idNivel1,
                                                                 @PathVariable("idNivel2") Long idNivel2,
                                                                 @PathVariable("idEmpresa") Long idEmpresa
    ) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = bpReporteConsultarService
                    .obtenerReportesProyectoRegistrado(response, nombreReporte, idSector, idEntidad, idEstado, idNivel1, idNivel2, idEmpresa
                    );

        } catch (JRException | IOException | SQLException | SpddExceptions e) {
            e.printStackTrace();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_JRE,
                    respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping("/bpreporte/core_controller_bpreporte_reporte_estado_proyecto_buscar/{idSector}/{idEntidad}/{idEstado}/{idNivel1}/{idNivel2}/{empresa}")
    @Override
    public ArrayList<ProyectoInversionDto> reporteEstadoProyectoBuscar(HttpServletResponse response,
                                                                       @PathVariable("idSector") String idSector,
                                                                       @PathVariable("idEntidad") String idEntidad,
                                                                       @PathVariable("idEstado") Long idEstado,
                                                                       @PathVariable("idNivel1") Long idNivel1,
                                                                       @PathVariable("idNivel2") Long idNivel2,
                                                                       @PathVariable("empresa") Long empresa
    ) {
        ArrayList<ProyectoInversionDto> respuesta = new ArrayList<>();
        try {
            respuesta = bpReporteConsultarService.reporteEstadoProyectoBuscar(response, idSector, idEntidad, idEstado, idNivel1, idNivel2, empresa);
        } catch (JRException | IOException | SQLException | SpddExceptions e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @GetMapping("/bpreporte/core_controller_bpreporte_reporte_ficha_ebi_buscar/{idSector}/{idEntidad}/{idEstado}/{idProyecto}/{idPlan}/{idNivel1}/{idNivel2}/{palabraClave}/{check1}/{check2}/{check3}/{check4}")
    @Override
    public ArrayList<FichaEbiBuscarDto> reporteFichaEbiBuscar(HttpServletResponse response,
                                                              @PathVariable("idSector") String idSector,
                                                              @PathVariable("idEntidad") Long idEntidad,
                                                              @PathVariable("idEstado") Long idEstado,
                                                              @PathVariable("idProyecto") Long idProyecto,
                                                              @PathVariable("idPlan") Long idPlan,
                                                              @PathVariable("idNivel1") Long idNivel1,
                                                              @PathVariable("idNivel2") Long idNivel2,
                                                              @PathVariable("palabraClave") String palabraClave,
                                                              @PathVariable("check1") Long check1,
                                                              @PathVariable("check2") Long check2,
                                                              @PathVariable("check3") Long check3,
                                                              @PathVariable("check4") Long check4
    ) {
        ArrayList<FichaEbiBuscarDto> respuesta = new ArrayList<>();
        try {
            if (palabraClave.length() == 1) {
                palabraClave = null;
            }
            respuesta = bpReporteConsultarService.reporteFichaEbiBuscar(response, idSector, idEntidad, idEstado, idProyecto, idPlan, idNivel1, idNivel2, palabraClave, check1, check2, check3, check4);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @GetMapping("/bpreporte/core_controller_bpreporte_reporte_cargar_localidad")
    @Override
    public ArrayList<Localidad> reporteCargarLocalidad(HttpServletResponse response) {
        ArrayList<Localidad> respuesta = new ArrayList<>();
        try {
            respuesta = bpReporteConsultarService.reporteCargarLocalidad(response);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @GetMapping("/bpreporte/core_controller_bpreporte_reporte_estado_proyecto_nivel_1")
    @Override
    public ArrayList<Nivel1Dto> reporteEstadoProyectoNivel1(HttpServletResponse response
    ) {
        ArrayList<Nivel1Dto> respuesta = new ArrayList<>();
        try {
            respuesta = bpReporteConsultarService.reporteEstadoProyectoNivel1(response);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @GetMapping("/bpreporte/core_controller_bpreporte_reporte_estado_proyecto_nivel_1_pdd/{idPdd}")
    @Override
    public ArrayList<Nivel1Dto> reporteEstadoProyectoNivel1Pdd(HttpServletResponse response, @PathVariable("idPdd") Long idPdd
    ) {
        ArrayList<Nivel1Dto> respuesta = new ArrayList<>();
        try {
            respuesta = bpReporteConsultarService.reporteEstadoProyectoNivel1Pdd(response, idPdd);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @GetMapping("/bpreporte/core_controller_bpreporte_reporte_estado_proyecto_nivel_2/{idNivel2}")
    @Override
    public ArrayList<Nivel2Dto> reporteEstadoProyectoNivel2(HttpServletResponse response, @PathVariable("idNivel2") Long idNivel2
    ) {
        ArrayList<Nivel2Dto> respuesta = new ArrayList<>();
        try {
            respuesta = bpReporteConsultarService.reporteEstadoProyectoNivel2(response, idNivel2);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return respuesta;
    }


}
