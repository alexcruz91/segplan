package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.PaActividadAsociada;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaPOAIVActividadHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa POAI V Actividad His
 * @author Freddy Sabogal
 * @version 1.0 28/01/22
 */
@Data
@Entity
@Table(name = "SPDD_PA_POAI_V_ACTIVIDAD_HIS")
public class PaPOAIVActividadHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaPOAIVActividadHisID idPaPOAIVAct;

	@JoinColumns({
			@JoinColumn(name = "ID_PA_POAI_V_PROY", referencedColumnName = "ID_PA_POAI_V_PROY"),
			@JoinColumn(name = "ID_APERTURA_VPROY", referencedColumnName = "ID_APERTURA")
	})
	@ManyToOne(optional = false)
	private PaPOAIVProyectoHis idPaPOAIVProy;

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
