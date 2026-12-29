package co.gov.sdp.nhspdd.common.dto.bp;

import java.io.Serializable;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad BpProyInvFutura
 *
 * @author eleal@sumset.com
 * @version 1.0 02/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvFuturaDTO extends RespuestaDTO implements Serializable {

    private Long idFuturas;

    private String actoAdministrativo;

    private Long numero;

    private String fecha;

    private Long idProyInversion;
}
