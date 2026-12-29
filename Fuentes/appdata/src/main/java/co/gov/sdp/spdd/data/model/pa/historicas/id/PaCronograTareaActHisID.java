package co.gov.sdp.spdd.data.model.pa.historicas.id;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Cronogra Tarea Act His ID
 * @author Freddy Sabogal
 * @version 1.0 06/01/22
 */
@Data
@Embeddable
public class PaCronograTareaActHisID implements Serializable {

    @Column(name = "ID_PA_TAREA_ACT")
    private Long idTareaAct;

    @Column(name = "VERSION")
    private Long version;

}
