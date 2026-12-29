package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase dto de la entidad PlanDeDesarrolloDistrital
 *
 * @author Freddy Sabogal
 * @version 1.0 01/10/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idPlanDesarrollo;

    private String nombrePlan;

    private String nombreConcatenado;

    private String siglaPlan;

    private String actoAdministrativo;

    private String fechaActo;

    private String yearInicio;

    private String nombreAlcalde;

    private String correoAlcalde;

    private String programaGobierno;

    private String yearFinal;

    private Long idLsAdoptado;

    private String stringAdoptado;

    private Long idLsAvanceSgr;

    private String stringAvanceSgr;

    private Long idLsEstadoPlan;

    private String estadoPlan;

    private String argumentoEstadoPlan;

    private Long idLsNiveles;

    private String stringNiveles;

    private String version;

    private String stringVersion;

    private String vigencia;

    private Long bloqueoCarga;

    private Long estadoPg;

    private String stringEstadoPg;

    private Long copiaPdl;

    private String fechaArmoniza;

    private Short estadoArmoniza;

    //Solo aplica para ABRIR-CERRAR
    private Long anioPlanificacion;

    private String idLsEstadosConcat;

}
