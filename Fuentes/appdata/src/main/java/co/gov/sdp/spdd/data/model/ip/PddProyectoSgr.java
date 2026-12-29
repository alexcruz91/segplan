package co.gov.sdp.spdd.data.model.ip;

import java.io.Serializable;
import java.math.BigDecimal;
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
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Proyecto Sgr
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/20
 */
@Data
@Entity
@Table(name = "SPDD_PDD_PROYECTO_SGR")
public class PddProyectoSgr implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PROY_SGR")
	private Long idProySgr;

	@Column(name = "CODIGO_SGR")
	private String codigoSgr;

	@Column(name = "FECHA_REPORTE")
	private Date fechaReporte;

	@Column(name = "TIPO_OCAD")
	private String tipoOcad;

	@Column(name = "REGION")
	private String region;

	@Column(name = "DEPARTAMENTO")
	private String departamento;

	@Column(name = "ENTIDAD_A")
	private String entidadA;

	@Column(name = "ENTIDAD_B")
	private String entidadB;

	@Column(name = "SECTOR")
	private String sector;

	@Column(name = "SUBSECTOR")
	private String subsector;

	@Column(name = "NOMBRE_BPIN")
	private String nombreBPIn;

	@Column(name = "CODIGO_BPIN")
	private String codigoBPIn;

	@Column(name = "PLAZO")
	private Long plazo;

	@Column(name = "ACUERDO")
	private String acuerdo;

	@Column(name = "FECHA_APROBACION")
	private Date fechaAprobacion;

	@Column(name = "ESTADO")
	private String estado;

	@Column(name = "CONTRATADO")
	private String contratado;

	@Column(name = "VALOR_SGR")
	private BigDecimal valorSGR;

	@Column(name = "VALOR_B")
	private BigDecimal valorB;

	@Column(name = "VALOR_OTROS")
	private BigDecimal valorOtros;

	@Column(name = "VALOR_OTRAS")
	private BigDecimal valorOtras;

	@Column(name = "VALOR_TOTAL")
	private BigDecimal valorTotal;

	@Column(name = "AVANCE_FISICO")
	private BigDecimal avanceFisico;

	@Column(name = "AVANCE")
	private BigDecimal avance;

	@Column(name = "VALOR_PAGOS")
	private BigDecimal valorPagos;

	@JoinColumn(name = "ID_ATRIBUTO", referencedColumnName = "ID_ATRIBUTO")
	@ManyToOne
	private PddNivelAtributo idAtributo;

	@JoinColumn(name = "ID_ARCHIVO", referencedColumnName = "ID_ARCHIVO")
	@ManyToOne
	private ArchivoProcesado idArchivo;

	@JoinColumn(name = "ID_PLAN_DESARROLLO", referencedColumnName = "ID_PLAN_DESARROLLO")
	@ManyToOne
	private Pdd idPlanDesarrollo;

}
