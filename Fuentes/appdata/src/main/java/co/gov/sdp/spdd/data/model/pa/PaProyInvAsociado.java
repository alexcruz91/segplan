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
import javax.persistence.Table;

import co.gov.sdp.spdd.data.model.afs.Entidad;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.ip.Pdl;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Proy Inv Asociado
 * @author Nicolas Zuluaga
 * @version 1.0 24/08/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_PROY_INV_ASOCIADO")
public class PaProyInvAsociado implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PA_PROY_INV")
	private Long idPaProyInv;

	@Basic(optional = false)
	@Column(name = "VERSION")
	private Long version;

	@Basic(optional = true)
	@Column(name = "PONDERACION")
	private Double ponderacion;

	@Basic(optional = false)
	@Column(name = "CODIGO")
	private Long codigo;

	@JoinColumn(name = "ID_PROY_INVERSION", referencedColumnName = "ID_PROY_INVERSION")
	@ManyToOne(optional = false)
	private BpProyectoInversion idProyInversion;

	@Basic(optional = true)
	@Column(name = "SUM_POND")
	private Double sumPond;

	@JoinColumn(name = "CODIGO_ENTIDAD", referencedColumnName = "CODIGO_ENTIDAD")
	@ManyToOne(optional = false)
	private Entidad codigoEntidad;

	@JoinColumn(name = "ID_PLAN_LOCAL", referencedColumnName = "ID_PLAN_LOCAL")
	@ManyToOne(optional = true)
	private Pdl idPlanLocal;

	@JoinColumn(name = "ID_PLAN_DESARROLLO", referencedColumnName = "ID_PLAN_DESARROLLO")
	@ManyToOne(optional = true)
	private Pdd idPlanDesarrollo;

	@Basic(optional = false)
	@Column(name = "VERSION_SEGUIMIENTO")
	private Long versionSeguimiento;
}
