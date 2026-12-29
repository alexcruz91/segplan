package co.gov.sdp.spdd.data.model.pa;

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

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Indicador Anualiza
 * @author eleal@sumset.com
 * @version 1.0 13/10/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_INDICADOR_ANUALIZA")
public class PaIndicadorAnualiza implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_ANUALIZA_IND")
	private Long idAnualizaInd;

	@Column(name = "MAGNITUD")
	private BigDecimal magnitud;

	@Column(name = "VIGENCIA")
	private Long vigencia;

	@JoinColumn(name = "ID_PA_INDICADOR", referencedColumnName = "ID_PA_INDICADOR")
	@ManyToOne(optional = false)
	private PaIndicador idPaIndicador;
}
