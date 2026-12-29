package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PaActUbiPotObra
 *
 * @author José Estevez
 * @version 1.0 27/05/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiPotObraDTO extends RespuestaDTO implements Serializable {

    private Long idUbiObra;

    private Long idPaUbicacion;

    private Long idPiObraPot;

    private Long idObra;

    private Long idProyInv;

    private Long versionOrigen;

}
