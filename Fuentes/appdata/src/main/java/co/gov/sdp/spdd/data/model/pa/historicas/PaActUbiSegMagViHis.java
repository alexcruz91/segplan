package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActUbiSegMagViHisID;
import lombok.Data;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Seg Mag Vi His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS")
public class PaActUbiSegMagViHis {

	@EmbeddedId
	private PaActUbiSegMagViHisID idSegMagVig;
	
	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private Long vigencia;
	
	@Basic(optional = true)
	@Column(name = "MAGNITUD_CONT")
	private BigDecimal magnitudCont;
	
	@Basic(optional = true)
	@Column(name = "MAGNITUD_ENT")
	private BigDecimal magnitudEnt;
	
	@Basic(optional = true)
	@Column(name = "RECURSOS")
	private BigDecimal recursos;
	
	@Basic(optional = true)
	@Column(name = "GIROS")
	private BigDecimal giros;
	
	@JoinColumn(name = "ID_LS_CONDICION", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = true)
	private ArgumentoListaSimple idLsCondicion;

	@JoinColumns({
			@JoinColumn(name = "ID_UBI_SEG", referencedColumnName = "ID_UBI_SEG"),
			@JoinColumn(name = "VERSION_SEG_MAG", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaActUbiSegMagHis idUbiSeg;
	
}
