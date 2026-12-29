package co.gov.sdp.spdd.data.model.pa.historicas;

import java.io.Serializable;

import javax.persistence.*;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.pa.PaActUbiSegPob;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActUbiSegCondHisID;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtaGrupoSeg;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Seg Cond His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_SEG_COND_HIS")
public class PaActUbiSegCondHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaActUbiSegCondHisID idSegCond;

	@Basic(optional = false)
	@Column(name = "CANTIDAD")
	private Long cantidad;

	@JoinColumns({
			@JoinColumn(name = "ID_SEG_POB", referencedColumnName = "ID_SEG_POB"),
			@JoinColumn(name = "VERSION_SEG_POB", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaActUbiSegPobHis idSegPob;

	@JoinColumns({
			@JoinColumn(name = "ID_ET_GRUPO", referencedColumnName = "ID_ET_GRUPO"),
			@JoinColumn(name = "VERSION_ETGRUPO", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaActUbiEtariGrpoHis idEtGrupo;
}
