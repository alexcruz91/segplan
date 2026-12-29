package co.gov.sdp.nhspdd.common.dto.pa;

import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActUbiDesagregacHis
 *
 * @author Freddy Sabogal
 * @version 1.0 14/09/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiDesagregacHisDTO extends RespuestaDTO {

	private Long idDesagregaAnua;

	private Long vigencia;

	private BigDecimal magnitud;

	private BigDecimal recursos;

	private Long idDesagrega;

	private Long version;

	private Long idLsEtapa;

	private Long idValidacion;

	private String magnitudString;
	private String recursosString;

	private Long vigencia1;

	private Long vigencia2;

	private BigDecimal magnitud1;

	private BigDecimal magnitud2;

	private BigDecimal recursos1;

	private BigDecimal recursos2;

}
