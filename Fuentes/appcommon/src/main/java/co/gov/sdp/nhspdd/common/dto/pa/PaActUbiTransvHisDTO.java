package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * Clase que representa el DTO de la entidad PaActUbiTransvHis
 *
 * @author Freddy Sabogal
 * @version 1.0 27/12/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiTransvHisDTO extends RespuestaDTO {
	
	private Long idUbiTransv;
	
	private Long idPaUbicacion;
	
	private Long idSubtema;
	
	private String descripcion;
	
	private Long idTema;
	
	private String descripcionTema;

	private Long idProyInv;

	private Long version;

	private Long idLsEtapa;

	private String resultadoLsEtapa;
}
