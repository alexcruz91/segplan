package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.*;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorSeg;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Ind Seguimiento
 * @author eleal@sumset.com
 * @version 1.0 13/10/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_IND_SEGUIMIENTO")
public class PaIndSeguimiento implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_SEG_IND")
	private Long idSegInd;

	@Column(name = "MAGNITUD")
	private BigDecimal magnitud;

	@Column(name = "AVANCE")
	private String avance;

	@Column(name = "RETRASO")
	private String retraso;

	@JoinColumns({
			@JoinColumn(name = "ID_PA_INDICADOR", referencedColumnName = "ID_PA_INDICADOR"),
			@JoinColumn(name = "VERSION_INDICADOR_SEG", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaIndicadorSeg idPaIndicador;

	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private Long vigencia;

	@JoinColumn(name = "ID_LS_ESTADO_SEG", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne
	private ArgumentoListaSimple idLsEstadoSeg;

	@Column(name = "BENEFICIOS")
	private String beneficios;

	@Column(name = "FECHA_REPORTE")
	private Date fechaReporte;

	@Column(name = "AVANCE_EJEC")
	private BigDecimal avanceEjec;

	@JoinColumn(name = "VERSION", referencedColumnName = "ID_VALIDACION")
	@ManyToOne
	private PaAfsPlanValidacion version;

}
