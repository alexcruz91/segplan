package co.gov.sdp.spdd.data.model.pa.historicas.id;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Seg Mag Vi His ID
 * @author Freddy Sabogal
 * @version 1.0 06/01/22
 */
@Data
@Embeddable
public class PaActUbiSegMagViHisID implements Serializable {

    @Column(name = "ID_SEG_MAG_VIG")
    private Long idSegMagVig;

    @Column(name = "VERSION")
    private Long version;

}
