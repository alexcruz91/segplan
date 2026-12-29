package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad HistorialSectorial
 *
 * @author Bryan Muños
 * @version 1.0 20/04/2020
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class HistorialSectorialDTO extends RespuestaDTO {

    private String codigoHisSectorial;

    private String nombre;

    private String actoAdministrativo;

    private String activo;

    private String fechaInicio;

    private String fechaFin;

    private String codigoEntidad;

    //nombre del sector
    private String descripcion;

    private String codigoDistrital;

}
