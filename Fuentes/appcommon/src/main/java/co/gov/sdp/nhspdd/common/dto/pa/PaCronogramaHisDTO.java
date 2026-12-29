package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaCronogramaHis
 *
 * @author Freddy Sabogal
 * @version 1.0 18/03/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaCronogramaHisDTO extends RespuestaDTO {

    private Long idPaCronograma;

    private Long vigencia;

    private Long sumPond;

    private Long idProyInversion;

    private Long version;

    private Long idLsEtapa;

    private String resultadoLsEtapa;

    private Long idValidacion;

}
