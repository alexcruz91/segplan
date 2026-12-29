package co.gov.sdp.nhspdd.common.dto.pa;

import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActUbicacionHis
 *
 * @author Freddy Sabogal
 * @version 1.0 18/03/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbicacionHisDTO extends RespuestaDTO {

	private Long idPaUbicacion;

	private Long idProyInv;

	private Long codTematica;

	private Long codLimit;

	private String denominacion;

	private Long idPaActividad;

	private String metaPlan;

	private Long idLsPoblacion;

	private Long aplicaTema;

	private Long idLsTipoProgr;

	private String metaPlanVerbo;

	private BigDecimal metaPlanMagnitud;

	private String metaPlanUnidadMedida;

	private Long idMetaPlan;

	private String nombre;

	private String direccion;

	private Long idUbicCopia;

	private Long version;

	private Long idLsEtapa;

	private String resultadoLsEtapa;

	// Campos extras para POAI

	private BigDecimal recursos;

	private BigDecimal magnitud;

	private Long estado;

	private String usuario;

	private String codigoEntidad;

	private String urlUbicacion;

	private String justificacion;

	private String metaPlanComp;

	private String strNivelGeografico;

	private Long idLsTipoAnua;

	private String upzUpr;

	private boolean tieneProgramacionMagnitudRecursos;

	private Long idValidacion;

}
