package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la informacion en modulo de reportes CRP
 *
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaUiReportDTO extends RespuestaDTO
{
    private String pdd;

    private String version;

    private String idLsProceso;

    private String anio;

    private String idPlanificacion;

    private String fecha;

    private String idValidacion;

    private String idProyecto;

    private String urlMapa;

    private String idPaUbicacion;

    private String ubicacionRepo;

    private String nombrePlantilla;

    private String typeDocument;

    private String localidad;

    private String idEntidad;
    private String usuarioSolicitud;
    private boolean esAdminAFS;
    private String filtrosUtilizados;
}
