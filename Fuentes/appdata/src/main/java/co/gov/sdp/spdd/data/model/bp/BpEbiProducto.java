package co.gov.sdp.spdd.data.model.bp;

import java.io.Serializable;
import java.math.BigInteger;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Ebi Producto
 * @author Daniel Trujillo
 * @version 1.0 18/08/20
 */
//@Entity
//@Table(name = "SPDD_BP_EBI_PRODUCTO")
@Data
public class BpEbiProducto implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PRODUCTO")
    private Long idProducto;
    
    @Basic(optional = false)
    @Column(name = "MAGNITUD")
    private BigInteger magnitud;
    
    @JoinColumn(name = "ID_LS_DENOMINACION", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private ArgumentoListaSimple idLsDenominacion;
    
    @JoinColumn(name = "ID_PROY_META_PLAN", referencedColumnName = "ID_PROY_META_PLAN")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private BpEbiMetaPlan idProyMetaPlan;
    
}
