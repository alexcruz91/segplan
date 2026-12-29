package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PddObraConcreta
 *
 * @author eleal@sumset.com
 * @version 1.0 10/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddObraConcretaDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idConcreta;

    private String obraConcreta;

    private Long idMeta;

    private String meta;

    private String tipoMeta;

    private String idsMetaConcatenados;

    private Long idEspecifico;

    private Long idCompromiso;
}
