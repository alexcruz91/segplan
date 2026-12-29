package co.gov.sdp.spdd.data.model.afs;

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
import javax.validation.constraints.Size;

import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.ip.PddNivelAtributo;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Informacion Presupuestal
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Data
@Entity
@Table(name = "SPDD_INFORMACION_PRESUPUESTAL")
public class InformacionPresupuestal implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Basic(optional = false)
	@Column(name = "ID_INFO_PRESUPUESTAL")
	private Long idInfoPresupuestal;
	
	@JoinColumn(name = "ID_PLAN_DESARROLLO", referencedColumnName = "ID_PLAN_DESARROLLO")
	@ManyToOne(optional = false)
	private Pdd idPlanDesarrollo;

	@Column(name = "YEAR")
	private Long year;

	@Column(name = "MES")
	private Long mes;

	@JoinColumn(name = "CODIGO_DISTRITAL", referencedColumnName = "CODIGO_ENTIDAD")
	@ManyToOne(optional = true)
	private Entidad codigoDistrital;

//	@JoinColumn(name = "CODIGO_PROYECTO", referencedColumnName = "ID_PROY_INVERSION")
//	@ManyToOne(optional = true)
//	private BpProyectoInversion idProyInversion;
	
	@Column(name = "CODIGO_PROYECTO")
	private Long codigoProyecto;
//
//	@Column(name = "NOMBRE_PROYECTO")
//	private String nombreProyecto;

	@Column(name = "EJECUCION_VIGENCIA")
	private BigDecimal ejecucionVigencia;

	@Column(name = "GIROS_VIGENCIA")
	private BigDecimal girosVigencia;

	@Column(name = "RECURSOS_SUSPENDIDOS")
	private BigDecimal recursosSuspendidos;

	@Column(name = "CONSTITUCION_RESERVA")
	private BigDecimal constitucionReserva;

	@Column(name = "APROPIACION_RESERVA")
	private BigDecimal apropiacionReserva;

	@Column(name = "APROPIACION_DEFINITIVA")
	private BigDecimal apropiacionDefinitiva;

	@Column(name = "EJECUCION_GIRO_RESERVAS")
	private BigDecimal ejecucionGiroReservas;

	@Column(name = "CODIGO_CLASIF_PRESUPUESTAL")
	private String codigoClasifPresupuestal;

	@Column(name = "CODIGO_INTERNO")
	private Long codigoInterno;

	@Column(name = "ORIGEN")
	private String origen;
	
	@JoinColumn(name = "ID_ARCHIVO", referencedColumnName = "ID_ARCHIVO")
	@ManyToOne(optional = true)
	private ArchivoProcesado idArchivo;

	@JoinColumn(name = "CODIGO_N3", referencedColumnName = "ID_ATRIBUTO")
	@ManyToOne(optional = true)
	private PddNivelAtributo codigoN3;
	
	@Column(name = "UNIDAD_EJECUTORA")
	private String unidadEjecutora;
	
//	@JoinColumn(name = "ID_PROY_INVERSION", referencedColumnName = "ID_PROY_INVERSION")
//	@ManyToOne(optional = false)
//	private BpProyectoInversion idProyInversion;

}
