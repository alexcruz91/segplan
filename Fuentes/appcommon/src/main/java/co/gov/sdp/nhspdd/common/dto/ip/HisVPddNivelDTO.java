package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad HisVPddNivel
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class HisVPddNivelDTO extends RespuestaDTO {

	private Long idPddNivel;
	private String codNivel;
	private String descripcion;
	private String obligatorioPdl;
	private Long idHisPlanDesarrollo;

}
