package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaPOAIVActividadDTO;
import co.gov.sdp.spdd.data.model.pa.PaPOAIVActividad;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaPOAIVActividad y PaPOAIVActividadDTO
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/20
 */
@Mapper
public interface PaPOAIVActividadMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaPOAIVActividad a un dto
	 * @param paPOAIVActividad Objeto de tipo PaPOAIVActividad con la entidad que se desea mapear
	 * @return un objeto de tipo PaPOAIVActividadDTO mapeado
	 */
	@Mapping(source = "idPaPOAIVAct", target = "idPaPOAIVAct")
	@Mapping(source = "idPaPOAIVProy.idPaPOAIVProy", target = "idPaPOAIVProy")
	@Mapping(source = "idPaActividad.idPaActividad", target = "idPaActividad")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	PaPOAIVActividadDTO paPOAIVActividadEntityToDTO(PaPOAIVActividad paPOAIVActividad);

	/**
	 * Metodo que permite Mapear un PaPOAIVActividadDTO a una entidad
	 * @param paPOAIVActividadDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaPOAIVAct", target = "idPaPOAIVAct")
	@Mapping(source = "idPaPOAIVProy", target = "idPaPOAIVProy.idPaPOAIVProy")
	@Mapping(source = "idPaActividad", target = "idPaActividad.idPaActividad")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	PaPOAIVActividad paPOAIVActividadDTOToEntity(PaPOAIVActividadDTO paPOAIVActividadDTO);

	/**
	 * Metodo que mapea una lista de entidades PaPOAIVActividad a una lista de DTO
	 * @param listPaPOAIVActividad lista que se desea mapear a un DTO
	 * @return una lista de objetos PaPOAIVActividadDTO mapeados
	 */
	List<PaPOAIVActividadDTO> paPOAIVActividadEntitiesToDTO(List<PaPOAIVActividad> listPaPOAIVActividad);

	/**
	 * Metodo que mapea una lista de PaPOAIVActividadDTO a entidades de tipo PaPOAIVActividad
	 * @param listPaPOAIVActividadDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaPOAIVActividad> paPOAIVActividadDTOToEntities(List<PaPOAIVActividadDTO> listPaPOAIVActividadDTO);
}
