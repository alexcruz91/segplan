package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;

import javax.persistence.*;

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Desagrega Anua
 * @author eleal@sumset.com
 * @version 1.0 09/02/21
 */
@Data
@Entity
@NamedStoredProcedureQueries({
		@NamedStoredProcedureQuery(name = "SP_COPIA_SUMA_REPRO_ENTIDAD", procedureName = "SP_COPIA_SUMA_REPRO_ENTIDAD", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idProyInversion", type = Long.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_vigencia", type = Long.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idvalidacion", type = Long.class)}),
		@NamedStoredProcedureQuery(name = "SP_COPIA_SUMA_REPRO_AL", procedureName = "SP_COPIA_SUMA_REPRO_AL", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idProyInversion", type = Long.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_vigencia", type = Long.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idvalidacion", type = Long.class)})
})
@Table(name = "SPDD_PA_ACT_UBI_DESAGREGA_ANUA")
public class PaActUbiDesagregaAnua implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_DESAGREGA")
	private Long idDesagrega;

	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private Long vigencia;

	@JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION")
	@ManyToOne(optional = false)
	private PaActUbicacion idPaUbicacion;

	@Basic(optional = false)
	@Column(name = "VIG_ORIGEN")
	private Long vigOrigen;

}
