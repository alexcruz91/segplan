package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad EstructuraMeta
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class EstructuraMetaDTO extends RespuestaDTO implements Serializable {

    private Long idEstructuraMetas;

    private Integer estado;

    private Long idLsUnidadMedida;

    private Long idLsVerbo;

    private String nombreUnidadMedida;

    private String nombreVerbo;
    
    private Long tipo;
    
    private String stringEstado;
    
    private String stringTipo;

}
