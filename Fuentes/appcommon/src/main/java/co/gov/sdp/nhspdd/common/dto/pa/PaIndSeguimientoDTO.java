package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * Clase que representa el DTO de la entidad PaIndSeguimiento
 *
 * @author Freddy Sabogal
 * @version 1.0 10/03/2022
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaIndSeguimientoDTO extends RespuestaDTO implements Serializable {

    private Long idSegInd;

    private BigDecimal magnitud;

    private String magnitudString;

    private String avance;

    private String retraso;

    private Long idPaIndicador;

    private Long vigencia;

    private Long idLsEstadoSeg;

    private String beneficios;

    private String fechaReporte;

    private BigDecimal avanceEjec;

    //Datos extras para cap 18 ip

    private BigDecimal magnitudPaIndicador;

    private String entidades;

    private String idConcatenados;

    private String estadosConcatenados;

    private String ejecutadoVigAnteriores;

    private String ejecucionAcumulada;

    private BigDecimal programado;

    /**
     * Campos para la anualización
     */
    private Long idAnualizaInd;
    private BigDecimal magnitudAnualiza;
    private Long vigenciaAnualiza;
    private Date fechaReporteTabla;
    private Boolean finalizadoPorCumplimiento;
    private Double sumaPorcentajesTotal;

    //Solo sirven para avance de entidades seguimiento IP
    private String codigoEntidad;
    private String nombreEntidad;

    //Solo sirve para conocer si el avance de ejecución es mayor o igual a 100% para realizar finalización por cumplimiento
    private boolean tieneParaFinalizarIndicador;

    //Id de la meta producto seguimiento encontrada
    private Long idMpSeg;
    private Long idMpIndicador;

    private boolean tieneDevolucionHabilitada;

    private Long idPlanAperturaAnterior;
    private Long versionIndicadorSeg;

    private Long version;

    private Long idLsEstadoIndicador;

    private Long idPlanificacion;

    private boolean esAFS;


}
