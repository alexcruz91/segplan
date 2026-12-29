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

import co.gov.sdp.spdd.data.model.afs.Entidad;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Afs POAI Global
 * @author Nicolas Zuluaga
 * @version 1.0 24/11/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_AFS_POAI_GLOBAL")
public class PaAfsPOAIGlobal implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_POAI_GLOBAL")
	private Long idPOAIGlobal;

	@Basic(optional = false)
	@Column(name = "CUOTA_POAI")
	private BigDecimal cuotaPOAI;

	@JoinColumn(name = "ID_PA_POAI", referencedColumnName = "ID_PA_POAI")
	@ManyToOne(optional = false)
	private PaAfsPOAI idPaPOAI;

	@JoinColumn(name = "CODIGO_ENTIDAD", referencedColumnName = "CODIGO_ENTIDAD")
	@ManyToOne(optional = false)
	private Entidad codigoEntidad;

}
