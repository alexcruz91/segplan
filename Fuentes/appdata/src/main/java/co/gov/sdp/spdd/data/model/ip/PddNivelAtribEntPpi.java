package co.gov.sdp.spdd.data.model.ip;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import co.gov.sdp.spdd.data.model.afs.Entidad;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Nivel Atrib Ent Ppi
 * @author Nicolas Zuluaga
 * @version 1.0 11/08/20
 */
@Data
@Entity
@Table(name = "SPDD_PDD_NIVEL_ATRIB_ENT_PPI")
public class PddNivelAtribEntPpi implements Serializable{
	
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_NIVEL_ENT_PPI")
	private Long idNivelEntPpi;
	
	@JoinColumn(name = "ID_ATRIBUTO", referencedColumnName = "ID_ATRIBUTO")
	@ManyToOne(optional = false)
	private PddNivelAtributo idAtributo;
	
	@JoinColumn(name = "CODIGO_ENTIDAD", referencedColumnName = "CODIGO_ENTIDAD")
	@ManyToOne(optional = false)
	private Entidad codigoEntidad;
	
	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private String vigencia;
	
	@Basic(optional = false)
	@Column(name = "MONTO")
	private BigDecimal monto;
}
