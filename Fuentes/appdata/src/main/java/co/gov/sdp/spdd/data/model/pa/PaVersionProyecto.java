package co.gov.sdp.spdd.data.model.pa;

import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Version Proyecto
 * @author Jaider Pinto
 * @version 1.0 27/01/2023
 */
@Data
@Entity
@Table(name = "SPDD_PA_VERSION_PROYECTO")
public class PaVersionProyecto implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_VERSION_PROYECTO")
	private Long idVersionProyecto;

	@JoinColumn(name = "ID_PROY_INVERSION", referencedColumnName = "ID_PROY_INVERSION")
	@ManyToOne(optional = false)
	private BpProyectoInversion idProyInversion;

	@JoinColumn(name = "ID_APERTURA", referencedColumnName = "ID_APERTURA")
	@ManyToOne(optional = true)
	private PaAfsPlanApertura idPlanApertura;

	@JoinColumn(name = "ID_VALIDACION", referencedColumnName = "ID_VALIDACION")
	@ManyToOne(optional = true)
	private PaAfsPlanValidacion idPlanValidacion;
}
