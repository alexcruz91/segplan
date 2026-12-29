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
import javax.persistence.OneToOne;
import javax.persistence.Table;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.bp.BpProyInvActividad;
import co.gov.sdp.spdd.data.model.bp.BpProyInvLinea;
import co.gov.sdp.spdd.data.model.bp.BpProyInvMpInd;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPmr;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Actividad Asociada
 * @author eleal@sumset.com
 * @version 1.0 01/06/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACTIVIDAD_ASOCIADA")
public class PaActividadAsociada implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PA_ACTIVIDAD")
	private Long idPaActividad;

	@JoinColumn(name = "ID_LS_TIPO_PROGR", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsTipoProgr;

	@JoinColumn(name = "ID_LS_TIPO_ANUA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsTipoAnua;

	@JoinColumn(name = "ID_LS_POBLACION", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsPoblacion;

	@Basic(optional = false)
	@Column(name = "PONDERACION")
	private Float ponderacion;

	@JoinColumn(name = "ID_PROY_LINEA", referencedColumnName = "ID_PROY_LINEA")
	@ManyToOne
	private BpProyInvLinea idProyLinea;

	@JoinColumn(name = "ID_PROY_PMR", referencedColumnName = "ID_PROY_PMR")
	@ManyToOne
	private BpProyInvPmr idProyPmr;

	@JoinColumn(name = "ID_ACTIVIDAD", referencedColumnName = "ID_ACTIVIDAD")
	@OneToOne(optional = false)
	private BpProyInvActividad idActividad;

	@Column(name = "OBSERVACIONES")
	private String observaciones;

	@JoinColumn(name = "ID_LS_ESTADO", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsEstado;

	@JoinColumn(name = "ID_PROY_INV_IND", referencedColumnName = "ID_PROY_INV_IND")
	@ManyToOne(optional = true)
	private BpProyInvMpInd idProyInvInd;
	
	@Column(name = "JUSTIFICACION")
	@Basic(optional = true)
	private String justificacion;

	@Column(name = "ASOCIADA_REPROGRAMACION")
	@Basic(optional = true)
	private Boolean asociadaReprogramacion;
	
}
