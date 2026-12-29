package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaDTO;
import co.gov.sdp.spdd.data.model.ip.PddProblematica;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddProblematica y PddProblematicaDTO
 * @author Juan David
 * @version 1.0 19/03/20
 */
@Mapper
public interface PddProblematicaMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
    default void afterMapping(@MappingTarget PddProblematica target,PddProblematicaDTO source)
    {
        if (source.getIdLsLocalizacion() == null)
            target.setIdLsLocalizacion(null);
        if (source.getIdLsSublocalizacion() == null)
            target.setIdLsSublocalizacion(null);
        if (source.getIdLzUpzUpr() == null)
            target.setIdLzUpzUpr(null);
    }

	/**
	 * Metodo que permite mapear la entidad PddProblematica a un dto
	 * @param pddProblematica Objeto de tipo PddProblematica con la entidad que se desea mapear
	 * @return un objeto de tipo PddProblematicaDTO mapeado
	 */
	@Mapping(source = "idProblematica", target = "idProblematica")
	@Mapping(source = "problematica", target = "problematica")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "causas", target = "causas")
	@Mapping(source = "consecuencias", target = "consecuencias")
	@Mapping(source = "objetivo", target = "objetivo")
	@Mapping(source = "idLsLocalizacion.idArgumento", target = "idLsLocalizacion")
	@Mapping(source = "idLsLocalizacion.resultado", target = "localizacion")
	@Mapping(source = "idLsSublocalizacion.idArgumento", target = "idLsSublocalizacion")
	@Mapping(source = "idLsSublocalizacion.resultado", target = "subLocalizacion")
	@Mapping(source = "idLzUpzUpr.idArgumento", target = "idLzUpzUpr")
	@Mapping(source = "idLzUpzUpr.resultado", target = "upzUpr")
	@Mapping(source = "idCompromiso.idCompromiso", target = "idCompromiso")
	PddProblematicaDTO pddProblematicaEntityToDTO(PddProblematica pddProblematica);
	
	/**
	 * Metodo que permite Mapear un PddProblematicaDTO a una entidad
	 * @param pddProblematicaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idProblematica", target = "idProblematica")
	@Mapping(source = "problematica", target = "problematica")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "causas", target = "causas")
	@Mapping(source = "consecuencias", target = "consecuencias")
	@Mapping(source = "objetivo", target = "objetivo")
	@Mapping(source = "idLsLocalizacion", target = "idLsLocalizacion.idArgumento")
	@Mapping(source = "idLsSublocalizacion", target = "idLsSublocalizacion.idArgumento")
	@Mapping(source = "idLzUpzUpr", target = "idLzUpzUpr.idArgumento")
	@Mapping(source = "idCompromiso", target = "idCompromiso.idCompromiso")
	PddProblematica pddProblematicaDTOToEntity(PddProblematicaDTO pddProblematicaDTO);
	
	/**
	 * Metodo que mapea una lista de entidades PddProblematica a una lista de DTO
	 * @param pddProblematicas lista que se desea mapear a un DTO
	 * @return una lista de objetos PddProblematicaDTO mapeados
	 */
	List<PddProblematicaDTO> pddProblematicasEntitiesToDTO(List<PddProblematica> pddProblematicas);
	
	/**
	 * Metodo que mapea una lista de PddProblematicaDTO a entidades de tipo PddProblematica
	 * @param pddProblematicasDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddProblematica> pddProblematicaDTOToEntities(List<PddProblematicaDTO>pddProblematicasDTO);

}
