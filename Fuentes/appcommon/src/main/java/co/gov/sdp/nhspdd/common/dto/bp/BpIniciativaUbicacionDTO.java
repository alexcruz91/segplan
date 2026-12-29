package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la iniciativa Ubicacion
 *
 * @author Bryan Muños
 * @version 1.0 19/05/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpIniciativaUbicacionDTO extends RespuestaDTO {

    private Long idUbicacion;

    private Long idTerritorializacion;

    private Long idIniciativa;

    private String nombreUpz;

    private String nombreUpr;

    private String nombreVereda;

    private String nombreBarrio;

    private Long idLsBarrio;

    private Long idLsVereda;

    private Long idLsUpz;

    private Long idLsUpr;


}
