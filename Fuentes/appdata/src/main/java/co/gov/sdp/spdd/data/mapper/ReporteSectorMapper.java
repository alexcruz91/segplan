package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.report.ReporteSectorDTO;
import co.gov.sdp.spdd.data.model.pa.ReporteSector;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre ReporteSector y ReporteSectorDTO
 * @author Freddy Sabogal
 * @version 1.0 06/05/22
 */
@Mapper
public interface ReporteSectorMapper extends Serializable {

    /**
     * Metodo que permite mapear la entidad ReporteSector a un dto
     * @param reporteSector Objeto de tipo ReporteSector con la entidad que se desea mapear
     * @return un objeto de tipo ReporteSectorDTO mapeado
     */
    @Mapping(source = "codigoSector", target = "codigoSector")
    @Mapping(source = "descripcion", target = "descripcion")
    ReporteSectorDTO reporteSectorEntityToDTO(ReporteSector reporteSector);

    /**
     * Metodo que permite Mapear un ReporteSectorDTO a una entidad
     * @param reporteSectorDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "codigoSector", target = "codigoSector")
    @Mapping(source = "descripcion", target = "descripcion")
    ReporteSector reporteSectorDTOToEntity(ReporteSectorDTO reporteSectorDTO);

    /**
     * Metodo que mapea una lista de entidades ReporteSector a una lista de DTO
     * @param reporteSector lista que se desea mapear a un DTO
     * @return una lista de objetos ReporteSectorDTO mapeados
     */
    List<ReporteSectorDTO> reporteSectorEntitiesToDTO(List<ReporteSector> reporteSector);

    /**
     * Metodo que mapea una lista de ReporteSectorDTO a entidades de tipo ReporteSector
     * @param reporteSectorDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<ReporteSector> reporteSectorDTOToEntities(List<ReporteSectorDTO> reporteSectorDTO);

}
