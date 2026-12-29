package co.gov.sdp.nhspdd.common.dto.pa;


import lombok.Data;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PaCronoTareaActSeg
 *
 * @author Freddy Sabogal
 * @version 1.0 07/10/2021
 */
@Data
public class PaCronoTareaActSegDTO {

    Long idPaTareaActividad;
    Long idTarea;
    Long idActividad;
    String descripcionActividad;

    private String procesoActividad;
    private BigDecimal magnitudActividad;
    private Long idLsUnidadMedidaAtividad;
    private String stringLsUnidadMedidaActividad;
    private Long codigo;
}
