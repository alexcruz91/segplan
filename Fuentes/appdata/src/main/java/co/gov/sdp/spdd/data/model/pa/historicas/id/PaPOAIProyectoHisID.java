package co.gov.sdp.spdd.data.model.pa.historicas.id;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa POAI Proyecto His ID
 * @author Freddy Sabogal
 * @version 1.0 28/01/22
 */
@Data
@Embeddable
public class PaPOAIProyectoHisID implements Serializable {

    @Column(name = "ID_POAI_PROYECTO")
    private Long idPOAIProyecto;

    @Column(name = "ID_APERTURA")
    private Long idApertura;

}
