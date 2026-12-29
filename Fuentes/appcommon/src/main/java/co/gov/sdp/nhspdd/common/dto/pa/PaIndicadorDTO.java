package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PaIndicador
 *
 * @author Freddy Sabogal
 * @version 1.0 06/01/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaIndicadorDTO extends RespuestaDTO implements Serializable {

    private Long idPaIndicador;

    private Long idMpIndEntidad;

    private Long vigencia;

    private Long vigenciaBusqueda;

    private BigDecimal magnitud;

    private String magnitudString;

    private Long idLsEstadoPa;

    private Long idLsTipoAnualiza;

    private String fechaLB;

    private Long yearLB;

    private String observaciones;

    /**
     * Metodo constructor que permite la inicializacion de un PaIndicador con los datos indicados en la parametrizacion
     *
     * @param idPaIndicador    valor para la variable idPaIndicador
     * @param idMpIndEntidad   valor para la variable idMpIndEntidad
     * @param vigencia         valor para la variable vigencia
     * @param magnitud         valor para la variable magnitud
     * @param idLsEstadoPa     valor para la variable idLsEstadoPa
     * @param idLsTipoAnualiza valor para la variable idLsTipoAnualiza
     * @param fechaLB          valor para la variable fechaLB
     * @param yearLB           valor para la variable yearLB
     */
    @SuppressWarnings("squid:S00107")
    public PaIndicadorDTO(Long idPaIndicador, Long idMpIndEntidad, Long vigencia, BigDecimal magnitud,
                          Long idLsEstadoPa, Long idLsTipoAnualiza, String fechaLB, Long yearLB) {
        super();
        this.idPaIndicador = idPaIndicador;
        this.idMpIndEntidad = idMpIndEntidad;
        this.vigencia = vigencia;
        this.magnitud = magnitud;
        this.idLsEstadoPa = idLsEstadoPa;
        this.idLsTipoAnualiza = idLsTipoAnualiza;
        this.fechaLB = fechaLB;
        this.yearLB = yearLB;
    }

    /**
     * Metodo constructor que permite la inicializacion de un PaIndicador con los datos indicados en la parametrizacion
     *
     * @param idPaIndicador    valor para la variable idPaIndicador
     * @param idMpIndEntidad   valor para la variable idMpIndEntidad
     * @param vigencia         valor para la variable vigencia
     * @param magnitud         valor para la variable magnitud
     * @param idLsEstadoPa     valor para la variable idLsEstadoPa
     * @param idLsTipoAnualiza valor para la variable idLsTipoAnualiza
     * @param fechaLB          valor para la variable fechaLB
     * @param yearLB           valor para la variable yearLB
     * @param observaciones    valor para la variable observaciones
     */
    @SuppressWarnings("squid:S00107")
    public PaIndicadorDTO(Long idPaIndicador, Long idMpIndEntidad, Long vigencia, BigDecimal magnitud,
                          Long idLsEstadoPa, Long idLsTipoAnualiza, String fechaLB, Long yearLB, String observaciones) {
        super();
        this.idPaIndicador = idPaIndicador;
        this.idMpIndEntidad = idMpIndEntidad;
        this.vigencia = vigencia;
        this.magnitud = magnitud;
        this.idLsEstadoPa = idLsEstadoPa;
        this.idLsTipoAnualiza = idLsTipoAnualiza;
        this.fechaLB = fechaLB;
        this.yearLB = yearLB;
        this.observaciones = observaciones;
    }

    /**
     * Metodo constructor que permite la inicializacion de un PaIndicador sin ningun parametro.
     */
    public PaIndicadorDTO() {
    }

    // campos extras

    private Long idPlanDesarrollo;

    private Long idPlanLocal;

    private String codigoEntidad;

    private String resultadoLsEstadoPa;

    private String resultadoLsTipoAnualiza;

    private Long idIndicador;

    private Long codIndicador;

    private String nombreIndicador;

    private String descripcionIndicador;

    private Long lineaBaseIndicador;

    private String stringLineaBaseIndicador;

    private String descripcionLineaBaseIndicador;

    private BigDecimal magnitudLbIndicador;

    private String yearLineaBase;

    private String codigoUsuario;

    // Tipo de agregacion de la MpIndicadorEntidad
    private Long idLsTipoAgregacionMpIndicador;
    private String stringLsTipoAgregacionMpIndicador;

    private Long idMetaProducto;

    private Long idMetaProdInd;

    private boolean fechaModificada;

    private String tipoPlanAccion;

    private Long idPlanAperturaAnterior;

}
