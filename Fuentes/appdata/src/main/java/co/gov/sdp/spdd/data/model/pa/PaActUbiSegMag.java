package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Seg Mag
 * @author Nicolas Zuluaga
 * @version 1.0 18/01/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_SEG_MAG")
public class PaActUbiSegMag implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_UBI_SEG")
	private Long idUbiSeg;
	
	@JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION")
	@ManyToOne(optional = false)
	private PaActUbicacion idPaUbicacion;
	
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
