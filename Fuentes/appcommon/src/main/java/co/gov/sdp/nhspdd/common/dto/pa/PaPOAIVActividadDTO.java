package co.gov.sdp.nhspdd.common.dto.pa;

import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaPOAIVActividad
 *
 * @author Freddy Sabogal
 * @version 1.0 16/09/2021
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaPOAIVActividadDTO extends RespuestaDTO {

	private String nombreCompletoActividad;

	private Long consecutivoActividad;

	private Long idPaPOAIVAct;

	private Long idPaPOAIVProy;

	private Long idPaActividad;

	private BigDecimal magnitud;

	private BigDecimal recursos;

}
