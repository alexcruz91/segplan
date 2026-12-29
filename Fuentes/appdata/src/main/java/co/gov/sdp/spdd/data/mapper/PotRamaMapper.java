package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PotRamaDTO;
import co.gov.sdp.spdd.data.model.ip.PotRama;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PotRama y PotRamaDTO
 * @author Bryan Munoz
 * @version 1.0 05/05/20
 */
@Mapper
public interface PotRamaMapper {

	/**
	 * Metodo que permite mapear la entidad PotRama a un dto
	 * @param potRama Objeto de tipo PotRama con la entidad que se desea mapear
	 * @return un objeto de tipo PotRamaDTO mapeado
	 */
	@Mapping(source = "idRamaPot",target = "idPotRama")
	@Mapping(source = "numeroRama",target = "numeroRama")
	@Mapping(source = "cerrada",target = "cerrada")
	@Mapping(source = "idPot.idPot",target = "idPot")
	@Mapping(source = "nombre",target = "nombre")
	PotRamaDTO potRamaEntityToDTO(PotRama potRama);
	
	/**
	 * Metodo que permite Mapear un PotRamaDTO a una entidad
	 * @param potRamaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPotRama",target = "idRamaPot")
	@Mapping(source = "numeroRama",target = "numeroRama")
	@Mapping(source = "cerrada",target = "cerrada")
	@Mapping(source = "idPot",target = "idPot.idPot")
	@Mapping(source = "nombre",target = "nombre")
	PotRama potRamaDTOToEntity(PotRamaDTO potRamaDTO);
	
	/**
	 * Metodo que mapea una lista de entidades PotRama a una lista de DTO
	 * @param listaPotRama lista que se desea mapear a un DTO
	 * @return una lista de objetos PotRamaDTO mapeados
	 */
	List<PotRamaDTO> potRamaEntitiesToDTO(List<PotRama> listaPotRama);

	/**
	 * Metodo que mapea una lista de PotRamaDTO a entidades de tipo PotRama
	 * @param listaPotRamaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PotRama> potRamaDTOToEntities(List<PotRamaDTO> listaPotRamaDTO);
	
}
