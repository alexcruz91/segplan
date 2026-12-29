package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.security.SecureRandom;

/**
 * Clase que representa el DTO de la entidad PddTemaTransversal
 *
 * @author eleal@sumset.com
 * @version 1.0 16/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddTemaTransversalDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idTema;

    private String descripcion;

    private Long idPlanDesarrollo;
}
