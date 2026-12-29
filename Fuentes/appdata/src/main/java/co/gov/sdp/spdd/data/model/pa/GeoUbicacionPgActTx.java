package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;

import javax.persistence.*;

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Geo Ubicacion Pg Act Tx
 * @author Juan Sebastian
 * @version 1.0 09/11/20
 */
@Data
@Entity
@Table(name = "SPDD_GEO_UBICACION_PG_ACT_TX")
public class GeoUbicacionPgActTx implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_UBIC_PG_TX")
    private Long idUbicPgTx;
	
	@JoinColumn(name = "COD_ACTIVITY", referencedColumnName = "ID_PA_UBICACION")
	@ManyToOne(optional = false)
	private PaActUbicacion codActivity;
	
	//@JoinColumn(name = "COD_UBICACION", referencedColumnName = "ID_GEO_UBIC_PG")
	@JoinColumn(name = "COD_UBICACION", referencedColumnName = "OBJECTID")
	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	private GeoUbicacionPg codUbicacion;

	/**
	 * Metodo que permite retornar los id ubicacion
	 * @return un Long con los ID Ubic PG Tx
	 */
	public Long getIdUbicPgTx() {
		return idUbicPgTx;
	}

	/**
	 * Metodo que permite establecer los id ubicacion
	 * @param idUbicPgTx Long que representa el identificador de la ubicacion
	 */
	public void setIdUbicPgTx(Long idUbicPgTx) {
		this.idUbicPgTx = idUbicPgTx;
	}
	
	
}
