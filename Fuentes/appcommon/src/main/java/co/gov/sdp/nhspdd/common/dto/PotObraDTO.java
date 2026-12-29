package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PotObra
 *
 * @author eleal@sumset.com
 * @version 1.0 01/12/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PotObraDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idObraProyPot;

    private Long codigoPotObra;

    private String obra;

    private Long idLsPlazo;

    private String stringLsPlazo;

    private Long idNivelPot;

    private String stringNivelPot;

    private String codigoEntidadConcatenados;

    private Long idPot;

    private String nombreEntidadConcatenados;

    private String codigoYNombreEntidadConcatenados;

}
