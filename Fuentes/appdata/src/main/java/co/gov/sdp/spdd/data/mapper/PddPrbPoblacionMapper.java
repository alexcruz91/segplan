package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddPrbPoblacionDTO;
import co.gov.sdp.spdd.data.model.ip.PddPrbPoblacion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddPrbPoblacion y PddPrbPoblacionDTO
 * @author Juan David
 * @version 1.0 19/03/20
 */
@Mapper
public interface PddPrbPoblacionMapper {

	/**
	 * Metodo que permite mapear la entidad PddPrbPoblacion a un dto
	 * @param pddPrbPoblacion Objeto de tipo PddPrbPoblacion con la entidad que se desea mapear
	 * @return un objeto de tipo PddPrbPoblacionDTO mapeado
	 */
	@Mapping(source = "idPoblacion", target = "idPoblacion")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idProblematica.idProblematica", target = "idProblematica")
	PddPrbPoblacionDTO poblacionEntityToDTO(PddPrbPoblacion pddPrbPoblacion);

	/**
	 * Metodo que permite Mapear un PddPrbPoblacionDTO a una entidad
	 * @param pddPrbPoblacionDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPoblacion", target = "idPoblacion")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idProblematica", target = "idProblematica.idProblematica")
	PddPrbPoblacion poblacionDTOToEntity(PddPrbPoblacionDTO pddPrbPoblacionDTO);

	/**
	 * Metodo que mapea una lista de entidades PddPrbPoblacion a una lista de DTO
	 * @param listPoblacion lista que se desea mapear a un DTO
	 * @return una lista de objetos PddPrbPoblacionDTO mapeados
	 */
	List<PddPrbPoblacionDTO> poblacionEntitiesToDTO(List<PddPrbPoblacion> listPoblacion);

	/**
	 * Metodo que mapea una lista de PddPrbPoblacionDTO a entidades de tipo PddPrbPoblacion
	 * @param listPoblacionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddPrbPoblacion> poblacionDTOToEntities(List<PddPrbPoblacionDTO> listPoblacionDTO);
}
