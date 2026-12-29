package co.gov.sdp.spdd.data.model.bp;


import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Ebi Pregunta Via
 * @author Daniel Trujillo
 * @version 1.0 18/08/20
 */
//@Entity
//@Table(name = "SPDD_BP_EBI_PREGUNTA_VIA")
@Data
public class BpEbiPreguntaVia implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_PREGUNTA_ESTADO")
    private Long idPreguntaEstado;
    
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private Long estado;
    
    @JoinColumn(name = "ID_EBI", referencedColumnName = "ID_EBI")
    @ManyToOne(optional = false)
    private BpEbiProyInv idEbi;
    
    @JoinColumn(name = "ID_PREGUNTA_VIAB", referencedColumnName = "ID_PREGUNTA_VIAB")
    @ManyToOne(optional = false)
    private BpPreguntasViabilidad idPreguntaViab;
}
