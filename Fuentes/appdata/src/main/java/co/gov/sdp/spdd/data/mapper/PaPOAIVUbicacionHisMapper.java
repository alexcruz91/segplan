package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaPOAIVUbicacionHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaPOAIVUbicacionHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaPOAIVUbicacionHis y PaPOAIVUbicacionHisDTO
 * @author Freddy Sabogal
 * @version 1.0 28/01/22
 */
@Mapper
public interface PaPOAIVUbicacionHisMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaPOAIVUbicacionHis a un dto
	 * @param paPOAIVUbicacionHis Objeto de tipo PaPOAIVUbicacionHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaPOAIVUbicacionHisDTO mapeado
	 */
	@Mapping(source = "idPaPOAIVUbi.idPaPOAIVUbi", target = "idPaPOAIVUbi")
	@Mapping(source = "idPaPOAIVAct.idPaPOAIVAct.idPaPOAIVAct", target = "idPaPOAIVAct")
	@Mapping(source = "idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	PaPOAIVUbicacionHisDTO paPOAIVUbicacionEntityToDTO(PaPOAIVUbicacionHis paPOAIVUbicacionHis);

	/**
	 * Metodo que permite Mapear un PaPOAIVUbicacionHisDTO a una entidad
	 * @param paPOAIVUbicacionHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaPOAIVUbi", target = "idPaPOAIVUbi.idPaPOAIVUbi")
	@Mapping(source = "idPaPOAIVAct", target = "idPaPOAIVAct.idPaPOAIVAct.idPaPOAIVAct")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	PaPOAIVUbicacionHis paPOAIVUbicacionDTOToEntity(PaPOAIVUbicacionHisDTO paPOAIVUbicacionHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaPOAIVUbicacionHis a una lista de DTO
	 * @param listPaPOAIVUbicacion lista que se desea mapear a un DTO
	 * @return una lista de objetos PaPOAIVUbicacionHisDTO mapeados
	 */
	List<PaPOAIVUbicacionHisDTO> paPOAIVUbicacionEntitiesToDTO(List<PaPOAIVUbicacionHis> listPaPOAIVUbicacion);

	/**
	 * Metodo que mapea una lista de PaPOAIVUbicacionHisDTO a entidades de tipo PaPOAIVUbicacionHis
	 * @param listPaPOAIVUbicacionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaPOAIVUbicacionHis> paPOAIVUbicacionDTOToEntities(List<PaPOAIVUbicacionHisDTO> listPaPOAIVUbicacionDTO);
}
