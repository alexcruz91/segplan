package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * Clase que representa el DTO de la entidad VPlanificacionesEntidad
 *
 * @author Pedro Pabon
 * @version 1.0 16/05/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class VPlanificacionesEntidadDTO extends RespuestaDTO {

    private String tipo;
    private Long idValidacion;
    private String codigoEntidad;
    private Date fecha;
    private Long idPlanificacion;
    private Long vigencia;
    private Long idPlanDesarrollo;
}
