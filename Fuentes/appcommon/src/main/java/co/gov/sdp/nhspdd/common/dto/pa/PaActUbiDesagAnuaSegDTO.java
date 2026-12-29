package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.List;

/**
 * Clase que representa el DTO de la entidad PaActUbiDesagAnuaSeg
 *
 * @author Freddy Sabogal
 * @version 1.0 06/10/2021
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaActUbiDesagAnuaSegDTO extends RespuestaDTO {

	private Long idDesagrega;

	private Long vigencia;

	private Long idPaUbicacion;

	private Long vigOrigen;

	// Datos extras

	private Long vigencia1;

	private Long vigencia2;

	private BigDecimal magnitud1;

	private BigDecimal magnitud2;

	private BigDecimal recursos1;

	private BigDecimal recursos2;

	private BigDecimal magnitud;

	private BigDecimal recursos;

	private Long idProyInv;

	private List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacionDTO;

	//Variable para identificar si es Programación o Reprogramación/actualización
	private String tipoPlanAccion;
}
