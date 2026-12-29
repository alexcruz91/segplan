package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFuturaDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFutura;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvFutura y BpProyInvFuturaDTO
 * @author eleal@sumset.com
 * @version 1.0 01/07/20
 */
@Mapper
public interface BpProyInvFuturaMapper {

	/**
	 * Metodo que permite mapear la entidad BpProyInvFutura a un dto
	 * @param BpProyInvFutura Objeto de tipo BpProyInvFlujo con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvFuturaDTO mapeado
     */
	@Mapping(source = "idFuturas", target = "idFuturas")
	@Mapping(source = "actoAdministrativo", target = "actoAdministrativo")
	@Mapping(source = "numero", target = "numero")
	@Mapping(source = "fecha", target = "fecha", dateFormat = "dd-MM-yyyy")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	BpProyInvFuturaDTO bpProyInvFuturaEntityToDTO(BpProyInvFutura BpProyInvFutura);
	
   /**
	* Metodo que permite Mapear un BpProyInvFuturaDTO a una entidad
	* @param BpProyInvFuturaDTO objeto DTO que se desea Mapear
	* @return entidad mapear a partir de un DTO
	*/
	@Mapping(source = "idFuturas", target = "idFuturas")
	@Mapping(source = "actoAdministrativo", target = "actoAdministrativo")
	@Mapping(source = "numero", target = "numero")
	@Mapping(source = "fecha", target = "fecha", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	BpProyInvFutura bpProyInvFuturaDTOToEntity(BpProyInvFuturaDTO BpProyInvFuturaDTO);
	
    /**
	 * Metodo que mapea una lista de entidades BpProyInvFutura a una lista de DTO
	 * @param listaBpProyInvFutura lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvFuturaDTO mapeados
     */
    List<BpProyInvFuturaDTO> bpProyInvFuturaEntitiesToDTO(List<BpProyInvFutura> listaBpProyInvFutura);

    /**
	 * Metodo que mapea una lista de BpProyInvFuturaDTO a entidades de tipo BpProyInvFutura
	 * @param  listaBpProyInvFuturaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvFutura> bpProyInvFuturaDTOToEntities(List<BpProyInvFuturaDTO> listaBpProyInvFuturaDTO);
}
