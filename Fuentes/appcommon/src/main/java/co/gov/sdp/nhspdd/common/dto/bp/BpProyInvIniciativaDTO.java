package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad BpProyInvIniciativa
 *
 * @author DANIEL
 * @version 1.0 14/05/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvIniciativaDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idIniciativaInv;

    private Long idIniciativa;

    private String stringIniciativa;

    private Long idProyInversion;

    private String stringProyInversion;

    private String fecha;

    private String codigoProyInversion;

    private String idLsEstadoProyInversion;

    private String stringLsEstadoProyInversion;

    private String fechaVersionProyInversion;

    private String idsIniciativasConcatenadas;

    /**
     * Constructor de la clase
     *
     * @param idIniciativaInv valor para la variable idIniciativaInv
     * @param idIniciativa    valor para la variable idIniciativa
     * @param idProyInversion valor para la variable idProyInversion
     * @param fecha           valor para la variable fecha
     */
    public BpProyInvIniciativaDTO(Long idIniciativaInv, Long idIniciativa, Long idProyInversion, String fecha) {
        super();
        this.idIniciativaInv = idIniciativaInv;
        this.idIniciativa = idIniciativa;
        this.idProyInversion = idProyInversion;
        this.fecha = fecha;
    }

    /**
     * Constructor de la clase
     */
    public BpProyInvIniciativaDTO() {
    }
}
