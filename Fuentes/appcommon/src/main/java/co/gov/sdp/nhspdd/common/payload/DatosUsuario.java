package co.gov.sdp.nhspdd.common.payload;

import java.io.Serializable;

import lombok.Data;

/**
 * Est clase es encargada de recibir los datos del servicio rest de usuarios
 *
 * @author Bryan Muños
 * @version 1.0 06/05/2020
 */
@Data
public class DatosUsuario implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long id;
    private String usuario;
    private String nombre;
    private String tipoUsuario;
    private Integer estado;
    private String correoElectronico;
    private String telefono;
    private String codigoAplicacion;
    private String codigoEntidad;
    private String[] roles;

    /**
     * Metodo constructor que permite la inicializacion de los datos del usuario sin ningun parametro.
     */
    public DatosUsuario() {
        super();
    }

}
