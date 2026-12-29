package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad HisVPddMetaProducto

 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class HisVPddMetaProductoDTO extends RespuestaDTO {
	
	private Long idMetaProducto;
    private Long idLsVerbo;
    private String magnitud;
    private Long idLsUnidadMedida;
    private String complemento;
    private Long idLsTipoAnualizacion;
    private String metaPdd;
    private String observaciones;
    private String esFormulacion;
    private Long ponderacion;
    private String bloqueaPpi;
    private Long idLsEstado;
    private Long idMetaResultado;

}
