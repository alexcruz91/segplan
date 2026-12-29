package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvLineaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvLocalizaDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvLinea;
import co.gov.sdp.spdd.data.model.bp.BpProyInvLocaliza;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvLocaliza y BpProyInvLocalizaDTO
 * @author Bryan Munoz
 * @version 1.0 19/05/20
 */
@Mapper
public interface BpProyInvLocalizaMapper extends Serializable {

	/**
     * Metodo que permite mapear la entidad BpProyInvLocaliza a un dto
     * @param bpProyInvLocaliza Objeto de tipo BpProyInvLocaliza con la entidad que se desea mapear
     * @return un objeto de tipo BpProyInvLocalizaDTO mapeado
     */
    @Mapping(source = "idProyLocaliza", target = "idProyLocaliza")
    @Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
    @Mapping(source = "idTerritorializacion.idTerritorializacion", target = "idTerritorializacion")
	BpProyInvLocalizaDTO BpProyInvLocalizaEntityToDTO(BpProyInvLocaliza bpProyInvLocaliza);
    
    /**
     * Metodo que permite Mapear un BpProyInvLocalizaDTO a una entidad
     * @param bpProyInvLocalizaDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idProyLocaliza", target = "idProyLocaliza")
    @Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
    @Mapping(source = "idTerritorializacion", target = "idTerritorializacion.idTerritorializacion")
    BpProyInvLocaliza BpProyInvLocalizaDTOToEntity(BpProyInvLocalizaDTO bpProyInvLocalizaDTO);
    
    /**
     * Metodo que mapea una lista de entidades BpProyInvLocaliza a una lista de DTO
     * @param bpProyInvLocaliza lista que se desea mapear a un DTO
     * @return una lista de objetos BpProyInvLocalizaDTO mapeados
     */
    List<BpProyInvLocalizaDTO> bpProyInvLocalizaEntitiesToDTO(List<BpProyInvLocaliza> bpProyInvLocaliza);

    /**
     * Metodo que mapea una lista de BpProyInvLocalizaDTO a entidades de tipo BpProyInvLocaliza
     * @param bpProyInvLocalizaDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvLocaliza> bpProyInvLocalizaDTOToEntities(List<BpProyInvLocalizaDTO> bpProyInvLocalizaDTO);
}
