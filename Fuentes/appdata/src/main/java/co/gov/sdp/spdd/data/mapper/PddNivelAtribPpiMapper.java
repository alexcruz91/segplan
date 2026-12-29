package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddNivelAtribPpiDTO;
import co.gov.sdp.spdd.data.model.ip.PddNivelAtribPpi;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddNivelAtribPpi y PddNivelAtribPpiDTO
 * @author eleal@sumset.com
 * @version 1.0 09/07/20
 */
@Mapper
public interface PddNivelAtribPpiMapper {

	/**
	 * Metodo que permite mapear la entidad PddNivelAtribPpi a un dto
	 * @param pddNivelAtribPpi Objeto de tipo PddNivelAtribPpi con la entidad que se desea mapear
	 * @return un objeto de tipo PddNivelAtribPpiDTO mapeado
	 */
	@Mapping(source = "idNivelPpi", target = "idNivelPpi")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "monto", target = "monto")
	@Mapping(source = "idAtributo.idAtributo", target = "idAtributo")
	PddNivelAtribPpiDTO pddNivelAtrPpiEntityToDTO(PddNivelAtribPpi pddNivelAtribPpi);

	/**
	 * Metodo que permite Mapear un PddNivelAtribPpiDTO a una entidad
	 * @param pddNivelAtrPpiDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idNivelPpi", target = "idNivelPpi")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "monto", target = "monto")
	@Mapping(source = "idAtributo", target = "idAtributo.idAtributo")
	PddNivelAtribPpi pddNivelAtrPpiDTOToEntity(PddNivelAtribPpiDTO pddNivelAtrPpiDTO);

	/**
	 * Metodo que mapea una lista de entidades PddNivelAtribPpi a una lista de DTO
	 * @param pddNivelAtr lista que se desea mapear a un DTO
	 * @return una lista de objetos PddNivelAtribPpiDTO mapeados
	 */
	List<PddNivelAtribPpiDTO> pddNivelAtrPpiEntitiesToDTO(List<PddNivelAtribPpi> pddNivelAtr);

	/**
	 * Metodo que mapea una lista de PddNivelAtribPpiDTO a entidades de tipo PddNivelAtribPpi
	 * @param pddNivelAtrDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddNivelAtribPpi> pddNivelAtrPpiDTOToEntities(List<PddNivelAtribPpiDTO> pddNivelAtrDTO);


}
