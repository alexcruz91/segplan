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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Mr Indicador Seg
 * @author eleal@sumset.com
 * @version 1.0 23/10/20
 */
@Data
@Entity
@Table(name = "SPDD_PDD_MR_INDICADOR_SEG")
public class PddMrIndicadorSeg implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_MR_IND_SEG")
	private Long idMrIndSeg;

	@Basic(optional = false)
	@Column(name = "FECHA_REGISTRO")
	private Date fechaRegistro;

	@Basic(optional = false)
	@Column(name = "FECHA_SEGUIMIENTO")
	private Date fechaSeguimiento;

	@Basic(optional = false)
	@Column(name = "FECHA_CREACION")
	private Date fechaCreacion;

	@Basic(optional = false)
	@Column(name = "PROGRAMACION")
	private BigDecimal programacion;

	@Basic(optional = false)
	@Column(name = "EJECUCION_ACUMULADA")
	private BigDecimal ejecucionAcumulada;

	@Basic(optional = false)
	@Column(name = "OBSERVACIONES")
	private String observaciones;

	@JoinColumn(name = "ID_IND_MR", referencedColumnName = "ID_IND_MR")
	@ManyToOne(optional = false)
	private PddMRIndicador idIndMR;
	
	@Column(name = "AVANCE")
	private BigDecimal avance;
}
