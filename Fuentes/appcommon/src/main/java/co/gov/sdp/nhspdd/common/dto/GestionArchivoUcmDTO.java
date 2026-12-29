package co.gov.sdp.nhspdd.common.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Clase que representa el DTO de la entidad GestionArchivoUcm
 *
 * @author Richard Costa
 * @version 1.0 16/07/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class GestionArchivoUcmDTO extends RespuestaDTO {
    String rutaDocumento;
    String tipoDocumento;
    int idDocumento;
    String nombreDocumento;
    String codigoEntidad;
    String nombreEntidadAL;
    String codigoProyecto;
    String nombreProyecto;
    String categoria;
    String consecutivoArchivo;
    String nombreEntidadA;
    String verFichaEvi;
    String urlAuth;
    String urlService;
    String userNameUcm;
    String passwordUcm;
    String securityGroupUcm;
    long idUcm;
    byte[] contenFile;
    String reporteBytes;
    Long idProyInversion;
    Long idEstudio;
    Long idArchivoArbol;
    Long idArchivoFormula;
    Long idViabilidaResponsable;
}
