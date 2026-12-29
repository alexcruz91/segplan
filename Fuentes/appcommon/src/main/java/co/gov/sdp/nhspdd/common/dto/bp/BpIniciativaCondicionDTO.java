package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la iniciativa condicion
 *
 * @author Bryan Muños
 * @version 1.0 14/05/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpIniciativaCondicionDTO extends RespuestaDTO {

    private Long idCondicion;
    private Long idLsCondicion;
    private Long idIniciativa;
    private String nombreCondicion;
}
