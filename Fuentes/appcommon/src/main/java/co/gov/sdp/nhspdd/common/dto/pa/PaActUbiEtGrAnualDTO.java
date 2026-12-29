package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActUbiEtGrAnual
 *
 * @author eleal@sumset.com
 * @version 1.0 28/12/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiEtGrAnualDTO extends RespuestaDTO {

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

    /**
     * Metodo constructor que permite la inicializacion de un PaActUbiEtGrAnualDTO sin ningun parametro.
     */
    public PaActUbiEtGrAnualDTO() {
    }

    /**
     * Metodo constructor que permite la inicializacion de un PaActUbiEtGrAnualDTO con los datos indicados en la parametrizacion
     *
     * @param vigencia  valor para la variable vigencia
     * @param magnitud  valor para la variable magnitud
     * @param idEtGrupo valor para la variable idEtGrupo
     */
    public PaActUbiEtGrAnualDTO(Long vigencia, Long magnitud, Long idEtGrupo) {
        super();
        this.vigencia = vigencia;
        this.magnitud = magnitud;
        this.idEtGrupo = idEtGrupo;
    }

}
