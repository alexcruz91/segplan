package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de las preguntas de viabilidad
 *
 * @author Nicolas Zuluaga
 * @version 1.0 28/10/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpPreguntasViabilidadDTO extends RespuestaDTO {

    private Long idPreguntaViab;

    private String pregunta;

    private Long estado;

    private String idLsDirigidoConcatenados;

    private String stringLsDirigidoConcatenados;
}
