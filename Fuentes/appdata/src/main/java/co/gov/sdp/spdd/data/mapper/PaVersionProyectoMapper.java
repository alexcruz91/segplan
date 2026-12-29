package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaVersionProyectoDTO;
import co.gov.sdp.spdd.data.model.pa.PaVersionProyecto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaVersionProyecto y PaVersionProyectoDTO
 * @author Jaider Pinto
 * @version 1.0 27/01/2023
 */
@Mapper
public interface PaVersionProyectoMapper extends Serializable{


	/**
	 * Metodo que permite mapear la entidad PaVersionProyecto a un dto
	 * @param paVersionProyecto Objeto de tipo PaVersionProyecto con la entidad que se desea mapear
	 * @return un objeto de tipo PaVersionProyectoDTO mapeado
     */
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "idPlanApertura.idApertura", target = "idPlanApertura")
	@Mapping(source = "idPlanValidacion.idValidacion", target = "idPlanValidacion")
	PaVersionProyectoDTO PaVersionProyectoEntityToDTO(PaVersionProyecto paVersionProyecto);
	
    /**
	 * Metodo que permite Mapear un PaVersionProyectoDTO a una entidad
	 * @param paVersionProyectoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
     */
	@Mapping(source = "idPlanValidacion", target = "idPlanValidacion.idValidacion")
	@Mapping(source = "idPlanApertura", target = "idPlanApertura.idApertura")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	PaVersionProyecto PaVersionProyectoDTOToEntity(PaVersionProyectoDTO paVersionProyectoDTO);
	
    /**
	 * Metodo que mapea una lista de entidades PaVersionProyecto a una lista de DTO
	 * @param listaPaVersionProyecto lista que se desea mapear a un DTO
	 * @return una lista de objetos PaVersionProyectoDTO mapeados
     */
    List<PaVersionProyectoDTO> PaVersionProyectoEntitiesToDTO(List<PaVersionProyecto> listaPaVersionProyecto);

    /**
	 * Metodo que mapea una lista de PaVersionProyectoDTO a entidades de tipo PaVersionProyecto
	 * @param listaPaVersionProyectoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PaVersionProyecto> PaVersionProyectoDTOToEntities(List<PaVersionProyectoDTO> listaPaVersionProyectoDTO);

}
