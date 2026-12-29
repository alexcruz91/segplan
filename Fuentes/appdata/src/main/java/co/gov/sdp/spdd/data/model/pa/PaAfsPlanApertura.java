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

import co.gov.sdp.spdd.data.model.afs.Entidad;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Afs Plan Apertura
 * @author eleal@sumset.com
 * @version 1.0 08/10/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_AFS_PLAN_APERTURA")
public class PaAfsPlanApertura implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_APERTURA")
	private Long idApertura;

	@Basic(optional = false)
    @Column(name = "ESTADO")
    private Long estado;
	
	@Column(name = "FECHA")
    private Date fecha;
	
	@JoinColumn(name = "ID_PLANIFICACION", referencedColumnName = "ID_PLANIFICACION")
	@ManyToOne(optional = false)
	private PaAfsPlanificacion idPlanificacion;
	
	@JoinColumn(name = "CODIGO_ENTIDAD", referencedColumnName = "CODIGO_ENTIDAD")
	@ManyToOne(optional = false)
	private Entidad codigoEntidad;
}
