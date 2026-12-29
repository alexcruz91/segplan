package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvAtribPddDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvAtribPdd;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvAtribPdd y BpBpProyInvAtribPddDTO
 * @author eleal@sumset.com
 * @version 1.0 24/06/20
 */
@Mapper
public interface BpProyInvAtribPddMapper extends Serializable {
	/**
     * Metodo que mapea una entidad a un dto
     * @param bpProyInvAtribPdd Objeto de tipo BpProyInvAtribPdd con la entidad que se desea mapear a dto
     * @return dto mapeado a partir de la entidad
     */
    @Mapping(source = "idInvPdd", target = "idInvPdd")
    @Mapping(source = "idAtributo.idAtributo", target = "idAtributo")
    @Mapping(source = "idAtributo.denominacion", target = "stringAtributo")
    @Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
    @Mapping(source = "idProyInversion.nombre", target = "stringProyInversion")
    @Mapping(source = "idAtributo.idAtributoPadre.denominacion", target = "stringNombrePadre")
    @Mapping(source = "idAtributo.idAtributoPadre.idAtributo", target = "idPadre")
    BpProyInvAtribPddDTO bpProyInvAtribPddEntityToDTO(BpProyInvAtribPdd bpProyInvAtribPdd);
    
    /**
     * Metodo que mapea un dto a una entidad
     * @param bpProyInvAtribPddDTO dto que se desea mapear a entidad
     * @return la entidad mapeada a partir del dto
     */
    @Mapping(source = "idInvPdd", target = "idInvPdd")
    @Mapping(source = "idAtributo", target = "idAtributo.idAtributo")
    @Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
    BpProyInvAtribPdd bpProyInvAtribPddDTOToEntity(BpProyInvAtribPddDTO bpProyInvAtribPddDTO);

    /**
     *  Metodo que mapea una lista de entidades a una lista de DTO
     * @param listaBpProyInvAtribPdd lista entidades que se desea mapear a DTO
     * @return una lista de DTO correspondiente.
     */
    List<BpProyInvAtribPddDTO> bpProyInvAtribPddEntitiesToDTO(List<BpProyInvAtribPdd> listaBpProyInvAtribPdd);

    /**
     * Metodo que mapea una lista de DTO a una lista de entidades
     * @param listaBpProyInvAtribPddDTO lista dto que se desea mapear a entidad
     * @return una lista de entidades correspondiente.
     */
    List<BpProyInvAtribPdd> bpProyInvAtribPddDTOToEntities(List<BpProyInvAtribPddDTO> listaBpProyInvAtribPddDTO);
}
