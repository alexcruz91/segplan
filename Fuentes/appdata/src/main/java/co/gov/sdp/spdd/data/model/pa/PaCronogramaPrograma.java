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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Cronograma Programa
 * @author eleal@sumset.com
 * @version 1.0 02/12/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_CRONOGRAMA_PROGRAMA")
public class PaCronogramaPrograma {
	
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PROGRAMACION")
	private Long idProgramacion;
	
	@Basic(optional = false)
	@Column(name = "mes")
	private Long mes;
	
	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private Long vigencia;
	
	@Basic(optional = false)
	@Column(name = "VALOR")
	private Float valor;
	
	@JoinColumn(name = "ID_TAREA", referencedColumnName = "ID_TAREA")
	@ManyToOne(optional = false)
	private PaCronogramaTarea idTarea;

}
