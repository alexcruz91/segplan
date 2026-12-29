package co.gov.sdp.spdd.data.model.bp;

import java.io.Serializable;
import java.math.BigDecimal;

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
import javax.xml.bind.annotation.XmlRootElement;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Ebi Actividad
 * @author Daniel Trujillo
 * @version 1.0 18/08/20
 */
//@Entity
//@Table(name = "SPDD_BP_EBI_ACTIVIDAD")
@XmlRootElement
@Data
public class BpEbiActividad implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_ACTIVIDAD")
    private Long idActividad;
    
    @Basic(optional = false)
    @Column(name = "CONSECUTIVO")
    private Long consecutivo;
    
    @Basic(optional = false)
    @Column(name = "PROCESO")
    private String proceso;
    
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "MAGNITUD")
    private BigDecimal magnitud;
    
    @Basic(optional = false)
    @Column(name = "DESCRIPCION")
    private String descripcion;
    
    @Column(name = "LINEA_BASE")
    private String lineaBase;
    
    @Column(name = "JUSTIFICACION")
    private String justificacion;
    
    @JoinColumn(name = "ID_LS_UNIDAD_MEDIDA", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false)
    private ArgumentoListaSimple idLsUnidadMedida;
    
    @JoinColumn(name = "ID_LS_ESTADO", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false)
    private ArgumentoListaSimple idLsEstado;
    
    @JoinColumn(name = "ID_PRODUCTO", referencedColumnName = "ID_PRODUCTO")
    @ManyToOne(optional = false)
    private BpEbiProducto idProducto;
    

    
}
