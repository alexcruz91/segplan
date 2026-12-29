package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFlujoDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFlujo;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvFlujo y BpProyInvFlujoDTO
 * @author eleal@sumset.com
 * @version 1.0 23/06/20
 */
@Mapper
public interface BpProyInvFlujoMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad BpProyInvFlujo a un dto
	 * @param bpProyInvFlujo Objeto de tipo BpProyInvFlujo con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvFlujoDTO mapeado
     */
	@Mapping(source = "idFlujoProyInv", target = "idFlujoProyInv")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "valor", target = "valor")
	@Mapping(source = "idComponenteInv.idComponenteInv", target = "idComponenteInv")
	BpProyInvFlujoDTO bpProyInvFlujoEntityToDTO(BpProyInvFlujo bpProyInvFlujo);
	
   /**
	* Metodo que permite Mapear un BpProyInvFlujoDTO a una entidad
	* @param bpProyInvFlujoDTO objeto DTO que se desea Mapear
	* @return entidad mapear a partir de un DTO
	*/
	@Mapping(source = "idFlujoProyInv", target = "idFlujoProyInv")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "valor", target = "valor")
	@Mapping(source = "idComponenteInv", target = "idComponenteInv.idComponenteInv")
	BpProyInvFlujo bpProyInvPoblacionDTOToEntity(BpProyInvFlujoDTO bpProyInvFlujoDTO);
	
	/**
	 * Metodo que mapea una lista de entidades BpProyInvFlujo a una lista de DTO
	 * @param listaBpProyInvFlujo lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvFlujoDTO mapeados
	 */
    List<BpProyInvFlujoDTO> bpProyInvFlujoEntitiesToDTO(List<BpProyInvFlujo> listaBpProyInvFlujo);

    /**
	 * Metodo que mapea una lista de BpProyInvFlujoDTO a entidades de tipo BpProyInvFlujo
	 * @param  listaBpProyInvFlujoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvFlujo> bpProyInvFlujoDTOToEntities(List<BpProyInvFlujoDTO> listaBpProyInvFlujoDTO);
}
