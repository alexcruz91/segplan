package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPosteriorDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPosterior;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvPosterior y BpProyInvPosteriorDTO
 * @author eleal@sumset.com
 * @version 1.0 01/07/20
 */
@Mapper
public interface BpProyInvPosteriorMapper {

	/**
	 * Metodo que permite mapear la entidad BpProyInvPosterior a un dto
	 * @param BpProyInvPosterior Objeto de tipo BpProyInvPoblacion con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvPosteriorDTO mapeado
     */
	@Mapping(source = "idPosterior", target = "idPosterior")
	@Mapping(source = "year", target = "year")
	@Mapping(source = "valor", target = "valor")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "guardado", target= "guardado")
	BpProyInvPosteriorDTO bpProyInvPosteriorEntityToDTO(BpProyInvPosterior BpProyInvPosterior);
	
    /**
	 * Metodo que permite Mapear un BpProyInvPosteriorDTO a una entidad
	 * @param BpProyInvPosteriorDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
     */
	@Mapping(source = "idPosterior", target = "idPosterior")
	@Mapping(source = "year", target = "year")
	@Mapping(source = "valor", target = "valor")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	@Mapping(source = "guardado", target= "guardado")
	BpProyInvPosterior bpProyInvPosteriorDTOToEntity(BpProyInvPosteriorDTO BpProyInvPosteriorDTO);
	
    /**
	 * Metodo que mapea una lista de entidades BpProyInvPosterior a una lista de DTO
	 * @param listaBpProyInvPosterior lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvPosteriorDTO mapeados
     */
    List<BpProyInvPosteriorDTO> bpProyInvPosteriorEntitiesToDTO(List<BpProyInvPosterior> listaBpProyInvPosterior);

    /**
	 * Metodo que mapea una lista de BpProyInvPosteriorDTO a entidades de tipo BpProyInvPosterior
	 * @param listaBpProyInvPosteriorDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvPosterior> bpProyInvPosteriorDTOToEntities(List<BpProyInvPosteriorDTO> listaBpProyInvPosteriorDTO);
}
