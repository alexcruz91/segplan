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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Nivel Atrib Ppi
 * @author eleal@sumset.com
 * @version 1.0 09/07/20
 */
@Data
@Entity
@Table(name = "SPDD_PDD_NIVEL_ATRIB_PPI")
public class PddNivelAtribPpi {
	
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_NIVEL_PPI")
	private Long idNivelPpi;
	
	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private String vigencia;
	
	@Basic(optional = false)
	@Column(name = "MONTO")
	private BigDecimal monto;
	
	@JoinColumn(name = "ID_ATRIBUTO", referencedColumnName = "ID_ATRIBUTO")
	@ManyToOne(optional = false)
	private PddNivelAtributo idAtributo;
	
	

}
