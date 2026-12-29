package co.gov.sdp.nhspdd.common.dto.report;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad ReporteSector
 *
 * @author Tatiana Huertas
 * @version 1.0 14/04/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ReporteSectorDTO extends RespuestaDTO {

    private String codigoSector;

    private String descripcion;

    /**
     * Metodo constructor que permite la inicializacion de un ReporteSector sin ningun parametro.
     */
    public ReporteSectorDTO() {
        super();
    }

}
