package co.gov.sdp.nhspdd.common.dto;
import java.util.List;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad Filtro
 *
 * @author Bryan Muños
 * @version 1.0 06/05/2020
 */
@Data
public class FiltroDTO {

	private List<?> resultadoConsulta;
	private Long contador;
}
