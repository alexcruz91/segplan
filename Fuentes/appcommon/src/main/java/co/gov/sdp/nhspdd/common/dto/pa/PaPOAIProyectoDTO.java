package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaPOAIProyecto
 *
 * @author Freddy Sabogal
 * @version 1.0 28/01/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaPOAIProyectoDTO extends RespuestaDTO {

	private Long idPOAIProyecto;

	private Long estado;

	private Long idProyInversion;

	private Long vigencia;

	private String codigoEntidad;

	private String proyectosConcatenados;

	private String idsPOAIProyectoConcatenados;

	private Long idPlanAperturaAnterior;

	private Long idPlanDesarrollo;
	private Long idPlanLocal;

}
