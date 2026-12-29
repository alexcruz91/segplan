package co.gov.sdp.spdd.data.model.ip;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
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

import co.gov.sdp.spdd.data.model.afs.ArchivoProcesado;
import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Indicador
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Data
@Entity
@Table(name = "SPDD_PDD_INDICADOR")
public class PddIndicador implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_INDICADOR")
	private Long idIndicador;

	@Basic(optional = false)
	@Column(name = "NOMBRE")
	private String nombre;

	@Column(name = "TIPO")
	private String tipo;

	@Basic(optional = false)
	@Column(name = "LINEA_BASE_DESC")
	private String lineaBaseDesc;

	@Basic(optional = false)
	@Column(name = "FUENTE")
	private String fuente;

	@Column(name = "YEAR_LINEA_BASE")
	private String yearLineaBase;

	@Column(name = "INFORMACION_SOPORTE")
	private String informacionSoporte;

	@Column(name = "LINEA_BASE")
	private Long lineaBase;

	@Column(name = "MAGNITUD_LB",  precision = 20, scale = 2)
	private BigDecimal magnitudLb;

	//@Column(name = "MAGNITUD_LB",  precision = 20, scale = 2)
	private BigDecimal magnitud;

	@Column(name = "PERIODICIDAD")
	private String periodicidad;

	@JoinColumn(name = "ID_LS_ESTADO", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne
	private ArgumentoListaSimple idLsEstado;

	@Column(name = "FUENTE_EXTERNA")
	private Long fuenteExterna;

	@JoinColumn(name = "ID_ARCHIVO", referencedColumnName = "ID_ARCHIVO")
	@ManyToOne
	private ArchivoProcesado idArchivo;

	@Column(name = "FECHA_CREACION")
	private Date fechaCreacion;

	@JoinColumn(name = "ID_LS_AGREGACION", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne
	private ArgumentoListaSimple idLsAgregacion;

	@Column(name = "PONDERACION")
	private Float ponderacion;

	@Column(name = "COD_POLITICA")
	private Long codPolitica;

	@Column(name = "POLITICA")
	private String politica;

	@JoinColumn(name = "ID_PLAN_DESARROLLO", referencedColumnName = "ID_PLAN_DESARROLLO")
	@ManyToOne
	private Pdd idPlanDesarrollo;

	@Column(name = "ORIGEN")
	private String origen;

	@Column(name = "DESCRIPCION")
	private String descripcion;

	@Column(name = "UNIDAD_DE_MEDIDA")
	private String unidadMedida;

	@Column(name = "URL_HV")
	private String urlHv;

	@Column(name = "COD_OBJETIVO")
	private Long codObjetivo;

	@Column(name = "OBJETIVO")
	private String objetivo;

	@Column(name = "COD_OBESP")
	private Long codObEsp;

	@Column(name = "ESPECIFICO")
	private String especifico;

	@Column(name = "COD_ESTRATEGIA")
	private Long codEstrategia;

	@Column(name = "ESTRATEGIA")
	private String estrategia;

	@Column(name = "COD_META")
	private Long codMeta;

	@Column(name = "NOMBRE_META")
	private String nombreMeta;

	@Column(name = "COD_INDICADOR")
	private Long codIndicador;

	@Column(name = "COD_DESCRIP_IND")
	private Long codDescripInd;

	@Column(name = "META_INTERMEDIA")
	private Long metaIntermedia;

	@Column(name = "ANIO_META_INT")
	private Long anioMetaInt;

	@Column(name = "META_PROYECTADA")
	private Long metaProyectada;

	@Column(name = "ANIO_META_PROYECTADA")
	private Long anioMetaProyectada;

	@Column(name = "INDICADOR_TRAZADOR")
	private Long indicadorTrazador;

	@Column(name = "SECTOR")
	private String sector;

	@Column(name = "ENT_RESPONSABLE")
	private String entResponsable;

	@Column(name = "ENT_ACOMPANANTE")
	private String entAcompaniante;

	@Column(name = "AREA_TEMATICA")
	private String areaTematica;

	@Column(name = "ID_FILE")
	private Long idFile;

	@Column(name = "NOMBRE_ARCHIVO")
	private String nombreArchivo;

}
