package co.gov.sdp.nhspdd.common.dto.pa;

import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaPOAIVProyecto
 *
 * @author Freddy Sabogal
 * @version 1.0 16/09/2021
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaPOAIVProyectoDTO extends RespuestaDTO {

	private Long idPaPOAIVProy;

	private Long codigoProyecto;

	private Long vigencia;

	private Long idPlanDesarrollo;

	private Long idPlanLocal;

	private String codigoEntidad;

	private Long version;

	private BigDecimal magnitud;

	private BigDecimal recursos;

	private Long versionPOAI;

	private Long idPaPOAICopia;

	private Long idProyInversion;

	private Long versionActualizacion;
}
