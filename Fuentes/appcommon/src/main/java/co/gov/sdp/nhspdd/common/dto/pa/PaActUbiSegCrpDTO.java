package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PaActUbiSegCrp
 *
 * @author José Estevez
 * @version 1.0 16/06/2021
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiSegCrpDTO extends RespuestaDTO {

	private Long consecutivo;
	private Long numeroCRP;
	private String fechaRegistro;
	private String beneficiario;
	private Long numeroCompromiso;
	private String objeto;
	private BigDecimal anulaciones;
	private BigDecimal ajustes;
	private BigDecimal valorNeto;
	private BigDecimal valorGiros;
	private BigDecimal valorCompActividad;
	private BigDecimal valorGirosActividad;


	/**
	 * Metodo constructor que permite la inicializacion de un PaActUbiSegCrpDTO con los datos indicados en la parametrizacion
	 *
	 * @param consecutivo valor para la variable consecutivo
	 * @param numeroCRP valor para la variable numeroCRP
	 * @param fechaRegistro valor para la variable fechaRegistro
	 * @param beneficiario valor para la variable beneficiario
	 * @param numeroCompromiso valor para la variable numeroCompromiso
	 * @param objeto valor para la variable objeto
	 * @param anulaciones valor para la variable anulaciones
	 * @param ajustes valor para la variable ajustes
	 * @param valorNeto valor para la variable valorNeto
	 * @param valorGiros valor para la variable valorGiros
	 * @param valorCompActividad valor para la variable valorCompActividad
	 * @param valorGirosActividad valor para la variable valorGirosActividad
	 */
	@SuppressWarnings("squid:S00107")
	public PaActUbiSegCrpDTO(Long consecutivo, Long numeroCRP, String fechaRegistro, String beneficiario, Long numeroCompromiso, String objeto, BigDecimal anulaciones, BigDecimal ajustes, BigDecimal valorNeto, BigDecimal valorGiros, BigDecimal valorCompActividad, BigDecimal valorGirosActividad) {
		super();
		this.consecutivo = consecutivo;
		this.numeroCRP = numeroCRP;
		this.fechaRegistro = fechaRegistro;
		this.beneficiario = beneficiario;
		this.numeroCompromiso = numeroCompromiso;
		this.objeto = objeto;
		this.anulaciones = anulaciones;
		this.ajustes = ajustes;
		this.valorNeto = valorNeto;
		this.valorGiros = valorGiros;
		this.valorCompActividad = valorCompActividad;
		this.valorGirosActividad = valorGirosActividad;
	}

	/**
	 * Metodo constructor que permite la inicializacion de un PaActUbiSegCrpDTO sin ningun parametro.
	 */
	public PaActUbiSegCrpDTO() {
	}


}
