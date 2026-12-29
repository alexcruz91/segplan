package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad AuditoriaLoginLogout
 *
 * @author Freddy Sabogal
 * @version 1.0 12/01/2022
 */

@EqualsAndHashCode(callSuper = true)
@Data
public class AuditoriaLoginLogout extends RespuestaDTO {

    private Long id;
    private String accion;
    private String usuario;
    private String ip;
    private Long fecha;
    private Long fechaLogin;
    private Long fechaLogout;
    private String sistema;
    private String origen;
    private String token;

}
