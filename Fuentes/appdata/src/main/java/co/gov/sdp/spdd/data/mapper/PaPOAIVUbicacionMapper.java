package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaPOAIVUbicacionDTO;
import co.gov.sdp.spdd.data.model.pa.PaPOAIVUbicacion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaPOAIVUbicacion y PaPOAIVUbicacionDTO
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/20
 */
@Mapper
public interface PaPOAIVUbicacionMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaPOAIVUbicacion a un dto
	 * @param paPOAIVUbicacion Objeto de tipo PaPOAIVUbicacion con la entidad que se desea mapear
	 * @return un objeto de tipo PaPOAIVUbicacionDTO mapeado
	 */
	@Mapping(source = "idPaPOAIVUbi", target = "idPaPOAIVUbi")
	@Mapping(source = "idPaPOAIVAct.idPaPOAIVAct", target = "idPaPOAIVAct")
	@Mapping(source = "idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	PaPOAIVUbicacionDTO paPOAIVUbicacionEntityToDTO(PaPOAIVUbicacion paPOAIVUbicacion);

	/**
	 * Metodo que permite Mapear un PaPOAIVUbicacionDTO a una entidad
	 * @param paPOAIVUbicacionDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaPOAIVUbi", target = "idPaPOAIVUbi")
	@Mapping(source = "idPaPOAIVAct", target = "idPaPOAIVAct.idPaPOAIVAct")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	PaPOAIVUbicacion paPOAIVUbicacionDTOToEntity(PaPOAIVUbicacionDTO paPOAIVUbicacionDTO);

	/**
	 * Metodo que mapea una lista de entidades PaPOAIVUbicacion a una lista de DTO
	 * @param listPaPOAIVUbicacion lista que se desea mapear a un DTO
	 * @return una lista de objetos PaPOAIVUbicacionDTO mapeados
	 */
	List<PaPOAIVUbicacionDTO> paPOAIVUbicacionEntitiesToDTO(List<PaPOAIVUbicacion> listPaPOAIVUbicacion);

	/**
	 * Metodo que mapea una lista de PaPOAIVUbicacionDTO a entidades de tipo PaPOAIVUbicacion
	 * @param listPaPOAIVUbicacionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaPOAIVUbicacion> paPOAIVUbicacionDTOToEntities(List<PaPOAIVUbicacionDTO> listPaPOAIVUbicacionDTO);
}
