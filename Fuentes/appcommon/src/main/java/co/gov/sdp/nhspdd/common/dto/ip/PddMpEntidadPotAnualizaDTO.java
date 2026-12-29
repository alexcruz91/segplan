package co.gov.sdp.nhspdd.common.dto.ip;

import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PddMpEntidadPotAnualiza
 *
 * @author eleal@sumset.com
 * @version 1.0 31/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddMpEntidadPotAnualizaDTO extends RespuestaDTO {

    private Long idAnualizaPot;

    private String vigencia;

    private BigDecimal recursos;

    private Long idMpEntPot;

    /**
     * Metodo constructor que permite la inicializacion de un PddMpEntidadPotAnualiza sin ningun parametro.
     */
    public PddMpEntidadPotAnualizaDTO() {

    }

    /**
     * Metodo constructor que permite la inicializacion de un PddMpEntidadPotAnualiza con los datos indicados en la parametrizacion
     *
     * @param idAnualizaPot valor para la variable idAnualizaPot
     * @param vigencia      valor para la variable vigencia
     * @param recursos      valor para la variable recursos
     * @param idMpEntPot    valor para la variable idMpEntPot
     */
    public PddMpEntidadPotAnualizaDTO(Long idAnualizaPot, String vigencia, BigDecimal recursos, Long idMpEntPot) {
        super();
        this.idAnualizaPot = idAnualizaPot;
        this.vigencia = vigencia;
        this.recursos = recursos;
        this.idMpEntPot = idMpEntPot;
    }

}
