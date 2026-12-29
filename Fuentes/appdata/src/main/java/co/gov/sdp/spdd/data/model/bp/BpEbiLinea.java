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

import co.gov.sdp.spdd.data.model.afs.LineaDeInversion;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Ebi Linea
 * @author Daniel Trujillo
 * @version 1.0 18/08/20
 */
//@Entity
//@Table(name = "SPDD_BP_EBI_LINEA")
@Data
public class BpEbiLinea implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PROY_LINEA")
    private Long idProyLinea;
    
    @JoinColumn(name = "ID_EBI", referencedColumnName = "ID_EBI")
    @ManyToOne(optional = false)
    private BpEbiProyInv idEbi;
    
    @JoinColumn(name = "ID_LINEA_INVERSION", referencedColumnName = "ID_LINEA_INVERSION")
    @ManyToOne(optional = false)
    private LineaDeInversion idLineaInversion;
}
