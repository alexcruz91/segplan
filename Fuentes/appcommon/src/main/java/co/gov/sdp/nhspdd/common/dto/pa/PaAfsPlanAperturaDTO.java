package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * Clase que representa el DTO de la entidad PaAfsPlanApertura
 *
 * @author Freddy Sabogal
 * @version 1.0 22/06/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaAfsPlanAperturaDTO extends RespuestaDTO implements Serializable {

	private Long idApertura;
	private Long estado;
	private String fecha;
	private Long idPlanificacion;
	private String codigoEntidad;
	private String nombreEntidad;
	private Date fechaCierre;

	// Campos extra
	private Long idPlanDesarrollo;
	private Long vigencia;
	private String stringEstado;

	private Long idLsTipoPlan;

	private Long idLsProceso;

	private boolean tienePermisosModificarDatosEntidad;

	//Valida si tiene planificación con estado "Abierto"
	private boolean tieneGestionCrudHabilitada;

	//Regla de programacion, reprogramacion o actualizacion
	private String tipoPlanAccion;
	private GenericoDTO genericoProyectosInversion;
	private boolean esAdminFiltroAbrirCerrar;

	private String fechaFormatInconsistencias;
	private String fechaFormatReportes;

	private Long vigenciaPlanificacion;
	private Long idPlanAperturaAnterior;

	private Integer esAdmin;

}
