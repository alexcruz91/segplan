package co.gov.sdp.nhspdd.common.dto.ip;

import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PddNivelAtribEntPpi
 *
 * @author DANIEL
 * @version 1.0 11/08/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddNivelAtribEntPpiDTO extends RespuestaDTO {

    private Long idNivelEntPpi;

    private Long idAtributo;

    private String stringAtributo;

    private String codigoEntidad;

    private String vigencia;

    private BigDecimal monto;


    private Long idPddNivel;
}
