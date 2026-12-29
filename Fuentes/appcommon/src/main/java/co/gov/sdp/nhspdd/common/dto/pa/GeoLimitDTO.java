package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * Clase que representa el DTO de la entidad GeoLimit
 *
 * @author Juan Sebastian Gonzalez
 * @version 1.0 24/11/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GeoLimitDTO extends RespuestaDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long idGeoLimit;
    private String geometry;
    private Date fecha;
    private Long nivelGeografico;
    private String nombre;
    private String codLimit;
}
