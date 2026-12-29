package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;


/**
 * DTO que representa la clase BpProyInvComponente
 *
 * @author JEFFERSON ARENAS
 * @version 1.0 27/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvCompAppDTO extends RespuestaDTO implements Serializable {


    private Long idCompApp;


    private String capex;


    private String opex;


    private Integer plazoInicial;


    private Long idProyInversion;


}
