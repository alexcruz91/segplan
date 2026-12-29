package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActUbiEtGrAnuaHis
 *
 * @author Freddy Sabogal
 * @version 1.0 18/03/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiEtGrAnuaHisDTO extends RespuestaDTO {

    private Long idUbiGrAnual;
    private Long vigencia;
    private Long magnitud;
    private Long idUbiEtario;
    private Long idEtGrupo;
    private Long idEtnico;
    private Long idLsGrupo;
    private String resultadoLsGrupo;
    private String argumentoLsGrupo;
    private Long idPaUbicacion;

    private Long version;

    private Long idLsEtapa;

    private String resultadoLsEtapa;

    private Long idValidacion;

    /**
     * Metodo constructor que permite la inicializacion de un PaActUbiEtGrAnuaHis sin ningun parametro.
     */

    public PaActUbiEtGrAnuaHisDTO() {
    }

    /**
     * Metodo constructor que permite la inicializacion de un PaActUbiEtGrAnuaHis con los datos indicados en la parametrizacion
     *
     * @param vigencia  valor para la variable vigencia
     * @param magnitud  valor para la variable magnitud
     * @param idEtGrupo valor para la variable idEtGrupo
     */
    public PaActUbiEtGrAnuaHisDTO(Long vigencia, Long magnitud, Long idEtGrupo) {
        super();
        this.vigencia = vigencia;
        this.magnitud = magnitud;
        this.idEtGrupo = idEtGrupo;
    }

}
