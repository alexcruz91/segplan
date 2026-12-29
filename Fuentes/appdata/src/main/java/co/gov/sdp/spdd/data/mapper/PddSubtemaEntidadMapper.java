package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddSubtemaEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddSubtemaTransversalDTO;
import co.gov.sdp.spdd.data.model.ip.PddSubtemaEntidad;
import co.gov.sdp.spdd.data.model.ip.PddSubtemaTransversal;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddSubtemaEntidad y PddSubtemaEntidadDTO
 * @author eleal@sumset.com
 * @version 1.0 16/07/20
 */
@Mapper
public interface PddSubtemaEntidadMapper extends Serializable{

	/**
	 * Metodo que permite mapear la entidad PddSubtemaEntidad a un dto
	 * @param pddSubtemaEntidad Objeto de tipo PddSubtemaEntidad con la entidad que se desea mapear
	 * @return un objeto de tipo PddSubtemaEntidadDTO mapeado
	 */
	@Mapping(source = "idSubtemaEntidad", target = "idSubtemaEntidad")
	@Mapping(source = "idSubtema.idSubtema", target = "idSubtema")
	@Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
	PddSubtemaEntidadDTO pddSubtemaEntidadEntityToDTO(PddSubtemaEntidad pddSubtemaEntidad);

	/**
	 * Metodo que permite Mapear un PddSubtemaEntidadDTO a una entidad
	 * @param pddSubtemaEntidadDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idSubtemaEntidad", target = "idSubtemaEntidad")
	@Mapping(source = "idSubtema", target = "idSubtema.idSubtema")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
	PddSubtemaEntidad pddSubtemaEntidadDTOToEntity(PddSubtemaEntidadDTO pddSubtemaEntidadDTO);

	/**
	 * Metodo que mapea una lista de entidades PddSubtemaEntidad a una lista de DTO
	 * @param listaSubtemaEntidad lista que se desea mapear a un DTO
	 * @return una lista de objetos PddSubtemaEntidadDTO mapeados
	 */
	List<PddSubtemaEntidadDTO> pddSubtemaEntidadEntitiesToDTO(List<PddSubtemaEntidad> listaSubtemaEntidad);

	/**
	 * Metodo que mapea una lista de PddSubtemaEntidadDTO a entidades de tipo PddSubtemaEntidad
	 * @param listaSubtemaEntidadDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddSubtemaEntidad> pddSubtemaEntidadDTOToEntities(List<PddSubtemaEntidadDTO> listaSubtemaEntidadDTO);


}
