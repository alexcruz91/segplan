package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PaActUbiEtarioHis
 *
 * @author Freddy Sabogal
 * @version 1.0 18/03/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiEtarioHisDTO extends RespuestaDTO {

	private Long idUbiEtario;
	private BigDecimal magnitud;
	private Long idPoblacion;
	private Long idPaUbicacion;
	private Long magnitudFichaEBI;
	private BigDecimal magnitudActividad;
	private String resultadoGrupoEtario;
	private String argumentoGrupoEtario;
	private Long idLsEtario;
	private Long idArgumento;
	private Long idPaActividad;
	private Long vigencia1;
	private BigDecimal magnitud1;
	private Long vigencia2;
	private BigDecimal magnitud2;
	private Long vigencia3;
	private BigDecimal magnitud3;
	private Long vigencia4;
	private BigDecimal magnitud4;
	private Long vigencia5;
	private BigDecimal magnitud5;
	private Long idLsTipologia;
	private String argumentoLsTipologia;
	private String resultadoLsTipologia;
	private Long idProyInv;

	private Long version;

	private Long idLsEtapa;

	private String resultadoLsEtapa;

	private Long idValidacion;
}
