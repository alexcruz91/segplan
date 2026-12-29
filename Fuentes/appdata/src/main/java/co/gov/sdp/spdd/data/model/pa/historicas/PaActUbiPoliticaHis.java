package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPolitica;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActUbiPoliticaHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Politica His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_POLITICA_HIS")
public class PaActUbiPoliticaHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaActUbiPoliticaHisID idUbiPol;

	@JoinColumn(name = "ID_PROY_POLITICA", referencedColumnName = "ID_PROY_POLITICA")
	@ManyToOne(optional = false)
	private BpProyInvPolitica idProyPolitica;

	@JoinColumns({
			@JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION"),
			@JoinColumn(name = "VERSION_UBI", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaActUbicacionHis idPaUbicacion;

	@JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsEtapa;
}
