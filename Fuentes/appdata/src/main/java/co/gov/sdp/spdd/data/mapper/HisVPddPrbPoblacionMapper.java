package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddPrbPoblacionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbPoblacionDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddPrbPoblacion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddPrbPoblacion y HisVPddPrbPoblacionDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddPrbPoblacionMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddPrbPoblacion a un dto
	 * @param hisVPddPrbPoblacion Objeto de tipo HisVPddPrbIndicador con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddPrbPoblacionDTO mapeado
	 */
	@Mapping(source = "idPoblacion", target = "idPoblacion")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idProblematica.idProblematica", target = "idProblematica")
	HisVPddPrbPoblacionDTO hisVPddPrbPoblacionEntityToDTO(HisVPddPrbPoblacion hisVPddPrbPoblacion);

	/**
	 * Metodo que permite Mapear un HisVPddPrbPoblacionDTO a una entidad
	 * @param hisVPddPrbPoblacionDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPoblacion", target = "idPoblacion")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idProblematica", target = "idProblematica.idProblematica")
	HisVPddPrbPoblacion hisVPddPrbPoblacionDTOToEntity(HisVPddPrbPoblacionDTO hisVPddPrbPoblacionDTO);

	/**
	 * Metodo que permite Mapear un PddPrbPoblacionDTO a una entidad
	 * @param pddPrbPoblacionDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPoblacion", target = "idPoblacion")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idProblematica", target = "idProblematica.idProblematica")
	HisVPddPrbPoblacion pddPrbPoblacionDTOToEntityHistory(PddPrbPoblacionDTO pddPrbPoblacionDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddPrbPoblacion a una lista de DTO
	 * @param listaHisVPddPrbPoblacion lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddPrbPoblacionDTO mapeados
	 */
	List<HisVPddPrbPoblacionDTO> hisVPddPrbPoblacionEntitiesToDTO(List<HisVPddPrbPoblacion> listaHisVPddPrbPoblacion);

	/**
	 * Metodo que mapea una lista de HisVPddPrbPoblacionDTO a entidades de tipo HisVPddPrbPoblacion
	 * @param listaHisVPddPrbPoblacionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddPrbPoblacion> hisVPddPrbPoblacionDTOToEntities(
			List<HisVPddPrbPoblacionDTO> listaHisVPddPrbPoblacionDTO);

	/**
	 * Metodo que mapea una lista de PddPrbPoblacionDTO a entidades de tipo HisVPddPrbPoblacion
	 * @param listaPddPrbPoblacionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddPrbPoblacion> pddPrbPoblacionDTOToEntitiesHistory(List<PddPrbPoblacionDTO> listaPddPrbPoblacionDTO);

}
