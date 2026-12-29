package co.gov.sdp.nhspdd.common.dto.pa;

import java.io.Serializable;
import java.util.Date;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaAfsPlanValidacion
 *
 * @author Pedro Pabon
 * @version 1.0 09/06/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaAfsPlanValidacionDTO  extends RespuestaDTO implements Serializable {

	private Long idValidacion;
	
	private Long validado;
	
	private String observaciones;
	
	private String fecha;
	
	private Long idPlanificacion;
	
	private String codigoEntidad;
	
	//campos auxiliares
	
	private String nombreEntidad;

	private Long requiereValidar;

	private String fechaPlanificacion;
	private String fechaPlanificacionFormatReportes;

	private Long vigenciaPlanificacion;

	private Long idPlanDesarrollo;

	private Date fechaCierre;

	private GenericoDTO genericoProyectosInversion;
}
