package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddSubtemaTransversalDTO;
import co.gov.sdp.spdd.data.model.ip.PddSubtemaTransversal;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddSubtemaTransversal y PddSubtemaTransversalDTO
 * @author eleal@sumset.com
 * @version 1.0 16/07/20
 */
@Mapper
public interface PddSubtemaTransversalMapper extends Serializable{

	/**
	 * Metodo que permite mapear la entidad PddSubtemaTransversal a un dto
	 * @param pddSubtemaTransversal Objeto de tipo PddSubtemaTransversal con la entidad que se desea mapear
	 * @return un objeto de tipo PddSubtemaTransversalDTO mapeado
	 */
	@Mapping(source = "idSubtema", target = "idSubtema")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idTema.idTema", target = "idTema")
	@Mapping(source = "descripcion", target = "descripcionSubtema")
	PddSubtemaTransversalDTO pddSubtemaTransversalEntityToDTO(PddSubtemaTransversal pddSubtemaTransversal);

	/**
	 * Metodo que permite Mapear un PddSubtemaTransversalDTO a una entidad
	 * @param pddSubtemaTransversalDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idSubtema", target = "idSubtema")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idTema", target = "idTema.idTema")
	PddSubtemaTransversal pddSubtemaTransversalDTOToEntity(PddSubtemaTransversalDTO pddSubtemaTransversalDTO);

	/**
	 * Metodo que mapea una lista de entidades PddSubtemaTransversal a una lista de DTO
	 * @param listaSubtemaTransversal lista que se desea mapear a un DTO
	 * @return una lista de objetos PddSubtemaTransversalDTO mapeados
	 */
	List<PddSubtemaTransversalDTO> pddSubtemaTransversalEntitiesToDTO(List<PddSubtemaTransversal> listaSubtemaTransversal);

	/**
	 * Metodo que mapea una lista de PddSubtemaTransversalDTO a entidades de tipo PddSubtemaTransversal
	 * @param listaSubtemaTransversalDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddSubtemaTransversal> pddSubtemaTransversalDTOToEntities(List<PddSubtemaTransversalDTO> listaSubtemaTransversalDTO);

}
