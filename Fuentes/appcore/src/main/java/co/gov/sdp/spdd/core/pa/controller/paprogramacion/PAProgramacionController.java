
package co.gov.sdp.spdd.core.pa.controller.paprogramacion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvActividadDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPmrDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.report.JobFichaEbi;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.nhspdd.common.validador.NHSPDDCamposValidar;
import co.gov.sdp.nhspdd.common.validador.NHSPDDReglasValidacion;
import co.gov.sdp.nhspdd.common.validador.NHSPDDResultadoValidacion;
import co.gov.sdp.spdd.core.ip.controller.ipformulacion.IPFormulacionController;
import co.gov.sdp.spdd.core.ip.controller.ipplandistrital.IPPlanDistritalController;
import co.gov.sdp.spdd.core.pa.icontroller.paprogramacionu.IPAProgramacionController;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionConsultarService;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionEliminarService;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionModificarService;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionRegistrarService;
import co.gov.sdp.spdd.core.pa.iservice.pareport.IPAReportService;
import co.gov.sdp.spdd.util.AppCoreUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import net.sf.jasperreports.engine.JRException;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.util.encoders.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.List;
import java.util.Map;

/**
 * Clase que contiene los metodos y servicios para PA Programacion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 13/08/2020
 */
@RestController
public class PAProgramacionController implements IPAProgramacionController {

    /**
     * Inyeccion del Service de consulta
     */
    @Autowired
    IPAProgramacionConsultarService paProgramacionConsultarService;

    /**
     * Inyección del service de eliminación
     */
    @Autowired
    IPAProgramacionEliminarService paProgramacionEliminarService;

    /**
     * Inyección del service de registro
     */
    @Autowired
    IPAProgramacionRegistrarService paProgramacionRegistrarService;

    /**
     * Inyección del service de modificación
     */
    @Autowired
    IPAProgramacionModificarService paProgramacionModificarService;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Autowired
    IPAReportService ipaReporteService;

    /**
     * Metodo privado que permite setiar los valores necesarios para mostrar el
     * mensaje correspondiente en cada uno de los casos para la respuesta de las
     * peticiones
     *
     * @param respuesta             objeto al cual se le va a setiar el mensaje
     * @param codigoRespuesta       objeto de tipo Integer que representa el codigo
     *                              de la respuesta
     * @param msgRespuesta          String que representa el mensaje de respuesta
     *                              que se va a retornar
     * @param paqueteMensaje        objeto de tipo PaqueteMensajeEnum que representa
     *                              el paquete donde se encuentra el mensaje
     * @param lenguaje              String contiene el lenguaje, por defecto es null
     * @param getMsgCampoValidacion lista de mensaje de las validaciones
     */
    private void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta,
                                  PaqueteMensajeEnum paqueteMensaje, String lenguaje, List<CampoValidacionDTO> getMsgCampoValidacion) {
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, paqueteMensaje, lenguaje));

        respuesta.setLstCampoValidacion(getMsgCampoValidacion);
    }

    /**
     * Metodo privado que permite setiar los valores necesarios para el log.
     *
     * @param msgLogger      string que represente el mensaje que tendra el log
     * @param severidadLoger String que representa la severidad del log
     * @param nombreClase    String que representa el nombre de la clase donde se
     *                       presenta el log
     * @param lenguaje       String contiene el lenguaje, por defecto es null
     */
    private void mensajeLogger(String msgLogger, String severidadLoger, Class<?> nombreClase, String lenguaje) {
        spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(msgLogger, lenguaje), severidadLoger, nombreClase);
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_ANUALIZACION_POR_UBICACION)
    @Override
    public GenericoDTO consultarTodosPaActUbiDesagregacionPorIdPaUbicacion(@PathVariable("id") Long idPaUbicacion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .consultarTodosPaActUbiDesagregacionPorIdPaUbicacion(idPaUbicacion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_GRUPO_ETARIO_POR_UBICACION)
    @Override
    public GenericoDTO obtenerGrupoEtarioPorIdUbicacion(@RequestBody PaActUbiEtarioDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paProgramacionConsultarService.obtenerGrupoEtarioPorIdUbicacion(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_ANUALIZACION_POBLACION_POR_UBICACION)
    @Override
    public GenericoDTO obtenerAnualizacionPoblacionPorUbicacion(@RequestBody PaActUbiEtarioAnualDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();

        try {

            respuesta = paProgramacionConsultarService.obtenerAnualizacionPoblacionPorUbicacion(peticion);

        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_ANUALIZACION_GRUPO_POR_UBICACION)
    @Override
    public GenericoDTO obtenerAnualidadGrupoPorUbicacion(@RequestBody PaActUbiEtGrAnualDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerAnualidadGrupoPorUbicacion(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PROGRAMACION_REGISTRAR_PA_ACTIVDAD_ASOCIADA)
    @Override
    public PaActividadAsociadaDTO registrarPaActividadAsociada(@RequestBody PaActividadAsociadaDTO peticion) {

        PaActividadAsociadaDTO respuesta = new PaActividadAsociadaDTO();
        try {
            respuesta = paProgramacionRegistrarService.registrarPaActividadAsociada(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_ACTIVIDAD_ASOCIADA)
    @Override
    public PaActividadAsociadaDTO eliminarPaActividadAsociada(@RequestBody PaActividadAsociadaDTO peticion) {

        PaActividadAsociadaDTO respuesta = new PaActividadAsociadaDTO();
        try {
            respuesta = paProgramacionEliminarService.eliminarPaActividadaAsociada(peticion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_GRUPO_ETARIO_POR_UBICACION)
    @Override
    public PaActUbiEtarioDTO registrarGrupoEtarioUbicacion(@RequestBody PaActUbiEtarioDTO peticion) {

        PaActUbiEtarioDTO respuesta = new PaActUbiEtarioDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarGrupoEtarioUbicacion();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPaActUbiEtario(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionRegistrarService.registrarGrupoEtarioUbicacion(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_GRUPO_ETARIO_POR_UBICACION)
    @Override
    public PaActUbiEtarioDTO eliminarPAGrupoEtarioUbicacion(@PathVariable("id") Long idUbiEtario) {
        PaActUbiEtarioDTO respuesta = new PaActUbiEtarioDTO();
        try {
            respuesta = paProgramacionEliminarService.eliminarGrupoEtarioUbicacion(idUbiEtario);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_BP_PROY_INV_ACTIVIDAD_POR_ID_PROY_INVERSION)
    @Override
    public GenericoDTO consultarTodosBpProyInvActividadPorIdProyInversion(@PathVariable("id") Long idProyInversion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .consultarTodosBpProyInvActividadPorIdProyInversion(idProyInversion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_BP_PROY_INV_ACTIVIDAD_POR_ID_PROY_INVERSION_ASOCIADAS_PA)
    @Override
    public GenericoDTO consultarTodosBpProyInvActividadPorIdProyInversionAsociadasPA(@PathVariable("id") Long idProyInversion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .consultarTodosBpProyInvActividadPorIdProyInversionAsociadasPA(idProyInversion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_PA_ACTIVIDAD_ASOCIADA_POR_ID_PROY_INVERSION)
    @Override
    public GenericoDTO consultarTodosPaActividadAsociadaPorIdProyInversion(
            @PathVariable("id") Long idProyInversion, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .consultarTodosPaActividadAsociadaPorIdProyInversion(idProyInversion, idPlanAperturaAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_PA_ACT_UBICACION_POR_ID_PA_ACTIVIDAD)
    @Override
    public GenericoDTO consultarTodosPaActUbicacionPorIdPaActividad(
            @PathVariable("id") Long idPaActividad, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.consultarTodosPaActUbicacionPorIdPaActividad(idPaActividad, idPlanAperturaAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_DESAGREGACION_POR_ID_UBICACION)
    @Override
    public PaActUbiDesagregaAnuaDTO eliminarPaActUbiDesagregacion(
            @PathVariable("id") Long idDesagrega, @PathVariable("idProyInv") Long idProyInv,
            @PathVariable("tipoPlanAccion") String tipoPlanAccion, @PathVariable("idPlanLocal") Long idPlanLocal,
            @PathVariable("planificacionActual") Long planificacionActual) {
        PaActUbiDesagregaAnuaDTO respuesta = new PaActUbiDesagregaAnuaDTO();
        try {
            respuesta = paProgramacionEliminarService.eliminarPaActUbiDesagregacion(idDesagrega, idProyInv, tipoPlanAccion, idPlanLocal, planificacionActual);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_PA_ACTIVIDAD_ASOCIADA_INFO_GENERAL_POR_ID_PA_ACTIVIDAD_Y_ID_PROY_INVERSION)
    @Override
    public PaActividadAsociadaDTO consultarPaActividadAsociadaInfoGeneralPorIdPaActividadYIdProyInversion(
            @RequestBody PaActividadAsociadaDTO peticion) {
        PaActividadAsociadaDTO respuesta = new PaActividadAsociadaDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .consultarPaActividadAsociadaInfoGeneralPorIdPaActividadYIdProyInversion(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_ACTIVIDAD_ASOCIADA_POR_ID_PROY_INVERSION)
    @Override
    public GenericoDTO obtenerTodosActividadAsociadaPorIdProyInversion(@PathVariable("id") Long idProyInversion) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerTodosActividadAsociadaPorIdProyInversion(idProyInversion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_COPIAR_UBICACIONES_ACTIVIDAD_ASOCIADA)
    @Override
    public PaActUbicacionDTO copiarUbicacionesInversion(@RequestBody PaActUbicacionDTO peticion) {

        PaActUbicacionDTO respuesta = new PaActUbicacionDTO();

        try {
            respuesta = paProgramacionRegistrarService.copiarUbicacionesInversion(peticion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_GRUPO_ETARIO_ANUALIZACION)
    @Override
    public PaActUbiEtarioDTO registrarGrupoEtarioAnualizado(@RequestBody PaActUbiEtarioDTO peticion) {
        PaActUbiEtarioDTO respuesta = new PaActUbiEtarioDTO();
        try {
            respuesta = paProgramacionRegistrarService.registrarGrupoEtarioAnualizacion(peticion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_GRUPO_ETARIO_ANUALIZACION)
    @Override
    public PaActUbiEtarioDTO modificarGrupoEtarioAnualizado(@RequestBody PaActUbiEtarioDTO peticion) {
        PaActUbiEtarioDTO respuesta = new PaActUbiEtarioDTO();
        try {
            paProgramacionModificarService.modificarGrupoEtarioAnualizacion(peticion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return null;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_GRUPO_ETARIO_ANUALIZACION)
    @Override
    public PaActUbiEtarioDTO eliminarGrupoEtarioAnualizado(@PathVariable("id") Long id) {
        PaActUbiEtarioDTO respuesta = new PaActUbiEtarioDTO();
        try {
            paProgramacionEliminarService.eliminarAnualizacionGrupoEtario(id);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return null;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BP_LINEA_INVERSION_POR_ID_PROY_INVERSION)
    @Override
    public GenericoDTO obtenerTodosLineaInversionPorIdProyInversion(@PathVariable("id") Long idProyInversion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerTodosLineaInversionPorIdProyInversion(idProyInversion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BP_PROY_INV_GRUPO_POR_ID_PROY_INVERSION)
    @Override
    public GenericoDTO consultarTodosBpProyInvGrupoPorIdProyInversion(@PathVariable("id") Long idProyInversion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.consultarTodosBpProyInvGrupoPorIdProyInversion(idProyInversion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_BP_LINEA_INVERSION_POR_PROY_INVERSIONPMR)
    @Override
    public BpProyInvPmrDTO obtenerLineaInversionPorProyInversionPMR(@PathVariable("id") Long peticion) {
        BpProyInvPmrDTO respuesta = new BpProyInvPmrDTO();

        try {

            respuesta = paProgramacionConsultarService.obtenerLineaInversionPorProyInversionPMR(peticion);

        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_PA_ACT_UBI_ETARIO_GRUPO_Y_ANUALIZACIONES_MAGNITUD)
    @Override
    public PaActUbiEtarioGrupoDTO registrarPaActUbiEtarioGrupoYAnualizacionesMagnitud(
            @RequestBody PaActUbiEtarioGrupoDTO peticion) {

        PaActUbiEtarioGrupoDTO respuesta = new PaActUbiEtarioGrupoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPaActUbiEtarioGrupo();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPaActUbiEtarioGrupo(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionRegistrarService
                        .registrarPaActUbiEtarioGrupoYAnualizacionesMagnitud(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_PA_ACT_UBI_ETARIO_GRUPO_Y_ANUALIZACIONES_MAGNITUD)
    @Override
    public PaActUbiEtarioGrupoDTO modificarPaActUbiEtarioGrupoYAnualizacionesMagnitud(
            @RequestBody PaActUbiEtarioGrupoDTO peticion) {
        PaActUbiEtarioGrupoDTO respuesta = new PaActUbiEtarioGrupoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPaActUbiEtarioGrupo();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPaActUbiEtarioGrupo(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionModificarService
                        .modificarPaActUbiEtarioGrupoYAnualizacionesMagnitud(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_ESTADO_DE_PA_AFS_PLAN_APERTURA)
    @Override
    public PaAfsPlanAperturaDTO modificarEstadoDeUnPlanDeDesarrollo(@RequestBody PaAfsPlanAperturaDTO peticion) {

        PaAfsPlanAperturaDTO respuesta = new PaAfsPlanAperturaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPaAfsPlanApertura();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPaAfsPlanApertura(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionModificarService.modificarEstadoDeUnPlanDeDesarrollo(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA)
    @Override
    public GenericoDTO consultarTodosBpProyectoInversionRegistradosParaAsociarAPA(
            @RequestBody PaProyInvAsociadoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .consultarTodosBpProyectoInversionRegistradosParaAsociarAPA(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA_HISTORICO)
    @Override
    public GenericoDTO consultarTodosBpProyectoInversionRegistradosParaAsociarAPAHistorico(
            @RequestBody PaProyInvAsociadoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .consultarTodosBpProyectoInversionRegistradosParaAsociarAPAHistorico(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_POAI)
    @Override
    public GenericoDTO consultarTodosBpProyectoInversionRegistradosPoai(
            @RequestBody PaProyInvAsociadoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .consultarTodosBpProyectoInversionRegistradosPoai(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_POAI_HISTORICOS)
    @Override
    public GenericoDTO consultarTodosBpProyectoInversionRegistradosPoaiHistoricos(
            @RequestBody PaProyInvAsociadoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .consultarTodosBpProyectoInversionRegistradosPoaiHistoricos(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA_OPCION_TODAS_ENTIDADES)
    @Override
    public GenericoDTO consultarTodosBpProyectoInversionRegistradosParaAsociarAPOpcionTodasEntidades(
            @RequestBody PaProyInvAsociadoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .consultarTodosBpProyectoInversionRegistradosParaAsociarAPOpcionTodasEntidades(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_MODIFICAR_PAPROYINVASOCIADO)
    @Override
    public PaProyInvAsociadoDTO registrarModificarPaProyInvAsociado(@RequestBody PaProyInvAsociadoDTO peticion) {
        PaProyInvAsociadoDTO respuesta = new PaProyInvAsociadoDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPaProyInvAsociado();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPaProyInvAsociado(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionRegistrarService.registrarModificarPaProyInvAsociado(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ACTUALIZAR_VERSION_PAPROYINVASOCIADO)
    @Override
    public PaProyInvAsociadoDTO actualizarVersionPaProyInvAsociado(@RequestBody PaProyInvAsociadoDTO peticion) {
        PaProyInvAsociadoDTO respuesta = new PaProyInvAsociadoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPaProyInvAsociado();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPaProyInvAsociado(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionModificarService.actualizarVersionPaProyInvAsociado(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_TEMAS_TRANSVERSALES_POR_UBICACION)
    @Override
    public GenericoDTO consultarTodosTemasTransversalesPorIdDeUbicacion(@PathVariable("id") Long idUbicacion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerTodosTemasPorIdUbicacionDePaActUicacion(idUbicacion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_TEMA_TRANSVERSAL_UBICACION)
    @Override
    public PaActUbiTransvDTO registrarTemaTransversalUbicacion(@RequestBody PaActUbiTransvDTO peticion) {

        PaActUbiTransvDTO respuesta = new PaActUbiTransvDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPaActUbiTransv();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPaActUbiTransv(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionRegistrarService.registrarTemaTransversalUbicacion(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }

        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;

    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_ACT_UBI_POLITICA)
    @Override
    public GenericoDTO consultarTodosPaActUbiPoliticaPorIdUbicacion(
            @PathVariable("id") Long idUbicacion, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paProgramacionConsultarService.consultarTodosPaActUbiPoliticaPorIdUbicacion(idUbicacion, idPlanAperturaAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_TEMA_TRANSVERSAL_POR_UBICACION)
    @Override
    public PaActUbiTransvDTO eliminarTemaTransversalUbicacion(@PathVariable("id") Long id, @PathVariable("idProyInv") Long idProyInv) {

        PaActUbiTransvDTO respuesta = new PaActUbiTransvDTO();
        try {
            respuesta = paProgramacionEliminarService.eliminarPaActUbiTransv(id, idProyInv);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_INSTRUMENTO_PROYECTO_INSTRUMENTO)
    @Override
    public PaActUbiPotObraInstrDTO registrarInstrumentoPaActUbiPotObraInstr(
            @RequestBody PaActUbiPotObraInstrDTO peticion) throws SpddExceptions, JsonProcessingException {

        PaActUbiPotObraInstrDTO respuesta = new PaActUbiPotObraInstrDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPaActUbiPotObraInstr();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPaActUbiPotObraInstr(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionRegistrarService.registrarInstrumentoAsociadoAUnProyectoPOT(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_ACT_UBI_EQUIPAMENTO)
    @Override
    public GenericoDTO consultarTodosPaActUbiEquipamentoPorIdUbicacion(
            @PathVariable("id") Long idUbicacion, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paProgramacionConsultarService.consultarTodosPaActUbiEquipamentoPorIdUbicacion(idUbicacion, idPlanAperturaAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_ESTRUCTURA_POT_POR_NIVEL)
    @Override
    public GenericoDTO consultarEstructuraPotPorIdNivel(@PathVariable("id") Long idNivel) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.consultarEstructuraPotPorNivel(idNivel);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_ESTRUCTURA_POT_POR_ID_PA_UBICACION)
    @Override
    public GenericoDTO consultarEstructuraPotPorIdPaUbicacion(
            @PathVariable("idPaUbicacion") Long idPaUbicacion, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.consultarEstructuraPotPorIdPaUbicacion(idPaUbicacion, idPlanAperturaAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_GUARDAR_TODOS_PA_ACT_UBI_POLITICA)
    @Override
    public RespuestaDTO guardarTodosPaActUbiPolitica(@RequestBody List<PaActUbiPoliticaDTO> lista) {

        RespuestaDTO respuesta = new RespuestaDTO();

        try {
            respuesta = paProgramacionRegistrarService.guardarTodosPaActUbiPolitica(lista);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_GUARDAR_TODOS_PA_ACT_UBI_EQUIPAMENTO)
    @Override
    public RespuestaDTO guardarTodosPaActUbiEquipamento(@RequestBody List<PaActUbiEquipamentoDTO> lista) {

        RespuestaDTO respuesta = new RespuestaDTO();

        try {
            respuesta = paProgramacionRegistrarService.guardarTodosPaActUbiEquipamento(lista);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_GUARDAR_TODOS_PA_ACT_UBI_TRANSV)
    @Override
    public RespuestaDTO guardarTodosPaActUbiPaActUbiTransv(@RequestBody List<PaActUbiTransvDTO> lista) {

        RespuestaDTO respuesta = new RespuestaDTO();

        try {
            respuesta = paProgramacionRegistrarService.guardarTodosPaActUbiTransv(lista);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_AGREGAR_PA_ACT_UBI_POT_OBRA)
    @Override
    public PaActUbiPotObraDTO agregarPaActUbiPotObra(@RequestBody PaActUbiPotObraDTO peticion) {

        PaActUbiPotObraDTO respuesta = new PaActUbiPotObraDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPaActUbiPotObra();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPaActUbiPotObra(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionRegistrarService.agregarPaActUbiPotObra(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_GUARDAR_PA_ACT_UBI_POLITICA)
    @Override
    public PaActUbiPoliticaDTO guardarPaActUbiPoliticaDTO(@RequestBody PaActUbiPoliticaDTO peticion) {

        PaActUbiPoliticaDTO respuesta = new PaActUbiPoliticaDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPaActUbiPolitica();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPPaActUbiPolitica(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionRegistrarService.guardarTaActUbiPoliticaDTO(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PROYECTO_POT_POR_UBICACION)
    @Override
    public PaActUbiPotObraDTO eliminarProyectoPotUbicacion(@PathVariable("id") Long id)
            throws SpddExceptions, JsonProcessingException {

        PaActUbiPotObraDTO respuesta = new PaActUbiPotObraDTO();
        try {
            respuesta = paProgramacionEliminarService.eliminarPaActUbiPotObra(id);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_BP_PROY_INV_REGISTRADOS_POR_COD_ENTIDAD_Y_ID_PDD)
    @Override
    public GenericoDTO obtenerTodosBpProyectoInversionRegistradosPorCodigoEntidadYIdPdd(
            @RequestBody BpProyectoInversionDTO peticion) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paProgramacionConsultarService
                    .obtenerTodosBpProyectoInversionRegistradosPorCodigoEntidadYIdPdd(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_ACT_UBI_POLITICA)
    @Override
    public PaActUbiPoliticaDTO eliminarPaActUbiPolitica(@PathVariable("id") Long idPaActUbiPolitica, @PathVariable("idProyInv") Long idProyInv) {

        PaActUbiPoliticaDTO respuesta = new PaActUbiPoliticaDTO();
        try {
            respuesta = paProgramacionEliminarService.eliminarPaActUbiPolitica(idPaActUbiPolitica, idProyInv);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_EQUIPAMENTO_POR_SECTOR)
    @Override
    public GenericoDTO obtenerTodosEquipamentoPorSector(@PathVariable("id") Long sector) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paProgramacionConsultarService.obtenerTodosEquipamentoPorSector(sector);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CREAR_PA_ACT_UBI_EQUIPAMENTO)
    @Override
    public PaActUbiEquipamentoDTO guardarPaActUbiEquipamento(@RequestBody PaActUbiEquipamentoDTO peticion) {
        PaActUbiEquipamentoDTO respuesta = new PaActUbiEquipamentoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPaActUbiEquipamento();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPaActUbiEquipamento(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionRegistrarService.guardarPaActUbiEquipamento(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_ACT_UBI_EQUIPAMENTO_POR_ID)
    @Override
    public RespuestaDTO eliminarPaActUbiEquipamento(@PathVariable("id") Long idUbiEquip, @PathVariable("idProyInv") Long idProyInv) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = paProgramacionEliminarService.eliminarPaActUbiEquipamento(idUbiEquip, idProyInv);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_DESAGREGACION_POR_VIGENCIA_ORIGEN)
    @Override
    public GenericoDTO consultarDesagregacionPorVigenciaOrigen(@PathVariable("vigencia") Long vigencia) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.consultarDesagregacionPorVigenciaOrigen(vigencia);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_PA_PROGRAMACION_ACT_UBI_TRANSVERSALES)
    @Override
    public GenericoDTO consultarPaUbiTransPorFiltro(@RequestBody PaActUbiTransvDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.consultarPaUbiTransPorFiltro(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_INDICADOR_ANUALIZA_POR_ID_PA_INDICADOR)
    @Override
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(
            @PathVariable("id") Long idPaIndicador, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior,
            @PathVariable("esReprogramacion") Boolean esReprogramacion) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paProgramacionConsultarService.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(idPaIndicador, idPlanAperturaAnterior, esReprogramacion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_GUARDAR_PA_INDICADOR_ANUALIZA)
    @Override
    public GenericoDTO guardarPaIndicadorAnualiza(@RequestBody PaIndicadorAnualizaDTO peticion) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paProgramacionRegistrarService.guardarPaIndicadorAnualiza(peticion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_TODOS_PA_INDICADOR_ANUALIZA_POR_ID_PA_INDICADOR)
    @Override
    public RespuestaDTO eliminarPaIndicadorAnualizaPorIdPaIndicador(@PathVariable("id") Long idPaIndicador, @PathVariable("idPlanDesarrollo") Long idPlanDesarrollo,
                                                                    @PathVariable("codEntidad") String codigoEntidad) {

        RespuestaDTO respuesta = new GenericoDTO();

        try {
            respuesta = paProgramacionEliminarService.eliminarPaIndicadorAnualizaPorIdPaIndicador(idPaIndicador, idPlanDesarrollo, codigoEntidad);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_INVERSION)
    @Override
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversion(@PathVariable("id") Long idProyInversion) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paProgramacionConsultarService.obtenerPonderacionDeTareasPorProyectoInversion(idProyInversion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_INDICADORES_PMR_POR_ID_PROY_INVERSION)
    @Override
    public GenericoDTO obtenerTodosIndicadoresPMRPorIdProyectoInversion(@PathVariable("id") Long idProyInversion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .obtenerTodosIndicadoresPMRPorIdProyectoInversion(idProyInversion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_EQUIPAMENTOS_POR_SECTOR_Y_CATEGORIA)
    @Override
    public GenericoDTO obtenerEquipamentosPorSectorYCategoria(@RequestBody EquipamientoDTO peticion) {

        GenericoDTO respuesta = new GenericoDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.obtenerEquipamentosPorSectorYCategoria();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarobtenerEquipamentosPorSectorYCategoria(peticion, camposAValidar);

        try {

            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionConsultarService.obtenerEquipamentosPorSectorYCategoria(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }

        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_EQUIPAMIENTO_PLAN_DESARROLLO)
    @Override
    public GenericoDTO obtenerEquipamientoPlanDesarrollo(@PathVariable("idPlanDesarrollo") Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerEquipamientoPlanDesarrollo(idPlanDesarrollo);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_ENTIDAD_EQUIPAMIENTO_PLANIFICACION)
    @Override
    public GenericoDTO obtenerEntidadEquipamientoPlanificacion(@RequestBody ReportesParamsDTO reportesParamsDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerEntidadEquipamientoPlanificacion(reportesParamsDTO);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_ENTIDAD_ID_EQUIPAMIENTO)
    @Override
    public GenericoDTO obtenerEntidadPorIdEquipamiento(@RequestBody ReportesParamsDTO reportesParamsDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerEntidadPorIdEquipamiento(reportesParamsDTO);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_INDICADORES_AL_POR_ACTIVIDAD)
    @Override
    public GenericoDTO obtenerIndicadoresALPorActividad(@PathVariable("id") Long idProyMetaPlan) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerIndicadoresALPorActividad(idProyMetaPlan);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_ANUALIZACIONES_VIGENCIA_MENORIGUAL_ACTUAL_POR_ACTIVIDAD)
    @Override
    public GenericoDTO obtenerAnualizacionesVigenciaMenorIgualActualPorActividadPA(@PathVariable("idPaActividad") Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta;
        try {
            respuesta = paProgramacionConsultarService.obtenerAnualizacionesVigenciaMenorIgualActualPorActividadPA(idPaActividad);
        } catch (SpddExceptions e) {
            respuesta = new GenericoDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_BP_PROY_INV_ACTIVIDAD_POR_ID)
    @Override
    public BpProyInvActividadDTO obtenerBpProyInvActividadPorId(@PathVariable("id") Long idActividad) {
        BpProyInvActividadDTO respuesta = new BpProyInvActividadDTO();

        try {
            respuesta = paProgramacionConsultarService.obtenerBpProyInvActividadPorId(idActividad);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_GUARDAR_PA_INDICADOR)
    @Override
    public PaIndicadorDTO guardarPaIndicador(@RequestBody PaIndicadorDTO peticion) {

        PaIndicadorDTO respuesta = new PaIndicadorDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.guardarPaIndicador();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarGuardarPaIndicador(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionRegistrarService.guardarPaIndicador(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_PA_INDICADOR)
    @Override
    public PaIndicadorDTO modificarPaIndicador(@RequestBody PaIndicadorDTO peticion) {

        PaIndicadorDTO respuesta = new PaIndicadorDTO();

        try {
            respuesta = paProgramacionModificarService.modificarPaIndicador(peticion);

        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_MP_INDICADOR)
    public GenericoDTO obtenerIndicadorPDD(@RequestBody PddMpIndicadorDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.consultarIndicadorPDD(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_ACT_UBI_ETARIO_ANUAL_POR_ID_UBI_ETARIO)
    @Override
    public GenericoDTO obtenerPaActUbiEtarioAnualPorIdUbiEtario(
            @PathVariable("id") Long idUbiEtario, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerPaActUbiEtarioAnualPorIdUbiEtario(idUbiEtario, idPlanAperturaAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TOTAL_DISTRIBUIDO_POR_ACTIVIDAD_GRUPO_ETARIO)
    @Override
    public PaActUbiEtarioDTO obtenerTotalDistribuidoPorActividadGrupoEtario(@RequestBody PaActUbiEtarioDTO peticion) {
        PaActUbiEtarioDTO respuesta = new PaActUbiEtarioDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.obtenerTotalDistribuidoPorActividadGrupoEtario();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarObtenerTotalDistribuidoPorActividadGrupoEtario(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionConsultarService.obtenerTotalDistribuidoPorActividadGrupoEtario(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_ACT_UBI_ETARIO)
    @Override
    public PaActUbiEtarioDTO eliminarPaActUbiEtario(@PathVariable("id") Long idUbiEtario, @PathVariable("idProyInv") Long idProyectoInv) {
        PaActUbiEtarioDTO respuesta = new PaActUbiEtarioDTO();
        try {
            respuesta = paProgramacionEliminarService.eliminarPaActUbiEtario(idUbiEtario, idProyectoInv);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_PA_ACT_UBI_ETARIO_ANUAL)
    @Override
    public PaActUbiEtarioAnualDTO registrarPaActUbiEtarioAnual(@RequestBody PaActUbiEtarioAnualDTO peticion) {

        PaActUbiEtarioAnualDTO respuesta = new PaActUbiEtarioAnualDTO();
        try {
            respuesta = paProgramacionRegistrarService.registrarPaActUbiEtarioAnual(peticion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_GRUPOS_SITUACIONES_CONDICIONES_SECTORES_POR_ID_UBI_ETARIO)
    @Override
    public GenericoDTO obtenerGrupoSituacionesCondicionesSectoresPorIdUbiEtario(
            @PathVariable("id") Long idUbiEtario, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .obtenerGrupoSituacionesCondicionesSectoresPorIdUbiEtario(idUbiEtario, idPlanAperturaAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_OBTENER_TODOS_PA_ACT_UBI_POT_OBRA_INSTR_FILTRADO)
    @Override
    public GenericoDTO obtenerTodosPaActUbiPotObraInstrFiltrado(@RequestBody PaActUbiPotObraInstrDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerTodosPaActUbiPotObraInstrFiltrado(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }


    @PostMapping("/paprogramacion/core_controller_paprogramacion_inserta_con_maestro")
    @Override
    public RespuestaDTO spInsertaMaestro(@RequestBody JobFichaEbi peticion) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = paProgramacionRegistrarService.spInsertaMaestro(peticion);
        } catch (SQLException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping("/paprogramacion/obtener_reporte_consolidado")
    @Override
    public RespuestaReporteDTO generarReporteConsolidado(@RequestBody JobFichaEbi job) throws IOException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        byte[] bytes = FileUtils.readFileToByteArray(new File(job.getUrlDescargaPrivada()));
        byte[] encoded = Base64.encode(bytes);
        String encodedString = new String(encoded);
        respuesta.setNombrePlantilla("Unidos");
        respuesta.setReporteEnBytes(encodedString);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMensajeRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));

        return respuesta;
    }

    @GetMapping("/paprogramacion/core_controller_sp_consulta_peso")
    @Override
    public RespuestaDTO spConsultaPeso() {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = paProgramacionRegistrarService
                    .spConsultaPeso();

        } catch (SQLException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping("/paprogramacion/core_controller_sp_consulta_con_maestro/{usuario}")
    @Override
    public RespuestaDTO spConsultaConMaestro(@PathVariable String usuario) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta.setObjetos(paProgramacionRegistrarService.spConsultaConMaestro(usuario));
        } catch (SpddExceptions | SQLException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_ACTIVIDAD_ASOCIADO_POR_FILTRO)
    @Override
    public GenericoDTO obtenerTodosPaActividadAsociadaPorFiltro(@RequestBody PaActividadAsociadaDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerTodosPaActividadAsociadaPorFiltro(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_ACTIVIDAD_ASOCIADO_POR_FILTRO_UBICACION_INVERSION)
    @Override
    public GenericoDTO obtenerTodosPaActividadAsociadaPorFiltroUbicacionInversion(@RequestBody PaActividadAsociadaDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerTodosPaActividadAsociadaPorFiltroUbicacionInversion(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BP_PROY_INV_OBRA_POT_ASIGNABLES_POR_ID_PROY_INVERSION)
    @Override
    public GenericoDTO obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(
            @PathVariable("idProyectoInversion") Long idProyectoInversion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(idProyectoInversion);

        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_VALIDAR_PROGRAMA_SEGUIMIENTO_PROGRAMA)
    @Override
    public GenericoDTO validarProgramaSeguimientoPrograma(@RequestBody PddNivelAtributoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.validarProgramaSeguimientoPrograma(peticion);
        } catch (SpddExceptions | ParseException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_VALIDAR_META_PRODUCTO_CONSOLIDACION_SEGUIMIENTO_PROGRAMA)
    @Override
    public GenericoDTO validarMetaProductoConsolidacionSeguimientoPrograma(@RequestBody PddNivelAtributoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.validarMetaProductoConsolidacionSeguimientoPrograma(peticion);
        } catch (SpddExceptions | ParseException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_VALIDAR_META_PRODUCTO_CONSOLIDACION_CAMPO_SEGUIMIENTO_PROGRAMA)
    @Override
    public GenericoDTO validarMetaProductoConsolidacionPorCampoSeguimientoPrograma(@RequestBody PddMetaProductoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.validarMetaProductoConsolidacionCampoSeguimientoPrograma(peticion);
        } catch (SpddExceptions | ParseException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_POT_PROYECTO_INSTRUMENTO_POR_FILTRO)
    @Override
    public GenericoDTO consultarPotProyectoInstrumentoDTOPorFiltro(@RequestBody PotProyectoInstrumentoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.consultarPotProyectoInstrumentoDTOPorFiltro(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_VALIDAR_META_PRODUCTO_ENTIDADES_SEGUIMIENTO_PROGRAMA)
    @Override
    public GenericoDTO validarMetaProductoEntidadesSeguimientoPrograma(@RequestBody PddNivelAtributoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.validarMetaProductoEntidadesSeguimientoPrograma(peticion);
        } catch (SpddExceptions | ParseException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_VALIDAR_META_PRODUCTO_SIN_AVANCE_ENTIDADES_SEGUIMIENTO_PROGRAMA)
    @Override
    public GenericoDTO validarMetaProductoSinAvanceEntidadesSeguimientoPrograma(@RequestBody PddNivelAtributoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.validarMetaProductoSinAvanceEntidadesSeguimientoPrograma(peticion);
        } catch (SpddExceptions | ParseException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @Override
    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_ACT_UBI_POT_OBRA_INSTR)
    public PaActUbiPotObraInstrDTO eliminarPaActUbiPotObraInstr(@PathVariable("idPotInstr") Long idPotInstr, @PathVariable("idProyInv") Long idProyInv) {
        PaActUbiPotObraInstrDTO respuesta = new PaActUbiPotObraInstrDTO();
        try {
            respuesta = paProgramacionEliminarService.eliminarPaActUbiPotObraInstr(idPotInstr, idProyInv);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @Override
    public GenericoDTO validarMetaProductoSeguimientoPrograma(Long idNivelAtributo) {
        return null;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PAACTUBIPOTOBRA_POR_ID)
    @Override
    public PaActUbiPotObraDTO eliminarPaActUbiPotObraRepo(@PathVariable("idUbiObra") Long idUbiObra, @PathVariable("idProyInv") Long idProyInv, @PathVariable("tipoPlanAccion") String tipoPlanAccion) {
        PaActUbiPotObraDTO respuesta = new PaActUbiPotObraDTO();
        try {
            respuesta = paProgramacionEliminarService.eliminarPaActUbiPotObraRepo(idUbiObra, idProyInv, tipoPlanAccion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_ACT_UBI_ETARIO_ANUAL)
    @Override
    public PaActUbiEtarioAnualDTO eliminarPaActUbiEtarioAnual(@RequestBody PaActUbiEtarioAnualDTO peticion) {
        PaActUbiEtarioAnualDTO respuesta = new PaActUbiEtarioAnualDTO();
        try {
            respuesta = paProgramacionEliminarService.eliminarPaActUbiEtarioAnual(peticion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_PA_ACT_UBICACION_FILTRADO)
    @Override
    public GenericoDTO obtenerPaActUnicacionPorIdActividadyDireccion(@RequestBody PaActUbicacionDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerPaActUnicacionPorIdActividadyDireccion(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_GSCS_POBLACION)
    @Override
    public PaActUbiEtarioGrupoDTO eliminarGSCSPoblacion(@RequestBody PaActUbiEtarioGrupoDTO peticion) {
        PaActUbiEtarioGrupoDTO respuesta = new PaActUbiEtarioGrupoDTO();
        try {
            respuesta = paProgramacionEliminarService.eliminarGSCSPoblacion(peticion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_ACTIVIDADES_FILTRADO)
    @Override
    public FiltroPaDTO filtroActividades(@RequestBody FiltroPaDTO peticion) throws SpddExceptions {
        FiltroPaDTO respuesta = new FiltroPaDTO();
        try {
            respuesta = paProgramacionConsultarService.filtroActividades(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_COPIAR_ASOCIACIONES_UBICACIONES)
    @Override
    public PaActUbicacionDTO copiarAsociaciones(@RequestBody PaActUbicacionDTO peticion) throws SpddExceptions {
        PaActUbicacionDTO respuesta = new PaActUbicacionDTO();
        try {
            respuesta = paProgramacionRegistrarService.copiarAsociacionesPorUbicacion(peticion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_MODIFICACION_DESAGREGACION_MAGNITUD_RECURSOS)
    @Override
    public PaActUbiDesagregacionDTO modifcarDesagregacionMagnitudYRecurso(
            @RequestBody PaActUbiDesagregacionDTO peticion) {
        PaActUbiDesagregacionDTO respuesta = new PaActUbiDesagregacionDTO();
        try {
            respuesta = paProgramacionRegistrarService.modificarDesagregacionMagnitudYRecurso(peticion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_PA_ACT_UBI_ETARIO_ANUAL)
    @Override
    public PaActUbiEtarioAnualDTO modificarPaActUbiEtarioAnual(@RequestBody PaActUbiEtarioAnualDTO peticion)
            throws SpddExceptions {
        PaActUbiEtarioAnualDTO respuesta = new PaActUbiEtarioAnualDTO();
        try {
            respuesta = paProgramacionModificarService.modificarPaActUbiEtarioAnual(peticion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_PA_ACT_UBI_ETARIO_GRUPO)
    @Override
    public PaActUbiEtarioGrupoDTO registrarPaActUbiEtarioGrupo(@RequestBody PaActUbiEtarioGrupoDTO peticion) {
        PaActUbiEtarioGrupoDTO respuesta = new PaActUbiEtarioGrupoDTO();
        try {
            respuesta = paProgramacionRegistrarService.registrarPaActUbiEtarioGrupo(peticion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_ACT_UBI_DESAGREGA_ANUA_POR_ID_PA_UBICACION_Y_VIG_ORIGEN)
    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigen(
            @RequestBody PaActUbiDesagregaAnuaDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigen(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_PA_ACT_UBI_ETARIO_GRUPO)
    @Override
    public PaActUbiEtarioGrupoDTO modificarPaActUbiEtarioGrupo(@RequestBody PaActUbiEtarioGrupoDTO peticion) {
        PaActUbiEtarioGrupoDTO respuesta = new PaActUbiEtarioGrupoDTO();
        try {
            respuesta = paProgramacionModificarService.modificarPaActUbiEtarioGrupo(peticion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    // ------------------ INICIO - Programacion - Cronograma
    // ----------------------------//

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PONDERACION_TAREAS_POR_PROYECTO_INVERSION)
    @Override
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigencia(
            @PathVariable("idProyInversion") Long idProyInversion, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .obtenerPonderacionDeTareasPorProyectoInversionVigencia(idProyInversion, vigencia, idPlanAperturaAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_CANTIDAD_PROGRAMACIONES_TAREA)
    @Override
    public GenericoDTO obtenerCantidadProgramacionesPorTarea(@PathVariable("idTarea") Long idTarea) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerCantidadProgramacionesPorTarea(idTarea);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TAREAS_DESAGREGAR)
    @Override
    public GenericoDTO obtenerPonderacionDeTareasDesagregar(
            @PathVariable("idProyInversion") Long idProyInversion, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idTipoTarea") Long idTipoTarea, @PathVariable("idLsEstadoTarea") Long idLsEstadoTarea,
            @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerPonderacionDeTareasDesagregar(idProyInversion, vigencia,
                    idTipoTarea, idLsEstadoTarea, idPlanAperturaAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;

    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TAREA_POR_TAREA_PADRE)
    @Override
    public GenericoDTO consultarTareaPorTareaPadre(
            @PathVariable("idTareaPadre") Long idTareaPadre, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.consultarTareaPorTareaPadre(idTareaPadre, idPlanAperturaAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_TAREA_CRONOGRAMA)
    @Override
    public PaCronogramaTareaDTO registrarCronogramaTarea(@RequestBody PaCronogramaTareaDTO peticion)
            throws SpddExceptions {
        PaCronogramaTareaDTO respuesta = new PaCronogramaTareaDTO();
        try {
            respuesta = paProgramacionRegistrarService.registrarCronogramaTarea(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_TAREA_CRONOGRAMA)
    @Override
    public PaCronogramaTareaDTO eliminarCronogramaTarea(@PathVariable("id") Long id, @PathVariable("idProyInv") Long idProyInv) throws SpddExceptions {
        PaCronogramaTareaDTO respuesta = new PaCronogramaTareaDTO();
        try {
            respuesta = paProgramacionEliminarService.eliminarCronogramaTarea(id, idProyInv);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_PACRONOGRAMAPROGRAMA_POR_IDTAREA)
    @Override
    public PaCronogramaProgramaDTO consultarTodosPaCronogramaProgramaPorIdTarea(
            @PathVariable("id") Long idTarea, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        PaCronogramaProgramaDTO respuesta = new PaCronogramaProgramaDTO();
        try {
            respuesta = paProgramacionConsultarService.consultarTodosPaCronogramaProgramaPorIdTarea(idTarea, idPlanAperturaAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_CRONOGRAMA_PROGRAMA)
    @Override
    public PaCronogramaProgramaDTO registrarPaCronogramaPrograma(@RequestBody PaCronogramaProgramaDTO peticion) {
        PaCronogramaProgramaDTO respuesta = new PaCronogramaProgramaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPACronogramaPrograma();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validadPaCronogramaPrograma(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionRegistrarService.registrarPaCronogramaPrograma(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPAProgramacionController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_CRONOGRAMA_PROGRAMA)
    @Override
    public PaCronogramaProgramaDTO modificarPaCronogramaPrograma(@RequestBody PaCronogramaProgramaDTO peticion) {
        PaCronogramaProgramaDTO respuesta = new PaCronogramaProgramaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPACronogramaPrograma();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validadPaCronogramaPrograma(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionModificarService.modificarPaCronogramaPrograma(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    // ------------------ FIN - Programacion - Cronograma
    // ----------------------------//

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_INDICADOR_POR_ID_PDD_VIGENCIA_Y_CODIGO_ENTIDAD)
    @Override
    public GenericoDTO obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(@RequestBody PaIndicadorDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarObtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paProgramacionConsultarService.obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }

        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_ACT_UBI_DESAGREGACION_POR_SU_ID)
    @Override
    public PaActUbiDesagregacionDTO obtenerPaActUbiDesagregacionPorId(@PathVariable("id") Long idDesagrega) {
        PaActUbiDesagregacionDTO respuesta = new PaActUbiDesagregacionDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerPaActUbiDesagregacionPorId(idDesagrega);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_PA_ACT_UBI_DESAGREGACION)
    @Override
    public PaActUbiDesagregaAnuaDTO registrarPaActUbiDesagregacion(@RequestBody PaActUbiDesagregaAnuaDTO peticion) {
        PaActUbiDesagregaAnuaDTO respuesta = new PaActUbiDesagregaAnuaDTO();
        try {
            respuesta = paProgramacionRegistrarService.registrarPaActUbiDesagregacion(peticion);
        } catch (SpddExceptions | JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_PA_INCONSISTENCIA_POR_FILTRO)
    @Override
    public GenericoDTO consultarTodasPaInconsistenciafiltrardo(@RequestBody PaInconsistenciaDTO paInconsistenciaDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.consultarTodasPaInconsistenciafiltrardo(paInconsistenciaDTO);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping("/paprogramacion/core_controller_paprogramacion_consultar_todos_pa_inconsistencia_por_filtro_sp/{idPlanDesarrollo}/{vigencia}/{codigoEntidad}/{modUbicacion}/{modCronograma}/{modIndicadores}/{tipoIncosistencia}/{tipoAlerta}/{idProyInversion}/{momento}/{esPdl}/{idPlanAperturaAnterior}")
    @Override
    public GenericoDTO consultarTodasPaInconsistenciafiltradoSP(
            @PathVariable("idPlanDesarrollo") Integer idPlanDesarrollo, @PathVariable("vigencia") Integer vigencia,
            @PathVariable("codigoEntidad") String codigoEntidad, @PathVariable("modUbicacion") String modUbicacion,
            @PathVariable("modCronograma") String modCronograma, @PathVariable("modIndicadores") String modIndicadores,
            @PathVariable("tipoIncosistencia") Integer tipoIncosistencia, @PathVariable("tipoAlerta") Integer tipoAlerta,
            @PathVariable("idProyInversion") Integer idProyInversion, @PathVariable("momento") Integer momento,
            @PathVariable("esPdl") Boolean esPdl, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.consultarTodasPaInconsistenciafiltradoSP(
                    idPlanDesarrollo, vigencia, codigoEntidad, modUbicacion, modCronograma, modIndicadores,
                    tipoIncosistencia, tipoAlerta, idProyInversion, momento, esPdl, idPlanAperturaAnterior, true);
        } catch (SQLException | SpddExceptions e) {
            e.printStackTrace();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TOTAL_MAGNITUD_DISTRIBUIDA_UBICACIONES_DE_INVERSION_ACTIVIDAD)
    @Override
    public BpProyInvActividadDTO obtenerTotalMagnitudDistribuidaUbicacionesInversionPorActividad(
            @PathVariable("id") Long idPaActividad, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        BpProyInvActividadDTO respuesta = new BpProyInvActividadDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .obtenerTotalMagnitudDistribuidaUbicacionesInversionPorActividad(idPaActividad, idPlanAperturaAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_COPIAR_MPINDICADORENTIDAD_TO_PAINDICADOR)
    @Override
    public GenericoDTO copiarTodosPddMpIndicadorEntidadToPaIndicador(@RequestBody PaIndicadorDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionRegistrarService.copiarTodosPddMpIndicadorEntidadToPaIndicador(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TOTAL_RECURSOS_DISTRIBUIDO_POR_PROYECTO)
    @Override
    public PaActUbiDesagregacionDTO obtenerTotalRecursosDistribuidoPorProyecto(
            @PathVariable("id") Long idProyInversion, @PathVariable("anio") Long anioFiltro) {
        PaActUbiDesagregacionDTO respuesta = new PaActUbiDesagregacionDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerTotalRecursosDistribuidoPorProyecto(idProyInversion, anioFiltro);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_PAINDICADOR_FILTRADOS_POR_CAMPOS)
    @Override
    public GenericoDTO consultarTodosPaIndicadorfiltradosPorCampo(@RequestBody PaIndicadorDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.consultarTodosPaIndicadorfiltradosPorCampo(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_INDICADOR_POR_SU_ID)
    @Override
    public PaIndicadorDTO obtenerPaIndicadorPorId(@PathVariable("idPaIndicador") Long idPaIndicador) {
        PaIndicadorDTO respuesta = new PaIndicadorDTO();

        try {
            respuesta = paProgramacionConsultarService.obtenerPaIndicadorPorId(idPaIndicador);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_SUMATORIA_DE_MAGNITUDES_DE_INDICADOR_AL_POR_IDPAINDICADOR)
    @Override
    public GenericoDTO consultarSumatoriaDeMagnitudesDeIndicadorALPorIdPaIndicador(@RequestBody PaIndicadorDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService
                    .consultarSumatoriaDeMagnitudesDeIndicadorALPorIdPaIndicador(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BP_PROY_INV_ETNICO_POR_ID_POBLACION)
    @Override
    public GenericoDTO obtenerTodosBpProyInvEtnicoPorIdPoblacion(@PathVariable("id") Long idPoblacion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerTodosBpProyInvEtnicoPorIdPoblacion(idPoblacion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_TODOS_TEMAS_TRANSVERSALES_POR_UBICACION)
    @Override
    public PaActUbiTransvDTO eliminarTodosTemasTransversalesPorUbicacion(@PathVariable("id") Long idUbicacion, @PathVariable("idProyInv") Long idProyInv)
            throws SpddExceptions, JsonProcessingException {
        PaActUbiTransvDTO respuesta = new PaActUbiTransvDTO();
        try {
            respuesta = paProgramacionEliminarService.eliminarTodosTemasTransversalesPorUbicacion(idUbicacion, idProyInv);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_PAUBICACION)
    @Override
    public PaActUbicacionDTO modificarPaActUbicacion(@RequestBody PaActUbicacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaActUbicacionDTO respuesta = new PaActUbicacionDTO();
        try {
            respuesta = paProgramacionRegistrarService.modificarPaUbicacion(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_MODIFICAR_JUSTIFICACION_INCOSISTENCIA)
    @Override
    public PaInconsistenciaDTO modificarJustificacionInconsistencia(@RequestBody PaInconsistenciaDTO peticion)
            throws SpddExceptions {
        PaInconsistenciaDTO respuesta = new PaInconsistenciaDTO();
        try {
            respuesta = paProgramacionModificarService.modificarJustificacionInconsistencia(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_VALIDAR_INCONSISTENCIAS_ALERTAS)
    @Override
    public RespuestaDTO validarInconsistenciasAlertar(@PathVariable("ids") String idsInconsistenciasConcatenadas, @PathVariable("idProyInv") Long idProyInv, @PathVariable("tipoPlanAccion") String tipoPlanAccion,
                                                      @PathVariable("rolUsuario") String rolUsuario) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = paProgramacionRegistrarService.validarInconsistenciasAlertar(idsInconsistenciasConcatenadas, idProyInv, tipoPlanAccion, rolUsuario);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_PROYECTOS_DESACTUALIZADOS_FICHA_EBI_ENTIDAD)
    @Override
    public GenericoDTO proyectosDesactualizadosFichaEbi(
            @PathVariable("codigoEntidad") String codigoEntidad, @PathVariable("idPlanDesarrollo") Integer idPlanDesarrollo,
            @PathVariable("vigencia") Long vigencia, @PathVariable("esAlcaldia") boolean esAlcaldia) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.proyectosDesactualizadosFichaEbi(codigoEntidad, idPlanDesarrollo, vigencia, esAlcaldia);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping("/paprogramacion/sp_consulta_fecha_reporte/{vigencia}/{idPlanDesarrollo}/{codigoEntidad}/{momento}")
    @Override
    public RespuestaDTO spConsultaFechaReporte(@PathVariable("vigencia") Long vigencia, @PathVariable("idPlanDesarrollo") Long idPlanDesarrollo, @PathVariable("codigoEntidad") String codigoEntidad,
                                               @PathVariable("momento") Integer momento) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = paProgramacionRegistrarService.spConsultaFechaReporte(vigencia, idPlanDesarrollo, codigoEntidad, momento);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return respuesta;
    }

    @Override
    public PaActUbiDesagregacionDTO registrarPaActUbiDesagregacionReprogramacion(PaActUbiDesagregacionDTO peticion) {
        return null;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_INCONSISTENCIAS_REGISTRAR_INCONSISTENCIAS)
    @Override
    public PaInconsistenciaDTO registrarInconsistencias(@RequestBody PaInconsistenciaDTO peticion) {
        PaInconsistenciaDTO respuesta = new PaInconsistenciaDTO();

        try {
            paProgramacionRegistrarService.registrarInconsistenciasSP();
        } catch (SpddExceptions | SQLException e) {
            e.printStackTrace();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return new PaInconsistenciaDTO();
    }


    @PostMapping("/paprogramacion/actualizaInconsistenciasSP")
    @Override
    public PaInconsistenciaDTO actualizaInconsistenciasSP(@RequestBody PaInconsistenciaDTO peticion) {
        PaInconsistenciaDTO respuesta = new PaInconsistenciaDTO();

        try {
            respuesta = paProgramacionRegistrarService.actualizaInconsistenciasSP(
                    peticion.getIdPlanDesarrollo(),
                    peticion.getVigencia(),
                    peticion.getCodigoEntidad(),
                    peticion.getIdProyInversion(),
                    peticion.getModulo(),
                    peticion.getSubModulo(), peticion.getConsecutivo().toString(),
                    peticion.getJustificacion(),
                    peticion.getCodigo(),
                    peticion.getDescripcion()
            );
        } catch (SQLException e) {
            e.printStackTrace();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_ACT_UBI_DESAGREGACION_POR_ID_DESAGREGA)
    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdDesagrega(
            @PathVariable("id") Long idDesagrega, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerTodosPaActUbiDesagregacionPorIdDesagrega(idDesagrega, idPlanAperturaAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_EDITAR_PA_ACT_UBI_DESAGREGACION)
    @Override
    public PaActUbiDesagregacionDTO modificarPaActUbiDesagregacion(@RequestBody PaActUbiDesagregacionDTO peticion) {
        PaActUbiDesagregacionDTO respuesta = new PaActUbiDesagregacionDTO();
        try {
            respuesta = paProgramacionModificarService.modificarPaActUbiDesagregacion(peticion);
        } catch (SpddExceptions | JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TOTAL_GRUPO_ETARIO_POR_ACTIVIDAD)
    @Override
    public BigDecimal obtenerTotalPorActividadYGrupoEtario(@PathVariable("idPaActividad") Long idPaActividad,
                                                           @PathVariable("idPoblacion") Long idPoblacion) {
        BigDecimal respuesta = new BigDecimal(0);
        try {
            respuesta = paProgramacionConsultarService.obtenerTotalPorActividadYGrupoEtario(idPaActividad, idPoblacion);
        } catch (SpddExceptions e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_AFS_PLAN_APERTURA_POR_ID_PDD_VIGENCIA_Y_CODIGO_ENTIDAD)
    @Override
    public PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorIdPddVigenciaYCodigoEntidad(
            @RequestBody PaAfsPlanAperturaDTO peticion) {
        PaAfsPlanAperturaDTO respuesta = new PaAfsPlanAperturaDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerPaAfsPlanAperturaPorIdPddVigenciaYCodigoEntidad(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ABRIR_CERRAR_PA_AFS_PLAN_APERTURA)
    @Override
    public PaAfsPlanAperturaDTO abrirCerrarPaAfsPlanApertura(@RequestBody PaAfsPlanAperturaDTO peticion) {
        PaAfsPlanAperturaDTO respuesta = new PaAfsPlanAperturaDTO();
        try {
            respuesta = paProgramacionRegistrarService.abrirCerrarPaAfsPlanApertura(peticion);
        } catch (SpddExceptions | SQLException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_GENERAR_REPORTE_CONSOLIDADO_ABRIR_CERRAR)
    @Override
    @ResponseBody
    public RespuestaReporteDTO generarReporteConsolidado(@RequestBody PaAfsPlanAperturaDTO peticion) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        try {
            respuesta = ipaReporteService.generarReporteConsolidadoAbrirCerrar(peticion);
        } catch (SpddExceptions | JRException | SQLException | IOException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }


    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_AFS_PLAN_APERTURA_POR_PLANIFICACION_Y_ENTIDAD)
    @Override
    public PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorPlanificacionYEntidad(@RequestBody PaAfsPlanificacionDTO peticion) {
        PaAfsPlanAperturaDTO respuesta = new PaAfsPlanAperturaDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerPaAfsPlanAperturaPorPlanificacionYEntidad(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_AFS_PLAN_APERTURA_POR_PLANIFICACION_Y_ENTIDAD_SOLAMENTE)
    @Override
    public PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorPlanificacionYEntidadSolamente(@RequestBody PaAfsPlanificacionDTO peticion) {
        PaAfsPlanAperturaDTO respuesta = new PaAfsPlanAperturaDTO();
        try {
            respuesta = paProgramacionConsultarService.obtenerPaAfsPlanAperturaPorPlanificacionYEntidadSolamente(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_GRUPO_ETARIO_POR_ACTIVIDAD)
    @Override
    public GenericoDTO obtenerGrupoEtarioPorActividad(@PathVariable("idPaActividad") Long idPaActividad) {
        GenericoDTO respuesta = new GenericoDTO();

        try {

            respuesta = paProgramacionConsultarService.obtenerGrupoEtarioPorActividad(idPaActividad);

        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TEMAS_TRANSVERSALES_ACTIVIDAD)
    @Override
    public GenericoDTO obtenerTemasTransversalesActividad(
            @PathVariable("idPaActividad") Long idPaActividad, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setTotal(0L);
        try {
            respuesta = paProgramacionConsultarService.obtenerTemasTransversalesActividad(idPaActividad, idPlanAperturaAnterior);

        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_ACTIVIDAD_ASOCIADA_POR_ID)
    @Override
    public PaActividadAsociadaDTO obtenerActividadAsociadaPorId(@PathVariable("idPaActividad") Long idPaActividad) {
        PaActividadAsociadaDTO respuesta = new PaActividadAsociadaDTO();

        try {

            respuesta = paProgramacionConsultarService.obtenerActividadAsociadaPorId(idPaActividad);

        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_UBICACION_ASOCIADA)
    @Override
    public PaActUbicacionDTO eliminarPaUbicacionAsociada(@RequestBody PaActUbicacionDTO peticion) {

        PaActUbicacionDTO respuesta = new PaActUbicacionDTO();
        try {
            respuesta = paProgramacionEliminarService.eliminarPaUbicacionAsociada(peticion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_NOTIFICAR_ESTADO_DEVUELTO_SEGUIMIENTO_PROGRAMA)
    @Override
    public GenericoDTO notificarEstadoDevuelto(@RequestBody BuzonNotificacionesDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionRegistrarService.notificarEstadoDevuelto(peticion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLER_CONSULTAR_ASOCIACIONES_UBICACION_POR_ID)
    @Override
    public GenericoDTO consultarAsociacionesUbicacion(@PathVariable("idPaUbicacion") Long idPaUbicacion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paProgramacionRegistrarService.consultarAsociacionesUbicacionPorId(idPaUbicacion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }
}
