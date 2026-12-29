package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddMetaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddMeta;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddMeta y HisVPddMetaDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddMetaMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddMeta a un dto
	 * @param hisVPddMeta Objeto de tipo HisVPddMeta con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddMetaDTO mapeado
	 */
	@Mapping(source = "idMeta", target = "idMeta")
	@Mapping(source = "meta", target = "meta")
	@Mapping(source = "idTipoMetaLs", target = "idTipoMetaLs")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idEspecifico.idEspecifico", target = "idEspecifico")
	HisVPddMetaDTO hisVPddMetaEntityToDTO(HisVPddMeta hisVPddMeta);

	/**
	 * Metodo que permite Mapear un HisVPddMetaDTO a una entidad
	 * @param hisVPddMetaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMeta", target = "idMeta")
	@Mapping(source = "meta", target = "meta")
	@Mapping(source = "idTipoMetaLs", target = "idTipoMetaLs")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idEspecifico", target = "idEspecifico.idEspecifico")
	HisVPddMeta hisVPddMetaDTOToEntity(HisVPddMetaDTO hisVPddMetaDTO);

	/**
	 * Metodo que permite Mapear un PddMetaDTO a una entidad
	 * @param pddMetaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMeta", target = "idMeta")
	@Mapping(source = "meta", target = "meta")
	@Mapping(source = "idTipoMetaLs", target = "idTipoMetaLs")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idEspecifico", target = "idEspecifico.idEspecifico")
	HisVPddMeta pddMetaDTOToEntityHistory(PddMetaDTO pddMetaDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddMeta a una lista de DTO
	 * @param listaHisVPddMeta lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddMetaDTO mapeados
	 */
	List<HisVPddMetaDTO> hisVPddMetaEntitiesToDTO(List<HisVPddMeta> listaHisVPddMeta);

	/**
	 * Metodo que mapea una lista de HisVPddMetaDTO a entidades de tipo HisVPddMeta
	 * @param listaHisVPddMetaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddMeta> hisVPddMetaDTOToEntities(List<HisVPddMetaDTO> listaHisVPddMetaDTO);

	/**
	 * Metodo que mapea una lista de PddMetaDTO a entidades de tipo HisVPddMeta
	 * @param listaPddMetaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddMeta> pddMetaDTOToEntitiesHistory(List<PddMetaDTO> listaPddMetaDTO);

}
