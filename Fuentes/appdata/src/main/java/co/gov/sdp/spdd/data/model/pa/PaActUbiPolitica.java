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

import co.gov.sdp.spdd.data.model.bp.BpProyInvPolitica;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Politica
 * @author eleal@sumset.com
 * @version 1.0 01/06/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_POLITICA")
public class PaActUbiPolitica implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_UBI_POL")
	private Long idUbiPol;

	@JoinColumn(name = "ID_PROY_POLITICA", referencedColumnName = "ID_PROY_POLITICA")
	@ManyToOne(optional = false)
	private BpProyInvPolitica idProyPolitica;

	@JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION")
	@ManyToOne(optional = false)
	private PaActUbicacion idPaUbicacion;

	@Column(name = "VERSION_ORIGEN")
	private Long versionOrigen;
}
