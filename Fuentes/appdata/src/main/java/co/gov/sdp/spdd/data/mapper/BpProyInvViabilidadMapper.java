package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvViabilidadDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvViabilidad;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvViabilidad y BpProyInvViabilidadDTO
 * @author eleal@sumset.com
 * @version 1.0 21/07/20
 */
@Mapper
public interface BpProyInvViabilidadMapper extends Serializable {
	
	/**
	 * Metodo que permite mapear la entidad BpProyInvViabilidad a un dto
	 * @param bpProyInvViabilidad Objeto de tipo BpProyInvViabilidad con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvViabilidadDTO mapeado
     */
	@Mapping(source = "idViabilidad", target = "idViabilidad")
	@Mapping(source = "sustentacion", target = "sustentacion")
	@Mapping(source = "observacion", target = "observacion")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "cargo", target = "cargo")
	@Mapping(source = "telefono", target = "telefono")
	@Mapping(source = "correo", target = "correo")
	@Mapping(source = "area", target = "area")
	@Mapping(source = "fecha", target = "fecha", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "esCabeza", target = "esCabeza")
	BpProyInvViabilidadDTO bpProyInvViabilidadEntityToDTO(BpProyInvViabilidad bpProyInvViabilidad);
	
	/**
	 * Metodo que permite Mapear un BpProyInvViabilidadDTO a una entidad
	 * @param bpProyInvViabilidadDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idViabilidad", target = "idViabilidad")
	@Mapping(source = "sustentacion", target = "sustentacion")
	@Mapping(source = "observacion", target = "observacion")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "cargo", target = "cargo")
	@Mapping(source = "telefono", target = "telefono")
	@Mapping(source = "correo", target = "correo")
	@Mapping(source = "area", target = "area")
	@Mapping(source = "fecha", target = "fecha", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	@Mapping(source = "esCabeza", target = "esCabeza")
	BpProyInvViabilidad bpProyInvViabilidadDTOToEntity(BpProyInvViabilidadDTO bpProyInvViabilidadDTO);
	
	/**
	 * Metodo que mapea una lista de entidades BpProyInvViabilidad a una lista de DTO
	 * @param listaBpProyInvViabilidad lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvViabilidadDTO mapeados
	 */
    List<BpProyInvViabilidadDTO> bpProyInvViabilidadEntitiesToDTO(List<BpProyInvViabilidad> listaBpProyInvViabilidad);

    /**
	 * Metodo que mapea una lista de BpProyInvViabilidadDTO a entidades de tipo BpProyInvViabilidad
	 * @param listaBpProyInvViabilidadDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvViabilidad> bpProyInvViabilidadDTOToEntities(List<BpProyInvViabilidadDTO> listaBpProyInvViabilidadDTO);

}
