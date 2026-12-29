package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanificacion;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActUbiSegMagHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Seg Mag His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_SEG_MAG_HIS")
public class PaActUbiSegMagHis implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaActUbiSegMagHisID idUbiSeg;

	@JoinColumns({
			@JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION"),
			@JoinColumn(name = "VERSION_UBI", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaActUbicacionHis idPaUbicacion;
	
	@Basic(optional = true)
	@Column(name = "OBSERVACION")
	private String observacion;
	
	@Basic(optional = true)
	@Column(name = "MAGNITUD_CONT")
	private BigDecimal magnitudCont;
	
	@Basic(optional = true)
	@Column(name = "COMPROMISO")
	private BigDecimal compromiso;
	
	@Basic(optional = true)
	@Column(name = "GIRO")
	private BigDecimal giros;
	
	@Basic(optional = true)
	@Column(name = "YEAR_FINANCIACION")
	private Long yearFinanciacion;

	@JoinColumn(name = "ID_PLANIFICACION", referencedColumnName = "ID_PLANIFICACION")
	@ManyToOne(optional = false)
	private PaAfsPlanificacion idPlanificacion;
	
}
