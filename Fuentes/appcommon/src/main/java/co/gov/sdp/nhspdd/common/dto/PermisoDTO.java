package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad Permiso
 *
 * @author Raul Londono Murillo
 * @version 1.0 17/12/2019
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PermisoDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String codigoPermiso;
    private String nombre;
    private Character estado;
    private Integer nivel;
    private String padre;
    private String url;
    private String metodo;
    private Character tipo;
    private String codigoAplicacion;

    /**
     * Metodo constructor que permite la inicializacion de un Permiso sin ningun parametro.
     */
    public PermisoDTO() {
        super();
    }

}
