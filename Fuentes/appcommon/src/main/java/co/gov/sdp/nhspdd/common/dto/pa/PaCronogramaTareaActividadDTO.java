package co.gov.sdp.nhspdd.common.dto.pa;

import java.math.BigDecimal;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad PaCronogramaTareaActividad
 *
 * @author Freddy Sabogal
 * @version 1.0 26/05/2021
 */

@Data
public class PaCronogramaTareaActividadDTO {
	Long idPaTareaActividad;
	Long idTarea;
	Long idActividad;
	String descripcionActividad;
	
	private String procesoActividad;
	private BigDecimal magnitudActividad; 
	private Long idLsUnidadMedidaAtividad;
	private String stringLsUnidadMedidaActividad;
	private Long codigo;
}
