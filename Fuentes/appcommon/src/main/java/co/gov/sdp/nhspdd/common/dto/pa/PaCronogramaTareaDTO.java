package co.gov.sdp.nhspdd.common.dto.pa;

import java.io.Serializable;
import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaCronogramaTarea
 *
 * @author Freddy Sabogal
 * @version 1.0 04/08/2022
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaCronogramaTareaDTO extends RespuestaDTO implements Serializable {

    private Long idTarea;

    private Long codigoTarea;

    private Long idPaCronograma;

    private Long idTareaPadre;

    private BigDecimal ponderacion;

    private String idLsTipoTarea;

    private String nombreTipoTarea;

    private Long hito;

    private String descripcion;

    private Long idActividad;

    private String idLsEstadoTarea;

    private String nombreEstadoTarea;

    private Long logro;

    private String idActividadesTarea;

    private Long versionFichaEBI;

    private Long totalPonderacion;

    private Long idProyectoInversion;

    private Long vigencia;

    private Long sumPonderacion;

    private String descripcionActividad;

    private String stringCodigo;

    // Campo extra para seguimiento
    private Float totalEjecucionTareasProyecto;

    private Long tieneEjecucion;

    private String descripcionCompletaActividad;

    private Long actividad;

    private boolean tieneProgramacion;

}
