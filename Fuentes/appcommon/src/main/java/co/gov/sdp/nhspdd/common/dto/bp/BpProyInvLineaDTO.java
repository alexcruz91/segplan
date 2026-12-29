package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad BpProyInvLinea
 *
 * @author DANIEL
 * @version 1.0 31/03/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvLineaDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idProyLinea;

    private Long idProyInversion;

    private String stringProyInversion;

    private Long idLineaInversion;

    private String stringLineaInversion;

    private Long idLsSectorLineaInversion;

    private String stringLsSectorLineaInversion;

    private String conceptoLineaInversion;

}
