package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad CargaAchivo
 *
 * @author Freddy Sabogal
 * @version 1.0 21/06/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CargaAchivoDTO extends RespuestaDTO {

	private Long  modulo;
	private String nombreModulo;
	private Long tema;
	private String nombreTema;
	private String detalle;
	private String usuario;
	private String nombreArchivo;
	private String planAccion;
}
