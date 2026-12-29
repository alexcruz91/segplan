package co.gov.sdp.spdd.data.model.pa;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import co.gov.sdp.spdd.data.model.bp.BpProyInvActividad;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Cronograma Tarea Act
 * @author eleal@sumset.com
 * @version 1.0 26/11/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_CRONOGRAMA_TAREA_ACT")
public class PaCronogramaTareaAct {

	private static final long serialVersionUID = 1L;
	
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PA_TAREA_ACT")
	private Long idTareaAct;
	
	@Basic(optional = false)
	@JoinColumn(name = "ID_TAREA", referencedColumnName = "ID_TAREA")
	@ManyToOne(optional = false)
	private PaCronogramaTarea idPaCronogramaTarea;
	
	@Basic(optional = false)
	@JoinColumn(name = "ID_ACTIVIDAD", referencedColumnName = "ID_ACTIVIDAD")
	@ManyToOne(optional = false)
	private BpProyInvActividad idActividad;
}
