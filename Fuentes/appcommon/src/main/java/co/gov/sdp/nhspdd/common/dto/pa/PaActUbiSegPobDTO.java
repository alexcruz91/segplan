package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PaActUbiSegPob
 *
 * @author Freddy Sabogal
 * @version 1.0 20/01/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiSegPobDTO extends RespuestaDTO implements Serializable {
	
	private Long idSegPob;

	private Long idPaUbicacion;

	private Long idPlanificacion;

	private String fechaReporte;

	private Long idUbiEtario;

	private Long cantidad;
	private String cantidadString;

	//--------- campos extras -----------
	
	private String nombreGrupoEtario;
	//Si es diferente de 0 consulta las historicas
	private Long idPlanValidacionAnterior;

	private Long vigencia;

}
