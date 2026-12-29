package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvAtribPdlDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvAtribPdl;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvAtribPdl y BpBpProyInvAtribPdlDTO
 * @author eleal@sumset.com
 * @version 1.0 24/06/20
 */
@Mapper
public interface BpProyInvAtribPdlMapper extends Serializable {

	/**
     * Metodo que mapea una entidad a un dto
     * @param bpProyInvAtribPdl Objeto de tipo BpProyInvAtribPdl con la entidad que se desea mapear a dto
     * @return dto mapeado a partir de la entidad
     */
    @Mapping(source = "idInvPdl", target = "idInvPdl")
    @Mapping(source = "idAtributo.idAtributo", target = "idAtributo")
    @Mapping(source = "idAtributo.denominacion", target = "stringAtributo")
    @Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
    @Mapping(source = "idProyInversion.nombre", target = "stringProyInversion")
    @Mapping(source = "idAtributo.idAtributoPadre.denominacion", target = "stringNombrePadre")
    @Mapping(source = "idAtributo.idAtributoPadre.idAtributo", target = "idPadre")
    BpProyInvAtribPdlDTO bpProyInvAtribPdlEntityToDTO(BpProyInvAtribPdl bpProyInvAtribPdl);

    /**
     * Metodo que mapea un dto a una entidad
     * @param bpProyInvAtribPdlDTO dto que se desea mapear a entidad
     * @return la entidad mapeada a partir del dto
     */
    @Mapping(source = "idInvPdl", target = "idInvPdl")
    @Mapping(source = "idAtributo", target = "idAtributo.idAtributo")
    @Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
    BpProyInvAtribPdl bpProyInvAtribPdlDTOToEntity(BpProyInvAtribPdlDTO bpProyInvAtribPdlDTO);

    /**
     * Metodo que mapea una lista de entidades a una lista de DTO
     * @param listaBpProyInvAtribPdl lista entidades que se desea mapear a DTO
     * @return una lista de DTO correspondiente.
     */
    List<BpProyInvAtribPdlDTO> bpProyInvAtribPdlEntitiesToDTO(List<BpProyInvAtribPdl> listaBpProyInvAtribPdl);

    /**
     * Metodo que mapea una lista de DTO a una lista de entidades
     * @param listaBpProyInvAtribPdlDTO lista dto que se desea mapear a entidad
     * @return una lista de entidades correspondiente.
     */
    List<BpProyInvAtribPdl> bpProyInvAtribPdlDTOToEntities(List<BpProyInvAtribPdlDTO> listaBpProyInvAtribPdlDTO);
}
