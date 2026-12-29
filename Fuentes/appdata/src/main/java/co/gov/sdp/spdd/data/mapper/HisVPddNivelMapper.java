package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.PddNivelDTO;
import co.gov.sdp.nhspdd.common.dto.ip.HisVPddNivelDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddNivel;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddNivel y HisVPddNivelDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddNivelMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddNivel a un dto
	 * @param hisVPddNivel Objeto de tipo HisVPddNivel con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddNivelDTO mapeado
	 */
	@Mapping(source = "idPddNivel", target = "idPddNivel")
	@Mapping(source = "codNivel", target = "codNivel")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "obligatorioPdl", target = "obligatorioPdl")
	@Mapping(source = "idHisPlanDesarrollo.idHisPlanDesarrollo", target = "idHisPlanDesarrollo")
	HisVPddNivelDTO hisVPddNivelEntityToDTO(HisVPddNivel hisVPddNivel);

	/**
	 * Metodo que permite Mapear un HisVPddNivelDTO a una entidad
	 * @param hisVPddNivelDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPddNivel", target = "idPddNivel")
	@Mapping(source = "codNivel", target = "codNivel")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "obligatorioPdl", target = "obligatorioPdl")
	@Mapping(source = "idHisPlanDesarrollo", target = "idHisPlanDesarrollo.idHisPlanDesarrollo")
	HisVPddNivel hisVPddNivelDTOToEntity(HisVPddNivelDTO hisVPddNivelDTO);

	/**
	 * Metodo que permite Mapear un HisVPddNivel a una entidad
	 * @param pddNivelDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPddNivel", target = "idPddNivel")
	@Mapping(source = "codNivel", target = "codNivel")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "obligatorioPdl", target = "obligatorioPdl")
	@Mapping(source = "idPlanDesarrollo", target = "idHisPlanDesarrollo.idHisPlanDesarrollo")
	HisVPddNivel pddNivelDTOToEntityHistory(PddNivelDTO pddNivelDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddNivel a una lista de DTO
	 * @param listaHisVPddNivel lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddNivelDTO mapeados
	 */
	List<HisVPddNivelDTO> hisVPddNivelEntitiesToDTO(List<HisVPddNivel> listaHisVPddNivel);

	/**
	 * Metodo que mapea una lista de HisVPddNivelDTO a entidades de tipo HisVPddNivel
	 * @param listaHisVPddNivelDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddNivel> hisVPddNivelDTOToEntities(List<HisVPddNivelDTO> listaHisVPddNivelDTO);

	/**
	 * Metodo que mapea una lista de PddNivelDTO a entidades de tipo HisVPddNivel
	 * @param listaPddNivelDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddNivel> pddNivelDTOToEntitiesHistory(List<PddNivelDTO> listaPddNivelDTO);

}
