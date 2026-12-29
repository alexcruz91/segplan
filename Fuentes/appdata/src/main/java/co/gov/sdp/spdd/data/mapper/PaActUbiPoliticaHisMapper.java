package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPoliticaHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiPoliticaHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiPoliticaHis y PaActUbiPoliticaHisDTO
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Mapper
public interface PaActUbiPoliticaHisMapper {

	/**
	 * Metodo que permite mapear la entidad PaActUbiPoliticaHis a un dto
	 * @param paActUbiPolitica Objeto de tipo PaActUbiPoliticaHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiPoliticaHisDTO mapeado
	 */
	@Mapping(source = "idUbiPol.idUbiPol", target = "idUbiPol")
	@Mapping(source = "idProyPolitica.idProyPolitica", target = "idProyPolitica")
	@Mapping(source = "idPaUbicacion.idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "idProyPolitica.idPolPub.politica", target = "nombrePolitica")
	@Mapping(source = "idProyPolitica.idPolPub.idPolPub", target = "idPolitica")
	@Mapping(source = "idUbiPol.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
	PaActUbiPoliticaHisDTO paActUbiPoliticaHisEntityToDTO(PaActUbiPoliticaHis paActUbiPolitica);

	/**
	 * Metodo que permite Mapear un PaActUbiPoliticaHisDTO a una entidad
	 * @param paActUbiPoliticaHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idUbiPol", target = "idUbiPol.idUbiPol")
	@Mapping(source = "idProyPolitica", target = "idProyPolitica.idProyPolitica")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion.idPaUbicacion")
	@Mapping(source = "version", target = "idPaUbicacion.idPaUbicacion.version")
	@Mapping(source = "version", target = "idUbiPol.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	PaActUbiPoliticaHis paActUbiPoliticaHisDTOToEntity(PaActUbiPoliticaHisDTO paActUbiPoliticaHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiPoliticaHis a una lista de DTO
	 * @param listaPaActUbiPolitica lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiPoliticaHisDTO mapeados
	 */
	List<PaActUbiPoliticaHisDTO> paActUbiPoliticaHisEntitiesToDTO(List<PaActUbiPoliticaHis> listaPaActUbiPolitica);

	/**
	 * Metodo que mapea una lista de PaActUbiPoliticaHisDTO a entidades de tipo PaActUbiPoliticaHis
	 * @param listaPaActUbiPoliticaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiPoliticaHis> paActUbiPoliticaHisDTOToEntities(List<PaActUbiPoliticaHisDTO> listaPaActUbiPoliticaDTO);

}
