package co.gov.sdp.spdd.data.model.pa.seguimiento;


import co.gov.sdp.spdd.data.model.bp.BpProyInvEtnico;
import co.gov.sdp.spdd.data.model.pa.seguimiento.id.PaActUbiEtaGrupoSegID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Eta Grupo Seg
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_ETA_GRUPO_SEG")
public class PaActUbiEtaGrupoSeg implements Serializable {

    @EmbeddedId
    private PaActUbiEtaGrupoSegID idEtGrupo;

    @JoinColumns({
            @JoinColumn(name = "ID_UBI_ETARIO", referencedColumnName = "ID_UBI_ETARIO"),
            @JoinColumn(name = "VERSION_ETARIO_SEG", referencedColumnName = "VERSION")
    })
    @ManyToOne(optional = false)
    private PaActUbiEtarioSeg idUbiEtario;

    @JoinColumn(name = "ID_ETNICO", referencedColumnName = "ID_ETNICO")
    @ManyToOne(optional = false)
    private BpProyInvEtnico idEtnico;

}
