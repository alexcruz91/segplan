package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad HisVPotObra
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class HisVPotObraDTO extends RespuestaDTO {

	private Long idObra;
	private String codigoPotObra;
	private String obraProy;
	private Long idLsPlazo;
	private Long idNivelPot;

}
