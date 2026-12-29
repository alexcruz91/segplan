package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIDTO;
import co.gov.sdp.spdd.data.model.pa.PaAfsPOAI;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaAfsPOAI y PaAfsPOAIDTO
 * @author Nicolas Zuluaga
 * @version 1.0 24/11/20
 */
@Mapper
public interface PaAfsPOAIMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaAfsPOAI target, PaAfsPOAIDTO source) {
		if (source.getIdPlanLocal() == null)
			target.setIdPlanLocal(null);
		if (source.getIdPlanDesarrollo() == null)
			target.setIdPlanDesarrollo(null);
	}

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaAfsPOAIDTO target, PaAfsPOAI source) {
		target.setNombrePdd(source.getIdPlanDesarrollo().getIdPlanDesarrollo() + " - " + source.getIdPlanDesarrollo().getNombrePlan());
	}

	/**
	 * Metodo que permite mapear la entidad PaAfsPOAI a un dto
	 * @param paAfsPOAI Objeto de tipo PaAfsPOAI con la entidad que se desea mapear
	 * @return un objeto de tipo PaAfsPOAIDTO mapeado
	 */
	@Mapping(source = "idPaPOAI", target = "idPaPOAI")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idLsEstadoPOAI.idArgumento", target = "idLsEstadoPOAI")
	@Mapping(source = "idLsEstadoPOAI.resultado", target = "resultadoLsEstadoPOAI")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "idPlanLocal.idPlanLocal", target = "idPlanLocal")
	@Mapping(source = "idPlanDesarrollo.nombrePlan", target = "nombrePdd")
	@Mapping(source = "idPlanDesarrollo.idLsEstadoPlan.idArgumento", target = "idLsEstadoPlanDesarrollo")
	@Mapping(source = "idPlanLocal.nombrePlan", target = "nombrePdl")
	@Mapping(source = "idPlanLocal.codigoEntidad.codigoEntidad", target = "entidadPdl")
	PaAfsPOAIDTO paAfsPOAIEntityToDTO(PaAfsPOAI paAfsPOAI);

	/**
	 * Metodo que permite Mapear un PaAfsPOAIDTO a una entidad
	 * @param paAfsPOAIDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaPOAI", target = "idPaPOAI")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idLsEstadoPOAI", target = "idLsEstadoPOAI.idArgumento")
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
	@Mapping(source = "idPlanLocal", target = "idPlanLocal.idPlanLocal")
	PaAfsPOAI paAfsPOAIDTOToEntity(PaAfsPOAIDTO paAfsPOAIDTO);

	/**
	 * Metodo que mapea una lista de entidades PaAfsPOAI a una lista de DTO
	 * @param listaPaAfsPOAI lista que se desea mapear a un DTO
	 * @return una lista de objetos PaAfsPOAIDTO mapeados
	 */
	List<PaAfsPOAIDTO> paAfsPOAIEntitiesToDTO(List<PaAfsPOAI> listaPaAfsPOAI);

	/**
	 * Metodo que mapea una lista de PaAfsPOAIDTO a entidades de tipo PaAfsPOAI
	 * @param listaPaAfsPOAIDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaAfsPOAI> paAfsPOAIDTOToEntities(List<PaAfsPOAIDTO> listaPaAfsPOAIDTO);

}
