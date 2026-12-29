package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.bp.BpProyInvActividad;
import co.gov.sdp.spdd.data.model.bp.BpProyInvLinea;
import co.gov.sdp.spdd.data.model.bp.BpProyInvMpInd;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPmr;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActiividadAsociadaHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Actividad Asociada His
 * @author eleal@sumset.com
 * @version 1.0 15/01/21
 */
@Data
@Entity
@NamedStoredProcedureQueries({
		@NamedStoredProcedureQuery(name = "sp_spdd_copia_poai", procedureName = "sp_spdd_copia_poai", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idproyinversion", type = Long.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idlsetapa", type = Long.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idplanapertura", type = Long.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_vigencia", type = Long.class) }),
		@NamedStoredProcedureQuery(name = "SP_SPDD_HISTORICO_TABLAS_PA", procedureName = "SP_SPDD_HISTORICO_TABLAS_PA", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idlsetapa", type = Long.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idplanificacion", type = Long.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idproy_inversion", type = Long.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idPlanDesarrollo", type = Long.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_codigoEntidad", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_vigencia", type = Long.class)}),
		@NamedStoredProcedureQuery(name = "SP_SPDD_HIS_SEGUIMIENTO", procedureName = "SP_SPDD_HIS_SEGUIMIENTO", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "P_IDVALIDACION", type = Long.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "P_IDPROY_INVERSION", type = Long.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "P_IDPLANDESARROLLO", type = Long.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "P_CODIGOENTIDAD", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "P_VIGENCIA", type = Long.class)})
})
@Table(name = "SPDD_PA_ACTIVIDAD_ASOCIADA_HIS")
public class PaActividadAsociadaHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaActiividadAsociadaHisID idPaActividad;

	@JoinColumn(name = "ID_LS_TIPO_PROGR", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsTipoProgr;

	@JoinColumn(name = "ID_LS_TIPO_ANUA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsTipoAnua;

	@JoinColumn(name = "ID_LS_POBLACION", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsPoblacion;

	@Basic(optional = false)
	@Column(name = "PONDERACION")
	private float ponderacion;

	@JoinColumn(name = "ID_PROY_LINEA", referencedColumnName = "ID_PROY_LINEA")
	@ManyToOne
	private BpProyInvLinea idProyLinea;

	@JoinColumn(name = "ID_PROY_PMR", referencedColumnName = "ID_PROY_PMR")
	@ManyToOne
	private BpProyInvPmr idProyPmr;

	@JoinColumn(name = "ID_ACTIVIDAD", referencedColumnName = "ID_ACTIVIDAD")
	@OneToOne(optional = false)
	private BpProyInvActividad idActividad;

	@Basic(optional = true)
	@Column(name = "OBSERVACIONES")
	private String observaciones;

	@JoinColumn(name = "ID_LS_ESTADO", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsEstado;

	@JoinColumn(name = "ID_PROY_INV_IND", referencedColumnName = "ID_PROY_INV_IND")
	@ManyToOne(optional = true)
	private BpProyInvMpInd idProyInvInd;

	@JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsEtapa;

	@Basic(optional = true)
	@Column(name = "JUSTIFICACION")
	private String justificacion;

	@Column(name = "ID_VALIDACION")
	private Long idValidacion;
}
