package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * DTO de la tabla que relaciona las inconsistencias con el buzon respectivo
 *
 * @author Freddy Sabogal
 * @version 1.0 29/04/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BuzonNotificaInconsistDTO extends RespuestaDTO {

    private Long idBuzonInc;
    private Long idInconsistencia;
    private Long idInconsistSeg;
    private Long idBuzonNotifica;

}
