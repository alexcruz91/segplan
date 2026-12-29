package co.gov.sdp.nhspdd.common.util;

/**
 * Clase que conteiene las constantes UCM con su definicion
 *
 * @author Pedro Pabon
 * @version 1.0 04/08/2022
 */

public class ConstantesUCM {

    /**
     * Metodo constructor que permite la inicializacion de las constantes UCM sin ningun parametro.
     */
    private ConstantesUCM() {
        super();
    }

    public static final String DOCUMENTO_NO_EXISTE = "El documento no existe";
    public static final String PENDIENTE = "PENDIENTE";

    //En caso de que falle la conexión a UCM
    public static final String PENDIENTE_UCM = "PENDIENTE_UCM";
    public static final String ENVIADO = "ENVIADO";
}
