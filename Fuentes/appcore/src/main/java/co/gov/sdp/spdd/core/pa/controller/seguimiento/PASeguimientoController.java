package co.gov.sdp.spdd.core.pa.controller.seguimiento;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.nhspdd.common.validador.NHSPDDCamposValidar;
import co.gov.sdp.nhspdd.common.validador.NHSPDDReglasValidacion;
import co.gov.sdp.nhspdd.common.validador.NHSPDDResultadoValidacion;
import co.gov.sdp.spdd.core.ip.controller.ipplandistrital.IPPlanDistritalController;
import co.gov.sdp.spdd.core.iservice.administracion.ls.IArgumentoListaSimpleConsultar;
import co.gov.sdp.spdd.core.pa.controller.paprogramacion.PAProgramacionController;
import co.gov.sdp.spdd.core.pa.icontroller.seguimiento.IPASeguimientoController;
import co.gov.sdp.spdd.core.pa.iservice.seguimiento.IPASeguimientoConsultarService;
import co.gov.sdp.spdd.core.pa.iservice.seguimiento.IPASeguimientoEliminarService;
import co.gov.sdp.spdd.core.pa.iservice.seguimiento.IPASeguimientoModificarService;
import co.gov.sdp.spdd.core.pa.iservice.seguimiento.IPASeguimientoRegistrarService;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.List;
import java.util.Map;

/**
 * Implementacion del controlador de Seguimiento de PA
 *
 * @author Nicolas Zuluaga
 * @version 1.0 02/02/2021
 */
@RestController
public class PASeguimientoController extends TipoReferenciaConversion implements IPASeguimientoController {

    @Autowired
    IPASeguimientoConsultarService paSeguimientoConsultarService;

    @Autowired
    IPASeguimientoRegistrarService paSeguimientoRegistrarService;

    @Autowired
    IPASeguimientoEliminarService paSeguimientoEliminarService;

    @Autowired
    IPASeguimientoModificarService paSeguimientoModificarService;

    @Autowired
    IArgumentoListaSimpleConsultar argumentoListaSimpleConsultar;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    AppCoreUtil appCoreUtil;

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

    /**
     * Metodo privado que permite setiar los valores necesarios para el log sin buscar mensaje de aplicación.
     *
     * @param msgLogger      string que represente el mensaje que tendra el log
     * @param severidadLoger String que representa la severidad del log
     * @param nombreClase    String que representa el nombre de la clase donde se
     *                       presenta el log
     * @param lenguaje       String contiene el lenguaje, por defecto es null
     */
    private void mensajeLoggerSinMensaje(String msgLogger, String severidadLoger, Class<?> nombreClase, String lenguaje) {
        spddLogger.mensajeLogger(msgLogger, severidadLoger, nombreClase);
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_SEGUIMIENTO_MODIFICAR_PA_INDICADOR)
    @Override
    public PaIndicadorDTO modificarPaIndicadorSeguimiento(@RequestBody PaIndicadorDTO peticion)
            throws JsonProcessingException {
        PaIndicadorDTO respuesta = new PaIndicadorDTO();

        try {
            respuesta = paSeguimientoModificarService.modificarPaIndicadorSeguimiento(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_PA_INDICADOR_POR_SU_ID)
    @Override
    public PaIndicadorDTO obtenerPaIndicadorPorIdSeguimiento(@PathVariable("idPaIndicador") Long idPaIndicador)
            throws SpddExceptions {

        PaIndicadorDTO respuesta = new PaIndicadorDTO();

        try {
            respuesta = paSeguimientoConsultarService.obtenerPaIndicadorPorId(idPaIndicador);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGIND_POR_ID)
    @Override
    public PaIndSeguimientoDTO obtenerPaIndSegPorId(@PathVariable("idSegInd") Long idSegInd)
            throws SpddExceptions {

        PaIndSeguimientoDTO respuesta = new PaIndSeguimientoDTO();

        try {
            respuesta = paSeguimientoConsultarService.obtenerPaIndSegPorId(idSegInd);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_ELIMINAR_PASEGIND_POR_ID)
    @Override
    public GenericoDTO eliminarPaIndSegPorId(@PathVariable("idSegInd") Long idSegInd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoEliminarService.eliminarPaIndSegPorId(idSegInd);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_MP_INDICADOR_SEGUIMIENTO)
    @Override
    public GenericoDTO obtenerIndicadorPDDSeguimiento(@RequestBody PaIndicadorDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarObtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paSeguimientoConsultarService.consultarIndicadorPDDSeguimiento(peticion);
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                appCoreUtil.mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }

        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;


    }


    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_COPIAR_PDD_INDICADOR_A_PAINDICADOR)
    @Override
    public RespuestaDTO copiarPddMpIndicadorEntidadToPaIndicadorSeguimiento(@RequestBody PaIndicadorDTO peticion) {
        RespuestaDTO respuesta = new RespuestaDTO();

        try {
            respuesta = paSeguimientoRegistrarService
                    .copiarPddMpIndicadorEntidadToPaIndicadorSeguimiento(peticion);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }


    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PACRP_POR_ID_PROY_INVERSION_FILTRADO)
    @Override
    public GenericoDTO obtenerTodosPaCrpPorIdProyInversionFiltrado(
            @PathVariable("codEntidad") String codigoEntidad, @PathVariable("codigoProyecto") Long codigoProyecto,
            @PathVariable("idActividad") Long idActividad, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.obtenerTodosPaCrpPorIdProyInversionFiltrado(
                    codigoEntidad, codigoProyecto, idActividad, vigencia, idPlanValidacionAnterior);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }


        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_SEGUIMIENTO_CONSULTAR_SEGUIMIENTO_POBLACION_POR_ID_PA_UBICACION)
    @Override
    public GenericoDTO consultarPaActUbiSegPobPorIdPaUbicacion(@PathVariable("idPaUbicacion") Long idPaUbicacion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.consultarPaActUbiSegPobPorIdPaUbicacion(idPaUbicacion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_GUARDAR_PACRP)
    @Override
    public PaCrpDTO registrarPaCrp(@RequestBody PaCrpDTO peticion) {
        PaCrpDTO respuesta = new PaCrpDTO();
        try {
            respuesta = paSeguimientoRegistrarService.registrarPaCrp(peticion);
        } catch (SpddExceptions | JsonProcessingException e) {
            e.printStackTrace();

            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_GUARDAR_PACRP_ACTIVIDAD_SEG)
    @Override
    public PaCrpActividadSegDTO registrarPaCrpActividadSeg(@RequestBody PaCrpActividadSegDTO peticion) {
        PaCrpActividadSegDTO respuesta = new PaCrpActividadSegDTO();
        try {
            respuesta = paSeguimientoRegistrarService.registrarPaCrpActividadSeg(peticion);
        } catch (SpddExceptions | JsonProcessingException e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_EDITAR_PACRP_ACTIVIDAD_SEG)
    @Override
    public PaCrpActividadSegDTO editarPaCrpActividadSeg(@RequestBody PaCrpActividadSegDTO peticion) {
        PaCrpActividadSegDTO respuesta = new PaCrpActividadSegDTO();
        try {
            respuesta = paSeguimientoModificarService.editarPaCrpActividadSeg(peticion);
        } catch (SpddExceptions | JsonProcessingException e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_TAREA_SEG_POR_ID_TAREA_FILTRADO)
    @Override
    public GenericoDTO obtenerPaTareaSegPorIdTareaFiltrado(@RequestBody PaTareaSegDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.obtenerPaTareaSegPorIdTareaFiltrado(peticion);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_CONSULTAR_TODOS_PACRONOGRAMAPROGRAMA_POR_IDTAREA)
    @Override
    public PaCronogramaProgramSegDTO consultarTodosPaCronogramaProgramaPorIdTarea(
            @PathVariable("id") Long idTarea, @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        PaCronogramaProgramSegDTO respuesta = new PaCronogramaProgramSegDTO();
        try {
            respuesta = paSeguimientoConsultarService.consultarTodosPaCronogramaProgramaPorIdTarea(idTarea, idPlanValidacionAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }


    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_REGISTRAR_PA_ACT_UBI_SEG_POB)
    @Override
    public PaActUbiSegPobDTO registrarPaActUbiSegPob(@RequestBody PaActUbiSegPobDTO peticion) {
        PaActUbiSegPobDTO respuesta = new PaActUbiSegPobDTO();
        try {
            respuesta = paSeguimientoRegistrarService.registrarPaActUbiSegPob(peticion);
        } catch (SpddExceptions | JsonProcessingException | ParseException e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_GUARDAR_PA_TAREA_SEG)
    @Override
    public PaTareaSegDTO registrarPaTareaSeg(@RequestBody PaTareaSegDTO peticion) {
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPaTareaSeg();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarRegistrarPaTareaSeg(peticion,
                camposAValidar);
        PaTareaSegDTO respuesta = new PaTareaSegDTO();
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paSeguimientoRegistrarService.registrarPaTareaSeg(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        PASeguimientoController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions | JsonProcessingException e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_MODIFICAR_PA_ACT_UBI_SEG_POB)
    @Override
    public PaActUbiSegPobDTO editarPaActUbiSegPob(@RequestBody PaActUbiSegPobDTO peticion) {
        PaActUbiSegPobDTO respuesta = new PaActUbiSegPobDTO();
        try {
            respuesta = paSeguimientoModificarService.editarPaActUbiSegPob(peticion);
        } catch (SpddExceptions | JsonProcessingException e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_GUARDAR_PA_ACT_UBI_SEG_MAG)
    @Override
    public PaActUbiSegMagDTO registrarPaActUbiSegMag(@RequestBody PaActUbiSegMagDTO peticion) {
        PaActUbiSegMagDTO respuesta = new PaActUbiSegMagDTO();
        try {
            respuesta = paSeguimientoRegistrarService.registrarPaActUbiSegMag(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_CRONOGRAMA_SEGUIMIENTO_TAREAS)
    @Override
    public PaCronogramaTareaDTO obtenerCronogramaSeguimientoTareas(@PathVariable("id") Long idProyInversion,
                                                                   @PathVariable("vigencia") Long vigencia, @PathVariable("idTipoTarea") Long idTipoTarea,
                                                                   @PathVariable("idLsEstadoTarea") Long idLsEstadoTarea,
                                                                   @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        PaCronogramaTareaDTO respuesta = new PaCronogramaTareaDTO();
        try {
            respuesta = paSeguimientoConsultarService.obtenerCronogramaSeguimientoTareas(
                    idProyInversion, vigencia, idTipoTarea, idLsEstadoTarea, idPlanValidacionAnterior);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_ELIMINAR_TAREASEG_POR_VALIDACION_PLANIFICACION)
    @Override
    public GenericoDTO eliminiarTareaSegPorTareaYVigenciaPlanificacion(
            @PathVariable("idTarea") Long idTarea, @PathVariable("idValidacionActual") Long idValidacionActual) {
        GenericoDTO respuesta;
        try{
            respuesta = paSeguimientoEliminarService.eliminiarTareaSegPorTareaYValidacionPlanificacion(idTarea, idValidacionActual);
        }catch (SpddExceptions e){
            respuesta = new GenericoDTO();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLoggerSinMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_MODIFICAR_PA_ACT_UBI_SEG_MAG)
    @Override
    public PaActUbiSegMagDTO modificarPaActUbiSegMag(@RequestBody PaActUbiSegMagDTO peticion) {
        PaActUbiSegMagDTO respuesta = new PaActUbiSegMagDTO();
        try {
            respuesta = paSeguimientoModificarService.modificarPaActUbiSegMag(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_ACT_UBI_SEG_MAG_VIG_PARA_ENTIDADES)
    @Override
    public GenericoDTO consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYAnioFinanciacionParaEntidades(
            @RequestBody PaActUbiSegMagDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService
                    .consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYAnioFinanciacionParaEntidades(peticion);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_CREAR_SEGUIMIENTO_INDICADOR)
    @Override
    public PaIndSeguimientoDTO registrarPaIndSeguimiento(@RequestBody PaIndSeguimientoDTO peticion) {
        PaIndSeguimientoDTO respuesta = new PaIndSeguimientoDTO();
        try {
            respuesta = paSeguimientoRegistrarService.registrarPaIndSeguimiento(peticion);
        } catch (JsonProcessingException | SpddExceptions | ParseException e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_SEGUIMIENTO_OBTENER_SEG_IND_POR_ID_INDICADOR_Y_FECHA_REPORTE)
    @Override
    public PaIndSeguimientoDTO buscarPorIndicador(
            @PathVariable("id") Long idIndicador, @PathVariable("idValidacion") Long idValidacion,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        PaIndSeguimientoDTO respuesta = new PaIndSeguimientoDTO();
        try {
            respuesta = paSeguimientoConsultarService.consultarPorIndicador(idIndicador, idValidacion, idPlanValidacionAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_OBSERVACION_ID_PA_UBICACION)
    @Override
    public PaActUbiSegMagDTO obtenerUbicacionPorIdPaUbicacion(
            @PathVariable("idPaUbicacion") Long idPaUbicacion,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior,
            @PathVariable("idPlanificacion") Long idPlanificacion) {
        PaActUbiSegMagDTO respuesta = new PaActUbiSegMagDTO();
        try {
            respuesta = paSeguimientoConsultarService.obtenerObservacionPorIdPaUbicacion(idPaUbicacion, idPlanValidacionAnterior, idPlanificacion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_PA_ACT_UBI_SEG_MAG_POR_ID)
    @Override
    public PaActUbiSegMagDTO consultarPaActUbiSegMagPorId(@PathVariable("id") Long idUbiSeg) {
        PaActUbiSegMagDTO respuesta = new PaActUbiSegMagDTO();
        try {
            respuesta = paSeguimientoConsultarService.consultarPaActUbiSegMagPorId(idUbiSeg);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_CONSOLIDADO_MAGNITUDES_POR_ACTIVIDAD_PARA_ENTIDADES)
    @Override
    public PaActUbiSegMagDTO consultarConsolidadoDeMaginitudPorActividad(@RequestBody PaActUbiSegMagDTO peticion) {
        PaActUbiSegMagDTO respuesta = new PaActUbiSegMagDTO();
        try {
            respuesta = paSeguimientoConsultarService.consultarConsolidadoDeMaginitudPorActividad(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_CONSOLIDADO_RECURSOS_POR_ACTIVIDAD_PARA_ENTIDADES)
    @Override
    public PaActUbiSegMagVigDTO cosultarConsolidadoDeRecursosPorActividad(@RequestBody PaActUbiSegMagDTO peticion) {
        PaActUbiSegMagVigDTO respuesta = new PaActUbiSegMagVigDTO();
        try {
            respuesta = paSeguimientoConsultarService.cosultarConsolidadoDeRecursosPorActividad(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_CONSOLIDADO_RECURSOS_POR_PROYECTO_PARA_ENTIDADES)
    @Override
    public PaActUbiSegMagVigDTO cosultarConsolidadoDeRecursosPorProyecto(@RequestBody PaActUbiSegMagDTO peticion) {
        PaActUbiSegMagVigDTO respuesta = new PaActUbiSegMagVigDTO();
        try {
            respuesta = paSeguimientoConsultarService.cosultarConsolidadoDeRecursosPorProyecto(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_ACT_UBI_SEG_MAG_PARA_ALCALDIAS)
    @Override
    public GenericoDTO consultarTodosPaActUbiSegMagPorIdPaUbicacionYAnioFinanciacionParaAlcaldias(
            @RequestBody PaActUbiSegMagDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService
                    .consultarTodosPaActUbiSegMagPorIdPaUbicacionYAnioFinanciacionParaAlcaldias(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_CONSOLIDADO_RECURSOS_POR_ACTIVIDAD_Y_PROYECTO_PARA_ALCALDIAS)
    @Override
    public PaActUbiSegMagDTO consultarConsolidadoDeRecursosPorProyectoYActividadParaAlcaldias(
            @RequestBody PaActUbiSegMagDTO peticion) {
        PaActUbiSegMagDTO respuesta = new PaActUbiSegMagDTO();
        try {
            respuesta = paSeguimientoConsultarService
                    .consultarConsolidadoDeRecursosPorProyectoYActividadParaAlcaldias(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_MODIFICAR_SEGUIMIENTO_INDICADOR)
    @Override
    public PaIndSeguimientoDTO modificarPaIndSeguimiento(@RequestBody PaIndSeguimientoDTO peticion) {
        PaIndSeguimientoDTO respuesta = new PaIndSeguimientoDTO();
        try {
            respuesta = paSeguimientoModificarService.modificarPaIndSeguimiento(peticion);
        } catch (JsonProcessingException | SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_ACT_UBI_SEG_MAG_VIG_POR_ID_UBI_SEG_PARA_ALCALDIAS)
    @Override
    public GenericoDTO consultarTodosPaActUbiSegMagVigPorIdUbiSegParaAlcaldias(
            @PathVariable("idPaActividad") Long idPaActividad,
            @PathVariable("vigencia") Long vigencia, @PathVariable("idUbiSeg") Long idUbiSeg,
            @PathVariable("idPlanificacion") Long idPlanificacion, @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.consultarTodosPaActUbiSegMagVigPorIdUbiSegParaAlcaldias(idPaActividad, vigencia, idUbiSeg, idPlanificacion, idPlanValidacionAnterior);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_BPPROYECTOINVERSION_ASOCIADOS_A_PA)
    @Override
    public GenericoDTO consultarTodosBpProyectosInversionAsociadosAPA(@RequestBody PaProyInvAsociadoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.consultarTodosBpProyectosInversionAsociadosAPA(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_BPPROYECTOINVERSION_ASOCIADOS_A_PA_HISTORICO)
    @Override
    public GenericoDTO consultarTodosBpProyectosInversionAsociadosAPAHistorico(@RequestBody PaProyInvAsociadoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.consultarTodosBpProyectosInversionAsociadosAPAHistorico(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_GUARDAR_PA_ACT_UBI_SEG_COND)
    @Override
    public PaActUbiSegCondDTO registrarPaActUbiSegCond(@RequestBody PaActUbiSegCondDTO peticion) {
        PaActUbiSegCondDTO respuesta = new PaActUbiSegCondDTO();

        try {
            respuesta = paSeguimientoRegistrarService.registrarPaActUbiSegCond(peticion);
        } catch (JsonProcessingException | SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_SEGUIMIENTO_CONSULTAR_SEG_INDICADOR_ENTIDAD)
    public GenericoDTO consultarSeguimientoIndicadoresEntidad(@RequestBody PaIndicadorDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.consultarPaIndSeguimientoPorEntidad(peticion);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_FECHA_CORTE_CRONOGRAMA_TAREAS)
    @Override
    public PaAfsPlanificacionDTO obtenerFechaCorteCronogramaTareas(@RequestBody PaAfsPlanificacionDTO peticion) {
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.obtenerFechaCorteCronogramaTareas();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarObtenerFechaCorteCronogramaTareas(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paSeguimientoConsultarService.obtenerFechaCorteCronogramaTareas(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        PASeguimientoController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_MES_EJECUTADO_EN_FECHA_CORTE)
    @Override
    public GenericoDTO obtenerTodosMesEjecutadoEnFechaCorte(@RequestBody PaAfsPlanificacionDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.obtenerFechaCorteCronogramaTareas();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarObtenerFechaCorteCronogramaTareas(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paSeguimientoConsultarService.obtenerTodosMesEjecutadoEnFechaCorte(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        PASeguimientoController.class, respuesta.getLenguaje());
            }

        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_CONSULTAR_TODOS_PA_ACTIVIDAD_ASOCIADA_POR_ID_PROY_INVERSION)
    @Override
    public GenericoDTO consultarTodosPaActividadAsociadaPorIdProyInversion(
            @PathVariable("id") Long idProyInversion, @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior,
            @PathVariable("vigencia") Long vigencia) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService
                    .consultarTodosPaActividadAsociadaPorIdProyInversionProgramadas(idProyInversion, idPlanValidacionAnterior, vigencia);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_ACTIVIDAD_ASOCIADO_POR_FILTRO_UBICACION_INVERSION)
    @Override
    public GenericoDTO obtenerTodosPaActividadAsociadaPorFiltroUbicacionInversionProgramadas(@RequestBody PaActividadAsociadaDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.obtenerTodosPaActividadAsociadaPorFiltroUbicacionInversionProgramadas(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_CONSULTAR_PA_ACT_UBICACION_FILTRADO)
    @Override
    public GenericoDTO obtenerPaActUbicacionPorIdActividadyDireccionProgramadas(@RequestBody PaActUbicacionDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.obtenerPaActUbicacionPorIdActividadyDireccionProgramadas(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_CONSULTAR_TODOS_PA_ACT_UBICACION_POR_ID_PA_ACTIVIDAD)
    @Override
    public GenericoDTO consultarTodosPaActUbicacionPorIdPaActividad(
            @PathVariable("id") Long idPaActividad, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.consultarTodosPaActUbicacionProgramadaPorIdPaActividad(idPaActividad, vigencia, idPlanValidacionAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_PLAN_DESARROLLO_SALIENTE_PARA_PA)
    @Override
    public PddDTO consultarPddSaliente(@PathVariable("idPlanDesarrolloVigente") Long idPlanDesarrolloVigente,
                                       @PathVariable("vigencia") Long vigencia) {
        PddDTO respuesta = new PddDTO();

        try {
            respuesta = paSeguimientoConsultarService.consultarPddSaliente(idPlanDesarrolloVigente, vigencia);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }


    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_PLAN_DESARROLLO_LOCAL_SALIENTE_PARA_PA)
    @Override
    public PdlDTO consultarPdlSaliente(@PathVariable("idPlanDesarrolloLocalVigente") Long idPlanDesarrolloLocalVigente, @PathVariable("vigencia") Long vigencia) {
        PdlDTO respuesta = new PdlDTO();

        try {
            respuesta = paSeguimientoConsultarService.consultarPdlSaliente(idPlanDesarrolloLocalVigente, idPlanDesarrolloLocalVigente);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_TAREA_SEG_POR_ID_TAREA)
    @Override
    public GenericoDTO obtenerPaTareaSegPorIdTarea(@PathVariable("id") Long idTarea) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.obtenerPaTareaSegPorIdTarea(idTarea);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_SEGUIMIENTO_OBTENER_TODOS_PA_INDICADOR_ANUALIZA_POR_ID_PA_INDICADOR)
    @Override
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(
            @PathVariable("id") Long idPaIndicador, @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior,
            @PathVariable("vigencia") Long vigencia) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paSeguimientoConsultarService.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(
                    idPaIndicador, idPlanValidacionAnterior, vigencia);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_SEGUIMIENTO_OBTENER_TODOS_PA_INDICADOR_ANUALIZA_POR_ID_PA_INDICADOR_ALCALDIA)
    @Override
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorAlcaldia(
            @PathVariable("id") Long idPaIndicador,
            @PathVariable("vigencia") Long vigencia, @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paSeguimientoConsultarService.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorAlcaldia(idPaIndicador, vigencia, idPlanValidacionAnterior);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            Logger logger = LogManager.getLogger(PAProgramacionController.class);
            logger.error(e);
            appCoreUtil.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    /**
     * Metodo que obtiene la fecha de reporte de seguimiento
     *
     * @param idPlanDesarrollo         ID pdd a consultar
     * @param idPlanValidacionAnterior ID plan validacion historico a consultar
     * @return Planificacion encontrada
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_SEGUIMIENTO_OBTENER_PDD_POR_ID)
    public PaAfsPlanificacionDTO obtenerFechaReporte(
            @PathVariable("id") Long idPlanDesarrollo, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {

        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();

        try {
            respuesta = paSeguimientoConsultarService.obtenerFechaReporte(idPlanDesarrollo, vigencia, idPlanValidacionAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_SEGUIMIENTO_OBTENER_PDD_POR_FILTROS)
    @Override
    public GenericoDTO filtroFechaReporte(@PathVariable("id") Long idPlanDesarrollo, @PathVariable("vigencia") Long vigencia,
                                          @PathVariable("idLsProceso") Long idLsProceso) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paSeguimientoConsultarService.filtroFechaReporte(idPlanDesarrollo, vigencia, idLsProceso);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_SEGUIMIENTO_FILTRO_FECHA_TODOS)
    @Override
    public GenericoDTO fechaReporteTodos(@PathVariable("id") Long idPlanDesarrollo, @PathVariable("idLsProceso") Long idLsProceso) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paSeguimientoConsultarService.fechaReporteTodos(idPlanDesarrollo, idLsProceso);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_SEGUIMIENTO_OBTENER_ALL_PLANIFICACION)
    @Override
    public GenericoDTO obtenerPlanificacionPorIdDesarrollo(@PathVariable("id") Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paSeguimientoConsultarService.obtenerPlanificacionPorIdDesarrollo(idPlanDesarrollo);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_INCONSISTENCIAS_REGISTRAR_INCONSISTENCIAS_SEGUIMIENTO)
    @Override
    public PaInconsistenciaDTO registrarInconsistenciasSeguimiento(@RequestBody PaInconsistenciaDTO peticion) throws SpddExceptions, SQLException {
        PaInconsistenciaDTO respuesta = new PaInconsistenciaDTO();

        try {
            paSeguimientoRegistrarService.registrarInconsistenciasSeguimiento(peticion);
        } catch (SpddExceptions | SQLException e) {
            e.printStackTrace();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return new PaInconsistenciaDTO();
    }

    @GetMapping("/paseguimiento/core_controller_paseguimiento_consultar_todos_pa_inconsistencia_por_filtro_sp/{idPlanDesarrollo}/{vigencia}/{codigoEntidad}/{modUbicacion}/{modCronograma}/{modIndicadores}/{tipoIncosistencia}/{tipoAlerta}/{idProyInversion}/{esPdl}/{idPlanValidacionAnterior}")
    @Override
    public GenericoDTO consultarTodasPaInconsistenciafiltradoSP(@PathVariable("idPlanDesarrollo") Integer idPlanDesarrollo,
                                                                @PathVariable("vigencia") Integer vigencia,
                                                                @PathVariable("codigoEntidad") String codigoEntidad,
                                                                @PathVariable("modUbicacion") String modUbicacion,
                                                                @PathVariable("modCronograma") String modCronograma,
                                                                @PathVariable("modIndicadores") String modIndicadores,
                                                                @PathVariable("tipoIncosistencia") Integer tipoIncosistencia,
                                                                @PathVariable("tipoAlerta") Integer tipoAlerta,
                                                                @PathVariable("idProyInversion") Integer idProyInversion,
                                                                @PathVariable("esPdl") Boolean esPdl,
                                                                @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) throws SQLException {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.consultarTodasPaInconsistenciafiltradoSP(idPlanDesarrollo, vigencia, codigoEntidad, modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta, idProyInversion, esPdl, idPlanValidacionAnterior);
        } catch (SQLException | SpddExceptions e) {
            e.printStackTrace();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }


    @GetMapping("/paseguimiento/core_controller_consulta_archivo_temporal/{idTipo}/{idProyInversion}")
    @Override
    public GenericoDTO consultarArchivoTemporalSP(@PathVariable("idTipo") Integer idTipo,
                                                  @PathVariable("idProyInversion") Integer idProyInversion) throws SQLException {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.consultarArchivoTemporalSP(idTipo, idProyInversion);
        } catch (SQLException e) {
            e.printStackTrace();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping("/paseguimiento/actualizaInconsistenciasSeguimientoSP")
    @Override
    public PaInconsistenciaDTO actualizaInconsistenciasSeguimientoSP(@RequestBody PaInconsistenciaDTO peticion) {
        PaInconsistenciaDTO respuesta = null;
        try {
            respuesta = paSeguimientoRegistrarService.actualizaInconsistenciasSeguimientoSP(peticion);

        } catch (SQLException | SpddExceptions | JsonProcessingException e) {
            e.printStackTrace();
            respuesta = new PaInconsistenciaDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping("/paseguimiento/ejecutarSpRepoUIEntidad")
    @Override
    public GenericoDTO ejecutarSpReportes(@RequestBody ReportesParamsDTO reporteDTO) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoRegistrarService.ejecutarSpReportes(reporteDTO);
        } catch (SQLException e) {
            e.printStackTrace();
            respuesta.setTotal(0L);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, ""));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, ""),
                    NHSPDDConstantes.SEVERIDAD_ERROR, PAProgramacionController.class);
        }
        return respuesta;
    }

    @PostMapping("/paseguimiento/ejecutarSpRepoUIVersionActual")
    @Override
    public GenericoDTO ejecutarSpReportesVersionActual(@RequestBody ReportesParamsDTO reporteDTO) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoRegistrarService.ejecutarSpReportesVersionActual(reporteDTO);
        } catch (SQLException e) {
            e.printStackTrace();
            respuesta.setTotal(0L);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, ""));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, ""),
                    NHSPDDConstantes.SEVERIDAD_ERROR, PAProgramacionController.class);
        }
        return respuesta;
    }


    /**
     * Metodo que obtiene el seguimiento de un indicador por PDD, vigencia y plan validacion anterior si aplica
     *
     * @param idPlanDesarrollo         ID pdd a filtrar
     * @param vigencia                 Vigencia a filtrar
     * @param idPlanValidacionAnterior ID planificacion historica a consultar
     * @return Generico con resultados obtenidos
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_SEGUIMIENTO_OBTENER_INDICADOR_ID_VIGENCIA)
    public GenericoDTO obtenerSeguimientoIndicadorYVigenciaConsolidado(
            @PathVariable("id") Long idPlanDesarrollo, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(idPlanDesarrollo, vigencia, idPlanValidacionAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    /**
     * Metodo que permite consultar Devolucion
     *
     * @param codigoEntidad String que contiene el codigo de la entidad para filtrar la consulta
     * @param idIndicador   Long que contiene el id del Indicador para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_SEGUIMIENTO_CONSULTAR_DEVOLUCION)
    public GenericoDTO consultarDevolucion(@PathVariable("codigoEntidad") String codigoEntidad, @PathVariable("idIndicador") Long idIndicador) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.consultarDevolucion(codigoEntidad, idIndicador);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    /**
     * Obtiene el seguimiento de indicadores de alcaldias
     *
     * @param idPaIndicador            ID indicador a filtrar
     * @param vigencia                 Vigencia a filtrar
     * @param idPlanValidacionAnterior Plan validacion historico a filtrar
     * @return Generico con resultados obtenidos
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_SEGUIMIENTO_OBTENER_INDICADOR_ID_VIGENCIA_ALCALDIA)
    public GenericoDTO obtenerSeguimientoIndicadorYVigenciaConsolidadoAlcaldia(
            @PathVariable("id") Long idPaIndicador, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigenciaAlcaldia(idPaIndicador, vigencia, idPlanValidacionAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    /**
     * Metodo que permite actualizar Estado Indicador Finalizado Cumplimiento
     * @param idPaIndicador Long contiene el id del PaIndicador para filtrar la actualizacion
     * @return un dto que contiene un mensaje de exito o fracaso
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_SEGUIMIENTO_ACTUALIZAR_ESTADO_INDICADOR)
    public GenericoDTO actualizarEstadoIndicadorFinalizadoCumplimiento(@PathVariable("idPaIndicador") Long idPaIndicador) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.actualizarEstadoPAIndicadorFinalizadoCumplimiento(idPaIndicador);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }


    /**
     * Método que permite obtener la magnitud entregada
     *
     * @param idMetaPlan ID meta plan a filtrar
     * @param vigencia   Vigencia a filtrar
     * @return Generico con resultados obtenidos
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_SEGUIMIENTO_OBTENER_UBICACION_MAGNITUD_ENTREGADA)
    public GenericoDTO obtenerSeguimientoUbicacionMagnitugEntregada(@PathVariable("idMetaPlan") Long idMetaPlan, @PathVariable("vigencia") Long vigencia) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.obtenerSeguimientoUbicacionMagnitugEntregada(idMetaPlan, vigencia);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_MAGNITUDES_POR_ID_UBICACION)
    @Override
    public GenericoDTO consultarPaActUbiSegMagPorIdPaUbicacion(
            @PathVariable("idPaUbicacion") Long idPaUbicacion, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.consultarSegMagnitudesPorIdPAUbicacion(idPaUbicacion, vigencia, idPlanValidacionAnterior);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_DESAGREGACION_POR_ID_UBICACION)
    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(@PathVariable("idPaUbicacion") Long idPaUbicacion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(idPaUbicacion);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_POBLACION_ATENDIDA_POR_ETARIO_UBICACION)
    @Override
    public GenericoDTO obtenerPoblacionAtendidaEtarioUbicacion(
            @PathVariable("idUbiEtario") Long idUbiEtario, @PathVariable("vigencia") Long vigencia, @PathVariable("idPaUbicacion") Long idPaUbicacion,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.obtenerPoblacionAtendidaPorEtarioYUbicacion(idUbiEtario, vigencia, idPaUbicacion, idPlanValidacionAnterior);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_GRUPO_ATENDIDO_POR_ID_SEG_POB)
    @Override
    public GenericoDTO obtenerGrupoAtendidoPorIdSegPob(
            @PathVariable("idSegPob") Long idSegPob, @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.obtenerGrupoAtendidoPorIdSegPob(idSegPob, idPlanValidacionAnterior);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_MODIFICAR_PA_ACT_UBI_SEG_COND)
    @Override
    public PaActUbiSegCondDTO editarPaActUbiSegCond(@RequestBody PaActUbiSegCondDTO peticion) {
        PaActUbiSegCondDTO respuesta = new PaActUbiSegCondDTO();
        try {
            respuesta = paSeguimientoModificarService.editarPaActUbiSegCond(peticion);
        } catch (SpddExceptions | JsonProcessingException e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_ELIMINAR_PA_ACT_UBI_SEG_COND)
    @Override
    public PaActUbiSegCondDTO eliminarPaActUbiSegCond(@PathVariable("idSegCond") Long idSegCond) {
        PaActUbiSegCondDTO respuesta = new PaActUbiSegCondDTO();
        try {
            respuesta = paSeguimientoEliminarService.eliminarPaActUbiSegCond(idSegCond);
        } catch (SpddExceptions | JsonProcessingException e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    /**
     * Metodo que permite obtener Etario Grupo Por Id Ubi Etario
     *
     * @param idUbiEtario id ubi etario
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_ETARIO_GRUPO_POR_ID_GRUPO_ETARIO)
    public GenericoDTO obtenerEtarioGrupoPorIdUbiEtario(@PathVariable("idUbiEtario") Long idUbiEtario) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.obtenerEtarioGrupoPorIdUbiEtario(idUbiEtario);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_CONSOLIDADOS)
    @Override
    public GenericoDTO sumaCompromisosingresadosNivelUbicacionDeActivDelProy(
            @PathVariable("idPaUbicaciones") String idPaUbicaciones,
            @PathVariable("actividadSeleccionada") String actividadSeleccionada,
            @PathVariable("idProyInversion") Long idProyInversion,
            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.sumaCompromisosingresadosNivelUbicacionDeActivDelProy(idPaUbicaciones, actividadSeleccionada, idProyInversion, idPlanValidacionAnterior);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_ARGUMENTO_LS)
    @Override
    public GenericoDTO obtenerArgumentoListaSimplePorFiltro(@PathVariable("filtro") String filtro) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            ArgumentoListaSimpleDTO argumentoListaSimpleDTO = new ArgumentoListaSimpleDTO();
            argumentoListaSimpleDTO.setIdListaSimple(Long.valueOf(filtro));
            argumentoListaSimpleDTO.setPagina(0);
            argumentoListaSimpleDTO.setTamanioPagina(Integer.MAX_VALUE);
            respuesta = argumentoListaSimpleConsultar.obtenerPorFiltro(argumentoListaSimpleDTO);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_PA_ACT_UBI_SEG_MAG_POR_ID_Y_PLANIFICACION)
    @Override
    public PaActUbiSegMagDTO consultarPaActUbiSegMagPorIdPaUbicacionYPlanificacion(@PathVariable("id") Long idUbiSeg, @PathVariable("idPlanificacion") Long idPlanificacion) {
        PaActUbiSegMagDTO respuesta = new PaActUbiSegMagDTO();
        try {
            respuesta.setIdPaUbicacion(idUbiSeg);
            respuesta.setIdPlanificacion(idPlanificacion);
            respuesta = paSeguimientoRegistrarService.consultarPaActUbiSegMagPorIdPaUbicacionYPlanificacion(respuesta);

        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_ACTUALIZAR_ESTADO_PA_ACTIVIDAD_ASOCIADA)
    @Override
    public GenericoDTO actualizarEstadoActividadAsociada(@PathVariable("idEstado") Long idEstado, @PathVariable("idPaActividad") Long idPaActividad) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            paSeguimientoConsultarService.actualizarEstadoActividadAsociada(idEstado, idPaActividad);

        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_ELIMINAR_SEGUIMIENTO_MAGNITUDES_RECURSOS_POR_UBICACION_Y_PLANIFICACION)
    @Override
    public GenericoDTO eliminarSeguimientoMagnitudesPorUbicacionYPlanificacion(
            @PathVariable("idUbicacion") Long idUbicacion, @PathVariable("idPlanificacion") Long idPlanificacion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            paSeguimientoConsultarService.eliminarSeguimientoMagnitudesPorUbicacionYPlanificacion(idUbicacion, idPlanificacion);
        } catch (SpddExceptions | JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
            return respuesta;
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_SEGUIMIENTO_MAGNITUDES_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_ELIMINAR_SEGUIMIENTO_POBLACION_POR_UBICACION_Y_PLANIFICACION)
    @Override
    public GenericoDTO eliminarSeguimientoPoblacionPorUbicacionYPlanificacion(
            @PathVariable("idUbicacion") Long idUbicacion, @PathVariable("idPlanificacion") Long idPlanificacion,
            @PathVariable("idUbiEtario") Long idUbiEtario) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.eliminarSeguimientoPoblacionPorUbicacionYPlanificacion(idUbicacion, idPlanificacion, idUbiEtario);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PASeguimientoController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping("/paseguimiento/solicitarValidacionSeguimiento")
    @Override
    public GenericoDTO solictarValidarSeguimiento(@RequestBody PaInconsistenciaDTO peticion) {
        GenericoDTO respuesta = null;
        try {
            respuesta = paSeguimientoRegistrarService.solicitarValidacionSeguimiento(peticion);

        } catch (SpddExceptions | SQLException | JsonProcessingException e) {
            e.printStackTrace();
            respuesta = new GenericoDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_CONSULTAR_PENDIENTES_VALIDACION)
    @Override
    public GenericoDTO consultarPlanValidacionRequireValidar(@RequestBody PaInconsistenciaDTO peticion) {
        GenericoDTO respuesta = null;
        try {
            respuesta = paSeguimientoConsultarService.consultarPlanValidacionRequireValidar(peticion);

        } catch (SpddExceptions e) {
            e.printStackTrace();
            respuesta = new GenericoDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_VALIDAR_SEGUIMIENTO)
    @Override
    public GenericoDTO validarSeguimientoPSDP(@RequestBody PaInconsistenciaDTO peticion) {
        GenericoDTO respuesta = null;
        try {
            respuesta = paSeguimientoRegistrarService.validarSeguimientoPSDP(peticion);

        } catch (SpddExceptions | JsonProcessingException e) {
            e.printStackTrace();
            respuesta = new GenericoDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    // ------------------ INICIO - Seguimiento - Cronograma
    // ----------------------------//

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_PONDERACION_TAREAS_POR_PROYECTO_INVERSION)
    @Override
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimiento(
            @PathVariable("idProyInversion") Long idProyInversion, @PathVariable("vigencia") Long vigencia) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService
                    .obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimiento(idProyInversion, vigencia);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TAREAS_DESAGREGAR)
    @Override
    public GenericoDTO obtenerPonderacionDeTareasDesagregar(@PathVariable("idProyInversion") Long idProyInversion,
                                                            @PathVariable("vigencia") Long vigencia, @PathVariable("idTipoTarea") Long idTipoTarea,
                                                            @PathVariable("idLsEstadoTarea") Long idLsEstadoTarea,
                                                            @PathVariable("idPlanValidacionAnterior") Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paSeguimientoConsultarService.obtenerPonderacionDeTareasDesagregar(idProyInversion, vigencia,
                    idTipoTarea, idLsEstadoTarea, idPlanValidacionAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;

    }

    // ------------------ INICIO - Seguimiento - Ubicación
    // ----------------------------//
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_GRUPO_ETARIO_POR_UBICACION)
    @Override
    public GenericoDTO obtenerGrupoEtarioPorIdUbicacion(@RequestBody PaActUbiEtarioDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paSeguimientoConsultarService.obtenerGrupoEtarioPorIdUbicacion(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }


}
