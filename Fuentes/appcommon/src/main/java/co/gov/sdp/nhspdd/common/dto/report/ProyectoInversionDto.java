package co.gov.sdp.nhspdd.common.dto.report;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad ProyectoInversion
 *
 * @author Adan Quintero
 * @version 1.0 27/12/2020
 */
@Data
public class ProyectoInversionDto {

    Long idProyectoInversion;
    String clasificacion;
    String nombre;
    String sector;
    String entidad;
    String estado;

}
