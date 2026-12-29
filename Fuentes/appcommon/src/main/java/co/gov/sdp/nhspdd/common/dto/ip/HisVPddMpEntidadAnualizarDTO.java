package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad HisVPddMpEntidadAnualizar
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class HisVPddMpEntidadAnualizarDTO extends RespuestaDTO {

	private Long idMpEntAnualiza;
	private String vigencia;
	private String magnitud;
	private String valor;
	private Long idMpEntidad;

}
