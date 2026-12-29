package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PddRangoPonderacion
 *
 * @author Bryan Muños
 * @version 1.0 23/05/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddRangoPonderacionDTO extends RespuestaDTO {

	private Long idRango;

	private String logo;

	private String rango;

	private String descripcion;

	private Long idPlanDesarrollo;

	private String imagen;

}
