package co.gov.sdp.nhspdd.common.dto.bp;

import lombok.Data;

/**
 * Clase que representa el DTO de las preguntas de viabilidad ditigidas
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/2020
 */
@Data
public class BpPregViabilidadDirigDTO {

    private Long idPregDirig;

    private Long idLsDirigido;

    private String stringLsDirigido;

    private Long idPreguntaViab;

    private String stringPreguntaViab;

    /**
     * Constructor de la clase
     *
     * @param idPregDirig    valor para la variable idPregDirig
     * @param idLsDirigido   valor para la variable idLsDirigido
     * @param idPreguntaViab valor para la variable idPreguntaViab
     */
    public BpPregViabilidadDirigDTO(Long idPregDirig, Long idLsDirigido, Long idPreguntaViab) {
        super();
        this.idPregDirig = idPregDirig;
        this.idLsDirigido = idLsDirigido;
        this.idPreguntaViab = idPreguntaViab;
    }

    /**
     * Constructor de la clase
     */
    public BpPregViabilidadDirigDTO() {
    }

    private String idLsDirigidoConcatenados;

    private String stringLsDirigidoConcatenados;


}
