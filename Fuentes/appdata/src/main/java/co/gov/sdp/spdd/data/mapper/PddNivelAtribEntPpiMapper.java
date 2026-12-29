package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddNivelAtribEntPpiDTO;
import co.gov.sdp.spdd.data.model.ip.PddNivelAtribEntPpi;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddNivelAtribEntPpi y PddNivelAtribEntPpiDTO
 * @author Nicolas Zuluaga
 * @version 1.0 11/08/20
 */
@Mapper
public interface PddNivelAtribEntPpiMapper extends Serializable{
	
	/**
	 * Metodo que permite mapear la entidad PddNivelAtribEntPpi a un dto
	 * @param pddNivelAtribEntPpi Objeto de tipo PddNivelAtribEntPpi con la entidad que se desea mapear
	 * @return un objeto de tipo PddNivelAtribEntPpiDTO mapeado
	 */
	@Mapping(source = "idNivelEntPpi", target = "idNivelEntPpi")
	@Mapping(source = "idAtributo.idAtributo", target = "idAtributo")
	@Mapping(source = "idAtributo.denominacion", target = "stringAtributo")
	@Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "monto", target = "monto")
	PddNivelAtribEntPpiDTO pddNivelAtribEntPpiEntityToDTO(PddNivelAtribEntPpi pddNivelAtribEntPpi);
	
	/**
	 * Metodo que permite Mapear un PddNivelAtribEntPpiDTO a una entidad
	 * @param pddNivelAtribEntPpiDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idNivelEntPpi", target = "idNivelEntPpi")
	@Mapping(source = "idAtributo", target = "idAtributo.idAtributo")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "monto", target = "monto")
	PddNivelAtribEntPpi pddNivelAtribEntPpiDTOToEntity(PddNivelAtribEntPpiDTO pddNivelAtribEntPpiDTO);

	/**
	 * Metodo que mapea una lista de entidades PddNivelAtribEntPpi a una lista de DTO
	 * @param listaPddNivelAtribEntPpi lista que se desea mapear a un DTO
	 * @return una lista de objetos PddNivelAtribEntPpiDTO mapeados
	 */
	List<PddNivelAtribEntPpiDTO> pddNivelAtribEntPpiEntitiesToDTO(List<PddNivelAtribEntPpi> listaPddNivelAtribEntPpi);

	/**
	 * Metodo que mapea una lista de PddNivelAtribEntPpiDTO a entidades de tipo PddNivelAtribEntPpi
	 * @param listaPddNivelAtribEntPpiDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddNivelAtribEntPpi> pddNivelAtribEntPpiDTOToEntities(List<PddNivelAtribEntPpiDTO> listaPddNivelAtribEntPpiDTO);
}
