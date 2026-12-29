package co.gov.sdp.spdd.data.model.ip;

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

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Armonizacion Proy
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/20
 */
@Data
@Entity
@Table(name = "SPDD_PDD_ARMONIZACION_PROY")
public class PddArmonizacionProy {

	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_ARMONIZA_PROY")
	private Long idArmonizaProy;
	
	@Basic(optional = false)
	@Column(name = "COD_PROYECTO")
	private Long codigoProyecto;
	
	@Basic(optional = false)
	@Column(name = "PRESUPUESTO")
	private BigDecimal presupuesto;
	
	@Basic(optional = false)
	@Column(name = "EJECUCION")
	private BigDecimal ejecucion;
	
	@Basic(optional = false)
    @Column(name = "DENOMINACION")
    private String denominacion;
	
	@Basic(optional = false)
	@Column(name = "SALDO")
	private BigDecimal saldo;
	
	@Basic(optional = true)
	@Column(name = "CONTINUA")
	private Short continua;
	
	@Basic(optional = false)
    @Column(name = "JUSTIFICACION")
    private String justificacion;
	
	@Basic(optional = false)
    @Column(name = "PROY_NUEVO")
    private Short proyNuevo;
	
	@JoinColumn(name = "ID_ENT_ARMONIZA", referencedColumnName = "ID_ENT_ARMONIZA")
    @ManyToOne(optional = false)
    private PddEntArmonizacion idEntArmoniza;
	
	@Basic(optional = false)
	@Column(name = "PRESUPUESTO_ASIGNADO")
	private BigDecimal presupuestoAsignado;
}
