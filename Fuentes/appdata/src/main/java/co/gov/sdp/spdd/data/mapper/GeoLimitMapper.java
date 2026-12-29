package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.GeoLimitDTO;
import co.gov.sdp.spdd.data.model.pa.GeoLimit;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre GeoLimit y GeoLimitDTO
 * @author Nicolas Zuluaga
 * @version 1.0 09/10/20
 */
@Mapper
public interface GeoLimitMapper extends Serializable{

    /**
     * Metodo que permite mapear la entidad GeoLimit a un dto
     * @param geoLimit Objeto de tipo GeoLimit con la entidad que se desea mapear
     * @return un objeto de tipo GeoLimitDTO mapeado
     */
    @Mapping(source = "idGeoLimit", target = "idGeoLimit")
    @Mapping(source = "fecha", target = "fecha", dateFormat = "yyyy-MM-dd")
    @Mapping(source = "nivelGeografico", target = "nivelGeografico")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "codLimit", target = "codLimit")
    GeoLimitDTO geoLimitEntityToDTO(GeoLimit geoLimit);

    /**
     * Metodo que permite Mapear un GeoLimitDTO a una entidad
     * @param geoLimitDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idGeoLimit", target = "idGeoLimit")
    @Mapping(source = "fecha", target = "fecha", dateFormat = "yyyy-MM-dd")
    @Mapping(source = "nivelGeografico", target = "nivelGeografico")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "codLimit", target = "codLimit")
    GeoLimit geoLimitDTOToEntity(GeoLimitDTO geoLimitDTO);

    /**
     * Metodo que mapea una lista de entidades GeoLimit a una lista de DTO
     * @param listaGeoLimit lista que se desea mapear a un DTO
     * @return una lista de objetos GeoLimitDTO mapeados
     */
    List<GeoLimitDTO> geoLimitTXEntitiesToDTO(List<GeoLimit> listaGeoLimit);

    /**
     * Metodo que mapea una lista de GeoLimitDTO a entidades de tipo GeoLimit
     * @param listaGeoLimitDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<GeoLimit> geoLimitTXDTOToEntities(List<GeoLimitDTO> listaGeoLimitDTO);

}
