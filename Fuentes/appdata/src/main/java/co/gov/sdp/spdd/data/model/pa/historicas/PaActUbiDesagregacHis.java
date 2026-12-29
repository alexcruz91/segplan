package co.gov.sdp.spdd.data.model.pa.historicas;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.*;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActUbiDesagregacHisID;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Desagregac His
 * @author eleal@sumset.com
 * @version 1.0 15/01/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_DESAGREGAC_HIS")
public class PaActUbiDesagregacHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaActUbiDesagregacHisID idDesagregaAnua;

	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private Long vigencia;

	@Basic(optional = true)
	@Column(name = "MAGNITUD")
	private BigDecimal magnitud;

	@Basic(optional = true)
	@Column(name = "RECURSOS")
	private BigDecimal recursos;

	@JoinColumns({
			@JoinColumn(name = "ID_DESAGREGA", referencedColumnName = "ID_DESAGREGA"),
			@JoinColumn(name = "VERSION_DESAG_ANUA", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaActUbiDesagAnuaHis idDesagrega;

	@JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsEtapa;

	@Column(name = "ID_VALIDACION")
	private Long idValidacion;
}
