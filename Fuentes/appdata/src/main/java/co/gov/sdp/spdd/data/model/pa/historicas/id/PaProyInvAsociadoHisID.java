package co.gov.sdp.spdd.data.model.pa.historicas.id;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Proy Inv Asociado His ID
 * @author Freddy Sabogal
 * @version 1.0 01/09/22
 */
@Data
@Embeddable
public class PaProyInvAsociadoHisID implements Serializable {

    @Column(name = "ID_PA_PROY_INV")
    private Long idPaProyInv;

    @Column(name = "APERTURA")
    private Long apertura;

}
