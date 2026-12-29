package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActUbiPotObraHis
 *
 * @author Freddy Sabogal
 * @version 1.0 27/12/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiPotObraHisDTO extends RespuestaDTO {

    private Long idUbiObra;

    private Long idPaUbicacion;

    private Long idPiObraPot;

    private Long idObra;

    private Long idProyInv;

    private Long version;

    private Long idLsEtapa;

    private String resultadoLsEtapa;

}
