package co.gov.sdp.nhspdd.common.dto.pa;

import java.io.Serializable;
import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActUbiEtario
 *
 * @author Freddy Sabogal
 * @version 1.0 05/01/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiEtarioDTO extends RespuestaDTO implements Serializable {

    private Long idUbiEtario;
    private BigDecimal magnitud;
    private Long idPoblacion;
    private Long idPaUbicacion;
    private Long magnitudFichaEBI;
    private BigDecimal magnitudActividad;
    private String resultadoGrupoEtario;
    private String argumentoGrupoEtario;
    private Long idLsEtario;
    private Long idArgumento;
    private Long idPaActividad;
    private String vigencia1;
    private BigDecimal magnitud1;
    private String vigencia2;
    private BigDecimal magnitud2;
    private String vigencia3;
    private BigDecimal magnitud3;
    private String vigencia4;
    private BigDecimal magnitud4;
    private String vigencia5;
    private BigDecimal magnitud5;
    private Long idLsTipologia;
    private String argumentoLsTipologia;
    private String resultadoLsTipologia;
    private Long idProyInv;
    //Si es diferente de 0 consulta las tablas historicas
    private Long idPlanAperturaAnterior;

    private Long vigencia;
}
