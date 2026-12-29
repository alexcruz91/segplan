package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad UsuarioEntidad
 *
 * @author Freddy Sabogal
 * @version 1.0 27/07/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class UsuarioEntidadDTO extends RespuestaDTO {

    private Long idUsuarioEntidad;

    // Campo utilizado para el filtro (utilizado en el like del repo)
    private String codigoUsuario;

    // Campo utilizado para el filtro (utilizado en el like del repo)
    private String codigoEntidad;

    private String nombreEntidad;

    private String stringConcatenado;

    private Long modificarDatos;

    private String stringModificar;

    private Long idBancoProyecto;

    private String stringBancoProyecto;

    // Campo utilizado para una busqueda (utilizado en el equal del repo)
    private String codigoUsuarioBusqueda;
    private String codigoEntidadBusqueda;

    private Long idLsClasificacionEntidad;

}
