package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad BpProyInvPreguntaVia
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvPreguntaViaDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long idPreguntaEstado;

    private Long estado;

    private Long idPregDirig;

    private Long idPreguntaViab;

    private String pregunta;

    private Long idLsDirigido;

    private String stringLsDirigido;

    private String argumentoLsDirigido;

    private Long idProyInversion;

    private String idsPregDirigConcatenadas;

    private Long esSeleccionCompleta;

    private Long modificarPestania;

    private Long esAdscrita;

    /**
     * Constructor de la clase
     *
     * @param idPreguntaEstado valor para la variable idPreguntaEstado
     * @param estado           valor para la variable estado
     * @param idPregDirig      valor para la variable idPregDirig
     * @param idProyInversion  valor para la variable idProyInversion
     * @param bandera          valor para la variable bandera
     */
    public BpProyInvPreguntaViaDTO(Long idPreguntaEstado, Long estado, Long idPregDirig, Long idProyInversion, String bandera) {
        super();
        this.idPreguntaEstado = idPreguntaEstado;
        this.estado = estado;
        this.idPregDirig = idPregDirig;
        this.idProyInversion = idProyInversion;
    }

    /**
     * Constructor de la clase
     */
    public BpProyInvPreguntaViaDTO() {
    }

}
