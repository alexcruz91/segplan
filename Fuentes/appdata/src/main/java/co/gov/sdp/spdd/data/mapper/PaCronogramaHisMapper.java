package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCronogramaHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaCronogramaHis y PaCronogramaHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaCronogramaHisMapper {

	/**
	 * Metodo que permite mapear la entidad PaCronogramaHis a un dto
	 * @param paCronogramaHis Objeto de tipo PaCronogramaHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaCronogramaHisDTO mapeado
	 */
	@Mapping(source = "idPaCronograma.idPaCronograma", target = "idPaCronograma" )
	@Mapping(source = "vigencia", target = "vigencia" )
	@Mapping(source = "sumPond", target = "sumPond" )
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion" )
	@Mapping(source = "idPaCronograma.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
	@Mapping(source = "idValidacion", target = "idValidacion")
	PaCronogramaHisDTO paCronogramaHisEntityToDto(PaCronogramaHis paCronogramaHis);
	
	/**
	 * Metodo que permite Mapear un PaCronogramaHisDTO a una entidad
	 * @param paCronogramaHisDto objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaCronograma", target = "idPaCronograma.idPaCronograma")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "sumPond", target = "sumPond")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	@Mapping(source = "version", target = "idPaCronograma.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	@Mapping(source = "idValidacion", target = "idValidacion")
	PaCronogramaHis paCronogramaHisDtoToEntity(PaCronogramaHisDTO paCronogramaHisDto);
	
	/**
	 * Metodo que mapea una lista de entidades PaCronogramaHis a una lista de DTO
	 * @param listaCronograma lista que se desea mapear a un DTO
	 * @return una lista de objetos PaCronogramaHisDTO mapeados
	 */
	List<PaCronogramaHisDTO> paCronogramaHisEntitiesToDto(List<PaCronogramaHis> listaCronograma);

	/**
	 * Metodo que mapea una lista de PaCronogramaHisDTO a entidades de tipo PaCronogramaHis
	 * @param listaCronogramaDto lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaCronogramaHis> paCronogramaHisDtoToEntities(List<PaCronogramaHisDTO> listaCronogramaDto);
}
