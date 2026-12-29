package co.gov.sdp.nhspdd.common.dto.report;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad IniciativaCiudadana
 *
 * @author Adan Quintero
 * @version 1.0 27/12/2020
 */
@Data
public class IniciativaCiudadanaDTO {

    private Long iniciativaCiudadana;
    private String estado;
    private String nombreIniciativa;
    private String origenIniciativa;
    private String lineaInversion;
    private String planDesarrollo;
    private String sector;
    private String conceptop;
    private String viabilidad;

}
