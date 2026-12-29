package co.gov.sdp.spdd.data.model.bp;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Ebi File Estudio
 * @author Daniel Trujillo
 * @version 1.0 18/08/20
 */
//@Entity
//@Table(name = "SPDD_BP_EBI_FILE_ESTUDIO")
@Data
public class BpEbiFileEstudio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_ESTUDIO")
    private Long idEstudio;
    
    @Basic(optional = false)
    @Column(name = "CONSECUTIVO")
    private Long consecutivo;
    
    @Basic(optional = false)
    @Column(name = "NOMBRE")
    private String nombre;
    
    @Basic(optional = false)
    @Column(name = "REALIZADO")
    private String realizado;
    
    @Basic(optional = false)
    @Column(name = "FECHA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    
    @Basic(optional = false)
    @Column(name = "ID_ARCH_UCM")
    private String idArchUcm;
    
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "PESO")
    private BigDecimal peso;
    
    @Basic(optional = false)
    @Column(name = "RUTA_TEMPORAL")
    private String rutaTemporal;
    
    @Basic(optional = false)
    @Column(name = "VERSION")
    private Long version;
    
    @Basic(optional = false)
    @Column(name = "NOMBRE_ARCHIVO")
    private String nombreArchivo;
    
    @JoinColumn(name = "ID_EBI", referencedColumnName = "ID_EBI")
    @ManyToOne(optional = false)
    private BpEbiProyInv idEbi;
}
