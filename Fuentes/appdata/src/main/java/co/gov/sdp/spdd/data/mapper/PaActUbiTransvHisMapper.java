package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiTransvHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiTransvHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiTransvHis y PaActUbiTransvHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaActUbiTransvHisMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaActUbiTransvHis a un dto
	 * @param paActUbiTransvHis Objeto de tipo PaActUbiTransvHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiTransvHisDTO mapeado
	 */
	@Mapping(source = "idUbiTransv.idUbiTransv", target = "idUbiTransv")
	@Mapping(source = "idPaUbicacion.idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "idSubtema.idSubtema", target = "idSubtema")
	@Mapping(source = "idSubtema.descripcion", target = "descripcion")
	@Mapping(source = "idSubtema.idTema.idTema", target = "idTema")
	@Mapping(source = "idSubtema.idTema.descripcion", target = "descripcionTema")
	@Mapping(source = "idUbiTransv.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
	PaActUbiTransvHisDTO paActUbiTransvHisEntityToDTO(PaActUbiTransvHis paActUbiTransvHis);

	/**
	 * Metodo que permite Mapear un PaActUbiTransvHisDTO a una entidad
	 * @param paActUbiTransvHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idUbiTransv", target = "idUbiTransv.idUbiTransv")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion.idPaUbicacion")
	@Mapping(source = "idSubtema", target = "idSubtema.idSubtema")
	@Mapping(source = "version", target = "idUbiTransv.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	PaActUbiTransvHis paActUbiTransvHisDTOToEntity(PaActUbiTransvHisDTO paActUbiTransvHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiTransvHis a una lista de DTO
	 * @param paActUbiTransvHis lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiTransvHisDTO mapeados
	 */
	List<PaActUbiTransvHisDTO> paActUbiTransvHisEntitiesToDTO(List<PaActUbiTransvHis> paActUbiTransvHis);

	/**
	 * Metodo que mapea una lista de PaActUbiTransvHisDTO a entidades de tipo PaActUbiTransvHis
	 * @param paActUbiTransvsDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiTransvHis> paActUbiTransvHisDTOToEntities(List<PaActUbiTransvHisDTO> paActUbiTransvsDTO);

}
