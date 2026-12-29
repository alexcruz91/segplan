package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotObraEntidadDTO;
import co.gov.sdp.spdd.data.model.ip.Pot;
import co.gov.sdp.spdd.data.model.ip.PotObraEntidad;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PotObraEntidad y PotObraEntidadDTO
 * @author Bryan Munoz
 * @version 1.0 04/05/20
 */
@Mapper
public interface PotObraEntidadMapper {

	/**
	 * Metodo que permite mapear la entidad PotObraEntidad a un dto
	 * @param potObraEntidad Objeto de tipo PotObraEntidad con la entidad que se desea mapear
	 * @return un objeto de tipo PotObraEntidadDTO mapeado
	 */
	@Mapping(source = "idObraEntidad",target = "idObraEntidad")
	@Mapping(source = "codigoEntidad.codigoEntidad",target = "codigoEntidad")
	@Mapping(source = "idObraProyPot.idObraProyPot",target = "idObraProyPot")
	@Mapping(source = "idObraProyPot.obra",target = "stringObraProyPot")
	PotObraEntidadDTO potObraEntidadEntityToDTO(PotObraEntidad potObraEntidad);
	
	/**
	 * Metodo que permite Mapear un PotObraEntidadDTO a una entidad
	 * @param potObraEntidadDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idObraEntidad",target = "idObraEntidad")
	@Mapping(source = "codigoEntidad",target = "codigoEntidad.codigoEntidad")
	@Mapping(source = "idObraProyPot",target = "idObraProyPot.idObraProyPot")
	PotObraEntidad potObraEntidadDTOToEntity(PotObraEntidadDTO potObraEntidadDTO);
	
	/**
	 * Metodo que mapea una lista de entidades PotObraEntidad a una lista de DTO
	 * @param listaPotObraEntidad lista que se desea mapear a un DTO
	 * @return una lista de objetos PotObraEntidadDTO mapeados
	 */
	List<PotObraEntidadDTO> potObraEntidadEntitiesToDTO(List<PotObraEntidad> listaPotObraEntidad);

	/**
	 * Metodo que mapea una lista de PotObraEntidadDTO a entidades de tipo PotObraEntidad
	 * @param listaPotObraEntidadDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PotObraEntidad> potObraEntidadDTOToEntities(List<PotObraEntidadDTO> listaPotObraEntidadDTO);
}
