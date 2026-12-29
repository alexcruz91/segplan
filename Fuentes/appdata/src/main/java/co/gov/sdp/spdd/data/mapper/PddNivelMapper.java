package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.PddNivelDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.ip.PddNivel;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddNivel y PddNivelDTO
 * @author Jose Alvaro
 * @version 1.0 05/03/20
 */
@Mapper(uses = {PddMapper.class})
public interface PddNivelMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
	 * la variable estado.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void BeforeMapping(@MappingTarget PddNivelDTO target, PddNivel source) {
		if(source.getDescripcion().equalsIgnoreCase(NHSPDDConstantes.DESCRIPCION_NA))
		{
			target.setDescripcion("");
		}
	}

	/**
	 * Metodo que permite mapear la entidad PddNivel a un dto
	 * @param pddNivel Objeto de tipo PddNivel con la entidad que se desea mapear
	 * @return un objeto de tipo PddNivelDTO mapeado
	 */
	@Mapping(source = "idPddNivel", target = "idPddNivel")
	@Mapping(source = "codNivel", target = "codNivel")
	@Mapping(source = "sumPond", target = "sumPond")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "idPlanDesarrollo.nombrePlan", target = "nombrePlan")
	
	PddNivelDTO pddNivelEntityToDTO(PddNivel pddNivel);
	
	/**
	 * Metodo que permite Mapear un PddNivelDTO a una entidad
	 * @param pddNivelDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPddNivel", target = "idPddNivel")
	@Mapping(source = "codNivel", target = "codNivel")
	@Mapping(source = "sumPond", target = "sumPond")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "obligatorioPdl", target = "obligatorioPdl")
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
	PddNivel pddNivelDTOToEntity(PddNivelDTO pddNivelDTO);

	/**
	 * Metodo que mapea una lista de entidades PddNivel a una lista de DTO
	 * @param pddNivel lista que se desea mapear a un DTO
	 * @return una lista de objetos PddNivelDTO mapeados
	 */
	List<PddNivelDTO> pddNivelEntitiesToDTO(List<PddNivel> pddNivel);

	/**
	 * Metodo que mapea una lista de PddNivelDTO a entidades de tipo PddNivel
	 * @param pddNivelDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddNivel> pddNivelDTOToEntities(List<PddNivelDTO> pddNivelDTO);

}
