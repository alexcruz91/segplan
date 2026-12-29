package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiPotObraHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiPotObraHis y PaActUbiPotObraHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaActUbiPotObraHisMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaActUbiPotObraHis a un dto
	 * @param paActUbiPotObraHis Objeto de tipo PaActUbiPotObraHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiPotObraHisDTO mapeado
	 */
	@Mapping(source = "idUbiObra.idUbiObra", target = "idUbiObra")
	@Mapping(source = "idPaUbicacion.idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "idPiObraPot.idPiObraPot", target = "idPiObraPot")
	@Mapping(source = "idPiObraPot.idObraProyPot.idObraProyPot", target = "idObra")
	@Mapping(source = "idUbiObra.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
	PaActUbiPotObraHisDTO paActUbiPotObraHisEntityToDTO(PaActUbiPotObraHis paActUbiPotObraHis);

	/**
	 * Metodo que permite Mapear un PaActUbiPotObraHisDTO a una entidad
	 * @param paActUbiPotObraDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idUbiObra", target = "idUbiObra.idUbiObra")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion.idPaUbicacion")
	@Mapping(source = "version", target = "idPaUbicacion.idPaUbicacion.version")
	@Mapping(source = "idPiObraPot", target = "idPiObraPot.idPiObraPot")
	@Mapping(source = "version", target = "idUbiObra.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	PaActUbiPotObraHis paActUbiPotObraHisDTOToEntity(PaActUbiPotObraHisDTO paActUbiPotObraDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiPotObraHis a una lista de DTO
	 * @param paActUbiPotObraHis lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiPotObraHisDTO mapeados
	 */
	List<PaActUbiPotObraHisDTO> paActUbiPotObraHisEntitiesToDTO(List<PaActUbiPotObraHis> paActUbiPotObraHis);

	/**
	 * Metodo que mapea una lista de PaActUbiPotObraHisDTO a entidades de tipo PaActUbiPotObraHis
	 * @param paActUbiPotObraDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiPotObraHis> paActUbiPotObraHisDTOToEntities(List<PaActUbiPotObraHisDTO> paActUbiPotObraDTO);

	

}
