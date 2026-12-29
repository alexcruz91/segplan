package co.gov.sdp.spdd.data.model.pa;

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

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Seg Mag Vig
 * @author Nicolas Zuluaga
 * @version 1.0 03/02/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_SEG_MAG_VIG")
public class PaActUbiSegMagVig {

	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_SEG_MAG_VIG")
	public Long idSegMagVig;
	
	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	public Long vigencia;
	
	@Basic(optional = true)
	@Column(name = "MAGNITUD_CONT")
	public BigDecimal magnitudCont;
	
	@Basic(optional = true)
	@Column(name = "MAGNITUD_ENT")
	public BigDecimal magnitudEnt;
	
	@Basic(optional = true)
	@Column(name = "RECURSOS")
	public BigDecimal recursos;
	
	@Basic(optional = true)
	@Column(name = "GIROS")
	public BigDecimal giros;
	
	@JoinColumn(name = "ID_LS_CONDICION", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = true)
	public ArgumentoListaSimple idLsCondicion;
	
	@JoinColumn(name = "ID_UBI_SEG", referencedColumnName = "ID_UBI_SEG")
	@ManyToOne(optional = false)
	public PaActUbiSegMag idUbiSeg;
	
}
