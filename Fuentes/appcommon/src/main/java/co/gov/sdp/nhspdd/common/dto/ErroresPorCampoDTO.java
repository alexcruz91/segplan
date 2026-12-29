/**
 *
 */
package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad ErroresPorCampo
 *
 * @author Richard Costa
 * @version 1.0 10/05/2021
 */
@Data
public class ErroresPorCampoDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nombreCampo;
    private String valorCampo;
    private String tipoDato;
    private boolean tieneError;
    private String descripcionError;
    private boolean esLlaveForanea;
    private boolean esValidacion;
    private String tipoParametro;
}
