package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad Consecutivo
 *
 * @author Nicolas Zuluaga
 * @version 1.0 06/08/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ConsecutivoDTO extends RespuestaDTO implements Serializable {

    private Long idConsecutivo;

    private String descripcion;

    private String codigoEntidad;

    private String stringEntidad;

    private String nombre;

    private Long secuencia;

    private String vigencia;

    private Long idPlanDesarrollo;

    private String stringPlanDesarrollo;

    /**
     * Metodo constructor que permite la inicializacion de un Consecutivo sin ningun parametro.
     */
    public ConsecutivoDTO() {
    }

    /**
     * Metodo constructor que permite la inicializacion de un Consecutivo con los datos indicados en la parametrizacion
     *
     * @param idConsecutivo valor para la variable idConsecutivo
     * @param nombre valor para la variable nombre
     * @param descripcion valor para la variable descripcion
     * @param secuencia valor para la variable secuencia
     * @param vigencia valor para la variable vigencia
     * @param codigoEntidad valor para la variable codigoEntidad
     * @param idPlanDesarrollo valor para la variable idPlanDesarrollo
     */
    public ConsecutivoDTO(Long idConsecutivo, String nombre, String descripcion, Long secuencia, String vigencia, String codigoEntidad, Long idPlanDesarrollo) {
        super();
        this.idConsecutivo = idConsecutivo;
        this.descripcion = descripcion;
        this.codigoEntidad = codigoEntidad;
        this.nombre = nombre;
        this.secuencia = secuencia;
        this.vigencia = vigencia;
        this.idPlanDesarrollo = idPlanDesarrollo;
    }
}
