package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.spdd.data.model.ip.PddNivelAtributo;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddNivelAtributo y PddNivelAtributoDTO
 * @author Raul Londono
 * @version 1.0 14/01/20
 */
@Mapper
public interface PddNivelAtributoMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PddNivelAtributo target,PddNivelAtributoDTO source)
	{
		if (source.getIdAtributoPadre() == null)
			target.setIdAtributoPadre(null);
		if (source.getIdLsGeneroGerente() == null)
			target.setIdLsGeneroGerente(null);
		if (source.getIdPddNivel() == null)
			target.setIdPddNivel(null);
		
	}

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PddNivelAtributoDTO  target,PddNivelAtributo source)
	{
		if(source.getPonderacion()!= null) {
				target.setPondracionStringFiltro(source.getPonderacion().toString().replace('.', ','));
		}
	}

	/**
	 * Metodo que permite mapear la entidad PddNivelAtributo a un dto
	 * @param pddNivelAtributo Objeto de tipo PddNivelAtributo con la entidad que se desea mapear
	 * @return un objeto de tipo PddNivelAtributoDTO mapeado
	 */
	@Mapping(source = "idAtributo", target = "idAtributo")
	@Mapping(source = "numero", target = "numero")
	@Mapping(source = "denominacion", target = "denominacion")
	@Mapping(source = "ponderacion", target = "ponderacion")
	//@Mapping(source = "ponderacion", target = "pondracionStringFiltro")
	@Mapping(source = "nombreGerente", target = "nombreGerente")
	@Mapping(source = "correoGerente", target = "correoGerente")
	@Mapping(source = "proyectoEstrategico", target = "proyectoEstrategico")
	@Mapping(source = "sumPond", target = "sumPond")
	@Mapping(source = "idLsGeneroGerente.idArgumento", target = "idLsGeneroGerente")
	@Mapping(source = "idLsGeneroGerente.resultado", target = "stringIdLsGeneroGerente")
	@Mapping(source = "idPddNivel.idPddNivel", target = "idPddNivel")
	@Mapping(source = "idPddNivel.descripcion", target = "stringIdPddNivel")
	@Mapping(source = "idPddNivel.codNivel", target = "codigoPddNivel")
	@Mapping(source = "idAtributoPadre.idAtributo", target = "idAtributoPadre")
	@Mapping(source = "idAtributoPadre.denominacion", target = "stringIdAtributoPadre")
	@Mapping(source = "idAtributoPadre.numero", target = "numeroAtributoPadre")
	@Mapping(source = "idPddNivel.idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	PddNivelAtributoDTO pddNivelAtributoEntityToDTO(PddNivelAtributo pddNivelAtributo);

	/**
	 * Metodo que permite Mapear un PddNivelAtributoDTO a una entidad
	 * @param pddNivelAtributoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idAtributo", target = "idAtributo")
	@Mapping(source = "numero", target = "numero")
	@Mapping(source = "denominacion", target = "denominacion")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "nombreGerente", target = "nombreGerente")
	@Mapping(source = "correoGerente", target = "correoGerente")
	@Mapping(source = "proyectoEstrategico", target = "proyectoEstrategico")
	@Mapping(source = "sumPond", target = "sumPond")
	@Mapping(source = "idLsGeneroGerente", target = "idLsGeneroGerente.idArgumento")
	@Mapping(source = "idPddNivel", target = "idPddNivel.idPddNivel")
	@Mapping(source = "idAtributoPadre", target = "idAtributoPadre.idAtributo")
	PddNivelAtributo pddNivelAtributoDTOToEntity(PddNivelAtributoDTO pddNivelAtributoDTO);

	/**
	 * Metodo que mapea una lista de entidades PddNivelAtributo a una lista de DTO
	 * @param nivelesAtributo lista que se desea mapear a un DTO
	 * @return una lista de objetos PddNivelAtributoDTO mapeados
	 */
	List<PddNivelAtributoDTO> nivelAtributoEntitiesToDTO(List<PddNivelAtributo> nivelesAtributo);

	/**
	 * Metodo que mapea una lista de PddNivelAtributoDTO a entidades de tipo PddNivelAtributo
	 * @param nivelesAtributoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddNivelAtributo> nivelAtributoDTOToEntities(List<PddNivelAtributoDTO> nivelesAtributoDTO);

}
