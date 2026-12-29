package co.gov.sdp.nhspdd.common.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Clase que representa el DTO de la entidad Response
 *
 * @author Alexander Chiran
 * @version 1.0 08/05/2021
 */
@Data
@AllArgsConstructor
public class ResponseDTO {
    private Boolean respuesta;


    /**
     * Metodo constructor
     */
    public ResponseDTO() {
        super();
    }
}
