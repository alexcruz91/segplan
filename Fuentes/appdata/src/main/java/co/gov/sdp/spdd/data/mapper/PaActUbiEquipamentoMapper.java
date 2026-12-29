package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEquipamentoDTO;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEquipamento;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiEquipamentHis y PaActUbiEquipamentHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaActUbiEquipamentoMapper {

	/**
	 * Metodo que permite mapear la entidad PaActUbiEquipamento a un dto
	 * @param paActUbiEquipamento Objeto de tipo PaActUbiEquipamento con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiEquipamentoDTO mapeado
	 */
	@Mapping(source = "idUbiEquip", target = "idUbiEquip")
	@Mapping(source = "idEquipamento.idEquipamento", target = "idEquipamento")
	@Mapping(source = "idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "versionOrigen", target = "versionOrigen")
	@Mapping(source = "descripcion", target = "descripcion")
	PaActUbiEquipamentoDTO paActUbiEquipamentoEntityToDTO(PaActUbiEquipamento paActUbiEquipamento);

	/**
	 * Metodo que permite Mapear un PaActUbiEquipamentoDTO a una entidad
	 * @param paActUbiEquipamentoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idUbiEquip", target = "idUbiEquip")
	@Mapping(source = "idEquipamento", target = "idEquipamento.idEquipamento")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion")
	@Mapping(source = "versionOrigen", target = "versionOrigen")
	@Mapping(source = "descripcion", target = "descripcion")
	PaActUbiEquipamento paActUbiEquipamentoDTOToEntity(PaActUbiEquipamentoDTO paActUbiEquipamentoDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiEquipamento a una lista de DTO
	 * @param listaPaActUbiEquipamento lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiEquipamentoDTO mapeados
	 */
	List<PaActUbiEquipamentoDTO> paActUbiEquipamentoEntitiesToDTO(List<PaActUbiEquipamento> listaPaActUbiEquipamento);

	/**
	 * Metodo que mapea una lista de PaActUbiEquipamentoDTO a entidades de tipo PaActUbiEquipamento
	 * @param listaPaActUbiEquipamentoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiEquipamento> paActUbiEquipamentoDTOToEntities(
			List<PaActUbiEquipamentoDTO> listaPaActUbiEquipamentoDTO);

}
