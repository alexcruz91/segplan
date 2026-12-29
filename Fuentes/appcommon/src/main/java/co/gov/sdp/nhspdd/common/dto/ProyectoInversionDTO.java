package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad ProyectoInversion
 *
 * @author eleal@sumset.com
 * @version 1.0 20/06/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ProyectoInversionDTO extends RespuestaDTO implements Serializable {

    private Long idProyectoInversion;

    private String nombre;

}
