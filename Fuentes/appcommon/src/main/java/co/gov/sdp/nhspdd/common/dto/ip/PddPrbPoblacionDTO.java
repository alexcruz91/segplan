package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad PddPrbPoblacion
 *
 * @author Juan David
 * @version 1.0 19/03/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddPrbPoblacionDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idPoblacion;
    private String descripcion;
    private Long idProblematica;

}
