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

import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Crp
 * @author Nicolas Zuluaga
 * @version 1.0 02/02/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_CRP")
public class PaCrp implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_CRP")
	private Long idCrp;

	@Basic(optional = false)
	@Column(name = "NO_CRP")
	private Long numeroCRP;

	@Basic(optional = false)
	@Column(name = "FECHA_REGISTRO")
	private Date fechaRegistro;

	@Basic(optional = false)
	@Column(name = "BENEFICIARIO")
	private String beneficiario;

	@Basic(optional = false)
	@Column(name = "COMPROMISO")
	private String compromiso;

	@Basic(optional = false)
	@Column(name = "OBJETO")
	private String objeto;

	@Basic(optional = false)
	@Column(name = "ANULACIONES")
	private BigDecimal anulaciones;

	@Basic(optional = false)
	@Column(name = "AJUSTES")
	private BigDecimal ajustes;

	@Basic(optional = false)
	@Column(name = "VALOR_NETO")
	private BigDecimal valorNeto;

	@Basic(optional = false)
	@Column(name = "VALOR_GIROS")
	private BigDecimal valorGiros;

	@JoinColumn(name = "ID_PROY_INVERSION", referencedColumnName = "ID_PROY_INVERSION")
	@ManyToOne(optional = false)
	private BpProyectoInversion idProyInversion;

	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private Long vigencia;

	@Basic(optional = false)
	@Column(name = "UNIDAD")
	private Long unidad;

	@Basic(optional = false)
	@Column(name = "FECHA_DESDE")
	private Date fechaDesde;

	@Basic(optional = false)
	@Column(name = "FECHA_HASTA")
	private Date fechaHasta;

	@Basic(optional = false)
	@Column(name = "FECHA_CORTE")
	private Date fechaCorte;

	@Basic(optional = false)
	@Column(name = "CODPROYECTO")
	private String codigoProyecto;

	@Basic(optional = false)
	@Column(name = "DESCRIPCION")
	private String descripcion;

	@Basic(optional = false)
	@Column(name = "CODIGO_ENTIDAD")
	private String codigoEntidad;
}
