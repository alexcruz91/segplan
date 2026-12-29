package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad BpProyInvMpInd
 *
 * @author Nicolas Zuluaga
 * @version 1.0 20/10/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvMpIndDTO extends RespuestaDTO {

    private Long idProyInvInd;

    private Long idProyMetaPlan;

    private Long idMetaProdInd;

    private Long idIndicadorDeMetaProdInd;

    private String stringIndicadorDeMetaProdInd;

    /**
     * Constructor de la clase
     *
     * @param idProyInvInd   "valor para la variable idProyInvInd
     * @param idProyMetaPlan "valor para la variable idProyMetaPlan
     * @param idMetaProdInd  "valor para la variable idMetaProdInd
     */
    public BpProyInvMpIndDTO(Long idProyInvInd, Long idProyMetaPlan, Long idMetaProdInd) {
        super();
        this.idProyInvInd = idProyInvInd;
        this.idProyMetaPlan = idProyMetaPlan;
        this.idMetaProdInd = idMetaProdInd;
    }

    /**
     * Constructor de la clase
     */
    public BpProyInvMpIndDTO() {
    }

    /**
     * Campos para guardar la indormación del indicador
     */
    private Long codIndicador;

    private String nombreIndicador;
}
