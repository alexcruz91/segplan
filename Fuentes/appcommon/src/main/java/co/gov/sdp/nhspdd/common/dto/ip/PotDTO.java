package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad Pot
 *
 * @author Nicolas Zuluaga
 * @version 1.0 03/09/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PotDTO extends RespuestaDTO implements Serializable {

	private Long idPot;

	private Long codigoPot;

	private String actoAdministrativo;

	private String yearInicio;

	private String yearFin;

	private String estado;

	private Long idLsAdoptado;

	private String fecha;

	private String url;

	private String nombreAdoptado;
	
	private String ruta;
	
	private Long idRama;
}
