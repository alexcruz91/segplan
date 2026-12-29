package co.gov.sdp.spdd.data.model.pa.historicas;

import java.io.Serializable;

import javax.persistence.*;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActUbiDesagAnuaHisID;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Desag Anua His
 * @author eleal@sumset.com
 * @version 1.0 09/02/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_DESAG_ANUA_HIS")
public class PaActUbiDesagAnuaHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaActUbiDesagAnuaHisID idDesagrega;

	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private Long vigencia;

	@JoinColumns({
			@JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION"),
			@JoinColumn(name = "VERSION_UBI", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaActUbicacionHis idPaUbicacion;

	@Basic(optional = false)
	@Column(name = "VIG_ORIGEN")
	private Long vigOrigen;

	@JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsEtapa;

	@Column(name = "ID_VALIDACION")
	private Long idValidacion;
}
