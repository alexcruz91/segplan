package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPreguntaViaDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPreguntaVia;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvPregunta y BpProyInvPreguntaDTO
 * @author Nicolas Zuluaga
 * @version 1.0 03/08/20
 */
@Mapper
public interface BpProyInvPreguntaViaMapper {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget BpProyInvPreguntaVia target, BpProyInvPreguntaViaDTO source) {
//		if (source.getIdPreguntaViab() == null)
//			target.setIdPreguntaViab(null);

		if (source.getIdPregDirig() == null)
			target.setIdPregDirig(null);

		if (source.getIdProyInversion() == null)
			target.setIdProyInversion(null);
	}

	/**
	 * Metodo que permite mapear la entidad BpProyInvPreguntaVia a un dto
	 * @param bpProyInvPreguntaVia Objeto de tipo BpProyInvPreguntaVia con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvPreguntaViaDTO mapeado
	 */
	@Mapping(source = "idPreguntaEstado", target = "idPreguntaEstado")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idPregDirig.idPregDirig", target = "idPregDirig")
	@Mapping(source = "idPregDirig.idPreguntaViab.idPreguntaViab", target = "idPreguntaViab")
	@Mapping(source = "idPregDirig.idPreguntaViab.pregunta", target = "pregunta")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	BpProyInvPreguntaViaDTO bpProyInvPreguntaViaEntityToDTO(BpProyInvPreguntaVia bpProyInvPreguntaVia);

	/**
	 * Metodo que permite Mapear un BpProyInvPreguntaViaDTO a una entidad
	 * @param bpProyInvPreguntaViaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPreguntaEstado", target = "idPreguntaEstado")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idPregDirig", target = "idPregDirig.idPregDirig")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	BpProyInvPreguntaVia bpProyInvPreguntaViaDTOToEntity(BpProyInvPreguntaViaDTO bpProyInvPreguntaViaDTO);

	/**
	 * Metodo que mapea una lista de entidades BpProyInvPreguntaVia a una lista de DTO
	 * @param listaBpProyInvPreguntaVia lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvPreguntaViaDTO mapeados
	 */
	List<BpProyInvPreguntaViaDTO> bpProyInvPreguntaViaEntitiesToDTO(
			List<BpProyInvPreguntaVia> listaBpProyInvPreguntaVia);

	/**
	 * Metodo que mapea una lista de BpProyInvPreguntaViaDTO a entidades de tipo BpProyInvPreguntaVia
	 * @param listaBpProyInvPreguntaViaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<BpProyInvPreguntaVia> bpProyInvPreguntaViaDTOToEntities(
			List<BpProyInvPreguntaViaDTO> listaBpProyInvPreguntaViaDTO);

}
