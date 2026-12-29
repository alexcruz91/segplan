package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaSegDTO;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaSeg;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaCronogramaSeg y PaCronogramaSegDTO
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Mapper
public interface PaCronogramaSegMapper {

	/**
	 * Metodo que permite mapear la entidad PaCronogramaSeg a un dto
	 * @param paCronogramaSeg Objeto de tipo PaCronogramaSeg con la entidad que se desea mapear
	 * @return un objeto de tipo PaCronogramaSegDTO mapeado
	 */
	@Mapping(source = "idPaCronograma.idPaCronograma", target = "idPaCronograma" )
	@Mapping(source = "vigencia", target = "vigencia" )
	@Mapping(source = "sumPond", target = "sumPond" )
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion" )
	PaCronogramaSegDTO paCronogramaSegEntityToDto(PaCronogramaSeg paCronogramaSeg);
	
	/**
	 * Metodo que permite Mapear un PaCronogramaSegDTO a una entidad
	 * @param paCronogramaSegDto objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaCronograma", target = "idPaCronograma.idPaCronograma")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "sumPond", target = "sumPond")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	PaCronogramaSeg paCronogramaSegDtoToEntity(PaCronogramaSegDTO paCronogramaSegDto);
	
	/**
	 * Metodo que mapea una lista de entidades PaCronogramaSeg a una lista de DTO
	 * @param listaCronograma lista que se desea mapear a un DTO
	 * @return una lista de objetos PaCronogramaSegDTO mapeados
	 */
	List<PaCronogramaSegDTO> paCronogramaSegEntitiesToDto(List<PaCronogramaSeg> listaCronograma);
	/**
	 * Metodo que mapea una lista de PaCronogramaSegDTO a entidades de tipo PaCronogramaSeg
	 * @param listaCronogramaDto lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaCronogramaSeg> paCronogramaSegDtoToEntities(List<PaCronogramaSegDTO> listaCronogramaDto);
}
