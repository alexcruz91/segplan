package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagAnuaHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiDesagAnuaHis;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiDesagAnuaHis y PaActUbiDesagAnuaHisDTO
 * @author eleal@sumset.com
 * @version 1.0 09/02/21
 */
@Mapper
public interface PaActUbiDesagAnuaHisMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaActUbiDesagAnuaHis a un dto
	 * @param paActUbiDesagAnuaHis Objeto de tipo PaActUbiDesagAnuaHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiDesagAnuaHisDTO mapeado
	 */
	@Mapping(source = "idDesagrega.idDesagrega", target = "idDesagrega")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idPaUbicacion.idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "vigOrigen", target = "vigOrigen")
	@Mapping(source = "idDesagrega.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idValidacion", target = "idValidacion")
	PaActUbiDesagAnuaHisDTO paActUbiDesagAnuaHisEntityToDTO(PaActUbiDesagAnuaHis paActUbiDesagAnuaHis);

	/**
	 * Metodo que permite Mapear un PaActUbiDesagAnuaHisDTO a una entidad
	 * @param paActUbiDesagAnuaHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idDesagrega", target = "idDesagrega.idDesagrega")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion.idPaUbicacion")
	@Mapping(source = "vigOrigen", target = "vigOrigen")
	@Mapping(source = "version", target = "idDesagrega.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	@Mapping(source = "idValidacion", target = "idValidacion")
	PaActUbiDesagAnuaHis paActUbiDesagAnuaHisDTOToEntity(PaActUbiDesagAnuaHisDTO paActUbiDesagAnuaHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiDesagAnuaHis a una lista de DTO
	 * @param listaPaActUbiDesagAnuaHis lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiDesagAnuaHisDTO mapeados
	 */
	List<PaActUbiDesagAnuaHisDTO> paActUbiDesagAnuaHisEntitiesToDTO(
			List<PaActUbiDesagAnuaHis> listaPaActUbiDesagAnuaHis);

	/**
	 * Metodo que mapea una lista de PaActUbiDesagAnuaHisDTO a entidades de tipo PaActUbiDesagAnuaHis
	 * @param listaPaActUbiDesagAnuaHisDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiDesagAnuaHis> paActUbiDesagAnuaHisDTOToEntities(
			List<PaActUbiDesagAnuaHisDTO> listaPaActUbiDesagAnuaHisDTO);

}
