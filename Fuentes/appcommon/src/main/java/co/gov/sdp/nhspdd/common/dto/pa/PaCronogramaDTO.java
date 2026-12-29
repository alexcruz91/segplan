package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaCronograma
 *
 * @author eleal@sumset.com
 * @version 1.0 21/10/2020
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaCronogramaDTO extends RespuestaDTO {

    private Long idPaCronograma;

    private Long vigencia;

    private Long sumPond;

    private Long idProyInversion;

}
