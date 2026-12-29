package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad HisVPddIndicador
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class HisVPddIndicadorDTO extends RespuestaDTO {
	
	private Long idIndicador;
    private String nombre;
    private String tipo;
    private String lineaBaseDesc;
    private String fuente;
    private String yearLineaBase;
    private String informacionSoporte;
    private String lineaBase;
    private String magnitudLb;
    private String magnitud;
    private String periodicidad;
    private Integer idLsEstado;
    private String fuenteExterna;
    private Long idArchivo;

}
