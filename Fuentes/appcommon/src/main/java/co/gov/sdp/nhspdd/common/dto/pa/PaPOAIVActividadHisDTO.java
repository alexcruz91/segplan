package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PaPOAIVActividadHis
 *
 * @author Freddy Sabogal
 * @version 1.0 28/01/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaPOAIVActividadHisDTO extends RespuestaDTO {

    private String nombreCompletoActividad;

    private Long consecutivoActividad;

    private Long idPaPOAIVAct;

    private Long idPaPOAIVProy;

    private Long idPaActividad;

    private BigDecimal magnitud;

    private BigDecimal recursos;

}
