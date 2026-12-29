package co.gov.sdp.nhspdd.common.dto.ip;

import java.math.BigInteger;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad HisVPddMpEntidad
 *
 * @author eleal@sumset.com
 * @version 1.0 24/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class HisVPddMpEntidadDTO extends RespuestaDTO {

	private Long idMpEntidad;
	private BigInteger magnitud;
	private String codigoEntidad;
	private String estado;
	private Long idMetaProducto;

}
