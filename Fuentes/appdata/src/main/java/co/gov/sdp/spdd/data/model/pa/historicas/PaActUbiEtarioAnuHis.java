package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActUbiEtarioAnuHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Etario Anu His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_ETARIO_ANU_HIS")
public class PaActUbiEtarioAnuHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaActUbiEtarioAnuHisID idEtAnual;

	@Basic(optional = false)
	@Column(name = "MAGNITUD")
	private Long magnitud;

	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private Long vigencia;

	@JoinColumn(name = "ID_LS_TIPOLOGIA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsTipologia;

	@JoinColumns({
			@JoinColumn(name = "ID_UBI_ETARIO", referencedColumnName = "ID_UBI_ETARIO"),
			@JoinColumn(name = "VERSION_UBI_ETARIO", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaActUbiEtarioHis idUbiEtario;

	@JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsEtapa;

	@Column(name = "ID_VALIDACION")
	private Long idValidacion;
}
