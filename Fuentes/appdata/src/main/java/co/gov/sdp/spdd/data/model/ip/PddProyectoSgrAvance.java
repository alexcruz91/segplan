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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Proyecto Sgr Avance
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/20
 */
@Data
@Entity
@Table(name = "SPDD_PDD_PROYECTO_SGR_AVANCE")
public class PddProyectoSgrAvance implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_SGR_AVANCE")
	private Long idSgrAvance;

	@Basic(optional = false)
	@Column(name = "APORTE")
	private BigDecimal aporte;

	@Basic(optional = false)
	@Column(name = "OBSERVACIONES")
	private String observaciones;

	@Basic(optional = false)
	@Column(name = "FECHA_REPORTE")
	private Date fechaReporte;

	@Basic(optional = false)
	@Column(name = "FECHA_CREACION")
	private Date fechaCreacion;

	@JoinColumn(name = "ID_PROY_SGR", referencedColumnName = "ID_PROY_SGR")
	@ManyToOne
	private PddProyectoSgr idProySgr;

}
