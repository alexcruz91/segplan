package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPoliticaDTO;
import co.gov.sdp.spdd.data.model.pa.PaActUbiPolitica;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiPolitica y PaActUbiPoliticaDTO
 * @author Nicolas Zuluaga
 * @version 1.0 22/09/20
 */
@Mapper
public interface PaActUbiPoliticaMapper {

	/**
	 * Metodo que permite mapear la entidad PaActUbiPolitica a un dto
	 * @param paActUbiPolitica Objeto de tipo PaActUbiPoliticaHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiPoliticaDTO mapeado
	 */
	@Mapping(source = "idUbiPol", target = "idUbiPol")
	@Mapping(source = "idProyPolitica.idProyPolitica", target = "idProyPolitica")
	@Mapping(source = "idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "versionOrigen", target = "versionOrigen")
	@Mapping(source = "idProyPolitica.idPolPub.politica", target = "nombrePolitica")
	@Mapping(source = "idProyPolitica.idPolPub.idPolPub", target = "idPolitica")
	PaActUbiPoliticaDTO paActUbiPoliticaEntityToDTO(PaActUbiPolitica paActUbiPolitica);

	/**
	 * Metodo que permite Mapear un PaActUbiPoliticaDTO a una entidad
	 * @param paActUbiPoliticaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idUbiPol", target = "idUbiPol")
	@Mapping(source = "idProyPolitica", target = "idProyPolitica.idProyPolitica")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion")
	@Mapping(source = "versionOrigen", target = "versionOrigen")
	PaActUbiPolitica paActUbiPoliticaDTOToEntity(PaActUbiPoliticaDTO paActUbiPoliticaDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiPolitica a una lista de DTO
	 * @param listaPaActUbiPolitica lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiPoliticaDTO mapeados
	 */
	List<PaActUbiPoliticaDTO> paActUbiPoliticaEntitiesToDTO(List<PaActUbiPolitica> listaPaActUbiPolitica);

	/**
	 * Metodo que mapea una lista de PaActUbiPoliticaDTO a entidades de tipo PaActUbiPolitica
	 * @param listaPaActUbiPoliticaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiPolitica> paActUbiPoliticaDTOToEntities(List<PaActUbiPoliticaDTO> listaPaActUbiPoliticaDTO);

}
