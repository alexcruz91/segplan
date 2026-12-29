package co.gov.sdp.spdd.data.model.ip;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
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

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Meta Producto
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Data
@Entity
@Table(name = "SPDD_PDD_META_PRODUCTO")
public class PddMetaProducto implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_META_PRODUCTO")
	private Long idMetaProducto;

	@Basic(optional = false)
	//@Column(name = "MAGNITUD", precision = 20, scale = 2)
	private BigDecimal magnitud;

	@Basic(optional = false)
	@Column(name = "COMPLEMENTO")
	private String complemento;

	@Column(name = "META_PDD")
	private Long metaPdd;

	@Column(name = "OBSERVACIONES")
	private String observaciones;

	@Column(name = "ES_FORMULACION")
	private Long esFormulacion;

	@Column(name = "BLOQUEA_PPI")
	private Long bloqueaPpi;

	@Column(name = "PONDERACION")
	private Float ponderacion;

	@Column(name = "SUM_POND")
	private BigDecimal sumPond;
	
	@Column(name = "ACTIVA")
	private Long activa;

	@JoinColumn(name = "ID_LS_VERBO", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsVerbo;

	@JoinColumn(name = "ID_LS_UNIDAD_MEDIDA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsUnidadMedida;

	@JoinColumn(name = "ID_LS_TIPO_ANUALIZACION", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsTipoAnualizacion;

	@JoinColumn(name = "ID_LS_ESTADO", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne
	private ArgumentoListaSimple idLsEstado;

	@JoinColumn(name = "ID_META_RESULTADO", referencedColumnName = "ID_META_RESULTADO")
	@ManyToOne(optional = false)
	private PddMetaResultado idMetaResultado;

	@Column(name = "FECHA_CREACION")
	private Date fechaCreacion;
	
	@Column(name = "ES_PDL")
	private Long esPdl;
	
	@JoinColumn(name = "ID_PDD_MR_PDL", referencedColumnName = "ID_PDD_MR_PDL")
	@ManyToOne
	private PddMrPdl idPddMrPdl;
	
	@Column(name = "ES_PDD")
	private Long esPdd;

}
