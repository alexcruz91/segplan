package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PaCronogramaTareaHis
 *
 * @author Freddy Sabogal
 * @version 1.0 18/03/2022
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaCronogramaTareaHisDTO extends RespuestaDTO {

	private Long idTarea;

	private Long codigoTarea;

	private Long idPaCronograma;

	private Long idTareaPadre;

	private BigDecimal ponderacion;

	private String idLsTipoTarea;

	private String nombreTipoTarea;

	private Long hito;

	private String descripcion;

	private Long idActividad;

	private String idLsEstadoTarea;

	private String nombreEstadoTarea;

	private Long logro;

	private String idActividadesTarea;

	private Long versionFichaEBI;

	private Long totalPonderacion;

	private Long idProyectoInversion;

	private Long vigencia;

	private Long sumPonderacion;

	private String descripcionActividad;

	private String stringCodigo;

	// Campo extra para seguimiento
	private Float totalEjecucionTareasProyecto;

	private Long tieneEjecucion;
	
	private String descripcionCompletaActividad;

	private Long actividad;

	private Long version;

	private Long idLsEtapa;

	private String resultadoLsEtapa;

	private Long idValidacion;

}
