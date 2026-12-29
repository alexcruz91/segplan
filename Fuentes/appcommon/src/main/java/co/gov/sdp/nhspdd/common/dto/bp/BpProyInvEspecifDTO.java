package co.gov.sdp.nhspdd.common.dto.bp;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * DTO que representa la clase proyecto inversion especifico y extiene a el dto de respuesta
 *
 * @author LUIS FIGUEROA
 * @version 1.0 25/08/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvEspecifDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idProyObjEspecif;

    private String especifico;

    private Long idProyInversion;

    private Long estadoBalanceo;

    // Lista que permite tener los meta planes asociados al
    private List<BpProyInvMetaPlanDTO> listaBpProyInvMetaPlanAsociados = new ArrayList<>();

}
