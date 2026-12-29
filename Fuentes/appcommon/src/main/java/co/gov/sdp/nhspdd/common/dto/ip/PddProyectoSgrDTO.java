package co.gov.sdp.nhspdd.common.dto.ip;

import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PddProyectoSgr
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddProyectoSgrDTO extends RespuestaDTO {

	private Long idProySgr;

	private String codigoSgr;

	private String fechaReporte;

	private String tipoOcad;

	private String region;

	private String departamento;

	private String entidadA;

	private String entidadB;

	private String sector;

	private String subsector;

	private String nombreBPIn;

	private String codigoBPIn;

	private Long plazo;

	private String acuerdo;

	private String fechaAprobacion;

	private String estado;

	private String contratado;

	private BigDecimal valorSGR;

	private BigDecimal valorB;

	private BigDecimal valorOtros;

	private BigDecimal valorOtras;

	private BigDecimal valorTotal;

	private BigDecimal avanceFisico;

	private BigDecimal avance;

	private BigDecimal valorPagos;

	private Long idAtributo;

	private Long idArchivo;

	private Long idPlanDesarrollo;

}
