package co.gov.sdp.spdd.controller.handler;

import org.hibernate.exception.GenericJDBCException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;

/**
 * Clase que sirve como controlador de peticiones
 *
 * @author Nicolas Zuluaga
 * @version 1.0 25/11/2020
 */

@ControllerAdvice
public class RequestHandlerController {

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Metodo que sirve para controlar errores de la base de datos
     *
     * @param ex parametro necesario para controlar el error
     * @return un codigo de respuesta que contiene el error o puede retornar un string con un mensaje al usuario
     */
    @ResponseBody
    @ExceptionHandler(GenericJDBCException.class)
    public RespuestaDTO errorBaseDeDatos(GenericJDBCException ex) {
        RespuestaDTO respuesta = new RespuestaDTO();
        respuesta.setCodigoRespuesta(500);
        spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_ERROR, RequestHandlerController.class);
        respuesta.setMsgRespuesta("Compruebe que este ingresando los campos correctamente");
        return respuesta;

    }

}
