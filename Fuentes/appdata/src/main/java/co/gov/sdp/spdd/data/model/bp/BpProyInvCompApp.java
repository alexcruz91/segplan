package co.gov.sdp.spdd.data.model.bp;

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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Proy Inv Comp App
 * @author eleal@sumset.com
 * @version 1.0 27/07/20
 */
@Entity
@Table(name="SPDD_BP_PROY_INV_COMP_APP")
@Data
public class BpProyInvCompApp implements Serializable{
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Basic(optional = false)
	@Column(name = "ID_COMP_APP")
	private Long idCompApp;
	
	@Column(name = "CAPEX")
	@Basic(optional = false)
	private BigDecimal capex;
	
	@Column(name = "OPEX")
	@Basic(optional = false)
	private BigDecimal opex;
	
	@Column(name = "PLAZO_INICIAL")
	@Basic(optional = false)
	private Integer plazoInicial;
	
	@JoinColumn(name = "ID_PROY_INVERSION", referencedColumnName = "ID_PROY_INVERSION")
	@ManyToOne(optional = false)
	private BpProyectoInversion idProyInversion;
	

}
