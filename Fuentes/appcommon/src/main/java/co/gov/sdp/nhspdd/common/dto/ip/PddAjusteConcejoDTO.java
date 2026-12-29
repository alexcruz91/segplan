package co.gov.sdp.nhspdd.common.dto.ip;


import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PddAjusteConcejo
 *
 * @author eleal@sumset.com
 * @version 1.0 16/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddAjusteConcejoDTO extends RespuestaDTO implements Serializable {

    private Long idAjuste;

    private String fechaRegistro;

    private String codUsuario;

    private String justificacion;

    private Long idPlanDesarrollo;

    private String nombrePlan;
}
