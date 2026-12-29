package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.ip.Pdl;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Afs Planificacion
 * @author eleal@sumset.com
 * @version 1.0 08/10/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_AFS_PLANIFICACION")
public class PaAfsPlanificacion implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PLANIFICACION")
	private Long idPlanificacion;

	@JoinColumn(name = "ID_LS_TIPO_PLAN", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = true)
	private ArgumentoListaSimple idLsTipoPlan;

	@JoinColumn(name = "ID_LS_PROCESO", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = true)
	private ArgumentoListaSimple idLsProceso;

	@Basic(optional = false)
	@Column(name = "FECHA_REPORTE")
	private Date fechaReporte;

	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private Long vigencia;

	@Basic(optional = false)
	@Column(name = "CONSECUTIVO")
	private Long consecutivo;

	@Basic(optional = false)
	@Column(name = "FECHA_INICIO_EAL")
	private Date fechaInicioEal;

	@Basic(optional = false)
	@Column(name = "HORA_INICIO_EAL")
	private String horaInicioEal;

	@Basic(optional = false)
	@Column(name = "FECHA_FINAL_EAL")
	private Date fechaFinalEal;

	@Basic(optional = false)
	@Column(name = "HORA_FINAL_EAL")
	private String horaFinalEal;

	@Basic(optional = false)
	@Column(name = "AL_MEDIA_EAL")
	private Long alMediaEal;

	@Basic(optional = false)
	@Column(name = "AL_ALTA_EAL")
	private Long alAltaEal;

	@Column(name = "LIMITE_DEVOLUCION")
	private Long limiteDevolucion;

	@JoinColumn(name = "ID_LS_TIPO_SEGUIMIENTO", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne
	private ArgumentoListaSimple idLsTipoSeguimiento;

	@Column(name = "OBSERVACIONES")
	private String observaciones;

	@Column(name = "DESCRIPCION")
	private String descripcion;

	@JoinColumn(name = "ID_PLAN_DESARROLLO", referencedColumnName = "ID_PLAN_DESARROLLO")
	@ManyToOne
	private Pdd idPlanDesarrollo;

	@JoinColumn(name = "ID_PLAN_LOCAL", referencedColumnName = "ID_PLAN_LOCAL")
	@ManyToOne
	private Pdl idPlanLocal;
	
	@Basic(optional = false)
	@Column(name = "FECHA_INICIO_SDP")
	private Date fechaInicioSdp;

	@Basic(optional = false)
	@Column(name = "HORA_INICIO_SDP")
	private String horaInicioSdp;

	@Basic(optional = false)
	@Column(name = "FECHA_FINAL_SDP")
	private Date fechaFinalSdp;

	@Basic(optional = false)
	@Column(name = "HORA_FINAL_SDP")
	private String horaFinalSdp;

	@Basic(optional = false)
	@Column(name = "FECHA_INICIO_N2")
	private Date fechaInicioN2	;

	@Column(name = "HORA_INICIO_N2")
	private String horaInicioN2;

	@Column(name = "FECHA_FIN_N2")
	private Date fechaFinN2;

	@Column(name = "HORA_FIN_N2")
	private String horaFinN2;

	@Column(name = "AL_MEDIA_N2")
	private Long alMediaN2;

	@Column(name = "AL_ALTA_N2")
	private Long alAltaN2;

	@Column(name = "TRASPASO_SUMA_REPRO")
	private boolean traspasoSumaRepro;

	@Column(name = "TRASPASO_VC")
	private boolean traspasoVC;
}
