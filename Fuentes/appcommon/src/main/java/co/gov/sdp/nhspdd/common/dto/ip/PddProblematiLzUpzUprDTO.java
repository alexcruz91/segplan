package co.gov.sdp.nhspdd.common.dto.ip;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad PddProblematiLzUpzUpr
 *
 * @author Nicolas Zuluaga
 * @version 1.0 03/02/2021
 */
@Data
public class PddProblematiLzUpzUprDTO {

    private Long idProblematiLzUpzUpr;

    private Long idProblematicaSubLocal;

    private Long idLsSublocalizacionDeProblematicaSublocal;

    private String stringLsSublocalizacionDeProblematicaSublocal;

    private Long idLsUprUpz;

    private String stringLsUprUpz;

}
