package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadPotAnualizaDTO;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidadPotAnualiza;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddMpEntidadPotAnualiza y PddMpEntidadPotAnualizaDTO
 * @author eleal@sumset.com
 * @version 1.0 02/07/20
 */
@Mapper
public interface PddMpEntidadPotAnualizaMapper {

    /**
     * Metodo que permite mapear la entidad PddMpEntidadPotAnualiza a un dto
     * @param pddMpEntidadPotAnualizar Objeto de tipo PddMpEntidadPotAnualiza con la entidad que se desea mapear
     * @return un objeto de tipo PddMpEntidadPotAnualizaDTO mapeado
     */
    @Mapping(source = "idAnualizaPot", target = "idAnualizaPot")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "recursos", target = "recursos")
    @Mapping(source = "idMpEntPot.idMpEntPot", target = "idMpEntPot")
    PddMpEntidadPotAnualizaDTO pddMpEntidadPotAnualizarEntityToDTO(PddMpEntidadPotAnualiza pddMpEntidadPotAnualizar);

    /**
     * Metodo que permite Mapear un PddMpEntidadPotAnualizaDTO a una entidad
     * @param pddMpEntidadPotAnualizarDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idAnualizaPot", target = "idAnualizaPot")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "recursos", target = "recursos")
    @Mapping(source = "idMpEntPot", target = "idMpEntPot.idMpEntPot")
    PddMpEntidadPotAnualiza pddMpEntidadPotAnualizarDTOToEntity(PddMpEntidadPotAnualizaDTO pddMpEntidadPotAnualizarDTO);

    /**
     * Metodo que mapea una lista de entidades PddMpEntidadPotAnualiza a una lista de DTO
     * @param listaPddMpEntidadPotAnualizar lista que se desea mapear a un DTO
     * @return una lista de objetos PddMpEntidadPotAnualizaDTO mapeados
     */
    List<PddMpEntidadPotAnualizaDTO> pddMpEntidadPotAnualizarEntitiesToDTO(List<PddMpEntidadPotAnualiza> listaPddMpEntidadPotAnualizar);

    /**
     * Metodo que mapea una lista de PddMpEntidadPotAnualizaDTO a entidades de tipo PddMpEntidadPotAnualiza
     * @param listaPddMpEntidadPotAnualizarDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PddMpEntidadPotAnualiza> pddMpEntidadPotAnualizarDTOToEntities(List<PddMpEntidadPotAnualizaDTO> listaPddMpEntidadPotAnualizarDTO);
}
