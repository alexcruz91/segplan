package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorAnualizarDTO;
import co.gov.sdp.spdd.data.model.ip.PddMpIndicadorAnualizar;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddMpIndicadorAnualizar y PddMpIndicadorAnualizarDTO
 * @author Nicolas Zuluaga
 * @version 1.0 08/09/20
 */
@Mapper
public interface PddMpIndicadorAnualizarMapper {

	/**
	 * Metodo que permite mapear la entidad PddMpIndicadorAnualizar a un dto
	 * @param pddMpIndicadorAnualizar Objeto de tipo PddMpIndicadorAnualizar con la entidad que se desea mapear
	 * @return un objeto de tipo PddMpIndicadorAnualizarDTO mapeado
	 */
	@Mapping(source = "idMpIndAnualiza", target = "idMpIndAnualiza")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "valor", target = "valor")
	@Mapping(source = "idMetaProdInd.idMetaProdInd", target = "idMetaProdInd")
	PddMpIndicadorAnualizarDTO pddMpIndicadorAnualizarEntityToDTO(PddMpIndicadorAnualizar pddMpIndicadorAnualizar);

	/**
	 * Metodo que permite Mapear un PddMpIndicadorAnualizarDTO a una entidad
	 * @param pddMpIndicadorAnualizarDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMpIndAnualiza", target = "idMpIndAnualiza")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "valor", target = "valor")
	@Mapping(source = "idMetaProdInd", target = "idMetaProdInd.idMetaProdInd")
	PddMpIndicadorAnualizar pddMpIndicadorAnualizarDTOToEntity(PddMpIndicadorAnualizarDTO pddMpIndicadorAnualizarDTO);

	/**
	 * Metodo que mapea una lista de entidades PddMpIndicadorAnualizar a una lista de DTO
	 * @param listaPddMpIndicadorAnualizar lista que se desea mapear a un DTO
	 * @return una lista de objetos PddMpIndicadorAnualizarDTO mapeados
	 */
	List<PddMpIndicadorAnualizarDTO> pddMpIndicadorAnualizarEntitiesToDTO(
			List<PddMpIndicadorAnualizar> listaPddMpIndicadorAnualizar);

	/**
	 * Metodo que mapea una lista de PddMpIndicadorAnualizarDTO a entidades de tipo PddMpIndicadorAnualizar
	 * @param listaPddMpIndicadorAnualizarDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddMpIndicadorAnualizar> pddMpIndicadorAnualizarDTOToEntities(
			List<PddMpIndicadorAnualizarDTO> listaPddMpIndicadorAnualizarDTO);

}
