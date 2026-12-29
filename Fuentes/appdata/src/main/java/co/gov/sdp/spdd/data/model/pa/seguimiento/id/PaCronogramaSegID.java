package co.gov.sdp.spdd.data.model.pa.seguimiento.id;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Cronograma Seg ID
 * @author Freddy Sabogal
 * @version 1.0 02/03/22
 */
@Data
@Embeddable
public class PaCronogramaSegID implements Serializable {

    @Column(name = "ID_PA_CRONOGRAMA")
    private Long idPaCronograma;

    @Column(name = "VERSION")
    private Long version;

}
