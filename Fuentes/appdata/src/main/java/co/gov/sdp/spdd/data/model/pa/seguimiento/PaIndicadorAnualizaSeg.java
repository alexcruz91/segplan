package co.gov.sdp.spdd.data.model.pa.seguimiento;


import co.gov.sdp.spdd.data.model.pa.PaIndicador;
import co.gov.sdp.spdd.data.model.pa.seguimiento.id.PaIndicadorAnualizaSegID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Indicador Anualiza Seg
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_INDICADOR_ANUALIZA_SEG")
public class PaIndicadorAnualizaSeg implements Serializable {

    @EmbeddedId
    private PaIndicadorAnualizaSegID idAnualizaInd;

    @Column(name = "MAGNITUD")
    private BigDecimal magnitud;

    @Column(name = "VIGENCIA")
    private Long vigencia;

    @JoinColumns({
            @JoinColumn(name = "ID_PA_INDICADOR", referencedColumnName = "ID_PA_INDICADOR"),
            @JoinColumn(name = "VERSION_INDICADOR_SEG", referencedColumnName = "VERSION")
    })
    @ManyToOne(optional = false)
    private PaIndicadorSeg idPaIndicador;

}
