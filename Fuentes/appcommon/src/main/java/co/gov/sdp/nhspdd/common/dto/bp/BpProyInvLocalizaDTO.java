package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad BpProyInvLocaliza
 *
 * @author SEBASTIAN
 * @version 1.0 15/05/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvLocalizaDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idProyLocaliza;

    private Long idProyInversion;

    private Long idTerritorializacion;

    /**
     * Constructor de la clase
     */
    public BpProyInvLocalizaDTO() {
        super();
    }

    /**
     * Constructor de la clase
     *
     * @param idProyLocaliza       valor para la variable idProyLocaliza
     * @param idProyInversion      valor para la variable idProyInversion
     * @param idTerritorializacion valor para la variable idTerritorializacion
     */
    public BpProyInvLocalizaDTO(Long idProyLocaliza, Long idProyInversion, Long idTerritorializacion) {
        super();
        this.idProyLocaliza = idProyLocaliza;
        this.idProyInversion = idProyInversion;
        this.idTerritorializacion = idTerritorializacion;
    }


}
