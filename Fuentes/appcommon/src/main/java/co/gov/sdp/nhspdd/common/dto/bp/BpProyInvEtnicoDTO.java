package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad BpProyInvEtnicoDTO
 *
 * @author LUIS FIGUEROA
 * @version 1.0 02/06/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvEtnicoDTO extends RespuestaDTO implements Serializable {
    private Long idEtnico;

    private Long numero;

    private String descripcion;

    private Long idLsEtnico;

    private String concatenadosIdsLsEtnico;

    private Boolean validacionUnicidad;

    private String stringLsEtnico;

    private Long idPoblacion;

    private Long numeroPersonasIdPoblacion;

    private Long idProyInversion;

    private Long idLsEtario;

    private Long idEtnicoPadre;

}
