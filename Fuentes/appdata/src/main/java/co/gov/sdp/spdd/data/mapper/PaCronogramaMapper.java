package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaDTO;
import co.gov.sdp.spdd.data.model.pa.PaCronograma;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaCronograma y PaCronogramaDTO
 * @author eleal@sumset.com
 * @version 1.0 02/12/20
 */
@Mapper
public interface PaCronogramaMapper {

	/**
	 * Metodo que permite mapear la entidad PaCronograma a un dto
	 * @param paCronograma Objeto de tipo PaCronograma con la entidad que se desea mapear
	 * @return un objeto de tipo PaCronogramaDTO mapeado
	 */
	@Mapping(source = "idPaCronograma", target = "idPaCronograma" )
	@Mapping(source = "vigencia", target = "vigencia" )
	@Mapping(source = "sumPond", target = "sumPond" )
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion" )
	PaCronogramaDTO paCronogramaEntityToDto(PaCronograma paCronograma);
	
	/**
	 * Metodo que permite Mapear un PaCronogramaDTO a una entidad
	 * @param paCronogramaDto objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaCronograma", target = "idPaCronograma")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "sumPond", target = "sumPond")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	PaCronograma paCronogramaDtoToEntity(PaCronogramaDTO paCronogramaDto);
	
	/**
	 * Metodo que mapea una lista de entidades PaCronograma a una lista de DTO
	 * @param listaCronograma lista que se desea mapear a un DTO
	 * @return una lista de objetos PaCronogramaDTO mapeados
	 */
	List<PaCronogramaDTO> paCronogramaEntitiesToDto(List<PaCronograma> listaCronograma);

	/**
	 * Metodo que mapea una lista de PaCronogramaDTO a entidades de tipo PaCronograma
	 * @param listaCronogramaDto lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaCronograma> paCronogramaDtoToEntities(List<PaCronogramaDTO> listaCronogramaDto);
}
