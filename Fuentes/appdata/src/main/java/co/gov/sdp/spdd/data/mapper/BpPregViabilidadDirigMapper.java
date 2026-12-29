package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpPregViabilidadDirigDTO;
import co.gov.sdp.spdd.data.model.bp.BpPregViabilidadDirig;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpPregViabilidadDirig y BpPregViabilidadDirigDTO
 * @author Nicolas Zuluaga
 * @version 1.0 17/04/20
 */
@Mapper
public interface BpPregViabilidadDirigMapper {

	/**
	 * Metodo que mapea una entidad a un dto
	 * @param bpPregViabilidadDirig Objeto de tipo BpPregViabilidadDirig con la entidad que se desea mapear a dto
	 * @return dto mapeado a partir de la entidad
	 */
	@Mapping(source = "idPregDirig",target ="idPregDirig")
	@Mapping(source = "idLsDirigido.idArgumento",target ="idLsDirigido")
	@Mapping(source = "idLsDirigido.resultado",target ="stringLsDirigido")
	@Mapping(source = "idPreguntaViab.idPreguntaViab",target ="idPreguntaViab")
	@Mapping(source = "idPreguntaViab.pregunta",target ="stringPreguntaViab")
	BpPregViabilidadDirigDTO bpPregViabilidadDirigEntityToDTO(BpPregViabilidadDirig  bpPregViabilidadDirig);

	/**
	 * Metodo que mapea un dto a una entidad
	 * @param bpPregViabilidadDirigDTO dto que se desea mapear a entidad
	 * @return la entidad mapeada a partir del dto
	 */
	@Mapping(source = "idPregDirig",target ="idPregDirig")
	@Mapping(source = "idLsDirigido",target ="idLsDirigido.idArgumento")
	@Mapping(source = "idPreguntaViab",target ="idPreguntaViab.idPreguntaViab")
	BpPregViabilidadDirig bpPregViabilidadDirigDTOToEntity(BpPregViabilidadDirigDTO bpPregViabilidadDirigDTO);

	/**
	 * Metodo que mapea una lista de entidades a una lista de DTO
	 * @param lista lista entidades que se desea mapear a DTO
	 * @return una lista de DTO correspondiente.
	 */
	List<BpPregViabilidadDirigDTO> bpPregViabilidadDirigEntitiesToDTO(List<BpPregViabilidadDirig> lista);

	/**
	 * Metodo que mapea una lista de DTO a una lista de entidades
	 * @param lista lista dto que se desea mapear a entidad
	 * @return una lista de entidades correspondiente.
	 */
	List<BpPregViabilidadDirig> bpPregViabilidadDirigDTOToEntities(List<BpPregViabilidadDirigDTO> lista);

}
