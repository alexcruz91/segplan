package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActUbiPoliticaHis
 *
 * @author Freddy Sabogal
 * @version 1.0 24/02/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiPoliticaHisDTO extends RespuestaDTO {

	private Long idUbiPol;

	private Long idProyPolitica;

	private Long idPaUbicacion;

	private String nombrePolitica;

	private Long idProyInv;

	private Long version;

	private Long idLsEtapa;

	private String resultadoLsEtapa;

	private Long idPolitica;
}
