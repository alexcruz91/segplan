package co.gov.sdp.nhspdd.common.dto.ip;

import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PddMpIndicadorAnualizar
 *
 * @author Nicolas Zuluaga
 * @version 1.0 08/09/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddMpIndicadorAnualizarDTO extends RespuestaDTO {
	
	
	private Long idMpIndAnualiza;
	private String vigencia;
	private BigDecimal magnitud;
	private BigDecimal valor;
	private Long idMetaProdInd;

}
