package co.gov.sdp.nhspdd.common.dto.pa;


import co.gov.sdp.nhspdd.common.dto.EntidadDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PaProyInvAsociado
 *
 * @author Freddy Sabogal
 * @version 1.0 16/09/2021
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaProyInvAsociadoDTO extends RespuestaDTO implements Serializable {

    private Long idPaProyInv;

    private Long version;

    private Double ponderacion;

    private Long vigencia;

    private Long codigoProyInv;

    private Long idProyInversion;

    private Double sumPond;

    private String codigoEntidad;

    private Long idPlanLocal;

    private Long idPlanDesarrollo;

    private Double ponderacionEntidadAL;

    private EntidadDTO entidadDelegar;

    private String usuarioFiltroProyectos;

    private Boolean esPdl;

    private Long idPlanApertura;

    private Long versionSeguimiento;

    private boolean esSeguimiento;

    /**
     * Metodo constructor que permite la inicializacion de un PaProyInvAsociado sin ningun parametro.
     */
    public PaProyInvAsociadoDTO() {
    }

    /**
     * Metodo constructor que permite la inicializacion de un PaProyInvAsociado con los datos indicados en la parametrizacion
     *
     * @param version          valor para la variable version
     * @param ponderacion      valor para la variable ponderacion
     * @param vigencia         valor para la variable vigencia
     * @param codigoProyInv    valor para la variable codigoProyInv
     * @param idProyInversion  valor para la variable idProyInversion
     * @param sumPond          valor para la variable sumPond
     * @param codigoEntidad    valor para la variable codigoEntidad
     * @param idPlanLocal      valor para la variable idPlanLocal
     * @param idPlanDesarrollo valor para la variable idPlanDesarrollo
     */
    @SuppressWarnings("squid:S00107")
    public PaProyInvAsociadoDTO(Long version, Double ponderacion, Long vigencia, Long codigoProyInv, Long idProyInversion, Double sumPond, String codigoEntidad, Long idPlanLocal, Long idPlanDesarrollo) {

        this.version = version;
        this.ponderacion = ponderacion;
        this.vigencia = vigencia;
        this.codigoProyInv = codigoProyInv;
        this.idProyInversion = idProyInversion;
        this.sumPond = sumPond;
        this.codigoEntidad = codigoEntidad;
        this.idPlanLocal = idPlanLocal;
        this.idPlanDesarrollo = idPlanDesarrollo;
    }
}
