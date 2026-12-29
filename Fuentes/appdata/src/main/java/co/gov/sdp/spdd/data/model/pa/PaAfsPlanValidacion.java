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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Afs Plan Validacion
 * @author Nicolas Zuluaga
 * @version 1.0 13/11/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_AFS_PLAN_VALIDACION")
public class PaAfsPlanValidacion implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_VALIDACION")
	private Long idValidacion;
	
	@Column(name = "VALIDADO")
	private Long validado;
	
	@Column(name = "OBSERVACIONES")
	private String observaciones;
	
	@Column(name = "FECHA")
	private Date fecha;
	
	@JoinColumn(name = "ID_PLANIFICACION", referencedColumnName = "ID_PLANIFICACION")
	@ManyToOne(optional = false)
	private PaAfsPlanificacion idPlanificacion;
	
	@JoinColumn(name = "CODIGO_ENTIDAD", referencedColumnName = "CODIGO_ENTIDAD")
	@ManyToOne(optional = false)
	private Entidad codigoEntidad;

	@Column(name = "REQUIERE_VALIDAR")
	private Long requiereValidar;
}
