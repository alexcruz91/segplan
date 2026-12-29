package co.gov.sdp.nhspdd.common.dto.pa;

import java.util.Date;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad GeoLimitTx
 *
 * @author Nicolas Zuluaga
 * @version 1.0 09/10/2020
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class GeoLimitTxDTO extends RespuestaDTO {
    private Long idGeoLimitTx;
    private Long idProyInversion;
    private Date fecha;
    private Long idGeoLimit;
}
