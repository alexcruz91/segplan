package co.gov.sdp.nhspdd.common.dto.ip;

import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PddNivelAtribPpi
 *
 * @author eleal@sumset.com
 * @version 1.0 07/09/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddNivelAtribPpiDTO extends RespuestaDTO {
    private Long idNivelPpi;
    private String vigencia;
    private BigDecimal monto;
    private Long idAtributo;
}
