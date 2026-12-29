package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;

import javax.persistence.*;

import co.gov.sdp.spdd.data.model.bp.BpProyInvGrupo;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtaGrupoSeg;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Seg Cond
 * @author Nicolas Zuluaga
 * @version 1.0 03/09/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_SEG_COND")
public class PaActUbiSegCond implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_SEG_COND")
	private Long idSegCond;

	@Basic(optional = false)
	@Column(name = "CANTIDAD")
	private Long cantidad;

	@JoinColumn(name = "ID_SEG_POB", referencedColumnName = "ID_SEG_POB")
	@ManyToOne(optional = false)
	private PaActUbiSegPob idSegPob;

	@JoinColumns({
			@JoinColumn(name = "ID_ET_GRUPO", referencedColumnName = "ID_ET_GRUPO"),
			@JoinColumn(name = "VERSION_ETAGRUPO_SEG", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaActUbiEtaGrupoSeg idEtGrupo;
}
