package co.gov.sdp.nhspdd.common.dto.pa;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad GeoTematicTx
 *
 * @author Nicolas Zuluaga
 * @version 1.0 09/11/2020
 */
@Data
public class GeoTematicTxDTO {

    private Long idTematica;
    private String nomTematica;
    private String typeGeometry;
    private String descTematica;
}

