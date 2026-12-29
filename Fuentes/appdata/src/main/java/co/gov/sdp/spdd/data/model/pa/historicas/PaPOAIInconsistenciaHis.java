package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.id.PaPOAIInconsistenciaHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa POAI Inconsistencia His
 * @author Freddy Sabogal
 * @version 1.0 28/01/22
 */
@Data
@Entity
@Table(name = "SPDD_PA_POAI_INCONSISTENCI_HIS")
public class PaPOAIInconsistenciaHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaPOAIInconsistenciaHisID idInconsistencia;

	@Basic(optional = false)
	@Column(name = "CONSECUTIVO")
	private Long consecutivo;

	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private Long vigencia;

	@Basic(optional = false)
	@Column(name = "DESCRIPCION")
	private String descripcion;

	@JoinColumns({
			@JoinColumn(name = "ID_POAI_PROYECTO", referencedColumnName = "ID_POAI_PROYECTO"),
			@JoinColumn(name = "ID_APERTURA_POAI_PROY", referencedColumnName = "ID_APERTURA")
	})
	@ManyToOne(optional = false)
	private PaPOAIProyectoHis idPOAIProyecto;

	/**
	 * Metodo que permite establecer el consecutivo y la descripcion
	 * @param consecutivo   Long que representa el consecutivo a consultar
	 * @param descripcion   String que representa el descripcion a consultar
	 */
	public PaPOAIInconsistenciaHis(Long consecutivo, String descripcion) {
		this.consecutivo = consecutivo;
		this.descripcion = descripcion;
	}

	/**
	 * Metodo que permite establecer el consecutivo y la descripcion
	 */
	public PaPOAIInconsistenciaHis() {
	}
}
