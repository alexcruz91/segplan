package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad HisVPddMeta
 *
 * @author eleal@sumset.com
 * @version 1.0 25/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class HisVPddMetaDTO extends RespuestaDTO {

    private Long idMeta;
    private String meta;
    private Long idTipoMetaLs;
    private String magnitud;
    private Long idEspecifico;

}
