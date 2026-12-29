package co.gov.sdp.spdd.data.model.ip;

import java.io.Serializable;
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

import co.gov.sdp.spdd.data.model.pa.PaAfsPlanificacion;
import co.gov.sdp.spdd.data.model.pa.PaIndicador;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Meta Producto Seg
 * @author Nicolas Zuluaga
 * @version 1.0 30/10/20
 */
@Data
@Entity
@Table(name = "SPDD_PDD_META_PRODUCTO_SEG")
public class PddMetaProductoSeg implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_MP_SEG")
	private Long idMpSeg;

	@Basic(optional = false)
	@Column(name = "RETRASOS")
	private String retrasos;

	@Basic(optional = false)
	@Column(name = "AVANCE")
	private String avance;

	@Basic(optional = false)
	@Column(name = "BENEFICIOS")
	private String beneficios;

	@Basic(optional = false)
	@Column(name = "FECHA_CREACION")
	private Date fechaCreacion;

	@JoinColumn(name = "ID_META_PRODUCTO", referencedColumnName = "ID_META_PRODUCTO")
	@ManyToOne(optional = false)
	private PddMetaProducto idMetaProducto;

	@JoinColumn(name = "ID_PLANIFICACION", referencedColumnName = "ID_PLANIFICACION")
	@ManyToOne(optional = false)
	private PaAfsPlanificacion idPlanificacion;

	@JoinColumn(name = "ID_META_PROD_IND", referencedColumnName = "ID_META_PROD_IND")
	@ManyToOne(optional = false)
	private PddMpIndicador idMetaProdInd;

	@Basic(optional = true)
	@Column(name = "ESTADO_SEGUIMIENTO")
	private Integer estadoSeguimiento;

	@Basic(optional = true)
	@Column(name = "FECHA_CIERRE")
	private Date fechaCierre;

}
