package co.gov.sdp.spdd.data.model.pa.seguimiento;


import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Et Gr Anua Seg
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_ET_GR_ANUA_SEG")
public class PaActUbiEtGrAnuaSeg implements Serializable {

    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_UBI_GR_ANUAL")
    private String idUbiGrAnual;

    @Column(name = "VIGENCIA")
    @Basic(optional = false)
    private String vigencia;

    @Column(name = "MAGNITUD")
    @Basic(optional = false)
    private BigDecimal magnitud;

    @JoinColumns({
            @JoinColumn(name = "ID_ET_GRUPO", referencedColumnName = "ID_ET_GRUPO"),
            @JoinColumn(name = "VERSION_ETAGRUPO_SEG", referencedColumnName = "VERSION")
    })
    @ManyToOne(optional = false)
    private PaActUbiEtaGrupoSeg idEtGrupo;

    @Column(name = "VERSION")
    private Long version;

}
