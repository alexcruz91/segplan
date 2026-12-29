package co.gov.sdp.spdd.data.model.pa.seguimiento;


import co.gov.sdp.spdd.data.model.pa.PaActUbicacion;
import co.gov.sdp.spdd.data.model.pa.seguimiento.id.PaActUbiDesagAnuaSegID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Desag Anua Seg
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_DESAG_ANUA_SEG")
public class PaActUbiDesagAnuaSeg implements Serializable {

    @EmbeddedId
    private PaActUbiDesagAnuaSegID idDesagrega;

    @Basic(optional = false)
    @Column(name = "VIGENCIA")
    private Long vigencia;

    @JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION")
    @ManyToOne(optional = false)
    private PaActUbicacion idPaUbicacion;

    @Basic(optional = false)
    @Column(name = "VIG_ORIGEN")
    private Long vigOrigen;

}
