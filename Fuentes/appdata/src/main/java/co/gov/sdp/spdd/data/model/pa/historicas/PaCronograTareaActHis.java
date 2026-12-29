package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.bp.BpProyInvActividad;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaCronograTareaActHisID;
import lombok.Data;

import javax.persistence.*;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Cronogra Tarea Act His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_CRONOGRA_TAREA_ACT_HIS")
public class PaCronograTareaActHis {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaCronograTareaActHisID idTareaAct;

	@JoinColumns({
			@JoinColumn(name = "ID_TAREA", referencedColumnName = "ID_TAREA"),
			@JoinColumn(name = "VERSION_TAREA", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaCronogramaTareaHis idPaCronogramaTarea;
	
	@Basic(optional = false)
	@JoinColumn(name = "ID_ACTIVIDAD", referencedColumnName = "ID_ACTIVIDAD")
	@ManyToOne(optional = false)
	private BpProyInvActividad idActividad;

	@JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsEtapa;

	@Column(name = "ID_VALIDACION")
	private Long idValidacion;
}
