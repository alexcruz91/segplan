package co.gov.sdp.nhspdd.common.dto.pa;

import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaPOAIVUbicacion
 *
 * @author Freddy Sabogal
 * @version 1.0 16/09/2021
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaPOAIVUbicacionDTO extends RespuestaDTO {

	private Long idPaPOAIVUbi;

	private Long idPaPOAIVAct;

	private Long idPaUbicacion;

	private String nombre;

	private String direccion;

	private String denominacion;

	private BigDecimal magnitud;

	private BigDecimal recursos;

}
