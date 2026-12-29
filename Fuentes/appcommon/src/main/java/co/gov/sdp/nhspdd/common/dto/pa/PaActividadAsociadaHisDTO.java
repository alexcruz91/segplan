package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PaActividadAsociadaHis
 *
 * @author Freddy Sabogal
 * @version 1.0 22/02/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActividadAsociadaHisDTO extends RespuestaDTO {

    private Long idPaActividad;

    private Long idLsTipoProgr;

    private String resultadoLsTipoProgr;

    private Long idLsTipoAnua;

    private String resultadoLsTipoAnua;

    private Long idLsPoblacion;

    private String resultadoLsPoblacion;

    private float ponderacion;

    private Long idProyLinea;

    private Long idProyPmr;

    private Long idActividad;

    private String observaciones;

    private Long idLsEstado;

    private String resultadoLsEstado;

    private Long idProyInvInd;

    private Long version;

    private Long idLsEtapa;

    private String resultadoLsEtapa;

    // Campos extras para POAI

    private String nombreActiviad;

    private Long consecutivo;

    private BigDecimal magnitudPOAI;

    private BigDecimal recursosPOAI;

    private String descripcion;

    private String proceso;

    private Long idLsUnidadMedida;

    private String stringLsUnidadMedida;

    private BigDecimal magnitud;

    private String stringLsTipoProgr;

    private String stringLsTipoAnua;

    private String stringLsPoblacion;

    private String stringLsEstado;

    private boolean seguimiento;

    private boolean tieneProgramacionMagnitudRecursos;

    // Información seccion alcaldía locales

    private Long indicadorAL;

    private String stringIndicadorAL;

    private String descripcionLineaInv;

    private Long idLsSectorLineaInversion;

    private String resultadoLsSectorLineaInversion;

    private String conceptoLineaInversion;

    private String sectorLineaInversion;

    private Long codIndicadorPMR;

    private String nombreIndicadorPMR;

    private String stringlinea;

    private Long idLineaInversion;

    private Long idIndicadorMp;

    private Long idIndicadorMr;

    private Long idValidacion;

    private String justificacion;

}
