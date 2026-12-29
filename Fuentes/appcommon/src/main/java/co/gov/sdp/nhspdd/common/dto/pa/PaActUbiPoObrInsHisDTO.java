package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActUbiPoObrInsHis
 *
 * @author Freddy Sabogal
 * @version 1.0 27/12/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiPoObrInsHisDTO extends RespuestaDTO {

    private Long idPotInstr;

    private Long idUbiObra;

    private Long idProyectoInstrumento;

    // variables utilizadas en tablas
    private String stringLsDenominacionPotInstrumento;
    private String stringCodigoPotInstrumento;

    private Long idProyInv;

    private Long version;

    private Long idLsEtapa;

    private String resultadoLsEtapa;
}
