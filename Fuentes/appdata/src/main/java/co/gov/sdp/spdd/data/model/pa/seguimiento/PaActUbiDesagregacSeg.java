package co.gov.sdp.spdd.data.model.pa.seguimiento;


import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Desagregac Seg
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_DESAGREGAC_SEG")
public class PaActUbiDesagregacSeg implements Serializable {

    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_DESAGREGA_ANUA")
    private Long idDesagregaAnua;

    @Column(name = "VIGENCIA")
    @Basic(optional = false)
    private Long vigencia;

    @Column(name = "MAGNITUD")
    @Basic(optional = true)
    private BigDecimal magnitud;

    @Column(name = "RECURSOS")
    @Basic(optional = true)
    private BigDecimal recursos;

    @JoinColumns({
            @JoinColumn(name = "ID_DESAGREGA", referencedColumnName = "ID_DESAGREGA"),
            @JoinColumn(name = "VERSION_DESGANUA_SEG", referencedColumnName = "VERSION")
    })
    @ManyToOne(optional = false)
    private PaActUbiDesagAnuaSeg idDesagrega;

    @Column(name = "VERSION")
    private Long version;

}
