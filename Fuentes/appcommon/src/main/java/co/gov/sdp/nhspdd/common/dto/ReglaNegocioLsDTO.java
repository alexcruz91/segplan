package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad ReglaNegocioLs
 *
 * @author Nicolas Zuluaga
 * @version 1.0 09/09/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ReglaNegocioLsDTO extends RespuestaDTO {
	
    private String llave;
    
    private Long valor;
    
    private String resultado;
    
    private String argumento;
	
}
