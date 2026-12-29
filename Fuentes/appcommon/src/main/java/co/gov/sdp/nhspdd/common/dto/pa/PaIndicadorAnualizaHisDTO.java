package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PaIndicadorAnualizaHis
 *
 * @author Freddy Sabogal
 * @version 1.0 18/03/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaIndicadorAnualizaHisDTO extends RespuestaDTO {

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

    private Long version;

    private Long idLsEtapa;

    private String resultadoLsEtapa;

    private Long idValidacion;

    private String magnitudString;

    private String fechaReporte;

}
