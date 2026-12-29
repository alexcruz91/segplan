package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.bp.BpProyInvEtnico;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActUbiEtariGrpoHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Etari Grpo His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_ETARI_GRPO_HIS")
public class PaActUbiEtariGrpoHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaActUbiEtariGrpoHisID idEtGrupo;

	@JoinColumns({
			@JoinColumn(name = "ID_UBI_ETARIO", referencedColumnName = "ID_UBI_ETARIO"),
			@JoinColumn(name = "VERSION_UBI_ETARIO", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaActUbiEtarioHis idUbiEtario;

	@JoinColumn(name = "ID_ETNICO", referencedColumnName = "ID_ETNICO")
	@ManyToOne(optional = true)
	private BpProyInvEtnico idEtnico;

	@JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsEtapa;

	@Column(name = "ID_VALIDACION")
	private Long idValidacion;
}
