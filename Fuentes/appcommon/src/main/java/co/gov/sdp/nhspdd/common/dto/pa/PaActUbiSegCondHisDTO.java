package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActUbiSegCondHis
 *
 * @author Freddy Sabogal
 * @version 1.0 27/12/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiSegCondHisDTO extends RespuestaDTO {

    private Long idSegCond;

    private Long cantidad;

    private Long idSegPob;

    private Long idEtGrupo;

    private String stringCondicionPoblacional;

    private Long version;

    private Long idLsEtapa;

    private String resultadoLsEtapa;

}
