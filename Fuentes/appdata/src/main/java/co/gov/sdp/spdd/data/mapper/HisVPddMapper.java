package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.ip.HisVPddDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTechoHaciendaDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPdd;
import co.gov.sdp.spdd.data.model.ip.HisVPddTechoHacienda;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPdd y HisVPddDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPdd a un dto
	 * @param hisVPdd Objeto de tipo HisVPdd con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddDTO mapeado
	 */
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "nombrePlan", target = "nombrePlan")
	@Mapping(source = "siglaPlan", target = "siglaPlan")
	@Mapping(source = "idLsAdoptado", target = "idLsAdoptado")
	@Mapping(source = "actoAdministrativo", target = "actoAdministrativo")
	@Mapping(source = "fechaActo", target = "fechaActo", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "yearInicio", target = "yearInicio")
	@Mapping(source = "idLsNiveles", target = "idLsNiveles")
	@Mapping(source = "idLsEstadoPlan", target = "idLsEstadoPlan")
	@Mapping(source = "nombreAlcalde", target = "nombreAlcalde")
	@Mapping(source = "correoAlcalde", target = "correoAlcalde")
	@Mapping(source = "programaGobierno", target = "programaGobierno")
	@Mapping(source = "idLsAvanceSgr", target = "idLsAvanceSgr")
	@Mapping(source = "yearFinal", target = "yearFinal")
	@Mapping(source = "idHisPlanDesarrollo", target = "idHisPlanDesarrollo")
	@Mapping(source = "version", target = "version")
	HisVPddDTO hisVPddEntityToDTO(HisVPdd hisVPdd);

	/**
	 * Metodo que permite Mapear un HisVPddDTO a una entidad
	 * @param hisVPddDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "nombrePlan", target = "nombrePlan")
	@Mapping(source = "siglaPlan", target = "siglaPlan")
	@Mapping(source = "idLsAdoptado", target = "idLsAdoptado")
	@Mapping(source = "actoAdministrativo", target = "actoAdministrativo")
	@Mapping(source = "fechaActo", target = "fechaActo", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "yearInicio", target = "yearInicio")
	@Mapping(source = "idLsNiveles", target = "idLsNiveles")
	@Mapping(source = "idLsEstadoPlan", target = "idLsEstadoPlan")
	@Mapping(source = "nombreAlcalde", target = "nombreAlcalde")
	@Mapping(source = "correoAlcalde", target = "correoAlcalde")
	@Mapping(source = "programaGobierno", target = "programaGobierno")
	@Mapping(source = "idLsAvanceSgr", target = "idLsAvanceSgr")
	@Mapping(source = "yearFinal", target = "yearFinal")
	@Mapping(source = "idHisPlanDesarrollo", target = "idHisPlanDesarrollo")
	@Mapping(source = "version", target = "version")
	HisVPdd hisVPddDTOToEntity(HisVPddDTO hisVPddDTO);

	/**
	 * Metodo que permite Mapear un PddDTO a una entidad
	 * @param pddDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "nombrePlan", target = "nombrePlan")
	@Mapping(source = "siglaPlan", target = "siglaPlan")
	@Mapping(source = "idLsAdoptado", target = "idLsAdoptado")
	@Mapping(source = "actoAdministrativo", target = "actoAdministrativo")
	@Mapping(source = "fechaActo", target = "fechaActo", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "yearInicio", target = "yearInicio")
	@Mapping(source = "idLsNiveles", target = "idLsNiveles")
	@Mapping(source = "idLsEstadoPlan", target = "idLsEstadoPlan")
	@Mapping(source = "nombreAlcalde", target = "nombreAlcalde")
	@Mapping(source = "correoAlcalde", target = "correoAlcalde")
	@Mapping(source = "programaGobierno", target = "programaGobierno")
	@Mapping(source = "idLsAvanceSgr", target = "idLsAvanceSgr")
	@Mapping(source = "yearFinal", target = "yearFinal")
	// @Mapping(source = "idHisPlanDesarrollo", target =
	// "idHisPlanDesarrollo")
	@Mapping(source = "version", target = "version")
	HisVPdd pddDTOToEntityHistory(PddDTO pddDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPdd a una lista de DTO
	 * @param listaHisPdd lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddDTO mapeados
	 */
	List<HisVPddDTO> hisPddEntitiesToDTO(List<HisVPdd> listaHisPdd);

	/**
	 * Metodo que mapea una lista de HisVPddDTO a entidades de tipo HisVPdd
	 * @param listaHisPddDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPdd> hisPddDTOToEntities(List<HisVPddDTO> listaHisPddDTO);

	/**
	 * Metodo que mapea una lista de PddDTO a entidades de tipo HisVPdd
	 * @param listaPddDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPdd> pddDTOToEntitiesHistory(List<PddDTO> listaPddDTO);

}
