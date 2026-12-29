package co.gov.sdp.nhspdd.common.dto.pa;

import java.io.Serializable;
import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActividadAsociada
 *
 * @author Freddy Sabogal
 * @version 1.0 28/01/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActividadAsociadaDTO extends RespuestaDTO implements Serializable {

	private Long idPaActividad;

	private Long idLsTipoProgr;

	private String stringLsTipoProgr;

	private Long idLsTipoAnua;

	private String stringLsTipoAnua;

	private Long idLsPoblacion;

	private String stringLsPoblacion;

	private Float ponderacion;

	private String observaciones;

	private Long idLsEstado;

	private String stringLsEstado;

	private Long idActividad;

	private Long idProyLinea;

	private Long idProyPmr;

	private Long idProyInvInd;

	// Informacion Bp_proy_inv_actividad

	private String descripcion;

	private Long consecutivo;

	private BigDecimal magnitud;
	
	private String proceso;
	
	private Long idLsUnidadMedida;
	
	private String stringLsUnidadMedida;

	// campos para sumar las ponderaciones
	private Double sumPonderacion;

	private Long idProyInversion;

	// Información seccion alcaldía locales

	private Long indicadorAL;

	private String stringIndicadorAL;

	private String descripcionLineaInv;

	private Long idLsSectorLineaInversion;

	private String resultadoLsSectorLineaInversion;

	private String conceptoLineaInversion;

	private String sectorLineaInversion;

	private Long codIndicadorPMR;

	private String nombreIndicadorPMR;

	// Campos para traer la información necesaria, para relacionar la suma de la
	// ponderacion

	private Long version;

	private Long vigencia;

	private Long codigoProyInversion;

	private Long idPlan;

	private String codigoEntidad;

	private Long idProyInvPa;

	private String stringlinea;

	private Long idLineaInversion;
	
	private Long idIndicadorMp;
	
	private Long idIndicadorMr;

	// Campos extras para POAI

	private String nombreActiviad;

	private BigDecimal magnitudPOAI;

	private BigDecimal recursosPOAI;

	private Long anio;
	
	private boolean seguimiento;
	private boolean seguimientoPob;

	private String justificacion;

	private boolean asociadaReprogramacion;

	//Solo sirve para diferenciar las actividades que tienen programación de magnitudes/recursos.
	//de aquellas que solo tienen programación de población, para seguimiento-ubicacion
	private boolean tieneProgramacionMagnitudRecursos;

	private Long idPlanAperturaAnterior;
}
