package co.gov.sdp.spdd.data.model.pa;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Ubi Detalle Localidad Pl
 * @author Alexander Chiran
 * @version 1.0 18/02/21
 */
@Entity
@Table(name = "SPDD_UBI_DETALLE_LOCALIDAD_PL")
@Getter
@Setter
public class UbiDetalleLocalidadPl implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_UBI_DETA_LOCA_PL")
    private Long idUbiDetaLocaPl;
	
	@Column(name = "COD_LOCALIDAD")
	private String codLocalidad;

	@Column(name = "NOM_LOCALIDAD")
	private String nomLocalidad;
	
	@Column(name = "COD_UPZ")
	private String codUPZ;
	
	@Column(name = "NOM_UPZ")
	private String nomUPZ;
	
	@Column(name = "COD_BARRIO")
	private String codBarrio;
	
	@Column(name = "NOM_BARRIO")
	private String nomBarrio;
	
	@Column(name = "COD_UPR" )
	private String codUPR;
	
	@Column(name = "NOM_UPR")
	private String nomUPR;
	
	@Column(name = "COD_VEREDA")
	private String codVereda;
	
	@Column(name = "NOM_VEREDA")
	private String nomVereda;

	@Column(name = "DIRECCION")
	private String direccion;

	@Column(name = "NOMBRE")
	private String nombre;
	
	@JoinColumn(name = "ID_UBIC_PL_TX", referencedColumnName = "ID_UBIC_PL_TX")
	@ManyToOne(fetch = FetchType.EAGER)
	private GeoUbicacionPlActTx idUbicPlTx;


	@Override
	public String toString() {
		return "UbiDetalleLocalidadPl [idUbiDetaLocaPl=" + idUbiDetaLocaPl + ", codLocalidad=" + codLocalidad
				+ ", nomLocalidad=" + nomLocalidad + ", codUPZ=" + codUPZ + ", nomUPZ=" + nomUPZ + ", codBarrio="
				+ codBarrio + ", nomBarrio=" + nomBarrio + ", codUPR=" + codUPR + ", nomUPR=" + nomUPR + ", codVereda="
				+ codVereda + ", nomVereda=" + nomVereda + ", idUbicPlTx=" + idUbicPlTx + "]";
	}


	
}
