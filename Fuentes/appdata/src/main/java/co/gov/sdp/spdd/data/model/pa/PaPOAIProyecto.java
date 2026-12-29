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

import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa POAI Proyecto
 * @author Nicolas Zuluaga
 * @version 1.0 25/11/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_POAI_PROYECTO")
public class PaPOAIProyecto implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_POAI_PROYECTO")
	private Long idPOAIProyecto;

	@Basic(optional = false)
	@Column(name = "ESTADO")
	private Long estado;

	@JoinColumn(name = "ID_PROY_INVERSION", referencedColumnName = "ID_PROY_INVERSION")
	@ManyToOne(optional = false)
	private BpProyectoInversion idProyInversion;

	@Basic(optional = true)
	@Column(name = "VIGENCIA")
	private Long vigencia;
}