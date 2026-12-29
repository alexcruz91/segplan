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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Ubi Detalle Departamen Pt
 * @author Alexander Chiran
 * @version 1.0 19/02/21
 */
@Entity
@Table(name = "SPDD_UBI_DETALLE_DEPARTAMEN_PT")
@Getter
@Setter
public class UbiDetalleDepartamenPt implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_UBI_DETA_DEPAR_PT")
	private Long idUbiDetaDeparPl;
	
	@Column(name = "COD_DEPARTAMENTO")
	private String codDepartamento;
	
	@Column(name = "NOM_DEPARTAMENTO")
	private String nomDepartamento;
	
	@Column(name = "COD_MUNICIPIO")
	private String codMunicipio;
	
	@Column(name = "NOM_MUNICIPIO")
	private String nomMunicipio;

	@Column(name = "DIRECCION")
	private String direccion;

	@Column(name = "NOMBRE")
	private String nombre;
	
	@JoinColumn(name = "ID_UBIC_PT_TX", referencedColumnName = "ID_UBIC_PT_TX")
	@ManyToOne(fetch = FetchType.EAGER)
	private GeoUbicacionPtActTx idUbicPtTx;

	@Override
	public String toString() {
		return "UbiDetalleDepartamenPt [idUbiDetaDeparPl=" + idUbiDetaDeparPl + ", codDepartamento=" + codDepartamento
				+ ", nomDepartamento=" + nomDepartamento + ", codMunicipio=" + codMunicipio + ", nomMunicipio="
				+ nomMunicipio + ", idUbicPtTx=" + idUbicPtTx + "]";
	}
	
	
}
