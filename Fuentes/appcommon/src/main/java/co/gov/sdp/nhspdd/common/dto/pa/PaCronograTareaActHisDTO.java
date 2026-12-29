package co.gov.sdp.nhspdd.common.dto.pa;


import lombok.Data;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PaCronograTareaActHis
 *
 * @author Freddy Sabogal
 * @version 1.0 18/03/2022
 */
@Data
public class PaCronograTareaActHisDTO {
	Long idPaTareaActividad;
	Long idTarea;
	Long idActividad;
	String descripcionActividad;
	
	private String procesoActividad;
	private BigDecimal magnitudActividad; 
	private Long idLsUnidadMedidaAtividad;
	private String stringLsUnidadMedidaActividad;
	private Long codigo;

	private Long version;

	private Long idLsEtapa;

	private String resultadoLsEtapa;

	private Long idValidacion;
}
