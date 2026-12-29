package co.gov.sdp.spdd.data.model.bp;

import java.io.Serializable;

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

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Ebi Aporte
 * @author Daniel Trujillo
 * @version 1.0 18/08/20
 */
//@Entity
//@Table(name = "SPDD_BP_EBI_APORTE")
@Data
public class BpEbiAporte implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PROY_APORTE")
    private Long idProyAporte;
    
    @JoinColumn(name = "ID_APORTE", referencedColumnName = "ID_APORTE")
    @ManyToOne(optional = false)
    private BpAporteCiudadano idAporte;
    
    @JoinColumn(name = "ID_EBI", referencedColumnName = "ID_EBI")
    @ManyToOne(optional = false)
    private BpEbiProyInv idEbi;
    
}
