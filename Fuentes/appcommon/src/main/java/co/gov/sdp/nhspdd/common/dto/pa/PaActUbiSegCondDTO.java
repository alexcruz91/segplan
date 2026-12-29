package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PaActUbiSegCond
 *
 * @author Freddy Sabogal
 * @version 1.0 06/06/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiSegCondDTO extends RespuestaDTO implements Serializable {

    private Long idSegCond;

    private Long cantidad;

    private Long idSegPob;

    private Long idEtGrupo;

    private String stringCondicionPoblacional;

}
