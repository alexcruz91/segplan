package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad ComponenteGestionUsuario
 *
 * @author Freddy Sabogal
 * @version 1.0 09/12/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ComponenteGestionUsuarioDTO extends RespuestaDTO {

    private Long idGestionUsuario;

    private Long numero;

    private String codigoUsuario;

    private Long idComponenteGestion;

    private String denominacion;

    private String stringConcatenado;


}
