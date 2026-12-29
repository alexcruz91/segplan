package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.Base64;
import java.util.List;

import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ArgumentoListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddRangoPonderacionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.ip.PddRangoPonderacion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddRangoPonderacion y PddRangoPonderacionDTO
 * @author Bryan Munoz
 * @version 1.0 12/05/20
 */
@Mapper
public interface PddRangoPonderacionMapper extends Serializable {

	
//	@BeforeMapping
//    default void beforeMapping(@MappingTarget PddRangoPonderacionDTO target,
//            PddRangoPonderacion source) {
//        if (source.getLogo() != null) {
//        	target.setImagen(Base64.getEncoder().encodeToString(source.getLogo()));
//        } 
//    }
	/**
	 * Metodo que permite mapear la entidad PddRangoPonderacion a un dto
	 * @param ppdRangoPonderacion Objeto de tipo PddRangoPonderacion con la entidad que se desea mapear
	 * @return un objeto de tipo PddRangoPonderacionDTO mapeado
	 */
	@Mapping(source = "idRango", target = "idRango")
	@Mapping(source = "logo", target = "logo")
	@Mapping(source = "logo", target = "imagen")
	@Mapping(source = "rango", target = "rango")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	PddRangoPonderacionDTO ppdRangoPonderacionEntityToDTO(PddRangoPonderacion ppdRangoPonderacion);
	
	/**
	 * Metodo que permite Mapear un PddRangoPonderacionDTO a una entidad
	 * @param pddRangoPonderacionDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idRango", target = "idRango")
	@Mapping(source = "logo", target = "logo")
	@Mapping(source = "rango", target = "rango")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
	PddRangoPonderacion ppdRangoPonderacionDTOToEntity(PddRangoPonderacionDTO pddRangoPonderacionDTO);
	
	/**
	 * Metodo que mapea una lista de entidades PddRangoPonderacion a una lista de DTO
	 * @param ppdRangoPonderacion lista que se desea mapear a un DTO
	 * @return una lista de objetos PddRangoPonderacionDTO mapeados
	 */
	List<PddRangoPonderacionDTO> pddRangoPonderacionEntitiesToDTO(List<PddRangoPonderacion> ppdRangoPonderacion);
	
	/**
	 * Metodo que mapea una lista de PddRangoPonderacionDTO a entidades de tipo PddRangoPonderacion
	 * @param pddRangoPonderacionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddRangoPonderacion> ppdRangoPonderacionDTOToEntities(List<PddRangoPonderacionDTO> pddRangoPonderacionDTO);
	
}
