package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad Pdl
 *
 * @author Freddy Sabogal
 * @version 1.0 01/10/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PdlDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idPlanLocal;

    private String nombrePlan;

    private String nombreConcatenado;
    private String urlPlan;

    private String actoAdministrativo;

    private String fechaActo;

    private String yearInicio;

    private String nombreAlcaldeLocal;

    private String correoAlcaldeLocal;

    private String yearFinal;

    private Long idLsAdoptado;

    private String estadoPlan;

    private String argumentoEstadoPlan;

    private Long idLsEstadoPlan;

    private Long idPlanDesarrollo;

    private String stringPlanDesarrollo;

    private String codigoEntidad;

    private String vigencia;

    private Long consecutivo;

    private Long copiaEstructura;

    // Campo que se utiliza para traer las metas resultados disponibles para el pdl que corresponden al nivel atributo seleccionado
    private Long idPdlNivelAtributoSeleccionado;

    //Solo aplica para ABRIR-CERRAR
    private Long anioPlanificacion;

}
