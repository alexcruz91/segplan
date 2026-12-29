package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PaActUbiPotObraInstr
 *
 * @author Freddy Sabogal
 * @version 1.0 06/01/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiPotObraInstrDTO extends RespuestaDTO implements Serializable {

	private Long idPotInstr;
	
	private Long idUbiObra;
	
	private Long idProyectoInstrumento;
	
	// variables utilizadas en tablas
	private String stringLsDenominacionPotInstrumento;
	private String stringCodigoPotInstrumento;

	private Long idProyInv;

	private Long idPlanAperturaAnterior;

	private Long versionOrigen;
}
