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

import co.gov.sdp.spdd.data.model.bp.BpProyInvEtnico;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Etario Grupo
 * @author eleal@sumset.com
 * @version 1.0 01/06/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_ETARIO_GRUPO")
public class PaActUbiEtarioGrupo implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_ET_GRUPO")
	private Long idEtGrupo;

	@JoinColumn(name = "ID_UBI_ETARIO", referencedColumnName = "ID_UBI_ETARIO")
	@ManyToOne(optional = false)
	private PaActUbiEtario idUbiEtario;

	@JoinColumn(name = "ID_ETNICO", referencedColumnName = "ID_ETNICO")
	@ManyToOne(optional = true)
	private BpProyInvEtnico idEtnico;
}
