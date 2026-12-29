package co.gov.sdp.spdd.data.model.pa.seguimiento;


import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.pa.seguimiento.id.PaActUbiEtarAnualSegID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Etar Anual Seg
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_ETAR_ANUAL_SEG")
public class PaActUbiEtarAnualSeg implements Serializable {

    @EmbeddedId
    private PaActUbiEtarAnualSegID idEtAnual;

    @Column(name = "MAGNITUD")
    @Basic(optional = false)
    private BigDecimal magnitud;

    @Column(name = "VIGENCIA")
    @Basic(optional = false)
    private Long vigencia;

    @JoinColumns({
            @JoinColumn(name = "ID_UBI_ETARIO", referencedColumnName = "ID_UBI_ETARIO"),
            @JoinColumn(name = "VERSION_ETARIO_SEG", referencedColumnName = "VERSION")
    })
    @ManyToOne(optional = false)
    private PaActUbiEtarioSeg idUbiEtario;

    @JoinColumn(name = "ID_LS_TIPOLOGIA", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false)
    private ArgumentoListaSimple idLsTipologia;

}
