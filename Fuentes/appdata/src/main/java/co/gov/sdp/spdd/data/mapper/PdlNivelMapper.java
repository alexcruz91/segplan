package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelDTO;
import co.gov.sdp.spdd.data.model.ip.PdlNivel;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PdlNivel y PdlNivelDTO
 * @author Bryan Munoz
 * @version 1.0 22/04/20
 */
@Mapper
public interface PdlNivelMapper extends Serializable {
	
	/**
	 * Metodo que permite mapear la entidad PdlNivel a un dto
	 * @param pdlNivel Objeto de tipo PdlNivel con la entidad que se desea mapear
	 * @return un objeto de tipo PdlNivelDTO mapeado
	 */
	@Mapping(source = "idPdlNivel", target = "idPdlNivel")
	@Mapping(source = "codNivel", target = "codNivel")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idPlanLocal.idPlanLocal", target = "idPlanLocal")
	@Mapping(source = "idPlanLocal.nombrePlan", target = "nombrePlan")	
	PdlNivelDTO pdlNivelEntityToDTO(PdlNivel pdlNivel);
	
	/**
	 * Metodo que permite Mapear un PdlNivelDTO a una entidad
	 * @param pdlNivelDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPdlNivel", target = "idPdlNivel")
	@Mapping(source = "codNivel", target = "codNivel")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idPlanLocal", target = "idPlanLocal.idPlanLocal")
	PdlNivel pdlNivelDTOToEntity(PdlNivelDTO pdlNivelDTO);

	/**
	 * Metodo que mapea una lista de entidades PdlNivel a una lista de DTO
	 * @param pdlNivel lista que se desea mapear a un DTO
	 * @return una lista de objetos PdlNivelDTO mapeados
	 */
	List<PdlNivelDTO> pdlNivelEntitiesToDTO(List<PdlNivel> pdlNivel);

	/**
	 * Metodo que mapea una lista de PdlNivelDTO a entidades de tipo PdlNivel
	 * @param pdlNivelDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PdlNivel> pdlNivelDTOToEntities(List<PdlNivelDTO> pdlNivelDTO);
}
