package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PaActUbiPolitica
 *
 * @author Freddy Sabogal
 * @version 1.0 24/02/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiPoliticaDTO extends RespuestaDTO implements Serializable {

    private Long idUbiPol;

    private Long idProyPolitica;

    private Long idPaUbicacion;

    private String nombrePolitica;

    private Long idProyInv;

    private Long idPolitica;

    private Long versionOrigen;
}
