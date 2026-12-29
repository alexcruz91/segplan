package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;


/**
 * Clase que representa el DTO de la entidad PaCrpActividadSegHis
 *
 * @author Freddy Sabogal
 * @version 1.0 27/12/2021
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaCrpActividadSegHisDTO extends RespuestaDTO{

	 private Long idCrpSeg;
	 
	 private BigDecimal compromisos;
	 
	 private BigDecimal giros;

	private String compromisosString;

	private String girosString;
	 
	 private Long  idCrp;
	 
	 private Long idPaActividad;

	 private Long idProyInv;

	private Long version;

	private Long idLsEtapa;

	private String resultadoLsEtapa;
}
