package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.PaActUbicacion;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaPOAIVUbicacionHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa POAI V Ubicacion His
 * @author Freddy Sabogal
 * @version 1.0 28/01/22
 */
@Data
@Entity
@Table(name = "SPDD_PA_POAI_V_UBICACION_HIS")
public class PaPOAIVUbicacionHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaPOAIVUbicacionHisID idPaPOAIVUbi;

	@JoinColumns({
			@JoinColumn(name = "ID_PA_POAI_V_ACT", referencedColumnName = "ID_PA_POAI_V_ACT"),
			@JoinColumn(name = "ID_APERTURA_VACT", referencedColumnName = "ID_APERTURA")
	})
	@ManyToOne(optional = false)
	private PaPOAIVActividadHis idPaPOAIVAct;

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
