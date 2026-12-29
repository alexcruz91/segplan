package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Geo Ubicacion Pt
 * @author Juan Sebastian
 * @version 1.0 09/11/20
 */
@Data
@Entity
@Table(name = "SPDD_GEO_UBICACION_PT_EVW")
//@Table(name = "SPDD_GEO_UBICACION_PT")
public class GeoUbicacionPt implements Serializable {

	@Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //@Column(name = "ID_GEO_UBIC_PT")
	@Column(name = "OBJECTID")
    private Long idGeoUbicPt;
	
	@Column(name = "COD_LOCALIDAD")
	private String codLocalidad;
	
	@Column(name = "COD_UPZ")
	private String codUpz;	

	//@JoinColumn(name = "COD_PADRE", referencedColumnName = "ID_GEO_UBIC_PT")
	@JoinColumn(name = "COD_PADRE", referencedColumnName = "OBJECTID")
    @ManyToOne
	private GeoUbicacionPt codPadre;
	
	@Column(name = "COD_UBTEMP")
	private Long codUbtemp;
	
	@Column(name = "COD_UPR")
	private Long codUpr;
	
	@Column(name = "COD_DISTRITO")
	private String codDistrito;
	
	@Column(name = "COD_DEPARTAMENTO")
	private String codDepartamento;
	
	@Column(name = "COD_MUNICIPIO")
	private String codMunicipio;
	
	@Column(name = "TIPO_UB")
	@Basic(optional = false)
	private Long tipoUb;
	
}
