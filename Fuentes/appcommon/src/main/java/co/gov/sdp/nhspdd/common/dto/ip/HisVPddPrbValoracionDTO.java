package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad HisVPddPrbValoracion
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class HisVPddPrbValoracionDTO extends RespuestaDTO {

	private Long idValoracion;
	private String gravedad;
	private String duracion;
	private String impacto;
	private String debilidad;
	private String balanceInicial;
	private String observaciones;
	private Long idLsSector;
	private Long idLsCompetencia1;
	private Long idLsCompetencia2;
	private String idLsDimension;
	private String momento;
	private Long idProblematica;

}
