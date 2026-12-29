package co.gov.sdp.spdd.data.model.bp.reporteebi;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Archivo SDH
 * @author Alexander Chiran
 * @version 1.0 25/05/21
 */
@Entity
@Table(name = "SPDD_ARCHIVO_SDH")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ArchivoSDH  implements Serializable{
	
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqArchivoSdh")
	@SequenceGenerator(name = "seqArchivoSdh", sequenceName="SEQ_SPDD_ARCHIVO_SDH", initialValue=1, allocationSize = 1)
	@Basic(optional = false)
	@Column(name = "ID_SPDD_ARCHIVO_SDH")
	private Long idArchivoUcm;
	
	@Column(name = "VIGENCIA")
	private int vigencia;
	
	@Column(name = "ENTIDAD")
	private String entidad;
	
	@Column(name = "CODIGO_PROY")
	private String codigoProy;
	
	@Column(name = "MES")
	private String mes;
	
	@Column(name = "APROPIACION_VIGENTE")
	private Double apropiacionVigente;
	
	@Column(name = "SUSPENSION_ACUMULADA")
	private Double suspensionAcumulada;
	
	@Column(name = "APROPIACION_DISPONIBLE")
	private Double apropiacionDisponible;

	@Column(name = "COMPROMISOS_ACUMULADOS")
	private Double compromisosAcumulados;

	@Column(name = "GIRO_ACUMULADO")
	private Double giroAcumulado;

	@Column(name = "RESERVAS_CONSTITUIDAS")
	private Double reservasConstituidad;
	
	@Column(name = "RESERVAS_DEFINITIVAS")
	private Double reservasDefinitivas;
	
	@Column(name = "GIROS_ACUMULADOS_RESERVAS")
	private Double girosAcumuladosReservas;

	@Column(name = "RUBRO")
	private String rubro;
	
	@Column(name = "CODIGO_PLAN")
	private String codigoPlan;
	
	
	@Column(name = "FECHA_CARGUE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date fechaCreacion;	

}
