package co.gov.sdp.spdd.data.model.pa;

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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Et Gr Anual
 * @author eleal@sumset.com
 * @version 1.0 01/06/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_ET_GR_ANUAL")
public class PaActUbiEtGrAnual implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_UBI_GR_ANUAL")
    private Long idUbiGrAnual;
    
    @Basic(optional = false)
    @Column(name = "VIGENCIA")
    private Long vigencia;
    
    @Basic(optional = false)
    @Column(name = "MAGNITUD")
    private Long magnitud;
    
    @JoinColumn(name = "ID_ET_GRUPO", referencedColumnName = "ID_ET_GRUPO")
    @ManyToOne
    private PaActUbiEtarioGrupo idEtGrupo;
    
}
