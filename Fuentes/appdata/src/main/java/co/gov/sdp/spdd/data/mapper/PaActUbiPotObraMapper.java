package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraInstrDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiTransvDTO;
import co.gov.sdp.spdd.data.model.pa.PaActUbiPotObra;
import co.gov.sdp.spdd.data.model.pa.PaActUbiTransv;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiPotObra y PaActUbiPotObraDTO
 * @author Nicolas Zuluaga
 * @version 1.0 05/10/20
 */
@Mapper
public interface PaActUbiPotObraMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaActUbiPotObra a un dto
	 * @param paActUbiPotObra Objeto de tipo PaActUbiPotObra con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiPotObraDTO mapeado
	 */
	@Mapping(source = "idUbiObra", target = "idUbiObra")
	@Mapping(source = "idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "versionOrigen", target = "versionOrigen")
	@Mapping(source = "idPiObraPot.idPiObraPot", target = "idPiObraPot")
	@Mapping(source = "idPiObraPot.idObraProyPot.idObraProyPot", target = "idObra")
	PaActUbiPotObraDTO paActUbiPotObraEntityToDTO(PaActUbiPotObra paActUbiPotObra);

	/**
	 * Metodo que permite Mapear un PaActUbiPotObraDTO a una entidad
	 * @param paActUbiPotObraDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idUbiObra", target = "idUbiObra")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion")
	@Mapping(source = "versionOrigen", target = "versionOrigen")
	@Mapping(source = "idPiObraPot", target = "idPiObraPot.idPiObraPot")
	PaActUbiPotObra paActUbiPotObraDTOToEntity(PaActUbiPotObraDTO paActUbiPotObraDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiPotObra a una lista de DTO
	 * @param paActUbiPotObra lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiPotObraDTO mapeados
	 */
	List<PaActUbiPotObraDTO> paActUbiPotObraEntitiesToDTO(List<PaActUbiPotObra> paActUbiPotObra);

	/**
	 * Metodo que mapea una lista de PaActUbiPotObraDTO a entidades de tipo PaActUbiPotObra
	 * @param paActUbiPotObraDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiPotObra> paActUbiPotObraDTOToEntities(List<PaActUbiPotObraDTO> paActUbiPotObraDTO);

	

}
