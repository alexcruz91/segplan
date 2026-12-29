package co.gov.sdp.nhspdd.common.dto.bp;

import lombok.Data;

import java.io.Serializable;

/**
 * DTO que representa la clase BpProyInvFlujo
 *
 * @author LUIS FIGUEROA
 * @version 1.0 17/07/2020
 */
@Data
public class BpProyInvFlujoDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idFlujoProyInv;

    private Short vigencia;

    private String valor;

    private Long idComponenteInv;
}
