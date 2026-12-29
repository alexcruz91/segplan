package co.gov.sdp.spdd.data.model.pa.historicas;

import java.io.Serializable;

import javax.persistence.*;

import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaPOAIProyectoHisID;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa POAI Proyecto His
 * @author Freddy Sabogal
 * @version 1.0 28/01/22
 */
@Data
@Entity
@Table(name = "SPDD_PA_POAI_PROYECTO_HIS")
public class PaPOAIProyectoHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaPOAIProyectoHisID idPOAIProyecto;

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