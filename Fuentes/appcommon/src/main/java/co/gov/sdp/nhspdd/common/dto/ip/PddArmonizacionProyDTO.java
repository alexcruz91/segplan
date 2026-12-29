package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PddArmonizacionProy
 *
 * @author Freddy Sabogal
 * @version 1.0 23/11/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddArmonizacionProyDTO extends RespuestaDTO {
    //ID
    private Long idArmonizaProy;
    //campos propios
    private Long codigoProyecto;
    private String presupuesto;
    private String ejecucion;
    private String denominacion;
    private String saldo;
    private Short continua;
    private String justificacion;
    private Short proyNuevo;
    //PddEntArmonizacion
    private Long idEntArmoniza;
    private String codigoEntidad;
    private String validacionResponsable;
    private String presupuestoAsignado;
    private String estadoPddEntArmonizacion;

    //Plan de desarrolllo saliente
    private Long idPlanDesarrollo;

    /**
     * Metodo constructor que permite la inicializacion de un PddArmonizacionProy
     * con las variables presupuesto, ejecucion, saldo  inicializando su valor en 0
     */
    public PddArmonizacionProyDTO() {
        super();
        this.presupuesto = "0";
        this.ejecucion = "0";
        this.saldo = "0";
    }
}
