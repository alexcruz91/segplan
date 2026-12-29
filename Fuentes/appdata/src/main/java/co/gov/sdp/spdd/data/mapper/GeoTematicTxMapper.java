package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.GeoTematicTxDTO;
import co.gov.sdp.spdd.data.model.pa.GeoTematicTx;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre GeoTematicTx y GeoTematicTxDTO
 * @author Juan Sebastian
 * @version 1.0 09/11/20
 */
@Mapper
public interface GeoTematicTxMapper {
	
	
	/**
	 * Metodo que permite mapear la entidad GeoTematicTx a un dto
	 * @param geoTematicTx Objeto de tipo GeoTematicTx con la entidad que se desea mapear
	 * @return un objeto de tipo GeoTematicTxDTO mapeado
	 */
	@Mapping(source = "idTematica", target = "idTematica")
	@Mapping(source = "nomTematica", target = "nomTematica")
	@Mapping(source = "typeGeometry", target = "typeGeometry")
	@Mapping(source = "descTematica", target = "descTematica")
	GeoTematicTxDTO geoTematicTxEntityToDTO(GeoTematicTx geoTematicTx);

	
	/**
	 * Metodo que mapea una lista de entidades GeoTematicTx a una lista de DTO
	 * @param geoTematicTx lista que se desea mapear a un DTO
	 * @return una lista de objetos GeoTematicTxDTO mapeados
	 */
	List<GeoTematicTxDTO> geoTematicTxEntitiesToDTO (List<GeoTematicTx> geoTematicTx);
}
