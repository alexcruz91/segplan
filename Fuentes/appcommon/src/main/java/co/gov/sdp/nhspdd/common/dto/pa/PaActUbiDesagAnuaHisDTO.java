package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.List;

/**
 * Clase que representa el DTO de la entidad PaActUbiDesagAnuaHis
 *
 * @author Freddy Sabogal
 * @version 1.0 18/03/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiDesagAnuaHisDTO extends RespuestaDTO {

    private Long idDesagrega;

    private Long vigencia;

    private Long idPaUbicacion;

    private Long vigOrigen;

    private Long version;

    private Long idLsEtapa;

    private BigDecimal magnitud;
    private BigDecimal recursos;
    private Long vigencia1;
    private Long vigencia2;
    private BigDecimal magnitud1;
    private BigDecimal recursos1;
    private BigDecimal magnitud2;
    private BigDecimal recursos2;

    private List<PaActUbiDesagregacHisDTO> listaPaActUbiDesagregacionDTO;

    private Long idValidacion;
}
