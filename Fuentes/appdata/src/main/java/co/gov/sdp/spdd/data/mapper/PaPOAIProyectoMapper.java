package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaPOAIProyectoDTO;
import co.gov.sdp.spdd.data.model.pa.PaPOAIProyecto;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaPOAIProyecto y PaPOAIProyectoDTO
 * @author Nicolas Zuluaga
 * @version 1.0 25/11/20
 */
@Mapper
public interface PaPOAIProyectoMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaPOAIProyecto a un dto
	 * @param paPOAIProyecto Objeto de tipo PaPOAIProyecto con la entidad que se desea mapear
	 * @return un objeto de tipo PaPOAIProyectoDTO mapeado
	 */
	@Mapping(source = "idPOAIProyecto", target = "idPOAIProyecto")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "vigencia", target = "vigencia")
	PaPOAIProyectoDTO paPOAIProyectoEntityToDTO(PaPOAIProyecto paPOAIProyecto);

	/**
	 * Metodo que permite Mapear un PaPOAIProyectoDTO a una entidad
	 * @param paAfsPOAIDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPOAIProyecto", target = "idPOAIProyecto")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	@Mapping(source = "vigencia", target = "vigencia")
	PaPOAIProyecto paPOAIProyectoDTOToEntity(PaPOAIProyectoDTO paAfsPOAIDTO);

	/**
	 * Metodo que mapea una lista de entidades PaPOAIProyecto a una lista de DTO
	 * @param listaPaPOAIProyecto lista que se desea mapear a un DTO
	 * @return una lista de objetos PaPOAIProyectoDTO mapeados
	 */
	List<PaPOAIProyectoDTO> paPOAIProyectoEntitiesToDTO(List<PaPOAIProyecto> listaPaPOAIProyecto);

	/**
	 * Metodo que mapea una lista de PaPOAIProyectoDTO a entidades de tipo PaPOAIProyecto
	 * @param listaPaPOAIProyectoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaPOAIProyecto> paPOAIProyectoDTOToEntities(List<PaPOAIProyectoDTO> listaPaPOAIProyectoDTO);
}
