package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCondicionDTO;
import co.gov.sdp.spdd.data.model.bp.BpIniciativaCondicion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpIniciativaCondicion y BpIniciativaCondicionDTO
 * @author Bryan Munoz
 * @version 1.0 14/05/20
 */
@Mapper
public interface BpIniciativaCondicionMapper {

	/**
	 * Metodo que mapea una entidad a un dto
	 * @param bpIniciativaCondicion Objeto de tipo BpIniciativaCondicion con la entidad que se desea mapear a dto
	 * @return dto mapeado a partir de la entidad
	 */
	@Mapping(source = "idCondicion", target = "idCondicion")
	@Mapping(source = "idLsCondicion.idArgumento", target = "idLsCondicion")
	@Mapping(source = "idIniciativa.idIniciativa", target = "idIniciativa")
	@Mapping(source = "idLsCondicion.resultado", target = "nombreCondicion")
	BpIniciativaCondicionDTO iniciativaCondicionEntityToDTO(BpIniciativaCondicion bpIniciativaCondicion);

	/**
	 * Metodo que mapea un dto a una entidad
	 * @param bpIniciativaCondicionDTO dto que se desea mapear a entidad
	 * @return la entidad mapeada a partir del dto
	 */
	@Mapping(source = "idCondicion", target = "idCondicion")
	@Mapping(source = "idLsCondicion", target = "idLsCondicion.idArgumento")
	@Mapping(source = "idIniciativa", target = "idIniciativa.idIniciativa")
	BpIniciativaCondicion iniciativaCondicionDTOToEntity(BpIniciativaCondicionDTO bpIniciativaCondicionDTO);

	/**
	 * Metodo que mapea una lista de entidades a una lista de DTO
	 * @param listaCondicion lista entidades que se desea mapear a DTO
	 * @return una lista de DTO correspondiente.
	 */
	List<BpIniciativaCondicionDTO> iniciativaCondicionEntitiesToDTO(List<BpIniciativaCondicion> listaCondicion);

	/**
	 * Metodo que mapea una lista de DTO a una lista de entidades
	 * @param listaCondicionDTO lista dto que se desea mapear a entidad
	 * @return una lista de entidades correspondiente.
	 */
	List<BpIniciativaCondicion> iniciativaCondicionDTOToEntities(List<BpIniciativaCondicionDTO> listaCondicionDTO);
}
