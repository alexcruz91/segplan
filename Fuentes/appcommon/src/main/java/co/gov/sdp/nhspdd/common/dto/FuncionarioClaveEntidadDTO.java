package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad FuncionarioClaveEntidad
 *
 * @author eleal@sumset.com
 * @version 1.0 18/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class FuncionarioClaveEntidadDTO extends RespuestaDTO implements Serializable {

    /**
     * Atributo que representa el codigo del id funcionario entidad
     */
    private Long idFuncionarioEntidad;

    /**
     * Atributo que representa el codigo entidad
     */
    private String codigoEntidad;

    /**
     * Atributo que representa el nombre
     */
    private String nombre;

    /**
     * Atributo que representa id ls funcion
     */
    private Long idLsFuncion;

    /**
     *
     */
    private String nombreIdLsFuncion;

    private String argumentoLsFuncion;

    /**
     * Atributo que representa id ls genero
     */
    private Long idLsGenero;

    /**
     *
     */
    private String nombreIdLsGenero;

    /**
     * Atributo que representa el cargo
     */
    private String cargo;

    /**
     * Atributo que representa el correo
     */
    private String correo;

}
