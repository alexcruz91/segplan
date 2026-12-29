package co.gov.sdp.spdd.core.pa.controller.papoai;

import java.text.ParseException;
import java.util.List;
import java.util.Map;

import co.gov.sdp.nhspdd.common.dto.pa.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.CampoValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.nhspdd.common.validador.NHSPDDCamposValidar;
import co.gov.sdp.nhspdd.common.validador.NHSPDDReglasValidacion;
import co.gov.sdp.nhspdd.common.validador.NHSPDDResultadoValidacion;
import co.gov.sdp.spdd.core.ip.controller.ipformulacion.IPFormulacionController;
import co.gov.sdp.spdd.core.pa.icontroller.papoai.IPOAIController;
import co.gov.sdp.spdd.core.pa.iservice.papoai.IPaPOAIConsultarService;
import co.gov.sdp.spdd.core.pa.iservice.papoai.IPaPOAIEliminarService;
import co.gov.sdp.spdd.core.pa.iservice.papoai.IPaPOAIModificarService;
import co.gov.sdp.spdd.core.pa.iservice.papoai.IPaPOAIRegistrarService;

/**
 * Clase que contiene los metodos y servicios para POA
 * @author Nicolas Zuluaga
 * @version 1.0 17/02/2021
 */
@RestController
public class POAIController implements IPOAIController {

    /**
     * Inyeccion del Service de consulta
     */
    @Autowired
    IPaPOAIConsultarService paPOAIConsultarService;

    /**
     * Inyección del service de eliminación
     */
    @Autowired
    IPaPOAIEliminarService paPOAIEliminarService;

    /**
     * Inyección del service de registro
     */
    @Autowired
    IPaPOAIRegistrarService paPOAIRegistrarService;

    /**
     * Inyección del service de modificación
     */
    @Autowired
    IPaPOAIModificarService paPOAIModificarService;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_TODOS_PA_AFS_POAI_POR_ID_PDD_Y_VIGENCIA)
    @Override
    public GenericoDTO obtenerTodosPaAfsPOAIPorIdPddYVigencia(@RequestBody PaAfsPOAIDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paPOAIConsultarService.obtenerTodosPaAfsPOAIPorIdPddYVigencia(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_PA_AFS_POAI_GLOBAL_POR_ID_PAPOAI_Y_CODIGO_ENTIDAD)
    @Override
    public PaAfsPOAIGlobalDTO obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(
            @RequestBody PaAfsPOAIGlobalDTO peticion) {
        PaAfsPOAIGlobalDTO respuesta = new PaAfsPOAIGlobalDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarObtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paPOAIConsultarService.obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, POAIController.class,
                        respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_TODOS_PA_POAI_PROYECTO_POR_ID_PROY_INVERSION)
    @Override
    public GenericoDTO obtenerTodosPaPOAIProyectoPorIdProyInversion(@PathVariable("id") Long idProyInversion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paPOAIConsultarService.obtenerTodosPaPOAIProyectoPorIdProyInversion(idProyInversion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_ACTIVIDADES_PA_POAI_POR_ID_PROY_INVERSION_Y_ANIO)
    @Override
    public GenericoDTO obtenerActividadesPaPOAIPorIdProyInversionYAnio(@RequestBody PaActividadAsociadaDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.obtenerActividadesPaPOAIPorIdProyInversionYAnio();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarObtenerActividadesPaPOAIPorIdProyInversionYAnio(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido())
                respuesta = paPOAIConsultarService.obtenerActividadesPaPOAIPorIdProyInversionYAnio(peticion);
            else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, POAIController.class,
                        respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_VALOR_DISTRIBUIDO_POAI_POR_ID_PROY_INVERSION_Y_VIGENCIA)
    @Override
    public BpProyectoInversionDTO obtenerValorDistribuidoPOAIPorIdProyInversionYVigencia(
            @RequestBody BpProyectoInversionDTO peticion) {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {
            respuesta = paPOAIConsultarService.obtenerValorDistribuidoPOAIPorIdProyInversionYVigencia(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_VALOR_DISTRIBUIDO_POAI_POR_ID_PDD_Y_CODIGO_ENTIDAD)
    @Override
    public BpProyectoInversionDTO obtenerValorDistribuidoPOAIPorIdPddYCodigoEntidad(
            @RequestBody BpProyectoInversionDTO peticion) {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.obtenerValorDistribuidoPOAIPorIdPddYCodigoEntidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarObtenerValorDistribuidoPOAIPorIdPddYCodigoEntidad(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido())
                respuesta = paPOAIConsultarService.obtenerValorDistribuidoPOAIPorIdPddYCodigoEntidad(peticion);
            else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, POAIController.class,
                        respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_UBICACION_INVERSION_MPD_PA_POAI_POR_ID_ACTIVIDAD_Y_ANIO)
    @Override
    public GenericoDTO obtenerUbicacionInversionMPDPaPOAIPorIdPaActividadYAnio(
            @RequestBody PaActividadAsociadaDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar
                .obtenerUbicacionInversionMPDPaPOAIPorIdPaActividadYAnio();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarObtenerUbicacionInversionMPDPaPOAIPorIdPaActividadYAnio(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido())
                respuesta = paPOAIConsultarService.obtenerUbicacionInversionMPDPaPOAIPorIdPaActividadYAnio(peticion);
            else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAAFSPOAI_OBTENER_PA_AFS_POAI)
    @Override
    public GenericoDTO consultarTodosPaAfsPOAIfiltrado(@RequestBody PaAfsPOAIDTO paAfsPOAIDTO) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paPOAIConsultarService.consultarTodosPaAfsPOAIfiltrado(paAfsPOAIDTO);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_REGISTRAR_PA_AFS_POAI)
    @Override
    public PaAfsPOAIDTO registrarPaAfsPOAI(@RequestBody PaAfsPOAIDTO peticion) {
        PaAfsPOAIDTO respuesta = new PaAfsPOAIDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPaAfsPOAI();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPaAfsPOAI(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paPOAIRegistrarService.registrarPaAfsPOAI(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, POAIController.class,
                        respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, POAIController.class,
                    respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXCEPCION, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_COPIAR_VERSION_POAI)
    @Override
    public RespuestaDTO copiarVersionPOAI(@RequestBody BpProyectoInversionDTO peticion) {
        RespuestaDTO respuesta = new RespuestaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.copiarVersionPOAI();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarCopiarVersionPOAI(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paPOAIRegistrarService.copiarVersionPOAI(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, POAIController.class,
                        respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_ID_PA_POAI_PROYECTO)
    @Override
    public GenericoDTO obteneridPaPOAIProyecto(@RequestBody PaPOAIProyectoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.obteneridPaPOAIProyecto();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarObteneridPaPOAIProyecto(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paPOAIRegistrarService.obteneridPaPOAIProyecto(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, POAIController.class,
                        respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_TODOS_PA_AFS_POAI_GLOGAL)
    @Override
    public GenericoDTO obtenerTodosPaAfsPOAIGlobal() throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paPOAIConsultarService.obtenerTodosPaAfsPOAIGlobal();
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_VALIDAR_POAI)
    @Override
    public RespuestaDTO validarPOAI(@RequestBody BpProyectoInversionDTO peticion) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = paPOAIConsultarService.validarPOAI(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, POAIController.class,
                    respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_REGISTRAR_PA_AFS_POAI_GLOBAL)
    @Override
    public PaAfsPOAIGlobalDTO registrarPaAfsPOAIGlobal(@RequestBody PaAfsPOAIGlobalDTO peticion) {
        PaAfsPOAIGlobalDTO respuesta = new PaAfsPOAIGlobalDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPaAfsPOAIGlobal();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPaAfsPOAIGlobal(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paPOAIRegistrarService.registrarPaAfsPOAIGlobal(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, POAIController.class,
                        respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, POAIController.class,
                    respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXCEPCION, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_VIGENCIA_POAI)
    @Override
    public PaAfsPlanificacionDTO obtenerVigenciaPOAI(@RequestBody PaAfsPlanificacionDTO peticion) {

        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        try {
            respuesta = paPOAIConsultarService.obtenerVigenciaPOAI(peticion);
        } catch (SpddExceptions | ParseException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_CAMBIAR_ESTADO_POAI_PROYECTO)
    @Override
    public PaPOAIProyectoDTO cambiarEstadoPaPOAIProyecto(@RequestBody PaPOAIProyectoDTO peticion) {
        PaPOAIProyectoDTO respuesta = new PaPOAIProyectoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.obtenercambiarEstadoPaPOAIProyecto();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarCambiarEstadoPaPOAIProyecto(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paPOAIRegistrarService.cambiarEstadoPaPOAIProyecto(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, POAIController.class,
                        respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAAFSPOAI_ELIMINAR_CUOTA_GLOBAL)
    @Override
    public PaAfsPOAIDTO eliminarPaAfsPOAIDTOCuotaGlobal(@PathVariable("id") Long idPaPOAI) {

        PaAfsPOAIDTO respuesta = new PaAfsPOAIDTO();
        try {
            respuesta = paPOAIEliminarService.eliminarPaAfsPOAIDTOCuotaGlobal(idPaPOAI);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, POAIController.class,
                    respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_MODIFICAR_PA_AFS_POAI_GLOBAL)
    @Override
    public PaAfsPOAIGlobalDTO modificarPaAfsPOAIGlobal(@RequestBody PaAfsPOAIGlobalDTO peticion) throws SpddExceptions {
        PaAfsPOAIGlobalDTO respuesta = new PaAfsPOAIGlobalDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPaAfsPOAIGlobal();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPaAfsPOAIGlobal(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paPOAIModificarService.modificarPaAfsPOAIGlobal(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, POAIController.class,
                        respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXCEPCION, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, POAIController.class,
                    respuesta.getLenguaje());
        }

        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAAFSPOAI_GLOBAL_ELIMINAR)
    @Override
    public PaAfsPOAIGlobalDTO eliminarPaAfsPOAIGlobal(@PathVariable("id") Long idPOAIGlobal) throws SpddExceptions {
        PaAfsPOAIGlobalDTO respuesta = new PaAfsPOAIGlobalDTO();
        try {
            respuesta = paPOAIEliminarService.eliminarPaAfsPOAIGlobalPorId(idPOAIGlobal);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, POAIController.class,
                    respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_VIGENCIA_POR_PROCESO_Y_ROL)
    @Override
    public PaAfsPlanificacionDTO obtenerVigenciaPaAfsPlanificacionPorProcesoYRol(
            @RequestBody PaAfsPlanificacionDTO peticion) {

        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        try {
            respuesta = paPOAIConsultarService.obtenerVigenciaPaAfsPlanificacionPorProcesoYRol(peticion);
        } catch (SpddExceptions | ParseException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_TODOS_PAPOAIINCONSISTENCIAS_FILTRADO)
    @Override
    public GenericoDTO consultarTodosPaPOAIInconsistenciaPorFiltro(@RequestBody PaPOAIInconsistenciaDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paPOAIConsultarService.consultarTodosPaPOAIInconsistenciaPorFiltro(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_PROYECTOS_DESACTUALIZADOS_FICHA_EBI)
    @Override
    public GenericoDTO proyectosDesactualizadosFichaEbiPoai(@RequestBody PaProyInvAsociadoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paPOAIConsultarService.consultarProyectosDesactualizadosFichaEbiPoai(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_TODOS_PAPOAIINCONSISTENCIAS_FILTRADO_OPCION_TODOS_PROYECTOS)
    @Override
    public GenericoDTO consultarTodosPaPOAIInconsistenciaPorFiltroOpcionTodosProyectos(
            @RequestBody PaPOAIInconsistenciaDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paPOAIConsultarService
                    .consultarTodosPaPOAIInconsistenciaPorFiltroOpcionTodosProyectos(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_VIGENCIA_POR_PROCESO)
    @Override
    public PaAfsPlanificacionDTO obtenerVigenciaPaAfsPlanificacionPorProceso(
            @RequestBody PaAfsPlanificacionDTO peticion) {
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        try {
            respuesta = paPOAIConsultarService.obtenerVigenciaPaAfsPlanificacionPorProceso(peticion);
        } catch (SpddExceptions | ParseException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_OBTENER_ENTIDADES_CUOTA_POAI_POR_ID_PDD)
    @Override
    public GenericoDTO obtenerEntidadesCuotaPoaiPorPDD(@PathVariable("id") Long idPlanDesarrollo) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paPOAIConsultarService.obtenerEntidadesCuotaPoaiPorPDD(idPlanDesarrollo);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPOAI_GENERAR_INCONSISTENCIAS)
    @Override
    public RespuestaDTO inconsistenciasPOAI(@RequestBody PaPOAIInconsistenciaDTO peticion) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = paPOAIConsultarService.inconsistenciasPOAI(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

}
