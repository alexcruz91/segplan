package co.gov.sdp.nhspdd.common.dto.report;

import lombok.Data;
import java.util.Date;

/**
 * Clase que representa el DTO de la entidad FichaEbiBuscar
 *
 * @author Adan Quintero
 * @version 1.0 04/01/2021
 */
@Data
public class FichaEbiBuscarDto {
    private String nombreProyecto;
    private String nivel1;
    private String nivel2;
    private String version;
    private String entidad;
    private Date fechaVersion;
    private Long codigoPRoyecto;
    private Long idProyecto;
}
