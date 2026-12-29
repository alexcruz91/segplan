package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PotNivel
 *
 * @author Bryan Muñoz
 * @version 1.0 09/05/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PotNivelDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idNivelPot;

    private Long numeroNivel;

    private String descripcion;

    private Long idNivelPadre;

    private Long idRamaPot;

    private Long cerrado;

    private Long esObra;
}
