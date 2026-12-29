package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad
 *
 * @author eleal@sumset.com
 * @version 1.0 07/10/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class EntidadDTO extends RespuestaDTO implements Serializable {

    private String codigoEntidad;

    private Integer gestionProyectos;

    private Integer gestionUsuarios;

    private Long idLsClasificacion;
    
    // Este es el resultado
    private String resultadoLsClasificacion;
    
    // Este es el argumento
    private String stringClasificacion;

    private Long idLsAsociacion;
    
    private String stringAsociacion;
    
    private String argumentoLsAsociacion;

    private Long idBancoProyecto;
    
    private String stringBancoProyecto;
    
    private String sector;
    
    private String nombreEntidad;
    
    private String actoAdmin;
    
    private Boolean tieneAlMenosUnProyectoAsociadoAPotVigente;
    
    private String idSector;
    
    

}
