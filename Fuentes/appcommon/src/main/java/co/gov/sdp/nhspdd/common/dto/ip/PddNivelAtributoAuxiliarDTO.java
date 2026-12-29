package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PddNivelAtributoAuxiliar
 *
 * @author eleal@sumset.com
 * @version 1.0 16/10/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddNivelAtributoAuxiliarDTO extends RespuestaDTO {

    private Long idAtributoPrimerNivel;
    private String denominacionPrimerNivel;

    private Long idAtributoSegundoNivel;
    private String denominacionSegundoNivel;

    private Long idAtributoUltimoNivel;
    private String denominacionUltimoNivel;

    private String primerNivelDescripcion;
    private String segundoNivelDescripcion;
    private String tercerNivelDescripcion;
}
