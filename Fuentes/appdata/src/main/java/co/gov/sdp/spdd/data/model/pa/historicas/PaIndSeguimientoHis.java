package co.gov.sdp.spdd.data.model.pa.historicas;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.*;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaIndSeguimientoHisID;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorSeg;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Ind Seguimiento His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_IND_SEGUIMIENTO_HIS")
public class PaIndSeguimientoHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaIndSeguimientoHisID idSegInd;

	@Column(name = "MAGNITUD")
	private BigDecimal magnitud;

	@Column(name = "AVANCE")
	private String avance;

	@Column(name = "RETRASO")
	private String retraso;

	@JoinColumns({
			@JoinColumn(name = "ID_PA_INDICADOR", referencedColumnName = "ID_PA_INDICADOR"),
			@JoinColumn(name = "VERSION_INDICADOR", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaIndicadorHis idPaIndicador;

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

}
