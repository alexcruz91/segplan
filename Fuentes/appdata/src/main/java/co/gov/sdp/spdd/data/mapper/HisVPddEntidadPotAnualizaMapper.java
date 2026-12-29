package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddEntidadPotAnualizaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadPotAnualizaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTechoHaciendaDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddEntidadPotAnualiza;
import co.gov.sdp.spdd.data.model.ip.HisVPddTechoHacienda;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddEntidadPotAnualiza y HisVPddEntidadPotAnualizaDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddEntidadPotAnualizaMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddEntidadPotAnualiza a un dto
	 * @param hisVPddEntidadPotAnualiza Objeto de tipo HisVPddEntidadPotAnualiza con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddEntidadPotAnualizaDTO mapeado
	 */
	@Mapping(source = "idAnualizaPot", target = "idAnualizaPot")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "idObraProyPot.idMpEntPot", target = "idObraProyPot")
	HisVPddEntidadPotAnualizaDTO hisVPddEntidadPotAnualizaEntityToDTO(
			HisVPddEntidadPotAnualiza hisVPddEntidadPotAnualiza);

	/**
	 * Metodo que permite Mapear un HisVPddEntidadPotAnualizaDTO a una entidad
	 * @param hisVPddEntidadPotAnualizaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idAnualizaPot", target = "idAnualizaPot")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "idObraProyPot", target = "idObraProyPot.idMpEntPot")
	HisVPddEntidadPotAnualiza hisVPddEntidadPotAnualizaDTOToEntity(
			HisVPddEntidadPotAnualizaDTO hisVPddEntidadPotAnualizaDTO);

//	@Mapping(source = "pddMpEntidadPotAnualizaDTO.idAnualizaPot", target = "idAnualizaPot")
//	@Mapping(source = "pddMpEntidadPotAnualizaDTO.vigencia", target = "vigencia")
//	@Mapping(source = "pddMpEntidadPotAnualizaDTO.recursos", target = "recursos")
//	@Mapping(source = "pddMpEntidadPotAnualizaDTO.idObraProyPot", target = "idObraProyPot.idMpEntPot")
//	HisVPddEntidadPotAnualiza pddEntidadPotAnualizaDTOToEntityHistory(
//			PddMpEntidadPotAnualizaDTO pddMpEntidadPotAnualizaDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddEntidadPotAnualiza a una lista de DTO
	 * @param listaHisVPddEntidadPotAnualiza lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddEntidadPotAnualizaDTO mapeados
	 */
	List<HisVPddEntidadPotAnualizaDTO> hisVPddEntidadPotAnualizaEntitiesToDTO(
			List<HisVPddEntidadPotAnualiza> listaHisVPddEntidadPotAnualiza);

	/**
	 * Metodo que mapea una lista de HisVPddEntidadPotAnualizaDTO a entidades de tipo HisVPddEntidadPotAnualiza
	 * @param listaHisVPddEntidadPotAnualizaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddEntidadPotAnualiza> hisVPddEntidadPotAnualizaDTOToEntities(
			List<HisVPddEntidadPotAnualizaDTO> listaHisVPddEntidadPotAnualizaDTO);

//	List<HisVPddEntidadPotAnualiza> pddEntidadPotAnualizaDTOToEntitiesHistory(
//			List<PddMpEntidadPotAnualizaDTO> listaPddMpEntidadPotAnualizaDTO);

}
