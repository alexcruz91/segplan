package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad BpProyInvViabilidad
 *
 * @author eleal@sumset.com
 * @version 1.0 13/10/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvViabilidadDTO extends RespuestaDTO  implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long idViabilidad;
	
	private String sustentacion;
	
	private String observacion;
	
	private String nombre;
	
	private String cargo;
	
	private String telefono;
	
	private String correo;
	
	private String area;
	
	private String fecha;
	
	private Long idProyInversion;
	
	private String codigoEntidad;
	
	private Long esCabeza;
	
	private Long incompletoCabeza;
}
