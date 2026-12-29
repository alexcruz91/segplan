package co.gov.sdp.spdd.data.model.bp;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Proy Inv Producto
 * @author Bryan Munoz
 * @version 1.0 31/03/20
 */
@Entity
@Table(name = "SPDD_BP_PROY_INV_PRODUCTO")
@Data
public class BpProyInvProducto implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ID_PRODUCTO")
    private Long idProducto;
    
    @Basic(optional = false)
    @Column(name = "MAGNITUD")
    private Long magnitud;
    
    @JoinColumn(name = "ID_LS_DENOMINACION", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false)
    private ArgumentoListaSimple idLsDenominacion;
    
    @JoinColumn(name = "ID_PROY_META_PLAN", referencedColumnName = "ID_PROY_META_PLAN")
    @ManyToOne(optional = false)
    private BpProyInvMetaPlan idProyMetaPlan;

}