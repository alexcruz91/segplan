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

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Ebi Etnico
 * @author Daniel Trujillo
 * @version 1.0 18/08/20
 */
//@Entity
//@Table(name = "SPDD_BP_EBI_ETNICO")
@Data
public class BpEbiEtnico implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_ETNICO")
    private Long idEtnico;
    
    @Basic(optional = false)
    @Column(name = "NUMERO")
    private Long numero;
    
    @Column(name = "DESCRIPCION")
    private String descripcion;
    
    @JoinColumn(name = "ID_LS_ETNICO", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false)
    private ArgumentoListaSimple idLsEtnico;
    
    @JoinColumn(name = "ID_POBLACION", referencedColumnName = "ID_POBLACION")
    @ManyToOne(optional = false)
    private BpEbiPoblacion idPoblacion;
    
}
