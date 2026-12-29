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
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.bp.BpProyInvActividad;
import co.gov.sdp.spdd.data.model.bp.BpProyInvLinea;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Cronograma Tarea
 * @author eleal@sumset.com
 * @version 1.0 21/10/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_CRONOGRAMA_TAREA")
public class PaCronogramaTarea implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_TAREA")
	private Long idTarea;

	@Basic(optional = false)
	@Column(name = "CODIGO")
	private Long codigo;

	@JoinColumn(name = "ID_PA_CRONOGRAMA", referencedColumnName = "ID_PA_CRONOGRAMA")
	@ManyToOne(optional = false)
	private PaCronograma idPaCronograma;

	@JoinColumn(name = "ID_TAREA_PADRE", referencedColumnName = "ID_TAREA")
	@ManyToOne(optional = true)
	private PaCronogramaTarea idTareaPadre;

	@Basic(optional = true)
	@Column(name = "PONDERACION")
	private BigDecimal ponderacion;

	@JoinColumn(name = "ID_LS_TIPO_TAREA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = true)
	private ArgumentoListaSimple idLsTipoTarea;

	@Basic(optional = true)
	@Column(name = "HITO")
	private Long hito;

	@Basic(optional = true)
	@Column(name = "DESCRIPCION")
	private String descripcion;

	@JoinColumn(name = "ID_LS_ESTADO_TAREA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = true)
	private ArgumentoListaSimple idLsEstadoTarea;

	@Basic(optional = true)
	@Column(name = "LOGRO")
	private Long logro;

	@Basic(optional = true)
	@Column(name = "ACTIVIDAD")
	private Long actividad;

}
