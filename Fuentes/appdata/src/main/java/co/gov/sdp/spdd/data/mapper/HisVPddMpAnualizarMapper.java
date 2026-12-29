package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddMpAnualizarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpAnualizarDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddMpAnualizar;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddMpAnualizar y HisVPddMpAnualizarDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddMpAnualizarMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddMpAnualizar a un dto
	 * @param hisVPddMpAnualizar Objeto de tipo HisVPddMpAnualizar con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddMpAnualizarDTO mapeado
	 */
	@Mapping(source = "idAnualizar", target = "idAnualizar")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "idMetaProducto.idMetaProducto", target = "idMetaProducto")
	HisVPddMpAnualizarDTO hisVPddMpAnualizarEntityToDTO(HisVPddMpAnualizar hisVPddMpAnualizar);

	/**
	 * Metodo que permite Mapear un HisVPddMpAnualizarDTO a una entidad
	 * @param hisVPddMpAnualizarDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idAnualizar", target = "idAnualizar")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "idMetaProducto", target = "idMetaProducto.idMetaProducto")
	HisVPddMpAnualizar hisVPddMpAnualizarDTOToEntity(HisVPddMpAnualizarDTO hisVPddMpAnualizarDTO);

	/**
	 * Metodo que permite Mapear un PddMpAnualizarDTO a una entidad
	 * @param pddMpAnualizarDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idAnualizar", target = "idAnualizar")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "idMetaProducto", target = "idMetaProducto.idMetaProducto")
	HisVPddMpAnualizar pddMpAnualizarDTOToEntityHistory(PddMpAnualizarDTO pddMpAnualizarDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddMpAnualizar a una lista de DTO
	 * @param listaHisVPddMpAnualizar lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddMpAnualizarDTO mapeados
	 */
	List<HisVPddMpAnualizarDTO> hisVPddMpAnualizarEntitiesToDTO(List<HisVPddMpAnualizar> listaHisVPddMpAnualizar);

	/**
	 * Metodo que mapea una lista de HisVPddMpAnualizarDTO a entidades de tipo HisVPddMpAnualizar
	 * @param listaHisVPddMpAnualizarDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddMpAnualizar> hisVPddMpAnualizarDTOToEntities(List<HisVPddMpAnualizarDTO> listaHisVPddMpAnualizarDTO);

	/**
	 * Metodo que mapea una lista de PddMpAnualizarDTO a entidades de tipo HisVPddMpAnualizar
	 * @param listaPddMpAnualizarDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddMpAnualizar> pddMpAnualizarDTOToEntitiesHistory(List<PddMpAnualizarDTO> listaPddMpAnualizarDTO);

}
