package co.gov.sdp.spdd.data.model.pa;

import co.gov.sdp.spdd.data.model.bp.BpProyInvActividad;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaTareaSeg;
import lombok.Data;

import javax.persistence.*;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Crono Tarea Act Seg
 * @author Freddy Sabogal
 * @version 1.0 07/10/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_CRONO_TAREA_ACT_SEG")
public class PaCronoTareaActSeg {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PA_TAREA_ACT")
    private Long idTareaAct;

    @JoinColumns({
            @JoinColumn(name = "ID_TAREA", referencedColumnName = "ID_TAREA"),
            @JoinColumn(name = "VERSION_CRONOTAREA_SEG", referencedColumnName = "VERSION")
    })
    @ManyToOne(optional = false)
    private PaCronogramaTareaSeg idPaCronogramaTarea;

    @Basic(optional = false)
    @JoinColumn(name = "ID_ACTIVIDAD", referencedColumnName = "ID_ACTIVIDAD")
    @ManyToOne(optional = false)
    private BpProyInvActividad idActividad;

    @Column(name = "VERSION")
    private Long version;
}
