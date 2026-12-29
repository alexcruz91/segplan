package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvTipoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiTransvDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvTipo;
import co.gov.sdp.spdd.data.model.pa.PaActUbiTransv;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiTransv y PaActUbiTransvDTO
 * @author eleal@sumset.com
 * @version 1.0 27/07/20
 */
@Mapper
public interface PaActUbiTransvMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaActUbiTransv a un dto
	 * @param paActUbiTransv Objeto de tipo PaActUbiTransv con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiTransvDTO mapeado
	 */
	@Mapping(source = "idUbiTransv", target = "idUbiTransv")
	@Mapping(source = "versionOrigen", target = "versionOrigen")
	@Mapping(source = "idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "idSubtema.idSubtema", target = "idSubtema")
	@Mapping(source = "idSubtema.descripcion", target = "descripcion")
	@Mapping(source = "idSubtema.idTema.idTema", target = "idTema")
	@Mapping(source = "idSubtema.idTema.descripcion", target = "descripcionTema")
	PaActUbiTransvDTO paActUbiTransvEntityToDTO(PaActUbiTransv paActUbiTransv);

	/**
	 * Metodo que permite Mapear un PaActUbiTransvDTO a una entidad
	 * @param paActUbiTransvDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idUbiTransv", target = "idUbiTransv")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion")
	@Mapping(source = "versionOrigen", target = "versionOrigen")
	@Mapping(source = "idSubtema", target = "idSubtema.idSubtema")
	PaActUbiTransv paActUbiTransvDTOToEntity(PaActUbiTransvDTO paActUbiTransvDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiTransv a una lista de DTO
	 * @param paActUbiTransv lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiTransvDTO mapeados
	 */
	List<PaActUbiTransvDTO> paActUbiTransvEntitiesToDTO(List<PaActUbiTransv> paActUbiTransv);

	/**
	 * Metodo que mapea una lista de PaActUbiTransvDTO a entidades de tipo PaActUbiTransv
	 * @param paActUbiTransvsDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiTransv> paActUbiTransvDTOToEntities(List<PaActUbiTransvDTO> paActUbiTransvsDTO);

}
