package co.gov.sdp.spdd.core.pa.controller.afsplanificaalerta;

import co.gov.sdp.nhspdd.common.dto.CampoValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.nhspdd.common.validador.NHSPDDCamposValidar;
import co.gov.sdp.nhspdd.common.validador.NHSPDDReglasValidacion;
import co.gov.sdp.nhspdd.common.validador.NHSPDDResultadoValidacion;
import co.gov.sdp.spdd.core.pa.controller.paprogramacion.PAProgramacionController;
import co.gov.sdp.spdd.core.pa.icontroller.afsplanificaalerta.IAFSPlanificaAlertaController;
import co.gov.sdp.spdd.core.pa.iservice.afsplanificaalerta.IAFSPlanificaAlertaConsultarService;
import co.gov.sdp.spdd.core.pa.iservice.afsplanificaalerta.IAFSPlanificaAlertaModificarService;
import co.gov.sdp.spdd.core.pa.iservice.afsplanificaalerta.IAFSPlanificaAlertaRegistrarService;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Clase que contiene los metodos y servicios para la planificacion de alertas
 *
 * @author Nicolas Palacios Rios
 * @version 1.0 09/11/2020
 */

@RestController
public class AFSPlanificaAlertaController implements IAFSPlanificaAlertaController {

    @Autowired
    IAFSPlanificaAlertaConsultarService iAFSPlanificaAlertaConsultarService;

    @Autowired
    IAFSPlanificaAlertaRegistrarService iAFSPlanificaAlertaRegistrarService;

    @Autowired
    IAFSPlanificaAlertaModificarService iAFSPlanificaAlertaModificarService;


    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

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


    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_AFSPLANIFICAALERTA_OBTENER_PLAN_APERTURA_POR_PLANIFICACION)
    @Override
    public GenericoDTO obtenerPlanAperturaPorPlanificacion(@PathVariable("idPlanificacion") Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = iAFSPlanificaAlertaConsultarService.obtenerPlanAperturaPorPlanificacion(idPlanificacion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_AFSPLANIFICAALERTA_GUARDAR_PLAN_APERTURA)
    @Override
    public PaAfsPlanAperturaDTO guardarPlanApertura(@RequestBody PaAfsPlanAperturaDTO peticion) throws SpddExceptions {
        PaAfsPlanAperturaDTO respuesta = new PaAfsPlanAperturaDTO();
        try {
            respuesta = iAFSPlanificaAlertaRegistrarService.guardarPlanApertura(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }


    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_OBTENER_PA_AFS_PLANIFICACION_CON_PDD_VIGENTE)
    @Override
    public GenericoDTO consultarTodosPaAfsPlanificacionfiltrardo(@RequestBody PaAfsPlanificacionDTO paAfsPlanificacionDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = iAFSPlanificaAlertaConsultarService
                    .consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @Override
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_OBTENER_TODOS_PA_AFS_PLAN_VALIDACION)
    public GenericoDTO consultarTodosPlanValidacion() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = iAFSPlanificaAlertaConsultarService.consultarTodosPaAfsPlanValidacion();
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @Override
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_OBTENER_TODOS_PA_AFS_PLAN_VALIDACION_POR_PLANIFICACION)
    public GenericoDTO consultarTodosPlanValidacionPorPlanificacion(@PathVariable("idPlanificacion") Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = iAFSPlanificaAlertaConsultarService.consultarTodosPlanValidacionPorPlanificacion(idPlanificacion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_MODIFICAR_ESTADO_PA_AFS_PLAN_VALIDACION)
    public PaAfsPlanValidacionDTO modificarEstadoPaAfsPlanValidacion(@RequestBody PaAfsPlanValidacionDTO peticion)
            throws SpddExceptions {
        PaAfsPlanValidacionDTO respuesta = new PaAfsPlanValidacionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPaAfsPlanValidacion();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarPaAfsPlanValidacion(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = iAFSPlanificaAlertaModificarService.modificarEstadoPaAfsPlanValidacion(peticion);
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXCEPCION, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_AGREGAR_ENTIDAD_PA_AFS_PLAN_VALIDACION)
    public PaAfsPlanValidacionDTO agregarEntidadPaAfsPlanValidacion(@RequestBody PaAfsPlanValidacionDTO peticion)
            throws SpddExceptions {
        PaAfsPlanValidacionDTO respuesta = new PaAfsPlanValidacionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.guardarPaAfsPlanValidacion();
        NHSPDDResultadoValidacion resultadoValidacion =
                NHSPDDReglasValidacion.validarGuardarPaAfsPLanValidacion(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = iAFSPlanificaAlertaRegistrarService.guardarEntidadPaAfsPlanValidacion(peticion);
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXCEPCION, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_REGISTRAR_PA_AFS_PLANIFICACION)
    @Override
    public PaAfsPlanificacionDTO registrarPaAfsPlanificacion(@RequestBody PaAfsPlanificacionDTO peticion) throws SpddExceptions {
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPaAfsPlanificacion();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPaAfsPlanificacion(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = iAFSPlanificaAlertaRegistrarService.registrarPaAfsPlanificacion(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        AFSPlanificaAlertaController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_ACTUALIZAR_PA_AFS_PLANIFICACION)
    @Override
    public PaAfsPlanificacionDTO actualizarPaAfsPlanificacion(@RequestBody PaAfsPlanificacionDTO peticion) throws SpddExceptions {
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPaAfsPlanificacion();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPaAfsPlanificacion(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = iAFSPlanificaAlertaRegistrarService.actualizarPaAfsPlanificacion(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        AFSPlanificaAlertaController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANVALIDACION_OBTENER_PA_AFS_PLAN_VALIDACION_POR_COD_ENTIDAD_Y_ID_PLANIFICACION)
    @Override
    public PaAfsPlanValidacionDTO obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(@PathVariable("idPlanificacion") Long idPlanificacion,
                                                                                         @PathVariable("codigoEntidad") String codigoEntidad) throws SpddExceptions {

        PaAfsPlanValidacionDTO respuesta = new PaAfsPlanValidacionDTO();

        try {
            respuesta = iAFSPlanificaAlertaConsultarService.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(codigoEntidad, idPlanificacion);
        } catch (SpddExceptions e) {

            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_OBTENER_PA_AFS_PLANIFICACION_ORDEN_CONSECUTIVO_DESC)
    @Override
    public GenericoDTO obtenerTodasLasPlanificacionesOrdenadasConsecutivoDesc() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = iAFSPlanificaAlertaConsultarService.obtenerTodasLasPlanificacionesOrdenadasConsecutivoDesc();
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_VALIDACION_SELECT_TIPO_PROCESO)
    @Override
    public GenericoDTO validacionSelectTipoProcesoPlanificacion(@PathVariable("idPdd") Long idPlanDesarrollo, @PathVariable("idLsTipoPlan") Long idLsTipoPlan)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = iAFSPlanificaAlertaConsultarService.validacionSelectTipoProcesoPlanificacion(idPlanDesarrollo, idLsTipoPlan);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_OBTENER_ULTIMA_PLANIFICACION_FILTROS)
    @Override
    public PaAfsPlanificacionDTO obtenerUltimaPlanificacionPorFiltros(@RequestBody PaAfsPlanificacionDTO parametros) throws SpddExceptions {
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        try {
            respuesta = iAFSPlanificaAlertaRegistrarService.obtenerUltimaPlanificacionPorFiltros(parametros);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }
}
