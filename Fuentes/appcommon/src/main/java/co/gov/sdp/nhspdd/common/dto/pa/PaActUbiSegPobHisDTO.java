package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActUbiSegPobHis
 *
 * @author Freddy Sabogal
 * @version 1.0 27/12/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiSegPobHisDTO extends RespuestaDTO {

    private Long idSegPob;

    private Long idPaUbicacion;

    private Long idPlanificacion;

    private String fechaReporte;

    private Long idUbiEtario;

    private Long cantidad;
    private String cantidadString;

    //--------- campos extras -----------

    private String nombreGrupoEtario;

    private Long version;

    private Long idLsEtapa;

    private String resultadoLsEtapa;

}
