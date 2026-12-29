package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.GeoUbicacionPtActTxDTO;
import co.gov.sdp.spdd.data.model.pa.GeoUbicacionPtActTx;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre GeoUbicacionPtActTx y GeoUbicacionPtActTxDTO
 * @author Juan Sebastian
 * @version 1.0 09/11/20
 */
@Mapper
public interface GeoUbicacionPtActTxMapper extends Serializable{

	/**
	 * Metodo que permite mapear la entidad GeoUbicacionPtActTx a un dto
	 * @param geoUbicacionPtActTx Objeto de tipo GeoUbicacionPtActTx con la entidad que se desea mapear
	 * @return un objeto de tipo GeoUbicacionPtActTxDTO mapeado
	 */
	@Mapping(source = "idUbicPtTx", target = "idUbicPtTx")
	@Mapping(source = "codActivity.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "codUbicacion.idGeoUbicPt", target = "idGeoUbicPt")
	GeoUbicacionPtActTxDTO geoUbicacionPtActTxEntityToDTO(GeoUbicacionPtActTx geoUbicacionPtActTx);
	
	/**
	 * Metodo que permite Mapear un GeoUbicacionPtActTxDTO a una entidad
	 * @param geoUbicacionPtActTxDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idUbicPtTx", target = "idUbicPtTx")
	@Mapping(source = "idPaUbicacion", target = "codActivity.idPaUbicacion")
	@Mapping(source = "idGeoUbicPt", target = "codUbicacion.idGeoUbicPt")
	GeoUbicacionPtActTx geoUbicacionPtActTxDTOToEntity(GeoUbicacionPtActTxDTO geoUbicacionPtActTxDTO);
	
	/**
	 * Metodo que mapea una lista de entidades GeoUbicacionPtActTx a una lista de DTO
	 * @param geoUbicacionPtActTx lista que se desea mapear a un DTO
	 * @return una lista de objetos GeoUbicacionPtActTxDTO mapeados
	 */
	List<GeoUbicacionPtActTxDTO>geoUbicacionPtActTxEntitiesToDTO(List<GeoUbicacionPtActTx> geoUbicacionPtActTx);
	
	/**
	 * Metodo que mapea una lista de GeoUbicacionPtActTxDTO a entidades de tipo GeoUbicacionPtActTx
	 * @param geoUbicacionPtActTxDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<GeoUbicacionPtActTx>geoUbicacionPtActTxDTOToEntities(List<GeoUbicacionPtActTxDTO> geoUbicacionPtActTxDTO);
	
	
}
