package co.gov.sdp.spdd.data.model.pa.historicas.id;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa POAI V Actividad His ID
 * @author Freddy Sabogal
 * @version 1.0 28/01/22
 */
@Data
@Embeddable
public class PaPOAIVActividadHisID implements Serializable {

    @Column(name = "ID_PA_POAI_V_ACT")
    private Long idPaPOAIVAct;

    @Column(name = "ID_APERTURA")
    private Long idApertura;

}
