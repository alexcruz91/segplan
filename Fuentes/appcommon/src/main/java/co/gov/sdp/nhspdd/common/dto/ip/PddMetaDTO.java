package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PddMeta
 *
 * @author Nicolas Zuluaga
 * @version 1.0 11/11/2020
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class PddMetaDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idMeta;

    private String meta;

    private Long idTipoMetaLs;

    private String nombreidTipoMetaLs;

    private BigDecimal magnitud;

    private Long idEspecifico;

    private String stringEspecifico;

    private Long idCompromiso;

    private String stringMagnitud;

}
