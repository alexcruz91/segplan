package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvObraPotDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvObraPot;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvObraPot y BpProyInvObraPotDTO
 * @author eleal@sumset.com
 * @version 1.0 17/06/20
 */
@Mapper
public interface BpProyInvObraPotMapper extends Serializable {
	/**
	 * Metodo que permite mapear la entidad BpProyInvObraPot a un dto
	 * @param bpProyInvObraPot Objeto de tipo BpProyInvObraPot con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvObraPotDTO mapeado
     */
	@Mapping(source = "idPiObraPot", target = "idPiObraPot")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "idProyInversion.nombre", target = "stringProyInversion")
	@Mapping(source = "idObraProyPot.idObraProyPot", target = "idObraProyPot")
	@Mapping(source = "idObraProyPot.codigo", target = "codigoObraProyPot")
	@Mapping(source = "idObraProyPot.obra", target = "stringObraProyPot")
	@Mapping(source = "idObraProyPot.idNivelPot.idNivelPot", target = "idNivelPot")
	@Mapping(source = "idObraProyPot.idNivelPot.idRamaPot.idRamaPot", target = "idRamaPot")
	@Mapping(source = "idObraProyPot.idNivelPot.idRamaPot.idPot.estado", target = "stringEstadoPot")
	@Mapping(source = "idPiObraPotPadre", target = "idPiObraPotPadre")
	BpProyInvObraPotDTO bpProyInvObraPotEntityToDTO(BpProyInvObraPot bpProyInvObraPot);
	
    /**
	 * Metodo que permite Mapear un BpProyInvObraPotDTO a una entidad
	 * @param bpProyInvObraPotDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
     */
	@Mapping(source = "idPiObraPot", target = "idPiObraPot")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	@Mapping(source = "idObraProyPot", target = "idObraProyPot.idObraProyPot")
	@Mapping(source = "idPiObraPotPadre", target = "idPiObraPotPadre")
	BpProyInvObraPot bpProyInvObraPotDTOToEntity(BpProyInvObraPotDTO bpProyInvObraPotDTO);
	
	/**
	 * Metodo que mapea una lista de entidades BpProyInvObraPot a una lista de DTO
	 * @param listaBpProyInvObraPot lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvObraPotDTO mapeados
	 */
    List<BpProyInvObraPotDTO> bpProyInvObraPotEntitiesToDTO(List<BpProyInvObraPot> listaBpProyInvObraPot);

    /**
	 * Metodo que mapea una lista de BpProyInvObraPotDTO a entidades de tipo BpProyInvObraPot
	 * @param listabpProyInvObraPot lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvObraPot> bpProyInvObraPotDTOToEntities(List<BpProyInvObraPotDTO> listabpProyInvObraPot);
}
