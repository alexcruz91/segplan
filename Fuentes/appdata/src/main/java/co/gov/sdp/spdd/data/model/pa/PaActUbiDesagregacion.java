package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Desagregacion
 * @author eleal@sumset.com
 * @version 1.0 01/06/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_DESAGREGACION")
public class PaActUbiDesagregacion implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_DESAGREGA_ANUA")
	private Long idDesagregaAnua;

	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private Long vigencia;

	@Basic(optional = true)
	@Column(name = "MAGNITUD")
	private BigDecimal magnitud;

	@Basic(optional = true)
	@Column(name = "RECURSOS")
	private BigDecimal recursos;

	@JoinColumn(name = "ID_DESAGREGA", referencedColumnName = "ID_DESAGREGA")
	@ManyToOne(optional = false)
	private PaActUbiDesagregaAnua idDesagrega;
}
