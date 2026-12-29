package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad ListaSimple
 *
 * @author Raul Londono Murillo
 * @version 1.0 17/12/2019
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ListaSimpleDTO extends RespuestaDTO implements Serializable {

    private Long idListaSimple;

    private String descripcion;

    private String nombre;

}
