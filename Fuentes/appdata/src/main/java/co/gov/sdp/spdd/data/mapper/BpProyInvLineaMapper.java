package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvLineaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvTipoDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvLinea;
import co.gov.sdp.spdd.data.model.bp.BpProyInvTipo;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvlinea y BpProyInvLineaDTO
 * @author Bryan Munoz
 * @version 1.0 03/04/20
 */
@Mapper
public interface BpProyInvLineaMapper extends Serializable {
	
	/**
     * Metodo que permite mapear la entidad BpProyInvLinea a un dto
     * @param bpProyInvLinea Objeto de tipo BpProyInvLinea con la entidad que se desea mapear
     * @return un objeto de tipo BpProyInvLineaDTO mapeado
     */
    @Mapping(source = "idProyLinea", target = "idProyLinea")
    @Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
    @Mapping(source = "idProyInversion.nombre", target = "stringProyInversion")
    @Mapping(source = "idLineaInversion.descripcion", target = "stringLineaInversion")
    @Mapping(source = "idLineaInversion.idLineaInversion", target = "idLineaInversion")
    @Mapping(source = "idLineaInversion.idLsSector.idArgumento", target = "idLsSectorLineaInversion")
    @Mapping(source = "idLineaInversion.idLsSector.resultado", target = "stringLsSectorLineaInversion")
    @Mapping(source = "idLineaInversion.concepto", target = "conceptoLineaInversion")
    BpProyInvLineaDTO bpProyInvLineaEntityToDTO(BpProyInvLinea bpProyInvLinea);

    /**
     * Metodo que permite Mapear un BpProyInvLineaDTO a una entidad
     * @param bpProyInvLineaDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idProyLinea", target = "idProyLinea")
    @Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
    @Mapping(source = "idLineaInversion", target = "idLineaInversion.idLineaInversion")
    BpProyInvLinea bpProyInvLineaDTOToEntity(BpProyInvLineaDTO bpProyInvLineaDTO);

    /**
     * Metodo que mapea una lista de entidades BpProyInvLinea a una lista de DTO
     * @param bpProyInvLineas lista que se desea mapear a un DTO
     * @return una lista de objetos BpProyInvLineaDTO mapeados
     */
    List<BpProyInvLineaDTO> bpProyInvLineasEntitiesToDTO(List<BpProyInvLinea> bpProyInvLineas);

    /**
     * Metodo que mapea una lista de BpProyInvLineaDTO a entidades de tipo BpProyInvLinea
     * @param  bpProyInvLineasDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvLinea> bpProyInvLineasDTOToEntities(List<BpProyInvLineaDTO> bpProyInvLineasDTO);


}
