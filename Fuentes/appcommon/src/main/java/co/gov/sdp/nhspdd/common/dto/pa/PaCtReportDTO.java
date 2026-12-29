package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la informacion en modulo de reportes Inconsistencias y alertas
 *
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaCtReportDTO extends RespuestaDTO
{
    private String pdd;
    
    private String anio;
    
    private String idVersion;

    private String idValidacion;

    private String idPlanificacion;

    private String idEntidad;

    private String idNivel1;

    private String idNivel2;

    private String idNivel3;

    private String idProceso;

    private String idProyecto;

    private Boolean isHistoric;

    private String ubicacionRepo;

    private String nombrePlantilla;

    private String typeDocument;

    private String usuarioSolicitud;
    private boolean esAdminAFS;
    private String filtrosUtilizados;
}
