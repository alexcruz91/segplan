package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import co.gov.sdp.spdd.data.model.ip.PddMetaProducto;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubicacion
 * @author eleal@sumset.com
 * @version 1.0 01/06/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBICACION")
public class PaActUbicacion implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PA_UBICACION")
	private Long idPaUbicacion;

	@JoinColumn(name = "COD_TEMATICA", referencedColumnName = "ID_TEMATICA")
	@ManyToOne(optional = false)
	private GeoTematicTx codTematica;

	@Basic(optional = true)
	@Column(name = "COD_LIMIT")
	private Long codLimit;

	@Basic(optional = false)
	@Column(name = "DENOMINACION")
	private String denominacion;

	@JoinColumn(name = "ID_META_PLAN", referencedColumnName = "ID_META_PRODUCTO")
	@ManyToOne(optional = false)
	private PddMetaProducto idMetaPlan;

	@Column(name = "NOMBRE")
	private String nombre;

	@Column(name = "DIRECCION")
	private String direccion;

	@JoinColumn(name = "ID_PA_ACTIVIDAD", referencedColumnName = "ID_PA_ACTIVIDAD")
	@ManyToOne(optional = false)
	private PaActividadAsociada idPaActividad;
	
	@Column(name = "ID_UBIC_COPIA")
	private Long idUbicacionCopia;
	
	@Column(name = "APLICA_TEMA")
	private Long aplicaTema;
	
	@Column(name = "ESTADO")
	private Long estado;
	
	@Column(name = "USUARIO")
	private String usuario;
	

}