package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPmrDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoliticaDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPmr;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPolitica;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvPmr y BpProyInvPmrDTO
 * @author eleal@sumset.com
 * @version 1.0 12/06/20
 */
@Mapper
public interface BpProyInvPmrMapper extends Serializable {
	
	/**
	 * Metodo que permite mapear la entidad BpProyInvPmr a un dto
	 * @param bpProyInvPmr Objeto de tipo BpProyInvPmr con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvPmrDTO mapeado
     */
	@Mapping(source = "idProyPmr", target = "idProyPmr")
	@Mapping(source = "idIndMr.idIndProxy", target = "idIndMr")
	@Mapping(source = "idIndMr.idIndicador.idIndicador", target = "idIndMrIdIndicador")
	@Mapping(source = "idIndMr.idIndicador.nombre", target = "idIndMrStringIndicador")
	@Mapping(source = "idIndMr.idMetaResultado.idMetaResultado", target = "idIndMrIdMetaResultadol")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "idProyInversion.nombre", target = "stringProyInversion")
	BpProyInvPmrDTO bpProyInvPmrEntityToDTO(BpProyInvPmr bpProyInvPmr);
	
	/**
	 * Metodo que permite Mapear un BpProyInvPmrDTO a una entidad
	 * @param bpProyInvPmrDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idProyPmr", target = "idProyPmr")
	@Mapping(source = "idIndMr", target = "idIndMr.idIndProxy")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	BpProyInvPmr bpProyInvPmrDTOToEntity(BpProyInvPmrDTO bpProyInvPmrDTO);
	
    /**
	 * Metodo que mapea una lista de entidades BpProyInvPmr a una lista de DTO
	 * @param listaBpProyInvPmr lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvPmrDTO mapeados
     */
    List<BpProyInvPmrDTO> bpProyInvPmrEntitiesToDTO(List<BpProyInvPmr> listaBpProyInvPmr);

    /**
	 * Metodo que mapea una lista de BpProyInvPmrDTO a entidades de tipo BpProyInvPmr
	 * @param listaBpProyInvPmrDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvPmr> bpProyInvPmrDTOToEntities(List<BpProyInvPmrDTO> listaBpProyInvPmrDTO);

}
