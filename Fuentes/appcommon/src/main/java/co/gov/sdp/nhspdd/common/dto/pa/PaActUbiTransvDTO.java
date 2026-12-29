package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PaActUbiTransv
 *
 * @author Freddy Sabogal
 * @version 1.0 06/01/2022
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiTransvDTO extends RespuestaDTO implements Serializable {
	
	private Long idUbiTransv;
	
	private Long idPaUbicacion;
	
	private Long idSubtema;
	
	private String descripcion;
	
	private Long idTema;
	
	private String descripcionTema;

	private Long idProyInv;

	private Long idPlanAperturaAnterior;

	private Long versionOrigen;
}
