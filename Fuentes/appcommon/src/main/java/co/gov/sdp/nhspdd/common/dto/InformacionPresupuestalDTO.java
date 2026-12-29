package co.gov.sdp.nhspdd.common.dto;

import java.io.Serializable;
import java.math.BigDecimal;

import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * Clase que representa el DTO de la entidad InformacionPresupuestal
 *
 * @author Nicolas Zuluaga
 * @version 1.0 14/08/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class InformacionPresupuestalDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idInfoPresupuestal;

    private Long year;

    private BigDecimal apropiacionDefinitiva;

    private String apropiacionDefinitivaString;

    private BigDecimal apropiacionReserva;

    private String apropiacionReservaString;

    private String codigoClasificacionPresupuestal;

    private String codigoDistrital;

    private Long codigoInterno;

    private Long idProyInversion;

    private Long codigoProyecto;

    private String nombreProyecto;

    private BigDecimal constitucionReserva;

    private String constitucionReservaString;

    private BigDecimal ejecucionGiroReservas;

    private String ejecucionGiroReservasString;

    private BigDecimal ejecucionVigencia;

    private String ejecucionVigenciaString;

    private BigDecimal girosVigencia;

    private String girosVigenciaString;

    private Long mes;

    private BigDecimal recursosSuspendidos;

    private String recursosSuspendidosString;

    private String origen;

    private Long codigoN3;

    private Long planDeDesarrollo;

    private Long idArchivo;

    private Long idPlanDesarrollo;

    private FilesDTO filesDTO;

    private int contadorErrores;

    private String codigoN1Aux;

    private Long idCodigoN1Aux;

    private String codigoN2Aux;

    private Long idCodigoN2Aux;

    private String codigoN3Aux;

    private Long idCodigoN3Aux;

    private String auxClasificacion;

    private String unidadEjecutora;

    private Boolean ultimoMes;
}
