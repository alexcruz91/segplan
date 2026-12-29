package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la informacion en modulo de reportes CRP
 *
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaCrpReportDTO extends RespuestaDTO
{
    private String pdd;

    private String idAlcaldia;

    private String idProyecto;

    private String ubicacionRepo;

    private String nombrePlantilla;

    private String typeDocument;
}
