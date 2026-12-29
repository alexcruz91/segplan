package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.GeoUbicacionPlActTxDTO;
import co.gov.sdp.spdd.data.model.pa.GeoUbicacionPlActTx;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre GeoUbicacionPlActTx y GeoUbicacionPlActTxDTO
 * @author Juan Sebastian
 * @version 1.0 09/11/20
 */
@Mapper
public interface GeoUbicacionPlActTxMapper extends Serializable{

	/**
	 * Metodo que permite mapear la entidad GeoUbicacionPlActTx a un dto
	 * @param geoUbicacionPlActTx Objeto de tipo GeoUbicacionPlActTx con la entidad que se desea mapear
	 * @return un objeto de tipo GeoUbicacionPlActTxDTO mapeado
	 */
	@Mapping(source = "idUbicPlTx", target = "idUbicPlTx")
	@Mapping(source = "codActivity.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "codUbicacion.idGeoUbicPl", target = "idGeoUbicPl")
	GeoUbicacionPlActTxDTO geoUbicacionPlActTxEntityToDTO(GeoUbicacionPlActTx geoUbicacionPlActTx);
	

	/**
	 * Metodo que permite Mapear un GeoUbicacionPlActTxDTO a una entidad
	 * @param geoUbicacionPlActTxDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idUbicPlTx", target = "idUbicPlTx")
	@Mapping(source = "idPaUbicacion", target = "codActivity.idPaUbicacion")
	@Mapping(source = "idGeoUbicPl", target = "codUbicacion.idGeoUbicPl")
	GeoUbicacionPlActTx geoUbicacionPlActTxDTOToEntity(GeoUbicacionPlActTxDTO geoUbicacionPlActTxDTO);
	
	/**
	 * Metodo que mapea una lista de entidades GeoUbicacionPlActTx a una lista de DTO
	 * @param geoUbicacionPlActTx lista que se desea mapear a un DTO
	 * @return una lista de objetos GeoUbicacionPlActTxDTO mapeados
	 */
	List<GeoUbicacionPlActTxDTO>geoUbicacionPlActTxEntitiesToDTO(List<GeoUbicacionPlActTx>geoUbicacionPlActTx);
	
	/**
	 * Metodo que mapea una lista de GeoUbicacionPlActTxDTO a entidades de tipo GeoUbicacionPlActTx
	 * @param geoUbicacionPlActTxDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<GeoUbicacionPlActTx>geoUbicacionPlActTxDTOToEntities(List<GeoUbicacionPlActTxDTO>geoUbicacionPlActTxDTO);
}
