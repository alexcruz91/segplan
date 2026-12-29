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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa POAI V Ubicacion
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_POAI_V_UBICACION")
public class PaPOAIVUbicacion implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PA_POAI_V_UBI")
	private Long idPaPOAIVUbi;

	@JoinColumn(name = "ID_PA_POAI_V_ACT", referencedColumnName = "ID_PA_POAI_V_ACT")
	@ManyToOne(optional = false)
	private PaPOAIVActividad idPaPOAIVAct;

	@JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION")
	@ManyToOne(optional = false)
	private PaActUbicacion idPaUbicacion;

	@Basic(optional = false)
	@Column(name = "MAGNITUD")
	private BigDecimal magnitud;

	@Basic(optional = false)
	@Column(name = "RECURSOS")
	private BigDecimal recursos;

}
