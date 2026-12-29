package co.gov.sdp.nhspdd.common.dto.ip;

import java.util.List;
import java.util.Map;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la respuesta
 *
 * @author Bryan Muños
 * @version 1.0 06/05/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ArbolCompromisoDTO extends RespuestaDTO {

    Map<String, List<Object>> mapObjetos;
}
