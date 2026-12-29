package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PaActUbiSegMagViHis
 *
 * @author Freddy Sabogal
 * @version 1.0 27/12/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiSegMagViHisDTO extends RespuestaDTO {

    private Long idSegMagVig;

    private Long vigencia;

    private BigDecimal magnitudCont;

    private String magnitudContString;

    private BigDecimal magnitudEnt;

    private String magnitudEntString;

    private BigDecimal recursos;

    private String recursosString;

    private BigDecimal giros;

    private String girosString;

    private Long idLsCondicion;

    private String stringLsCondicion;

    private Long idUbiSeg;

    /**
     * Metodo constructor que permite la inicializacion de un PaActUbiSegMagViHis con los datos indicados en la parametrizacion
     *
     * @param idSegMagVig   valor para la variable idSegMagVig
     * @param vigencia      valor para la variable vigencia
     * @param magnitudCont  valor para la variable magnitudCont
     * @param magnitudEnt   valor para la variable magnitudEnt
     * @param recursos      valor para la variable recursos
     * @param giros         valor para la variable giros
     * @param idLsCondicion valor para la variable idLsCondicion
     * @param idUbiSeg      valor para la variable idUbiSeg
     */
    @SuppressWarnings("squid:S00107")
    public PaActUbiSegMagViHisDTO(Long idSegMagVig, Long vigencia, BigDecimal magnitudCont, BigDecimal magnitudEnt,
                                  BigDecimal recursos, BigDecimal giros, Long idLsCondicion, Long idUbiSeg) {
        super();
        this.idSegMagVig = idSegMagVig;
        this.vigencia = vigencia;
        this.magnitudCont = magnitudCont;
        this.magnitudEnt = magnitudEnt;
        this.recursos = recursos;
        this.giros = giros;
        this.idLsCondicion = idLsCondicion;
        this.idUbiSeg = idUbiSeg;
    }

    /**
     * Metodo constructor que permite la inicializacion de un PaActUbiSegMagViHis sin ningun parametro.
     */
    public PaActUbiSegMagViHisDTO() {
    }

    private String fechaUbiSeg;

    private BigDecimal magnitudContUbiSeg;

    private String magnitudContUbiSegString;

    private BigDecimal compromisoUbiSeg;

    private String compromisoUbiSegString;

    private BigDecimal girosUbiSeg;

    private String girosUbiSegString;

    // Campos para informacion programada
    private BigDecimal magnitudProgramada;
    private String magnitudProgramadaString;
    private BigDecimal recursosProgramado;
    private String recursosProgramadoString;

    // Campos para informacion de procentajes
    private BigDecimal porcentajeMagnitudCont;
    private String porcentajeMagnitudContString;
    private BigDecimal porcentajeMagnitudContAlcaldia;
    private String porcentajeMagnitudContStringAlcaldia;
    private BigDecimal porcentajeMagnitudEnt;
    private String porcentajeMagnitudEntString;
    private BigDecimal porcentajeRecursos;
    private String porcentajeRecursosString;
    private BigDecimal porcentajeGiros;
    private String porcentajeGirosString;
    private String porcentajeCompromisosString;

    // Campos extras
    private BigDecimal recursosReservas;

    private String recursosReservasString;

    private Long version;

    private Long idLsEtapa;

    private String resultadoLsEtapa;

    private Long idPlanificacionOrigen;

}
