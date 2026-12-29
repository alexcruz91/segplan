package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad Roles
 *
 * @author Raul Londono Murillo
 * @version 1.0 17/12/2019
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class RolesDTO extends RespuestaDTO {

    private String codigoRol;
    private String nombre;
    private Character estado;
    private String entidad;

    /**
     * Metodo constructor que permite la inicializacion de los Roles sin ningun parametro.
     */
    public RolesDTO() {
        super();
    }

}
