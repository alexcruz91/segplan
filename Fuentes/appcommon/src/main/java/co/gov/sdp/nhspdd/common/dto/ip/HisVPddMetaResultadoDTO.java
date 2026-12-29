package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad HisVPddMetaResultado
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class HisVPddMetaResultadoDTO extends RespuestaDTO {

    private Long idMetaResultado;
    private Long idLsVerbo;
    private String magnitud;
    private Long idLsUnidadMedida;
    private String complemento;
    private Long idLsTipoAnualizacion;
    private String esFormulacion;
    private String ponderacion;
    private Long idLsEstado;
    private Long idIndicador;
    private Long idProyEstrategico;
    private Long idProbInd;


}
