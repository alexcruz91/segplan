package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad BpProyInvPosterior
 *
 * @author eleal@sumset.com
 * @version 1.0 17/11/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvPosteriorDTO extends RespuestaDTO implements Serializable {

    private Long idPosterior;

    private Long year;

    private String valor;

    private Long idProyInversion;

    private Long guardado;
}
