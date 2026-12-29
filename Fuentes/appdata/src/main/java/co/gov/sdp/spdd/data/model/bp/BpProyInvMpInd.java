package co.gov.sdp.spdd.data.model.bp;

import java.io.Serializable;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import co.gov.sdp.spdd.data.model.ip.PddMetaProducto;
import co.gov.sdp.spdd.data.model.ip.PddMpIndicador;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Proy Inv Mp Ind
 * @author eleal@sumset.com
 * @version 1.0 03/07/20
 */
@Entity
@Table(name = "SPDD_BP_PROY_INV_MP_IND")
@Data
public class BpProyInvMpInd implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Basic(optional = false)
	@Column(name = "ID_PROY_INV_IND")
	private Long idProyInvInd;
	
	@JoinColumn(name = "ID_PROY_META_PLAN", referencedColumnName = "ID_PROY_META_PLAN")
	@ManyToOne(optional = false)
	private BpProyInvMetaPlan idProyMetaPlan;
	
	@JoinColumn(name = "ID_META_PROD_IND", referencedColumnName = "ID_META_PROD_IND")
	@ManyToOne(optional = false)
	private PddMpIndicador idMetaProdInd;
}
