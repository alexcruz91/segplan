package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaPOAIInconsistenciaHis
 *
 * @author Freddy Sabogal
 * @version 1.0 28/01/2022
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaPOAIInconsistenciaHisDTO extends RespuestaDTO {

    private Long idInconsistencia;

    private Long consecutivo;

    private Long vigencia;

    private String descripcion;

    private Long idPOAIProyecto;

    private Long idProyInversion;

    private String idProyInversionConcatenados;

    private String nombreProyecto;

    private Long codigoProyInversion;

    private Long idPlan;

    private String nombrePlan;

    private String codigoEntidad;

    private String nombreEntidad;

    private Long idPlanDesarrollo;

    private Boolean esPdl;


}
