package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import co.gov.sdp.spdd.data.model.afs.ProyectoInversion;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Geo Limit Tx
 * @author Nicolas Zuluaga
 * @version 1.0 30/09/20
 */
@Data
@Entity
@Table(name = "SPDD_GEO_LIMIT_TX")
public class GeoLimitTx implements Serializable {
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_GEO_LIMIT_TX")
	private Long idGeoLimitTx;

	@Column(name = "ID_PROY_INVERSION")
	private Long idProyInversion;

	@Basic(optional = false)
	@Column(name = "FECHA")
	private Date fecha;

	@Basic(optional = false)
	@Column(name = "ID_GEO_LIMIT")
	private Long idGeoLimit;
}
