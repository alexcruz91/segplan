package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;

import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import co.gov.sdp.spdd.data.model.afs.Equipamento;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Equipamento
 * @author eleal@sumset.com
 * @version 1.0 01/06/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_EQUIPAMENTO")
public class PaActUbiEquipamento implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_UBI_EQUIP")
	private Long idUbiEquip;

	@JoinColumn(name = "ID_EQUIPAMENTO", referencedColumnName = "ID_EQUIPAMENTO")
	@ManyToOne(optional = false)
	private Equipamento idEquipamento;

	@JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION")
	@ManyToOne(optional = true)
	private PaActUbicacion idPaUbicacion;

	@Column(name = "DESCRIPCION")
	private String descripcion;

	@Column(name = "VERSION_ORIGEN")
	private Long versionOrigen;

}
