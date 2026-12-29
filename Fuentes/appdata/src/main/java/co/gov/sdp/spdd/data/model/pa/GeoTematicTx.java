package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Geo Tematic Tx
 * @author Nicolas Zuluaga
 * @version 1.0 30/09/20
 */
@Data
@Entity
@Table(name = "SPDD_GEO_TEMATIC_TX")
public class GeoTematicTx implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_TEMATICA")
    private Long idTematica;
	
	@Basic(optional = false)
    @Column(name = "NOM_TEMATICA")
    private String nomTematica;
	
	@Basic(optional = false)
    @Column(name = "TYPE_GEOMETRY")
    private String typeGeometry;
	
	@Basic(optional = false)
    @Column(name = "DESC_TEMATICA")
    private String descTematica;
	
}
