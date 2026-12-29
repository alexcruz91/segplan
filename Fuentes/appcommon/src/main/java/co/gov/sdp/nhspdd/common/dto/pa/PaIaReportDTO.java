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
public class PaIaReportDTO extends RespuestaDTO
{
    private String pdd;
    
    private String anio;

    private String idVersion;

    private String idPlanificacion;

    private String idEntidad;

    private String idProyecto;

    private String idTipo;

    private String ubicacionRepo;

    private String nombrePlantilla;

    private String typeDocument;

}
