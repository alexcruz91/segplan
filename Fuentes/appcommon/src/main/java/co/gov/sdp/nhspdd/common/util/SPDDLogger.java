/**
 *
 */
package co.gov.sdp.nhspdd.common.util;

import java.io.Serializable;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

/**
 * Clase que contiene los metodos para el logueo en el modulo de plan de desarrollo
 *
 * @author Enrique Diaz
 * @version 1.0 02/07/2021
 */

@Component
public class SPDDLogger implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Metodo constructor que permite la inicializacion de un SPDDLogger sin ningun parametro.
     */
    public SPDDLogger() {
        super();
    }

    /**
     * Metodo que sirve para enviar un mensaje de logueo
     *
     * @param mensaje     String que contiene el mensaje
     * @param severidad   String que contiene la severidad
     * @param nombreClase nombre de la clase
     */
    public void mensajeLogger(Object mensaje, String severidad, Class<?> nombreClase) {
        Logger logger = LogManager.getLogger(nombreClase);

        switch (severidad) {
            case NHSPDDConstantes.SEVERIDAD_ERROR:
                logger.error(mensaje);
                break;
            case NHSPDDConstantes.SEVERIDAD_FATAL:
                logger.fatal(mensaje);
                break;
            case NHSPDDConstantes.SEVERIDAD_INFO:
                logger.info(mensaje);
                break;
            case NHSPDDConstantes.SEVERIDAD_TRACE:
                logger.trace(mensaje);
                break;
            case NHSPDDConstantes.SEVERIDAD_WARN:
                logger.warn(mensaje);
                break;
            default:
                logger.debug(mensaje);
                break;
        }
    }
}
