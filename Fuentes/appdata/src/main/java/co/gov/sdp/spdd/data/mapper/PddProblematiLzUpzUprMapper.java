package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddProblematiLzUpzUprDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaSubLocalDTO;
import co.gov.sdp.spdd.data.model.ip.PddProblematiLzUpzUpr;
import co.gov.sdp.spdd.data.model.ip.PddProblematicaSubLocal;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddProblematiLzUpzUpr y PddProblematiLzUpzUprDTO
 * @author Nicolas Zuluaga
 * @version 1.0 01/02/21
 */
@Mapper
public interface PddProblematiLzUpzUprMapper {

	/**
	 * Metodo que permite mapear la entidad PddProblematiLzUpzUpr a un dto
	 * @param pddProblematiLzUpzUpr Objeto de tipo PddProblematiLzUpzUpr con la entidad que se desea mapear
	 * @return un objeto de tipo PddProblematicaSubLocalDTO mapeado
	 */
	@Mapping(source = "idProblematiLzUpzUpr", target = "idProblematiLzUpzUpr")
	@Mapping(source = "idProblematicaSubLocal.idProblematicaSubLocal", target = "idProblematicaSubLocal")
	@Mapping(source = "idProblematicaSubLocal.idLsSublocalizacion.idArgumento", target = "idLsSublocalizacionDeProblematicaSublocal")
	@Mapping(source = "idProblematicaSubLocal.idLsSublocalizacion.resultado", target = "stringLsSublocalizacionDeProblematicaSublocal")
	@Mapping(source = "idLsUprUpz.idArgumento", target = "idLsUprUpz")
	@Mapping(source = "idLsUprUpz.resultado", target = "stringLsUprUpz")
	public PddProblematiLzUpzUprDTO pddProblematiLzUpzUprEntityToDTO(PddProblematiLzUpzUpr pddProblematiLzUpzUpr);

	/**
	 * Metodo que permite Mapear un PddProblematiLzUpzUprDTO a una entidad
	 * @param pddProblematiLzUpzUprDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idProblematiLzUpzUpr", target = "idProblematiLzUpzUpr")
	@Mapping(source = "idProblematicaSubLocal", target = "idProblematicaSubLocal.idProblematicaSubLocal")
	@Mapping(source = "idLsUprUpz", target = "idLsUprUpz.idArgumento")
	public PddProblematiLzUpzUpr pddProblematiLzUpzUprDTOToEntity(PddProblematiLzUpzUprDTO pddProblematiLzUpzUprDTO);

	/**
	 * Metodo que mapea una lista de entidades PddProblematiLzUpzUpr a una lista de DTO
	 * @param listaPddProblematiLzUpzUpr lista que se desea mapear a un DTO
	 * @return una lista de objetos PddProblematiLzUpzUprDTO mapeados
	 */
	public List<PddProblematiLzUpzUprDTO> pddProblematiLzUpzUprEntitiesToDTO(
			List<PddProblematiLzUpzUpr> listaPddProblematiLzUpzUpr);

	/**
	 * Metodo que mapea una lista de PddProblematiLzUpzUprDTO a entidades de tipo PddProblematiLzUpzUpr
	 * @param listaPddProblematiLzUpzUprDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	public List<PddProblematiLzUpzUpr> pddProblematiLzUpzUprDTOToEntities(
			List<PddProblematiLzUpzUprDTO> listaPddProblematiLzUpzUprDTO);

}
