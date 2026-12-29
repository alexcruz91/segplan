package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad ArgumentoListaSimple
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ArgumentoListaSimpleDTO extends RespuestaDTO implements Serializable {

    private Long idArgumento;

    private String argumento;

    private Integer estado;

    private String resultado;

    private Long idListaSimple;
    
    private String stringEstado;

}
