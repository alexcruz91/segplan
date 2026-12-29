package co.gov.sdp.spdd.data.model.bp;

import java.io.Serializable;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

import co.gov.sdp.spdd.data.model.ip.PddMetaProducto;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Ebi Meta Plan
 * @author Daniel Trujillo
 * @version 1.0 18/08/20
 */
//@Entity
//@Table(name = "SPDD_BP_EBI_META_PLAN")
@Data
public class BpEbiMetaPlan implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_PROY_META_PLAN")
    private Long idProyMetaPlan;
    
    @JoinColumn(name = "ID_PROY_OBJ_ESPECIF", referencedColumnName = "ID_PROY_OBJ_ESPECIF")
    @ManyToOne(optional = false)
    private BpEbiEspecif idProyObjEspecif;
    
    @JoinColumn(name = "ID_META_PRODUCTO", referencedColumnName = "ID_META_PRODUCTO")
    @ManyToOne(optional = false)
    private PddMetaProducto idMetaProducto;

    
}
