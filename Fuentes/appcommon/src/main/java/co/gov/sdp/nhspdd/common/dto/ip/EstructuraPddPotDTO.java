package co.gov.sdp.nhspdd.common.dto.ip;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad Estructura Pdd Pot
 *
 * @author Nicolas Zuluaga
 * @version 1.0 12/11/2020
 */
@Data
public class EstructuraPddPotDTO {

    private Long codNivel;

    private String descripcion;

    private Long idPlanDesarrollo;

    private String nombrePlan;

    private String complemento;

    private Long codigo;

    private String obra;

    private Long proyectoEstrategico;
}
