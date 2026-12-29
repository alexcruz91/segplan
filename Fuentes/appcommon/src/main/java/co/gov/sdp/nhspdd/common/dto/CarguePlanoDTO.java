/**
 *
 */
package co.gov.sdp.nhspdd.common.dto;

import java.util.List;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad CarguePlano
 *
 * @author Jose Alvaro Rodriguez
 * @version 1.0 05/03/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CarguePlanoDTO extends RespuestaDTO {
    private Integer totalRegistros;
    private Integer totalRegistrosConError;
    private Integer totalRegistrosActualizados;
    private Integer totalRegistrosInsertados;
    private List<RegistroArchivoDTO> listaRegistroArchivoDTO;
}
