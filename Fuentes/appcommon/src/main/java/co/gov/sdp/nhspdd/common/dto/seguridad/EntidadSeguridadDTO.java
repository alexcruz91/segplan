/**
 * 
 */
package co.gov.sdp.nhspdd.common.dto.seguridad;

import java.io.Serializable;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad EntidadSeguridad
 *
 * @author Daniel Trujillo
 * @version 1.0 18/08/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class EntidadSeguridadDTO extends RespuestaDTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String codigoEntidad;

	private String codigoSector;

	private SectorSeguridadDTO sector;

	private String descripcion;

	private String estado;

	private String nombre;

	private Integer delegar;

	private String dominioCorreo;

	private String sigla;

	private String actoAdmin;
	
	private String codigoDistrital;
	
	private String fechaActual;
}
