package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.ip.PddMetaProducto;
import co.gov.sdp.spdd.data.model.pa.GeoLimitTx;
import co.gov.sdp.spdd.data.model.pa.GeoTematicTx;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActUbicacionHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubicacion His
 * @author eleal@sumset.com
 * @version 1.0 15/01/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBICACION_HIS")
public class PaActUbicacionHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaActUbicacionHisID idPaUbicacion;

	@JoinColumn(name = "COD_TEMATICA", referencedColumnName = "ID_TEMATICA")
	@ManyToOne(optional = false)
	private GeoTematicTx codTematica;

	@Basic(optional = true)
	@Column(name = "COD_LIMIT")
	private Long codLimit;

	@Basic(optional = false)
	@Column(name = "DENOMINACION")
	private String denominacion;

	@JoinColumns({
			@JoinColumn(name = "ID_PA_ACTIVIDAD", referencedColumnName = "ID_PA_ACTIVIDAD"),
			@JoinColumn(name = "VERSION_ACT", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaActividadAsociadaHis idPaActividad;

	@JoinColumn(name = "ID_META_PLAN", referencedColumnName = "ID_META_PRODUCTO")
	@ManyToOne(optional = false)
	private PddMetaProducto idMetaPlan;

	@Basic(optional = true)
	@Column(name = "NOMBRE")
	private String nombre;

	@Basic(optional = true)
	@Column(name = "DIRECCION")
	private String direccion;

	@Basic(optional = true)
	@Column(name = "ID_UBIC_COPIA")
	private Long idUbicCopia;

	@JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsEtapa;

	@Basic(optional = true)
	@Column(name = "APLICA_TEMA")
	private Long aplicaTema;

	@Basic(optional = true)
	@Column(name = "META_PLAN")
	private String metaPlan;

	@Basic(optional = true)
	@Column(name = "ESTADO")
	private Long estado;

	@Basic(optional = true)
	@Column(name = "USUARIO")
	private String usuario;

	@Column(name = "ID_VALIDACION")
	private Long idValidacion;

}
