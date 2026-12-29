package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad ComponenteGasto
 *
 * @author Juan David
 * @version 1.0 12/03/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ComponenteGastoDTO extends RespuestaDTO implements Serializable {

    private Long idComponenteGasto;

    private Long codigoComponente;

    private Integer estado;

    private String nombreComponente;

    private Long idLsTipoProyecto;

    private String tipoProyecto;
    
    private String stringEstado;

}
