package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.ReportesBackgroundDTO;
import co.gov.sdp.spdd.data.model.pa.ReportesBackground;
import org.mapstruct.Mapper;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre ReportesBackground y ReportesBackgroundDTO
 *
 * @author Freddy Sabogal
 * @version 1.0 25/11/2024
 */
@Mapper()
public interface ReportesBackgroundMapper extends Serializable {

    /**
     * Metodo que permite mapear la entidad ReportesBackground a un dto
     *
     * @param reportesBackground Objeto de tipo ReportesBackground con la entidad que se desea mapear
     * @return un objeto de tipo ReportesBackgroundDTO mapeado
     */
    ReportesBackgroundDTO reportesBackgroundEntityToDTO(ReportesBackground reportesBackground);

    /**
     * Metodo que permite Mapear un ReportesBackgroundDTO a una entidad
     *
     * @param reportesBackgroundDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    ReportesBackground reportesBackgroundDTOToEntity(ReportesBackgroundDTO reportesBackgroundDTO);

    //

    /**
     * Metodo que mapea una lista de entidades ReportesBackground a una lista de DTO
     *
     * @param reportesBackgrounds lista que se desea mapear a un DTO
     * @return una lista de objetos ReportesBackgroundDTO mapeados
     */
    List<ReportesBackgroundDTO> reportesBackgroundEntitiesToDTO(List<ReportesBackground> reportesBackgrounds);

    /**
     * Metodo que mapea una lista de ReportesBackgroundDTO a entidades de tipo ReportesBackground
     *
     * @param reportesBackgroundsDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<ReportesBackground> reportesBackgroundDTOToEntities(List<ReportesBackgroundDTO> reportesBackgroundsDTO);

}
