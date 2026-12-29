package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.BuzonNotificaInconsistDTO;
import co.gov.sdp.spdd.data.model.pa.BuzonNotificaInconsist;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BuzonNotificaInconsist y BuzonNotificaInconsistDTO
 * @author Freddy Sabogal
 * @version 1.0 02/05/22
 */
@Mapper
public interface BuzonNotificaInconsistMapper {

    /**
     * Metodo que permite mapear la entidad BuzonNotificaInconsist a un dto
     * @param buzonNotificaInconsist Objeto de tipo BuzonNotificaInconsist con la entidad que se desea mapear
     * @return un objeto de tipo BuzonNotificaInconsistDTO mapeado
     */
    @Mapping(source = "idBuzonInc", target = "idBuzonInc")
    @Mapping(source = "idInconsistencia", target = "idInconsistencia")
    @Mapping(source = "idInconsistSeg", target = "idInconsistSeg")
    BuzonNotificaInconsistDTO BuzonNotificaInconsistEntityToDTO(BuzonNotificaInconsist buzonNotificaInconsist);

    /**
     * Metodo que permite Mapear un BuzonNotificaInconsistDTO a una entidad
     * @param buzonNotificaInconsistDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idBuzonInc", target = "idBuzonInc")
    @Mapping(source = "idInconsistencia", target = "idInconsistencia")
    @Mapping(source = "idInconsistSeg", target = "idInconsistSeg")
    BuzonNotificaInconsist BuzonNotificaInconsistDTOToEntity(BuzonNotificaInconsistDTO buzonNotificaInconsistDTO);

    /**
     * Metodo que mapea una lista de entidades BuzonNotificaInconsist a una lista de DTO
     * @param buzonNotificaInconsists lista que se desea mapear a un DTO
     * @return una lista de objetos BuzonNotificaInconsistDTO mapeados
     */
    List<BuzonNotificaInconsistDTO> BuzonNotificaInconsistEntitiesToDTO(List<BuzonNotificaInconsist> buzonNotificaInconsists);

    /**
     * Metodo que mapea una lista de BuzonNotificaInconsistDTO a entidades de tipo BuzonNotificaInconsist
     * @param buzonNotificaInconsistDTOs lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BuzonNotificaInconsist> BuzonNotificaInconsistDTOToEntities(List<BuzonNotificaInconsistDTO> buzonNotificaInconsistDTOs);
}
