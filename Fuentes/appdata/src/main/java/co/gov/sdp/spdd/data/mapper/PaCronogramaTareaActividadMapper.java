package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaTareaActividadDTO;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaTareaAct;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaCronogramaTareaActividad y PaCronogramaTareaActividadDTO
 * @author eleal@sumset.com
 * @version 1.0 26/11/20
 */
@Mapper
public interface PaCronogramaTareaActividadMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaCronogramaTareaAct a un dto
	 * @param paCronogramaTareaAct Objeto de tipo PaCronogramaTareaAct con la entidad que se desea mapear
	 * @return un objeto de tipo PaCronogramaTareaActividadDTO mapeado
	 */
	@Mapping(source = "idTareaAct", target = "idPaTareaActividad")
	@Mapping(source = "idPaCronogramaTarea.idTarea", target = "idTarea")
	@Mapping(source = "idActividad.idActividad", target = "idActividad")
	@Mapping(source = "idActividad.descripcion", target = "descripcionActividad")
	@Mapping(source = "idActividad.proceso", target = "procesoActividad")
	@Mapping(source = "idActividad.magnitud", target = "magnitudActividad")
	@Mapping(source = "idActividad.idLsUnidadMedida.idArgumento", target = "idLsUnidadMedidaAtividad")
	@Mapping(source = "idActividad.idLsUnidadMedida.resultado", target = "stringLsUnidadMedidaActividad")
	@Mapping(source = "idActividad.consecutivo", target = "codigo")
	PaCronogramaTareaActividadDTO paCronogramaTareaActividadEntityToDto(PaCronogramaTareaAct paCronogramaTareaAct);
	
	/**
	 * Metodo que permite Mapear un PaCronogramaTareaActividadDTO a una entidad
	 * @param paCronogramaTareaActividadDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaTareaActividad", target = "idTareaAct")
	@Mapping(source = "idTarea", target = "idPaCronogramaTarea.idTarea")
	@Mapping(source = "idActividad", target = "idActividad.idActividad")
	PaCronogramaTareaAct paCronogramaTareaActividadDtoToEntity(PaCronogramaTareaActividadDTO paCronogramaTareaActividadDTO);
	
	/**
	 * Metodo que mapea una lista de entidades PaCronogramaTareaAct a una lista de DTO
	 * @param listaPaCronogramaTareaAct lista que se desea mapear a un DTO
	 * @return una lista de objetos PaCronogramaTareaActividadDTO mapeados
	 */
	List<PaCronogramaTareaActividadDTO> paCronogramaTareaActividadEntitiesToDto(List<PaCronogramaTareaAct> listaPaCronogramaTareaAct);
	
	/**
	 * Metodo que mapea una lista de PaCronogramaTareaActividadDTO a entidades de tipo PaCronogramaTareaAct
	 * @param listaPaCronogramaTareaActDto lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaCronogramaTareaAct> paCronogramaTareaActividadDtoToEntities(List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto);
}
