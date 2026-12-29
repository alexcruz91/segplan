package co.gov.sdp.spdd.core.controller.administracion.lista.compuesta;

import java.util.Map;

import javax.transaction.RollbackException;

import org.hibernate.exception.GenericJDBCException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpPreguntasViabilidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.nhspdd.common.validador.NHSPDDCamposValidar;
import co.gov.sdp.nhspdd.common.validador.NHSPDDReglasValidacion;
import co.gov.sdp.nhspdd.common.validador.NHSPDDResultadoValidacion;
import co.gov.sdp.spdd.controller.handler.RequestHandlerController;
import co.gov.sdp.spdd.core.icontroller.administracion.lista.compuesta.IBpPreguntasViabilidadController;
import co.gov.sdp.spdd.core.ip.controller.ipformulacion.IPFormulacionController;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IBpPreguntasViabilidadConsultar;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IBpPreguntasViabilidadModificar;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IBpPreguntasViabilidadRegistrar;

/**
 * Controlador que contiene los metodos para administrar las preguntas de viabilidad
 *
 * @author Nicolas Zuluaga
 * @version 1.0 28/10/2020
 */

@RestController
public class BpPreguntasViabilidadController implements IBpPreguntasViabilidadController {

    @Autowired
    IBpPreguntasViabilidadConsultar bpPreguntasViabilidadConsultar;

    @Autowired
    IBpPreguntasViabilidadRegistrar bpPreguntasViabilidadRegistrar;

    @Autowired
    IBpPreguntasViabilidadModificar bpPreguntasViabilidaModificar;

    @Autowired
    SPDDLogger spddLogger;


    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_POST_OBTENER_PREGUNTAS_VIABILIDAD_TODOS)
    public GenericoDTO consultarBpPreguntasViabilidadPorFiltro(@RequestBody BpPreguntasViabilidadDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bpPreguntasViabilidadConsultar.consultarBpPreguntasViabilidadPorFiltro(peticion);
        } catch (Exception e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoAdministracionController.class);
        }
        return respuesta;
    }


    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_POST_REGISTRAR_PREGUNTAS_VIABILIDAD)
    @Override
    public BpPreguntasViabilidadDTO registrarBpPreguntasViabilidadDTO(@RequestBody BpPreguntasViabilidadDTO peticion) {
        BpPreguntasViabilidadDTO respuesta = new BpPreguntasViabilidadDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.agregarPreguntasViabilidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPreguntasViabilidad(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bpPreguntasViabilidadRegistrar.registrarBpPreguntasViabilidadDTO(peticion);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                        PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));

                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(respuesta.getMsgRespuesta(), respuesta.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_ERROR, IPFormulacionController.class);
            }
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

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_POST_MODIFICAR_PREGUNTAS_VIABILIDAD)
    @Override
    public BpPreguntasViabilidadDTO modificarBpPreguntasViabilidadDTO(@RequestBody BpPreguntasViabilidadDTO peticion) {
        BpPreguntasViabilidadDTO respuesta = new BpPreguntasViabilidadDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPreguntasViabilidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPreguntasViabilidad(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bpPreguntasViabilidaModificar.modificarBpPreguntasViabilidadDTO(peticion);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                        PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));

                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(respuesta.getMsgRespuesta(), respuesta.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_ERROR, IPFormulacionController.class);
            }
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

    /**
     * Metodo para controlar los errores de la base de datos
     *
     * @param ex objeto de tipo GenericJDBCException que contiene la excepcion
     * @return una respueta que contiene un mensaje de error por parte del usuario
     */
    @ExceptionHandler(GenericJDBCException.class)
    public RespuestaDTO errorBaseDeDatos(GenericJDBCException ex) {
        RespuestaDTO respuesta = new RespuestaDTO();
        respuesta.setCodigoRespuesta(500);
        spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_ERROR, RequestHandlerController.class);
        respuesta.setMsgRespuesta("Existen campos que excedieron la longitud permitida en base de datos");
        return respuesta;

    }

    /**
     * Metodo para editar los errores de la base de datos
     *
     * @param ex objeto de tipo GenericJDBCException que contiene la excepcion
     * @return una respueta que contiene un mensaje de error por parte del usuario
     */
    @ExceptionHandler(RollbackException.class)
    public RespuestaDTO errorBaseDeDatosEditar(RollbackException ex) {
        RespuestaDTO respuesta = new RespuestaDTO();
        respuesta.setCodigoRespuesta(500);

        spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_ERROR, RequestHandlerController.class);
        respuesta.setMsgRespuesta("Existen campos que excedieron la longitud permitida en base de datos");
        return respuesta;
    }

}
