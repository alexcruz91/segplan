package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * Clase que representa el DTO de la entidad PaAfsPlanificacion
 *
 * @author Freddy Sabogal
 * @version 1.0 11/04/2022
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaAfsPlanificacionDTO extends RespuestaDTO implements Serializable {

	private Long idPlanificacion;

	private Long idLsTipoPlan;

	private String resultadoLsTipoPlan;

	private Long idLsProceso;

	private String resultadoLsProceso;

	private String fechaReporte;

	private Long vigencia;

	private Long consecutivo;

	private String fechaInicioEal;

	private String horaInicioEal;

	private String fechaFinalEal;

	private String horaFinalEal;

	private Long alMediaEal;

	private Long alAltaEal;

	private Long limiteDevolucion;

	private Long idLsTipoSeguimiento;

	private String resultadoLsTipoSeguimiento;

	private String observaciones;

	private String descripcion;

	private Long idPlanDesarrollo;

	private String nombrePlanDesarrollo;

	private Long idPlanLocal;

	private String nombrePlanLocal;

	private String fechaInicioSdp;

	private String horaInicioSdp;

	private String fechaFinalSdp;

	private String horaFinalSdp;

	private String fechaInicioN2;

	private String horaInicioN2;

	private String fechaFinN2;

	private String horaFinN2;

	private Long alMediaN2;

	private Long alAltaN2;
	
	private boolean validacionFecha;

	// Campo extra POAI
	private Long tipoUsuario;
	
	//Campo extra Cronograma
	private Long idTarea;

	//Capos adicionales para validaciones
	
	private Long tipoUsuarioEal;
	
	private Long tipoUsuarioSdp;
	
	private Long tipoUsuarioGerenciaN2;
	
	private String fechaReporteAuxiliar;
	
	//Campo para validacion cronograma de tareas
	
	private String codigoEntidad;

	private String fechaFormatInconsistencias;

	private Boolean traspasoSumaRepro;

	private boolean traspasoVC;

	// ID de plan apertura o plan validacion asociado a la planificacion vigente
	private Long idVersionValidacion;

	private boolean pertenecePlanVigente;

	// Guarda los campos que fallan en validación de fechas para mostrarlos en rojo en frontend
	private List<String> camposErrorPlanificacion;

	// Si está en true, obtiene la planificación asociada a PA_VERSION_PROYECTO
	private boolean filtrarPAApertura;
	private boolean filtrarPAValidacion;

	private Date fechaReporteDate;

}
