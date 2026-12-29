package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.PaAfsPlanificacion;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActUbiSegPobHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Seg Pob His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_SEG_POB_HIS")
public class PaActUbiSegPobHis implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private PaActUbiSegPobHisID idSegPob;

    @JoinColumns({
            @JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION"),
            @JoinColumn(name = "VERSION_UBI", referencedColumnName = "VERSION")
    })
    @ManyToOne(optional = false)
    private PaActUbicacionHis idPaUbicacion;

    @JoinColumns({
            @JoinColumn(name = "ID_UBI_ETARIO", referencedColumnName = "ID_UBI_ETARIO"),
            @JoinColumn(name = "VERSION_UBI_ETARIO", referencedColumnName = "VERSION")
    })
    @ManyToOne(optional = false)
    private PaActUbiEtarioHis idUbiEtario;

    @Basic(optional = true)
    @Column(name = "CANTIDAD")
    private Long cantidad;

    @JoinColumn(name = "ID_PLANIFICACION", referencedColumnName = "ID_PLANIFICACION")
    @ManyToOne(optional = false)
    private PaAfsPlanificacion idPlanificacion;

}
