package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.report.ReporteEntidadDTO;
import co.gov.sdp.spdd.data.model.pa.ReporteEntidad;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre ReporteEntidad y ReporteEntidadDTO
 * @author Freddy Sabogal
 * @version 1.0 06/05/22
 */
@Mapper
public interface ReporteEntidadMapper extends Serializable {

    /**
     * Metodo que permite mapear la entidad ReporteEntidad a un dto
     * @param reporteEntidad Objeto de tipo ReporteEntidad con la entidad que se desea mapear
     * @return un objeto de tipo ReporteEntidadDTO mapeado
     */
    @Mapping(source = "codigoDistrital", target = "codigoDistrital")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "codigoSector", target = "codigoSector")
    @Mapping(source = "sigla", target = "sigla")
    ReporteEntidadDTO reporteEntidadEntityToDTO(ReporteEntidad reporteEntidad);

    /**
     * Metodo que permite Mapear un ReporteEntidadDTO a una entidad
     * @param reporteEntidadDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "codigoDistrital", target = "codigoDistrital")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "codigoSector", target = "codigoSector")
    @Mapping(source = "sigla", target = "sigla")
    ReporteEntidad reporteEntidadDTOToEntity(ReporteEntidadDTO reporteEntidadDTO);

    /**
     * Metodo que mapea una lista de entidades ReporteEntidad a una lista de DTO
     * @param reporteEntidad lista que se desea mapear a un DTO
     * @return una lista de objetos ReporteEntidadDTO mapeados
     */
    List<ReporteEntidadDTO> reporteEntidadEntitiesToDTO(List<ReporteEntidad> reporteEntidad);

    /**
     * Metodo que mapea una lista de ReporteEntidadDTO a entidades de tipo ReporteEntidad
     * @param reporteEntidadDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<ReporteEntidad> reporteEntidadDTOToEntities(List<ReporteEntidadDTO> reporteEntidadDTO);

}
