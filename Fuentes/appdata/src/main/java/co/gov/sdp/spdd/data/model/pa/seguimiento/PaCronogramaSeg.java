package co.gov.sdp.spdd.data.model.pa.seguimiento;


import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.model.pa.seguimiento.id.PaCronogramaSegID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Cronograma Seg
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_CRONOGRAMA_SEG")
public class PaCronogramaSeg implements Serializable {

    @EmbeddedId
    private PaCronogramaSegID idPaCronograma;

    @Basic(optional = false)
    @Column(name = "VIGENCIA")
    private Long vigencia;

    @Basic(optional = false)
    @Column(name = "SUM_POND")
    private Long sumPond;

    @Basic(optional = false)
    @JoinColumn(name = "ID_PROY_INVERSION", referencedColumnName = "ID_PROY_INVERSION")
    @ManyToOne(optional = false)
    private BpProyectoInversion idProyInversion;

}
