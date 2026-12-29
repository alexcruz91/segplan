/**
 *
 */
package co.gov.sdp.nhspdd.common.dto;

import javax.xml.bind.annotation.XmlRootElement;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad Columnas
 *
 * @author Nicolas Zuluaga
 * @version 1.0 05/10/2020
 */
@XmlRootElement
@Data
public class ColumnasDTO {
    private String nombreCampo;
    private Integer posicion;
    private Integer longitud;
    private String tipoDato;
    private Boolean esLlaveForanea;
    private Boolean esValidacion;
    private String nombreCampoLlavePrincipalDeTablaForanea;
    private String nombreTablaDeLlaveForanea;


}
