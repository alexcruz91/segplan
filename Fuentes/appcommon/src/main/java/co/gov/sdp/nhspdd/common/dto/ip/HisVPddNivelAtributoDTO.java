package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad HisVPddNivelAtributo
 *
 * @author eleal@sumset.com
 * @version 1.0 30/10/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class HisVPddNivelAtributoDTO extends RespuestaDTO {

    private Long idAtributo;
    private String numero;
    private String denominacion;
    private String ponderacion;
    private String nombreGerente;
    private String correoGerente;
    private Long idLsGeneroGerente;
    private String proyectoEstrategico;
    private Long idPddNivel;
    private Long idAtributoPadre;
    private String version;
}
