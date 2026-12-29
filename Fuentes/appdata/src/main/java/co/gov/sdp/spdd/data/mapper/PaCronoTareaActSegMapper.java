package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaCronoTareaActSegDTO;
import co.gov.sdp.spdd.data.model.pa.PaCronoTareaActSeg;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaCronoTareaActSeg y PaCronoTareaActSegDTO
 * @author Freddy Sabogal
 * @version 1.0 07/10/21
 */
@Mapper
public interface PaCronoTareaActSegMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaCronoTareaActSeg a un dto
	 * @param paCronoTareaActSeg Objeto de tipo PaCronoTareaActSeg con la entidad que se desea mapear
	 * @return un objeto de tipo PaCronoTareaActSegDTO mapeado
	 */
	@Mapping(source = "idTareaAct", target = "idPaTareaActividad")
	@Mapping(source = "idPaCronogramaTarea.idTarea.idTarea", target = "idTarea")
	@Mapping(source = "idActividad.idActividad", target = "idActividad")
	@Mapping(source = "idActividad.descripcion", target = "descripcionActividad")
	@Mapping(source = "idActividad.proceso", target = "procesoActividad")
	@Mapping(source = "idActividad.magnitud", target = "magnitudActividad")
	@Mapping(source = "idActividad.idLsUnidadMedida.idArgumento", target = "idLsUnidadMedidaAtividad")
	@Mapping(source = "idActividad.idLsUnidadMedida.resultado", target = "stringLsUnidadMedidaActividad")
	@Mapping(source = "idActividad.consecutivo", target = "codigo")
	PaCronoTareaActSegDTO paCronogramaTareaActividadEntityToDto(PaCronoTareaActSeg paCronoTareaActSeg);
	
	/**
	 * Metodo que permite Mapear un PaCronoTareaActSegDTO a una entidad
	 * @param paCronoTareaActSegDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaTareaActividad", target = "idTareaAct")
	@Mapping(source = "idTarea", target = "idPaCronogramaTarea.idTarea.idTarea")
	@Mapping(source = "idActividad", target = "idActividad.idActividad")
	PaCronoTareaActSeg paCronogramaTareaActividadDtoToEntity(PaCronoTareaActSegDTO paCronoTareaActSegDTO);
	
	/**
	 * Metodo que mapea una lista de entidades PaCronoTareaActSeg a una lista de DTO
	 * @param listaPaCronogramaTareaAct lista que se desea mapear a un DTO
	 * @return una lista de objetos PaCronoTareaActSegDTO mapeados
	 */
	List<PaCronoTareaActSegDTO> paCronogramaTareaActividadSegEntitiesToDto(List<PaCronoTareaActSeg> listaPaCronogramaTareaAct);
	
	/**
	 * Metodo que mapea una lista de PaCronoTareaActSegDTO a entidades de tipo PaCronoTareaActSeg
	 * @param listaPaCronogramaTareaActDto lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaCronoTareaActSeg> paCronogramaTareaActividadSegDtoToEntities(List<PaCronoTareaActSegDTO> listaPaCronogramaTareaActDto);
}
