package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PaActUbiDesagregacSeg
 *
 * @author Freddy Sabogal
 * @version 1.0 06/10/2021
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaActUbiDesagregacSegDTO extends RespuestaDTO {

	private Long idDesagregaAnua;

	private Long vigencia;

	private BigDecimal magnitud;
	
	private String magnitudString;

	private BigDecimal recursos;
	
	private String recursosString;

	private Long idDesagrega;

	// Datos extras

	private BigDecimal totalProyecto;
	private String totalProyectoString;

	private Long idDesagregaAnua1;

	private Long idDesagregaAnua2;

	private Long vigencia1;

	private Long vigencia2;

	private BigDecimal magnitud1;

	private BigDecimal magnitud2;

	private BigDecimal recursos1;

	private BigDecimal recursos2;

	private Long idProyInv;
}
