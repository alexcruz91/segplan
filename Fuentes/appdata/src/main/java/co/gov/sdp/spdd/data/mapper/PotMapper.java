package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;

import java.util.List;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotDTO;

import co.gov.sdp.spdd.data.model.ip.Pot;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre Pot y PotDTO
 * @author Bryan Munoz
 * @version 1.0 24/04/20
 */
@Mapper
public interface PotMapper  {

	/**
	 * Metodo que permite mapear la entidad Pot a un dto
	 * @param pot Objeto de tipo Pot con la entidad que se desea mapear
	 * @return un objeto de tipo PotDTO mapeado
	 */
	@Mapping(source = "idPot",target = "idPot")
	@Mapping(source = "codigoPot",target = "codigoPot")
	@Mapping(source = "actoAdministrativo",target = "actoAdministrativo")
	@Mapping(source = "yearInicio",target = "yearInicio")
	@Mapping(source = "yearFin",target = "yearFin")
	@Mapping(source = "idLsAdoptado.idArgumento",target = "idLsAdoptado")
	@Mapping(source = "fecha",target = "fecha",dateFormat = "yyyy-MM-dd")
	@Mapping(source = "url",target = "url")

	@Mapping(source = "idLsAdoptado.resultado",target = "nombreAdoptado")
	PotDTO potEntityToDTO(Pot pot);
	
	/**
	 * Metodo que permite Mapear un PotDTO a una entidad
	 * @param potDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPot",target = "idPot")
	@Mapping(source = "codigoPot",target = "codigoPot")
	@Mapping(source = "actoAdministrativo",target = "actoAdministrativo")
	@Mapping(source = "yearInicio",target = "yearInicio")
	@Mapping(source = "yearFin",target = "yearFin")
	@Mapping(source = "idLsAdoptado",target = "idLsAdoptado.idArgumento")
	@Mapping(source = "fecha",target = "fecha", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "url",target = "url")

	Pot potDTOToEntity(PotDTO potDTO);
	
	/**
	 * Metodo que mapea una lista de entidades Pot a una lista de DTO
	 * @param listaPot lista que se desea mapear a un DTO
	 * @return una lista de objetos PotDTO mapeados
	 */
	List<PotDTO> potEntitiesToDTO(List<Pot> listaPot);

	/**
	 * Metodo que mapea una lista de PotDTO a entidades de tipo Pot
	 * @param listaPotDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<Pot> potDTOToEntities(List<PotDTO> listaPotDTO);

}
