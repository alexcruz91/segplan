package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaIndicadorAnualizaHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Indicador Anualiza His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_INDICADOR_ANUALIZA_HIS")
public class PaIndicadorAnualizaHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaIndicadorAnualizaHisID idAnualizaInd;

	@Column(name = "MAGNITUD")
	private BigDecimal magnitud;

	@Column(name = "VIGENCIA")
	private Long vigencia;

	@JoinColumns({
			@JoinColumn(name = "ID_PA_INDICADOR", referencedColumnName = "ID_PA_INDICADOR"),
			@JoinColumn(name = "VERSION_INDICADOR", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaIndicadorHis idPaIndicador;

	@JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsEtapa;

	@Column(name = "ID_VALIDACION")
	private Long idValidacion;
}
