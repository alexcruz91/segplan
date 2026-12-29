package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que persiste la tabla PddMetaResultadoSeg de la BD
 * 
 * @author Juan David Trujillo
 * @version 1.0 30/12/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddMetaResultadoSegDTO extends RespuestaDTO {

	private Long idPddMrSeg;

	private String fechaReporte;

	private String fechaCreacion;

	private BigDecimal magnitud;

	private BigDecimal avance;

	private String analisis;

	private Long idMetaResultado;

	private String avanceString;

	private String magnitudString;

}
