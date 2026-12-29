package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad ProyectosInversionUsuario
 *
 * @author Nicolas Zuluaga
 * @version 1.0 05/10/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ProyectosInversionUsuarioDTO extends RespuestaDTO {

    private Long idProyectoUsuario;

    private Long idProyectoInversion;

    private Long codigoProyecto;

    private String nombreProyecto;

    private String codigoUsuario;

    private String nombre;

    private String stringConcatenado;

    private String codigoEntidad;

    private Long idPlanDesarrollo;


}
