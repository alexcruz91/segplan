package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.ip.HisPddIndicadorEntidadDTO;
import co.gov.sdp.spdd.data.model.ip.HisPddIndicadorEntidad;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisPddIndicador y HisPddIndicadorDTO
 *
 * @author Laura Ceballos
 * @version 1.0 14/02/2023
 */
@Mapper
public interface HisPddIndicadorEntidadMapper extends Serializable {

    /**
     * Metodo que permite mapear la entidad HisPddIndicadorEntidad a un dto
     *
     * @param hisPddIndicadorEntidad Objeto de tipo HisPddIndicadorEntidad con la entidad que se desea mapear
     * @return un objeto de tipo HisPddIndicadorEntidadDTO mapeado
     */
    @Mapping(source = "pddMpIndicadorEntidad.idMpIndEntidad", target = "idIddMpIndicadorEntidad")
    HisPddIndicadorEntidadDTO HisPddIndicadorEntidadToDTO(HisPddIndicadorEntidad hisPddIndicadorEntidad);

    /**
     * Metodo que permite mapear la entidad HisPddIndicadorEntidadDTO a un entity
     *
     * @param hisPddIndicadorEntidadDTO Objeto de tipo HisPddIndicadorEntidadDTO con la entidad que se desea mapear
     * @return un objeto de tipo HisPddIndicadorEntidad mapeado
     */
    @Mapping(source = "idIddMpIndicadorEntidad", target = "pddMpIndicadorEntidad.idMpIndEntidad")
    HisPddIndicadorEntidad HisPddIndicadorEntidadDTOToEntity(HisPddIndicadorEntidadDTO hisPddIndicadorEntidadDTO);


    /**
     * Metodo que mapea una lista de entidades HisPddIndicadorEntidad a una lista de DTO
     *
     * @param hisPddIndicadorEntidads lista que se desea mapear a un DTO
     * @return una lista de objetos HisPddIndicadorEntidadDTO mapeados
     */
    List<HisPddIndicadorEntidadDTO> HisPddIndicadorEntidadDTOEntitiesToDTO(List<HisPddIndicadorEntidad> hisPddIndicadorEntidads);

    /**
     * Metodo que mapea una lista de entidades HisPddIndicadorEntidadDTO a una lista de entidades
     *
     * @param hisPddIndicadorEntidadDTOS lista que se desea mapear a un entity
     * @return una lista de objetos HisPddIndicadorEntidad mapeados
     */
    List<HisPddIndicadorEntidad> HisPddIndicadorEntidadDTOToEntities(List<HisPddIndicadorEntidadDTO> hisPddIndicadorEntidadDTOS);
}
