package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PotRama
 *
 * @author Nicolas Zuluaga
 * @version 1.0 05/10/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PotRamaDTO extends RespuestaDTO implements Serializable {


    private static final long serialVersionUID = 1L;

    private Long idPotRama;

    private Long numeroRama;

    private Long cerrada;

    private String nombre;

    private Long idPot;

}
