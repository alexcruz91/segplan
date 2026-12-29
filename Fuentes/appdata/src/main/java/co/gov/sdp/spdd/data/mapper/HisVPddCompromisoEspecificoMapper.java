package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddCompromisoEspecificoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoEspecificoDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddCompromisoEspecifico;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddCompromisoEspecifico y HisVPddCompromisoEspecificoDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddCompromisoEspecificoMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddCompromisoEspecifico a un dto
	 * @param hisVPddCompromisoEspecifico Objeto de tipo HisVPddCompromisoEspecifico con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddCompromisoEspecificoDTO mapeado
	 */
	@Mapping(source = "idEspecifico", target = "idEspecifico")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idCompromiso.idCompromiso", target = "idCompromiso")
	HisVPddCompromisoEspecificoDTO hisVPddCompromisoEspecificoEntityToDTO(
			HisVPddCompromisoEspecifico hisVPddCompromisoEspecifico);

	/**
	 * Metodo que permite Mapear un HisVPddCompromisoEspecificoDTO a una entidad
	 * @param hisVPddCompromisoEspecificoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idEspecifico", target = "idEspecifico")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idCompromiso", target = "idCompromiso.idCompromiso")
	HisVPddCompromisoEspecifico hisVPddCompromisoEspecificoDTOToEntity(
			HisVPddCompromisoEspecificoDTO hisVPddCompromisoEspecificoDTO);

	/**
	 * Metodo que permite Mapear un PddCompromisoEspecificoDTO a una entidad
	 * @param pddCompromisoEspecificoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idEspecifico", target = "idEspecifico")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idCompromiso", target = "idCompromiso.idCompromiso")
	HisVPddCompromisoEspecifico pddCompromisoEspecificoDTOToEntityHistory(
			PddCompromisoEspecificoDTO pddCompromisoEspecificoDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddCompromisoEspecifico a una lista de DTO
	 * @param listaHisVPddCompromisoEspecifico lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddCompromisoEspecificoDTO mapeados
	 */
	List<HisVPddCompromisoEspecificoDTO> hisVPddCompromisoEspecificoEntitiesToDTO(
			List<HisVPddCompromisoEspecifico> listaHisVPddCompromisoEspecifico);

	/**
	 * Metodo que mapea una lista de HisVPddCompromisoEspecificoDTO a entidades de tipo HisVPddCompromisoEspecifico
	 * @param listaHisVPddCompromisoEspecificoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddCompromisoEspecifico> hisVPddCompromisoEspecificoDTOToEntities(
			List<HisVPddCompromisoEspecificoDTO> listaHisVPddCompromisoEspecificoDTO);

	/**
	 * Metodo que mapea una lista de PddCompromisoEspecificoDTO a entidades de tipo HisVPddCompromisoEspecifico
	 * @param listaPddCompromisoEspecificoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddCompromisoEspecifico> pddCompromisoEspecificoDTOToEntitiesHistory(
			List<PddCompromisoEspecificoDTO> listaPddCompromisoEspecificoDTO);

}
