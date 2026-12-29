package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad ListaCompuesta
 *
 * @author Raul Londono Murillo
 * @version 1.0 17/12/2029
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class ListaCompuestaDTO extends RespuestaDTO {

    private Long idListaCompuesta;

    private String descripcion;

    private String nombre;

    private String tabla;

}
