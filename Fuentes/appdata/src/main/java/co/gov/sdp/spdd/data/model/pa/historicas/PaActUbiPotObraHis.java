package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.bp.BpProyInvObraPot;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActUbiPotObraHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Pot Obra His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_POT_OBRA_HIS")
public class PaActUbiPotObraHis implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private PaActUbiPotObraHisID idUbiObra;
    
    @JoinColumn(name = "ID_PI_OBRA_POT", referencedColumnName = "ID_PI_OBRA_POT")
    @ManyToOne
    private BpProyInvObraPot idPiObraPot;

    @JoinColumns({
            @JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION"),
            @JoinColumn(name = "VERSION_UBI", referencedColumnName = "VERSION")
    })
    @ManyToOne(optional = false)
    private PaActUbicacionHis idPaUbicacion;

    @JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false)
    private ArgumentoListaSimple idLsEtapa;
}
