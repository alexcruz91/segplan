package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad HisVPddTechoHacienda
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class HisVPddTechoHaciendaDTO extends RespuestaDTO {

	private Long idTecho;
	private String vigencia;
	private String recursos;
	private String codigoEntidad;
	private Long idHisPlanDesarrollo;

}
