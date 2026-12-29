package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Geo Limit
 * @author Nicolas Zuluaga
 * @version 1.0 30/09/20
 */
@Data
@Entity
@Table(name = "SPDD_GEO_LIMIT")
//@Table(name = "SPDD_GEO_LIMIT_EVW")
public class GeoLimit implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	//@Column(name = "ID_GEO_LIMIT")
	@Column(name = "OBJECTID")
	private Long idGeoLimit;
	
	@Basic(optional = false)
	@Column(name = "FECHA")
	private Date fecha;

	@Basic(optional = false)
	@Column(name = "NIVEL_GEOGRAFICO")
	private Long nivelGeografico;

	@Basic(optional = false)
	@Column(name = "NOMBRE")
	private String nombre;

	@Basic(optional = false)
	@Column(name = "COD_LIMIT")
	private String codLimit;
}
