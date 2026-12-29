package co.gov.sdp.spdd.data.model.ip;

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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Mp Entidad Pot Anualiza
 * @author eleal@sumset.com
 * @version 1.0 02/07/20
 */
@Data
@Entity
@Table(name = "SPDD_PDD_MP_ENT_POT_ANUALIZA")
public class PddMpEntidadPotAnualiza {
	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_ANUALIZA_POT")
	private Long idAnualizaPot;
	
	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private String vigencia;
	
	@Basic(optional = false)
	@Column(name = "RECURSOS")
	private BigDecimal recursos;
	
	@JoinColumn(name = "ID_MP_ENT_POT", referencedColumnName = "ID_MP_ENT_POT")
	@ManyToOne(optional = false)
	private PddMpEntidadPot idMpEntPot;

}
