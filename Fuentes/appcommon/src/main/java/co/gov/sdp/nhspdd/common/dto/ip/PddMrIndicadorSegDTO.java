package co.gov.sdp.nhspdd.common.dto.ip;

import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que persiste la tabla PddMrIndicadorSeg de la BD
 *
 * @author Nicolas Zuluaga
 * @version 1.0 30/10/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddMrIndicadorSegDTO extends RespuestaDTO {

    private Long idMrIndSeg;

    private String fechaRegistro;

    private String fechaSeguimiento;

    private String fechaCreacion;

    private BigDecimal programacion;

    private BigDecimal ejecucionAcumulada;

    private String observaciones;

    private Long idIndMR;

    private BigDecimal avance;

}
