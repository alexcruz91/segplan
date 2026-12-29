package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvUplDto;
import co.gov.sdp.spdd.data.model.bp.BpProyInvUpl;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvUpl y BpProyInvUplDto
 * @author Jaider Pinto
 * @version 1.0 18/07/23
 */
@Mapper
public interface BpProyInvUplMapper extends Serializable {

	/**
     * Metodo que permite mapear la entidad BpProyInvUpl a un dto
     * @param bpProyInvUpl Objeto de tipo BpProyInvUpl con la entidad que se desea mapear
     * @return un objeto de tipo BpProyInvUplDto mapeado
     */
    @Mapping(source = "idUpl", target = "idUpl")
    @Mapping(source = "idLsUpl.idArgumento", target = "idLsUpl")
    @Mapping(source = "idLsUpl.resultado", target = "stringLsUpl")
    @Mapping(source = "idLsUpl.argumento", target = "argumentoLsUpl")
    @Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
    BpProyInvUplDto bpProyInvUplEntityToDTO(BpProyInvUpl bpProyInvUpl);

    /**
     * Metodo que permite Mapear un BpProyInvUplDto a una entidad
     * @param bpProyInvUplDto objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idUpl", target = "idUpl")
    @Mapping(source = "idLsUpl", target = "idLsUpl.idArgumento")
    @Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
    BpProyInvUpl bpProyInvUplDtoToEntity(BpProyInvUplDto bpProyInvUplDto);

    /**
     * Metodo que mapea una lista de entidades BpProyInvUpl a una lista de DTO
     * @param bpProyInvUpls lista que se desea mapear a un DTO
     * @return una lista de objetos BpProyInvUplDto mapeados
     */
    List<BpProyInvUplDto> bpProyInvUplsEntitiesToDTO(List<BpProyInvUpl> bpProyInvUpls);

    /**
     * Metodo que mapea una lista de BpProyInvUplDto a entidades de tipo BpProyInvUpl
     * @param bpProyInvUplsDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvUpl> bpProyInvUplDtoToEntities(List<BpProyInvUplDto> bpProyInvUplsDTO);

	
}
