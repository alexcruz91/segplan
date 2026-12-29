package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PddPoliticaPublica
 *
 * @author eleal@sumset.com
 * @version 1.0 08/06/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddPoliticaPublicaDTO extends RespuestaDTO {

    private Long idPolPub;

    private String codPolitica;

    private String politica;

    private Long idPlanDesarrollo;

    private String stringPlanDesarrollo;
}
