package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActUbiEtaGrupoSeg
 *
 * @author Freddy Sabogal
 * @version 1.0 06/10/2021
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaActUbiEtaGrupoSegDTO extends RespuestaDTO {

    private Long idEtGrupo;

    private Long idEtnico;

    private Long idUbiEtario;

    private Long idPaUbicacion;

    private Long idLsEtario;

    private Long idLsEtnico;

    // Datos extras

    private Long idUbiGrAnual1;
    private Long idUbiGrAnual2;
    private Long idUbiGrAnual3;
    private Long idUbiGrAnual4;
    private Long idUbiGrAnual5;

    private Long vigencia1;
    private Long vigencia2;
    private Long vigencia3;
    private Long vigencia4;
    private Long vigencia5;

    private Long magnitud1;
    private Long magnitud2;
    private Long magnitud3;
    private Long magnitud4;
    private Long magnitud5;

    private String lsResultado;
    private Long idProyInv;
}
