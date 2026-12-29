package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la informacion en modulo de reportes Inconsistencias y alertas
 *
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaCgReportDTO extends RespuestaDTO
{
    private String pdd;
    
    private String anio;

    private String idVersion;

    private String idValidacion;

    private String idPlanificacion;

    private String idEntidad;

    private String idNivel1;
    
    private String idNivel2;

    private String idSector;

    private String idLineaInversion;

    private String idProyecto;

    private String ubicacionRepo;

    private String nombrePlantilla;

    private String typeDocument;
    
    private Boolean isHistoric;

    private String usuarioSolicitud;
    private boolean esAdminAFS;
    private String filtrosUtilizados;

}
