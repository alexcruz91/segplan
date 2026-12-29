package co.gov.sdp.nhspdd.common.dto.ip;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PddMpEntidadPot
 *
 * @author Daniel Trujillo
 * @version 1.0 18/08/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddMpEntidadPotDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idMpEntPot;

    private Long idMpEntidad;

    private String codigoEntidad;

    private Long idObraProyPot;

    private String stringObraProyPot;

    private String stringLsPlazo;

    private Long idAnualizaPot1;

    private Long idAnualizaPot2;

    private Long idAnualizaPot3;

    private Long idAnualizaPot4;

    private Long idAnualizaPot5;

    private String vigencia1;

    private String vigencia2;

    private String vigencia3;

    private String vigencia4;

    private String vigencia5;

    private BigDecimal recursos1;

    private BigDecimal recursos2;

    private BigDecimal recursos3;

    private BigDecimal recursos4;

    private BigDecimal recursos5;

    private Long idPot;

    private List<PddMpEntidadPotAnualizaDTO> listaEntidadPotAnualiza;

    private Long codigoPot;

}
