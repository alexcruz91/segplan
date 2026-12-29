package co.gov.sdp.spdd.data.model.pa.seguimiento.id;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Desag Anua Seg ID
 * @author Freddy Sabogal
 * @version 1.0 02/03/22
 */
@Data
@Embeddable
public class PaActUbiDesagAnuaSegID implements Serializable {

    @Column(name = "ID_DESAGREGA")
    private Long idDesagrega;

    @Column(name = "VERSION")
    private Long version;

}
