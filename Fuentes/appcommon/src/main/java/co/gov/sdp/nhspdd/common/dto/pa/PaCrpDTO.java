package co.gov.sdp.nhspdd.common.dto.pa;

import java.io.Serializable;
import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaCrp
 *
 * @author José Estevez
 * @version 1.0 19/06/2021
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaCrpDTO extends RespuestaDTO implements Serializable {

	private Long idCrp;

	private Long numeroCRP;

	private String fechaRegistro;

	private String fechaIngreso;

	private String beneficiario;

	private String compromiso;

	private String objeto;

	private BigDecimal anulaciones;

	private BigDecimal ajustes;

	private BigDecimal valorNeto;

	private BigDecimal valorGiros;

	private Long idProyInversion;

	private Long vigencia;

	private Long codigoProyecto;

	private String codigoEntidad;

	private PaCrpActividadSegDTO paCrpActividadSeg;

}
