package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddObraConcretaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddObraConcretaDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddObraConcreta;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddObraConcreta y HisVPddObraConcretaDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddObraConcretaMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddObraConcreta a un dto
	 * @param hisVPddObraConcreta Objeto de tipo HisVPddObraConcreta con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddObraConcretaDTO mapeado
	 */
	@Mapping(source = "idConcreta", target = "idConcreta")
	@Mapping(source = "obraConcreta", target = "obraConcreta")
	@Mapping(source = "idMeta.idMeta", target = "idMeta")
	HisVPddObraConcretaDTO hisVPddObraConcretaEntityToDTO(HisVPddObraConcreta hisVPddObraConcreta);

	/**
	 * Metodo que permite Mapear un HisVPddObraConcretaDTO a una entidad
	 * @param hisVPddObraConcretaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idConcreta", target = "idConcreta")
	@Mapping(source = "obraConcreta", target = "obraConcreta")
	@Mapping(source = "idMeta", target = "idMeta.idMeta")
	HisVPddObraConcreta hisVPddObraConcretaDTOToEntity(HisVPddObraConcretaDTO hisVPddObraConcretaDTO);

	/**
	 * Metodo que permite Mapear un PddObraConcretaDTO a una entidad
	 * @param pddObraConcretaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	// @Mapping(source = "idConcreta", target = "idConcreta")
	@Mapping(source = "obraConcreta", target = "obraConcreta")
	@Mapping(source = "idMeta", target = "idMeta.idMeta")
	HisVPddObraConcreta pddObraConcretaDTOToEntityHistory(PddObraConcretaDTO pddObraConcretaDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddObraConcreta a una lista de DTO
	 * @param listaHisVPddObraConcreta lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddObraConcretaDTO mapeados
	 */
	List<HisVPddObraConcretaDTO> hisVPddObraConcretaEntitiesToDTO(List<HisVPddObraConcreta> listaHisVPddObraConcreta);

	/**
	 * Metodo que mapea una lista de HisVPddObraConcretaDTO a entidades de tipo HisVPddObraConcreta
	 * @param listaHisVPddObraConcretaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddObraConcreta> hisVPddObraConcretaDTOToEntities(
			List<HisVPddObraConcretaDTO> listaHisVPddObraConcretaDTO);

	/**
	 * Metodo que mapea una lista de PddObraConcretaDTO a entidades de tipo HisVPddObraConcreta
	 * @param listaPddObraConcretaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddObraConcreta> pddObraConcretaDTOToEntitiesHistory(List<PddObraConcretaDTO> listaPddObraConcretaDTO);

}
