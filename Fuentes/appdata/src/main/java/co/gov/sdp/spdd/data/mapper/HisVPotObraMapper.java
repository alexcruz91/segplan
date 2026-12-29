package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.PotObraDTO;
import co.gov.sdp.nhspdd.common.dto.ip.HisVPotObraDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPotObra;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPotObra y HisVPotObraDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPotObraMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPotObra a un dto
	 * @param hisVPotObra Objeto de tipo HisVPotObra con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPotObraDTO mapeado
	 */
	@Mapping(source = "idObra", target = "idObra")
	@Mapping(source = "codigoPotObra", target = "codigoPotObra")
	@Mapping(source = "obraProy", target = "obraProy")
	@Mapping(source = "idLsPlazo", target = "idLsPlazo")
	@Mapping(source = "idNivelPot", target = "idNivelPot")
	HisVPotObraDTO hisVPotObraEntityToDTO(HisVPotObra hisVPotObra);

	/**
	 * Metodo que permite Mapear un HisVPotObraDTO a una entidad
	 * @param hisVPotObraDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idObra", target = "idObra")
	@Mapping(source = "codigoPotObra", target = "codigoPotObra")
	@Mapping(source = "obraProy", target = "obraProy")
	@Mapping(source = "idLsPlazo", target = "idLsPlazo")
	@Mapping(source = "idNivelPot", target = "idNivelPot")
	HisVPotObra hisVPotObraDTOToEntity(HisVPotObraDTO hisVPotObraDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPotObra a una lista de DTO
	 * @param listaHisVPotObra lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPotObraDTO mapeados
	 */
	List<HisVPotObraDTO> hisVPotObraEntitiesToDTO(List<HisVPotObra> listaHisVPotObra);

	/**
	 * Metodo que mapea una lista de HisVPotObraDTO a entidades de tipo HisVPotObra
	 * @param listaHisVPotObraDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPotObra> hisVPotObraDTOToEntities(List<HisVPotObraDTO> listaHisVPotObraDTO);

	/**
	 * Metodo que permite Mapear un PotObraDTO a una entidad
	 * @param potObraDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idObraProyPot", target = "idObra")
	@Mapping(source = "codigoPotObra", target = "codigoPotObra")
	@Mapping(source = "obra", target = "obraProy")
	@Mapping(source = "idLsPlazo", target = "idLsPlazo")
	@Mapping(source = "idNivelPot", target = "idNivelPot")
	HisVPotObra hisVPotObraDTOToEntityHistory(PotObraDTO potObraDTO);

	/**
	 * Metodo que mapea una lista de HisVPotObraDTO a entidades de tipo HisVPotObra
	 * @param listahisVPotObraDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPotObra> hisVPotObraDTOToEntitiesHistory(List<HisVPotObraDTO> listahisVPotObraDTO);

}
