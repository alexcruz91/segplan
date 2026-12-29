package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.GeoUbicacionPgActTxDTO;
import co.gov.sdp.spdd.data.model.pa.GeoUbicacionPgActTx;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre GeoUbicacionPgActTx y GeoUbicacionPgActTxDTO
 * @author Juan Sebastian
 * @version 1.0 09/11/20
 */
@Mapper
public interface GeoUbicacionPgActTxMapper extends Serializable{
	
	/**
	 * Metodo que permite mapear la entidad GeoUbicacionPgActTx a un dto
	 * @param geoUbicacionPgActTx Objeto de tipo GeoUbicacionPgActTx con la entidad que se desea mapear
	 * @return un objeto de tipo GeoUbicacionPgActTxDTO mapeado
	 */
	@Mapping(source = "idUbicPgTx", target = "idUbicPgTx")
	@Mapping(source = "codActivity.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "codUbicacion.idGeoUbicPg", target = "idGeoUbicPg")
	GeoUbicacionPgActTxDTO geoUbicacionPgActTxEntityToDTO(GeoUbicacionPgActTx geoUbicacionPgActTx);

	/**
	 * Metodo que permite Mapear un GeoUbicacionPgActTxDTO a una entidad
	 * @param geoUbicacionPgActTxDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idUbicPgTx", target = "idUbicPgTx")
	@Mapping(source = "idPaUbicacion", target = "codActivity.idPaUbicacion")
	@Mapping(source = "idGeoUbicPg", target = "codUbicacion.idGeoUbicPg")
	GeoUbicacionPgActTx geoUbicacionPgActTxDTOToEntity(GeoUbicacionPgActTxDTO geoUbicacionPgActTxDTO);
	
	/**
	 * Metodo que mapea una lista de entidades GeoUbicacionPgActTx a una lista de DTO
	 * @param geoUbicacionPgActTx lista que se desea mapear a un DTO
	 * @return una lista de objetos GeoUbicacionPgActTxDTO mapeados
	 */
	List<GeoUbicacionPgActTxDTO>geoUbicacionPgActTxEntitiesToDTO(List<GeoUbicacionPgActTx> geoUbicacionPgActTx);
	
	/**
	 * Metodo que mapea una lista de GeoUbicacionPgActTxDTO a entidades de tipo GeoUbicacionPgActTx
	 * @param geoUbicacionPgActTxDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<GeoUbicacionPgActTx>geoUbicacionPgActTxDTOToEntities(List<GeoUbicacionPgActTxDTO> geoUbicacionPgActTxDTO);

}
