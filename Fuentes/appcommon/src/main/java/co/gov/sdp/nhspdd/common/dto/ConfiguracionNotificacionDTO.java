package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad ConfiguracionNotificacion
 *
 * @author Juan David
 * @version 1.0 10/03/2020
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class ConfiguracionNotificacionDTO extends RespuestaDTO {


    private Long idConfigNotificacion;

    private String mensaje;

    private String asunto;

    private Long requiereAccion;

    private String operacionOrigen;

    private Long enviarCorreo;

    private String moduloOrigen;

    private Long estado;

    private Integer diasLimite;

    private Integer diasAlerta;

}
