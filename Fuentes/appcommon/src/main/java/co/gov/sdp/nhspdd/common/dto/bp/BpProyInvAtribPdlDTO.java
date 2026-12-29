package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO del ProyInvAtribPdl
 *
 * @author Nicolas Zuluaga
 * @version 1.0 26/08/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvAtribPdlDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long idInvPdl;

    private Long idAtributo;

    private String stringAtributo;

    private Long idProyInversion;

    private String stringProyInversion;

    private String stringNombrePadre;

    private Long idPadre;

    /**
     * Constructor de la clase
     *
     * @param idInvPdl        valor para la variable idInvPdl
     * @param idAtributo      valor para la variable idAtributo
     * @param idProyInversion valor para la variable idProyInversion
     */
    public BpProyInvAtribPdlDTO(Long idInvPdl, Long idAtributo, Long idProyInversion) {
        super();
        this.idInvPdl = idInvPdl;
        this.idAtributo = idAtributo;
        this.idProyInversion = idProyInversion;
    }

    /**
     * Constructor de la clase
     */
    public BpProyInvAtribPdlDTO() {
    }
}
