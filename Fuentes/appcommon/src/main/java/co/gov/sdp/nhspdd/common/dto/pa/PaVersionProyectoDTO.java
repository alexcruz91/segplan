package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaVersionProyectoDTO
 *
 * @author Jaider Pinto
 * @version 1.0 27/01/2023
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaVersionProyectoDTO extends RespuestaDTO {

    private Long idVersionProyecto;

    private Long idProyInversion;

    private Long idPlanApertura;

    private Long idPlanValidacion;
}

