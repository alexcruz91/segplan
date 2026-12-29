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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Geo Ubicacion Pt Act Tx
 * @author Juan Sebastian
 * @version 1.0 09/11/20
 */
@Data
@Entity
@Table(name = "SPDD_GEO_UBICACION_PT_ACT_TX")
public class GeoUbicacionPtActTx implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_UBIC_PT_TX")
    private Long idUbicPtTx;
	
	@JoinColumn(name = "COD_ACTIVITY", referencedColumnName = "ID_PA_UBICACION")
	@ManyToOne(optional = false)
	private PaActUbicacion codActivity;
	
	//@JoinColumn(name = "COD_UBICACION", referencedColumnName = "ID_GEO_UBIC_PT")
	@JoinColumn(name = "COD_UBICACION", referencedColumnName = "OBJECTID")
	@ManyToOne(optional = false)
	private GeoUbicacionPt codUbicacion;

	/**
	 * Metodo que permite retornar los id ubicacion
	 * @return un Long con los ID Ubic Pt Tx
	 */
	public Long getIdUbicPtTx() {
		return idUbicPtTx;
	}

	/**
	 * Metodo que permite establecer los id ubicacion
	 * @param idUbicPtTx Long que representa el identificador de la ubicacion
	 */
	public void setIdUbicPtTx(Long idUbicPtTx) {
		this.idUbicPtTx = idUbicPtTx;
	}
	
	
}
