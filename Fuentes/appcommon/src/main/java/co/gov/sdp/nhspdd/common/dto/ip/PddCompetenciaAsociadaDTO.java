package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.naming.directory.SearchResult;
import java.io.Serializable;

/**
 * Clase que persiste la tabla PDD_COMPETENCIA_ASOCIADA de la BD.
 * @author DANIEL
 * @version 1.0 19/03/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddCompetenciaAsociadaDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;
	
	private Long idCompetencia;
	
    private Long idLsCompetencia;
    
    private String nombreCompetencia;
    
    private Long idLsSector;
    
    private String nombreSector;
    
   
	
}
