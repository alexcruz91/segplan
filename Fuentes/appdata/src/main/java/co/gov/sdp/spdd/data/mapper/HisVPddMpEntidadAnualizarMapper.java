package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddMpEntidadAnualizarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadAnualizarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTechoHaciendaDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddMpEntidadAnualizar;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddMpEntidadAnualizar y HisVPddMpEntidadAnualizarDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddMpEntidadAnualizarMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddMpEntidadAnualizar a un dto
	 * @param hisVPddMpEntidadAnualizar Objeto de tipo HisVPddMpEntidadAnualizar con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddMpEntidadAnualizarDTO mapeado
	 */
	@Mapping(source = "idMpEntAnualiza", target = "idMpEntAnualiza")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "valor", target = "valor")
	@Mapping(source = "idMpEntidad.idMpEntidad", target = "idMpEntidad")
	HisVPddMpEntidadAnualizarDTO hisVPddMpEntidadAnualizarEntityToDTO(
			HisVPddMpEntidadAnualizar hisVPddMpEntidadAnualizar);

	/**
	 * Metodo que permite Mapear un HisVPddMpEntidadAnualizarDTO a una entidad
	 * @param hisVPddMpEntidadAnualizarDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMpEntAnualiza", target = "idMpEntAnualiza")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "valor", target = "valor")
	@Mapping(source = "idMpEntidad", target = "idMpEntidad.idMpEntidad")
	HisVPddMpEntidadAnualizar hisVPddMpEntidadAnualizarDTOToEntity(
			HisVPddMpEntidadAnualizarDTO hisVPddMpEntidadAnualizarDTO);

	/**
	 * Metodo que permite Mapear un PddMpEntidadAnualizarDTO a una entidad
	 * @param pddMpEntidadAnualizarDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMpEntAnualiza", target = "idMpEntAnualiza")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "valor", target = "valor")
	@Mapping(source = "idMpEntidad", target = "idMpEntidad.idMpEntidad")
	HisVPddMpEntidadAnualizar pddMpEntidadAnualizarDTOToEntityHistory(
			PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddMpEntidadAnualizar a una lista de DTO
	 * @param listaHisVPddMpEntidadAnualizar lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddMpEntidadAnualizarDTO mapeados
	 */
	List<HisVPddMpEntidadAnualizarDTO> hisVPddMpEntidadAnualizarEntitiesToDTO(
			List<HisVPddMpEntidadAnualizar> listaHisVPddMpEntidadAnualizar);

	/**
	 * Metodo que mapea una lista de HisVPddMpEntidadAnualizarDTO a entidades de tipo HisVPddMpEntidadAnualizar
	 * @param listaHisVPddMpEntidadAnualizarDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddMpEntidadAnualizar> hisVPddMpEntidadAnualizarDTOToEntities(
			List<HisVPddMpEntidadAnualizarDTO> listaHisVPddMpEntidadAnualizarDTO);

	/**
	 * Metodo que mapea una lista de PddMpEntidadAnualizarDTO a entidades de tipo HisVPddMpEntidadAnualizar
	 * @param listaPddMpEntidadAnualizarDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddMpEntidadAnualizar> pddMpEntidadAnualizarDTOToEntitiesHistory(
			List<PddMpEntidadAnualizarDTO> listaPddMpEntidadAnualizarDTO);

}
