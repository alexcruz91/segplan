package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PddTechoHacienda
 *
 * @author Nicolas Zuluaga
 * @version 1.0 21/12/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddTechoHaciendaDTO extends RespuestaDTO implements Serializable {


    private static final long serialVersionUID = 1L;

    private Long idTecho;
    private String vigencia;
    private BigDecimal recursos;
    private String strRecursos;
    private Long idTecho1;
    private String vigencia1;
    private BigDecimal recursos1;
    private String strRecursos1;
    private Long idTecho2;
    private String vigencia2;
    private BigDecimal recursos2;
    private String strRecursos2;
    private Long idTecho3;
    private String vigencia3;
    private BigDecimal recursos3;
    private String strRecursos3;
    private Long idTecho4;
    private String vigencia4;
    private BigDecimal recursos4;
    private String strRecursos4;
    private Long idTecho5;
    private String vigencia5;
    private BigDecimal recursos5;
    private String strRecursos5;
    private BigDecimal total;
    private String strTotal;
    private String codigoEntidad;
    private Long idPlanDesarrollo;
    private String nombreEntidad;
    private Long idLsEstadoPlan;


}
