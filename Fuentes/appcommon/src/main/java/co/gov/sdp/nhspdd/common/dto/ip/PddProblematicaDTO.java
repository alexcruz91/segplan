/**
 *
 */
package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PddProblematica
 *
 * @author Niclas Zuluaga
 * @version 1.0 01/02/2021
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class PddProblematicaDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idProblematica;
    private String problematica;
    private String descripcion;
    private String causas;
    private String consecuencias;
    private String objetivo;
    private Long idLsLocalizacion;
    private String localizacion;
    private Long idLsSublocalizacion;
    private String subLocalizacion;
    private Long idLzUpzUpr;
    private String upzUpr;
    private Long idCompromiso;

    private String idLsSublocalizacionConcatenadas;
    private String idLzLsUpzUprConcatenadas;
    private String idLsSublocalizacionYIdLzLsUpzUprConcatenadas;
}
