package co.gov.sdp.nhspdd.common.dto.pa;

import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaIndicadorAnualiza
 *
 * @author Freddy Sabogal
 * @version 1.0 29/07/2022
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaIndicadorAnualizaDTO extends RespuestaDTO {

    private Long idAnualizaInd;

    private BigDecimal magnitud;

    private Long vigencia;

    private Long idPaIndicador;

    // Variables para manejar todas las anualizaciones de un PaIndicador
    private Long idAnualizaInd1;

    private BigDecimal magnitud1;

    private Long vigencia1;

    private Long idAnualizaInd2;

    private BigDecimal magnitud2;

    private Long vigencia2;

    private Long idAnualizaInd3;

    private BigDecimal magnitud3;

    private Long vigencia3;

    private Long idAnualizaInd4;

    private BigDecimal magnitud4;

    private Long vigencia4;

    private Long idAnualizaInd5;

    private BigDecimal magnitud5;

    private Long vigencia5;

    private Long idPlanDesarrollo;

    private String codigoEntidad;

    private String magnitudString;

}
