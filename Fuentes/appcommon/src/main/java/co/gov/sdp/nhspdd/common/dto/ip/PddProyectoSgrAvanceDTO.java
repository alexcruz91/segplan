package co.gov.sdp.nhspdd.common.dto.ip;

import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PddProyectoSgrAvance
 *
 * @author Freddy Sabogal
 * @version 1.0 30/12/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddProyectoSgrAvanceDTO extends RespuestaDTO {

	private Long idSgrAvance;

	private BigDecimal aporte;

	private String observaciones;

	private String fechaReporte;

	private String fechaCreacion;

	private Long idProySgr;

	private String aporteString;
}
