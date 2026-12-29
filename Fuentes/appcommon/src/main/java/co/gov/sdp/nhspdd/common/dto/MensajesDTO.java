/**
 *
 */
package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad Mensajes
 *
 * @author Raul Londono Murillo
 * @version 1.0 02/08/2022
 */
@Data
public class MensajesDTO {

    private String usuario;

    private Long notificaciones;

    private String mensaje;

    /**
     * Metodo constructor que permite la inicializacion de un Mensajes con los datos indicados en la parametrizacion
     *
     * @param usuario        String que contiene informacion del usuario
     * @param notificaciones Long que contiene informacion de las notificaciones
     */
    public MensajesDTO(String usuario, Long notificaciones) {
        super();
        this.usuario = usuario;
        this.notificaciones = notificaciones;
    }

    /**
     * Metodo constructor que permite la inicializacion de un Mensajes sin ningun parametro.
     */
    public MensajesDTO() {
        super();
    }
}
