package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActUbiEtGrAnuaHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Et Gr Anua His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_ET_GR_ANUA_HIS")
public class PaActUbiEtGrAnuaHis implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private PaActUbiEtGrAnuaHisID idUbiGrAnual;
    
    @Basic(optional = false)
    @Column(name = "VIGENCIA")
    private Long vigencia;
    
    @Basic(optional = false)
    @Column(name = "MAGNITUD")
    private Long magnitud;

    @JoinColumns({
            @JoinColumn(name = "ID_ET_GRUPO", referencedColumnName = "ID_ET_GRUPO"),
            @JoinColumn(name = "VERSION_UBI_ET_GR_ANUA", referencedColumnName = "VERSION")
    })
    @ManyToOne
    private PaActUbiEtariGrpoHis idEtGrupo;

    @JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false)
    private ArgumentoListaSimple idLsEtapa;

    @Column(name = "ID_VALIDACION")
    private Long idValidacion;
    
}
