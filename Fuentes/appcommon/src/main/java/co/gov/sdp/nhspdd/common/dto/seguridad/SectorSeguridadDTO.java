/**
 *
 */
package co.gov.sdp.nhspdd.common.dto.seguridad;

import lombok.Data;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad SectorSeguridad
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
@Data
public class SectorSeguridadDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String codigoSector;

    private String descripcion;

    private String estado;
}
