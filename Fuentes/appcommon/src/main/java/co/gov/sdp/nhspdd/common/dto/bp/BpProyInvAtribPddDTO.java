package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO del proyecto inversion Atributo del plan de desarollo
 *
 * @author Nicolas Zuluaga
 * @version 1.0 26/08/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvAtribPddDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long idInvPdd;

    private Long idAtributo;

    private String stringAtributo;

    private Long idProyInversion;

    private String stringProyInversion;

    private String stringNombrePadre;

    private Long idPadre;

    /**
     * Constructor de la clase
     * @param idInvPdd valor para la variable idInvPdd
     * @param idAtributo valor para la variable idAtributo
     * @param idProyInversion valor para la variable idProyInversion
     */
    public BpProyInvAtribPddDTO(Long idInvPdd, Long idAtributo, Long idProyInversion) {
        super();
        this.idInvPdd = idInvPdd;
        this.idAtributo = idAtributo;
        this.idProyInversion = idProyInversion;
    }

    /**
     * Constructor de la clase
     */
    public BpProyInvAtribPddDTO() {
    }

}
