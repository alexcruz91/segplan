/**
 * 
 */
package co.gov.sdp.nhspdd.common.dto.seguridad;

import java.util.Date;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad RolSeguridad
 *
 * @author Bryan Muños
 * @version 1.0 06/05/2020
 */

@Data
public class RolSeguridadDTO {
	private String codigoRol;

    private String entidad;

    private String estado;

    private Date fechaCreacion;

    private Date fechaModificacion;

    private String nombre;

    private String usuarioCreacion;

    private String usuarioModificacion;

    private AplicacionSeguridadDTO segAplicacion;
}
