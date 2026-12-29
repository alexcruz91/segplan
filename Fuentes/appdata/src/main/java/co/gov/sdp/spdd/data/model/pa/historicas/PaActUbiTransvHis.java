package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.ip.PddSubtemaTransversal;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActUbiTransvHisID;
import lombok.Data;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Transv His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_TRANSV_HIS")
public class PaActUbiTransvHis implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private PaActUbiTransvHisID idUbiTransv;
    
    @NotFound(action = NotFoundAction.IGNORE)
    @JoinColumns({
            @JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION"),
            @JoinColumn(name = "VERSION_UBI", referencedColumnName = "VERSION")
    })
    @ManyToOne(optional = false)
    private PaActUbicacionHis idPaUbicacion;
    
    @JoinColumn(name = "ID_SUBTEMA", referencedColumnName = "ID_SUBTEMA")
    @ManyToOne(optional = false)
    private PddSubtemaTransversal idSubtema;

    @JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false)
    private ArgumentoListaSimple idLsEtapa;
}

