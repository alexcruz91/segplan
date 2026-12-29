package co.gov.sdp.nhspdd.common.dto.pa;

import java.util.List;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * Clase que representa el DTO de la entidad FiltroPa
 *
 * @author eleal@sumset.com
 * @version 1.0 17/11/2020
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class FiltroPaDTO extends RespuestaDTO{

	private String actividadesConcatenadas;
	
	private String ubicacionesConcatenadas;
	
	private List<PaActividadAsociadaDTO> listaActividades;
	
	private List<PaActUbicacionDTO> listaUbicaciones;
	
	private Long idProyInv;
	
	private Double totalPonderacionProy;
	
}
