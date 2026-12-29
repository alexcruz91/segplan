package co.gov.sdp.spdd.core.bp.controller.bpiniciativa;

import java.text.ParseException;
import java.util.List;
import java.util.Map;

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
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.nhspdd.common.validador.NHSPDDCamposValidar;
import co.gov.sdp.nhspdd.common.validador.NHSPDDReglasValidacion;
import co.gov.sdp.nhspdd.common.validador.NHSPDDResultadoValidacion;
import co.gov.sdp.spdd.core.bp.icontroller.bpiniciativa.IBPIniciativaController;
import co.gov.sdp.spdd.core.bp.iservice.bpiniciativa.IBPIniciativaConsultarService;
import co.gov.sdp.spdd.core.bp.iservice.bpiniciativa.IBPIniciativaEliminarService;
import co.gov.sdp.spdd.core.bp.iservice.bpiniciativa.IBPIniciativaRegistrarService;
import co.gov.sdp.spdd.core.bp.iservice.bpiniciativa.IBpIniciativaModificarService;
import co.gov.sdp.spdd.core.ip.controller.ipformulacion.IPFormulacionController;

/**
 * Clase que contiene el controlador de la iniciativa
 *
 * @author Freddy Sabogal
 * @version 1.0 26/07/2022
 */
@RestController
public class BPIniciativaController implements IBPIniciativaController {

    /**
     * Inyeccion del Service de consulta
     */
    @Autowired
    IBPIniciativaConsultarService consultar;

    /**
     * Inyeccion del Service de eliminacion
     */
    @Autowired
    IBPIniciativaEliminarService eliminar;

    /**
     * Inyeccion del Service de registro
     */
    @Autowired
    IBPIniciativaRegistrarService registrar;

    /**
     * Inyeccion del Service de modificacion
     */
    @Autowired
    IBpIniciativaModificarService modificar;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_INCIATIVA_CIUDADANA_OBTENER_TODOS)
    @Override
    public GenericoDTO consultarTodasLasIniCiudadana(@RequestBody BpIniciativaCiudadanaDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.obtenerTodasLaIniciativasCiudadanas(peticion);
        } catch (SpddExceptions | ParseException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, BPIniciativaController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_INICIATIVA_CIUDADANA_REGISTRAR)
    @Override
    public BpIniciativaCiudadanaDTO guardarIniciativaCiudadana(@RequestBody BpIniciativaCiudadanaDTO peticion) {
        BpIniciativaCiudadanaDTO respuesta = new BpIniciativaCiudadanaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarIniciativaCiudadana();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarIniciativaCiudadana(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = registrar.guardarIniciativaCiudadana(peticion);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                        PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));

                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(respuesta.getMsgRespuesta(), respuesta.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_ERROR, IPFormulacionController.class);
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));

            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class);
        }
        return respuesta;

    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_INICIATIVA_CIUDADANA_MODIFICAR)
    @Override
    public BpIniciativaCiudadanaDTO modificarIniciativaCiudadana(@RequestBody BpIniciativaCiudadanaDTO peticion) {
        BpIniciativaCiudadanaDTO respuesta = new BpIniciativaCiudadanaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarIniciativaCiudadana();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarIniciativaCiudadana(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = modificar.modificarIniciativaCiudadana(peticion);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                        PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));
                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(respuesta.getMsgRespuesta(), respuesta.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_ERROR, IPFormulacionController.class);
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));

            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_INICIAITIVA_CIUDADANA_OBTENER_POR_ID)
    @Override
    public BpIniciativaCiudadanaDTO consultaDetalladaIniciativaCiudadana(@PathVariable("id") Long idIniciativa) {
        BpIniciativaCiudadanaDTO respuesta = new BpIniciativaCiudadanaDTO();
        try {
            respuesta = consultar.consultaDetallaIniciativaCiudadana(idIniciativa);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));

            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class);
        }

        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_INICIATIVA_CIUDADANA_ELIMINAR)
    @Override
    public BpIniciativaCiudadanaDTO eliminarIniciativaCiudadana(@PathVariable("id") Long idIniciativa) {
        BpIniciativaCiudadanaDTO respuesta = new BpIniciativaCiudadanaDTO();
        try {
            respuesta = eliminar.eliminarIniciativaCiudadana(idIniciativa);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));

            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class);
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_INICIAITIVA_CIUDADANA_OBTENER_TODOS_BP_PROY_INV_INICIATIVA_POR_ID_INICIATIVA)
    @Override
    public GenericoDTO consultarTodosBpProyInvIniciativaPorIdIniciativa(@PathVariable("id") Long idIniciativa) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.consultarTodosBpProyInvIniciativaPorIdIniciativa(idIniciativa);
        } catch (SpddExceptions e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, BPIniciativaController.class);
        }
        return respuesta;
    }

    /**
     * Metodo que contiene el mensaje de respuesta
     *
     * @param respuesta             objeto de tipo RespuestaDTO que contiene el mensaje de respuesta
     * @param codigoRespuesta       Integer que contiene el codigo de respuesta
     * @param msgRespuesta          String que contiene el mensaje de respuesta
     * @param paqueteMensaje        objeto de tipo PaqueteMensajeEnum que contiene el paquete de mensajes
     * @param lenguaje              String que contiene el lenguaje del idioma
     * @param getMsgCampoValidacion List que conteiene los campos de validacion
     */
    private void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta,
                                  PaqueteMensajeEnum paqueteMensaje, String lenguaje, List<CampoValidacionDTO> getMsgCampoValidacion) {
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, paqueteMensaje, lenguaje));

        respuesta.setLstCampoValidacion(getMsgCampoValidacion);
    }

    /**
     * Metodo que contiene el mensaje de logueo
     *
     * @param msgLogger      String que contiene el mensaje de logueo
     * @param severidadLoger String que contiene la severidad del logueo
     * @param nombreClase    Class que contiene la clase
     * @param lenguaje       String que contiene el lenguaje del idioma
     */
    private void mensajeLogger(String msgLogger, String severidadLoger, Class<?> nombreClase, String lenguaje) {
        spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(msgLogger, lenguaje), severidadLoger, nombreClase);
    }

}
