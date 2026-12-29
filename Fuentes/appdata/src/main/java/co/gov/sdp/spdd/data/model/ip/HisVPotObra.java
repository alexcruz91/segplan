package co.gov.sdp.spdd.data.model.ip;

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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte His V Pot Obra
 * @author Juan David
 * @version 1.0 16/03/20
 */
@Data
@Entity
@Table(name = "SPDD_HIS_V_POT_OBRA")
public class HisVPotObra implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@Column(name = "ID_OBRA_PROY_POT")
	private Long idObra;
	@Basic(optional = false)
	@Column(name = "CODIGO")
	private String codigoPotObra;
	@Basic(optional = false)
	@Column(name = "OBRA")
	private String obraProy;
	@Basic(optional = false)
	@Column(name = "ID_LS_PLAZO")
	private Long idLsPlazo;
	@Basic(optional = false)
	@Column(name = "ID_NIVEL_POT")
	private Long idNivelPot;

}