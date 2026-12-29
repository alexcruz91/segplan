/**
 * 
 */
package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad GeoQuery
 *
 * @author Jose Alvaro Rodriguez
 * @version 1.0 09/04/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GeoQueryDTO extends RespuestaDTO implements Serializable {
	private static final long serialVersionUID = 1L;
	private String denominacion; 
	private String metaPlan;
	private String capaReferencia;
	private String nombre;
	private String direccion;
	private String coordenadas;
	private String localidad; 
	private String upr;
	private String upz;
	private String barrio;
	private String vereda;
	private String depMunicipio;
	private int tipo;
	private Long act;
	private Long ub; 
}
