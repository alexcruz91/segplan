package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * DTO que maneja los atributos de DesagregaAnua con los valores numéricos en String
 * para que el front los reciba de manera adecuada y el sistema no aproxime números
 *
 * @author Freddy Sabogal
 * @version 1.0 14/09/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiDesagregaAnuaDTO2 extends RespuestaDTO {
    private Long idDesagrega;

    private Long vigencia;

    private Long idPaUbicacion;

    private Long vigOrigen;

    // Datos extras

    private Long vigencia1;

    private Long vigencia2;

    private String magnitud1;

    private String magnitud2;

    private String recursos1;

    private String recursos2;

    private String magnitud;

    private String recursos;

    private Long idProyInv;

    private List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacionDTO;

    private String magnitudString;

    private String recursosString;
}
