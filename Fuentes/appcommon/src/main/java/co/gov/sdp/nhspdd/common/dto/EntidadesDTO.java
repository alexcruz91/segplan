package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidades
 *
 * @author Raul Londono Murillo
 * @version 1.0 11/12/2019
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class EntidadesDTO extends RespuestaDTO {

    private String codigoEntidad;
    private String nombre;
    private Character estado;
    private String descripcion;
    private String codigoSector;

}
