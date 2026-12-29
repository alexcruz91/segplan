package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa POAI V Actividad
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_POAI_V_ACTIVIDAD")
public class PaPOAIVActividad implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PA_POAI_V_ACT")
	private Long idPaPOAIVAct;

	@JoinColumn(name = "ID_PA_POAI_V_PROY", referencedColumnName = "ID_PA_POAI_V_PROY")
	@ManyToOne(optional = false)
	private PaPOAIVProyecto idPaPOAIVProy;

	@JoinColumn(name = "ID_PA_ACTIVIDAD", referencedColumnName = "ID_PA_ACTIVIDAD")
	@ManyToOne(optional = false)
	private PaActividadAsociada idPaActividad;

	@Basic(optional = false)
	@Column(name = "MAGNITUD")
	private BigDecimal magnitud;

	@Basic(optional = false)
	@Column(name = "RECURSOS")
	private BigDecimal recursos;

	@Basic(optional = false)
	@Column(name = "NOMBRE_ACTIVIDAD")
	private String nombreCompletoActividad;

	@Basic(optional = false)
	@Column(name = "CONSECUTIVO_ACTIVIDAD")
	private Long consecutivoActividad;

}
