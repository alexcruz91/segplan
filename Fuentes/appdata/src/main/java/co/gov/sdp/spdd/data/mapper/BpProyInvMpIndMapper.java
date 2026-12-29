package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvMpIndDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvMpInd;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvMpInd y BpProyInvMpIndDTO
 * @author eleal@sumset.com
 * @version 1.0 28/05/20
 */
@Mapper
public interface BpProyInvMpIndMapper extends Serializable {
	
	/**
	 * Metodo que permite mapear la entidad BpProyInvMpInd a un dto
	 * @param bpProyInvMpInd Objeto de tipo BpProyInvMpInd con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvMpIndDTO mapeado
     */
	@Mapping(source = "idProyInvInd", target = "idProyInvInd")
	@Mapping(source = "idProyMetaPlan.idProyMetaPlan", target = "idProyMetaPlan")
	@Mapping(source = "idMetaProdInd.idMetaProdInd", target = "idMetaProdInd")
	@Mapping(source = "idMetaProdInd.idIndicador.idIndicador", target = "idIndicadorDeMetaProdInd")
	@Mapping(source = "idMetaProdInd.idIndicador.codIndicador", target = "codIndicador")
	@Mapping(source = "idMetaProdInd.idIndicador.nombre", target = "stringIndicadorDeMetaProdInd")
	BpProyInvMpIndDTO bpProyInvMpIndEntityToDTO(BpProyInvMpInd bpProyInvMpInd);
	
    /**
	 * Metodo que permite Mapear un BpProyInvMpIndDTO a una entidad
	 * @param bpProyInvMpIndDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
     */
	@Mapping(source = "idProyInvInd", target = "idProyInvInd")
	@Mapping(source = "idProyMetaPlan", target = "idProyMetaPlan.idProyMetaPlan")
	@Mapping(source = "idMetaProdInd", target = "idMetaProdInd.idMetaProdInd")
	BpProyInvMpInd bpProyInvMpIndDTOToEntity(BpProyInvMpIndDTO bpProyInvMpIndDTO);
	
    /**
	 * Metodo que mapea una lista de entidades BpProyInvMpInd a una lista de DTO
	 * @param listaBpProyInvMpInd lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvMpIndDTO mapeados
     */
    List<BpProyInvMpIndDTO> bpProyInvMpIndEntitiesToDTO(List<BpProyInvMpInd> listaBpProyInvMpInd);

    /**
	 * Metodo que mapea una lista de BpProyInvMpIndDTO a entidades de tipo BpProyInvMpInd
	 * @param listaBpProyInvMpIndDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvMpInd> bpProyInvMpIndDTOToEntities(List<BpProyInvMpIndDTO> listaBpProyInvMpIndDTO);
	

}
