package co.gov.sdp.nhspdd.common.dto.pa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActUbiSegMag
 *
 * @author Freddy Sabogal
 * @version 1.0 19/01/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiSegMagDTO extends RespuestaDTO implements Serializable {

    private Long idUbiSeg;

    private Long idPaUbicacion;

    private String observacion;

    private BigDecimal magnitudCont;

    private String magnitudContString;

    private BigDecimal compromiso;

    private String comprimisoString;

    private BigDecimal giros;

    private String giroString;

    private Long yearFinanciacion;

    private Long idPlanificacion;

    private String fecha;

    // Campo que contiene el valor de la programacion
    private BigDecimal magnitudProgramada;
    private String magnitudProgramadaString;

    private BigDecimal recursosProgramado;
    private String recursosProgramadoString;

    // Campos que guardan los porcentajes
    private BigDecimal porcentajeContratado;
    private String porcentajeContratadoString;
    private BigDecimal porcentajeCompromiso;
    private String porcentajeCompromisoString;
    private BigDecimal porcentajeGiros;
    private String porcentajeGirosString;

    private String recursosAnioAnterior;
    private String recursosAnioActual;


    /**
     * Metodo constructor que permite la inicializacion de un PaActUbiSegMagDTO con los datos indicados en la parametrizacion
     *
     * @param idUbiSeg         valor para la variable idUbiSeg
     * @param idPaUbicacion    valor para la variable idPaUbicacion
     * @param observacion      valor para la variable observacion
     * @param magnitudCont     valor para la variable magnitudCont
     * @param compromiso       valor para la variable compromiso
     * @param giros            valor para la variable giros
     * @param yearFinanciacion valor para la variable yearFinanciacion
     * @param idPlanificacion  valor para la variable idPlanificacion
     */
    @SuppressWarnings("squid:S00107")
    public PaActUbiSegMagDTO(Long idUbiSeg, Long idPaUbicacion, String observacion,
                             BigDecimal magnitudCont, BigDecimal compromiso, BigDecimal giros, Long yearFinanciacion, Long idPlanificacion) {
        super();
        this.idUbiSeg = idUbiSeg;
        this.idPaUbicacion = idPaUbicacion;
        this.observacion = observacion;
        this.magnitudCont = magnitudCont;
        this.compromiso = compromiso;
        this.giros = giros;
        this.yearFinanciacion = yearFinanciacion;
        this.idPlanificacion = idPlanificacion;
    }

    /**
     * Metodo constructor que permite la inicializacion de un PaActUbiSegMagDTO sin ningun parametro.
     */

    public PaActUbiSegMagDTO() {
    }

    // Datos concatenados para PaActUbiSegMagVig
    private String vigenciaConcatenadas;
    private String magnitudContConcatenadas;
    private String magnitudEntConcatenadas;
    private String recursosConcatenados;
    private String girosConcatados;
    private String idLsCondicionConcatados;

    // Datos extras
    private Long idPaActividad;
    private Long idProyInversion;
    private String consolidadoDeCompromisosYGirosPorActividad;
    private String consolidadoDeCompromisosYGirosPorProyecto;
    private List<PaActUbiSegMagVigDTO> listaPaActUbiSegMagVig;
    private Boolean esRegistrardeAlcaldia;

    private Long idPlanValidacionAnterior;

    private String ejecucionReservas;

    private boolean esAfs;
}
