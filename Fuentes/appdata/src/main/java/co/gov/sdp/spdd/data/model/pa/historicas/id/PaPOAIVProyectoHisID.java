package co.gov.sdp.spdd.data.model.pa.historicas.id;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa POAI V Proyecto His ID
 * @author Freddy Sabogal
 * @version 1.0 28/01/22
 */
@Data
@Embeddable
public class PaPOAIVProyectoHisID implements Serializable {

    @Column(name = "ID_PA_POAI_V_PROY")
    private Long idPaPOAIVProy;

    @Column(name = "ID_APERTURA")
    private Long idApertura;

}
