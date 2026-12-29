package co.gov.sdp.spdd.data.model.pa;

import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaTareaSeg;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Tarea Seg
 *
 * @author eleal@sumset.com
 * @version 1.0 21/10/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_TAREA_SEG")
public class PaTareaSeg implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_SEG_TAREA")
    private Long idSegTarea;

    @JoinColumns({
            @JoinColumn(name = "ID_TAREA", referencedColumnName = "ID_TAREA"),
            @JoinColumn(name = "VERSION_CRONOTAREA_SEG", referencedColumnName = "VERSION")
    })
    @ManyToOne(optional = false)
    private PaCronogramaTareaSeg idTarea;

    @Basic(optional = false)
    @Column(name = "MES")
    private Long mes;

    @Basic(optional = true)
    @Column(name = "EJECUTADO")
    private Float ejecutado;

    @Basic(optional = false)
    @Column(name = "FECHA_CORTE")
    private Date fechaCorte;

    @Basic(optional = false)
    @Column(name = "VIGENCIA")
    private Long vigencia;

    @JoinColumn(name = "ID_VALIDACION", referencedColumnName = "ID_VALIDACION")
    @ManyToOne(optional = false)
    private PaAfsPlanValidacion idValidacion;

}
