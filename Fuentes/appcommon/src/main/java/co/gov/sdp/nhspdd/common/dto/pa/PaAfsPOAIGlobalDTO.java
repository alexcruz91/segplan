package co.gov.sdp.nhspdd.common.dto.pa;

import java.io.Serializable;
import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaAfsPOAIGlobal
 *
 * @author eleal@sumset.com
 * @version 1.0 13/01/2021
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class PaAfsPOAIGlobalDTO extends RespuestaDTO implements Serializable {

	private Long idPOAIGlobal;

	private BigDecimal cuotaPOAI;

	private Long idPaPOAI;

	private String codigoEntidad;

	// Campo para validaciones

	private Long vigencia;

	private Long idPlanDesarrollo;
	
	private Long estadoCuotaGlobal;
	
	//campo para visualizar

	private String nombreEntidad;

	private String nombrePlanDesarrollo;

	private boolean esAlcaldia;
}
