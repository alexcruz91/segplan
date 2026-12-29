package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.afs.Equipamento;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActUbiEquipamentHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Equipament His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_EQUIPAMENT_HIS")
public class PaActUbiEquipamentHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaActUbiEquipamentHisID idUbiEquip;

	@JoinColumn(name = "ID_EQUIPAMENTO", referencedColumnName = "ID_EQUIPAMENTO")
	@ManyToOne(optional = false)
	private Equipamento idEquipamento;

	@JoinColumns({
			@JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION"),
			@JoinColumn(name = "VERSION_UBI", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = true)
	private PaActUbicacionHis idPaUbicacion;

	@Column(name = "DESCRIPCION")
	private String descripcion;

	@JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsEtapa;

}
