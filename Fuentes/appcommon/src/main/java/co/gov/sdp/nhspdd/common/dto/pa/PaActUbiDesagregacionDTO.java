package co.gov.sdp.nhspdd.common.dto.pa;

import java.io.Serializable;
import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActUbiDesagregacion
 *
 * @author Freddy Sabogal
 * @version 1.0 20/10/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiDesagregacionDTO extends RespuestaDTO implements Serializable {

	private Long idDesagregaAnua;

	private Long vigencia;

	private BigDecimal magnitud;
	
	private String magnitudString;

	private BigDecimal recursos;
	
	private String recursosString;

	private Long idDesagrega;

	// Datos extras

	private BigDecimal totalProyecto;
	private String totalProyectoString;

	private Long idDesagregaAnua1;

	private Long idDesagregaAnua2;

	private Long vigencia1;

	private Long vigencia2;

	private BigDecimal magnitud1;

	private BigDecimal magnitud2;

	private BigDecimal recursos1;

	private BigDecimal recursos2;

	private Long idProyInv;

	//Solo sirve para agregar anualizacion indicador a plan local
	private Long idPlanLocal;

	//Solo sirve para identificar a que planificación se está haciendo modificación para validar con POAI
	private Long planificacionActual;
}
