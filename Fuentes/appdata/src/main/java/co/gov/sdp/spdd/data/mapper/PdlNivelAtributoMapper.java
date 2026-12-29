package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelAtributoDTO;
import co.gov.sdp.spdd.data.model.ip.PddNivelAtributo;
import co.gov.sdp.spdd.data.model.ip.PdlNivelAtributo;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PdlNivelAtributo y PdlNivelAtributoDTO
 * @author Bryan Munoz
 * @version 1.0 04/05/20
 */
@Mapper
public interface PdlNivelAtributoMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PdlNivelAtributo target, PdlNivelAtributoDTO source)
	{
		if (source.getIdAtributoPadre() == null)
			target.setIdAtributoPadre(null);
		if (source.getIdLsGeneroGerente() == null)
			target.setIdLsGeneroGerente(null);
		if (source.getIdPdlNivel() == null)
			target.setIdPdlNivel(null);
	}

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PdlNivelAtributoDTO  target,PdlNivelAtributo source)
	{
		if(source.getPonderacion()!= null) {
				target.setPondracionStringFiltro(source.getPonderacion().toString().replace('.', ','));
		}
	}

	/**
	 * Metodo que permite mapear la entidad PdlNivelAtributo a un dto
	 * @param pdlNivelAtributo Objeto de tipo PdlNivelAtributo con la entidad que se desea mapear
	 * @return un objeto de tipo PdlNivelAtributoDTO mapeado
	 */
	@Mapping(source = "idAtributo", target = "idAtributo")
	@Mapping(source = "numero", target = "numero")
	@Mapping(source = "denominacion", target = "denominacion")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "nombreGerente", target = "nombreGerente")
	@Mapping(source = "correoGerente", target = "correoGerente")
	@Mapping(source = "proyectoEstrategico", target = "proyectoEstrategico")
	@Mapping(source = "sumPond", target = "sumPond")
	@Mapping(source = "idLsGeneroGerente.idArgumento", target = "idLsGeneroGerente")
	@Mapping(source = "idLsGeneroGerente.resultado", target = "stringIdLsGeneroGerente")
	@Mapping(source = "idPdlNivel.idPdlNivel", target = "idPdlNivel")
	@Mapping(source = "idPdlNivel.descripcion", target = "stringIdPdlNivel")
	@Mapping(source = "idPdlNivel.codNivel", target = "codigoPdlNivel")
	@Mapping(source = "idAtributoPadre.idAtributo", target = "idAtributoPadre")
	@Mapping(source = "idAtributoPadre.denominacion", target = "stringIdAtributoPadre")
	@Mapping(source = "idAtributoPadre.numero", target = "numeroAtributoPadre")
	@Mapping(source = "idPdlNivel.idPlanLocal.idPlanLocal", target = "idPlanLocal")
	@Mapping(source = "idPdlNivel.idPlanLocal.idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	PdlNivelAtributoDTO pdlNivelAtributoEntityToDTO(PdlNivelAtributo pdlNivelAtributo);

	/**
	 * Metodo que permite Mapear un PdlNivelAtributoDTO a una entidad
	 * @param pdlNivelAtributoDTO objeto DTO que se desea Mapear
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
	@Mapping(source = "idPdlNivel", target = "idPdlNivel.idPdlNivel")
	@Mapping(source = "idAtributoPadre", target = "idAtributoPadre.idAtributo")
	PdlNivelAtributo pdlNivelAtributoDTOToEntity(PdlNivelAtributoDTO pdlNivelAtributoDTO);

	/**
	 * Metodo que mapea una lista de entidades PdlNivelAtributo a una lista de DTO
	 * @param nivelesAtributo lista que se desea mapear a un DTO
	 * @return una lista de objetos PdlNivelAtributoDTO mapeados
	 */
	List<PdlNivelAtributoDTO> nivelAtributoEntitiesToDTO(List<PdlNivelAtributo> nivelesAtributo);

	/**
	 * Metodo que mapea una lista de PdlNivelAtributoDTO a entidades de tipo PdlNivelAtributo
	 * @param nivelesAtributoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PdlNivelAtributo> nivelAtributoDTOToEntities(List<PdlNivelAtributoDTO> nivelesAtributoDTO);

}
