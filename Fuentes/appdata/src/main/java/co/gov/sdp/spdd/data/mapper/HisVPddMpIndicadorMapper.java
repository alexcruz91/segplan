package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddMpIndicador;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddMpIndicador y HisVPddMpIndicadorDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddMpIndicadorMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddMpIndicador a un dto
	 * @param hisVPddMpIndicador Objeto de tipo HisVPddMpIndicador con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddMpIndicadorDTO mapeado
	 */
	@Mapping(source = "idMetaProdInd", target = "idMetaProdInd")
	@Mapping(source = "idIndicador.idIndicador", target = "idIndicador")
	@Mapping(source = "idMetaProducto.idMetaProducto", target = "idMetaProducto")
	HisVPddMpIndicadorDTO hisVPddMpIndicadorEntityToDTO(HisVPddMpIndicador hisVPddMpIndicador);

	/**
	 * Metodo que permite Mapear un HisVPddMpIndicadorDTO a una entidad
	 * @param hisVPddMpIndicadorDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMetaProdInd", target = "idMetaProdInd")
	@Mapping(source = "idIndicador", target = "idIndicador.idIndicador")
	@Mapping(source = "idMetaProducto", target = "idMetaProducto.idMetaProducto")
	HisVPddMpIndicador hisVPddMpIndicadorDTOToEntity(HisVPddMpIndicadorDTO hisVPddMpIndicadorDTO);

	/**
	 * Metodo que permite Mapear un PddMpIndicadorDTO a una entidad
	 * @param pddMpIndicadorDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMetaProdInd", target = "idMetaProdInd")
	@Mapping(source = "idIndicador", target = "idIndicador.idIndicador")
	@Mapping(source = "idMetaProducto", target = "idMetaProducto.idMetaProducto")
	HisVPddMpIndicador pddMpIndicadorDTOToEntityHistory(PddMpIndicadorDTO pddMpIndicadorDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddMpIndicador a una lista de DTO
	 * @param listaHisVPddMpIndicador lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddMpIndicadorDTO mapeados
	 */
	List<HisVPddMpIndicadorDTO> hisVPddMpIndicadorEntitiesToDTO(List<HisVPddMpIndicador> listaHisVPddMpIndicador);

	/**
	 * Metodo que mapea una lista de HisVPddMpIndicadorDTO a entidades de tipo HisVPddMpIndicador
	 * @param listaHisVPddMpIndicadorDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddMpIndicador> hisVPddMpIndicadorDTOToEntities(List<HisVPddMpIndicadorDTO> listaHisVPddMpIndicadorDTO);

	/**
	 * Metodo que mapea una lista de PddMpIndicadorDTO a entidades de tipo HisVPddMpIndicador
	 * @param listaPddMpIndicadorDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddMpIndicador> pddMpIndicadorDTOToEntitiesHistory(List<PddMpIndicadorDTO> listaPddMpIndicadorDTO);

}
