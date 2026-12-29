package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad HisVPddProblematica
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class HisVPddProblematicaDTO extends RespuestaDTO {

	private Long idProblematica;
	private String problematica;
	private String descripcion;
	private Long idLsLocalizacion;
	private Long idLsSublocalizacion;
	private Long idLzUpzUpr;
	private String causas;
	private String consecuencias;
	private String objetivo;
	private String idCompromiso;

}
