package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagAnuaSegDTO;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiDesagAnuaSeg;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiDesagAnuaSeg y PaActUbiDesagAnuaSegDTO
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Mapper
public interface PaActUbiDesagAnuaSegMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaActUbiDesagAnuaSeg a un dto
	 * @param paActUbiDesagAnuaSeg Objeto de tipo PaActUbiDesagAnuaSeg con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiDesagAnuaSegDTO mapeado
	 */
	@Mapping(source = "idDesagrega.idDesagrega", target = "idDesagrega")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "vigOrigen", target = "vigOrigen")
	PaActUbiDesagAnuaSegDTO paActUbiDesagregaAnuaSegEntityToDTO(PaActUbiDesagAnuaSeg paActUbiDesagAnuaSeg);

	/**
	 * Metodo que permite Mapear un PaActUbiDesagAnuaSegDTO a una entidad
	 * @param paActUbiDesagregaAnuaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idDesagrega", target = "idDesagrega.idDesagrega")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion")
	@Mapping(source = "vigOrigen", target = "vigOrigen")
	PaActUbiDesagAnuaSeg paActUbiDesagregaAnuaSegDTOToEntity(PaActUbiDesagAnuaSegDTO paActUbiDesagregaAnuaDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiDesagAnuaSeg a una lista de DTO
	 * @param listaPaActUbiDesagregaAnua lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiDesagAnuaSegDTO mapeados
	 */
	List<PaActUbiDesagAnuaSegDTO> paActUbiDesagregaAnuaSegEntitiesToDTO(
			List<PaActUbiDesagAnuaSeg> listaPaActUbiDesagregaAnua);

	/**
	 * Metodo que mapea una lista de PaActUbiDesagAnuaSegDTO a entidades de tipo PaActUbiDesagAnuaSeg
	 * @param listaPaActUbiDesagregaAnuaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiDesagAnuaSeg> paActUbiDesagregaAnuaSegDTOToEntities(
			List<PaActUbiDesagAnuaSegDTO> listaPaActUbiDesagregaAnuaDTO);
}
