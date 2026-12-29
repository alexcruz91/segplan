package co.gov.sdp.nhspdd.common.dto.ip;

import lombok.Data;

/**
 * Pojo que permite estructurar los datos
 * para el reporte POT
 * @author SantiagoPC
 * @version 1.0 15/10/2020
 */
@Data
public class PotEstructuraReporteDTO {	
	/**
	 * Propiedad POT
	 */
	private Long pot;
	/**
	 * Propiedad rama
	 */
	private Long rama; 
	/**
	 * Propiedad Nivel
	 */
	private Long nivel;
	/**
	 * Propiedad descripcion
	 */
	private String descripcion;
	/**
	 * Propiedad idNivelPadre
	 */
	private Long idNivelPadre;
	/**
	 * Propiedad idNivelPOT
	 */
	private Long idNivelPOT;
	/**
	 * Propiedad nombreRama
	 */
	private String nombreRama;

}
