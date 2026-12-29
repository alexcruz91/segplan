package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad HisVPddMpAnualizar
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class HisVPddMpAnualizarDTO extends RespuestaDTO {

    private Long idAnualizar;
    private String vigencia;
    private String magnitud;
    private String recursos;
    private Long idMetaProducto;

}
