package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.pa.PaCrp;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaCrpActividadSegHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Crp Actividad Seg His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_CRP_ACTIVIDAD_SEG_HIS")
public class PaCrpActividadSegHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaCrpActividadSegHisID idCrpSeg;

	@Basic(optional = true)
	@Column(name = "COMPROMISOS")
	private BigDecimal compromisos;

	@Basic(optional = true)
	@Column(name = "GIROS")
	private BigDecimal giros;

	@JoinColumn(name = "ID_CRP", referencedColumnName = "ID_CRP")
	@ManyToOne(optional = false)
	private PaCrp idCrp;

	@JoinColumns({
			@JoinColumn(name = "ID_PA_ACTIVIDAD", referencedColumnName = "ID_PA_ACTIVIDAD"),
			@JoinColumn(name = "VERSION_ACT", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaActividadAsociadaHis idPaActividad;

}
