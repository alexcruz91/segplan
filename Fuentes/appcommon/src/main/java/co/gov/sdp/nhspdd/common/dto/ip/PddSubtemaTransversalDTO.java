package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PddSubtemaTransversal
 *
 * @author eleal@sumset.com
 * @version 1.0 17/11/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddSubtemaTransversalDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idSubtema;

    private String descripcion;
    private String codigoEntidad;

    private Long idTema;

    private String descripcionSubtema;
}
