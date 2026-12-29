package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaInconsistencia
 *
 * @author Freddy Sabogal
 * @version 1.0 09/05/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaInconsistenciaDTO extends RespuestaDTO {

    private Long idInconsistencia;

    private String modulo;

    private String subModulo;

    private Long tipo;

    private String stringTipo;

    private Long bloqueante;

    private String stringBloqueante;

    private Long consecutivo;

    private String descripcion;

    private Long idLsEstadoInc;

    private String stringLsEstadoInc;

    private String justificacion;

    private Long vigencia;

    private Long idProyInversion;

    private Long momento;

    private Integer version;

    private String modulosConcatenados;

    private String tiposConcatenados;

    private String codigoEntidad;

    //Campos adicionales para la generacion del reporte

    private Long codigoProyectoInversion;

    private String nombreProyectoInversion;

    private String nombreEntidadLocalidad;

    private Long idPlanDesarrollo;

    private String nombrePlanDesarrollo;

    private String rolUsuario;

    private Boolean esPdl;

    private Long idPlanificacion;

    private GenericoDTO genericoProyectosInversion;

    private Long idPlanAperturaAnterior;

    private Long idPlanificacionActual;
}
