package co.gov.sdp.nhspdd.common.dto.bp;

import java.io.Serializable;
import java.math.BigInteger;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad BpProyInvPoblacionDTO
 * @author LUIS FIGUEROA
 * @version 1.0 02/06/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvPoblacionDTO extends RespuestaDTO implements Serializable{
	private Long idPoblacion;
    
    private BigInteger numero;
    
    private String numeroString;
    
    private String descripcion;
   
    private Long idLsEtario;
    
    private String concatenadosIdsLsEtario;
    
    private Boolean validacionUnicidad;
    
    private String stringLsEtario;
    
    private String argumentoLsEtario;
   
    private Long idProyInversion;
    
    private String stringProyInversion;

    private Long idPoblacionPadre;

    private String idProyConcatenados;

    private Long idPdd;

    private String codigoEntidadConcat;
}
