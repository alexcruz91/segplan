package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PaAfsPOAI
 *
 * @author Freddy Sabogal
 * @version 1.0 05/11/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaAfsPOAIDTO extends RespuestaDTO implements Serializable {

	private Long idPaPOAI;

	private Long vigencia;

	private Long idLsEstadoPOAI;

	private String resultadoLsEstadoPOAI;

	private Long idPlanDesarrollo;

	private Long idPlanLocal;
	

	//Campos extras
	
	
	private String nombrePdl;
	
	private String nombrePdd;
	
	private String entidadPdl;

	private String idLsEstadoPlanDesarrollo;

	private boolean esAlcaldia;


}
