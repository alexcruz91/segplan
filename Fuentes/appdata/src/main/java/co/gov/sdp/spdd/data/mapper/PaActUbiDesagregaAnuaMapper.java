package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagregaAnuaDTO;
import co.gov.sdp.spdd.data.model.pa.PaActUbiDesagregaAnua;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiDesagregaAnua y PaActUbiDesagregaAnuaDTO
 * @author eleal@sumset.com
 * @version 1.0 09/02/21
 */
@Mapper
public interface PaActUbiDesagregaAnuaMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaActUbiDesagregaAnua a un dto
	 * @param paActUbiDesagregaAnua Objeto de tipo PaActUbiDesagregaAnua con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiDesagregaAnuaDTO mapeado
	 */
	@Mapping(source = "idDesagrega", target = "idDesagrega")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "vigOrigen", target = "vigOrigen")
	PaActUbiDesagregaAnuaDTO paActUbiDesagregaAnuaEntityToDTO(PaActUbiDesagregaAnua paActUbiDesagregaAnua);

	/**
	 * Metodo que permite Mapear un PaActUbiDesagregaAnuaDTO a una entidad
	 * @param paActUbiDesagregaAnuaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idDesagrega", target = "idDesagrega")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion")
	@Mapping(source = "vigOrigen", target = "vigOrigen")
	PaActUbiDesagregaAnua paActUbiDesagregaAnuaDTOToEntity(PaActUbiDesagregaAnuaDTO paActUbiDesagregaAnuaDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiDesagregaAnua a una lista de DTO
	 * @param listaPaActUbiDesagregaAnua lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiDesagregaAnuaDTO mapeados
	 */
	List<PaActUbiDesagregaAnuaDTO> paActUbiDesagregaAnuaEntitiesToDTO(
			List<PaActUbiDesagregaAnua> listaPaActUbiDesagregaAnua);

	/**
	 * Metodo que mapea una lista de PaActUbiDesagregaAnuaDTO a entidades de tipo PaActUbiDesagregaAnua
	 * @param listaPaActUbiDesagregaAnuaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiDesagregaAnua> paActUbiDesagregaAnuaDTOToEntities(
			List<PaActUbiDesagregaAnuaDTO> listaPaActUbiDesagregaAnuaDTO);
}
