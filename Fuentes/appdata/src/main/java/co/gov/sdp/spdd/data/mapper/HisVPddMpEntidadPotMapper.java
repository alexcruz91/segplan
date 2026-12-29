package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddMpEntidadPotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadPotDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddMpEntidadPot;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddMpEntidadPot y HisVPddMpEntidadPotDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddMpEntidadPotMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddMpEntidadPot a un dto
	 * @param hisVPddMpEntidadPot Objeto de tipo HisVPddMpEntidadPot con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddMpEntidadPotDTO mapeado
	 */
	@Mapping(source = "idMpEntPot", target = "idMpEntPot")
	@Mapping(source = "idMpEntidad.idMpEntidad", target = "idMpEntidad")
	@Mapping(source = "idObraProyPot.idObra", target = "idObraProyPot")
	HisVPddMpEntidadPotDTO hisVPddMpEntidadPotEntityToDTO(HisVPddMpEntidadPot hisVPddMpEntidadPot);

	/**
	 * Metodo que permite Mapear un HisVPddMpEntidadPotDTO a una entidad
	 * @param hisVPddMpEntidadPotDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMpEntPot", target = "idMpEntPot")
	@Mapping(source = "idMpEntidad", target = "idMpEntidad.idMpEntidad")
	@Mapping(source = "idObraProyPot", target = "idObraProyPot.idObra")
	HisVPddMpEntidadPot hisVPddMpEntidadPotDTOToEntity(HisVPddMpEntidadPotDTO hisVPddMpEntidadPotDTO);

	/**
	 * Metodo que permite Mapear un PddMpEntidadPotDTO a una entidad
	 * @param pddMpEntidadPotDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMpEntPot", target = "idMpEntPot")
	@Mapping(source = "idMpEntidad", target = "idMpEntidad.idMpEntidad")
	@Mapping(source = "idObraProyPot", target = "idObraProyPot.idObra")
	HisVPddMpEntidadPot MpEntidadPot(PddMpEntidadPotDTO pddMpEntidadPotDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddMpEntidadPot a una lista de DTO
	 * @param listaHisVPddMpEntidadPot lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddMpEntidadPotDTO mapeados
	 */
	List<HisVPddMpEntidadPotDTO> hisVPddMpEntidadPotEntitiesToDTO(List<HisVPddMpEntidadPot> listaHisVPddMpEntidadPot);

	/**
	 * Metodo que mapea una lista de HisVPddMpEntidadPotDTO a entidades de tipo HisVPddMpEntidadPot
	 * @param listaHisVPddMpEntidadPotDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddMpEntidadPot> hisVPddMpEntidadPotDTOToEntities(
			List<HisVPddMpEntidadPotDTO> listaHisVPddMpEntidadPotDTO);

	/**
	 * Metodo que mapea una lista de PddMpEntidadPotDTO a entidades de tipo HisVPddMpEntidadPot
	 * @param listaPddMpEntidadPotDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddMpEntidadPot> pddMpEntidadPotDTOToEntitiesHistory(List<PddMpEntidadPotDTO> listaPddMpEntidadPotDTO);

}
