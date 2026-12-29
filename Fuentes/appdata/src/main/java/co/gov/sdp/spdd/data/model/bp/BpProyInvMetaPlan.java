package co.gov.sdp.spdd.data.model.bp;

import co.gov.sdp.spdd.data.model.ip.PddMetaProducto;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Proy Inv Meta Plan
 * @author Bryan Munoz
 * @version 1.0 31/03/20
 */
@Entity
@Table(name = "SPDD_BP_PROY_INV_META_PLAN")
@Data
public class BpProyInvMetaPlan implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Basic(optional = false)
	@Column(name = "ID_PROY_META_PLAN")
	private Long idProyMetaPlan;
	
	@JoinColumn(name = "ID_PROY_OBJ_ESPECIF", referencedColumnName = "ID_PROY_OBJ_ESPECIF")
	@ManyToOne(optional = false)
	private BpProyInvEspecif idProyObjEspecif;
	
	@JoinColumn(name = "ID_META_PRODUCTO", referencedColumnName = "ID_META_PRODUCTO")
	@ManyToOne(optional = false)
	private PddMetaProducto idMetaProducto;

}