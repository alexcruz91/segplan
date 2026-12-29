package co.gov.sdp.nhspdd.common.dto.report;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad ReporteEntidad
 *
 * @author Freddy Sabogal
 * @version 1.0 06/05/2022
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ReporteEntidadDTO extends RespuestaDTO {

    private String codigoDistrital;

    private String nombre;

    private String codigoSector;

    private String sigla;

    /**
     * Metodo constructor que permite la inicializacion de un ReporteEntidad sin ningun parametro.
     */
    public ReporteEntidadDTO() {
        super();
    }

}
