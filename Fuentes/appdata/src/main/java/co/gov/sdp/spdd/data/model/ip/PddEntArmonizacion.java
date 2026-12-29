package co.gov.sdp.spdd.data.model.ip;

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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import co.gov.sdp.spdd.data.model.afs.Entidad;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Ent Armonizacion
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/20
 */
@Data
@Entity
@Table(name = "SPDD_PDD_ENT_ARMONIZACION")
public class PddEntArmonizacion {

	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_ENT_ARMONIZA")
	private Long idEntArmoniza;

	@JoinColumn(name = "CODIGO_ENTIDAD", referencedColumnName = "CODIGO_ENTIDAD")
	@ManyToOne(optional = false)
	private Entidad codigoEntidad;

	@Basic(optional = false)
	@Column(name = "ESTADO")
	private Short estado;
	
	@JoinColumn(name = "ID_PLAN_DESARROLLO", referencedColumnName = "ID_PLAN_DESARROLLO")
    @ManyToOne(optional = false)
    private Pdd idPlanDesarrollo;
	
	@Basic(optional = true)
    @Column(name = "VALIDACION_RESPONSABLE")
    private String validacionResponsable;
	
	@JoinColumn(name = "ID_PDD_ENTRANTE", referencedColumnName = "ID_PLAN_DESARROLLO")
    @ManyToOne(optional = true)
    private Pdd idPddEntrante;
	
	@Column(name = "FECHA_CIERRE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCierre;

}
