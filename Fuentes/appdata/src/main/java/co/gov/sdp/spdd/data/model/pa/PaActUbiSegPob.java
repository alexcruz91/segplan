package co.gov.sdp.spdd.data.model.pa;

import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtarioSeg;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Seg Pob
 * @author Nicolas Zuluaga
 * @version 1.0 03/09/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_SEG_POB")
public class PaActUbiSegPob implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_SEG_POB")
    private Long idSegPob;

    @JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION")
    @ManyToOne(optional = false)
    private PaActUbicacion idPaUbicacion;

    @JoinColumns({
            @JoinColumn(name = "ID_UBI_ETARIO", referencedColumnName = "ID_UBI_ETARIO"),
            @JoinColumn(name = "VERSION_ETARIO_SEG", referencedColumnName = "VERSION")
    })
    @ManyToOne(optional = false)
    private PaActUbiEtarioSeg idUbiEtario;

    @Basic(optional = true)
    @Column(name = "CANTIDAD")
    private Long cantidad;

    @JoinColumn(name = "ID_PLANIFICACION", referencedColumnName = "ID_PLANIFICACION")
    @ManyToOne(optional = false)
    private PaAfsPlanificacion idPlanificacion;

}
