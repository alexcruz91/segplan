package co.gov.sdp.spdd.data.model.ip;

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

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Obra Concreta
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Data
@Entity
@Table(name = "SPDD_PDD_OBRA_CONCRETA")
public class PddObraConcreta implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ID_CONCRETA")
    private Long idConcreta;
    
    @Basic(optional = false)
    @Column(name = "OBRA_CONCRETA")
    private String obraConcreta;
    
    @JoinColumn(name = "ID_META", referencedColumnName = "ID_META")
    @ManyToOne(optional = false)
    private PddMeta idMeta;

}
