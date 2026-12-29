/**
 *
 */
package co.gov.sdp.nhspdd.common.dto.seguridad;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad AplicacionSeguridad
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
@Data
public class AplicacionSeguridadDTO {
    private String codigoAplicacion;

    private String estado;

    private String nombre;

    private String codigoEntidad;

    private String urlAplicacion;
}
