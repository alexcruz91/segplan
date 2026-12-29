/**
 *
 */
package co.gov.sdp.nhspdd.common.exception;

/**
 * Clase que contiene los metodos para SpddExceptions
 *
 * @author Sumset
 * @version 1.0 07/02/2020
 */
public class SpddExceptions extends Exception {

    public static final long serialVersionUID = 1L;

    /**
     * Metodo constructor que permite la inicializacion de un SpddExceptions sin ningun parametro.
     */
    public SpddExceptions() {
        super();
    }

    /**
     * @param mensaje String que contiene informacion del mensaje
     */
    public SpddExceptions(String mensaje) {
        super(mensaje);
    }

    /**
     * @param causa Throwable que contiene informacion de la causa
     */
    public SpddExceptions(Throwable causa) {
        super(causa);
    }

    /**
     * @param mensaje String que contiene informacion del mensaje
     * @param causa   Throwable que contiene informacion de la causa
     */
    public SpddExceptions(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
