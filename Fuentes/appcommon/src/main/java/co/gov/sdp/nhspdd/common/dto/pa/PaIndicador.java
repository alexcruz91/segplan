package co.gov.sdp.nhspdd.common.dto.pa;

import java.math.BigDecimal;
import java.util.Date;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaIndicador
 *
 * @author eleal@sumset.com
 * @version 1.0 13/10/2020
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaIndicador extends RespuestaDTO {

	private Long idPaIndicador;

	private Long idMpIndEntidad;

	private Long vigencia;

	private BigDecimal magnitud;

	private Long idLsEstadoPa;

	private Long idLsTipoAnualiza;

	private Date fecha;

}
