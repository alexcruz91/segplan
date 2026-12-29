package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;


/**
 * Clase que representa el DTO de la entidad PddMpAnualizar
 *
 * @author Nicolas Zuluaga
 * @version 1.0 13/11/2020
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class PddMpAnualizarDTO extends RespuestaDTO {
    private Long idAnualizar;

    private String vigencia;

    private BigDecimal magnitud;

    private BigDecimal recursos;

    private Long idMetaProducto;

    /**
     * Variables para el manejo de las mismas en los filtros
     */
    private String magnitudString;
    private String recursosString;
}
