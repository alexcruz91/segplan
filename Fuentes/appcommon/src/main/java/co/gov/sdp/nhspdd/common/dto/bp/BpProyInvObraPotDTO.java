package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad BpProyInvObraPot
 *
 * @author eleal@sumset.com
 * @version 1.0 14/05/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvObraPotDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idPiObraPot;

    private Long idProyInversion;

    private String stringProyInversion;

    private Long idObraProyPot;

    private Long codigoObraProyPot;

    private String stringObraProyPot;

    private Long idRamaPot;

    private Long idNivelPot;

    // Campos utilizados para el consultar de la tabla de POT en el TAB de clasificacion de proyecto en BP
    private Long idNivel1Pot;
    private String stringNivel1Pot;

    private Long idNivel2Pot;
    private String stringNivel2Pot;

    private Long idNivel3Pot;
    private String stringNivel3Pot;

    private Long idNivel4Pot;
    private String stringNivel4Pot;

    private Long idNivel5Pot;
    private String stringNivel5Pot;

    //guarda es estado del pot asociado (vigente, finalizado)
    private String stringEstadoPot;

    private Long idPiObraPotPadre;
}
