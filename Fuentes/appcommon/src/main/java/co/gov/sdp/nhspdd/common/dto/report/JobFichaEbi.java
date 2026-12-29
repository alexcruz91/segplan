package co.gov.sdp.nhspdd.common.dto.report;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad
 *
 * @author Adan Quintero
 * @version 1.0 21/09/2021
 */
@Data
public class JobFichaEbi {

    Long idSolicitud;
    String idArchivoUCMArbol;
    String idArchivoUCMFormulacion;
    String usuario;
    String idProyInversion;
    String nombreEntidad;
    String aplicaMeta;
    String adjunto;
    String version;
    String urlDescargaPublica;
    String urlDescargaPrivada;
    String rol;
    String fechaSolicitud;

}
