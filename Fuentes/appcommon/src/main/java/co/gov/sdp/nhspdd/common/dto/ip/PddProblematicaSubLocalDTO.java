package co.gov.sdp.nhspdd.common.dto.ip;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad PddProblematicaSubLocal
 *
 * @author Nicolas Zuluaga
 * @version 1.0 01/02/2021
 */
@Data
public class PddProblematicaSubLocalDTO {

    private Long idProblematicaSubLocal;

    private Long idProblematica;

    private String descripcionProblematica;

    private Long idLsSublocalizacion;

    private String stringLsSublocalizacion;

    private String idLsSublocalizacionConcatenadas;

    private String stringLsSublocalizacionConcatenadas;
}
