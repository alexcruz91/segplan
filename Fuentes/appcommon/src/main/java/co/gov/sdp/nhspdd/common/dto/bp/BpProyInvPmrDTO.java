package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad BpProyInvPmr
 *
 * @author Nicolas Zuluaga
 * @version 1.0 20/10/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvPmrDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idProyPmr;

    private Long idIndMr;

    private Long idIndMrIdIndicador;

    private String idIndMrStringIndicador;

    private Long idIndMrIdMetaResultadol;

    private Long idProyInversion;

    private String stringProyInversion;

    /**
     * Campos para la informacion de indicadores
     */

    private Long codIndicador;

    private String nombreIndicador;
}
