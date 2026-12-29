package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad Equipamiento
 *
 * @author Jose Alvaro Rodriguez
 * @version 1.0 05/03/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class EquipamientoDTO extends RespuestaDTO implements Serializable {

    private Long idEquipamento;

    private String descripcion;

    private Integer estado;

    private String nombre;

    private Long idLsSector;

    private Long idLsCategoria;

    private String nombreSector;

    private String nombreCategoria;
    
    private String stringEstado;

}
