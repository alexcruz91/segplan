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
import javax.persistence.NamedStoredProcedureQueries;
import javax.persistence.NamedStoredProcedureQuery;
import javax.persistence.ParameterMode;
import javax.persistence.StoredProcedureParameter;
import javax.persistence.Table;

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa POAI Inconsistencia
 * @author Nicolas Zuluaga
 * @version 1.0 25/11/20
 */
@Data
@Entity
@NamedStoredProcedureQueries({
	@NamedStoredProcedureQuery(name = "sp_spdd_inconsistencia_poai", procedureName = "sp_spdd_inconsistencia_poai", parameters = {
			@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idproyinversion", type = Long.class),
			@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_codigoentidad", type = String.class),
			@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idpdd", type = Long.class),
			@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_vigencia", type = Long.class),
			@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_primera_ejecucion", type = Integer.class)}) })
@Table(name = "SPDD_PA_POAI_INCONSISTENCIA")
public class PaPOAIInconsistencia implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_INCONSISTENCIA")
	private Long idInconsistencia;

	@Basic(optional = false)
	@Column(name = "CONSECUTIVO")
	private Long consecutivo;

	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private Long vigencia;

	@Basic(optional = false)
	@Column(name = "DESCRIPCION")
	private String descripcion;

	@JoinColumn(name = "ID_POAI_PROYECTO", referencedColumnName = "ID_POAI_PROYECTO")
	@ManyToOne(optional = false)
	private PaPOAIProyecto idPOAIProyecto;

	/**
	 * Metodo que permite establecer el consecutivo y la descripcion
	 * @param consecutivo   Long que representa el consecutivo a consultar
	 * @param descripcion   String que representa el descripcion a consultar
	 */
	public PaPOAIInconsistencia(Long consecutivo, String descripcion) {
		this.consecutivo = consecutivo;
		this.descripcion = descripcion;
	}

	/**
	 * Metodo que permite establecer el consecutivo y la descripcion
	 */
	public PaPOAIInconsistencia() {
	}
}
