package co.gov.sdp.spdd.data.model.pa.seguimiento;


import co.gov.sdp.spdd.data.model.pa.PaCronogramaTarea;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Cronograma Program Seg
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_CRONOGRAMA_PROGRAM_SEG")
public class PaCronogramaProgramSeg implements Serializable {

    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PROGRAMACION")
    private Long idProgramacion;

    @Basic(optional = false)
    @Column(name = "mes")
    private Long mes;

    @Basic(optional = false)
    @Column(name = "VIGENCIA")
    private Long vigencia;

    @Basic(optional = false)
    @Column(name = "VALOR")
    private Float valor;

    @JoinColumns({
            @JoinColumn(name = "ID_TAREA", referencedColumnName = "ID_TAREA"),
            @JoinColumn(name = "VERSION_CRONOTAREA_SEG", referencedColumnName = "VERSION")
    })
    @ManyToOne(optional = false)
    private PaCronogramaTareaSeg idTarea;

    @Column(name = "VERSION")
    private Long version;

}
