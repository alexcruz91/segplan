package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad BpProyInvTipoDTO
 *
 * @author DANIEL
 * @version 1.0 31/03/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvTipoDTO extends RespuestaDTO {

    private Long idTipo;

    private Long idLsTipo;

    private String stringLsTipo;

    private String argumentoLsTipo;

    private Long idProyInversion;

    /**
     * Constructor de la clase
     *
     * @param idTipo          valor para la variable idTipo
     * @param idLsTipo        valor para la variable idLsTipo
     * @param idProyInversion valor para la variable idProyInversion
     */
    public BpProyInvTipoDTO(Long idTipo, Long idLsTipo, Long idProyInversion) {
        super();
        this.idTipo = idTipo;
        this.idLsTipo = idLsTipo;
        this.idProyInversion = idProyInversion;
    }

    /**
     * Constructor de la clase
     */
    public BpProyInvTipoDTO() {
        super();
    }


}
