package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PotInstrumento
 *
 * @author Bryan Muños
 * @version 1.0 08/05/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PotInstrumentoDTO extends RespuestaDTO implements Serializable {

	private Long idInstrumentoPot;

	private Long codigoPotInstrumento;

	private Long idLsDenominacion;
	
	private String stringLsDenominacion;

	private Long idPot;
	
	private Long idLsNivelInst;
	
	private String stringLsNivelInst;

}
