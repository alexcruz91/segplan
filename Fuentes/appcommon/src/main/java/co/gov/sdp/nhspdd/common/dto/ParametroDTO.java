package co.gov.sdp.nhspdd.common.dto;

import javax.xml.bind.annotation.XmlRootElement;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad Parametro
 *
 * @author Richard Costa
 * @version 1.0 10/05/2021
 */
@XmlRootElement
@Data
public class ParametroDTO {
    private String nombreParametro;
    private String tipoDato;
    private String tipoParametro;
    private Integer posicion;
}
