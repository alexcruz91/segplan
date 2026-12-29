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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Crp Actividad Seg
 * @author eleal@sumset.com
 * @version 1.0 04/09/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_CRP_ACTIVIDAD_SEG")
public class PaCrpActividadSeg implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_CRP_SEG")
	private Long idCrpSeg;

	@Basic(optional = true)
	@Column(name = "COMPROMISOS")
	private BigDecimal compromisos;

	@Basic(optional = true)
	@Column(name = "GIROS")
	private BigDecimal giros;

	@Basic(optional = false)
	@JoinColumn(name = "ID_CRP", referencedColumnName = "ID_CRP")
	@ManyToOne(optional = false)
	private PaCrp idCrp;

	@Basic(optional = false)
	@JoinColumn(name = "ID_PA_ACTIVIDAD", referencedColumnName = "ID_PA_ACTIVIDAD")
	@ManyToOne(optional = false)
	private PaActividadAsociada idPaActividad;

}
