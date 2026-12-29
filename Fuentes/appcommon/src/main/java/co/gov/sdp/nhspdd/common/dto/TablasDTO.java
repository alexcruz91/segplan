/**
 * 
 */
package co.gov.sdp.nhspdd.common.dto;

import java.util.List;

import javax.xml.bind.annotation.XmlRootElement;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad Tablas
 *
 * @author Richard Costa
 * @version 1.0 12/05/2021
 */
@XmlRootElement
@Data
public class TablasDTO {
	private String nombreTabla;
	private String tipoProceso = "";
	private String nombreProcedimiento;
    private List<ColumnasDTO> columnas;
    private List<ParametroDTO> parametros;
}
