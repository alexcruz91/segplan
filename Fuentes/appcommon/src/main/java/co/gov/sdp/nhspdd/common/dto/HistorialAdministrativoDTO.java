package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad HistorialAdministrativo
 *
 * @author Raul Londono Murillo
 * @version 1.0 14/01/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class HistorialAdministrativoDTO extends RespuestaDTO {
	
	/**
	 * Atributo que representa el codigo del historial administrativo
	 */
	private String codigoHisAdmin;
	
	/**
	 * Atributo que representa el nombre
	 */
	private String nombre;
	
	/**
	 * Atributo que representa la sigla
	 */
	private String sigla;
	
	/**
	 * Atributo que representa la fecha de inicio
	 */
	private String fechaInicio;
	
	/**
	 * Atributo que representa la fecha final 
	 */
	private String fechaFinal;
	
	/**
	 * Atributo que representa el acto administrativo
	 */
	private String actoAdministrativo;
	
	/**
	 * Atributo que representa el codigo de la entidad
	 */
	private String codigoEntidad;

	/**
	 * Constructor
	 */
	public HistorialAdministrativoDTO() {
		super();
	}

}
