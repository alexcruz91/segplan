package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddPrbIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbIndicadorDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddPrbIndicador;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddPrbIndicador y HisVPddPrbIndicadorDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddPrbIndicadorMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddPrbIndicador a un dto
	 * @param hisVPddPrbIndicador Objeto de tipo HisVPddPrbIndicador con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddPrbIndicadorDTO mapeado
	 */
	@Mapping(source = "idProbInd", target = "idProbInd")
	@Mapping(source = "idIndicador.idIndicador", target = "idIndicador")
	@Mapping(source = "idProblematica.idProblematica", target = "idProblematica")
	HisVPddPrbIndicadorDTO hisVPddPrbIndicadorEntityToDTO(HisVPddPrbIndicador hisVPddPrbIndicador);

	/**
	 * Metodo que permite Mapear un HisVPddPrbIndicadorDTO a una entidad
	 * @param hisVPddPrbIndicadorDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idProbInd", target = "idProbInd")
	@Mapping(source = "idIndicador", target = "idIndicador.idIndicador")
	@Mapping(source = "idProblematica", target = "idProblematica.idProblematica")
	HisVPddPrbIndicador hisVPddPrbIndicadorDTOToEntity(HisVPddPrbIndicadorDTO hisVPddPrbIndicadorDTO);

	/**
	 * Metodo que permite Mapear un PddPrbIndicadorDTO a una entidad
	 * @param pddPrbIndicadorDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idProbInd", target = "idProbInd")
	@Mapping(source = "idIndicador", target = "idIndicador.idIndicador")
	@Mapping(source = "idProblematica", target = "idProblematica.idProblematica")
	HisVPddPrbIndicador pddPrbIndicadorDTOToEntityHistory(PddPrbIndicadorDTO pddPrbIndicadorDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddPrbIndicador a una lista de DTO
	 * @param listaHisVPddPrbIndicador lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddPrbIndicadorDTO mapeados
	 */
	List<HisVPddPrbIndicadorDTO> hisVPddPrbIndicadorEntitiesToDTO(List<HisVPddPrbIndicador> listaHisVPddPrbIndicador);

	/**
	 * Metodo que mapea una lista de HisVPddPrbIndicadorDTO a entidades de tipo HisVPddPrbIndicador
	 * @param listaHisVPddPrbIndicadorDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddPrbIndicador> hisVPddPrbIndicadorDTOToEntities(
			List<HisVPddPrbIndicadorDTO> listaHisVPddPrbIndicadorDTO);

	/**
	 * Metodo que mapea una lista de PddPrbIndicadorDTO a entidades de tipo HisVPddPrbIndicador
	 * @param listaPddPrbIndicadorDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddPrbIndicador> pddPrbIndicadorDTOToEntitiesHistory(List<PddPrbIndicadorDTO> listaPddPrbIndicadorDTO);

}
