package co.gov.sdp.nhspdd.common.dto.pa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad
 *
 * @author Freddy Sabogal
 * @version 1.0 04/01/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiDesagregaAnuaDTO extends RespuestaDTO implements Serializable {

	private Long idDesagrega;

	private Long vigencia;

	private Long idPaUbicacion;

	private Long vigOrigen;

	// Datos extras

	private Long vigencia1;

	private Long vigencia2;

	private BigDecimal magnitud1;

	private BigDecimal magnitud2;

	private BigDecimal recursos1;

	private BigDecimal recursos2;

	private BigDecimal magnitud;

	private BigDecimal recursos;

	private Long idProyInv;

	private List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacionDTO;

	//Variable para identificar si es Programación o Reprogramación/actualización
	private String tipoPlanAccion;

	//Solo sirve para agregar anualizacion indicador a plan local
	private Long idPlanLocal;

	//Si es diferente de 0 consulta las tablas historicas
	private Long idPlanAperturaAnterior;
}
