package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad ValidatorField
 *
 * @author Jose Alvaro Rodriguez Botero
 * @version 26/12/2016
 */
@Data
public class ValidatorFieldDTO {

    private Integer coderesponse;
    private String entityname;
    private String fieldname;
    private String message;

    /**
     * Metodo constructor que permite la inicializacion de un ValidatorField con los datos indicados en la parametrizacion
     *
     * @param coderesponse Integer que contiene informacion de coderesponse
     * @param message      String que contiene informacion del mensaje
     */
    public ValidatorFieldDTO(Integer coderesponse, String message) {
        super();
        this.coderesponse = coderesponse;
        this.message = message;
    }

}
