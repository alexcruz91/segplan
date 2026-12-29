package co.gov.sdp.spdd.data.model.pa.historicas.id;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Actividad Asociada His ID
 * @author Freddy Sabogal
 * @version 1.0 04/01/22
 */
@Data
@Embeddable
public class PaActiividadAsociadaHisID implements Serializable {

    @Column(name = "ID_PA_ACTIVIDAD")
    private Long idPaActividad;

    @Column(name = "VERSION")
    private Long version;

}
