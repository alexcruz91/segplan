package co.gov.sdp.nhspdd.common.dto.bp;

import java.io.Serializable;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO del proyecto inversion Aporte
 *
 * @author Nicolas Zuluaga
 * @version 1.0 22/12/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvAporteDTO extends RespuestaDTO implements Serializable {

    private Long idProyAporte;

    private Long idAporte;

    private Long idArchivoAporte;

    private String stringAporte;

    private Long consecutivoAporte;

    private Long idProyInversion;

    private String stringProyInversion;

    /*
     * String que tendra concatenados los ids de los aportes que se quieren relacionar con el proyecto de inversion
     */
    private String idsAportes;

    /**
     * Constructor de la clase
     *
     * @param idProyAporte    valor para la variable idProyAporte
     * @param idAporte        valor para la variable idAporte
     * @param idProyInversion valor para la variable idProyInversion
     */
    public BpProyInvAporteDTO(Long idProyAporte, Long idAporte, Long idProyInversion) {
        super();
        this.idProyAporte = idProyAporte;
        this.idAporte = idAporte;
        this.idProyInversion = idProyInversion;
    }

    /**
     * Constructor de la clase
     */
    public BpProyInvAporteDTO() {
        super();
    }


}
