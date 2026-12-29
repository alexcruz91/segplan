package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddTechoHaciendaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTechoHaciendaDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddTechoHacienda;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddTechoHacienda y HisVPddTechoHaciendaDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddTechoHaciendaMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddTechoHacienda a un dto
	 * @param hisVPddTechoHacienda Objeto de tipo HisVPddTechoHacienda con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddTechoHaciendaDTO mapeado
	 */
	@Mapping(source = "idTecho", target = "idTecho")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "idHisPlanDesarrollo.idHisPlanDesarrollo", target = "idHisPlanDesarrollo")
	HisVPddTechoHaciendaDTO hisVPddTechoHaciendaEntityToDTO(HisVPddTechoHacienda hisVPddTechoHacienda);

	/**
	 * Metodo que permite Mapear un HisVPddTechoHaciendaDTO a una entidad
	 * @param hisVPddTechoHaciendaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idTecho", target = "idTecho")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "idHisPlanDesarrollo", target = "idHisPlanDesarrollo.idHisPlanDesarrollo")
	HisVPddTechoHacienda hisVPddTechoHaciendaDTOToEntity(HisVPddTechoHaciendaDTO hisVPddTechoHaciendaDTO);

	/**
	 * Metodo que permite Mapear un PddTechoHaciendaDTO a una entidad
	 * @param pddTechoHaciendaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idTecho", target = "idTecho")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "idPlanDesarrollo", target = "idHisPlanDesarrollo.idHisPlanDesarrollo")
	HisVPddTechoHacienda pddTechoHaciendaDTOToEntityHistory(PddTechoHaciendaDTO pddTechoHaciendaDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddTechoHacienda a una lista de DTO
	 * @param listaHisVPddTechoHacienda lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddTechoHaciendaDTO mapeados
	 */
	List<HisVPddTechoHaciendaDTO> hisVPddTechoHaciendaEntitiesToDTO(
			List<HisVPddTechoHacienda> listaHisVPddTechoHacienda);

	/**
	 * Metodo que mapea una lista de HisVPddTechoHaciendaDTO a entidades de tipo HisVPddTechoHacienda
	 * @param listaHisVPddTechoHaciendaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddTechoHacienda> hisVPddTechoHaciendaDTOToEntities(
			List<HisVPddTechoHaciendaDTO> listaHisVPddTechoHaciendaDTO);

	/**
	 * Metodo que mapea una lista de PddTechoHaciendaDTO a entidades de tipo HisVPddTechoHacienda
	 * @param listaPddTechoHaciendaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddTechoHacienda> pddTechoHaciendaDTOToEntitiesHistory(List<PddTechoHaciendaDTO> listaPddTechoHaciendaDTO);
}
