package co.gov.sdp.spdd.data.model.pa.seguimiento;


import co.gov.sdp.spdd.data.model.bp.BpProyInvPoblacion;
import co.gov.sdp.spdd.data.model.pa.PaActUbicacion;
import co.gov.sdp.spdd.data.model.pa.seguimiento.id.PaActUbiEtarioSegID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Etario Seg
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_ETARIO_SEG")
public class PaActUbiEtarioSeg implements Serializable {

    @EmbeddedId
    private PaActUbiEtarioSegID idUbiEtario;

    @Column(name = "MAGNITUD")
    @Basic(optional = false)
    private BigDecimal magnitud;

    @JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION")
    @ManyToOne(optional = false)
    private PaActUbicacion idPaUbicacion;

    @JoinColumn(name = "ID_POBLACION", referencedColumnName = "ID_POBLACION")
    @ManyToOne(optional = false)
    private BpProyInvPoblacion idPoblacion;

}
