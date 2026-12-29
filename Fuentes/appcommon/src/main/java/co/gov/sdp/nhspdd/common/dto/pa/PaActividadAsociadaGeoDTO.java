package co.gov.sdp.nhspdd.common.dto.pa;

import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActividadAsociadaGeo
 *
 * @author Richard Costa
 * @version 1.0 16/07/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActividadAsociadaGeoDTO extends RespuestaDTO {
	private Long idPaActividad;
	private String nombreProyecto;
	private String nombreActividad;
	private String versionFichaEBI;
	private String entidad;
	private String year;
	private String nombrePlan;
	private Long codigoPlan;
	private String codigoEntidad;
	private Long codigoProyecto;
	private Long codigoMeta;
	private String metaPlanComp;
	private String metaPlanVerbo;
	private BigDecimal metaPlanMagnitud;
	private String metaPlanUnidadMedida;
	private String idProyInversion;
	private String tipoAnualizacion;
	private String proceso;
}
