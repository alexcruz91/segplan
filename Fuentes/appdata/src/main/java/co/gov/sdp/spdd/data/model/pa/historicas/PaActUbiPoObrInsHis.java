package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.ip.PotProyectoInstrumento;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActUbiPoObrInsHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Po Obr Ins His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_PO_OBR_INS_HIS")
public class PaActUbiPoObrInsHis implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private PaActUbiPoObrInsHisID idPotInstr;

    @JoinColumns({
            @JoinColumn(name = "ID_UBI_OBRA", referencedColumnName = "ID_UBI_OBRA"),
            @JoinColumn(name = "VERSION_POT", referencedColumnName = "VERSION")
    })
    @ManyToOne(optional = false)
    private PaActUbiPotObraHis idUbiObra;
    
    @JoinColumn(name = "ID_PROYECTO_INSTRUMENTO", referencedColumnName = "ID_PROYECTO_INSTRUMENTO")
    @ManyToOne(optional = false)
    private PotProyectoInstrumento idProyectoInstrumento;

    @JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false)
    private ArgumentoListaSimple idLsEtapa;
}
