package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddTemaTransversalDTO;
import co.gov.sdp.spdd.data.model.ip.PddTemaTransversal;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddTemaTransversal y PddTemaTransversalDTO
 * @author eleal@sumset.com
 * @version 1.0 16/07/20
 */
@Mapper
public interface PddTemaTransversalMapper extends Serializable{

	/**
	 * Metodo que permite mapear la entidad PddTemaTransversal a un dto
	 * @param pddTemaTransversal Objeto de tipo PddTemaTransversal con la entidad que se desea mapear
	 * @return un objeto de tipo PddTemaTransversalDTO mapeado
	 */
	@Mapping(source = "idTema", target = "idTema")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	PddTemaTransversalDTO pddTemaTransversalEntityToDTO(PddTemaTransversal pddTemaTransversal);

	/**
	 * Metodo que permite Mapear un PddTemaTransversalDTO a una entidad
	 * @param pddTemaTransversalDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idTema", target = "idTema")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
	PddTemaTransversal pddTemaTransversalDTOToEntity(PddTemaTransversalDTO pddTemaTransversalDTO);

	/**
	 * Metodo que mapea una lista de entidades PddTemaTransversal a una lista de DTO
	 * @param listaTemaTransversal lista que se desea mapear a un DTO
	 * @return una lista de objetos PddTemaTransversalDTO mapeados
	 */
	List<PddTemaTransversalDTO> pddTemaTransversalEntitiesToDTO(List<PddTemaTransversal> listaTemaTransversal);

	/**
	 * Metodo que mapea una lista de PddTemaTransversalDTO a entidades de tipo PddTemaTransversal
	 * @param listaTemaTransversalDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddTemaTransversal> pddTemaTransversalDTOToEntities(List<PddTemaTransversalDTO> listaTemaTransversalDTO);

}
