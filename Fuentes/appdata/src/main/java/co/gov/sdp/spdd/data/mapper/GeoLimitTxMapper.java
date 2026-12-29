package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.GeoLimitTxDTO;
import co.gov.sdp.spdd.data.model.pa.GeoLimitTx;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre GeoLimitTx y GeoLimitTxDTO
 * @author Nicolas Zuluaga
 * @version 1.0 09/10/20
 */
@Mapper
public interface GeoLimitTxMapper extends Serializable {
	
	/**
     * Metodo que permite mapear la entidad GeoLimitTx a un dto
     * @param geoLimitTx Objeto de tipo GeoLimitTx con la entidad que se desea mapear
     * @return un objeto de tipo GeoLimitTxDTO mapeado
     */
    @Mapping(source = "idGeoLimitTx", target = "idGeoLimitTx")
    @Mapping(source = "idProyInversion", target = "idProyInversion")
    @Mapping(source = "fecha", target = "fecha", dateFormat = "yyyy-MM-dd")
    @Mapping(source = "idGeoLimit", target = "idGeoLimit")
    GeoLimitTxDTO geoLimitTXEntityToDTO(GeoLimitTx geoLimitTx);

    /**
     * Metodo que permite Mapear un GeoLimitTxDTO a una entidad
     * @param geoLimitTxDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idGeoLimitTx", target = "idGeoLimitTx")
    @Mapping(source = "idProyInversion", target = "idProyInversion")
	@Mapping(source = "fecha", target = "fecha", dateFormat = "yyyy-MM-dd")
    @Mapping(source = "idGeoLimit", target = "idGeoLimit")
    GeoLimitTx geoLimitTXDTOToEntity(GeoLimitTxDTO geoLimitTxDTO);

    /**
     * Metodo que mapea una lista de entidades GeoLimitTx a una lista de DTO
     * @param listaGeoLimitTx lista que se desea mapear a un DTO
     * @return una lista de objetos GeoLimitTxDTO mapeados
     */
    List<GeoLimitTxDTO> geoLimitTXEntitiesToDTO(List<GeoLimitTx> listaGeoLimitTx);

    /**
     * Metodo que mapea una lista de GeoLimitTxDTO a entidades de tipo GeoLimitTx
     * @param listaGeoLimitTxDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<GeoLimitTx> geoLimitTXDTOToEntities(List<GeoLimitTxDTO> listaGeoLimitTxDTO);

}
