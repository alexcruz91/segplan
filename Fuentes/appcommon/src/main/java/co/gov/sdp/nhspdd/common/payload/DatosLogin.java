package co.gov.sdp.nhspdd.common.payload;

import co.gov.sdp.nhspdd.common.dto.AuditoriaLoginLogout;
import lombok.Data;

/**
 * Clase que recibe las credenciales de acceso para autenticación
 *
 * @author Freddy Sabogal
 * @version 1.0 24/12/2021
 */
@Data
public class DatosLogin {

    private String nombreUsuario;
    private String contrasenia;
    private String aplicacion;
    private String tipoUsuario;
    //Indica si es obligatorio consumir el servicio de Auditoria registerLogin
    private boolean obligatorioAuditoria;

    private AuditoriaLoginLogout auditoriaLoginLogout;

    /**
     * Metodo constructor que permite la inicializacion de los datos de logueo sin ningun parametro.
     */
    public DatosLogin() {
        super();
    }

}
