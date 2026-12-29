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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Geo Ubicacion Pl Act Tx
 * @author Juan Sebastian
 * @version 1.0 09/11/20
 */
@Data
@Entity
@Table(name = "SPDD_GEO_UBICACION_PL_ACT_TX")
public class GeoUbicacionPlActTx implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_UBIC_PL_TX")
    private Long idUbicPlTx;
	
	@JoinColumn(name = "COD_ACTIVITY", referencedColumnName = "ID_PA_UBICACION")
	@ManyToOne(optional = false)
	private PaActUbicacion codActivity;
	
	//@JoinColumn(name = "COD_UBICACION", referencedColumnName = "ID_GEO_UBIC_PL")
	@JoinColumn(name = "COD_UBICACION", referencedColumnName = "OBJECTID")
	@ManyToOne(optional = false)
	private GeoUbicacionPl codUbicacion;

	/**
	 * Metodo que permite retornar los id ubicacion
	 * @return un Long con los ID Ubic PL Tx
	 */
	public Long getIdUbicPlTx() {
		return idUbicPlTx;
	}

	/**
	 * Metodo que permite establecer los id ubicacion
	 * @param idUbicPlTx Long que representa el identificador de la ubicacion
	 */
	public void setIdUbicPlTx(Long idUbicPlTx) {
		this.idUbicPlTx = idUbicPlTx;
	}
	
	
}
