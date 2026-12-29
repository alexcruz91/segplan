package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PddMRIndicador
 *
 * @author Nicolas Zuluaga
 * @version 1.0 13/11/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddMRIndicadorDTO extends RespuestaDTO {

    private Long idIndProxy;

    private Long idIndicador;

    private Long idMetaResultado;

    private Long indicadorMetaResultado;

    private String denominacion;

    private BigDecimal magnitud;

    private String magnitudString;

    private String periodicidad;

    private String fuente;

    private Long fuenteExterna;

    private String stringFuenteExterna;

    private String estado;

    private Long lineaBase;

    private String stringLineaBase;

    private BigDecimal magnitudLb;

    private String magnitudLbString;

    private Long idArchivo;

    private String lineaBaseDesc;

    private String fechaCreacion;

    private String fechaCreacionPddMrIndicador;

    private String descripcion;

    private String nombre;

    private BigDecimal avance;
}
