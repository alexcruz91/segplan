package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad LineaDeInversion
 *
 * @author Juan David
 * @version 1.0 11/03/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class LineaDeInversionDTO extends RespuestaDTO implements Serializable {

    private Long idLineaInversion;
    private String concepto;
    private String establecido;
    private String descripcion;
    private Integer estado;
    private String fecha;
    private Long idLsSector;
    private String nombreSector;
    private String stringEstado;
    private String sectorMultiple;

}
