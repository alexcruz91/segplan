package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la iniciativa Etario
 *
 * @author Bryan Muños
 * @version 1.0 15/05/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpIniciativaEtarioDTO extends RespuestaDTO {

	private Long idEtario;
	private Long idLsEtario;
	private Long idIniciativa;
	private String nombreEtario;

}
