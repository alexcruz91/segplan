package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaPOAIProyectoCopia
 *
 * @author eleal@sumset.com
 * @version 1.0 1/12/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaPOAIProyectoCopiaDTO extends RespuestaDTO {

	private Long idPaPOAICopia;

	private String fechaCopia;

	private Long estado;

	private Long idPOAIProyecto;
}
