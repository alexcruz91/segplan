package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad TipoArchivo
 *
 * @author Raul Londono Murillo
 * @version 1.0 17/12/2019
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class TipoArchivoDTO extends RespuestaDTO {

    private Long idTipoArchivo;

    private String modulo;

    private String tema;

}
