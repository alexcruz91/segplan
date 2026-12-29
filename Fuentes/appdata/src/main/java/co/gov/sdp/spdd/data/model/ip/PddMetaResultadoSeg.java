package co.gov.sdp.spdd.data.model.ip;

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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Meta Resultado Seg
 * @author eleal@sumset.com
 * @version 1.0 23/10/20
 */
@Data
@Entity
@Table(name = "SPDD_PDD_META_RESULTADO_SEG")
public class PddMetaResultadoSeg implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PDD_MR_SEG")
	private Long idPddMrSeg;

	@Basic(optional = false)
	@Column(name = "FECHA_REPORTE")
	private Date fechaReporte;

	@Basic(optional = false)
	@Column(name = "FECHA_CREACION")
	private Date fechaCreacion;

	@Basic(optional = false)
	@Column(name = "MAGNITUD")
	private Long magnitud;

	@Basic(optional = false)
	@Column(name = "AVANCE")
	private BigDecimal avance;

	@Basic(optional = false)
	@Column(name = "ANALISIS")
	private String analisis;

	@JoinColumn(name = "ID_META_RESULTADO", referencedColumnName = "ID_META_RESULTADO")
	@ManyToOne(optional = false)
	private PddMetaResultado idMetaResultado;
}
