package co.gov.sdp.nhspdd.common.dto.bp;


import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad BpProyInvPolitica
 *
 * @author eleal@sumset.com
 * @version 1.0 28/03/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvPoliticaDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	private Long idProyPolitica;
	
    private Long idPolPub;
    
    private String stringPolPub;
    
    private Long idProyInversion;
    
    private String stringProyInversion;
    
    private String idsPolPubConcatenados;

    private Long idProyPoliticaPadre;

    private Long idPaUbicacion;
   
}
