package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;

import javax.persistence.*;

import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Cronograma
 * @author eleal@sumset.com
 * @version 1.0 21/10/20
 */
@Data
@Entity
@NamedStoredProcedureQueries({
		@NamedStoredProcedureQuery(name = "SP_TRASPASO_CRONOGRAMA_REPRO", procedureName = "SP_TRASPASO_CRONOGRAMA_REPRO", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idProyInversion", type = Long.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_vigencia", type = Long.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idvalidacion", type = Long.class)
		})
})
@Table(name = "SPDD_PA_CRONOGRAMA")
public class PaCronograma implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PA_CRONOGRAMA")
	private Long idPaCronograma;

	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private Long vigencia;

	@Basic(optional = false)
	@Column(name = "SUM_POND")
	private Long sumPond;

	@Basic(optional = false)
	@JoinColumn(name = "ID_PROY_INVERSION", referencedColumnName = "ID_PROY_INVERSION")
	@ManyToOne(optional = false)
	private BpProyectoInversion idProyInversion;

}
