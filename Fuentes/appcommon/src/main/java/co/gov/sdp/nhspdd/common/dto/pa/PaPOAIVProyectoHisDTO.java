package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PaPOAIVProyectoHis
 *
 * @author Freddy Sabogal
 * @version 1.0 28/01/2022
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaPOAIVProyectoHisDTO extends RespuestaDTO {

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
}
