package co.gov.sdp.spdd.core.ip.controller.ipreport;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.dto.ip.HisVPddDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddReporteRecursosNivelDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.SectorSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.icontroller.ipreport.IIPReporteController;
import co.gov.sdp.spdd.core.ip.iservice.ipreport.IIPReporteService;
import net.sf.jasperreports.engine.JRException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Controlador encargado de exponer los servicios para los reportes de IP
 *
 * @author Nicolas Zuluaga
 * @version 1.0 30/09/2020
 */
@RestController
public class IPReporteController implements IIPReporteController {

    @Autowired
    private IIPReporteService iipReporteService;

    @Autowired
    SPDDLogger spddLogger;

    @Override
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_ESTRUCTURA_DEL_POT)
    public RespuestaReporteDTO generarReporteEstructuraPOT(@PathVariable("idPOT") Long idPOT,
                                                           @PathVariable("formatoArchivo") Long formatoArchivo) throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = iipReporteService.generarReporteEstructuraPOT(idPOT, formatoArchivo);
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
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_ESTRUCTURA_PDD_ESTRUCTURA_POT)
    @ResponseBody
    public RespuestaReporteDTO generarReporteEstructuraPDDPOT(@PathVariable("idPOT") Long idPOT,
                                                              @PathVariable("formatoArchivo") Long formatoArchivo) throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = iipReporteService.generarReporteEstructuraPDDPOT(idPOT, formatoArchivo);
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
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_RECURSOS_POR_NIVEL_Y_SECTOR)
    @ResponseBody
    public RespuestaReporteDTO generarReporteRecursosPorNivelYSector(@RequestBody PddReporteRecursosNivelDTO peticion)
            throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = iipReporteService.generarReporteRecursosPorNivelYSector(peticion.getIdPdd(),
                    peticion.getCodigoSector(), peticion.getVersion(), peticion.getFormatoArchivo());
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
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @Override
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_CARGAR_TODOS_SECTORES_SEGURIDAD)
    @ResponseBody
    public RespuestaApiDTO<SectorSeguridadDTO> cargarTodosSectoresSeguridad() {
        return iipReporteService.cargarTodosSectoresSeguridad();
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_RECURSOS_SECTOR)
    @ResponseBody
    public RespuestaReporteDTO generarReporteRecursosPorSector(@RequestBody PddReporteRecursosNivelDTO peticion)
            throws SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = iipReporteService.generarReporteRecursosPorSector(peticion.getIdPdd(),
                    peticion.getCodigoSector(), peticion.getVersion(), peticion.getFormatoArchivo());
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
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_RECURSOS_GLOBAL)
    public RespuestaReporteDTO generarReporteRecursosGlobal(@RequestBody PddReporteRecursosNivelDTO peticion)
            throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = iipReporteService.generarReporteRecursosGlobal(peticion.getIdPdd(), peticion.getVersion(),
                    peticion.getCodigoNivel(), peticion.getIdAtributo(), peticion.getCodigoSector(),
                    peticion.getFormatoArchivo());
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_PDL_META_PRODUCTO_INDICADORES_POR_ID_PDL)
    @Override
    public RespuestaReporteDTO generarReportePdlMetaProductoIndicadoresPorIdPdl(@PathVariable("idPdl") Long idPdl,
                                                                                @PathVariable("formatoArchivo") Long formatoArchivo)
            throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = iipReporteService.generarReportePdlMetaProductoIndicadoresPorIdPdl(idPdl, formatoArchivo);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_PLAN_DE_DESARROLLO_LOCAL)
    @Override
    public RespuestaReporteDTO generarReporteEstructuraPlanDeDesarrolloLocal(@PathVariable("idPdl") Long idPdl,
                                                                             @PathVariable("formatoArchivo") Long formatoArchivo)
            throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = iipReporteService.generarReporteEstructuraPlanDeDesarrolloLocal(idPdl, formatoArchivo);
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


    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_PLAN_PLURIANUAL_INVERSION_PARA_CUATRO_ANIOS_POR_ALCALDIA_LOCAL)
    @Override
    public RespuestaReporteDTO generarReportePlanPlurianualInversionParaCuatroAniosPorAlcaldiaLocal(@PathVariable("idPpi") Long idPpi,
                                                                                                    @PathVariable("formatoArchivo") Long formatoArchivo) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();

        try {
            respuesta = iipReporteService.generarReportePlanPlurianualInversionParaCuatroAniosPorAlcaldiaLocal(idPpi, formatoArchivo);
        } catch (JRException | IOException | SQLException | SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }

        return respuesta;
    }


    // -------Metodos para validar selects de recursos gloabl en el front
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_OBTENER_PDD_POR_ID_PDD_Y_VERSION)
    @Override
    public PddDTO obtenerPddPorIdPddYversion(@PathVariable("idPdd") Long idPdd, @PathVariable("version") String version)
            throws SpddExceptions {
        PddDTO respuesta = new PddDTO();
        try {
            respuesta = iipReporteService.obtenerPddPorIdPddYversion(idPdd, version);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_OBTENER_HISV_PDD_POR_ID_PDD_Y_VERSION)
    @Override
    public HisVPddDTO obtenerHisVPddPorIdPddYVersion(@PathVariable("idPdd") Long idPdd,
                                                     @PathVariable("version") String version) throws SpddExceptions {
        HisVPddDTO respuesta = new HisVPddDTO();
        try {
            respuesta = iipReporteService.obtenerHisVPddPorIdPddYVersion(idPdd, version);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_OBTENER_TODOS_HISV_PDD_NIVEL_POR_ID_HISPDD)
    @Override
    public GenericoDTO obtenerHisVPddNivelPorIdHisPlanDesarrollo(@PathVariable("idhisPdd") Long idHisPlanDesarrollo)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = iipReporteService.obtenerHisVPddNivelPorIdHisPlanDesarrollo(idHisPlanDesarrollo);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }
        return respuesta;
    }


    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_PONDERACION_DEL_PDL)
    @Override
    public RespuestaReporteDTO generarReportePonderaciondelPDL(@PathVariable("idPdl") Long idPdl,
                                                               @PathVariable("formatoArchivo") Long formatoArchivo) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = iipReporteService.generarReportePonderaciondelPDL(idPdl, formatoArchivo);
        } catch (JRException | IOException | SQLException | SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class);
        }

        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_ESTRUCTURA_PDD_POR_SECTOR)
    public RespuestaReporteDTO generarReporteEstructuraPDDSectorEntidad(PddReporteRecursosNivelDTO peticion)
            throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = iipReporteService.generarReporteEstructuraPDDSectorEntidad(peticion.getIdPdd(), peticion.getCodigoNivel(),
                    peticion.getIdAtributo(), peticion.getCodigoSector(), peticion.getFormatoArchivo());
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
}

