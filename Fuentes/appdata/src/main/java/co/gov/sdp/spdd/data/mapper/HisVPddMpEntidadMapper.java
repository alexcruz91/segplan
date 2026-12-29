package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTechoHaciendaDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddMpEntidad;
import co.gov.sdp.spdd.data.model.ip.HisVPddTechoHacienda;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddMpEntidad y HisVPddMpEntidadDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddMpEntidadMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddMpEntidad a un dto
	 * @param hisVPddMpEntidad Objeto de tipo HisVPddMpEntidad con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddMpEntidadDTO mapeado
	 */
	@Mapping(source = "idMpEntidad", target = "idMpEntidad")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idMetaProducto.idMetaProducto", target = "idMetaProducto")
	HisVPddMpEntidadDTO hisVPddMpEntidadEntityToDTO(HisVPddMpEntidad hisVPddMpEntidad);

	/**
	 * Metodo que permite Mapear un HisVPddMpEntidadDTO a una entidad
	 * @param hisVPddMpEntidadDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMpEntidad", target = "idMpEntidad")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idMetaProducto", target = "idMetaProducto.idMetaProducto")
	HisVPddMpEntidad hisVPddMpEntidadDTOToEntity(HisVPddMpEntidadDTO hisVPddMpEntidadDTO);

	/**
	 * Metodo que permite Mapear un PddMpEntidadDTO a una entidad
	 * @param pddMpEntidadDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMpEntidad", target = "idMpEntidad")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idMetaProducto", target = "idMetaProducto.idMetaProducto")
	HisVPddMpEntidad pddMpEntidadDTOToEntityHistory(PddMpEntidadDTO pddMpEntidadDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddMpEntidad a una lista de DTO
	 * @param listaHisVPddMpEntidad lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddMpEntidadDTO mapeados
	 */
	List<HisVPddMpEntidadDTO> hisVPddMpEntidadEntitiesToDTO(List<HisVPddMpEntidad> listaHisVPddMpEntidad);

	/**
	 * Metodo que mapea una lista de HisVPddMpEntidadDTO a entidades de tipo HisVPddMpEntidad
	 * @param listaHisVPddMpEntidadDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddMpEntidad> hisVPddMpEntidadDTOToEntities(List<HisVPddMpEntidadDTO> listaHisVPddMpEntidadDTO);

	/**
	 * Metodo que mapea una lista de PddMpEntidadDTO a entidades de tipo HisVPddMpEntidad
	 * @param listaPddMpEntidadDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddMpEntidad> pddMpEntidadDTOToEntitiesHistory(List<PddMpEntidadDTO> listaPddMpEntidadDTO);

}
