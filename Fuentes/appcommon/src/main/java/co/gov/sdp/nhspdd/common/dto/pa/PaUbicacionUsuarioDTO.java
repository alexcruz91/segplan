package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaUbicacionUsuario
 *
 * @author Freddy Sabogal
 * @version 1.0 19/08/2021
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaUbicacionUsuarioDTO extends RespuestaDTO {

    private String usuario;

    private String password;

    private String tipoUsuario;

}
