package co.gov.sdp.nhspdd.common.dto.bp;

import java.io.Serializable;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad BpProyInvGrupo
 *
 * @author Nicolas Zuluega
 * @version 1.0 25/08/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvGrupoDTO extends RespuestaDTO implements Serializable{

    private Long idGrupoProy;

    private Long idLsGrupo;
    
    private String nombreIdLsGrupo;
    
    private Long numero;

    private String descripcion;

    private Long idProyInversion;
    
}
