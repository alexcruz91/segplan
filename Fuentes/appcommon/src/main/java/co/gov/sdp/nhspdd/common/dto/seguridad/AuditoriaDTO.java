package co.gov.sdp.nhspdd.common.dto.seguridad;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad Auditoria
 *
 * @author Bryan Muños
 * @version 1.0 31/03/2020
 */
@Data
public class AuditoriaDTO {

	private String nombreEvento;

	private String nombreUsuario;

	private String aplicacion;

	private String nombreTransaccion;

	private String valorModificado;

	private String valorOriginal;
	
}
