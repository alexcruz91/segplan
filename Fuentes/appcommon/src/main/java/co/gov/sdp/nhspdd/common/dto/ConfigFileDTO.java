/**
 *
 */
package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad ConfigFile
 *
 * @author Alexander Leal
 * @version 1.0 21/02/2020
 */
@Data
public class ConfigFileDTO {
    private String fieldName;
    private int position;
    private int longitude;
    private String dataType;
}
