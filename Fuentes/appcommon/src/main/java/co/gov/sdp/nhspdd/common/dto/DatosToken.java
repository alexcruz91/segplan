package co.gov.sdp.nhspdd.common.dto;


import java.util.List;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Retorna un token valido despues de autenticado
 *
 * @author Raul Londono Murillo
 * @version 1.0 14/01/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class DatosToken extends GenericoSeguridadDTO {

    private String nombreUsuario;
    private String token;
    private String codigoEntidad;
    private PermisoRolEventoDto permisos;
    private List<RolDetalle> rolDetalles;
   
}
