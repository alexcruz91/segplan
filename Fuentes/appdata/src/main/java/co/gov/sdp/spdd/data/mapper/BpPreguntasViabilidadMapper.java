package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpPreguntasViabilidadDTO;
import co.gov.sdp.spdd.data.model.bp.BpPreguntasViabilidad;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpPreguntasViabilidad y BpPreguntasViabilidadDTO
 * @author Nicolas Zuluaga
 * @version 1.0 17/04/20
 */
@Mapper
public interface BpPreguntasViabilidadMapper {

	/**
	 * Metodo que mapea una entidad a un dto
	 * @param bpPreguntasViabilidad Objeto de tipo BpPreguntasViabilidad con la entidad que se desea mapear a dto
	 * @return dto mapeado a partir de la entidad
	 */
	@Mapping(source = "idPreguntaViab",target ="idPreguntaViab")
	@Mapping(source = "pregunta",target = "pregunta")
	@Mapping(source = "estado",target = "estado")
	BpPreguntasViabilidadDTO bpPreguntasViabilidadEntityToDTO(BpPreguntasViabilidad  bpPreguntasViabilidad);

	/**
	 * Metodo que mapea un dto a una entidad
	 * @param bpPreguntasViabilidadDTO dto que se desea mapear a entidad
	 * @return la entidad mapeada a partir del dto
	 */
	@Mapping(source = "idPreguntaViab",target ="idPreguntaViab")
	@Mapping(source = "pregunta",target = "pregunta")
	@Mapping(source = "estado",target = "estado")
	BpPreguntasViabilidad bpPreguntasViabilidadDTOToEntity(BpPreguntasViabilidadDTO bpPreguntasViabilidadDTO);

	/**
	 * Metodo que mapea una lista de entidades a una lista de DTO
	 * @param lista lista entidades que se desea mapear a DTO
	 * @return una lista de DTO correspondiente.
	 */
	List<BpPreguntasViabilidadDTO> bpPreguntasViabilidadEntitiesToDTO(List<BpPreguntasViabilidad> lista);

	/**
	 * Metodo que mapea una lista de DTO a una lista de entidades
	 * @param lista lista dto que se desea mapear a entidad
	 * @return una lista de entidades correspondiente.
	 */
	List<BpPreguntasViabilidad> bpPreguntasViabilidadDTOToEntities(List<BpPreguntasViabilidadDTO> lista);
}
