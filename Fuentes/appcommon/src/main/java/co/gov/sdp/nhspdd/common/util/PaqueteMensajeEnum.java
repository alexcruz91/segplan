package co.gov.sdp.nhspdd.common.util;

/**
 * Enumeracion para los distintos tipos de archivos de mensajes existentes
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
public enum PaqueteMensajeEnum {

    // Archivo de mensajes normales
    MENSAJES("mensajes.mensajes"),
    // Archivo de mensajes de error
    ERRORES("mensajes.errores");

    // Nombre del paquete de mensajes
    private String nombrePaquete;

    /**
     * Metodo constructor que permite la inicializacion de un PaqueteMensajeEnum .
     * @param nombrePaquete  String con el parametro del constructor
     */
    PaqueteMensajeEnum(String nombrePaquete) {
        this.nombrePaquete = nombrePaquete;
    }

    public String getNombrePaquete() {
        return nombrePaquete;
    }

    @Override
    public String toString() {
        return nombrePaquete;
    }
}
