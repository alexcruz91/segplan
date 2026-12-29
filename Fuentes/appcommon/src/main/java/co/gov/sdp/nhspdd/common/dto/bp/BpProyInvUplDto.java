package co.gov.sdp.nhspdd.common.dto.bp;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * DTO de la entidad SpddBpProyInvUpl
 * @author Jaider Pinto
 * @version 1.0 18/07/23
 */
@Data
@EqualsAndHashCode
public class BpProyInvUplDto implements Serializable {
    private Long idUpl;
    private Long idLsUpl;
    private Long idProyInversion;
    private String stringLsUpl;
    private String argumentoLsUpl;
}