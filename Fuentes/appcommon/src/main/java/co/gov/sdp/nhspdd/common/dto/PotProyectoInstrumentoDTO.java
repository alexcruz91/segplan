package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PotProyectoInstrumento
 *
 * @author Nicolas Zuluaga
 * @version 1.0 09/11/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PotProyectoInstrumentoDTO extends RespuestaDTO implements Serializable {

    private Long idProyectoInstrumento;

    private Integer estado;

    private Long idPotInstrumento;

    private Long idPotProyecto;

    private String nombreInstrumento;

    private String nombrePotProyecto;

    private String codigoPotInstrumento;

    private String codigoPotProyecto;

    private String stringEstado;

    private String idPotInstrumentoConcatenado;

    private String stringPotInstrumentoConcatenado;

    private String codigoPotInstrumentoConcatenado;

    private String codigoYStringPotInstumentoConcatendo;

    /**
     * Metodo constructor que permite la inicializacion de un PotProyectoInstrumento con los datos indicados en la parametrizacion
     *
     * @param idProyectoInstrumento valor para la variable idProyectoInstrumento
     * @param estado                valor para la variable estado
     * @param idPotInstrumento      valor para la variable idPotInstrumento
     * @param idPotProyecto         valor para la variable idPotProyecto
     */
    public PotProyectoInstrumentoDTO(Long idProyectoInstrumento, Integer estado, Long idPotInstrumento,
                                     Long idPotProyecto) {
        super();
        this.idProyectoInstrumento = idProyectoInstrumento;
        this.estado = estado;
        this.idPotInstrumento = idPotInstrumento;
        this.idPotProyecto = idPotProyecto;
    }

    /**
     * Metodo constructor que permite la inicializacion de un PotProyectoInstrumento sin ningun parametro.
     */
    public PotProyectoInstrumentoDTO() {
    }


}
